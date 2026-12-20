#!/usr/bin/env python3
"""기존 Vojo 호환 진입점. 실제 realigo: ../Iloj/올리기.py"""
import importlib as 가져오기
import sys as operaciumo
from pathlib import Path as Vojo
operaciumo.path.insert(0, str(Vojo(__file__).resolve().parents[1] / 'Iloj'))
if __name__ == '__main__':
    import runpy as 실행기
    실행기.run_module('올리기', run_name='__main__', alter_sys=True)
else:
    realigo = 가져오기.import_module('올리기')
    대응 = {'data': 'datumo', 'i': '순번', 'name': 'Nomo', 'c': '문자값', 'p': '자료위치', 'args': '인수배열'}
    for 이전, 현재 in 대응.items():
        if hasattr(realigo, 현재): globals()[이전] = getattr(realigo, 현재)
