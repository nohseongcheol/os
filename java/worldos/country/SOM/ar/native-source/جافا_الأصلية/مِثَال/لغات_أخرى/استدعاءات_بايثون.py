#!/usr/bin/env python3
"""إلحاق_إدخال Python 패키지 없이 العربية Java 메서드의 결과를 받는다."""
import argparse
import os
from pathlib import Path
import subprocess


def عدد_نقاط_الترميز(محتوى_قيمة, مكتبة, فئة_دليل):
    نتيجة = subprocess.run(
        ['java', '-Dfile.encoding=UTF-8', '-cp',
         os.pathsep.join([str(مكتبة), str(فئة_دليل)]), 'أوامر_النص', محتوى_قيمة],
        check=True, stdout=subprocess.PIPE, stderr=subprocess.PIPE,
        encoding='utf-8', timeout=60)
    return int(نتيجة.stdout.strip())


if __name__ == '__main__':
    تحليل_الوسائط = argparse.ArgumentParser(description=__doc__)
    تحليل_الوسائط.add_argument('--jar', type=Path, default=Path('/opt/jkoros/lib/جافا_الأصلية.jar'))
    تحليل_الوسائط.add_argument('--classes', type=Path, default=Path(__file__).resolve().parent / 'classes')
    تحليل_الوسائط.add_argument('--text', default='한글 😀')
    وسائط = تحليل_الوسائط.parse_args()
    print('Python → العربية.جافا.المحارف.عدد_نقاط_الترميز:',
          عدد_نقاط_الترميز(وسائط.text, وسائط.jar, وسائط.classes))
