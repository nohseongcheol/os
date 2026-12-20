#!/usr/bin/env python3
"""기존 Sti 호환 indgangspunkt. faktisk_data implementering: ../Værktøjer/SDK_kompilere.py"""
import importlib as TAG_VÆRDI
import sys as operativsystem_VÆRDI
from pathlib import Path as Sti
operativsystem_VÆRDI.path.insert(0, str(Sti(__file__).resolve().parents[1] / 'Værktøjer'))
if __name__ == '__main__':
    import runpy as app_Kvikstart
    app_Kvikstart.run_module('SDK_kompilere', run_name='__main__', alter_sys=True)
else:
    implementering = TAG_VÆRDI.import_module('SDK_kompilere')
    tilknytning_VÆRDI = {'compiler': 'compiler_værktøj', 'obj': 'destinationsfil', 'sdk': 'Development_Kit', 'output': 'produktoutput', 'main': 'Kør_2', 'elf': 'eksekverbar_fil', 'is_c': 'it_C_Sprog', 'parser': 'parser', 'language': 'Sprog', 'work': '작업경로', 'args': 'argument_MATRIX'}
    for Forrige_vare, aktuel_vare in tilknytning_VÆRDI.items():
        if hasattr(implementering, aktuel_vare): globals()[Forrige_vare] = getattr(implementering, aktuel_vare)
