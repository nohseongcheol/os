#!/usr/bin/env python3
"""새 파일에만 JKSTORE1 전용 روڪيو_قدر 매체를 만든다. 기존 فائل/장치는 덮어쓰지 않는다."""
import argparse
from pathlib import Path
import struct

def ٺاھيو_داخلا(راههه):
    with Path(راههه).open('xb') as آئوٽ_پٽ:
        머리 = bytearray(512)
        struct.pack_into('<8sII', 머리, 0, b'JKSTORE1', 2048, 0x3153464a)
        آئوٽ_پٽ.write(머리)
        آئوٽ_پٽ.truncate(2048 * 512)

if __name__ == '__main__':
    해석기 = argparse.ArgumentParser(description=__doc__)
    해석기.add_argument('راههه')
    인수 = 해석기.parse_args()
    ٺاھيو_داخلا(인수.راههه)
