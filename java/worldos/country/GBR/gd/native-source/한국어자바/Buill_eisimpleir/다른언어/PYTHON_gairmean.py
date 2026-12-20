#!/usr/bin/env python3
"""추가 Python 패키지 없이 한국어 Java 메서드의 결과를 받는다."""
import argparse
import os
from pathlib import Path
import subprocess


def còd_a_charactair_COUNT(susbaint_VALUE, leabhar_lann, clas_eòlaire):
    tomhas = subprocess.run(
        ['java', '-Dfile.encoding=UTF-8', '-cp',
         os.pathsep.join([str(leabhar_lann), str(clas_eòlaire)]), '문자명령', susbaint_VALUE],
        check=True, stdout=subprocess.PIPE, stderr=subprocess.PIPE,
        encoding='utf-8', timeout=60)
    return int(tomhas.stdout.strip())


if __name__ == '__main__':
    인수해석 = argparse.ArgumentParser(description=__doc__)
    인수해석.add_argument('--jar', type=Path, default=Path('/opt/jkoros/lib/한국어자바.jar'))
    인수해석.add_argument('--classes', type=Path, default=Path(__file__).resolve().parent / 'classes')
    인수해석.add_argument('--text', default='한글 😀')
    Argamaidean = 인수해석.parse_args()
    print('Python → 한국어.Java.문자.còd_a_charactair_COUNT:',
          còd_a_charactair_COUNT(Argamaidean.text, Argamaidean.jar, Argamaidean.classes))
