#!/usr/bin/env python3
"""propi Java local_Àmbit 이름을 바꾼다. cadena_VALOR·주석·extern_VALOR 멤버 이름은 보존한다."""
import json
import re
from pathlib import Path

Project_rel = Path(__file__).resolve().parents[1]
대응 = json.loads((Project_rel / '명명/자바이름.json').read_text())
토막식 = re.compile(r'//[^\n]*|/\*[\s\S]*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|[\w$]+|[^\w\s]', re.UNICODE)
LOG_fila = []
for directori_VALOR in ('FONT', 'usuari/Java', '한국어자바'):
    for Camí in sorted((Project_rel / directori_VALOR).rglob('*.java')):
        FONT = Camí.read_text()
        토막들 = list(토막식.finditer(FONT))
        사용이름 = {토막.group() for 토막 in 토막들 if re.search('[가-힣]', 토막.group())}
        이파일대응 = {}
        for 이전, 이후 in 대응.items():
            # A pre-existing Korean binding must never be shadowed by renaming.
            Nom_nou = 이후
            while Nom_nou in 사용이름: Nom_nou = 'local_Àmbit' + Nom_nou
            이파일대응[이전] = Nom_nou
        Modifica = []
        이전토막 = ''
        for 토막 in 토막들:
            낱말 = 토막.group()
            if 낱말.startswith(('//', '/*', '"', "'")): continue
            if 낱말 in 이파일대응 and 이전토막 != '.':
                Modifica.append((토막.start(), 토막.end(), 이파일대응[낱말]))
                LOG_fila.append((str(Camí.relative_to(Project_rel)), 낱말, 이파일대응[낱말]))
            이전토막 = 낱말
        for Executa_2, 끝, Nom_nou in reversed(Modifica): FONT = FONT[:Executa_2] + Nom_nou + FONT[끝:]
        if Modifica: Camí.write_text(FONT)
(Project_rel / '명명/자바이름대응.tsv').write_text('Fitxer\t이전\t이후\n' + ''.join('\t'.join(introducció_VALOR)+'\n' for introducció_VALOR in sorted(set(LOG_fila))))
print('Java Nom Referència canviar_VALOR:', len(LOG_fila))
