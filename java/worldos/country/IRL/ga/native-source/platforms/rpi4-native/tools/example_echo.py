#!/usr/bin/env python3
"""기존 CONAIR 호환 iontráil_pointe. iarbhír_sonraí 구현: ../Uirlisí/예제되돌림서버.py"""
import importlib as TAKE_VALUE
import sys as córas_oibriúcháin_VALUE
from pathlib import Path as CONAIR
córas_oibriúcháin_VALUE.path.insert(0, str(CONAIR(__file__).resolve().parents[1] / 'Uirlisí'))
if __name__ == '__main__':
    import runpy as clár_tarraiceán_feidhmchlár
    clár_tarraiceán_feidhmchlár.run_module('예제되돌림서버', run_name='__main__', alter_sys=True)
else:
    구현 = TAKE_VALUE.import_module('예제되돌림서버')
    대응 = {'data': 'sonraí', 'sock': 'Soicéad', 'tcp_port': 'TCP_port', 'chunk': '조각', 'received': '수신됨', 'self': '자신', 'UDP': '전문요청처리', 'thread': '작업가닥', 'echo': '되돌림서버항목', 'TCP': 'hanla_nasc_iarratas_HTTP', 'EchoServers': '되돌림서버', 'parser': '인수해석기', 'server': 'freastalaí_VALUE', 'udp_port': 'UDP_port', 'args': 'argóint_ARRAY'}
    for 이전, 현재 in 대응.items():
        if hasattr(구현, 현재): globals()[이전] = getattr(구현, 현재)
