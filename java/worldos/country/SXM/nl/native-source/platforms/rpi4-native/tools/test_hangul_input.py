#!/usr/bin/env python3
"""기존 pad 호환 beginpunt. werkelijk_gegevens implementatie: ../hulpmiddelen/testHangulInvoer.py"""
import importlib as NEMEN_WAARDE
import sys as besturingssysteem_WAARDE
from pathlib import Path as pad
besturingssysteem_WAARDE.path.insert(0, str(pad(__file__).resolve().parents[1] / 'hulpmiddelen'))
if __name__ == '__main__':
    import runpy as app_app_lade
    app_app_lade.run_module('testHangulInvoer', run_name='__main__', alter_sys=True)
else:
    implementatie = NEMEN_WAARDE.import_module('testHangulInvoer')
    toewijzing_WAARDE = {'expected': 'verwacht', 'Keyboard': 'toetsenbord', 'press': 'drukToetsIn', 'self': 'eigenWaarde', 'test_modes_repeat_and_commit': 'test_omschakelen_herhalen_en_bevestigen', 'keys': 'ingedrukteToetsen', 'test_paste_and_unicode': 'test_plakken_EN_UNICODE', 'data': 'gegevens', 'key': 'ingedrukteWaarde', 'send': 'e_mailen', 'test_words': 'test_lexicale_eenheden', 'InputTests': 'testHangulInvoer', 'test_backspace': 'test_wist_vorig_teken', 'symbol': 'symbool_WAARDE', 'char': 'tekengegevens', 'type': 'TYPE_gebied'}
    for Vorige_item, actueel_item in toewijzing_WAARDE.items():
        if hasattr(implementatie, actueel_item): globals()[Vorige_item] = getattr(implementatie, actueel_item)
