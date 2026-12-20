#!/usr/bin/env python3
"""기존 ПЪТ 호환 запис_пункт. действителен_данни изпълнение: ../Инструменти/한글입력시험.py"""
import importlib as 가져오기
import sys as операционна_система_стойност
from pathlib import Path as ПЪТ
операционна_система_стойност.path.insert(0, str(ПЪТ(__file__).resolve().parents[1] / 'Инструменти'))
if __name__ == '__main__':
    import runpy as програма_програма_за_стартиране
    програма_програма_за_стартиране.run_module('한글입력시험', run_name='__main__', alter_sys=True)
else:
    изпълнение = 가져오기.import_module('한글입력시험')
    съпоставяне_стойност = {'expected': '예상결과', 'Keyboard': 'клавиатура', 'press': 'натискам_Ключ', 'self': '자신', 'test_modes_repeat_and_commit': 'test_전환반복확정', 'keys': '누름열', 'test_paste_and_unicode': 'test_붙이기유니코드', 'data': 'данни', 'key': '누름값', 'send': 'изпращам', 'test_words': 'test_слово', 'InputTests': '한글입력시험', 'test_backspace': 'test_앞글자지우기', 'symbol': 'символ_стойност', 'char': 'знакови_данни', 'type': 'Тип_област'}
    for 이전, в_срок_артикул in съпоставяне_стойност.items():
        if hasattr(изпълнение, в_срок_артикул): globals()[이전] = getattr(изпълнение, в_срок_артикул)
