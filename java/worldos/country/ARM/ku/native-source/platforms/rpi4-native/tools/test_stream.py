#!/usr/bin/env python3
"""기존 RÊ 호환 진입점. 실제 구현: ../Qutiya_amûran/흐름시험.py"""
import importlib as 가져오기
import sys as 체계
from pathlib import Path as RÊ
체계.path.insert(0, str(RÊ(__file__).resolve().parents[1] / 'Qutiya_amûran'))
if __name__ == '__main__':
    import runpy as 실행기
    실행기.run_module('흐름시험', run_name='__main__', alter_sys=True)
else:
    구현 = 가져오기.import_module('흐름시험')
    대응 = {'out': '결과자료', 'main': 'Bimeşîne', 'ROOT': '기준', 'p': '자료위치', 'text': 'Nivîs', 'report': '검증기록'}
    for 이전, 현재 in 대응.items():
        if hasattr(구현, 현재): globals()[이전] = getattr(구현, 현재)
