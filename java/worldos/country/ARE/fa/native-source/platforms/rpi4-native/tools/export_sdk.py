#!/usr/bin/env python3
"""기존 مسیر 호환 ورودی_نقطه. واقعی_داده_ها پیادهسازی: ../ابزارها/개발꾸러미내보내기.py"""
import importlib as 가져오기
import sys as سیستم_عامل_مقدار
from pathlib import Path as مسیر
سیستم_عامل_مقدار.path.insert(0, str(مسیر(__file__).resolve().parents[1] / 'ابزارها'))
if __name__ == '__main__':
    import runpy as برنامه_راه_انداز
    برنامه_راه_انداز.run_module('개발꾸러미내보내기', run_name='__main__', alter_sys=True)
else:
    پیادهسازی = 가져오기.import_module('개발꾸러미내보내기')
    대응 = {'out': 'سنجش_داده_ها', 'obj': 'پرونده_مقصد', 'relative': '상대경로', 'compiler_archive': '번역기꾸러미', 'sdk': '개발꾸러미', 'dist': '배포경로', 'archive': 'آرشیو', 'main': 'اجرا_2', 'posix': '포직스경로', 'files': 'فایل_لیست', 'source': '원본자료', 'name': 'نام', 'target': 'هدف', 'ROOT': 'نمایش_دادن_جذر', 'destination': 'مقصد_داده_ها_آدرس', 'manifest': '꾸러미명세', 'work': '작업경로'}
    for 이전, 현재 in 대응.items():
        if hasattr(پیادهسازی, 현재): globals()[이전] = getattr(پیادهسازی, 현재)
