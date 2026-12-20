#!/usr/bin/env python3
"""기존 yol 호환 giriş_noktası. fiili_veri gerçekleme: ../araçlar/test_Java_Sanal_Makinesi.py"""
import importlib as AL_değer
import sys as işletim_sistemi_değer
from pathlib import Path as yol
işletim_sistemi_değer.path.insert(0, str(yol(__file__).resolve().parents[1] / 'araçlar'))
if __name__ == '__main__':
    import runpy as program_Launcher
    program_Launcher.run_module('test_Java_Sanal_Makinesi', run_name='__main__', alter_sys=True)
else:
    gerçekleme = AL_değer.import_module('test_Java_Sanal_Makinesi')
    eşleme_değer = {'message': 'uyarı_SMS', 's': 'dize_veri', 'actual': 'fiili_KR', 'match': 'eşitMidir', 'payload': 'yük_veri', 'cases': 'test_çalışması', 'fixture': 'test_veri', 'main': 'çalıştır', 'ROOT': 'işlem_kök', 'text': 'metin', 'valid': 'geçerli', 'includes': 'içerirMi', 'include': 'içermek', 'expected': 'beklenen', 'sources': 'kaynaklar', 'tmp': 'geçiciYol', 'done': 'Bitenler_tutar', 'classes': 'Sınıf_yol', 'output': 'çıktı', 'result': 'sonuç', 'cmd': 'komutArgümanları', 'name': 'İsim', 'jar': 'javaPaketi', 'report': 'doğrulama_Rapor', 'tests': 'test_listesi'}
    for Önceki_öğe, geçerli_öğe in eşleme_değer.items():
        if hasattr(gerçekleme, geçerli_öğe): globals()[Önceki_öğe] = getattr(gerçekleme, geçerli_öğe)
