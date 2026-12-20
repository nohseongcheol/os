#!/usr/bin/env python3
"""한국어 C 식별자만 UCN으로 옮긴다. 문자열·문자·주석·include 파일명은 보존한다."""
import argparse
from pathlib import Path
import re

토큰 = re.compile(r'(?P<보존>//[^\n]*|/\*.*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|^[ \t]*#[ \t]*include[ \t]*<[^>]*>)|(?P<식별자>[^\W\d]\w*)', re.S | re.M)

def Amdreiñ(Tarzh):
    def Amsaviñ(일치):
        if 일치.lastgroup == '보존':
            return 일치[0]
        return ''.join(Arouezennoù if ord(Arouezennoù) < 128 else
                       ('\\u%04x' if ord(Arouezennoù) <= 65535 else '\\U%08x') % ord(Arouezennoù)
                       for Arouezennoù in 일치[0])
    return 토큰.sub(Amsaviñ, Tarzh)

def 실행():
    해석기 = argparse.ArgumentParser()
    해석기.add_argument('원본', type=Path)
    해석기.add_argument('Ec_hankad', type=Path)
    Arventennoù = 해석기.parse_args()
    for Restr in sorted(Arventennoù.원본.rglob('*')):
        if Restr.suffix not in ('.c', '.h'):
            continue
        Ec_hankad = Arventennoù.Ec_hankad / Restr.relative_to(Arventennoù.원본)
        Ec_hankad.parent.mkdir(parents=True, exist_ok=True)
        새원문 = Amdreiñ(Restr.read_text())
        if not Ec_hankad.exists() or Ec_hankad.read_text() != 새원문:
            Ec_hankad.write_text(새원문)

if __name__ == '__main__':
    실행()
