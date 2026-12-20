#!/usr/bin/env python3
"""Apply newly available native names to the actual, independently owned edition sources."""
import argparse
import csv
from functools import lru_cache
import hashlib
import json
import os
from pathlib import Path
import re
import stat
import sys
import tempfile

ROOT = Path(__file__).resolve().parents[1]
sys.path.insert(0, str(ROOT/'native'))
from country_naming import names_for_country
from generate import identifiers
from residual_names import REGIONAL, dictionary_evidence, edition_dictionary_sources, functional_corrections, launcher_names, proposals, role_sources, test_name_evidence, translate_launcher
from source_names import make_renamer, preserve_test_discovery, rename_source

def encode(value):
    return (json.dumps(value, ensure_ascii=False, indent=2)+'\n').encode()

def digest(data):
    return hashlib.sha256(data).hexdigest()

def atomic(path, data, mode):
    path.parent.mkdir(parents=True, exist_ok=True)
    with tempfile.NamedTemporaryFile(dir=str(path.parent), delete=False) as out:
        out.write(data)
        os.fchmod(out.fileno(), mode)
    os.replace(out.name, str(path))

@lru_cache(maxsize=256)
def substitutions(items):
    names = dict(items)
    search = re.compile(b'|'.join(re.escape(key.encode()) for key in names)) if items else None
    return make_renamer(names), search

@lru_cache(maxsize=4096)
def render(name, data, items):
    rename, search = substitutions(items)
    if not search or not search.search(data):
        return data
    try:
        return rename_source(name, data.decode(), rename).encode()
    except UnicodeDecodeError:
        return data

@lru_cache(maxsize=8192)
def korean_words(suffix, data):
    if suffix not in {'.c','.h','.java','.cpp','.py'}:
        return set()
    return {word for word in identifiers('source'+suffix, data.decode())
            if re.search('[가-힣]',word)}

def checked(path, expected):
    if path.is_symlink() or not path.is_file():
        raise ValueError('Missing or linked owned source: '+str(path))
    data=path.read_bytes()
    if digest(data)!=expected:
        raise ValueError('Preserving locally changed source: '+str(path))
    return data

