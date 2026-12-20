#!/usr/bin/env python3
"""기존 LALANA 호환 진입점. 실제 구현: ../Fitaovana/예제빌드.py"""
import importlib as 가져오기
import sys as mpandrindra_milina
from pathlib import Path as LALANA
mpandrindra_milina.path.insert(0, str(LALANA(__file__).resolve().parents[1] / 'Fitaovana'))
if __name__ == '__main__':
    import runpy as 실행기
    실행기.run_module('예제빌드', run_name='__main__', alter_sys=True)
else:
    구현 = 가져오기.import_module('예제빌드')
    대응 = {'out': '결과자료', 'build_examples': '예제만들기', 'files': '파일목록', 'java': '자바실행', 'run': '실행', 'path': 'LALANA', 'p': '자료위치', 'readme': '안내자료', 'build_java_library': '자바라이브러리만들기', 'code': '명령열', 'index': '색인', 'classes': '클래스경로', 'repo': '저장소경로', 'root': '뿌리주소', 'content': 'finaritra', 'source': '원본자료', 'name': 'Anarana', 'target': '대상', 'manifest': '꾸러미명세', 'language': 'Fiteny'}
    for 이전, 현재 in 대응.items():
        if hasattr(구현, 현재): globals()[이전] = getattr(구현, 현재)
