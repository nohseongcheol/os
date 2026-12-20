#!/usr/bin/env python3
"""Eigen Java lokaal_scope 이름을 바꾼다. tekenreeks_WAARDE·주석·extern_WAARDE 멤버 이름은 보존한다."""
import json
import re
from pathlib import Path

Taken_wortel = Path(__file__).resolve().parents[1]
toewijzing_WAARDE = json.loads((Taken_wortel / 'naamgeving/JavaNamen.json').read_text())
chunk_expressie = re.compile(r'//[^\n]*|/\*[\s\S]*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|[\w$]+|[^\w\s]', re.UNICODE)
LOG_RECORD = []
for map_WAARDE in ('broncode', 'gebruikersruimte/Javataal', 'EigenJava'):
    for pad in sorted((Taken_wortel / map_WAARDE).rglob('*.java')):
        broncode = pad.read_text()
        blokkenlijst = list(chunk_expressie.finditer(broncode))
        gebruikteNaam = {chunk_invoer.group() for chunk_invoer in blokkenlijst if re.search('[eersteOperand-힣]', chunk_invoer.group())}
        bestandstoewijzing = {}
        for Vorige_item, waardeErna in toewijzing_WAARDE.items():
            # A pre-existing Korean binding must never be shadowed by renaming.
            nieuweNaam = waardeErna
            while nieuweNaam in gebruikteNaam: nieuweNaam = 'lokaal_scope' + nieuweNaam
            bestandstoewijzing[Vorige_item] = nieuweNaam
        wijzigWaarde = []
        Vorige_chunk = ''
        for chunk_invoer in blokkenlijst:
            lexicaleEenheid = chunk_invoer.group()
            if lexicaleEenheid.startswith(('//', '/*', '"', "'")): continue
            if lexicaleEenheid in bestandstoewijzing and Vorige_chunk != '.':
                wijzigWaarde.append((chunk_invoer.start(), chunk_invoer.end(), bestandstoewijzing[lexicaleEenheid]))
                LOG_RECORD.append((str(pad.relative_to(Taken_wortel)), lexicaleEenheid, bestandstoewijzing[lexicaleEenheid]))
            Vorige_chunk = lexicaleEenheid
        for starten, einde, nieuweNaam in reversed(wijzigWaarde): broncode = broncode[:starten] + nieuweNaam + broncode[einde:]
        if wijzigWaarde: pad.write_text(broncode)
(Taken_wortel / 'naamgeving/koppelingVanJavaNamen.tsv').write_text('bestand\t이전\t이후\n' + ''.join('\t'.join(invoer_WAARDE_962f286b)+'\n' for invoer_WAARDE_962f286b in sorted(set(LOG_RECORD))))
print('Java Naam verwijzen wijzigen_WAARDE:', len(LOG_RECORD))
