#!/usr/bin/env python3
"""Match written dictionary entries and documented historical forms to implementation roles."""
import argparse
from collections import defaultdict
import csv
import json
from pathlib import Path
import re
import unicodedata

REPOS={'acd':('lexibank/acd','16085f25f14b43878d3d84d484ee1092f9e40335'),
       'wold':('lexibank/wold','1df62b9bdc7292b35982aea49b4d5bd1951f6f3e'),
       'ids':('intercontinental-dictionary-series/ids','bf6c9f8c7d25c15e61e338f3ed29ae46b844c0f8')}
ROLES={'ONE':'하나','TWO':'둘','FIRST':'첫째','SECOND':'둘째','THIRD':'셋째','FOURTH':'넷째','FIFTH':'다섯째',
       'TIME':'시간','COLOR':'색','NAME':'이름','BOUNDARY':'경계','LANGUAGE':'언어','WORD':'단어','SIZE':'크기',
       'HEIGHT':'높이','WIDTH':'너비','LENGTH':'길이','DISTANCE':'거리','MEANING':'뜻','SHAPE':'모양','NUMBER':'수',
       'MIDDLE':'가운데','LEFT':'왼쪽','RIGHT':'오른쪽','POSITION':'위치','DIRECTION':'방향','REASON':'이유','OWNER':'소유자'}
DIRECT={k.lower():v for k,v in ROLES.items()}
DIRECT.update({'colour':'색','a name':'이름','length (of an object)':'길이','two (numeral)':'둘','one (numeral)':'하나'})
def collect(prefix,catalog):
    def rows(pkg,table):
        path=Path(str(prefix)+pkg+'-'+table+'.csv')
        with path.open(encoding='utf-8',newline='') as f:
            yield from csv.DictReader(f)
    codes={r['alpha_3']:r.get('alpha_2',r['alpha_3']) for r in json.loads(Path('/usr/share/iso-codes/json/iso_639-3.json').read_text())['639-3']}
    words=defaultdict(lambda:defaultdict(set))
    for tag,entries in catalog['languages'].items():
        for role,entry in entries.items():
            words[tag.split('_')[0]][role].add(unicodedata.normalize('NFC',entry[0]).casefold())
    additions=defaultdict(lambda:defaultdict(list))
    origins=defaultdict(lambda:defaultdict(list))
    for pkg,(repo,revision) in REPOS.items():
        languages={r['ID']:r for r in rows(pkg,'languages')}
        params={r['ID']:(DIRECT.get(r['Name'].strip().lower()) if pkg=='acd' else ROLES.get(r['Concepticon_Gloss'])) for r in rows(pkg,'parameters')}
        borrowers=defaultdict(list);cognates=defaultdict(set);sets={}
        if pkg=='wold':
            for b in rows(pkg,'borrowings'):
                if b['Source_relation']=='immediate' and b['Source_certain']=='yes' and b['Source_word'] and b['Source_languoid']:
                    borrowers[b['Target_Form_ID']].append(b)
        if pkg=='acd':
            for s in rows(pkg,'cognatesets'):
                proto=re.match(r"([A-Z]+) (\*[^']+?) '",s['Name'])
                if proto and s['Doubt'] in ('','false') and s['Etymon_ID']:
                    sets[s['ID']]=[proto[1],proto[2],s['Etymon_ID']]
            for c in rows(pkg,'cognates'):
                if c['Doubt']=='false' and c['Cognate_Detection_Method']=='expert' and c['Cognateset_ID'] in sets:
                    cognates[c['Form_ID']].add(c['Cognateset_ID'])
        for e in rows(pkg,'forms'):
            role=params.get(e['Parameter_ID'])
            if not role:continue
            lang=languages[e['Language_ID']]
            code=codes.get(lang['ISO639P3code'])
            if not code or lang.get('Is_Proto')=='true':continue
            if pkg=='ids' and lang['Representations'].split(';')[0] not in ('Standard','StandardOrth','StandardOrthTone'):continue
            if pkg=='acd' and (e['Sic']=='true' or e['Doubt']=='true' or e.get('Loan')=='true'):continue
            written=e.get('original_script') or e['Form']
            word=unicodedata.normalize('NFC',written.strip())
            if not word or len(word)>55:continue
            known=word.casefold() in words[code][role]
            # The comparative sources also contain phonemic representations.
            # Use a new spelling only in a field marked as the original or standard writing system.
            if pkg=='ids' or e.get('original_script'):
                additions[code][role].append([word,pkg+'/'+e['ID']])
            if not known:continue
            if pkg=='acd' and len(cognates[e['ID']])==1:
                proto,form,entry=sets[next(iter(cognates[e['ID']]))]
                origin={'relation':'cognate in reconstructed set','language':proto,'form':form,
                        'etymon_id':entry,'reference':'https://github.com/'+repo+'/blob/'+revision+'/cldf/cognatesets.csv'}
            elif pkg=='wold' and e['Borrowed'].startswith('1.') and len(borrowers[e['ID']])==1:
                b=borrowers[e['ID']][0]
                origin={'relation':'documented borrowing','language':b['Source_languoid'],'form':b['Source_word'],
                        'reference':'https://wold.clld.org/word/'+e['Word_ID']}
            else:continue
            origins[code][role].append([word,origin])
    return {'languages':additions,'histories':origins,'releases':{p:'https://github.com/'+r+'/tree/'+rev+'/cldf' for p,(r,rev) in REPOS.items()}}
if __name__=='__main__':
    p=argparse.ArgumentParser(description=__doc__);p.add_argument('prefix',type=Path);p.add_argument('catalog',type=Path);p.add_argument('output',type=Path);a=p.parse_args()
    result=collect(a.prefix,json.loads(a.catalog.read_text()));a.output.write_text(json.dumps(result,sort_keys=True,ensure_ascii=False)+'\n')
    print(len(result['languages']),'written dictionaries;',len(result['histories']),'languages with independently attested histories')
