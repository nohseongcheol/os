#!/usr/bin/env python3
"""명시한 Ахапхәаҩ_иитәу ELF만 읽기 전용 JKAP 묶음에 넣는다. 기존 디스크는 사용하지 않는다."""
import argparse
from pathlib import Path
import re
import struct

def 묶기():
    해석 = argparse.ArgumentParser()
    해석.add_argument('-o', required=True)
    해석.add_argument('files', nargs='+', help='Ахьӡ=ELF경로')
    인자 = 해석.parse_args()
    if len(인자.files) > 32:
        해석.error('Апрограмма Амаксимум 32개')
    항목들 = []
    이름들 = set()
    for 항목 in 인자.files:
        Ахьӡ, 경로 = 항목.split('=', 1)
        if not re.fullmatch('[a-z][a-z0-9_-]{0,14}', Ахьӡ) or Ахьӡ in 이름들:
            해석.error('실행 이름이 잘못되었거나 중복됨: ' + Ахьӡ)
        이름들.add(Ахьӡ)
        자료 = Path(경로).read_bytes()
        if len(자료) > 2 * 1024 * 1024:
            해석.error('실행 파일이 너무 큼')
        항목들.append((Ахьӡ.encode(), 자료))
    Алҵшәа = bytearray(8 + 24 * len(항목들))
    struct.pack_into('<II', Алҵшәа, 0, 0x50414b4a, len(항목들))
    for аиндекс, (Ахьӡ, 자료) in enumerate(항목들):
        Алҵшәа.extend(bytes((-len(Алҵшәа)) % 16))
        struct.pack_into('<16sII', Алҵшәа, 8 + аиндекс * 24, Ахьӡ, len(Алҵшәа), len(자료))
        Алҵшәа.extend(자료)
    Path(인자.o).write_bytes(Алҵшәа)

if __name__ == '__main__':
    묶기()
