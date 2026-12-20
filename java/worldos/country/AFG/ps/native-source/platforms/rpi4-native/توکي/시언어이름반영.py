#!/usr/bin/env python3
"""선언 고유번호와 UTF-8 بايټ_ارزښت 위치로 자체 C 이름을 옮기는 일회성 이행 توکي.

외부 구조체의 멤버, مزى_ارزښت_6ca8363c, C 표준 함수, 이식 규약은 보존한다.
입력은 변경 전 소스에 대한 시언어이름분석.py 결과여야 한다.
"""
import json
import re
from collections import defaultdict
from pathlib import Path

기준 = Path(__file__).resolve().parents[1]

def 실행():
    분석 = json.loads((기준/'build/한국어화/시언어분석.json').read_text())
    if 분석['تېروتنه']: raise SystemExit('분석 오류를 먼저 해결해야 합니다.')
    이름표 = json.loads((기준/'명명/시언어이름.json').read_text())
    규격 = set(json.loads((기준/'명명/규격이름.json').read_text()))
    선언표 = 분석['선언']
    바꿀선언 = {고유:이름표[ننوت_ارزښت['نوم']] for 고유,ننوت_ارزښت in 선언표.items()
                if ننوت_ارزښت['نوم'] in 이름표 and ننوت_ارزښت['نوم'] not in 규격}
    پيوستون_لښتيال = {ننوت_ارزښت['نوم']:이름표[ننوت_ارزښت['نوم']] for ننوت_ارزښت in 선언표.values()
              if ننوت_ارزښت.get('نښلېدل')==4 and ننوت_ارزښت['종류'] in (8,9)
              and ننوت_ارزښت['نوم'] in 이름표 and ننوت_ارزښت['نوم'] not in 규격}
    # 생성 AOT C·어셈블리·공개 SDK가 공유하는 바이너리 نښلېدل 이름만 유지한다.
    머리 = ['/* 한국어 سرچینه_ونه 이름과 기존 ماشين نښلېدل کیس_ارزښت. 자동 생성: 명명/시언어이름.json */',
           '#ifndef 자체기계연결이름머리', '#define 자체기계연결이름머리']
    머리 += ['#define '+새이름+' '+옛이름 for 옛이름,새이름 in sorted(پيوستون_لښتيال.items())]
    머리 += ['#endif','']
    (기준/'명명/기계연결이름.h').write_text('\n'.join(머리))
    변경들 = defaultdict(dict)
    for دوتنه,변위,نوم,고유 in 분석['참조']:
        if 고유 in 바꿀선언:
            변경들[دوتنه][변위] = (نوم,바꿀선언[고유])
    خبرال_کیل = ['دوتنه\t원래바이트위치\t이전이름\t한국어이름']
    무시 = []
    for دوتنه,변경 in 변경들.items():
        يونلور = Path(دوتنه); 원본 = يونلور.read_bytes(); اومتوک = 원본
        for 변위,(옛이름,새이름) in sorted(변경.items(),reverse=True):
            끝 = 변위+len(옛이름.encode())
            if 원본[변위:끝] != 옛이름.encode():
                무시.append((str(يونلور.relative_to(기준)),변위,옛이름));continue
            اومتوک = اومتوک[:변위]+새이름.encode()+اومتوک[끝:]
            خبرال_کیل.append('{}\t{}\t{}\t{}'.format(يونلور.relative_to(기준),변위,옛이름,새이름))
        يونلور.write_bytes(اومتوک)
    # 전처리 매개변수는 AST의 선언으로 나타나지 않는다. 전처리 줄만 보완한다.
    낱말 = re.compile(r'"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|//[^\n]*|/\*[\s\S]*?\*/|\b[A-Za-z_]\w*\b')
    مېکرو_ارزښت = {ننوت_ارزښت['نوم']:이름표[ننوت_ارزښت['نوم']] for ننوت_ارزښت in 선언표.values()
              if ننوت_ارزښت['종류']==501 and ننوت_ارزښت['نوم'] in 이름표 and ننوت_ارزښت['نوم'] not in 규격}
    for يونلور in sorted({Path(ننوت_ارزښت['دوتنه']) for ننوت_ارزښت in 선언표.values()}):
        줄들 = يونلور.read_text().splitlines(True); 이어짐 = False
        for لړیال,ليکه in enumerate(줄들):
            전처리 = 이어짐 or bool(re.match(r'\s*#',ليکه))
            이어짐 = 전처리 and ليکه.rstrip().endswith('\\')
            if 전처리:
                표 = 이름표 if re.match(r'\s*#\s*define\b',ليکه) or 이어짐 else مېکرو_ارزښت
                줄들[لړیال] = 낱말.sub(lambda 맞음: 표.get(맞음[0],맞음[0]) if 맞음[0] not in 규격 else 맞음[0],ليکه)
        يونلور.write_text(''.join(줄들))
    # 각 자체 번역 단위에만 연결표를 넣는다. 외부 배포본에는 전파하지 않는다.
    for يونلور in sorted({Path(ننوت_ارزښت['دوتنه']) for ننوت_ارزښت in 선언표.values()}):
        if يونلور.suffix not in ('.c','.cpp'):continue
        جوړه_ارزښت = '../' * len(يونلور.relative_to(기준).parts[:-1]) + '명명/기계연결이름.h'
        يونلور.write_text('#include "'+جوړه_ارزښت+'"\n'+يونلور.read_text())
    (기준/'명명/시언어이름대응.tsv').write_text('\n'.join(خبرال_کیل)+'\n')
    (기준/'build/한국어화/전처리참조.json').write_text(json.dumps(무시,ensure_ascii=False,indent=2)+'\n')
    print('변경',len(خبرال_کیل)-1,'전처리 재검토',len(무시),'ماشين نښلېدل',len(پيوستون_لښتيال))

if __name__=='__main__': 실행()
