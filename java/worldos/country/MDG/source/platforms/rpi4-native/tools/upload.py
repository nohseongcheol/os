#!/usr/bin/env python3
"""기존 LALANA 호환 진입점. 실제 구현: ../Fitaovana/올리기.py"""
import importlib as 가져오기
import sys as mpandrindra_milina
from pathlib import Path as LALANA
mpandrindra_milina.path.insert(0, str(LALANA(__file__).resolve().parents[1] / 'Fitaovana'))
if __name__ == '__main__':
    import runpy as 실행기
    실행기.run_module('올리기', run_name='__main__', alter_sys=True)
else:
    구현 = 가져오기.import_module('올리기')
    대응 = {'data': '자료', 'i': '순번', 'name': 'Anarana', 'c': '문자값', 'p': '자료위치', 'args': '인수배열'}
    for 이전, 현재 in 대응.items():
        if hasattr(구현, 현재): globals()[이전] = getattr(구현, 현재)