def edition(folder, config, apply):
    c, lang = config['country'], config['language']
    if lang=='ko' or c=='KOR':
        return None
    proposed = set(proposals(lang)) | set(REGIONAL.get((c,lang), {}))
    local = launcher_names(c,lang)
    if not proposed and not local:
        return None
    old = config['identifiers']
    final = names_for_country(c,lang)
    existing = set(old.values())
    additions = {k:final[k] for k in sorted(proposed) if k not in old and
                 k in final and final[k] not in existing}
    corrections = {key:new for key,(former,new) in functional_corrections(lang).items()
                   if old.get(key)==former and final.get(key)==new and new not in existing}
    if not additions and not corrections:
        if not local:
            return None
        launcher = folder/'native-java'/(old.get('국가실행기','국가실행기')+'.java')
        source = launcher.read_text()
        if translate_launcher(source,c,lang) == source:
            return None
    changes = dict(additions)
    changes.update({old[key]:new for key,new in corrections.items()})
    items = tuple(sorted(changes.items()))
    rename, _ = substitutions(items)
    manifest_path = folder/'native-generated.json'
    original = manifest_path.read_bytes()
    manifest = json.loads(original)
    effective = dict(old, **dict(additions, **corrections))
    hashes = {}
    writes, removals = {}, set()
    metadata = {'native.json','native-names.tsv','native-pending.tsv','native-term-evidence.json'}
    local_left = set()
    launcher_changes = 0
    renamed_paths = 0
    for name, expected in manifest.items():
        if name in metadata:
            continue
        path=folder/name
        is_launcher=name.startswith('native-java/') and name.endswith('.java')
        data=checked(path,expected)
        dest=rename(name)
        scoped = translate_launcher(data.decode(), c, lang).encode() if is_launcher and local else data
        if name.startswith(config['source']+'/') or is_launcher or name in ('native-launch.sh','Makefile','native.mk','NATIVE.md'):
            modified=render(name, scoped, items)
        else:
            modified=data
        if Path(dest).name.startswith('test_') and dest.endswith('.py'):
            modified=preserve_test_discovery(dest,modified.decode(),effective).encode()
        if is_launcher and local:
            launcher_changes=len(korean_words('.java',data) - korean_words('.java',scoped))
        if local and (is_launcher or name.startswith(config['source']+'/')):
            # These launcher-local words can still have unrelated meanings in the kernel.
            if any(k.encode() in modified for k in local if k not in local_left):
                local_left.update(korean_words(path.suffix,modified) & local.keys())
        if dest in hashes or (dest!=name and (folder/dest).exists()):
            raise ValueError('Destination collision: '+str(folder/dest))
        hashes[dest]=expected if modified==data else digest(modified)
        if dest!=name or modified!=data:
            writes[dest]=(modified,stat.S_IMODE(path.stat().st_mode))
        if dest!=name:
            removals.add(name)
            renamed_paths+=1
    if not writes:
        return None
    mapping = dict(old, **dict(additions, **corrections))
    config['owned_files']=[rename(n) for n in config['owned_files']]
    config['identifiers']=mapping
    for field in ('builder','runner','image_builder','system_tester'):
        if field in config:
            config[field]=rename(config[field])
    config['examples']={k:rename(v) for k,v in config['examples'].items()}
    def read(name):
        return checked(folder/name,manifest[name])
    evidence=json.loads(read('native-term-evidence.json'))
    recorded_roles = dict(evidence.get('residual_names', {}).get('global_roles', {}))
    recorded_roles.update(additions)
    recorded_roles.update(corrections)
    evidence['residual_names']={'global_roles':recorded_roles,'launcher_local_roles':{
        k:v for k,v in local.items() if k not in mapping},'basis':role_sources(lang),
        'lexeme_notes':'naming/native-role-evidence.md','native_review':'pending'}
    evidence['dictionary_attestations'] = dictionary_evidence(lang, mapping)
    tests = test_name_evidence(lang, mapping)
    if tests or 'test_names' in evidence:
        evidence['test_names'] = tests
    evidence['dictionary_sources'] = edition_dictionary_sources(lang, evidence['dictionary_attestations'])
    evidence['lexical_evidence'] = json.loads((ROOT/'native/inputs/term-evidence.json').read_text()).get(lang, [])
    pending=read('native-pending.tsv').decode().splitlines()
    remove=set(additions)|(set(local)-local_left)
    remaining=[line for line in pending[1:] if line.split('\t')[0] not in remove]
    config['naming'].update(mapped_identifiers=len(mapping),untranslated_identifiers=len(remaining))
    docs={'native.json':encode(config),'native-term-evidence.json':encode(evidence),
          'native-names.tsv':('original\tlocalized\tstatus\n'+''.join(k+'\t'+v+'\tfunctional-proposal\n' for k,v in sorted(mapping.items()))).encode(),
          'native-pending.tsv':('\n'.join([pending[0]]+remaining)+'\n').encode()}
    for name,data in docs.items():
        prior=read(name); hashes[name]=digest(data)
        if prior!=data:writes[name]=(data,stat.S_IMODE((folder/name).stat().st_mode))
    if apply:
        publish(folder, original, hashes, writes, removals)
    return dict(edition=str(folder.relative_to(ROOT)),language=lang,global_roles=len(additions),
                corrected_roles=corrections,
                launcher_roles=launcher_changes,files_written=len(writes),paths_renamed=renamed_paths)

