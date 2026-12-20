#!/usr/bin/env python3
"""기존 STIGE 호환 oppføring_p. faktisk_data gjennomføring: ../Verktøy/한글입력.py"""
import importlib as TAKE_VALUE
import sys as operativsystem_VALUE
from pathlib import Path as STIGE
operativsystem_VALUE.path.insert(0, str(STIGE(__file__).resolve().parents[1] / 'Verktøy'))
if __name__ == '__main__':
    import runpy as app_appskuff
    app_appskuff.run_module('한글입력', run_name='__main__', alter_sys=True)
else:
    gjennomføring = TAKE_VALUE.import_module('한글입력')
    대응 = {'old': '이전', 'backspace': '앞글자지우기', 'committed': '확정글', 'KEYS': 'tast_Oppsett', 'self': '자신', 'FINALS': '겹끝소리', 'VOWELS': '겹가운뎃소리', 'INITIAL': '첫소리목록', 'initial': '첫소리', 'commit': '조합확정', 'feed': 'feed_tast', 'vowel': '가운뎃소리', 'Hangul': '한글조합', 'SPLIT': '끝소리가르기', 'final': '끝소리', 'key': '누름값', 'send': 'sende', 'left': 'venstre', 'FINAL': '끝소리목록', 'history': 'Logg', 'pair': '한쌍', 'char': 'teikn_data', 'VOWEL': '가운뎃소리목록', 'right': 'RIGHT', 'value': 'VALUE', 'text': 'Tekst'}
    for 이전, betalt_vare in 대응.items():
        if hasattr(gjennomføring, betalt_vare): globals()[이전] = getattr(gjennomføring, betalt_vare)
