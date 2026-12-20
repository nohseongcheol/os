#!/usr/bin/env python3
"""기존 KELIAS 호환 įrašas_p. faktinis_duomenys įgyvendinimas: ../Įrankiai/한글입력시험.py"""
import importlib as TAKE_VALUE
import sys as operacinė_sistema_VALUE
from pathlib import Path as KELIAS
operacinė_sistema_VALUE.path.insert(0, str(KELIAS(__file__).resolve().parents[1] / 'Įrankiai'))
if __name__ == '__main__':
    import runpy as programa_programų_skydelis
    programa_programų_skydelis.run_module('한글입력시험', run_name='__main__', alter_sys=True)
else:
    įgyvendinimas = TAKE_VALUE.import_module('한글입력시험')
    susiejimas_VALUE = {'expected': '예상결과', 'Keyboard': 'klaviatūra', 'press': 'paspausti_Raktas', 'self': '자신', 'test_modes_repeat_and_commit': 'test_전환반복확정', 'keys': '누름열', 'test_paste_and_unicode': 'test_붙이기유니코드', 'data': 'duomenys', 'key': '누름값', 'send': 'siųsti', 'test_words': 'test_žõdis', 'InputTests': '한글입력시험', 'test_backspace': 'test_앞글자지우기', 'symbol': 'simbolis_VALUE', 'char': 'simbolių_duomenys', 'type': 'TYPE_sritis'}
    for 이전, dabartinis_prekė in susiejimas_VALUE.items():
        if hasattr(įgyvendinimas, dabartinis_prekė): globals()[이전] = getattr(įgyvendinimas, dabartinis_prekė)
