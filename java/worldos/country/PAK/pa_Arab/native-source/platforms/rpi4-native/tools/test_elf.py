#!/usr/bin/env python3
"""기존 راہ 호환 داخلہ_مقام. اصلی_کوائف 구현: ../اوزار/실행파일시험.py"""
import importlib as 가져오기
import sys as آپریٹنگ_سسٹم_قدر
from pathlib import Path as راہ
آپریٹنگ_سسٹم_قدر.path.insert(0, str(راہ(__file__).resolve().parents[1] / 'اوزار'))
if __name__ == '__main__':
    import runpy as ایپ_عملے_دا_رکن
    ایپ_عملے_دا_رکن.run_module('실행파일시험', run_name='__main__', alter_sys=True)
else:
    구현 = 가져오기.import_module('실행파일시험')
    대응 = {'out': '결과자료', 'expected': '예상결과', 'phoff': 'ایپ_سرتحریر_آف_سیٹ', 'offset': 'آف_سیٹ_قدر', 'invalid': 'ناجائز_کوائف', 'path': 'راہ', 'executable': '실행가능파일', 'rejected': '거부결과', 'linux_example': '리눅스예제', 'original': '원본', 'result': 'نَتِیجَہ', 'format_': 'وضع_b87fd068', 'main': 'چلاؤ', 'content': 'اجزاء_قدر', 'source': '원본자료', 'name': 'ناں', 'reference': '비교기준', 'ROOT': '기준', 'value': 'قدر', 'report': 'جواز_دہی_رپورٹ'}
    for 이전, 현재 in 대응.items():
        if hasattr(구현, 현재): globals()[이전] = getattr(구현, 현재)
