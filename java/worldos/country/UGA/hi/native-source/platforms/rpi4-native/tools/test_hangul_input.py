#!/usr/bin/env python3
"""기존 पथ 호환 प्रवेश_बिदुं. वास्तविक_डेटा कार्यान्वयन: ../उपकरण/한글입력시험.py"""
import importlib as 가져오기
import sys as ऑपरेटिंग_सिस्टम_मान
from pathlib import Path as पथ
ऑपरेटिंग_सिस्टम_मान.path.insert(0, str(पथ(__file__).resolve().parents[1] / 'उपकरण'))
if __name__ == '__main__':
    import runpy as ऐप_लॉन्चर
    ऐप_लॉन्चर.run_module('한글입력시험', run_name='__main__', alter_sys=True)
else:
    कार्यान्वयन = 가져오기.import_module('한글입력시험')
    대응 = {'expected': '예상결과', 'Keyboard': 'कीबोर्ड', 'press': 'दबाएँ_कुंजी', 'self': '자신', 'test_modes_repeat_and_commit': 'test_전환반복확정', 'keys': '누름열', 'test_paste_and_unicode': 'test_붙이기유니코드', 'data': 'आँकड़े', 'key': '누름값', 'send': 'भेजें', 'test_words': 'test_लुग़त', 'InputTests': '한글입력시험', 'test_backspace': 'test_앞글자지우기', 'symbol': 'प्रतीक_मान', 'char': 'वर्ण_डेटा', 'type': 'लिखें_श्रेणी'}
    for 이전, अद्यतित_आइटम in 대응.items():
        if hasattr(कार्यान्वयन, अद्यतित_आइटम): globals()[이전] = getattr(कार्यान्वयन, अद्यतित_आइटम)