def publish(folder, original, hashes, writes, removals):
    """Stage complete files before publishing, including the new ownership manifest."""
    manifest_path = folder/'native-generated.json'
    with tempfile.TemporaryDirectory(dir=str(folder.parent),prefix='.native-names-stage-') as temp:
        stage=Path(temp)/"transaction"
        stage.mkdir()
        for i,(name,(data,mode)) in enumerate(writes.items()):
            atomic(stage/str(i),data,mode)
        atomic(stage/'manifest',encode(hashes),stat.S_IMODE(manifest_path.stat().st_mode))
        state={'old_manifest':digest(original),'new_manifest':digest(encode(hashes)),
               'writes':list(writes),'remove':sorted(removals)}
        atomic(stage/'plan',encode(state),0o600)
        journal=folder/'.native-names-pending'
        stage.rename(journal)
        finish(folder)


def sync_discovery(folder, config, apply):
    manifest_path=folder/'native-generated.json'
    original=manifest_path.read_bytes()
    hashes=json.loads(original)
    writes={}
    for name, expected in list(hashes.items()):
        if not Path(name).name.startswith('test_') or not name.endswith('.py'):
            continue
        path=folder/name
        data=checked(path,expected)
        fixed=preserve_test_discovery(name,data.decode(),config['identifiers']).encode()
        if data!=fixed:
            hashes[name]=digest(fixed)
            writes[name]=(fixed,stat.S_IMODE(path.stat().st_mode))
    if writes and apply:
        publish(folder,original,hashes,writes,set())
    if writes:
        return {'edition':str(folder.relative_to(ROOT)),'language':config['language'],
                'test_modules_updated':len(writes)}


def sync_evidence(folder, config, apply):
    """Export attested word histories to each independently distributable edition."""
    path = folder/'native-term-evidence.json'
    manifest_path = folder/'native-generated.json'
    original = manifest_path.read_bytes()
    hashes = json.loads(original)
    previous = checked(path, hashes[path.name])
    evidence = json.loads(previous)
    if 'residual_names' not in evidence:
        return None
    lang, country = config['language'], config['country']
    local = evidence['residual_names']
    local['basis'] = role_sources(lang)
    evidence['dictionary_attestations'] = dictionary_evidence(lang, config['identifiers'])
    tests = test_name_evidence(lang, config['identifiers'])
    if tests or 'test_names' in evidence:
        evidence['test_names'] = tests
    evidence['dictionary_sources'] = edition_dictionary_sources(lang, evidence['dictionary_attestations'])
    local['catalog_release'] = 'https://releases.wikimedia.org/mediawiki/1.44/mediawiki-1.44.0.tar.gz'
    histories = json.loads((ROOT/'native/inputs/term-evidence.json').read_text()).get(lang, [])
    entries = evidence.setdefault('lexical_evidence', [])
    for item in histories:
        if item not in entries:
            entries.append(item)
    if country == 'ABW' and lang == 'pap':
        local['regional_usage'] = ['https://www.gobierno.aw/registracion-pa-prueba-di-naturalisacion',
                                   'https://www.gobierno.aw/sueldo-app-awo-disponibel-den-cuater-idioma',
                                   'https://www.gobierno.aw/cambia-revoca-of-cancela-clase-di-marca',
                                   'https://www.gobierno.aw/departamento-di-legislacion-y-asunto-huridico-dwjz-0',
                                   'https://www.gobierno.aw/importacion-di-mercancia-ora-di-biaha',
                                   'https://www.gobierno.aw/lista-di-candidato']
    updated = encode(evidence)
    if previous == updated:
        return None
    hashes[path.name] = digest(updated)
    if apply:
        publish(folder, original, hashes, {path.name:(updated,stat.S_IMODE(path.stat().st_mode))}, set())
    return {'edition':str(folder.relative_to(ROOT)), 'language':lang, 'evidence_updated':True}

