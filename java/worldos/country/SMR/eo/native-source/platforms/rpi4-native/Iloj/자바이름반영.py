#!/usr/bin/env python3
"""자체 Java 지역 이름을 바꾼다. signoĉeno·주석·외부 멤버 이름은 보존한다."""
import json
import re
from pathlib import Path

기준 = Path(__file__).resolve().parents[1]
대응 = json.loads((기준 / '명명/자바이름.json').read_text())
토막식 = re.compile(r'//[^\n]*|/\*[\s\S]*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|[\w$]+|[^\w\s]', re.UNICODE)
기록 = []
for dosierujo in ('FONTO', 'Uzanto/Java', '한국어자바'):
    for Vojo in sorted((기준 / dosierujo).rglob('*.java')):
        FONTO = Vojo.read_text()
        토막들 = list(토막식.finditer(FONTO))
        사용이름 = {토막.group() for 토막 in 토막들 if re.search('[가-힣]', 토막.group())}
        이파일대응 = {}
        for 이전, Post in 대응.items():
            # A pre-existing Korean binding must never be shadowed by renaming.
            Nova_nomo = Post
            while Nova_nomo in 사용이름: Nova_nomo = '지역' + Nova_nomo
            이파일대응[이전] = Nova_nomo
        Modifi = []
        이전토막 = ''
        for 토막 in 토막들:
            낱말 = 토막.group()
            if 낱말.startswith(('//', '/*', '"', "'")): continue
            if 낱말 in 이파일대응 and 이전토막 != '.':
                Modifi.append((토막.start(), 토막.end(), 이파일대응[낱말]))
                기록.append((str(Vojo.relative_to(기준)), 낱말, 이파일대응[낱말]))
            이전토막 = 낱말
        for Ruli, 끝, Nova_nomo in reversed(Modifi): FONTO = FONTO[:Ruli] + Nova_nomo + FONTO[끝:]
        if Modifi: Vojo.write_text(FONTO)
(기준 / '명명/자바이름대응.tsv').write_text('Dosiero\t이전\t이후\n' + ''.join('\t'.join(항목)+'\n' for 항목 in sorted(set(기록))))
print('Java Nomo Referenco 변경:', len(기록))
