#!/usr/bin/env python3
"""nativo Java locale_Scope 이름을 바꾼다. stringa_VALORE·주석·esterno_VALORE 멤버 이름은 보존한다."""
import json
import re
from pathlib import Path

azione_radice = Path(__file__).resolve().parents[1]
mapping_VALORE = json.loads((azione_radice / 'Denominazione/NomiJava.json').read_text())
blocco_espressione = re.compile(r'//[^\n]*|/\*[\s\S]*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|[\w$]+|[^\w\s]', re.UNICODE)
LOG_riga = []
for elenco_VALORE in ('codiceSorgente', 'spazio_utente/Java', 'JavaLocalizzato'):
    for percorso in sorted((azione_radice / elenco_VALORE).rglob('*.java')):
        codiceSorgente = percorso.read_text()
        elencoDeiBlocchi = list(blocco_espressione.finditer(codiceSorgente))
        nomeUtilizzato = {blocco_voce.group() for blocco_voce in elencoDeiBlocchi if re.search('[primoOperando-힣]', blocco_voce.group())}
        mapping_del_file = {}
        for Indietro_articolo, valoreSeguente in mapping_VALORE.items():
            # A pre-existing Korean binding must never be shadowed by renaming.
            nuovoNome = valoreSeguente
            while nuovoNome in nomeUtilizzato: nuovoNome = 'locale_Scope' + nuovoNome
            mapping_del_file[Indietro_articolo] = nuovoNome
        modificaValore = []
        Indietro_blocco = ''
        for blocco_voce in elencoDeiBlocchi:
            elementoLessicale = blocco_voce.group()
            if elementoLessicale.startswith(('//', '/*', '"', "'")): continue
            if elementoLessicale in mapping_del_file and Indietro_blocco != '.':
                modificaValore.append((blocco_voce.start(), blocco_voce.end(), mapping_del_file[elementoLessicale]))
                LOG_riga.append((str(percorso.relative_to(azione_radice)), elementoLessicale, mapping_del_file[elementoLessicale]))
            Indietro_blocco = elementoLessicale
        for avvia, estremoFinale, nuovoNome in reversed(modificaValore): codiceSorgente = codiceSorgente[:avvia] + nuovoNome + codiceSorgente[estremoFinale:]
        if modificaValore: percorso.write_text(codiceSorgente)
(azione_radice / 'Denominazione/CorrispondenzeNomiJava.tsv').write_text('file\t이전\t이후\n' + ''.join('\t'.join(voce_VALORE)+'\n' for voce_VALORE in sorted(set(LOG_riga))))
print('Java Nome fonti cambiare_VALORE:', len(LOG_riga))
