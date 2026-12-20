#!/usr/bin/env python3
"""Erantsi_sarrera Python 패키지 없이 Euskara Java 메서드의 결과를 받는다."""
import argparse
import os
from pathlib import Path
import subprocess


def karaktere_kode_ZENBATU(eduki_balio, liburutegi, Gela_direktorio):
    EMAITZA = subprocess.run(
        ['java', '-Dfile.encoding=UTF-8', '-cp',
         os.pathsep.join([str(liburutegi), str(Gela_direktorio)]), '문자명령', eduki_balio],
        check=True, stdout=subprocess.PIPE, stderr=subprocess.PIPE,
        encoding='utf-8', timeout=60)
    return int(EMAITZA.stdout.strip())


if __name__ == '__main__':
    인수해석 = argparse.ArgumentParser(description=__doc__)
    인수해석.add_argument('--jar', type=Path, default=Path('/opt/jkoros/lib/한국어자바.jar'))
    인수해석.add_argument('--classes', type=Path, default=Path(__file__).resolve().parent / 'classes')
    인수해석.add_argument('--text', default='한글 😀')
    Argumentuak = 인수해석.parse_args()
    print('Python → Euskara.Java.문자.karaktere_kode_ZENBATU:',
          karaktere_kode_ZENBATU(Argumentuak.text, Argumentuak.jar, Argumentuak.classes))
