#!/usr/bin/env python3
"""기존 पथ 호환 प्रवेश_बिदुं. वास्तविक_डेटा कार्यान्वयन: ../उपकरण/흐름시험.py"""
import importlib as 가져오기
import sys as ऑपरेटिंग_सिस्टम_मान
from pathlib import Path as पथ
ऑपरेटिंग_सिस्टम_मान.path.insert(0, str(पथ(__file__).resolve().parents[1] / 'उपकरण'))
if __name__ == '__main__':
    import runpy as ऐप_लॉन्चर
    ऐप_लॉन्चर.run_module('흐름시험', run_name='__main__', alter_sys=True)
else:
    कार्यान्वयन = 가져오기.import_module('흐름시험')
    대응 = {'out': 'परिणाम_डेटा', 'main': 'चलाएँ', 'ROOT': 'प्रोजेक्ट_करें_मूल', 'p': 'डेटा_पद', 'text': 'पाठ', 'report': 'प्रमाणीकरण_रिपोर्ट'}
    for 이전, अद्यतित_आइटम in 대응.items():
        if hasattr(कार्यान्वयन, अद्यतित_आइटम): globals()[이전] = getattr(कार्यान्वयन, अद्यतित_आइटम)
