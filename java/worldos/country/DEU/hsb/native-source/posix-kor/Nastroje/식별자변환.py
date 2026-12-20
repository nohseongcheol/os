#!/usr/bin/env python3
"""한국어 C 식별자만 UCN으로 옮긴다. 문자열·문자·주석·include 파일명은 보존한다."""
import argparse
from pathlib import Path
import re

토큰 = re.compile(r'(?P<보존>//[^\n]*|/\*.*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|^[ \t]*#[ \t]*include[ \t]*<[^>]*>)|(?P<식별자>[^\W\d]\w*)', re.S | re.M)

def 변환(Žórłowy_kod):
    def Wuměnić(일치):
        if 일치.lastgroup == '보존':
            return 일치[0]
        return ''.join(Znamješko if ord(Znamješko) < 128 else
                       ('\\u%04x' if ord(Znamješko) <= 65535 else '\\U%08x') % ord(Znamješko)
                       for Znamješko in 일치[0])
    return 토큰.sub(Wuměnić, Žórłowy_kod)

def 실행():
    해석기 = argparse.ArgumentParser()
    해석기.add_argument('원본', type=Path)
    해석기.add_argument('Wudaće', type=Path)
    인수 = 해석기.parse_args()
    for Dataja in sorted(인수.원본.rglob('*')):
        if Dataja.suffix not in ('.c', '.h'):
            continue
        Wudaće = 인수.Wudaće / Dataja.relative_to(인수.원본)
        Wudaće.parent.mkdir(parents=True, exist_ok=True)
        새원문 = 변환(Dataja.read_text())
        if not Wudaće.exists() or Wudaće.read_text() != 새원문:
            Wudaće.write_text(새원문)

if __name__ == '__main__':
    실행()
