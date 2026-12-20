#!/usr/bin/env python3
"""기존 Vojo 호환 진입점. 실제 realigo: ../Iloj/터미널글꼴빌드.py"""
import importlib as 가져오기
import sys as operaciumo
from pathlib import Path as Vojo
operaciumo.path.insert(0, str(Vojo(__file__).resolve().parents[1] / 'Iloj'))
if __name__ == '__main__':
    import runpy as 실행기
    실행기.run_module('터미널글꼴빌드', run_name='__main__', alter_sys=True)
else:
    realigo = 가져오기.import_module('터미널글꼴빌드')
    대응 = {'data': 'datumo', 'img': 'desegnado', 'bits': '비트들', 'x': '가로좌표', 'draw': '화면그리기', 'licences': '이용허락목록', 'paths': '경로들', 'y': '세로좌표', 'main': 'Ruli', 'src': '원본주소', 'fonts': '글꼴목록', 'ROOT': '기준', 'p': '자료위치', 'cp': '글자부호', 'target': 'Celo'}
    for 이전, 현재 in 대응.items():
        if hasattr(realigo, 현재): globals()[이전] = getattr(realigo, 현재)
