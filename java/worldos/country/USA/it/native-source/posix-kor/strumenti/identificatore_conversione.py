#!/usr/bin/env python3
"""Italiano C 식별자만 UCN으로 옮긴다. stringa_VALORE·Caratteri·주석·include 파일명은 보존한다."""
import argparse
from pathlib import Path
import re

token_VALORE = re.compile(r'(?P<보존>//[^\n]*|/\*.*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|^[ \t]*#[ \t]*include[ \t]*<[^>]*>)|(?P<identificatore_VALORE>[^\W\d]\w*)', re.S | re.M)

def CONVERTI_VALORE(codiceSorgente):
    def RIMPIAZZA_VALORE(èUguale):
        if èUguale.lastgroup == '보존':
            return èUguale[0]
        return ''.join(carattere_VALORE if ord(carattere_VALORE) < 128 else
                       ('\\u%04x' if ord(carattere_VALORE) <= 65535 else '\\U%08x') % ord(carattere_VALORE)
                       for carattere_VALORE in èUguale[0])
    return token_VALORE.sub(RIMPIAZZA_VALORE, codiceSorgente)

def Esegui_comando():
    parser_48ee4b1b = argparse.ArgumentParser()
    parser_48ee4b1b.add_argument('originale', type=Path)
    parser_48ee4b1b.add_argument('uscitaTesto', type=Path)
    argomenti = parser_48ee4b1b.parse_args()
    for file in sorted(argomenti.originale.rglob('*')):
        if file.suffix not in ('.c', '.h'):
            continue
        uscitaTesto = argomenti.uscitaTesto / file.relative_to(argomenti.originale)
        uscitaTesto.parent.mkdir(parents=True, exist_ok=True)
        nuovoSorgente = CONVERTI_VALORE(file.read_text())
        if not uscitaTesto.exists() or uscitaTesto.read_text() != nuovoSorgente:
            uscitaTesto.write_text(nuovoSorgente)

if __name__ == '__main__':
    Esegui_comando()
