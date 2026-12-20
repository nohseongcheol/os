#!/usr/bin/env python3
"""자체 Java 지역 이름을 바꾼다. 문자열·주석·외부 멤버 이름은 보존한다."""
import json
import re
from pathlib import Path

기준 = Path(__file__).resolve().parents[1]
대응 = json.loads((기준 / '명명/자바이름.json').read_text())
토막식 = re.compile(r'//[^\n]*|/\*[\s\S]*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|[\w$]+|[^\w\s]', re.UNICODE)
기록 = []
for 폴더 in ('Ахалагаратәи_акод', 'Ахапхәаҩ_иитәу/Java', '한국어자바'):
    for 경로 in sorted((기준 / 폴더).rglob('*.java')):
        Ахалагаратәи_акод = 경로.read_text()
        토막들 = list(토막식.finditer(Ахалагаратәи_акод))
        사용이름 = {토막.group() for 토막 in 토막들 if re.search('[가-힣]', 토막.group())}
        이파일대응 = {}
        for 이전, Ашьҭахь in 대응.items():
            # A pre-existing Korean binding must never be shadowed by renaming.
            Ахьӡ_ҿыц = Ашьҭахь
            while Ахьӡ_ҿыц in 사용이름: Ахьӡ_ҿыц = '지역' + Ахьӡ_ҿыц
            이파일대응[이전] = Ахьӡ_ҿыц
        Ихархәатәуп = []
        이전토막 = ''
        for 토막 in 토막들:
            낱말 = 토막.group()
            if 낱말.startswith(('//', '/*', '"', "'")): continue
            if 낱말 in 이파일대응 and 이전토막 != '.':
                Ихархәатәуп.append((토막.start(), 토막.end(), 이파일대응[낱말]))
                기록.append((str(경로.relative_to(기준)), 낱말, 이파일대응[낱말]))
            이전토막 = 낱말
        for 시작, 끝, Ахьӡ_ҿыц in reversed(Ихархәатәуп): Ахалагаратәи_акод = Ахалагаратәи_акод[:시작] + Ахьӡ_ҿыц + Ахалагаратәи_акод[끝:]
        if Ихархәатәуп: 경로.write_text(Ахалагаратәи_акод)
(기준 / '명명/자바이름대응.tsv').write_text('Афаил\t이전\t이후\n' + ''.join('\t'.join(항목)+'\n' for 항목 in sorted(set(기록))))
print('Java Ахьӡ Азхьарԥш 변경:', len(기록))
