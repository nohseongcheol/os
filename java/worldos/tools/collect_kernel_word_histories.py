#!/usr/bin/env python3
"""Extract attested native lemmata and explicit word histories from a Wiktextract JSONL stream."""
import argparse
from collections import defaultdict
import csv
import gzip
import json
from pathlib import Path
import re
import sys

ROOT=Path(__file__).resolve().parents[1]
# Use only unambiguous short dictionary glosses in the reverse direction.
# The same spelling can belong to unrelated entries or etymology sections.
GLOSSES={
    '이름':('noun','name'), '길이':('noun','length'), '너비':('noun','width|breadth'),
    '높이':('noun','height'), '색':('noun','color|colour'), '위치':('noun','position|location'),
    '언어':('noun','language'), '정수':('noun','integer|whole number'),
    '글쇠판':('noun','computer keyboard'), '화소':('noun','pixel'), '밀리초':('noun','millisecond'),
    '바이트':('noun','byte'), '비트':('noun','binary digit'), '초':('noun','second (unit of time)'),
    '암호':('noun','password'), '거리':('noun','distance'), '속도':('noun','speed|velocity'),
    '가운데':('noun','middle|midpoint'), '첫째':('adj,num','first'), '둘째':('adj,num','second'),
    '셋째':('adj,num','third'), '넷째':('adj,num','fourth'), '다섯째':('adj,num','fifth'),
    '하나':('num','one|one (1)'), '둘':('num','two|two (2)'), '덧셈':('noun','addition (arithmetic)'),
    '최대':('noun','maximum'), '최소':('noun','minimum'), '크기':('noun','size'),
    '파일명':('noun','filename|file name'), '변수':('noun','variable (computing)'),
    '문자열':('noun','string of characters|character string'), '창':('noun','window (computing)'),
    '하드웨어':('noun','computer hardware'), '컴파일러':('noun','compiler (computing)|computer program that compiles source code'),
    '사각형':('noun','rectangle'), '실패':('noun','failure'), '성공':('noun','success'),
    '이유':('noun','reason'), '까닭':('noun','cause'), '결과':('noun','result'),
    '예제':('noun','example'), '접두':('noun','prefix'), '나라':('noun','country'),
    '환경':('noun','environment'), '정보':('noun','information'), '계산':('noun','calculation'),
    '동작':('noun','action'), '목표':('noun','goal|objective'), '모양':('noun','shape'),
    '치수':('noun','dimensions'), '단어':('noun','word'), '조각':('noun','fragment'),
    '대상':('noun','target'), '규칙':('noun','rule'), '뜻':('noun','meaning'),
    '내용':('noun','content|contents'), '수량':('noun','quantity'), '종류':('noun','kind|type'),
    '방향':('noun','direction'), '원점':('noun','origin (of coordinates)'),
    '합':('noun','sum (arithmetic)'), '단계':('noun','stage|phase'), '회전':('noun','rotation'),
    '정의':('noun','definition'), '계층':('noun','layer'), '도움':('noun','help|assistance'),
    '표기':('noun','notation'), '후보':('noun','candidate'), '경계':('noun','boundary'),
    '조건':('noun','condition'), '현황':('noun','status'), '소유자':('noun','owner'),
    '그림':('noun','drawing'), '규격':('noun','standard (technical specification)'),
    '번호':('noun','index number'), '좌표':('noun','coordinate|coordinates'),
    '통신':('noun','communication'), '기계':('noun','machine'), '채널':('noun','communication channel'),
    '창구':('noun','network port'), '전문':('noun','datagram'), '가닥':('noun','thread (computing)'),
    '힙':('noun','heap memory'), '명령해석기':('noun','command interpreter|command shell'),
    '프로세스':('noun','process (computing)'), '화면':('noun','display screen|computer screen'),
    '화상':('noun','bitmap'), '확장':('noun','extension'), '기호':('noun','symbol'),
    '기억':('noun','computer memory'), '단말':('noun','computer terminal')
}
REJECT={'archaic','obsolete','dated','rare','literary','historical','abbreviation','initialism',
        'slang','vulgar','alternative','form-of','alt-of','romanization','transliteration','dialectal'}
RELATIONS={'inh':'inherited','inherited':'inherited','bor':'borrowed','borrowed':'borrowed',
           'lbor':'learned borrowing','learned borrowing':'learned borrowing','der':'derived','derived':'derived'}

