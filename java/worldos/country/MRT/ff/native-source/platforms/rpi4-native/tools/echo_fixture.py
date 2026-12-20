#!/usr/bin/env python3
"""기존 laawol 호환 naatnugol_toɓɓere. laatii_keɓe 구현: ../Kuuruɗum/되돌림시험서버.py"""
import importlib as 가져오기
import sys as yuɓɓo_kurdinɗo_njaru
from pathlib import Path as laawol
yuɓɓo_kurdinɗo_njaru.path.insert(0, str(laawol(__file__).resolve().parents[1] / 'Kuuruɗum'))
if __name__ == '__main__':
    import runpy as 실행기
    실행기.run_module('되돌림시험서버', run_name='__main__', alter_sys=True)
else:
    구현 = 가져오기.import_module('되돌림시험서버')
    대응 = {'data': 'keɓe', 'e': '보조항목', 'connection': 'ceŋondiral_e05f319b', 'f': 'fiilde_naatnugol', 'peer': 'giƴiraaɗo_njaru', 'self': '자신', 'udp': '전문제어', 't': '터미널항목', 'tcp': 'ceŋondiral_yuurnitorde', 'EchoFixture': '되돌림시험서버', 'args': '인수배열', 'chunk': '조각'}
    for 이전, 현재 in 대응.items():
        if hasattr(구현, 현재): globals()[이전] = getattr(구현, 현재)
