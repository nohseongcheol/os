#!/usr/bin/env python3
"""기존 འགྲུལ_ལམ 호환 진입점. 실제 구현: ../ལག_ཆས_ཚུ/코딩시험.py"""
import importlib as 가져오기
import sys as 체계
from pathlib import Path as འགྲུལ_ལམ
체계.path.insert(0, str(འགྲུལ_ལམ(__file__).resolve().parents[1] / 'ལག_ཆས_ཚུ'))
if __name__ == '__main__':
    import runpy as 실행기
    실행기.run_module('코딩시험', run_name='__main__', alter_sys=True)
else:
    구현 = 가져오기.import_module('코딩시험')
    대응 = {'out': '결과자료', 'expected': '예상결과', 'sdk': '개발꾸러미', 'suffix': '뒷부분', 'arc': '압축묶음', 'main': 'གཡོག_བཀོལ', 'elf': '실행파일', 'run': '실행', 'name': 'མིང', 'path': 'འགྲུལ_ལམ', 'p': '자료위치', 'ROOT': '기준', 'report': '검증기록', 'args': '인수배열'}
    for 이전, 현재 in 대응.items():
        if hasattr(구현, 현재): globals()[이전] = getattr(구현, 현재)
