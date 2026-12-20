#!/usr/bin/env python3
"""기존 ПУТАЊА 호환 진입점. 실제 구현: ../Алати/한글입력시험.py"""
import importlib as 가져오기
import sys as 체계
from pathlib import Path as ПУТАЊА
체계.path.insert(0, str(ПУТАЊА(__file__).resolve().parents[1] / 'Алати'))
if __name__ == '__main__':
    import runpy as 실행기
    실행기.run_module('한글입력시험', run_name='__main__', alter_sys=True)
else:
    구현 = 가져오기.import_module('한글입력시험')
    대응 = {'expected': '예상결과', 'Keyboard': 'тастатура', 'press': '글쇠누르기', 'self': '자신', 'test_modes_repeat_and_commit': 'test_전환반복확정', 'keys': '누름열', 'test_paste_and_unicode': 'test_붙이기유니코드', 'data': 'податак', 'key': '누름값', 'send': 'Пошаљи', 'test_words': 'test_реч', 'InputTests': '한글입력시험', 'test_backspace': 'test_앞글자지우기', 'symbol': '심볼', 'char': '글자값', 'type': '유형'}
    for 이전, 현재 in 대응.items():
        if hasattr(구현, 현재): globals()[이전] = getattr(구현, 현재)
