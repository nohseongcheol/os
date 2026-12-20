#!/usr/bin/env python3
import errno
import hashlib
import json
from pathlib import Path
import re
import shutil
import xml.etree.ElementTree as ET
from archive_naming import edition_tools
from posix_interface import entry_names, header as posix_header
from naming_review import COPYRIGHT, matches_owned, review
ROOT=Path(__file__).resolve().parents[1]
PENDING={}

def write(path,text,old,hashes):
    data=text.encode('utf-8') if isinstance(text,str) else text
    if path.suffix=='.java' and (ROOT/'templates/Demo.java').read_bytes().startswith(COPYRIGHT):
        data=COPYRIGHT+data.replace(COPYRIGHT,b'',1)
    relative=str(path.relative_to(ROOT))
    if path.name=='Makefile' and path.is_file() and '\n# WORLDOS_NATIVE_JAVA\n' in path.read_text():
        # Preserve the native generator's edition-specific Make variable spelling.
        current_make = path.read_text()
        variable = re.match(r'([^\s]+) \?= python3$', current_make, re.M)
        if variable:
            data = data.replace(b'PYTHON', variable[1].encode())
        suffix=current_make.split('\n# WORLDOS_NATIVE_JAVA\n',1)[1]
        data+=('\n# WORLDOS_NATIVE_JAVA\n'+suffix).encode()
    if path.exists():
        current=hashlib.sha256(path.read_bytes()).hexdigest()
        if path.read_bytes()==data:
            hashes[relative]=current
            return
        if not matches_owned(path.read_bytes(),old.get(relative)):
            raise SystemExit('Preserving user edit; generation stopped: '+relative)
    PENDING[path]=data
    hashes[relative]=hashlib.sha256(data).hexdigest()

