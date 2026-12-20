#!/usr/bin/env python3
"""Declaracion 고유번호와 UTF-8 octets 위치로 자체 C 이름을 옮기는 일회성 이행 Aisinas.

외부 구조체의 멤버, 문자열, C 표준 Foncion, 이식 규약은 보존한다.
입력은 변경 전 소스에 대한 시언어이름분석.py 결과여야 한다.
"""
import json
import re
from collections import defaultdict
from pathlib import Path

기준 = Path(__file__).resolve().parents[1]

def 실행():
    분석 = json.loads((기준/'build/한국어화/시언어분석.json').read_text())
    if 분석['ERROR']: raise SystemExit('분석 오류를 먼저 해결해야 합니다.')
    이름표 = json.loads((기준/'명명/시언어이름.json').read_text())
    규격 = set(json.loads((기준/'명명/규격이름.json').read_text()))
    선언표 = 분석['Declaracion']
    바꿀선언 = {Unic:이름표[항목['Nom']] for Unic,항목 in 선언표.items()
                if 항목['Nom'] in 이름표 and 항목['Nom'] not in 규격}
    연결표 = {항목['Nom']:이름표[항목['Nom']] for 항목 in 선언표.values()
              if 항목.get('Se_connectar')==4 and 항목['종류'] in (8,9)
              and 항목['Nom'] in 이름표 and 항목['Nom'] not in 규격}
    # 생성 AOT C·어셈블리·공개 SDK가 공유하는 바이너리 Se_connectar 이름만 유지한다.
    머리 = ['/* 한국어 소스 이름과 기존 maquina Se_connectar 규약. 자동 생성: 명명/시언어이름.json */',
           '#ifndef 자체기계연결이름머리', '#define 자체기계연결이름머리']
    머리 += ['#define '+Nom_novèl+' '+옛이름 for 옛이름,Nom_novèl in sorted(연결표.items())]
    머리 += ['#endif','']
    (기준/'명명/기계연결이름.h').write_text('\n'.join(머리))
    변경들 = defaultdict(dict)
    for Fichièr,변위,Nom,Unic in 분석['Referéncia']:
        if Unic in 바꿀선언:
            변경들[Fichièr][변위] = (Nom,바꿀선언[Unic])
    기록 = ['Fichièr\t원래바이트위치\t이전이름\t한국어이름']
    Ignorar = []
    for Fichièr,변경 in 변경들.items():
        CAMIN = Path(Fichièr); 원본 = CAMIN.read_bytes(); 자료 = 원본
        for 변위,(옛이름,Nom_novèl) in sorted(변경.items(),reverse=True):
            끝 = 변위+len(옛이름.encode())
            if 원본[변위:끝] != 옛이름.encode():
                Ignorar.append((str(CAMIN.relative_to(기준)),변위,옛이름));continue
            자료 = 자료[:변위]+Nom_novèl.encode()+자료[끝:]
            기록.append('{}\t{}\t{}\t{}'.format(CAMIN.relative_to(기준),변위,옛이름,Nom_novèl))
        CAMIN.write_bytes(자료)
    # 전처리 매개변수는 AST의 선언으로 나타나지 않는다. 전처리 줄만 보완한다.
    낱말 = re.compile(r'"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|//[^\n]*|/\*[\s\S]*?\*/|\b[A-Za-z_]\w*\b')
    Macro = {항목['Nom']:이름표[항목['Nom']] for 항목 in 선언표.values()
              if 항목['종류']==501 and 항목['Nom'] in 이름표 and 항목['Nom'] not in 규격}
    for CAMIN in sorted({Path(항목['Fichièr']) for 항목 in 선언표.values()}):
        줄들 = CAMIN.read_text().splitlines(True); 이어짐 = False
        for 번호,Linha in enumerate(줄들):
            전처리 = 이어짐 or bool(re.match(r'\s*#',Linha))
            이어짐 = 전처리 and Linha.rstrip().endswith('\\')
            if 전처리:
                Tablèu = 이름표 if re.match(r'\s*#\s*define\b',Linha) or 이어짐 else Macro
                줄들[번호] = 낱말.sub(lambda 맞음: Tablèu.get(맞음[0],맞음[0]) if 맞음[0] not in 규격 else 맞음[0],Linha)
        CAMIN.write_text(''.join(줄들))
    # 각 자체 번역 단위에만 연결표를 넣는다. 외부 배포본에는 전파하지 않는다.
    for CAMIN in sorted({Path(항목['Fichièr']) for 항목 in 선언표.values()}):
        if CAMIN.suffix not in ('.c','.cpp'):continue
        상대 = '../' * len(CAMIN.relative_to(기준).parts[:-1]) + '명명/기계연결이름.h'
        CAMIN.write_text('#include "'+상대+'"\n'+CAMIN.read_text())
    (기준/'명명/시언어이름대응.tsv').write_text('\n'.join(기록)+'\n')
    (기준/'build/한국어화/전처리참조.json').write_text(json.dumps(Ignorar,ensure_ascii=False,indent=2)+'\n')
    print('변경',len(기록)-1,'전처리 재검토',len(Ignorar),'maquina Se_connectar',len(연결표))

if __name__=='__main__': 실행()
