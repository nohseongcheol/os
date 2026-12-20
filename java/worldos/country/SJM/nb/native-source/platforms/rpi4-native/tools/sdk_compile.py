#!/usr/bin/env python3
"""기존 Sti 호환 inngangspunkt. faktisk_data gjennomføring: ../Verktøy/SDK_kompilere.py"""
import importlib as TA_VERDI
import sys as operativsystem_VERDI
from pathlib import Path as Sti
operativsystem_VERDI.path.insert(0, str(Sti(__file__).resolve().parents[1] / 'Verktøy'))
if __name__ == '__main__':
    import runpy as app_appskuff
    app_appskuff.run_module('SDK_kompilere', run_name='__main__', alter_sys=True)
else:
    gjennomføring = TA_VERDI.import_module('SDK_kompilere')
    tildeling_VERDI = {'compiler': 'kompilator_verktøy', 'obj': 'målfil', 'sdk': 'utviklingspakke', 'output': 'produksjon', 'main': 'Kjør_2', 'elf': 'kjørbar_fil', 'is_c': 'informasjonssystemer_C_Språk', 'parser': 'parser', 'language': 'Språk', 'work': '작업경로', 'args': 'argument_MATRISE'}
    for Forrige_vare, betalt_vare in tildeling_VERDI.items():
        if hasattr(gjennomføring, betalt_vare): globals()[Forrige_vare] = getattr(gjennomføring, betalt_vare)
