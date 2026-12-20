#!/usr/bin/env python3
"""기존 נתיב 호환 נקודת_כניסה. בפועל_נתונים מִימוּשׁ: ../כלים/한글입력시험.py"""
import importlib as 가져오기
import sys as מערכת_הפעלה_ערך
from pathlib import Path as נתיב
מערכת_הפעלה_ערך.path.insert(0, str(נתיב(__file__).resolve().parents[1] / 'כלים'))
if __name__ == '__main__':
    import runpy as תוכנית_מפעיל
    תוכנית_מפעיל.run_module('한글입력시험', run_name='__main__', alter_sys=True)
else:
    מִימוּשׁ = 가져오기.import_module('한글입력시험')
    대응 = {'expected': '예상결과', 'Keyboard': 'מקלדת', 'press': '글쇠누르기', 'self': '자신', 'test_modes_repeat_and_commit': 'test_전환반복확정', 'keys': '누름열', 'test_paste_and_unicode': 'נסה_הדבק_פעולת_גם_יוניקוד', 'data': 'נתונים', 'key': '누름값', 'send': 'שלח', 'test_words': 'test_מילה', 'InputTests': '한글입력시험', 'test_backspace': 'test_앞글자지우기', 'symbol': 'סימן_ערך', 'char': 'נתוני_תווים', 'type': 'כתב_אזור'}
    for 이전, נוכחי_פריט in 대응.items():
        if hasattr(מִימוּשׁ, נוכחי_פריט): globals()[이전] = getattr(מִימוּשׁ, נוכחי_פריט)
