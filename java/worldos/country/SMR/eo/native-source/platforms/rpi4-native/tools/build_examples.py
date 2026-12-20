#!/usr/bin/env python3
"""기존 Vojo 호환 진입점. 실제 realigo: ../Iloj/예제빌드.py"""
import importlib as 가져오기
import sys as operaciumo
from pathlib import Path as Vojo
operaciumo.path.insert(0, str(Vojo(__file__).resolve().parents[1] / 'Iloj'))
if __name__ == '__main__':
    import runpy as 실행기
    실행기.run_module('예제빌드', run_name='__main__', alter_sys=True)
else:
    realigo = 가져오기.import_module('예제빌드')
    대응 = {'out': '결과자료', 'build_examples': '예제만들기', 'files': '파일목록', 'java': '자바실행', 'run': '실행', 'path': 'Vojo', 'p': '자료위치', 'readme': '안내자료', 'build_java_library': '자바라이브러리만들기', 'code': '명령열', 'index': '색인', 'classes': 'Klasa_vojo', 'repo': '저장소경로', 'root': '뿌리주소', 'content': 'enhavo', 'source': '원본자료', 'name': 'Nomo', 'target': 'Celo', 'manifest': '꾸러미명세', 'language': 'Lingvo'}
    for 이전, 현재 in 대응.items():
        if hasattr(realigo, 현재): globals()[이전] = getattr(realigo, 현재)
