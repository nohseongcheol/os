#!/usr/bin/env python3
"""자체 Java мясцовы_маштаб 이름을 바꾼다. радок_значэнне·주석·외부 멤버 이름은 보존한다."""
import json
import re
from pathlib import Path

기준 = Path(__file__).resolve().parents[1]
대응 = json.loads((기준 / '명명/자바이름.json').read_text())
토막식 = re.compile(r'//[^\n]*|/\*[\s\S]*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|[\w$]+|[^\w\s]', re.UNICODE)
журнал_запіс = []
for каталог_значэнне in ('КРЫНІЦА', 'карыстальнік/Java', '한국어자바'):
    for ШЛЯХ in sorted((기준 / каталог_значэнне).rglob('*.java')):
        КРЫНІЦА = ШЛЯХ.read_text()
        토막들 = list(토막식.finditer(КРЫНІЦА))
        사용이름 = {토막.group() for 토막 in 토막들 if re.search('[가-힣]', 토막.group())}
        이파일대응 = {}
        for 이전, Пасля in 대응.items():
            # A pre-existing Korean binding must never be shadowed by renaming.
            Новая_назва = Пасля
            while Новая_назва in 사용이름: Новая_назва = 'мясцовы_маштаб' + Новая_назва
            이파일대응[이전] = Новая_назва
        Правіць = []
        이전토막 = ''
        for 토막 in 토막들:
            낱말 = 토막.group()
            if 낱말.startswith(('//', '/*', '"', "'")): continue
            if 낱말 in 이파일대응 and 이전토막 != '.':
                Правіць.append((토막.start(), 토막.end(), 이파일대응[낱말]))
                журнал_запіс.append((str(ШЛЯХ.relative_to(기준)), 낱말, 이파일대응[낱말]))
            이전토막 = 낱말
        for Выканаць, 끝, Новая_назва in reversed(Правіць): КРЫНІЦА = КРЫНІЦА[:Выканаць] + Новая_назва + КРЫНІЦА[끝:]
        if Правіць: ШЛЯХ.write_text(КРЫНІЦА)
(기준 / '명명/자바이름대응.tsv').write_text('Файл\t이전\t이후\n' + ''.join('\t'.join(увядзенне_значэнне)+'\n' for увядзенне_значэнне in sorted(set(журнал_запіс))))
print('Java Назва Даведачныя_матэрыялы змяніць_значэнне:', len(журнал_запіс))
