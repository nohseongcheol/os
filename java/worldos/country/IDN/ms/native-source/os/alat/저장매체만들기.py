#!/usr/bin/env python3
"""새 파일에만 JKSTORE1 전용 stor_VALUE 매체를 만든다. 기존 Fail/장치는 덮어쓰지 않는다."""
import argparse
from pathlib import Path
import struct

def cipta_pemasukan(LALUAN):
    with Path(LALUAN).open('xb') as output:
        머리 = bytearray(512)
        struct.pack_into('<8sII', 머리, 0, b'JKSTORE1', 2048, 0x3153464a)
        output.write(머리)
        output.truncate(2048 * 512)

if __name__ == '__main__':
    penghurai_48ee4b1b = argparse.ArgumentParser(description=__doc__)
    penghurai_48ee4b1b.add_argument('LALUAN')
    Argumen = penghurai_48ee4b1b.parse_args()
    cipta_pemasukan(Argumen.LALUAN)
