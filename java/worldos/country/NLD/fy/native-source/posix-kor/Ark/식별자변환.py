#!/usr/bin/env python3
"""한국어 C 식별자만 UCN으로 옮긴다. 문자열·문자·주석·include 파일명은 보존한다."""
import argparse
from pathlib import Path
import re

토큰 = re.compile(r'(?P<보존>//[^\n]*|/\*.*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|^[ \t]*#[ \t]*include[ \t]*<[^>]*>)|(?P<식별자>[^\W\d]\w*)', re.S | re.M)

def 변환(Boarne_koade):
    def Ferfange(일치):
        if 일치.lastgroup == '보존':
            return 일치[0]
        return ''.join(Teken if ord(Teken) < 128 else
                       ('\\u%04x' if ord(Teken) <= 65535 else '\\U%08x') % ord(Teken)
                       for Teken in 일치[0])
    return 토큰.sub(Ferfange, Boarne_koade)

def 실행():
    해석기 = argparse.ArgumentParser()
    해석기.add_argument('원본', type=Path)
    해석기.add_argument('Utkomst', type=Path)
    Arguminten = 해석기.parse_args()
    for Bestân in sorted(Arguminten.원본.rglob('*')):
        if Bestân.suffix not in ('.c', '.h'):
            continue
        Utkomst = Arguminten.Utkomst / Bestân.relative_to(Arguminten.원본)
        Utkomst.parent.mkdir(parents=True, exist_ok=True)
        새원문 = 변환(Bestân.read_text())
        if not Utkomst.exists() or Utkomst.read_text() != 새원문:
            Utkomst.write_text(새원문)

if __name__ == '__main__':
    실행()