def finish(folder):
    journal=folder/'.native-names-pending'
    if not journal.exists():return
    state=json.loads((journal/'plan').read_text())
    manifest=folder/'native-generated.json'
    if digest(manifest.read_bytes()) not in (state['old_manifest'],state['new_manifest']):
        raise ValueError('Edition changed during pending transaction: '+str(folder))
    for i,name in enumerate(state['writes']):
        src=journal/str(i);target=folder/name
        if src.exists():
            target.parent.mkdir(parents=True,exist_ok=True)
            os.replace(str(src),str(target))
    if (journal/'manifest').exists():os.replace(str(journal/'manifest'),str(manifest))
    for name in state['remove']:
        path=folder/name
        if path.exists():path.unlink()
        parent=path.parent
        while parent!=folder and parent.is_dir():
            try:parent.rmdir()
            except OSError:break
            parent=parent.parent
    (journal/'plan').unlink()
    journal.rmdir()

def apply_to_folder(job):
    path, languages, mode, apply = job
    if apply:
        finish(path.parent)
    config = json.loads(path.read_text())
    if languages and config['language'] not in languages:
        return None
    operation = {'discovery': sync_discovery, 'evidence': sync_evidence, 'names': edition}[mode]
    return operation(path.parent, config, apply)


def main():
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--apply',action='store_true')
    parser.add_argument('--jobs', type=int, default=1, help='process disjoint edition directories concurrently')
    parser.add_argument('--sync-discovery',action='store_true',help='repair discovery of translated unittest methods')
    parser.add_argument('--sync-evidence',action='store_true',help='refresh lexical evidence in already migrated editions')
    parser.add_argument('--inventory',type=Path,help='select native editions containing Korean names in this audit')
    parser.add_argument('--editions-from',type=Path,nargs='+',help='select editions listed in these previous JSONL change reports')
    parser.add_argument('--countries',nargs='+')
    parser.add_argument('--languages',nargs='+')
    parser.add_argument('--report',type=Path,required=True)
    args=parser.parse_args()
    if args.jobs < 1:
        parser.error('--jobs must be positive')
    paths=sorted((ROOT/'country').glob('*/native.json'))+sorted((ROOT/'country').glob('*/*/native.json'))
    paths=[p for p in paths if not args.countries or p.relative_to(ROOT/'country').parts[0] in args.countries]
    if args.inventory:
        with args.inventory.open() as source:
            affected = {r['edition'] for r in csv.DictReader(source,delimiter='\t') if r['layer']=='native'
                        and any(int(r[k]) for k in ('korean_identifiers','korean_filenames','korean_directories'))}
        paths = [p for p in paths if str(p.parent.relative_to(ROOT)) in affected]
    paths.sort(key=lambda p: (p.parent.name if len(p.relative_to(ROOT/'country').parts)==3 else '',str(p)))
    args.report.parent.mkdir(parents=True,exist_ok=True)
    import fcntl
    lock=ROOT/'build/native-residual-names.lock'
    with lock.open('a') as guard:
        fcntl.flock(guard,fcntl.LOCK_EX)
        if args.editions_from:
            selected=set()
            for report in args.editions_from:
                with report.open() as records:
                    selected.update(json.loads(line)['edition'] for line in records if line.strip())
            paths=[p for p in paths if str(p.parent.relative_to(ROOT)) in selected]
        mode = 'discovery' if args.sync_discovery else 'evidence' if args.sync_evidence else 'names'
        jobs = ((path, args.languages, mode, args.apply) for path in paths)
        from contextlib import ExitStack
        from concurrent.futures import ProcessPoolExecutor
        with ExitStack() as resources:
            log = resources.enter_context(args.report.open('w', encoding='utf-8'))
            if args.jobs > 1:
                workers = resources.enter_context(ProcessPoolExecutor(max_workers=args.jobs))
                records = workers.map(apply_to_folder, jobs, chunksize=1)
            else:
                records = map(apply_to_folder, jobs)
            for count, row in enumerate(records, 1):
                if row:
                    log.write(json.dumps(row, ensure_ascii=False) + '\n')
                    log.flush()
                if count % 100 == 0:
                    print(count, 'editions examined', flush=True)

if __name__=='__main__':
    main()
