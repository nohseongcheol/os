#!/usr/bin/env python3
"""한국어 C 식별자만 UCN으로 옮긴다. სტრიქონი_მნიშვნელობა·문자·주석·include 파일명은 보존한다."""
import argparse
from pathlib import Path
import re

ჟეტონი_მნიშვნელობა = re.compile(r'(?P<보존>//[^\n]*|/\*.*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|^[ \t]*#[ \t]*include[ \t]*<[^>]*>)|(?P<იდენტიფიკატორი_მნიშვნელობა>[^\W\d]\w*)', re.S | re.M)

def გარდაქმნა(წყარო):
    def ჩანაცვლება_მნიშვნელობა(일치):
        if 일치.lastgroup == '보존':
            return 일치[0]
        return ''.join(სიმბოლო_მნიშვნელობა_068c2631 if ord(სიმბოლო_მნიშვნელობა_068c2631) < 128 else
                       ('\\u%04x' if ord(სიმბოლო_მნიშვნელობა_068c2631) <= 65535 else '\\U%08x') % ord(სიმბოლო_მნიშვნელობა_068c2631)
                       for სიმბოლო_მნიშვნელობა_068c2631 in 일치[0])
    return ჟეტონი_მნიშვნელობა.sub(ჩანაცვლება_მნიშვნელობა, წყარო)

def შესრულება_ბრძანება():
    해석기 = argparse.ArgumentParser()
    해석기.add_argument('원본', type=Path)
    해석기.add_argument('გამოტანა', type=Path)
    არგუმენტები = 해석기.parse_args()
    for ფაილი in sorted(არგუმენტები.원본.rglob('*')):
        if ფაილი.suffix not in ('.c', '.h'):
            continue
        გამოტანა = არგუმენტები.გამოტანა / ფაილი.relative_to(არგუმენტები.원본)
        გამოტანა.parent.mkdir(parents=True, exist_ok=True)
        새원문 = გარდაქმნა(ფაილი.read_text())
        if not გამოტანა.exists() or გამოტანა.read_text() != 새원문:
            გამოტანა.write_text(새원문)

if __name__ == '__main__':
    შესრულება_ბრძანება()
