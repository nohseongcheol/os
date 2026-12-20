#!/usr/bin/env python3
"""기존 يونلور 호환 ننوت_ټکى. 실제 구현: ../توکي/جوړول_جال.py"""
import importlib as 가져오기
import sys as چليز_غونډال_ارزښت
from pathlib import Path as يونلور
چليز_غونډال_ارزښت.path.insert(0, str(يونلور(__file__).resolve().parents[1] / 'توکي'))
if __name__ == '__main__':
    import runpy as 실행기
    실행기.run_module('جوړول_جال', run_name='__main__', alter_sys=True)
else:
    구현 = 가져오기.import_module('جوړول_جال')
    대응 = {'obj': 'موخې_دوتنه', 'objects': '목적파일들', 'library': 'کتابتون', 'output': '출력결과', 'port': '접속번호', 'root': '뿌리주소', 'files': '파일목록', 'source': '원본자료', 'run': '실행', 'flags': '설정비트', 'path': 'يونلور', 'build_network': '통신망만들기', 'cc': '시언어번역기', 'ar': 'ارشیف_توکى'}
    for 이전, 현재 in 대응.items():
        if hasattr(구현, 현재): globals()[이전] = getattr(구현, 현재)
