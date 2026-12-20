#!/usr/bin/env python3
"""한국어 C 식별자만 UCN으로 옮긴다. 문자열·문자·주석·include 파일명은 보존한다."""
import argparse
from pathlib import Path
import re

토큰 = re.compile(r'(?P<보존>//[^\n]*|/\*.*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|^[ \t]*#[ \t]*include[ \t]*<[^>]*>)|(?P<식별자>[^\W\d]\w*)', re.S | re.M)

def Convertir(FONTE):
    def Trocar(일치):
        if 일치.lastgroup == '보존':
            return 일치[0]
        return ''.join(글자 if ord(글자) < 128 else
                       ('\\u%04x' if ord(글자) <= 65535 else '\\U%08x') % ord(글자)
                       for 글자 in 일치[0])
    return 토큰.sub(Trocar, FONTE)

def 실행():
    해석기 = argparse.ArgumentParser()
    해석기.add_argument('원본', type=Path)
    해석기.add_argument('Salida', type=Path)
    Argumentu = 해석기.parse_args()
    for Ficheru in sorted(Argumentu.원본.rglob('*')):
        if Ficheru.suffix not in ('.c', '.h'):
            continue
        Salida = Argumentu.Salida / Ficheru.relative_to(Argumentu.원본)
        Salida.parent.mkdir(parents=True, exist_ok=True)
        새원문 = Convertir(Ficheru.read_text())
        if not Salida.exists() or Salida.read_text() != 새원문:
            Salida.write_text(새원문)

if __name__ == '__main__':
    실행()
