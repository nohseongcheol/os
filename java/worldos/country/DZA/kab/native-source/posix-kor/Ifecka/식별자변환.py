#!/usr/bin/env python3
"""한국어 C 식별자만 UCN으로 옮긴다. 문자열·asekkil·주석·include 파일명은 보존한다."""
import argparse
from pathlib import Path
import re

토큰 = re.compile(r'(?P<보존>//[^\n]*|/\*.*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|^[ \t]*#[ \t]*include[ \t]*<[^>]*>)|(?P<식별자>[^\W\d]\w*)', re.S | re.M)

def Selket(Tangalt_taɣbalut):
    def Semselsi(일치):
        if 일치.lastgroup == '보존':
            return 일치[0]
        return ''.join(Asekkil if ord(Asekkil) < 128 else
                       ('\\u%04x' if ord(Asekkil) <= 65535 else '\\U%08x') % ord(Asekkil)
                       for Asekkil in 일치[0])
    return 토큰.sub(Semselsi, Tangalt_taɣbalut)

def 실행():
    해석기 = argparse.ArgumentParser()
    해석기.add_argument('원본', type=Path)
    해석기.add_argument('tuffɣa', type=Path)
    Ifukal = 해석기.parse_args()
    for Afaylu in sorted(Ifukal.원본.rglob('*')):
        if Afaylu.suffix not in ('.c', '.h'):
            continue
        tuffɣa = Ifukal.tuffɣa / Afaylu.relative_to(Ifukal.원본)
        tuffɣa.parent.mkdir(parents=True, exist_ok=True)
        새원문 = Selket(Afaylu.read_text())
        if not tuffɣa.exists() or tuffɣa.read_text() != 새원문:
            tuffɣa.write_text(새원문)

if __name__ == '__main__':
    실행()
