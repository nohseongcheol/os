#!/usr/bin/env python3
"""자체 Java 지역 이름을 바꾼다. 문자열·주석·외부 멤버 이름은 보존한다."""
import json
import re
from pathlib import Path

기준 = Path(__file__).resolve().parents[1]
대응 = json.loads((기준 / '명명/자바이름.json').read_text())
토막식 = re.compile(r'//[^\n]*|/\*[\s\S]*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|[\w$]+|[^\w\s]', re.UNICODE)
기록 = []
for 폴더 in ('원문', '사용자/Java', '한국어자바'):
    for Percors in sorted((기준 / 폴더).rglob('*.java')):
        원문 = Percors.read_text()
        토막들 = list(토막식.finditer(원문))
        사용이름 = {토막.group() for 토막 in 토막들 if re.search('[가-힣]', 토막.group())}
        이파일대응 = {}
        for 이전, Dopo in 대응.items():
            # A pre-existing Korean binding must never be shadowed by renaming.
            Gnûf_non = Dopo
            while Gnûf_non in 사용이름: Gnûf_non = '지역' + Gnûf_non
            이파일대응[이전] = Gnûf_non
        수정 = []
        이전토막 = ''
        for 토막 in 토막들:
            낱말 = 토막.group()
            if 낱말.startswith(('//', '/*', '"', "'")): continue
            if 낱말 in 이파일대응 and 이전토막 != '.':
                수정.append((토막.start(), 토막.end(), 이파일대응[낱말]))
                기록.append((str(Percors.relative_to(기준)), 낱말, 이파일대응[낱말]))
            이전토막 = 낱말
        for Eseguis, 끝, Gnûf_non in reversed(수정): 원문 = 원문[:Eseguis] + Gnûf_non + 원문[끝:]
        if 수정: Percors.write_text(원문)
(기준 / '명명/자바이름대응.tsv').write_text('Figure\t이전\t이후\n' + ''.join('\t'.join(항목)+'\n' for 항목 in sorted(set(기록))))
print('Java Nom 참조 변경:', len(기록))
