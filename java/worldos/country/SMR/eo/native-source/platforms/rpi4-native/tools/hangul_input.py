#!/usr/bin/env python3
"""기존 Vojo 호환 진입점. 실제 realigo: ../Iloj/한글입력.py"""
import importlib as 가져오기
import sys as operaciumo
from pathlib import Path as Vojo
operaciumo.path.insert(0, str(Vojo(__file__).resolve().parents[1] / 'Iloj'))
if __name__ == '__main__':
    import runpy as 실행기
    실행기.run_module('한글입력', run_name='__main__', alter_sys=True)
else:
    realigo = 가져오기.import_module('한글입력')
    대응 = {'old': '이전', 'backspace': '앞글자지우기', 'committed': '확정글', 'KEYS': '글쇠배열', 'self': '자신', 'FINALS': '겹끝소리', 'VOWELS': '겹가운뎃소리', 'INITIAL': '첫소리목록', 'initial': '첫소리', 'commit': '조합확정', 'feed': '글쇠넣기', 'vowel': '가운뎃소리', 'Hangul': '한글조합', 'SPLIT': '끝소리가르기', 'final': '끝소리', 'key': '누름값', 'send': 'Sendi', 'left': 'maldekstra', 'FINAL': '끝소리목록', 'history': '지난기록', 'pair': 'paro', 'char': '글자값', 'VOWEL': '가운뎃소리목록', 'right': 'dekstra', 'value': 'Valoro', 'text': 'Teksto'}
    for 이전, 현재 in 대응.items():
        if hasattr(realigo, 현재): globals()[이전] = getattr(realigo, 현재)
