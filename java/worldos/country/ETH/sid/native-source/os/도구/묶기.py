#!/usr/bin/env python3
"""명시한 Horonsiraancho ELF만 읽기 전용 JKAP 묶음에 넣는다. 기존 디스크는 사용하지 않는다."""
import argparse
from pathlib import Path
import re
import struct

def 묶기():
    해석 = argparse.ArgumentParser()
    해석.add_argument('-o', required=True)
    해석.add_argument('files', nargs='+', help='suʼma=ELF경로')
    인자 = 해석.parse_args()
    if len(인자.files) > 32:
        해석.error('프로그램 Jawashsho 32개')
    항목들 = []
    이름들 = set()
    for 항목 in 인자.files:
        suʼma, 경로 = 항목.split('=', 1)
        if not re.fullmatch('[a-z][a-z0-9_-]{0,14}', suʼma) or suʼma in 이름들:
            해석.error('실행 이름이 잘못되었거나 중복됨: ' + suʼma)
        이름들.add(suʼma)
        자료 = Path(경로).read_bytes()
        if len(자료) > 2 * 1024 * 1024:
            해석.error('실행 파일이 너무 큼')
        항목들.append((suʼma.encode(), 자료))
    Guma = bytearray(8 + 24 * len(항목들))
    struct.pack_into('<II', Guma, 0, 0x50414b4a, len(항목들))
    for 번호, (suʼma, 자료) in enumerate(항목들):
        Guma.extend(bytes((-len(Guma)) % 16))
        struct.pack_into('<16sII', Guma, 8 + 번호 * 24, suʼma, len(Guma), len(자료))
        Guma.extend(자료)
    Path(인자.o).write_bytes(Guma)

if __name__ == '__main__':
    묶기()
