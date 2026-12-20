#!/usr/bin/env python3
"""한국어 C 식별자만 UCN으로 옮긴다. 문자열·문자·주석·include 파일명은 보존한다."""
import argparse
from pathlib import Path
import re

토큰 = re.compile(r'(?P<보존>//[^\n]*|/\*.*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|^[ \t]*#[ \t]*include[ \t]*<[^>]*>)|(?P<식별자>[^\W\d]\w*)', re.S | re.M)

def 변환(श्रोोत):
    def बदलू(일치):
        if 일치.lastgroup == '보존':
            return 일치[0]
        return ''.join(글자 if ord(글자) < 128 else
                       ('\\u%04x' if ord(글자) <= 65535 else '\\U%08x') % ord(글자)
                       for 글자 in 일치[0])
    return 토큰.sub(बदलू, श्रोोत)

def 실행():
    해석기 = argparse.ArgumentParser()
    해석기.add_argument('원본', type=Path)
    해석기.add_argument('आउटपुट', type=Path)
    आर्गुमेंट्स = 해석기.parse_args()
    for फाइल in sorted(आर्गुमेंट्स.원본.rglob('*')):
        if फाइल.suffix not in ('.c', '.h'):
            continue
        आउटपुट = आर्गुमेंट्स.आउटपुट / फाइल.relative_to(आर्गुमेंट्स.원본)
        आउटपुट.parent.mkdir(parents=True, exist_ok=True)
        새원문 = 변환(फाइल.read_text())
        if not आउटपुट.exists() or आउटपुट.read_text() != 새원문:
            आउटपुट.write_text(새원문)

if __name__ == '__main__':
    실행()
