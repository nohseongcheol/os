#!/usr/bin/env python3
"""자체 Java 지역 이름을 바꾼다. kaleena_ajutuu·주석·외부 멤버 이름은 보존한다."""
import json
import re
from pathlib import Path

기준 = Path(__file__).resolve().parents[1]
대응 = json.loads((기준 / '명명/자바이름.json').read_text())
토막식 = re.compile(r'//[^\n]*|/\*[\s\S]*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|[\w$]+|[^\w\s]', re.UNICODE)
aa_innachikimaajatü_aparatsee = []
for anaajaalee_ajutuu in ('eejeejetülein', 'ka_yataayakalü/Java', '한국어자바'):
    for wopu_a_ttaaleemüin in sorted((기준 / anaajaalee_ajutuu).rglob('*.java')):
        eejeejetülein = wopu_a_ttaaleemüin.read_text()
        토막들 = list(토막식.finditer(eejeejetülein))
        사용이름 = {토막.group() for 토막 in 토막들 if re.search('[가-힣]', 토막.group())}
        이파일대응 = {}
        for 이전, 이후 in 대응.items():
            # A pre-existing Korean binding must never be shadowed by renaming.
            새이름 = 이후
            while 새이름 in 사용이름: 새이름 = '지역' + 새이름
            이파일대응[이전] = 새이름
        수정 = []
        이전토막 = ''
        for 토막 in 토막들:
            낱말 = 토막.group()
            if 낱말.startswith(('//', '/*', '"', "'")): continue
            if 낱말 in 이파일대응 and 이전토막 != '.':
                수정.append((토막.start(), 토막.end(), 이파일대응[낱말]))
                aa_innachikimaajatü_aparatsee.append((str(wopu_a_ttaaleemüin.relative_to(기준)), 낱말, 이파일대응[낱말]))
            이전토막 = 낱말
        for 시작, 끝, 새이름 in reversed(수정): eejeejetülein = eejeejetülein[:시작] + 새이름 + eejeejetülein[끝:]
        if 수정: wopu_a_ttaaleemüin.write_text(eejeejetülein)
(기준 / '명명/자바이름대응.tsv').write_text('anaajaalaa\t이전\t이후\n' + ''.join('\t'.join(ekeroliaa_ajutuu)+'\n' for ekeroliaa_ajutuu in sorted(set(aa_innachikimaajatü_aparatsee))))
print('Java anülia 참조 변경:', len(aa_innachikimaajatü_aparatsee))
