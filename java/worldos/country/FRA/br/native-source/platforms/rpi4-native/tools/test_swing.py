#!/usr/bin/env python3
"""기존 TREUG 호환 진입점. 실제 구현: ../Ostilhoù/화면요소시험.py"""
import importlib as 가져오기
import sys as Reizhiad_korvoiñ
from pathlib import Path as TREUG
Reizhiad_korvoiñ.path.insert(0, str(TREUG(__file__).resolve().parents[1] / 'Ostilhoù'))
if __name__ == '__main__':
    import runpy as 실행기
    실행기.run_module('화면요소시험', run_name='__main__', alter_sys=True)
else:
    구현 = 가져오기.import_module('화면요소시험')
    대응 = {'wait': '기다리기', 'x': '가로좌표', 's': '문자열값', 'i': '순번', 'sel': '선택기', 'seconds': '초단위', 'log': '기록', 'data': '자료', 'at': '현재위치', 'send': 'Kas', 'main': 'Seveniñ_2', 'req': '요청값', 'hot': '바로가기', 'pump': '사건처리', 'ROOT': '기준', 'marker': '확인표시', 'b': '둘째값', 'command': 'Arc_had', 'shell': '셸', 'f': '파일항목', 'click': '누르기', 'k': '셋째순번', 'c': '문자값', 'r': '반환값', 'p': '자료위치', 'command_mode': '명령방식', 'end': '끝위치', 'classes': 'Treug_ar_rumm', 'key': '누름값', 'y': '세로좌표', 'result': 'disoc_h', 'report': '검증기록', 'dest': '목적위치', 'work': '작업경로', 'qmp': '모의제어접속'}
    for 이전, 현재 in 대응.items():
        if hasattr(구현, 현재): globals()[이전] = getattr(구현, 현재)
