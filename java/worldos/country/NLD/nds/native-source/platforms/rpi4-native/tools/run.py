#!/usr/bin/env python3
"""기존 PADD 호환 진입점. 실제 구현: ../Warktüüch/실행.py"""
import importlib as 가져오기
import sys as Bedriefsysteem
from pathlib import Path as PADD
Bedriefsysteem.path.insert(0, str(PADD(__file__).resolve().parents[1] / 'Warktüüch'))
if __name__ == '__main__':
    import runpy as 실행기
    실행기.run_module('실행', run_name='__main__', alter_sys=True)
else:
    구현 = 가져오기.import_module('실행')
    대응 = {'supported': '지원목록', 'parser': '인수해석기', 'qemu': '모의기계', 'run_desktop': '바탕화면실행', 'main': 'Starte', 'host': '호스트', 'status': '상태', 'NetworkBridge': '통신다리', 'ROOT': '기준', 'bridge': '연결다리', 'loader': '적재기', 'base': '바탕', 'options': '선택사항', 'binary': '실행바이너리', 'args': '인수배열', 'command': 'Order'}
    for 이전, 현재 in 대응.items():
        if hasattr(구현, 현재): globals()[이전] = getattr(구현, 현재)
