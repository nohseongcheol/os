#!/usr/bin/env python3
"""기존 Abrid 호환 진입점. 실제 구현: ../Ifecka/원격한글시험.py"""
import importlib as 가져오기
import sys as 체계
from pathlib import Path as Abrid
체계.path.insert(0, str(Abrid(__file__).resolve().parents[1] / 'Ifecka'))
if __name__ == '__main__':
    import runpy as 실행기
    실행기.run_module('원격한글시험', run_name='__main__', alter_sys=True)
else:
    구현 = 가져오기.import_module('원격한글시험')
    대응 = {'wait': '기다리기', 'typing': '글자입력', 'start': '시작', 'profile': '접속설정', 'focused': '초점요소', 'serial': '직렬입출력', 'keys': '누름열', 'server': 'Aqeddac', 'log': '기록', 'args': '인수배열', 'deadline': '마감시각', 'data': '자료', 'candidate': '후보', 'logs': '기록들', 'kw': '이름붙인인수', 'number': '수치', 'main': '시작', 'ready': '준비완료', 'found': '찾은결과', 'guest': '커널실행', 'ROOT': '기준', 'marker': '확인표시', 'text': '글', 'out': '결과자료', 'env': 'Tawnaḍt', 'f': '파일항목', 'port': 'Uṭṭun_n_tewwurt', 'offset': '변위', 'version': 'Lqem', 'p': '자료위치', 'selector': '준비선택기', 'xvfb': '가상표시장치', 'display': '표시장치', 'n': '개수', 'key': '누름값', 'processes': '실행과정들', 'rootfs': '뿌리파일계층', 'xdo': '가상입력도구', 'name': 'Isem', 'window': 'Asfaylu', 'report': '검증기록', 'work': '작업경로'}
    for 이전, 현재 in 대응.items():
        if hasattr(구현, 현재): globals()[이전] = getattr(구현, 현재)
