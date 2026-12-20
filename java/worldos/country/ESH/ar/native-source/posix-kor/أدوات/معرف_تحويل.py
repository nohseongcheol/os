#!/usr/bin/env python3
"""العربية C 식별자만 UCN으로 옮긴다. سلسلة_قيمة·المحارف·주석·include 파일명은 보존한다."""
import argparse
from pathlib import Path
import re

رمز_مميز_قيمة = re.compile(r'(?P<보존>//[^\n]*|/\*.*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|^[ \t]*#[ \t]*include[ \t]*<[^>]*>)|(?P<معرف_قيمة>[^\W\d]\w*)', re.S | re.M)

def تحويل_قيمة(مصدر):
    def استبدال_القيمة(متساو):
        if متساو.lastgroup == '보존':
            return متساو[0]
        return ''.join(حرف_قيمة if ord(حرف_قيمة) < 128 else
                       ('\\u%04x' if ord(حرف_قيمة) <= 65535 else '\\U%08x') % ord(حرف_قيمة)
                       for حرف_قيمة in متساو[0])
    return رمز_مميز_قيمة.sub(استبدال_القيمة, مصدر)

def ينفذ_أمر():
    المحلل_48ee4b1b = argparse.ArgumentParser()
    المحلل_48ee4b1b.add_argument('الأصل', type=Path)
    المحلل_48ee4b1b.add_argument('مخرجات', type=Path)
    وسائط = المحلل_48ee4b1b.parse_args()
    for ملف in sorted(وسائط.الأصل.rglob('*')):
        if ملف.suffix not in ('.c', '.h'):
            continue
        مخرجات = وسائط.مخرجات / ملف.relative_to(وسائط.الأصل)
        مخرجات.parent.mkdir(parents=True, exist_ok=True)
        المصدر_الجديد = تحويل_قيمة(ملف.read_text())
        if not مخرجات.exists() or مخرجات.read_text() != المصدر_الجديد:
            مخرجات.write_text(المصدر_الجديد)

if __name__ == '__main__':
    ينفذ_أمر()
