#!/usr/bin/env python3
"""기존 laawol 호환 naatnugol_toɓɓere. laatii_keɓe 구현: ../Kuuruɗum/실행.py"""
import importlib as 가져오기
import sys as yuɓɓo_kurdinɗo_njaru
from pathlib import Path as laawol
yuɓɓo_kurdinɗo_njaru.path.insert(0, str(laawol(__file__).resolve().parents[1] / 'Kuuruɗum'))
if __name__ == '__main__':
    import runpy as 실행기
    실행기.run_module('실행', run_name='__main__', alter_sys=True)
else:
    구현 = 가져오기.import_module('실행')
    대응 = {'supported': '지원목록', 'parser': '인수해석기', 'qemu': '모의기계', 'run_desktop': 'huutoraade_biro', 'main': 'huutoraade', 'host': 'njaatigi', 'status': 'ngonka_njaru', 'NetworkBridge': '통신다리', 'ROOT': '기준', 'bridge': '연결다리', 'loader': '적재기', 'base': 'cakkital_njaru', 'options': 'Cuɓe', 'binary': 'biinere', 'args': '인수배열', 'command': 'ginol'}
    for 이전, 현재 in 대응.items():
        if hasattr(구현, 현재): globals()[이전] = getattr(구현, 현재)
