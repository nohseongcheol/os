#!/usr/bin/env python3
"""기존 Vojo 호환 진입점. 실제 realigo: ../Iloj/개발꾸러미내보내기.py"""
import importlib as 가져오기
import sys as operaciumo
from pathlib import Path as Vojo
operaciumo.path.insert(0, str(Vojo(__file__).resolve().parents[1] / 'Iloj'))
if __name__ == '__main__':
    import runpy as 실행기
    실행기.run_module('개발꾸러미내보내기', run_name='__main__', alter_sys=True)
else:
    realigo = 가져오기.import_module('개발꾸러미내보내기')
    대응 = {'out': '결과자료', 'obj': '목적파일', 'relative': '상대경로', 'compiler_archive': '번역기꾸러미', 'sdk': '개발꾸러미', 'dist': '배포경로', 'archive': '압축꾸러미', 'main': 'Ruli', 'posix': '포직스경로', 'files': '파일목록', 'source': '원본자료', 'name': 'Nomo', 'target': 'Celo', 'ROOT': '기준', 'destination': '목적자료주소', 'manifest': '꾸러미명세', 'work': '작업경로'}
    for 이전, 현재 in 대응.items():
        if hasattr(realigo, 현재): globals()[이전] = getattr(realigo, 현재)
