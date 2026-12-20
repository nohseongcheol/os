#!/usr/bin/env python3
"""Português C 식별자만 UCN으로 옮긴다. cadeia_VALOR·Caracteres·주석·include 파일명은 보존한다."""
import argparse
from pathlib import Path
import re

token_VALOR = re.compile(r'(?P<보존>//[^\n]*|/\*.*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|^[ \t]*#[ \t]*include[ \t]*<[^>]*>)|(?P<identificador_VALOR>[^\W\d]\w*)', re.S | re.M)

def CONVERTER_VALOR(códigoFonte):
    def MUDAR_VALOR(éIgual):
        if éIgual.lastgroup == '보존':
            return éIgual[0]
        return ''.join(caractere_VALOR if ord(caractere_VALOR) < 128 else
                       ('\\u%04x' if ord(caractere_VALOR) <= 65535 else '\\U%08x') % ord(caractere_VALOR)
                       for caractere_VALOR in éIgual[0])
    return token_VALOR.sub(MUDAR_VALOR, códigoFonte)

def Executar_comando():
    analisador_48ee4b1b = argparse.ArgumentParser()
    analisador_48ee4b1b.add_argument('original', type=Path)
    analisador_48ee4b1b.add_argument('saídaTexto', type=Path)
    argumentos = analisador_48ee4b1b.parse_args()
    for ficheiro in sorted(argumentos.original.rglob('*')):
        if ficheiro.suffix not in ('.c', '.h'):
            continue
        saídaTexto = argumentos.saídaTexto / ficheiro.relative_to(argumentos.original)
        saídaTexto.parent.mkdir(parents=True, exist_ok=True)
        novaFonte = CONVERTER_VALOR(ficheiro.read_text())
        if not saídaTexto.exists() or saídaTexto.read_text() != novaFonte:
            saídaTexto.write_text(novaFonte)

if __name__ == '__main__':
    Executar_comando()
