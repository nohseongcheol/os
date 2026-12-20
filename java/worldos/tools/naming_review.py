"""Apply function-specific proposals without treating them as native review."""
import hashlib
import json
import re
from pathlib import Path
import unicodedata

ROOT = Path(__file__).resolve().parents[1]
COPYRIGHT = '// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved\n'.encode()


def without_copyright(data):
    return data[len(COPYRIGHT):] if data.startswith(COPYRIGHT) else data


def matches_owned(data, expected):
    return expected is not None and any(hashlib.sha256(value).hexdigest() == expected
                                       for value in (data, without_copyright(data)))


def review():
    return json.loads((ROOT / 'naming/functional-review.json').read_text())


def apply_terms(terms):
    evidence = review()
    for language, entry in evidence['languages'].items():
        if language not in terms:
            continue
        rows = terms[language]
        for concept, text in entry['terms'].items():
            identifier = unicodedata.normalize('NFC', text)
            if not identifier.isidentifier():
                raise ValueError('Invalid reviewed identifier: ' + identifier)
            rows[concept] = dict(rows[concept], text=text, identifier=identifier,
                status='proposal', source='WorldOS function review 2026-10-18; naming/functional-review.json',
                native_review='pending', implementation_role_review='checked',
                etymology_review='pending', references=entry.get('references', []))
        used = {}
        for concept, row in rows.items():
            if row['identifier'] in used:
                raise ValueError('Ambiguous reviewed names: ' + language + '/' + concept + '/' + used[row['identifier']])
            used[row['identifier']] = concept
    return apply_operation_terms(terms)


