#!/usr/bin/env python3
"""자체 Java 지역 이름을 바꾼다. 문자열·주석·외부 멤버 이름은 보존한다."""
import json
import re
from pathlib import Path

기준 = Path(__file__).resolve().parents[1]
대응 = json.loads((기준 / '명명/자바이름.json').read_text())
토막식 = re.compile(r'//[^\n]*|/\*[\s\S]*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|[\w$]+|[^\w\s]', re.UNICODE)
기록 = []
for 폴더 in ('FONTE', 'Usuariu/Java', '한국어자바'):
    for Camín in sorted((기준 / 폴더).rglob('*.java')):
        FONTE = Camín.read_text()
        토막들 = list(토막식.finditer(FONTE))
        사용이름 = {토막.group() for 토막 in 토막들 if re.search('[가-힣]', 토막.group())}
        이파일대응 = {}
        for 이전, Dempués in 대응.items():
            # A pre-existing Korean binding must never be shadowed by renaming.
            Nome_nuevu = Dempués
            while Nome_nuevu in 사용이름: Nome_nuevu = '지역' + Nome_nuevu
            이파일대응[이전] = Nome_nuevu
        Camudar = []
        이전토막 = ''
        for 토막 in 토막들:
            낱말 = 토막.group()
            if 낱말.startswith(('//', '/*', '"', "'")): continue
            if 낱말 in 이파일대응 and 이전토막 != '.':
                Camudar.append((토막.start(), 토막.end(), 이파일대응[낱말]))
                기록.append((str(Camín.relative_to(기준)), 낱말, 이파일대응[낱말]))
            이전토막 = 낱말
        for Executar_2, 끝, Nome_nuevu in reversed(Camudar): FONTE = FONTE[:Executar_2] + Nome_nuevu + FONTE[끝:]
        if Camudar: Camín.write_text(FONTE)
(기준 / '명명/자바이름대응.tsv').write_text('Ficheru\t이전\t이후\n' + ''.join('\t'.join(항목)+'\n' for 항목 in sorted(set(기록))))
print('Java Nome Referencia 변경:', len(기록))
