#!/usr/bin/env python3
"""기존 масир 호환 ворида_нуқта. воқеӣ_иттилоот 구현: ../Абзорҳо/자바가상기계시험.py"""
import importlib as 가져오기
import sys as системаи_омил_қимат
from pathlib import Path as масир
системаи_омил_қимат.path.insert(0, str(масир(__file__).resolve().parents[1] / 'Абзорҳо'))
if __name__ == '__main__':
    import runpy as барнома_панели_барномаҳо
    барнома_панели_барномаҳо.run_module('자바가상기계시험', run_name='__main__', alter_sys=True)
else:
    구현 = 가져오기.import_module('자바가상기계시험')
    대응 = {'message': '알림문', 's': 'сатр_иттилоот', 'actual': '실제결과', 'match': '일치', 'payload': 'қобилият_иттилоот', 'cases': '시험사례', 'fixture': '시험자료', 'main': 'порча', 'ROOT': '기준', 'text': 'Матн', 'valid': '유효함', 'includes': '포함인수', 'include': '포함항목', 'expected': '예상결과', 'sources': '원문목록', 'tmp': '임시경로', 'done': '완료량', 'classes': 'синф_масир', 'output': '출력결과', 'result': 'натиҷа', 'cmd': '명령인수', 'name': 'Ном', 'jar': '자바꾸러미', 'report': 'санҷиши_эътибор_гузориш', 'tests': '시험목록'}
    for 이전, 현재 in 대응.items():
        if hasattr(구현, 현재): globals()[이전] = getattr(구현, 현재)
