#!/usr/bin/env python3
"""한국어 C 식별자만 UCN으로 옮긴다. 문자열·문자·주석·include 파일명은 보존한다."""
import argparse
from pathlib import Path
import re

토큰 = re.compile(r'(?P<보존>//[^\n]*|/\*.*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|^[ \t]*#[ \t]*include[ \t]*<[^>]*>)|(?P<식별자>[^\W\d]\w*)', re.S | re.M)

def Претвори(ИЗВОР):
    def Замени(일치):
        if 일치.lastgroup == '보존':
            return 일치[0]
        return ''.join(Знак if ord(Знак) < 128 else
                       ('\\u%04x' if ord(Знак) <= 65535 else '\\U%08x') % ord(Знак)
                       for Знак in 일치[0])
    return 토큰.sub(Замени, ИЗВОР)

def 실행():
    해석기 = argparse.ArgumentParser()
    해석기.add_argument('원본', type=Path)
    해석기.add_argument('Излаз', type=Path)
    Аргументи = 해석기.parse_args()
    for Датотека in sorted(Аргументи.원본.rglob('*')):
        if Датотека.suffix not in ('.c', '.h'):
            continue
        Излаз = Аргументи.Излаз / Датотека.relative_to(Аргументи.원본)
        Излаз.parent.mkdir(parents=True, exist_ok=True)
        새원문 = Претвори(Датотека.read_text())
        if not Излаз.exists() or Излаз.read_text() != 새원문:
            Излаз.write_text(새원문)

if __name__ == '__main__':
    실행()
