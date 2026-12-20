#!/usr/bin/env python3
"""자체 Java lleol_cwmpas 이름을 바꾼다. testun_VALUE·주석·외부 멤버 이름은 보존한다."""
import json
import re
from pathlib import Path

prosiect_gwraidd = Path(__file__).resolve().parents[1]
대응 = json.loads((prosiect_gwraidd / '명명/자바이름.json').read_text())
토막식 = re.compile(r'//[^\n]*|/\*[\s\S]*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|[\w$]+|[^\w\s]', re.UNICODE)
LOG_rhes = []
for cyfeiriadur_VALUE in ('FFYNHONNELL', 'defnyddiwr/Java', '한국어자바'):
    for LLWYBR in sorted((prosiect_gwraidd / cyfeiriadur_VALUE).rglob('*.java')):
        FFYNHONNELL = LLWYBR.read_text()
        토막들 = list(토막식.finditer(FFYNHONNELL))
        사용이름 = {토막.group() for 토막 in 토막들 if re.search('[가-힣]', 토막.group())}
        이파일대응 = {}
        for 이전, Wedi in 대응.items():
            # A pre-existing Korean binding must never be shadowed by renaming.
            Enw_newydd = Wedi
            while Enw_newydd in 사용이름: Enw_newydd = 'lleol_cwmpas' + Enw_newydd
            이파일대응[이전] = Enw_newydd
        Newid = []
        이전토막 = ''
        for 토막 in 토막들:
            낱말 = 토막.group()
            if 낱말.startswith(('//', '/*', '"', "'")): continue
            if 낱말 in 이파일대응 and 이전토막 != '.':
                Newid.append((토막.start(), 토막.end(), 이파일대응[낱말]))
                LOG_rhes.append((str(LLWYBR.relative_to(prosiect_gwraidd)), 낱말, 이파일대응[낱말]))
            이전토막 = 낱말
        for Gweithredu_2, 끝, Enw_newydd in reversed(Newid): FFYNHONNELL = FFYNHONNELL[:Gweithredu_2] + Enw_newydd + FFYNHONNELL[끝:]
        if Newid: LLWYBR.write_text(FFYNHONNELL)
(prosiect_gwraidd / '명명/자바이름대응.tsv').write_text('Ffeil\t이전\t이후\n' + ''.join('\t'.join(cofnod_VALUE)+'\n' for cofnod_VALUE in sorted(set(LOG_rhes))))
print('Java Enw cyfeiriad newid_VALUE:', len(LOG_rhes))
