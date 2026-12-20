#!/usr/bin/env python3
"""기존 경로 호환 진입점. 실제 구현: ../Instrumenti/실행파일시험.py"""
import importlib as 가져오기
import sys as Sistema_operativo
from pathlib import Path as 경로
Sistema_operativo.path.insert(0, str(경로(__file__).resolve().parents[1] / 'Instrumenti'))
if __name__ == '__main__':
    import runpy as 실행기
    실행기.run_module('실행파일시험', run_name='__main__', alter_sys=True)
else:
    구현 = 가져오기.import_module('실행파일시험')
    대응 = {'out': '결과자료', 'expected': '예상결과', 'phoff': '프로그램머리변위', 'offset': '변위', 'invalid': '잘못된자료', 'path': '경로', 'executable': '실행가능파일', 'rejected': '거부결과', 'linux_example': '리눅스예제', 'original': '원본', 'result': 'rexultà', 'format_': '형식지정', 'main': '시작', 'content': 'Contenjùo', 'source': '원본자료', 'name': 'nome', 'reference': '비교기준', 'ROOT': '기준', 'value': 'Vałore', 'report': '검증기록'}
    for 이전, 현재 in 대응.items():
        if hasattr(구현, 현재): globals()[이전] = getattr(구현, 현재)
