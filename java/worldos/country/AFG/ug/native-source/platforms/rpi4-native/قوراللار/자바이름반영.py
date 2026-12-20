#!/usr/bin/env python3
"""자체 Java يەرلىك_بوشلۇق 이름을 바꾼다. ھەرپ_تىزمىسى_قىممىتى·주석·외부 멤버 이름은 보존한다."""
import json
import re
from pathlib import Path

كۆرسىتىش_يىلتىز = Path(__file__).resolve().parents[1]
대응 = json.loads((كۆرسىتىش_يىلتىز / '명명/자바이름.json').read_text())
토막식 = re.compile(r'//[^\n]*|/\*[\s\S]*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|[\w$]+|[^\w\s]', re.UNICODE)
خاتىرە_قۇر = []
for مۇندەرىجە_قىممىتى in ('مەنبە', 'ئىشلەتكۈچى/Java', '한국어자바'):
    for يول in sorted((كۆرسىتىش_يىلتىز / مۇندەرىجە_قىممىتى).rglob('*.java')):
        مەنبە = يول.read_text()
        토막들 = list(토막식.finditer(مەنبە))
        사용이름 = {토막.group() for 토막 in 토막들 if re.search('[가-힣]', 토막.group())}
        이파일대응 = {}
        for 이전, داۋامى in 대응.items():
            # A pre-existing Korean binding must never be shadowed by renaming.
            يېڭى_ئات = داۋامى
            while يېڭى_ئات in 사용이름: يېڭى_ئات = 'يەرلىك_بوشلۇق' + يېڭى_ئات
            이파일대응[이전] = يېڭى_ئات
        ئۆزگەرت = []
        이전토막 = ''
        for 토막 in 토막들:
            낱말 = 토막.group()
            if 낱말.startswith(('//', '/*', '"', "'")): continue
            if 낱말 in 이파일대응 and 이전토막 != '.':
                ئۆزگەرت.append((토막.start(), 토막.end(), 이파일대응[낱말]))
                خاتىرە_قۇر.append((str(يول.relative_to(كۆرسىتىش_يىلتىز)), 낱말, 이파일대응[낱말]))
            이전토막 = 낱말
        for ئىجرا_قىل_2, 끝, يېڭى_ئات in reversed(ئۆزگەرت): مەنبە = مەنبە[:ئىجرا_قىل_2] + يېڭى_ئات + مەنبە[끝:]
        if ئۆزگەرت: يول.write_text(مەنبە)
(كۆرسىتىش_يىلتىز / '명명/자바이름대응.tsv').write_text('ھۆججەت\t이전\t이후\n' + ''.join('\t'.join(كىرگۈزۈش_قىممىتى)+'\n' for كىرگۈزۈش_قىممىتى in sorted(set(خاتىرە_قۇر))))
print('Java ئاتى پايدىلانما ئۆزگەرتمەك_قىممىتى:', len(خاتىرە_قۇر))
