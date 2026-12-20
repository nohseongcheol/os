#!/usr/bin/env python3
"""기존 wopu_a_ttaaleemüin 호환 ekeroliaa_o_uchikanain. 실제 구현: ../A_yataayaapala/자바가상기계시험.py"""
import importlib as 가져오기
import sys as a_yatawajiraaya_a_laülaasü_ajutuu
from pathlib import Path as wopu_a_ttaaleemüin
a_yatawajiraaya_a_laülaasü_ajutuu.path.insert(0, str(wopu_a_ttaaleemüin(__file__).resolve().parents[1] / 'A_yataayaapala'))
if __name__ == '__main__':
    import runpy as 실행기
    실행기.run_module('자바가상기계시험', run_name='__main__', alter_sys=True)
else:
    구현 = 가져오기.import_module('자바가상기계시험')
    대응 = {'message': '알림문', 's': 'kaleena_atijaaya', 'actual': '실제결과', 'match': '일치', 'payload': '내용자료', 'cases': '시험사례', 'fixture': '시험자료', 'main': '시작', 'ROOT': '기준', 'text': '글', 'valid': '유효함', 'includes': '포함인수', 'include': '포함항목', 'expected': '예상결과', 'sources': '원문목록', 'tmp': '임시경로', 'done': '완료량', 'classes': 'akotchijuushi_wopu_a_ttaaleemüin', 'output': '출력결과', 'result': '결과', 'cmd': '명령인수', 'name': 'anülia', 'jar': '자바꾸러미', 'report': 'anaajiaakua_ipa_achikiimaajatü', 'tests': '시험목록'}
    for 이전, 현재 in 대응.items():
        if hasattr(구현, 현재): globals()[이전] = getattr(구현, 현재)
