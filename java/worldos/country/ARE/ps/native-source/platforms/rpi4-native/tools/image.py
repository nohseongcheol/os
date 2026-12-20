#!/usr/bin/env python3
"""기존 يونلور 호환 ننوت_ټکى. 실제 구현: ../توکي/영상만들기.py"""
import importlib as 가져오기
import sys as چليز_غونډال_ارزښت
from pathlib import Path as يونلور
چليز_غونډال_ارزښت.path.insert(0, str(يونلور(__file__).resolve().parents[1] / 'توکي'))
if __name__ == '__main__':
    import runpy as 실행기
    실행기.run_module('영상만들기', run_name='__main__', alter_sys=True)
else:
    구현 = 가져오기.import_module('영상만들기')
    대응 = {'total': '총량', 'start': 'ځغلول', 'firmware': '기초제어프로그램', 'files': '파일목록', 'archive_base': '압축기준', 'partition': 'وېش_دوتنه', 'archive': 'ارشیف', 'main': 'ځغلول', 'block': '자료덩이', 'ROOT': '기준', 'boot': '부팅경로', 'stage': '단계', 'out': '결과자료', 'expected': '예상결과', 'f': 'دوتنه_ننوت', 'src': '원본주소', 'path': 'يونلور', 'p': '자료위치', 'extracted': '추출자료', 'member': 'شمېره', 'mbr': '주부트기록', 'image': 'انځور', 'sector_count': '섹터개수', 'dist': '배포경로', 'sha': '해시계산', 'license_': 'منښتلیک', 'source': '원본자료', 'name': 'نوم', 'value': 'ارزښت', 'manifest': '꾸러미명세', 'dest': '목적위치', 'work': '작업경로'}
    for 이전, 현재 in 대응.items():
        if hasattr(구현, 현재): globals()[이전] = getattr(구현, 현재)
