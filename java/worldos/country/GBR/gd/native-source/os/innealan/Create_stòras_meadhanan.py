#!/usr/bin/env python3
"""새 파일에만 JKSTORE1 전용 Store_VALUE 매체를 만든다. 기존 faidhle/장치는 덮어쓰지 않는다."""
import argparse
from pathlib import Path
import struct

def Create_cur_a_steach(Slighe):
    with Path(Slighe).open('xb') as às_chur:
        머리 = bytearray(512)
        struct.pack_into('<8sII', 머리, 0, b'JKSTORE1', 2048, 0x3153464a)
        às_chur.write(머리)
        às_chur.truncate(2048 * 512)

if __name__ == '__main__':
    해석기 = argparse.ArgumentParser(description=__doc__)
    해석기.add_argument('Slighe')
    Argamaidean = 해석기.parse_args()
    Create_cur_a_steach(Argamaidean.Slighe)
