#!/usr/bin/env python3
"""자체 Java na_gida_Kima 이름을 바꾼다. Zare_Daraja·주석·외부 멤버 이름은 보존한다."""
import json
import re
from pathlib import Path

기준 = Path(__file__).resolve().parents[1]
대응 = json.loads((기준 / '명명/자바이름.json').read_text())
토막식 = re.compile(r'//[^\n]*|/\*[\s\S]*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|[\w$]+|[^\w\s]', re.UNICODE)
logu_naɗa = []
for ma_ajiya_Daraja in ('tushe', 'Mai_anfani_da_kwamfuta/Java_programming_language', '한국어자바'):
    for Hanyar_shiga in sorted((기준 / ma_ajiya_Daraja).rglob('*.java')):
        tushe = Hanyar_shiga.read_text()
        토막들 = list(토막식.finditer(tushe))
        사용이름 = {토막.group() for 토막 in 토막들 if re.search('[가-힣]', 토막.group())}
        이파일대응 = {}
        for 이전, 이후 in 대응.items():
            # A pre-existing Korean binding must never be shadowed by renaming.
            새이름 = 이후
            while 새이름 in 사용이름: 새이름 = 'na_gida_Kima' + 새이름
            이파일대응[이전] = 새이름
        수정 = []
        이전토막 = ''
        for 토막 in 토막들:
            낱말 = 토막.group()
            if 낱말.startswith(('//', '/*', '"', "'")): continue
            if 낱말 in 이파일대응 and 이전토막 != '.':
                수정.append((토막.start(), 토막.end(), 이파일대응[낱말]))
                logu_naɗa.append((str(Hanyar_shiga.relative_to(기준)), 낱말, 이파일대응[낱말]))
            이전토막 = 낱말
        for Tafiyar_da, 끝, 새이름 in reversed(수정): tushe = tushe[:Tafiyar_da] + 새이름 + tushe[끝:]
        if 수정: Hanyar_shiga.write_text(tushe)
(기준 / '명명/자바이름대응.tsv').write_text('Fayil\t이전\t이후\n' + ''.join('\t'.join(Mashigar_bayanai_Daraja)+'\n' for Mashigar_bayanai_Daraja in sorted(set(logu_naɗa))))
print('Java Suna Manazarta Canza_Daraja:', len(logu_naɗa))
