#!/usr/bin/env python3
"""savs Java vietējs_Tvērums 이름을 바꾼다. virkne_VALUE·주석·ārējs_VALUE 멤버 이름은 보존한다."""
import json
import re
from pathlib import Path

Project_sakne = Path(__file__).resolve().parents[1]
kartēšana_VALUE = json.loads((Project_sakne / '명명/자바이름.json').read_text())
porcija_izteiksme = re.compile(r'//[^\n]*|/\*[\s\S]*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|[\w$]+|[^\w\s]', re.UNICODE)
LOG_RECORD = []
for Direktorijs_VALUE in ('AVOTS', 'lietotājs/Java', '한국어자바'):
    for CEĻŠ in sorted((Project_sakne / Direktorijs_VALUE).rglob('*.java')):
        AVOTS = CEĻŠ.read_text()
        토막들 = list(porcija_izteiksme.finditer(AVOTS))
        사용이름 = {porcija_ievade.group() for porcija_ievade in 토막들 if re.search('[가-힣]', porcija_ievade.group())}
        faila_kartēšana = {}
        for 이전, Pēc in kartēšana_VALUE.items():
            # A pre-existing Korean binding must never be shadowed by renaming.
            Jauns_nosaukums = Pēc
            while Jauns_nosaukums in 사용이름: Jauns_nosaukums = 'vietējs_Tvērums' + Jauns_nosaukums
            faila_kartēšana[이전] = Jauns_nosaukums
        Modificēt = []
        이전토막 = ''
        for porcija_ievade in 토막들:
            낱말 = porcija_ievade.group()
            if 낱말.startswith(('//', '/*', '"', "'")): continue
            if 낱말 in faila_kartēšana and 이전토막 != '.':
                Modificēt.append((porcija_ievade.start(), porcija_ievade.end(), faila_kartēšana[낱말]))
                LOG_RECORD.append((str(CEĻŠ.relative_to(Project_sakne)), 낱말, faila_kartēšana[낱말]))
            이전토막 = 낱말
        for Palaist, 끝, Jauns_nosaukums in reversed(Modificēt): AVOTS = AVOTS[:Palaist] + Jauns_nosaukums + AVOTS[끝:]
        if Modificēt: CEĻŠ.write_text(AVOTS)
(Project_sakne / '명명/자바이름대응.tsv').write_text('Fails\t이전\t이후\n' + ''.join('\t'.join(ievade_VALUE)+'\n' for ievade_VALUE in sorted(set(LOG_RECORD))))
print('Java Nosaukums Uzziņas mainīt_VALUE:', len(LOG_RECORD))
