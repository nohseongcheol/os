#!/usr/bin/env python3
"""자체 Java локаль_даирә 이름을 바꾼다. юл_VALUE_6ca8363c·주석·외부 멤버 이름은 보존한다."""
import json
import re
from pathlib import Path

экранга_җибәрү_тамыр = Path(__file__).resolve().parents[1]
대응 = json.loads((экранга_җибәрү_тамыр / '명명/자바이름.json').read_text())
토막식 = re.compile(r'//[^\n]*|/\*[\s\S]*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|[\w$]+|[^\w\s]', re.UNICODE)
LOG_юл = []
for каталог_VALUE in ('чыганак', 'кулланучы/Java', '한국어자바'):
    for Yul in sorted((экранга_җибәрү_тамыр / каталог_VALUE).rglob('*.java')):
        чыганак = Yul.read_text()
        토막들 = list(토막식.finditer(чыганак))
        사용이름 = {토막.group() for 토막 in 토막들 if re.search('[가-힣]', 토막.group())}
        이파일대응 = {}
        for 이전, 이후 in 대응.items():
            # A pre-existing Korean binding must never be shadowed by renaming.
            Яңа_исем = 이후
            while Яңа_исем in 사용이름: Яңа_исем = 'локаль_даирә' + Яңа_исем
            이파일대응[이전] = Яңа_исем
        Үзгәртү = []
        이전토막 = ''
        for 토막 in 토막들:
            낱말 = 토막.group()
            if 낱말.startswith(('//', '/*', '"', "'")): continue
            if 낱말 in 이파일대응 and 이전토막 != '.':
                Үзгәртү.append((토막.start(), 토막.end(), 이파일대응[낱말]))
                LOG_юл.append((str(Yul.relative_to(экранга_җибәрү_тамыр)), 낱말, 이파일대응[낱말]))
            이전토막 = 낱말
        for эшләтү, 끝, Яңа_исем in reversed(Үзгәртү): чыганак = чыганак[:эшләтү] + Яңа_исем + чыганак[끝:]
        if Үзгәртү: Yul.write_text(чыганак)
(экранга_җибәрү_тамыр / '명명/자바이름대응.tsv').write_text('Birem\t이전\t이후\n' + ''.join('\t'.join(кертү_VALUE)+'\n' for кертү_VALUE in sorted(set(LOG_юл))))
print('Java исем Белешмәлекләр үзгәртү_VALUE:', len(LOG_юл))
