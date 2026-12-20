#!/usr/bin/env python3
"""기존 yol 호환 giriş_noktası. fiili_veri gerçekleme: ../araçlar/javaKitaplığınıDerle.py"""
import importlib as AL_değer
import sys as işletim_sistemi_değer
from pathlib import Path as yol
işletim_sistemi_değer.path.insert(0, str(yol(__file__).resolve().parents[1] / 'araçlar'))
if __name__ == '__main__':
    import runpy as program_Launcher
    program_Launcher.run_module('javaKitaplığınıDerle', run_name='__main__', alter_sys=True)
else:
    gerçekleme = AL_değer.import_module('javaKitaplığınıDerle')
    eşleme_değer = {'header': 'Başlık_değer', 'sources': 'kaynaklar', 'i': 'sıraDizini', 'info': 'msinfo32_exe', 'payload': 'yük_veri', 'src': 'özgünAdres', 'run': 'yürütmek_komut', 'build_java_library': 'javaKitaplığıOluştur', 'relative': 'göreli_yol', 'classes': 'Sınıf_yol', 'dist': 'dağıtım_yol', 'archive': 'Arşiv', 'output': 'çıktı', 'root': 'kök_ADRES', 'name': 'İsim', 'jar': 'javaPaketi', 'b': 'SANİYE_değer', 'entries': 'girdiListesi'}
    for Önceki_öğe, geçerli_öğe in eşleme_değer.items():
        if hasattr(gerçekleme, geçerli_öğe): globals()[Önceki_öğe] = getattr(gerçekleme, geçerli_öğe)
