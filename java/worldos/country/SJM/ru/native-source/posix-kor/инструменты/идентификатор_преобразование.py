#!/usr/bin/env python3
"""русский C 식별자만 UCN으로 옮긴다. строка_ЗНАЧЕН·СимволыТекста·주석·include 파일명은 보존한다."""
import argparse
from pathlib import Path
import re

токен_ЗНАЧЕН = re.compile(r'(?P<보존>//[^\n]*|/\*.*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|^[ \t]*#[ \t]*include[ \t]*<[^>]*>)|(?P<идентификатор_ЗНАЧЕН>[^\W\d]\w*)', re.S | re.M)

def ПРЕОБР_ЗНАЧЕН(исходныйКод):
    def ЗАМЕНИТЬ_ЗНАЧЕН(равно):
        if равно.lastgroup == '보존':
            return равно[0]
        return ''.join(знак_ЗНАЧЕН if ord(знак_ЗНАЧЕН) < 128 else
                       ('\\u%04x' if ord(знак_ЗНАЧЕН) <= 65535 else '\\U%08x') % ord(знак_ЗНАЧЕН)
                       for знак_ЗНАЧЕН in равно[0])
    return токен_ЗНАЧЕН.sub(ЗАМЕНИТЬ_ЗНАЧЕН, исходныйКод)

def ВыполнитьСистемнуюКоманду():
    анализатор_48ee4b1b = argparse.ArgumentParser()
    анализатор_48ee4b1b.add_argument('оригинал', type=Path)
    анализатор_48ee4b1b.add_argument('текстовыйВывод', type=Path)
    аргументы = анализатор_48ee4b1b.parse_args()
    for файл in sorted(аргументы.оригинал.rglob('*')):
        if файл.suffix not in ('.c', '.h'):
            continue
        текстовыйВывод = аргументы.текстовыйВывод / файл.relative_to(аргументы.оригинал)
        текстовыйВывод.parent.mkdir(parents=True, exist_ok=True)
        новыйИсходник = ПРЕОБР_ЗНАЧЕН(файл.read_text())
        if not текстовыйВывод.exists() or текстовыйВывод.read_text() != новыйИсходник:
            текстовыйВывод.write_text(новыйИсходник)

if __name__ == '__main__':
    ВыполнитьСистемнуюКоманду()
