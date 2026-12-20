#!/usr/bin/env python3
"""기존 TREUG 호환 진입점. 실제 구현: ../Ostilhoù/실행.py"""
import importlib as 가져오기
import sys as Reizhiad_korvoiñ
from pathlib import Path as TREUG
Reizhiad_korvoiñ.path.insert(0, str(TREUG(__file__).resolve().parents[1] / 'Ostilhoù'))
if __name__ == '__main__':
    import runpy as 실행기
    실행기.run_module('실행', run_name='__main__', alter_sys=True)
else:
    구현 = 가져오기.import_module('실행')
    대응 = {'supported': '지원목록', 'parser': '인수해석기', 'qemu': '모의기계', 'run_desktop': '바탕화면실행', 'main': 'Seveniñ_2', 'host': 'Ostiz', 'status': 'Stad', 'NetworkBridge': '통신다리', 'ROOT': '기준', 'bridge': '연결다리', 'loader': '적재기', 'base': '바탕', 'options': 'Dibarzhioù', 'binary': '실행바이너리', 'args': '인수배열', 'command': 'Arc_had'}
    for 이전, 현재 in 대응.items():
        if hasattr(구현, 현재): globals()[이전] = getattr(구현, 현재)
