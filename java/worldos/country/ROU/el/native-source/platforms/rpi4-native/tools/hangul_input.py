#!/usr/bin/env python3
"""기존 ΔΙΑΔΡΟΜΗ 호환 σημείο_εισόδου. πραγματικός_δεδομένα υλοποίηση: ../Εργαλεία/한글입력.py"""
import importlib as 가져오기
import sys as λειτουργικό_σύστημα_τιμή
from pathlib import Path as ΔΙΑΔΡΟΜΗ
λειτουργικό_σύστημα_τιμή.path.insert(0, str(ΔΙΑΔΡΟΜΗ(__file__).resolve().parents[1] / 'Εργαλεία'))
if __name__ == '__main__':
    import runpy as εφαρμογή_εκκίνηση
    εφαρμογή_εκκίνηση.run_module('한글입력', run_name='__main__', alter_sys=True)
else:
    υλοποίηση = 가져오기.import_module('한글입력')
    αντιστοίχιση_τιμή = {'old': '이전', 'backspace': '앞글자지우기', 'committed': '확정글', 'KEYS': 'Κλειδί_Διάταξη', 'self': '자신', 'FINALS': '겹끝소리', 'VOWELS': '겹가운뎃소리', 'INITIAL': '첫소리목록', 'initial': '첫소리', 'commit': '조합확정', 'feed': 'τροφοδοσία_Κλειδί', 'vowel': '가운뎃소리', 'Hangul': '한글조합', 'SPLIT': '끝소리가르기', 'final': '끝소리', 'key': '누름값', 'send': 'στέλνω', 'left': 'αριστερός', 'FINAL': '끝소리목록', 'history': 'Ιστορικό', 'pair': 'ζεύγος', 'char': 'δεδομένα_χαρακτήρων', 'VOWEL': '가운뎃소리목록', 'right': 'δεξιός', 'value': 'τιμή', 'text': 'Κείμενο'}
    for 이전, τρέχων_στοιχείο in αντιστοίχιση_τιμή.items():
        if hasattr(υλοποίηση, τρέχων_στοιχείο): globals()[이전] = getattr(υλοποίηση, τρέχων_στοιχείο)
