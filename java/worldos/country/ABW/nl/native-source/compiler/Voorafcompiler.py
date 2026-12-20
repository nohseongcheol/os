#!/usr/bin/env python3
"""Vorige_item Python 경로를 Java 미리 번역기에 연결한다. VERTALEN_bron 구현은 JavaHulpmiddelen/에 있다."""
from pathlib import Path
import subprocess
import sys
import tempfile
from compiler import compilatiefout

Taken_wortel = Path(__file__).resolve().parent

class machine_CODE_compiler:
    def __init__(eigenWaarde, invoerklassen, uitvoerbewerking_doel='kernel', heap_Aantal_woorden=262144):
        eigenWaarde.pad_Lijst = [gegevens.pad for gegevens in invoerklassen]
        eigenWaarde.uitvoerbewerking_doel = uitvoerbewerking_doel
        eigenWaarde.heap_Aantal_woorden = heap_Aantal_woorden

    def genereren(eigenWaarde, beginpunt, exportvermeldingen, universeleTekenweergave=False):
        with tempfile.TemporaryDirectory(prefix='java-aot-') as voerTaakUit:
            HR_pad = Path(voerTaakUit)/'generated.c'
            opdracht = ['sh', str(Taken_wortel/'voorafVertaald.sh'), '--entry', beginpunt,
                    '--profile', eigenWaarde.uitvoerbewerking_doel, '--heap-words', str(eigenWaarde.heap_Aantal_woorden), '-o', str(HR_pad)]
            if universeleTekenweergave: opdracht.append('--ucn')
            for Toewijzen_WAARDE in exportvermeldingen: opdracht.extend(['--export', Toewijzen_WAARDE])
            opdracht.extend(str(pad) for pad in eigenWaarde.pad_Lijst)
            resultaat = subprocess.run(opdracht, stdout=subprocess.PIPE, stderr=subprocess.PIPE)
            if resultaat.returncode: raise compilatiefout(resultaat.stderr.decode('utf-8', 'replace'))
            return HR_pad.read_text()

def starten():
    raise SystemExit(subprocess.call(['sh', str(Taken_wortel/'voorafVertaald.sh')] + sys.argv[1:]))

if __name__ == '__main__': starten()
