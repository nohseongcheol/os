#!/usr/bin/env python3
"""Join direct PanLex meanings to precise kernel concepts; keep the original spelling and meaning ID."""
import argparse
from collections import Counter, defaultdict
import csv
import json
from pathlib import Path
import re
import unicodedata

ROOT=Path(__file__).resolve().parents[1]
REVISION='0422f0e60f39a5ed9306ee637555789fdc5b5837'
# Several general-language English labels have unrelated meanings. Require a
# Korean meaning witness on the same record. In particular "second" has two roles.
KOREAN={'하나':['일','하나','1'], '둘':['이','둘','2'], '셋째':['세 번째','셋째','제삼'],
        '넷째':['네 번째','넷째'], '다섯째':['다섯 번째','다섯째'], '둘째':['두 번째','둘째'],
        '첫째':['첫 번째','첫째'], '위치':['위치','장소'], '색':['색','색깔','빛깔'],
        '가운데':['가운데','중앙','중심'],'크기':['크기','사이즈'],'너비':['너비','폭'],
        '낱말':['낱말','단어'],'글':['글','텍스트'],'량':['수량','양'],'최대':['최대','최댓값'],
        '최소':['최소','최솟값'],'왼쪽':['왼쪽','좌측'],'오른쪽':['오른쪽','우측'],
        '행':['행','가로줄'],'열':['열','세로줄'],'기호':['기호','부호'],'자료':['자료','데이터'],
        '원':['원','동그라미'],'원문':['소스 코드','소스코드','원시 코드'],'사각형':['직사각형'],
        '설명':['설명','기술'],'뜻':['뜻','의미'],'까닭':['까닭','원인'],'이유':['이유','까닭'],
        '제목':['제목','표제'],'정수':['정수'],'처리':['처리'],'용량':['용량','수용량']}
# These diagnostic spellings indicate a phonetic transcription. Neither the
# accent-stripped column nor English transliterations are used for identifiers.
TRANSCRIPTION=re.compile(r'[ˈˌːˑʲʷʰˠˤ͜͡\[\]~/\\=+]|[A-Za-z][0-9]|[0-9][A-Za-z]')
def rows(path):
    with path.open('rb') as stream:
        assert stream.readline().strip().split(b'\t')==[b'id',b'langvar',b'txt',b'txt_degr',b'meaning',b'langvar_uid']
        for line in stream:
            columns=line.rstrip(b'\r\n').split(b'\t')
            if len(columns)==6:
                yield columns[2],columns[4],columns[5]

def collect(directory,baseline):
    with (ROOT/'native/inputs/kernel-semantic-concepts.tsv').open() as f:
        roles=list(csv.DictReader(f,delimiter='\t'))
    english=defaultdict(list); korean=defaultdict(set)
    for r in roles:
        word=r['lemma'].casefold();role=r['original']
        english[word.encode()].append((role,r['evidence']))
        for synonym in KOREAN.get(role,[role]):
            korean[synonym.encode()].add(role)
    witnesses=defaultdict(set)
    for word,meaning,variety in rows(directory/'kor.tsv'):
        if word in korean:
            witnesses[meaning].update(korean[word])
    meanings=defaultdict(set)
    for word,meaning,variety in rows(directory/'eng.tsv'):
        if variety!=b'eng-000' or len(word)>55:
            continue
        for role,kind in english.get(word.lower(),()):
            if kind=='technical' or role in witnesses.get(meaning,()):
                meanings[meaning].add(role)
    # A source meaning that fits two incompatible kernel concepts (e.g. both
    # 'cause' and 'reason') is not independently sufficient evidence for either.
    concepts={m:next(iter(roles)) for m,roles in meanings.items() if len(roles)==1}
    iso=json.loads(Path('/usr/share/iso-codes/json/iso_639-3.json').read_text())['639-3']
    tags={r['alpha_3']:r.get('alpha_2',r['alpha_3']) for r in iso}
    with baseline.open() as f:
        targets={r['language'].split('_')[0] for r in csv.DictReader(f,delimiter='\t') if int(r['korean_identifiers']) and
                 r['layer']=='native' and r['language'] not in ('ko','und') and r['edition'].split('/')[1]!='KOR'}
    localized={}
    for path in sorted(directory.glob('*.tsv')):
        language=tags.get(path.stem,path.stem)
        if language not in targets:
            continue
        candidates=defaultdict(lambda:defaultdict(dict))
        for word,meaning,variety in rows(path):
            if meaning not in concepts or len(word)>110:
                continue
            form=unicodedata.normalize('NFC',word.decode().strip())
            if not form or TRANSCRIPTION.search(form) or any(c.isdigit() for c in form):
                continue
            if not all(c.isalpha() or unicodedata.category(c).startswith('M') or c in " ’ʼ'-" for c in form):
                continue
            if not re.search(rb'[\x80-\xff]',word) and re.search('[a-z][A-Z]',form):
                continue
            role=concepts[meaning]
            candidates[role][form][meaning]=(variety==path.stem.encode()+b'-000',variety.decode())
        result={}
        for role,forms in candidates.items():
            # Every candidate is directly denoted by a source meaning. Prioritize
            # corroboration and the principal variety, retaining alternatives for distinct scripts.
            ranked=[]
            for form,records in forms.items():
                primary=sum(1 for p,v in records.values() if p)
                chosen=max(records,key=lambda k:(records[k][0],k in witnesses,-int(k)))
                evidence=[int(m) for m in sorted(records,key=int)[:5]]
                ranked.append(((-len(records),-primary,len(form.split()),form.casefold(),form),
                               [form,int(chosen),records[chosen][1],evidence]))
            result[role]=[entry for score,entry in sorted(ranked)[:12]]
        if result:localized[language]=result
    return {'revision':REVISION,'languages':localized}

def main():
    p=argparse.ArgumentParser(description=__doc__);p.add_argument('directory',type=Path)
    p.add_argument('output',type=Path);p.add_argument('--baseline',type=Path,default=ROOT/'verification/korean-names-after.tsv')
    args=p.parse_args();data=collect(args.directory,args.baseline)
    args.output.write_text(json.dumps(data,ensure_ascii=False,sort_keys=True)+'\n')
    print(len(data['languages']),'languages with direct source meanings')
if __name__=='__main__':main()
