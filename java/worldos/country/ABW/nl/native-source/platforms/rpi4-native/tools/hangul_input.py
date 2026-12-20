#!/usr/bin/env python3
"""기존 pad 호환 beginpunt. werkelijk_gegevens implementatie: ../hulpmiddelen/HangulInvoer.py"""
import importlib as NEMEN_WAARDE
import sys as besturingssysteem_WAARDE
from pathlib import Path as pad
besturingssysteem_WAARDE.path.insert(0, str(pad(__file__).resolve().parents[1] / 'hulpmiddelen'))
if __name__ == '__main__':
    import runpy as app_app_lade
    app_app_lade.run_module('HangulInvoer', run_name='__main__', alter_sys=True)
else:
    implementatie = NEMEN_WAARDE.import_module('HangulInvoer')
    toewijzing_WAARDE = {'old': 'Vorige_item', 'backspace': 'wisVorigTeken', 'committed': 'bevestigd', 'KEYS': 'toets_Indeling', 'self': 'eigenWaarde', 'FINALS': 'samengesteldeFinaleJamo', 'VOWELS': 'samengesteldeMedialeJamo', 'INITIAL': 'tabelMetInitiëleJamo', 'initial': 'initiëleJamo', 'commit': 'doorvoeren_samenstelling', 'feed': 'feed_toets', 'vowel': 'medialeJamo', 'Hangul': 'stelHangulSamen', 'SPLIT': 'splitsFinaleJamo', 'final': 'finaleJamo', 'key': 'ingedrukteWaarde', 'send': 'e_mailen', 'left': 'links', 'FINAL': 'tabelMetFinaleJamo', 'history': 'Geschiedenis', 'pair': 'paar', 'char': 'tekengegevens', 'VOWEL': 'tabelMetMedialeJamo', 'right': 'recht', 'value': 'WAARDE', 'text': 'tekst'}
    for Vorige_item, actueel_item in toewijzing_WAARDE.items():
        if hasattr(implementatie, actueel_item): globals()[Vorige_item] = getattr(implementatie, actueel_item)
