#!/usr/bin/env python3
"""자체 Java 지역 이름을 바꾼다. 문자열·주석·외부 멤버 이름은 보존한다."""
import json
import re
from pathlib import Path

기준 = Path(__file__).resolve().parents[1]
대응 = json.loads((기준 / '명명/자바이름.json').read_text())
토막식 = re.compile(r'//[^\n]*|/\*[\s\S]*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|[\w$]+|[^\w\s]', re.UNICODE)
기록 = []
for 폴더 in ('फुंखा_क_ड', '사용자/Java', '한국어자바'):
    for 경로 in sorted((기준 / 폴더).rglob('*.java')):
        फुंखा_क_ड = 경로.read_text()
        토막들 = list(토막식.finditer(फुंखा_क_ड))
        사용이름 = {토막.group() for 토막 in 토막들 if re.search('[가-힣]', 토막.group())}
        이파일대응 = {}
        for 이전, 이후 in 대응.items():
            # A pre-existing Korean binding must never be shadowed by renaming.
            새이름 = 이후
            while 새이름 in 사용이름: 새이름 = '지역' + 새이름
            이파일대응[이전] = 새이름
        सोलाय_हो = []
        이전토막 = ''
        for 토막 in 토막들:
            낱말 = 토막.group()
            if 낱말.startswith(('//', '/*', '"', "'")): continue
            if 낱말 in 이파일대응 and 이전토막 != '.':
                सोलाय_हो.append((토막.start(), 토막.end(), 이파일대응[낱말]))
                기록.append((str(경로.relative_to(기준)), 낱말, 이파일대응[낱말]))
            이전토막 = 낱말
        for 시작, 끝, 새이름 in reversed(सोलाय_हो): फुंखा_क_ड = फुंखा_क_ड[:시작] + 새이름 + फुंखा_क_ड[끝:]
        if सोलाय_हो: 경로.write_text(फुंखा_क_ड)
(기준 / '명명/자바이름대응.tsv').write_text('फाइल\t이전\t이후\n' + ''.join('\t'.join(항목)+'\n' for 항목 in sorted(set(기록))))
print('Java मुं मखनाय 변경:', len(기록))
