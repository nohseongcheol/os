#!/usr/bin/env python3
"""Indietro_articolo Python 경로를 Java 미리 번역기에 연결한다. TRADUCI_fonte 구현은 StrumentiJava/에 있다."""
from pathlib import Path
import subprocess
import sys
import tempfile
from compilatore import errore_di_compilazione

azione_radice = Path(__file__).resolve().parent

class computer_CODICE_compilatore:
    def __init__(valoreProprioDellIstanza, classiDiIngresso, esecuzione_target='kernel', heap_Conteggio_parole=262144):
        valoreProprioDellIstanza.percorso_elenco = [dati.percorso for dati in classiDiIngresso]
        valoreProprioDellIstanza.esecuzione_target = esecuzione_target
        valoreProprioDellIstanza.heap_Conteggio_parole = heap_Conteggio_parole

    def generare(valoreProprioDellIstanza, punto_di_ingresso, vociEsportate, notazioneUniversaleDeiCaratteri=False):
        with tempfile.TemporaryDirectory(prefix='java-aot-') as Attività:
            KR_percorso = Path(Attività)/'generated.c'
            comando = ['sh', str(azione_radice/'compilaInAnticipo.sh'), '--entry', punto_di_ingresso,
                    '--profile', valoreProprioDellIstanza.esecuzione_target, '--heap-words', str(valoreProprioDellIstanza.heap_Conteggio_parole), '-o', str(KR_percorso)]
            if notazioneUniversaleDeiCaratteri: comando.append('--ucn')
            for Assegna_VALORE in vociEsportate: comando.extend(['--export', Assegna_VALORE])
            comando.extend(str(percorso) for percorso in valoreProprioDellIstanza.percorso_elenco)
            risultato = subprocess.run(comando, stdout=subprocess.PIPE, stderr=subprocess.PIPE)
            if risultato.returncode: raise errore_di_compilazione(risultato.stderr.decode('utf-8', 'replace'))
            return KR_percorso.read_text()

def avvia():
    raise SystemExit(subprocess.call(['sh', str(azione_radice/'compilaInAnticipo.sh')] + sys.argv[1:]))

if __name__ == '__main__': avvia()
