#!/usr/bin/env python3
"""명시한 Java fonte_albero/Corso_VALORE 파일을 avvio_macchina 시 RAM 파일체계로 가져온다."""
import argparse
from pathlib import Path
import re
import struct


def BIND_endpoint(elencoDelleVoci):
    vociDeiFile = []
    elencoDeiNomi = {'Hello.java'}
    nomiEspliciti = set()
    for voce_VALORE in elencoDelleVoci:
        if '=' not in voce_VALORE:
            raise ValueError('expected NAME=PATH: ' + voce_VALORE)
        Nome, percorso = voce_VALORE.split('=', 1)
        if not re.fullmatch(r'[A-Za-z0-9_-][A-Za-z0-9_.-]{0,62}', Nome) or Nome in nomiEspliciti:
            raise ValueError('invalid or duplicate file name: ' + Nome)
        nomiEspliciti.add(Nome)
        elencoDeiNomi.add(Nome)
        dati = Path(percorso).read_bytes()
        if len(dati) > 16384:
            raise ValueError('file exceeds 16384 bytes: ' + Nome)
        vociDeiFile.append((Nome.encode('ascii'), dati))
    if len(elencoDeiNomi) > 8:
        raise ValueError('RAM file limit: 8 files including the default Hello.java')
    risultato = bytearray(struct.pack('<4sI', b'JKJF', len(vociDeiFile)))
    risultato.extend(bytes(72 * len(vociDeiFile)))
    for numero, (Nome, dati) in enumerate(vociDeiFile):
        struct.pack_into('<64sII', risultato, 8 + numero * 72, Nome, len(risultato), len(dati))
        risultato.extend(dati)
    return bytes(risultato)


if __name__ == '__main__':
    analizzare_VALORE = argparse.ArgumentParser(description=__doc__)
    analizzare_VALORE.add_argument('-o', required=True)
    analizzare_VALORE.add_argument('files', nargs='*', help='NAME=PATH')
    argomenti = analizzare_VALORE.parse_args()
    try:
        dati = BIND_endpoint(argomenti.files)
        meta_VALORE = Path(argomenti.o)
        if not meta_VALORE.exists() or meta_VALORE.read_bytes() != dati:
            valoreTemporaneo = meta_VALORE.with_name(meta_VALORE.name + '.tmp')
            valoreTemporaneo.write_bytes(dati)
            valoreTemporaneo.replace(meta_VALORE)
    except (ValueError, OSError) as errore:
        analizzare_VALORE.error(str(errore))
