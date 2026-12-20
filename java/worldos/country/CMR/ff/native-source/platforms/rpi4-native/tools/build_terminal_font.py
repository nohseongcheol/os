#!/usr/bin/env python3
"""기존 laawol 호환 naatnugol_toɓɓere. laatii_keɓe 구현: ../Kuuruɗum/터미널글꼴빌드.py"""
import importlib as 가져오기
import sys as yuɓɓo_kurdinɗo_njaru
from pathlib import Path as laawol
yuɓɓo_kurdinɗo_njaru.path.insert(0, str(laawol(__file__).resolve().parents[1] / 'Kuuruɗum'))
if __name__ == '__main__':
    import runpy as 실행기
    실행기.run_module('터미널글꼴빌드', run_name='__main__', alter_sys=True)
else:
    구현 = 가져오기.import_module('터미널글꼴빌드')
    대응 = {'data': 'keɓe', 'img': 'natal_njaru_c143fe9e', 'bits': '비트들', 'x': '가로좌표', 'draw': '화면그리기', 'licences': '이용허락목록', 'paths': 'laawol_Doggol', 'y': '세로좌표', 'main': 'huutoraade', 'src': '원본주소', 'fonts': 'fontere_Doggol', 'ROOT': '기준', 'p': '자료위치', 'cp': 'alkulal_dokkagol', 'target': 'faandaare'}
    for 이전, 현재 in 대응.items():
        if hasattr(구현, 현재): globals()[이전] = getattr(구현, 현재)
