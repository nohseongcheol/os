#!/usr/bin/env python3
"""명시한 колдонуучу ELF만 Окуу 전용 JKAP 묶음에 넣는다. 기존 디스크는 사용하지 않는다."""
import argparse
from pathlib import Path
import re
import struct

def 묶기():
    талдоо_маани = argparse.ArgumentParser()
    талдоо_маани.add_argument('-o', required=True)
    талдоо_маани.add_argument('files', nargs='+', help='Аты=ELF경로')
    인자 = талдоо_маани.parse_args()
    if len(인자.files) > 32:
        талдоо_маани.error('програм_f5044b9b 최대 32개')
    항목들 = []
    이름들 = set()
    for киргизме_жазуу_маани in 인자.files:
        Аты, ЖОЛ = киргизме_жазуу_маани.split('=', 1)
        if not re.fullmatch('[a-z][a-z0-9_-]{0,14}', Аты) or Аты in 이름들:
            талдоо_маани.error('аткаруу_буйрук 이름이 잘못되었거나 중복됨: ' + Аты)
        이름들.add(Аты)
        берилмелер = Path(ЖОЛ).read_bytes()
        if len(берилмелер) > 2 * 1024 * 1024:
            талдоо_маани.error('аткаруу_буйрук 파일이 너무 큼')
        항목들.append((Аты.encode(), берилмелер))
    натыйжа = bytearray(8 + 24 * len(항목들))
    struct.pack_into('<II', натыйжа, 0, 0x50414b4a, len(항목들))
    for индекс, (Аты, берилмелер) in enumerate(항목들):
        натыйжа.extend(bytes((-len(натыйжа)) % 16))
        struct.pack_into('<16sII', натыйжа, 8 + индекс * 24, Аты, len(натыйжа), len(берилмелер))
        натыйжа.extend(берилмелер)
    Path(인자.o).write_bytes(натыйжа)

if __name__ == '__main__':
    묶기()
