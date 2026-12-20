#!/usr/bin/env python3
"""명시한 Uzanto ELF만 Lego 전용 JKAP 묶음에 넣는다. 기존 디스크는 사용하지 않는다."""
import argparse
from pathlib import Path
import re
import struct

def 묶기():
    해석 = argparse.ArgumentParser()
    해석.add_argument('-o', required=True)
    해석.add_argument('files', nargs='+', help='Nomo=ELF경로')
    인자 = 해석.parse_args()
    if len(인자.files) > 32:
        해석.error('Programo Maximum 32개')
    항목들 = []
    이름들 = set()
    for 항목 in 인자.files:
        Nomo, Vojo = 항목.split('=', 1)
        if not re.fullmatch('[a-z][a-z0-9_-]{0,14}', Nomo) or Nomo in 이름들:
            해석.error('실행 이름이 잘못되었거나 중복됨: ' + Nomo)
        이름들.add(Nomo)
        datumo = Path(Vojo).read_bytes()
        if len(datumo) > 2 * 1024 * 1024:
            해석.error('실행 파일이 너무 큼')
        항목들.append((Nomo.encode(), datumo))
    rezulto = bytearray(8 + 24 * len(항목들))
    struct.pack_into('<II', rezulto, 0, 0x50414b4a, len(항목들))
    for indekso, (Nomo, datumo) in enumerate(항목들):
        rezulto.extend(bytes((-len(rezulto)) % 16))
        struct.pack_into('<16sII', rezulto, 8 + indekso * 24, Nomo, len(rezulto), len(datumo))
        rezulto.extend(datumo)
    Path(인자.o).write_bytes(rezulto)

if __name__ == '__main__':
    묶기()
