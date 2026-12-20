#!/usr/bin/env python3
"""기존 STIGE 호환 oppføring_p. faktisk_data gjennomføring: ../Verktøy/한글입력시험.py"""
import importlib as TAKE_VALUE
import sys as operativsystem_VALUE
from pathlib import Path as STIGE
operativsystem_VALUE.path.insert(0, str(STIGE(__file__).resolve().parents[1] / 'Verktøy'))
if __name__ == '__main__':
    import runpy as app_appskuff
    app_appskuff.run_module('한글입력시험', run_name='__main__', alter_sys=True)
else:
    gjennomføring = TAKE_VALUE.import_module('한글입력시험')
    대응 = {'expected': '예상결과', 'Keyboard': 'tastatur', 'press': 'trykkje_tast', 'self': '자신', 'test_modes_repeat_and_commit': 'test_전환반복확정', 'keys': '누름열', 'test_paste_and_unicode': 'test_붙이기유니코드', 'data': 'data', 'key': '누름값', 'send': 'sende', 'test_words': 'test_Ord', 'InputTests': '한글입력시험', 'test_backspace': 'test_앞글자지우기', 'symbol': 'symbol_VALUE', 'char': 'teikn_data', 'type': 'TYPE_kategori'}
    for 이전, betalt_vare in 대응.items():
        if hasattr(gjennomføring, betalt_vare): globals()[이전] = getattr(gjennomføring, betalt_vare)
