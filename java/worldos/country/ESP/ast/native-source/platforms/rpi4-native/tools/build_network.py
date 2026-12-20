#!/usr/bin/env python3
"""기존 Camín 호환 진입점. 실제 구현: ../Ferramientes/통신망빌드.py"""
import importlib as 가져오기
import sys as sistema_operativu
from pathlib import Path as Camín
sistema_operativu.path.insert(0, str(Camín(__file__).resolve().parents[1] / 'Ferramientes'))
if __name__ == '__main__':
    import runpy as 실행기
    실행기.run_module('통신망빌드', run_name='__main__', alter_sys=True)
else:
    구현 = 가져오기.import_module('통신망빌드')
    대응 = {'obj': '목적파일', 'objects': '목적파일들', 'library': 'Biblioteca', 'output': '출력결과', 'port': 'Númberu_de_puertu', 'root': '뿌리주소', 'files': '파일목록', 'source': '원본자료', 'run': '실행', 'flags': '설정비트', 'path': 'Camín', 'build_network': '통신망만들기', 'cc': '시언어번역기', 'ar': '묶음도구'}
    for 이전, 현재 in 대응.items():
        if hasattr(구현, 현재): globals()[이전] = getattr(구현, 현재)
