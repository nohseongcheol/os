#!/usr/bin/env python3
"""기존 yol 호환 giriş_noktası. fiili_veri gerçekleme: ../araçlar/açmak_RESİM.py"""
import importlib as AL_değer
import sys as işletim_sistemi_değer
from pathlib import Path as yol
işletim_sistemi_değer.path.insert(0, str(yol(__file__).resolve().parents[1] / 'araçlar'))
if __name__ == '__main__':
    import runpy as program_Launcher
    program_Launcher.run_module('açmak_RESİM', run_name='__main__', alter_sys=True)
else:
    gerçekleme = AL_değer.import_module('açmak_RESİM')
    eşleme_değer = {'total': 'toplam_kapasite', 'start': 'çalıştır', 'firmware': 'üretici_yazılımı_değer', 'files': 'dosya_listesi', 'archive_base': 'Arşiv_TABAN', 'partition': 'bölüm_Dosya', 'archive': 'Arşiv', 'main': 'çalıştır', 'block': 'veri_bloğu', 'ROOT': 'işlem_kök', 'boot': 'önyüklemeYolu', 'stage': 'aşama_değer', 'out': 'KR_veri', 'expected': 'beklenen', 'f': 'Dosya_girdi', 'src': 'özgünAdres', 'path': 'yol', 'p': 'veri_konum', 'extracted': 'ayıklanmış', 'member': 'üye', 'mbr': 'ana_önyükleme_kaydı', 'image': 'RESİM', 'sector_count': 'sektörSayısı', 'dist': 'dağıtım_yol', 'sha': 'özetiHesapla', 'license_': 'lisans', 'source': 'özgünVeri', 'name': 'İsim', 'value': 'değer', 'manifest': 'paket_iş_bildirim', 'dest': 'hedef_değer_konum', 'work': 'çalışmaYolu'}
    for Önceki_öğe, geçerli_öğe in eşleme_değer.items():
        if hasattr(gerçekleme, geçerli_öğe): globals()[Önceki_öğe] = getattr(gerçekleme, geçerli_öğe)