def apply_operation_terms(terms):
    import csv
    roles = {
        '동작':'action', '주소':'address', '단추':'button', '닫기':'close',
        '명령':'command', '연결':'connect', '자료':'data', '오류':'error',
        '사건':'event', '예외':'exception', '파일':'file', '초기화':'initialize',
        '줄':'line', '경로':'path', '실행과정':'process', '저장하기':'save',
        '설정':'settings', '중지':'stop', '창':'window', '쓰기':'write',
        '인수해석기':'parser', '작업마당':'workspace', '읽기':'read',
    }
    historical = {'fr':('lire', 'Latin legere', 'https://www.cnrtl.fr/etymologie/lire'),
                  'es':('leer', 'Latin legĕre', 'https://dle.rae.es/leer')}
    for language in ('zh','zh_Hans','zh_Hant'):
        historical[language] = ('讀', 'The Shuowen Jiezi glosses 讀 as reciting a text; modern simplified form 读.',
                                'https://dict.variants.moe.edu.tw/dictView.jsp?ID=42381')
    reserved = set('asm auto bool break byte case catch char class const continue default delete do double else enum extern false final float for goto if inline int interface long main namespace native new null operator package private protected public register restrict return short signed sizeof static struct switch synchronized this throw throws true try typedef typename union unsigned using virtual void volatile while edition native-generated Makefile File Files System String Path Paths JPanel JFrame Thread Process Properties Settings IOException List Arrays SwingUtilities Optional Object'.split())
    def propose(rows, concept, word, source, display=None, **evidence):
        word = unicodedata.normalize('NFC', word)
        if word in reserved or len(word.encode()) > 150 or not word.isidentifier() or any(r['identifier'] == word for k,r in rows.items() if k != concept):
            return
        old = rows[concept]
        previous = old.get('native_source_term', {k:old[k] for k in ('identifier','status')})
        rows[concept] = dict(old, text=display or word, identifier=word, source=source, status='proposal',
                             native_source_term=previous, implementation_role_review='checked',
                             native_review='pending', etymology_review='pending', **evidence)
    with (ROOT/'naming/system-operations.tsv').open(encoding='utf-8') as f:
        for record in csv.DictReader(f, delimiter='\t'):
            language = record.pop('language')
            if language not in terms: continue
            rows = terms[language]
            for concept, word in record.items():
                if rows[concept]['status'] != 'untranslated' and not (concept=='read' and language in historical):
                    continue
                evidence = {}
                if concept == 'read' and language in historical:
                    stem, ancestry, url = historical[language]
                    evidence = dict(historical_stem=stem, stem_origin=ancestry, references=[url])
                propose(rows, concept, word, 'WorldOS function proposal 2026-12-01; naming/system-operations.tsv', **evidence)
    for path in sorted((ROOT/'native/inputs/localized-roles').glob('*.json')):
        if path.stem not in terms: continue
        doc = json.loads(path.read_text())
        rows = terms[path.stem]
        for original, role in roles.items():
            candidate = doc.get('roles', {}).get(original, {})
            if rows[role]['status'] != 'untranslated' or candidate.get('status') != 'whole-term-proposal':
                continue
            if candidate['role'] != role or role in doc.get('ambiguities_for_review', {}):
                continue
            word = doc['names'][original]
            if word.casefold() in {role, rows[role]['identifier'].casefold()}:
                continue
            propose(rows, role, word, str(path.relative_to(ROOT)), references=doc.get('references', []))
    # Role-specific names take precedence over shared UI nouns.
    operations = json.loads((ROOT/'naming/desktop-operations.json').read_text())
    write_roots = {'fr': ('écrire', 'Latin scribere', 'https://www.cnrtl.fr/etymologie/%C3%A9crire'),
                   'es': ('escribir', 'Latin scribĕre', 'https://dle.rae.es/escribir')}
    for language, entries in operations.items():
        for role, word in entries.items():
            row = terms[language][role]
            evidence = {}
            if role == 'write' and language in write_roots:
                stem, history, reference = write_roots[language]
                evidence = dict(historical_stem=stem, stem_origin=history, references=[reference])
            elif row['status'] != 'untranslated':
                continue
            propose(terms[language], role, word, 'WorldOS function proposal; naming/desktop-operations.json', **evidence)
    editor = json.loads((ROOT/'naming/editor-terms.json').read_text())
    for language, entries in editor['languages'].items():
        rows = terms[language]
        for role, label in entries.items():
            if rows[role]['status'] != 'untranslated': continue
            # Retain the community spelling for display. Only boundaries
            # that cannot occur in identifiers are represented by underscores.
            word = ''.join(c if ('a'+c).isidentifier() else '_' for c in label)
            word = re.sub('_+', '_', word).strip('_')
            folder,key = next((folder,keys[role]) for folder,keys in editor['catalogs'].items() if role in keys)
            member = folder+'/'+language.lower().replace('_','-')+'.json'
            propose(rows, role, word, 'MediaWiki 1.44.0 / '+member+' / '+key,
                    display=label, references=[editor['source']])
    workbench = json.loads((ROOT/'naming/workbench-roles.json').read_text())
    for language, entries in workbench.items():
        for role, word in entries.items():
            if terms[language][role]['status']=='untranslated':
                propose(terms[language], role, word, 'WorldOS function proposal 2026-12-01; naming/workbench-roles.json')
    desktop = json.loads((ROOT/'naming/desktop-terms.json').read_text())
    for language, entries in desktop['languages'].items():
        for role, (label, origin) in entries.items():
            if terms[language][role]['status'] != 'untranslated':
                continue
            word = re.sub('_+', '_', ''.join(c if ('a'+c).isidentifier() else '_' for c in label)).strip('_')
            if origin in desktop['wikidata_revisions']:
                source = 'Wikidata ' + origin
                ref = 'https://www.wikidata.org/wiki/Special:PermanentLink/' + str(desktop['wikidata_revisions'][origin])
            else:
                source = 'GTK 3.24.43 / ' + origin
                ref = desktop['gtk']
            propose(terms[language], role, word, source, display=label, references=[ref])
    for language, verb, origin, reference in (
        ('fr', 'ouvrir', 'Old French obrir, from reconstructed popular Latin *operire, a variant of Latin aperire.',
         'https://www.cnrtl.fr/etymologie/ouvrir'),
        ('es', 'abrir', 'From Latin aperīre.', 'https://dle.rae.es/abrir'),
    ):
        row = terms.get(language, {}).get('open', {})
        if row.get('identifier') == verb:
            row.update(historical_stem=verb, stem_origin=origin, references=[reference],
                       etymology_review='lexeme checked', native_review='pending')
    return terms



