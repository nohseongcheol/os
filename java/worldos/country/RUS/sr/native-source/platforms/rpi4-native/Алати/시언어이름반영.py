#!/usr/bin/env python3
"""Проглас 고유번호와 UTF-8 бајт 위치로 자체 C 이름을 옮기는 일회성 이행 Алати.

외부 구조체의 멤버, 문자열, C 표준 Функција, 이식 규약은 보존한다.
입력은 변경 전 소스에 대한 시언어이름분석.py 결과여야 한다.
"""
import json
import re
from collections import defaultdict
from pathlib import Path

기준 = Path(__file__).resolve().parents[1]

def 실행():
    분석 = json.loads((기준/'build/한국어화/시언어분석.json').read_text())
    if 분석['ГРЕШКА']: raise SystemExit('분석 오류를 먼저 해결해야 합니다.')
    이름표 = json.loads((기준/'명명/시언어이름.json').read_text())
    규격 = set(json.loads((기준/'명명/규격이름.json').read_text()))
    선언표 = 분석['Проглас']
    바꿀선언 = {고유:이름표[항목['Назив']] for 고유,항목 in 선언표.items()
                if 항목['Назив'] in 이름표 and 항목['Назив'] not in 규격}
    연결표 = {항목['Назив']:이름표[항목['Назив']] for 항목 in 선언표.values()
              if 항목.get('Повежи_се')==4 and 항목['종류'] in (8,9)
              and 항목['Назив'] in 이름표 and 항목['Назив'] not in 규격}
    # 생성 AOT C·어셈블리·공개 SDK가 공유하는 바이너리 Повежи_се 이름만 유지한다.
    머리 = ['/* 한국어 소스 이름과 기존 기계 Повежи_се 규약. 자동 생성: 명명/시언어이름.json */',
           '#ifndef 자체기계연결이름머리', '#define 자체기계연결이름머리']
    머리 += ['#define '+Ново_име+' '+옛이름 for 옛이름,Ново_име in sorted(연결표.items())]
    머리 += ['#endif','']
    (기준/'명명/기계연결이름.h').write_text('\n'.join(머리))
    변경들 = defaultdict(dict)
    for Датотека,변위,Назив,고유 in 분석['Референца']:
        if 고유 in 바꿀선언:
            변경들[Датотека][변위] = (Назив,바꿀선언[고유])
    기록 = ['Датотека\t원래바이트위치\t이전이름\t한국어이름']
    Занемари = []
    for Датотека,변경 in 변경들.items():
        ПУТАЊА = Path(Датотека); 원본 = ПУТАЊА.read_bytes(); податак = 원본
        for 변위,(옛이름,Ново_име) in sorted(변경.items(),reverse=True):
            끝 = 변위+len(옛이름.encode())
            if 원본[변위:끝] != 옛이름.encode():
                Занемари.append((str(ПУТАЊА.relative_to(기준)),변위,옛이름));continue
            податак = податак[:변위]+Ново_име.encode()+податак[끝:]
            기록.append('{}\t{}\t{}\t{}'.format(ПУТАЊА.relative_to(기준),변위,옛이름,Ново_име))
        ПУТАЊА.write_bytes(податак)
    # 전처리 매개변수는 AST의 선언으로 나타나지 않는다. 전처리 줄만 보완한다.
    낱말 = re.compile(r'"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|//[^\n]*|/\*[\s\S]*?\*/|\b[A-Za-z_]\w*\b')
    Макро = {항목['Назив']:이름표[항목['Назив']] for 항목 in 선언표.values()
              if 항목['종류']==501 and 항목['Назив'] in 이름표 and 항목['Назив'] not in 규격}
    for ПУТАЊА in sorted({Path(항목['Датотека']) for 항목 in 선언표.values()}):
        줄들 = ПУТАЊА.read_text().splitlines(True); 이어짐 = False
        for 번호,Ред in enumerate(줄들):
            전처리 = 이어짐 or bool(re.match(r'\s*#',Ред))
            이어짐 = 전처리 and Ред.rstrip().endswith('\\')
            if 전처리:
                Табела = 이름표 if re.match(r'\s*#\s*define\b',Ред) or 이어짐 else Макро
                줄들[번호] = 낱말.sub(lambda 맞음: Табела.get(맞음[0],맞음[0]) if 맞음[0] not in 규격 else 맞음[0],Ред)
        ПУТАЊА.write_text(''.join(줄들))
    # 각 자체 번역 단위에만 연결표를 넣는다. 외부 배포본에는 전파하지 않는다.
    for ПУТАЊА in sorted({Path(항목['Датотека']) for 항목 in 선언표.values()}):
        if ПУТАЊА.suffix not in ('.c','.cpp'):continue
        상대 = '../' * len(ПУТАЊА.relative_to(기준).parts[:-1]) + '명명/기계연결이름.h'
        ПУТАЊА.write_text('#include "'+상대+'"\n'+ПУТАЊА.read_text())
    (기준/'명명/시언어이름대응.tsv').write_text('\n'.join(기록)+'\n')
    (기준/'build/한국어화/전처리참조.json').write_text(json.dumps(Занемари,ensure_ascii=False,indent=2)+'\n')
    print('변경',len(기록)-1,'전처리 재검토',len(Занемари),'기계 Повежи_се',len(연결표))

if __name__=='__main__': 실행()
