#!/usr/bin/env python3
"""명시한 Java مصدر_شجرة/فئة_قيمة_55654bf1 파일을 إقلاع_الآلة 시 RAM 파일체계로 가져온다."""
import argparse
from pathlib import Path
import re
import struct


def يربط_المشارك(قائمة_المدخلات):
    مدخلات_الملفات = []
    قائمة_الأسماء = {'Hello.java'}
    الأسماء_الصريحة = set()
    for إدخال_قيمة_962f286b in قائمة_المدخلات:
        if '=' not in إدخال_قيمة_962f286b:
            raise ValueError('expected NAME=PATH: ' + إدخال_قيمة_962f286b)
        اسم, مسار = إدخال_قيمة_962f286b.split('=', 1)
        if not re.fullmatch(r'[A-Za-z0-9_-][A-Za-z0-9_.-]{0,62}', اسم) or اسم in الأسماء_الصريحة:
            raise ValueError('invalid or duplicate file name: ' + اسم)
        الأسماء_الصريحة.add(اسم)
        قائمة_الأسماء.add(اسم)
        بيانات = Path(مسار).read_bytes()
        if len(بيانات) > 16384:
            raise ValueError('file exceeds 16384 bytes: ' + اسم)
        مدخلات_الملفات.append((اسم.encode('ascii'), بيانات))
    if len(قائمة_الأسماء) > 8:
        raise ValueError('RAM file limit: 8 files including the default Hello.java')
    نتيجة = bytearray(struct.pack('<4sI', b'JKJF', len(مدخلات_الملفات)))
    نتيجة.extend(bytes(72 * len(مدخلات_الملفات)))
    for رقم, (اسم, بيانات) in enumerate(مدخلات_الملفات):
        struct.pack_into('<64sII', نتيجة, 8 + رقم * 72, اسم, len(نتيجة), len(بيانات))
        نتيجة.extend(بيانات)
    return bytes(نتيجة)


if __name__ == '__main__':
    يوزّع_قيمة = argparse.ArgumentParser(description=__doc__)
    يوزّع_قيمة.add_argument('-o', required=True)
    يوزّع_قيمة.add_argument('files', nargs='*', help='NAME=PATH')
    وسائط = يوزّع_قيمة.parse_args()
    try:
        بيانات = يربط_المشارك(وسائط.files)
        وجهة_قيمة = Path(وسائط.o)
        if not وجهة_قيمة.exists() or وجهة_قيمة.read_bytes() != بيانات:
            قيمة_مؤقتة = وجهة_قيمة.with_name(وجهة_قيمة.name + '.tmp')
            قيمة_مؤقتة.write_bytes(بيانات)
            قيمة_مؤقتة.replace(وجهة_قيمة)
    except (ValueError, OSError) as خطأ:
        يوزّع_قيمة.error(str(خطأ))
