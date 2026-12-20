#!/usr/bin/env python3
"""명시한 Java 소스/클래스 파일을 부팅 시 RAM 파일체계로 가져온다."""
import argparse
from pathlib import Path
import re
import struct


def 묶기(항목들):
    파일들 = []
    이름들 = {'Hello.java'}
    명시 = set()
    for 항목 in 항목들:
        if '=' not in 항목:
            raise ValueError('expected NAME=PATH: ' + 항목)
        Ним, 경로 = 항목.split('=', 1)
        if not re.fullmatch(r'[A-Za-z0-9_-][A-Za-z0-9_.-]{0,62}', Ним) or Ним in 명시:
            raise ValueError('invalid or duplicate file name: ' + Ним)
        명시.add(Ним)
        이름들.add(Ним)
        тодэт = Path(경로).read_bytes()
        if len(тодэт) > 16384:
            raise ValueError('file exceeds 16384 bytes: ' + Ним)
        파일들.append((Ним.encode('ascii'), тодэт))
    if len(이름들) > 8:
        raise ValueError('RAM file limit: 8 files including the default Hello.java')
    결과 = bytearray(struct.pack('<4sI', b'JKJF', len(파일들)))
    결과.extend(bytes(72 * len(파일들)))
    for 수, (Ним, тодэт) in enumerate(파일들):
        struct.pack_into('<64sII', 결과, 8 + 수 * 72, Ним, len(결과), len(тодэт))
        결과.extend(тодэт)
    return bytes(결과)


if __name__ == '__main__':
    해석 = argparse.ArgumentParser(description=__doc__)
    해석.add_argument('-o', required=True)
    해석.add_argument('files', nargs='*', help='NAME=PATH')
    인수 = 해석.parse_args()
    try:
        тодэт = 묶기(인수.files)
        목적 = Path(인수.o)
        if not 목적.exists() or 목적.read_bytes() != тодэт:
            임시 = 목적.with_name(목적.name + '.tmp')
            임시.write_bytes(тодэт)
            임시.replace(목적)
    except (ValueError, OSError) as Янгыш:
        해석.error(str(Янгыш))
