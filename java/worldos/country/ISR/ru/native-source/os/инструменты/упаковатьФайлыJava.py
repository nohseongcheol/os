#!/usr/bin/env python3
"""명시한 Java источник_дерево/Класс_ЗНАЧЕН 파일을 запуск_машины 시 RAM 파일체계로 가져온다."""
import argparse
from pathlib import Path
import re
import struct


def BIND_участник(списокЗаписей):
    файловыеЗаписи = []
    списокИмён = {'Hello.java'}
    явноЗаданныеИмена = set()
    for ввод_ЗНАЧЕН in списокЗаписей:
        if '=' not in ввод_ЗНАЧЕН:
            raise ValueError('expected NAME=PATH: ' + ввод_ЗНАЧЕН)
        Название, путь = ввод_ЗНАЧЕН.split('=', 1)
        if not re.fullmatch(r'[A-Za-z0-9_-][A-Za-z0-9_.-]{0,62}', Название) or Название in явноЗаданныеИмена:
            raise ValueError('invalid or duplicate file name: ' + Название)
        явноЗаданныеИмена.add(Название)
        списокИмён.add(Название)
        данные = Path(путь).read_bytes()
        if len(данные) > 16384:
            raise ValueError('file exceeds 16384 bytes: ' + Название)
        файловыеЗаписи.append((Название.encode('ascii'), данные))
    if len(списокИмён) > 8:
        raise ValueError('RAM file limit: 8 files including the default Hello.java')
    результат = bytearray(struct.pack('<4sI', b'JKJF', len(файловыеЗаписи)))
    результат.extend(bytes(72 * len(файловыеЗаписи)))
    for числоЗаписи, (Название, данные) in enumerate(файловыеЗаписи):
        struct.pack_into('<64sII', результат, 8 + числоЗаписи * 72, Название, len(результат), len(данные))
        результат.extend(данные)
    return bytes(результат)


if __name__ == '__main__':
    анализировать_ЗНАЧЕН = argparse.ArgumentParser(description=__doc__)
    анализировать_ЗНАЧЕН.add_argument('-o', required=True)
    анализировать_ЗНАЧЕН.add_argument('files', nargs='*', help='NAME=PATH')
    аргументы = анализировать_ЗНАЧЕН.parse_args()
    try:
        данные = BIND_участник(аргументы.files)
        цель_ЗНАЧЕН = Path(аргументы.o)
        if not цель_ЗНАЧЕН.exists() or цель_ЗНАЧЕН.read_bytes() != данные:
            временноеЗначение = цель_ЗНАЧЕН.with_name(цель_ЗНАЧЕН.name + '.tmp')
            временноеЗначение.write_bytes(данные)
            временноеЗначение.replace(цель_ЗНАЧЕН)
    except (ValueError, OSError) as ошибка:
        анализировать_ЗНАЧЕН.error(str(ошибка))