def origin(entry):
    etymology=entry.get('etymology_text','')
    if not etymology or re.search(r'\b(perhaps|uncertain|possibly|disputed|unclear|unconfirmed|probably|unknown|speculative)\b',etymology,re.I):
        return None
    for template in entry.get('etymology_templates',()):
        kind=template['name'].lower().rstrip('+')
        args=template.get('args',{})
        if args.get('1')!=entry['lang_code']:
            continue
        if kind in ('etymon','ety'):
            kind=args.get('2','').lstrip(':')
            if '4' in args:
                continue
            code,sep,form=args.get('3','').partition(':')
            form=form.partition('<')[0]
            if not sep:
                continue
        else:
            code,form=args.get('2',''),args.get('3','')
        if kind in RELATIONS and re.fullmatch(r'[a-z][a-z0-9-]*',code) and form and len(form)<80 and not re.search(r'[<>/|{}\[\],?~]',form):
            return [RELATIONS[kind],code,form]
    return None

def extract(stream, catalog, target_tags):
    targets={t.split('_')[0] for t in target_tags}-{'ko','und','en'}
    vocabulary=defaultdict(lambda:defaultdict(set))
    for tag,words in catalog['languages'].items():
        for role,(word,*_) in words.items():
            vocabulary[tag.split('_')[0]][word.casefold()].add(role)
    glosses=defaultdict(list)
    for role,(types,labels) in GLOSSES.items():
        for pos in types.split(','):
            for label in labels.split('|'):
                glosses[pos,label].append(role)
    quoted=b'|'.join(re.escape(label.encode()) for _,label in sorted(glosses))
    gate=re.compile(rb'"glosses": \["(?:'+quoted+rb')\.?["(]',re.I)
    language=re.compile(rb'"lang_code": "([a-z-]+)"')
    header=re.compile(rb'"word": "((?:\\.|[^"\\])*)", "lang": "[^"]*", "lang_code": "([a-z-]+)"')
    selected=defaultdict(dict)
    historical=defaultdict(lambda: defaultdict(set))
    targets_b={t.encode() for t in targets}
    for line in stream:
        match=header.search(line)
        if not match or match[2] not in targets_b:
            continue
        code=match[2].decode()
        word=match[1].decode()
        if '\\' in word:
            word=json.loads('"'+word+'"')
        known=word.casefold() in vocabulary[code]
        if not known and not gate.search(line):
            continue
        entry=json.loads(line)
        if entry.get('lang_code')!=code or entry.get('word')!=word or len(word)>55:
            continue
        if entry.get('pos') not in ('noun','adj','num'):
            continue
        history=origin(entry)
        if known:
            # Keep a general word history only if every nominal/adjectival
            # homograph in the corpus has the same explicitly supported origin.
            historical[code][word.casefold()].add(tuple(history or ()))
        for sense in entry.get('senses',()):
            if REJECT.intersection(sense.get('tags',())) or sense.get('form_of') or sense.get('alt_of') or sense.get('raw_tags'):
                continue
            for gloss in sense.get('glosses',()):
                for role in glosses.get((entry['pos'],gloss.strip().lower().rstrip('.')),()):
                    if word.startswith(('-', '*')) or word.endswith('-'):
                        continue
                    ci=selected[code].setdefault(role,{})
                    old=ci.get(word)
                    if old is None:
                        ci[word]=[word,entry['lang'],history]
                    elif old[2]!=history:
                        old[2]=None
    histories={code:{word:list(next(iter(candidates))) for word,candidates in words.items()
                     if len(candidates)==1 and next(iter(candidates))}
               for code,words in historical.items()}
    direct={code:{role:sorted(words.values(),key=lambda x:(not bool(x[2]),x[0][:1].isupper(),len(x[0].split()),x[0]))
                  for role,words in roles.items()} for code,roles in selected.items()}
    return {'direct':direct,'histories':histories}

def main():
    p=argparse.ArgumentParser(description=__doc__)
    p.add_argument('corpus',help='gzipped Wiktextract JSONL or - for uncompressed stdin')
    p.add_argument('output',type=Path)
    p.add_argument('--catalog',type=Path,default=ROOT/'naming/native-dictionary-terms.json')
    args=p.parse_args()
    with (ROOT/'verification/korean-names-after.tsv').open() as f:
        tags={r['language'] for r in csv.DictReader(f,delimiter='\t') if r['layer']=='native' and int(r['korean_identifiers'])}
    with (sys.stdin.buffer if args.corpus=='-' else gzip.open(args.corpus,'rb')) as stream:
        data=extract(stream,json.loads(args.catalog.read_text()),tags)
    args.output.write_text(json.dumps(data,ensure_ascii=False,sort_keys=True)+'\n')
    print(len(data['direct']),'languages with reverse dictionary entries')
if __name__=='__main__':
    main()
