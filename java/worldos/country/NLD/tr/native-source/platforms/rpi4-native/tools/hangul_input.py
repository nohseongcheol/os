#!/usr/bin/env python3
"""기존 yol 호환 giriş_noktası. fiili_veri gerçekleme: ../araçlar/hangılGirdisi.py"""
import importlib as AL_değer
import sys as işletim_sistemi_değer
from pathlib import Path as yol
işletim_sistemi_değer.path.insert(0, str(yol(__file__).resolve().parents[1] / 'araçlar'))
if __name__ == '__main__':
    import runpy as program_Launcher
    program_Launcher.run_module('hangılGirdisi', run_name='__main__', alter_sys=True)
else:
    gerçekleme = AL_değer.import_module('hangılGirdisi')
    eşleme_değer = {'old': 'Önceki_öğe', 'backspace': 'öncekiKarakteriSil', 'committed': 'onaylanmış', 'KEYS': 'tuş_Düzen', 'self': 'özDeğer', 'FINALS': 'bileşikSonJamo', 'VOWELS': 'bileşikOrtaJamo', 'INITIAL': 'başJamoTablosu', 'initial': 'başJamo', 'commit': 'bileşimiOnayla', 'feed': 'akış_tuş', 'vowel': 'ortaJamo', 'Hangul': 'hangılBirleştir', 'SPLIT': 'sonJamoyuAyır', 'final': 'sonJamo', 'key': 'basılanDeğer', 'send': 'göndermek', 'left': 'sol', 'FINAL': 'sonJamoTablosu', 'history': 'Geçmiş', 'pair': 'çift', 'char': 'karakter_verileri', 'VOWEL': 'ortaJamoTablosu', 'right': 'hak', 'value': 'değer', 'text': 'metin'}
    for Önceki_öğe, geçerli_öğe in eşleme_değer.items():
        if hasattr(gerçekleme, geçerli_öğe): globals()[Önceki_öğe] = getattr(gerçekleme, geçerli_öğe)
