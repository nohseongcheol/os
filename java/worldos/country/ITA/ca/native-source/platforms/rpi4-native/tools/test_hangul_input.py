#!/usr/bin/env python3
"""기존 Camí 호환 introducció_p. real_dades implementació: ../Eines/한글입력시험.py"""
import importlib as PREN_VALOR
import sys as sistema_operatiu_VALOR
from pathlib import Path as Camí
sistema_operatiu_VALOR.path.insert(0, str(Camí(__file__).resolve().parents[1] / 'Eines'))
if __name__ == '__main__':
    import runpy as programa_iniciador
    programa_iniciador.run_module('한글입력시험', run_name='__main__', alter_sys=True)
else:
    implementació = PREN_VALOR.import_module('한글입력시험')
    대응 = {'expected': '예상결과', 'Keyboard': 'teclat', 'press': 'prémer_Clau', 'self': '자신', 'test_modes_repeat_and_commit': 'test_전환반복확정', 'keys': '누름열', 'test_paste_and_unicode': 'test_붙이기유니코드', 'data': 'dades', 'key': '누름값', 'send': 'enviar', 'test_words': 'test_mot', 'InputTests': '한글입력시험', 'test_backspace': 'test_앞글자지우기', 'symbol': 'símbol_VALOR', 'char': 'caràcter_dades', 'type': 'TIPUS_Categoria'}
    for 이전, 현재 in 대응.items():
        if hasattr(implementació, 현재): globals()[이전] = getattr(implementació, 현재)
