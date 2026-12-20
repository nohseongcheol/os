#!/usr/bin/env python3
"""기존 yol 호환 giriş_noktası. fiili_veri gerçekleme: ../araçlar/remminaSına.py"""
import importlib as AL_değer
import sys as işletim_sistemi_değer
from pathlib import Path as yol
işletim_sistemi_değer.path.insert(0, str(yol(__file__).resolve().parents[1] / 'araçlar'))
if __name__ == '__main__':
    import runpy as program_Launcher
    program_Launcher.run_module('remminaSına', run_name='__main__', alter_sys=True)
else:
    gerçekleme = AL_değer.import_module('remminaSına')
    eşleme_değer = {'wait': 'beklemeyeGeç', 'typing': 'girilenKarakter', 'start': 'çalıştır', 'profile': 'Profil', 'focused': 'Odaklanmış', 'serial': 'seriGirdiÇıktı', 'keys': 'basılıTuşlar', 'server': 'sunucu_değer', 'log': 'LOG_KAYIT', 'args': 'bağımsız_değişken_DİZİ', 'deadline': 'son_tarih_saat', 'data': 'veri', 'candidate': 'aday', 'logs': 'günlükKayıtları', 'kw': 'adlandırılmış_bağımsız_değişken', 'number': 'sayısalDeğer', 'main': 'çalıştır', 'ready': 'hazırlıkTamam', 'found': 'Ara_KR', 'guest': 'konuk', 'ROOT': 'işlem_kök', 'marker': 'işaret', 'text': 'metin', 'out': 'KR_veri', 'env': 'ortam', 'f': 'Dosya_girdi', 'port': 'bağlantı_noktası_numarası', 'offset': 'Ofset_değer', 'version': 'sürüm_numarası', 'p': 'veri_konum', 'selector': 'seçici', 'xvfb': 'sanal_monitör', 'display': 'monitör', 'n': 'öğe_BAĞ_DEĞ_SAY', 'key': 'basılanDeğer', 'processes': 'çalışanSüreçler', 'rootfs': 'kökDosyaSistemi', 'xdo': 'sanal_artış_araç', 'name': 'İsim', 'window': 'Pencere', 'report': 'doğrulama_Rapor', 'work': 'çalışmaYolu'}
    for Önceki_öğe, geçerli_öğe in eşleme_değer.items():
        if hasattr(gerçekleme, geçerli_öğe): globals()[Önceki_öğe] = getattr(gerçekleme, geçerli_öğe)
