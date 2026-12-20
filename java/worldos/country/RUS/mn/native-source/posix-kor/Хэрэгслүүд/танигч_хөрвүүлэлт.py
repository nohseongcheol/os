#!/usr/bin/env python3
"""Монгол C 식별자만 UCN으로 옮긴다. мөр_утга_6ca8363c·문자·주석·include 파일명은 보존한다."""
import argparse
from pathlib import Path
import re

токен_утга = re.compile(r'(?P<보존>//[^\n]*|/\*.*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|^[ \t]*#[ \t]*include[ \t]*<[^>]*>)|(?P<танигч_утга>[^\W\d]\w*)', re.S | re.M)

def 변환(ЭХ):
    def байрлуулах_утга(일치):
        if 일치.lastgroup == '보존':
            return 일치[0]
        return ''.join(тэмдэгт_утга if ord(тэмдэгт_утга) < 128 else
                       ('\\u%04x' if ord(тэмдэгт_утга) <= 65535 else '\\U%08x') % ord(тэмдэгт_утга)
                       for тэмдэгт_утга in 일치[0])
    return токен_утга.sub(байрлуулах_утга, ЭХ)

def Гүйцэтгэх_команд():
    해석기 = argparse.ArgumentParser()
    해석기.add_argument('원본', type=Path)
    해석기.add_argument('Хариу', type=Path)
    인수 = 해석기.parse_args()
    for Файл in sorted(인수.원본.rglob('*')):
        if Файл.suffix not in ('.c', '.h'):
            continue
        Хариу = 인수.Хариу / Файл.relative_to(인수.원본)
        Хариу.parent.mkdir(parents=True, exist_ok=True)
        새원문 = 변환(Файл.read_text())
        if not Хариу.exists() or Хариу.read_text() != 새원문:
            Хариу.write_text(새원문)

if __name__ == '__main__':
    Гүйцэтгэх_команд()
