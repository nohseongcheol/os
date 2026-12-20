#!/usr/bin/env python3
"""기존 Sti 호환 inngangspunkt. faktisk_data gjennomføring: ../Verktøy/test_strøm.py"""
import importlib as TA_VERDI
import sys as operativsystem_VERDI
from pathlib import Path as Sti
operativsystem_VERDI.path.insert(0, str(Sti(__file__).resolve().parents[1] / 'Verktøy'))
if __name__ == '__main__':
    import runpy as app_appskuff
    app_appskuff.run_module('test_strøm', run_name='__main__', alter_sys=True)
else:
    gjennomføring = TA_VERDI.import_module('test_strøm')
    tildeling_VERDI = {'out': 'KR_data', 'main': 'Kjør_2', 'ROOT': 'speile_rot', 'p': 'data_plassere', 'text': 'Tekst', 'report': 'validering_rapport'}
    for Forrige_vare, betalt_vare in tildeling_VERDI.items():
        if hasattr(gjennomføring, betalt_vare): globals()[Forrige_vare] = getattr(gjennomføring, betalt_vare)
