#!/usr/bin/env python3
"""기존 laawol 호환 naatnugol_toɓɓere. laatii_keɓe 구현: ../Kuuruɗum/예제빌드.py"""
import importlib as 가져오기
import sys as yuɓɓo_kurdinɗo_njaru
from pathlib import Path as laawol
yuɓɓo_kurdinɗo_njaru.path.insert(0, str(laawol(__file__).resolve().parents[1] / 'Kuuruɗum'))
if __name__ == '__main__':
    import runpy as 실행기
    실행기.run_module('예제빌드', run_name='__main__', alter_sys=True)
else:
    구현 = 가져오기.import_module('예제빌드')
    대응 = {'out': '결과자료', 'build_examples': '예제만들기', 'files': 'fiilde_Doggol', 'java': '자바실행', 'run': '실행', 'path': 'laawol', 'p': '자료위치', 'readme': 'TARƊOO', 'build_java_library': '자바라이브러리만들기', 'code': '명령열', 'index': '색인', 'classes': 'fedde_laawol', 'repo': '저장소경로', 'root': '뿌리주소', 'content': 'loowdi_njaru', 'source': '원본자료', 'name': 'innde', 'target': 'faandaare', 'manifest': '꾸러미명세', 'language': 'ɗemŋgal'}
    for 이전, 현재 in 대응.items():
        if hasattr(구현, 현재): globals()[이전] = getattr(구현, 현재)
