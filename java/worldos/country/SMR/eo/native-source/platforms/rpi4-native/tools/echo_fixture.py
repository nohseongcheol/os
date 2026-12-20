#!/usr/bin/env python3
"""기존 Vojo 호환 진입점. 실제 realigo: ../Iloj/되돌림시험서버.py"""
import importlib as 가져오기
import sys as operaciumo
from pathlib import Path as Vojo
operaciumo.path.insert(0, str(Vojo(__file__).resolve().parents[1] / 'Iloj'))
if __name__ == '__main__':
    import runpy as 실행기
    실행기.run_module('되돌림시험서버', run_name='__main__', alter_sys=True)
else:
    realigo = 가져오기.import_module('되돌림시험서버')
    대응 = {'data': 'datumo', 'e': '보조항목', 'connection': '접속', 'f': '파일항목', 'peer': '상대', 'self': '자신', 'udp': '전문제어', 't': '터미널항목', 'tcp': '연결제어', 'EchoFixture': '되돌림시험서버', 'args': '인수배열', 'chunk': '조각'}
    for 이전, 현재 in 대응.items():
        if hasattr(realigo, 현재): globals()[이전] = getattr(realigo, 현재)
