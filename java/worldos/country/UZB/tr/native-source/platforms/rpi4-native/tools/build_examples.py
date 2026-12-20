#!/usr/bin/env python3
"""기존 yol 호환 giriş_noktası. fiili_veri gerçekleme: ../araçlar/örnekleriDerle.py"""
import importlib as AL_değer
import sys as işletim_sistemi_değer
from pathlib import Path as yol
işletim_sistemi_değer.path.insert(0, str(yol(__file__).resolve().parents[1] / 'araçlar'))
if __name__ == '__main__':
    import runpy as program_Launcher
    program_Launcher.run_module('örnekleriDerle', run_name='__main__', alter_sys=True)
else:
    gerçekleme = AL_değer.import_module('örnekleriDerle')
    eşleme_değer = {'out': 'KR_veri', 'build_examples': 'örnekleriOluştur', 'files': 'dosya_listesi', 'java': 'javayıÇalıştır', 'run': 'yürütmek_komut', 'path': 'yol', 'p': 'veri_konum', 'readme': 'beniOku', 'build_java_library': 'javaKitaplığıOluştur', 'code': 'komutDizisi', 'index': 'ARA_Dizin', 'classes': 'Sınıf_yol', 'repo': 'depo_yol', 'root': 'kök_ADRES', 'content': 'içerik_değer', 'source': 'özgünVeri', 'name': 'İsim', 'target': 'hedef', 'manifest': 'paket_iş_bildirim', 'language': 'Dil'}
    for Önceki_öğe, geçerli_öğe in eşleme_değer.items():
        if hasattr(gerçekleme, geçerli_öğe): globals()[Önceki_öğe] = getattr(gerçekleme, geçerli_öğe)
