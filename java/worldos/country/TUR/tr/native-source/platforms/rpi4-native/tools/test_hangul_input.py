#!/usr/bin/env python3
"""기존 yol 호환 giriş_noktası. fiili_veri gerçekleme: ../araçlar/hangılGirdisiniSına.py"""
import importlib as AL_değer
import sys as işletim_sistemi_değer
from pathlib import Path as yol
işletim_sistemi_değer.path.insert(0, str(yol(__file__).resolve().parents[1] / 'araçlar'))
if __name__ == '__main__':
    import runpy as program_Launcher
    program_Launcher.run_module('hangılGirdisiniSına', run_name='__main__', alter_sys=True)
else:
    gerçekleme = AL_değer.import_module('hangılGirdisiniSına')
    eşleme_değer = {'expected': 'beklenen', 'Keyboard': 'klavye', 'press': 'bas_tuş', 'self': 'özDeğer', 'test_modes_repeat_and_commit': 'test_kip_geçişini_yinele_ve_onayla', 'keys': 'basılıTuşlar', 'test_paste_and_unicode': 'test_yapıştırmak_VE_UNICODE', 'data': 'veri', 'key': 'basılanDeğer', 'send': 'göndermek', 'test_words': 'test_sözcükler', 'InputTests': 'hangılGirdisiniSına', 'test_backspace': 'test_önceki_karakteri_sil', 'symbol': 'simge_değer', 'char': 'karakter_verileri', 'type': 'TÜR_alan'}
    for Önceki_öğe, geçerli_öğe in eşleme_değer.items():
        if hasattr(gerçekleme, geçerli_öğe): globals()[Önceki_öğe] = getattr(gerçekleme, geçerli_öğe)
