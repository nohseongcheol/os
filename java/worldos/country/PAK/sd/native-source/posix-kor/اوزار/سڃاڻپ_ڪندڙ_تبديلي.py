#!/usr/bin/env python3
"""한국어 C 식별자만 UCN으로 옮긴다. اسٽرنگ_قدر·문자·주석·include 파일명은 보존한다."""
import argparse
from pathlib import Path
import re

ٽوڪن_قدر = re.compile(r'(?P<보존>//[^\n]*|/\*.*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|^[ \t]*#[ \t]*include[ \t]*<[^>]*>)|(?P<سڃاڻپ_ڪندڙ_قدر>[^\W\d]\w*)', re.S | re.M)

def 변환(ماخذ):
    def بدلو_قدر(일치):
        if 일치.lastgroup == '보존':
            return 일치[0]
        return ''.join(ڪريڪٽر_قدر if ord(ڪريڪٽر_قدر) < 128 else
                       ('\\u%04x' if ord(ڪريڪٽر_قدر) <= 65535 else '\\U%08x') % ord(ڪريڪٽر_قدر)
                       for ڪريڪٽر_قدر in 일치[0])
    return ٽوڪن_قدر.sub(بدلو_قدر, ماخذ)

def تعميل_ڪرڻ_حڪم():
    해석기 = argparse.ArgumentParser()
    해석기.add_argument('원본', type=Path)
    해석기.add_argument('آئوٽ_پٽ', type=Path)
    인수 = 해석기.parse_args()
    for فائل in sorted(인수.원본.rglob('*')):
        if فائل.suffix not in ('.c', '.h'):
            continue
        آئوٽ_پٽ = 인수.آئوٽ_پٽ / فائل.relative_to(인수.원본)
        آئوٽ_پٽ.parent.mkdir(parents=True, exist_ok=True)
        새원문 = 변환(فائل.read_text())
        if not آئوٽ_پٽ.exists() or آئوٽ_پٽ.read_text() != 새원문:
            آئوٽ_پٽ.write_text(새원문)

if __name__ == '__main__':
    تعميل_ڪرڻ_حڪم()
