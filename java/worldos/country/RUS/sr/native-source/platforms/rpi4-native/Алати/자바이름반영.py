#!/usr/bin/env python3
"""자체 Java 지역 이름을 바꾼다. 문자열·주석·외부 멤버 이름은 보존한다."""
import json
import re
from pathlib import Path

기준 = Path(__file__).resolve().parents[1]
대응 = json.loads((기준 / '명명/자바이름.json').read_text())
토막식 = re.compile(r'//[^\n]*|/\*[\s\S]*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|[\w$]+|[^\w\s]', re.UNICODE)
기록 = []
for директоријум in ('ИЗВОР', 'Корисник/Јава', '한국어자바'):
    for ПУТАЊА in sorted((기준 / директоријум).rglob('*.java')):
        ИЗВОР = ПУТАЊА.read_text()
        토막들 = list(토막식.finditer(ИЗВОР))
        사용이름 = {토막.group() for 토막 in 토막들 if re.search('[가-힣]', 토막.group())}
        이파일대응 = {}
        for 이전, После in 대응.items():
            # A pre-existing Korean binding must never be shadowed by renaming.
            Ново_име = После
            while Ново_име in 사용이름: Ново_име = '지역' + Ново_име
            이파일대응[이전] = Ново_име
        Измени = []
        이전토막 = ''
        for 토막 in 토막들:
            낱말 = 토막.group()
            if 낱말.startswith(('//', '/*', '"', "'")): continue
            if 낱말 in 이파일대응 and 이전토막 != '.':
                Измени.append((토막.start(), 토막.end(), 이파일대응[낱말]))
                기록.append((str(ПУТАЊА.relative_to(기준)), 낱말, 이파일대응[낱말]))
            이전토막 = 낱말
        for Покрени, 끝, Ново_име in reversed(Измени): ИЗВОР = ИЗВОР[:Покрени] + Ново_име + ИЗВОР[끝:]
        if Измени: ПУТАЊА.write_text(ИЗВОР)
(기준 / '명명/자바이름대응.tsv').write_text('Датотека\t이전\t이후\n' + ''.join('\t'.join(항목)+'\n' for 항목 in sorted(set(기록))))
print('Java Назив Референца 변경:', len(기록))