def main():
    terms=json.loads((ROOT/'naming/terms.json').read_text(encoding='utf-8'))
    concepts=json.loads((ROOT/'naming/concepts.json').read_text(encoding='utf-8'))
    inputs=json.loads((ROOT/'naming/input-methods.json').read_text(encoding='utf-8'))
    countries=json.loads((ROOT/'naming/countries.json').read_text())['3166-1']
    territories={x.get('type'):x for x in ET.parse(str(ROOT/'vendor/cldr48-supplementalData.xml')).findall('.//territoryInfo/territory')}
    previous=ROOT/'naming/generated-files.json';old=json.loads(previous.read_text()) if previous.exists() else {};hashes={};editions=[];former_directories=set()
    templates={name:(ROOT/'templates'/name).read_text() for name in ['Workspace.java.in','FileAPI.java.in']}
    archive=(ROOT/'tools/archive.py').read_text()
    launcher=(ROOT/'tools/edition.py').read_text()
    for country in sorted(countries,key=lambda x:x['alpha_3']):
        code=country['alpha_3'];territory=territories.get(country['alpha_2']);languages=list(territory) if territory is not None else []
        # Uninhabited territories / missing population data use an explicitly undetermined interface.
        if not languages: languages=[ET.Element('languagePopulation',{'type':'und','populationPercent':'0'})]
        for language in languages:
            lang=language.get('type');dictionary=terms.get(lang,terms['en']);symbols={k:v['identifier'] for k,v in dictionary.items()}
            root=ROOT/'country'/code/lang;package='worldos.'+code+'.l_'+lang.replace('-','_')
            for role in ('directory','source'):
                prior = dictionary[role].get('native_source_term', {}).get('identifier')
                if prior and prior != symbols[role] and prior.isidentifier():
                    former_directories.add(root/prior)
            sources=[]
            for template,key in [('Workspace.java.in','workspace'),('FileAPI.java.in','api')]:
                content=re.sub(r'__(\w+)__',lambda m:symbols[m.group(1)],templates[template])
                filename=symbols['source']+'/'+symbols[key]+'.java';sources.append(filename)
                write(root/filename,'package '+package+';\n'+content,old,hashes)
            labels={k:v['text'].replace('\n',' ') for k,v in dictionary.items()}
            labels.update(identity=code+'/'+lang,locale=lang.replace('_','-'),help='javac / java / jar / gcc · UTF-8 · '+package+'.'+symbols['api'])
            messagefile=symbols['messages']+'.properties'
            write(root/messagefile,''.join(k+'='+v.replace('\\','\\\\')+'\n' for k,v in sorted(labels.items())),old,hashes)
            examplefolder=symbols['directory']
            sample=re.sub(r'__(\w+)__',lambda m:symbols[m.group(1)],(ROOT/'templates/Demo.java').read_text())
            write(root/examplefolder/(symbols['source']+'.java'),sample,old,hashes)
            header='posix-'+code+'/'+symbols['api']+'.h'
            write(root/header,posix_header(symbols),old,hashes)
            missing=[k for k,v in dictionary.items() if v['status']=='untranslated']
            if lang=='und':missing=list(dictionary)
            info={'country':code,'country_alpha2':country['alpha_2'],'country_name':country['name'],'language':lang,
                  'official_status':language.get('officialStatus','population-listed'),'population_percent':language.get('populationPercent'),
                  'main':package+'.'+symbols['workspace'],'sources':sources,'messages':messagefile,'examples':examplefolder,'posix':header,'identifiers':symbols,'posix_identifiers':entry_names(symbols),
                  'untranslated':missing,'native_review':'pending','independent_sources':True,'runtime':'Linux / Alpine 3.24 / OpenJDK 25'}
            info['input_method']=inputs.get(lang,{'engine':'keyboard-us','source':'Fallback','review':'pending'})
            write(root/'edition.json',json.dumps(info,ensure_ascii=False,indent=2)+'\n',old,hashes)
            write(root/(symbols['name']+'.json'),json.dumps(dictionary,ensure_ascii=False,indent=2)+'\n',old,hashes)
            write(root/(symbols['label']+'.json'),json.dumps(concepts,ensure_ascii=False,indent=2)+'\n',old,hashes)
            for tool,body in edition_tools(lang,archive,launcher).items(): write(root/tool,body,old,hashes)
            write(root/'ip_config.py',(ROOT/'tools/ip_config.py').read_bytes(),old,hashes)
            write(root/'Makefile','PYTHON ?= python3\n.PHONY: build run\nbuild:\n\t$(PYTHON) edition.py build\nrun:\n\t$(PYTHON) edition.py run\n'
                  '\n.PHONY: clean\nclean:\n'
                  '\t# Keep the persistent guest data disk and its lock.\n'
                  '\t@if test -d build; then \\\n'
                  '\t\tfind build -mindepth 1 -maxdepth 1 ! -name data.ext4 ! -name data.ext4.lock -exec rm -rf -- {} +; \\\n'
                  '\tfi\n',old,hashes)
            editions.append(dict(info,path=str(root.relative_to(ROOT))))
    # Preflight every destination before changing any edition source.
    for path,data in PENDING.items():
        path.parent.mkdir(parents=True,exist_ok=True)
        path.write_bytes(data)
        native_manifest=path.parent/'native-generated.json'
        if path.name=='Makefile' and native_manifest.is_file():
            native_hashes=json.loads(native_manifest.read_text());native_hashes['Makefile']=hashlib.sha256(data).hexdigest()
            native_manifest.write_text(json.dumps(native_hashes,ensure_ascii=False,indent=2)+'\n')
    (ROOT/'editions.json').write_text(json.dumps(editions,ensure_ascii=False,indent=2)+'\n',encoding='utf-8')
    for relative,digest in old.items():
        path=ROOT/relative
        if relative not in hashes and path.is_file() and matches_owned(path.read_bytes(),digest):
            path.unlink()
    for folder in former_directories:
        # A renamed source/example directory may contain independent user files.
        if not folder.is_dir() or folder.is_symlink(): continue
        try: folder.rmdir()
        except OSError as exc:
            if exc.errno not in (errno.ENOENT, errno.ENOTEMPTY, errno.EEXIST): raise
    previous.write_text(json.dumps(hashes,ensure_ascii=False,indent=2)+'\n',encoding='utf-8')
    report={'countries':len(countries),'editions':len(editions),'languages':len({e['language'] for e in editions}),
            'editions_without_english_fallback':sum(not e['untranslated'] for e in editions),'native_review_complete':0,
            'source':'CLDR 48 territoryInfo, all listed languages; ISO 3166-1 countries and territories'}
    reviewed=review()
    report['operation_naming_languages']=sum(any('native_source_term' in item for item in rows.values()) for rows in terms.values())
    report['operation_naming_terms']=sum('native_source_term' in item for rows in terms.values() for item in rows.values())
    edition_languages={e['language'] for e in editions}
    active_rows=[terms[language] for language in edition_languages]
    report['edition_languages_with_operation_proposals']=sum(any('native_source_term' in item for item in rows.values()) for rows in active_rows)
    report['operation_proposals_in_edition_languages']=sum('native_source_term' in item for rows in active_rows for item in rows.values())
    report['untranslated_concepts_in_edition_languages']=sum(item['status']=='untranslated' for rows in active_rows for item in rows.values())
    report.update(functional_review_languages=len(reviewed['languages']),
                  functional_roles_reviewed=sum(len(v['terms']) for v in reviewed['languages'].values()),
                  untranslated_concepts=sum(v['status']=='untranslated' for rows in terms.values() for v in rows.values()),
                  all_language_etymologies_verified=False)
    (ROOT/'naming/coverage.json').write_text(json.dumps(report,indent=2)+'\n');print(json.dumps(report,indent=2))
if __name__=='__main__':main()
