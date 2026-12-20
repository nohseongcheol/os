#!/usr/bin/env python3
"""기존 yol 호환 giriş_noktası. fiili_veri gerçekleme: ../araçlar/oluştur.py"""
import importlib as AL_değer
import sys as işletim_sistemi_değer
from pathlib import Path as yol
işletim_sistemi_değer.path.insert(0, str(yol(__file__).resolve().parents[1] / 'araçlar'))
if __name__ == '__main__':
    import runpy as program_Launcher
    program_Launcher.run_module('oluştur', run_name='__main__', alter_sys=True)
else:
    gerçekleme = AL_değer.import_module('oluştur')
    eşleme_değer = {'network': 'ağ', 'BUILD': 'BLD_yol', 'ar': 'Arşiv_araç', 'build_examples': 'örnekleriOluştur', 'posix': 'posixKaynakYolu', 'font_data': 'yazı_tipi_veri', 'flags': 'Yapılandırma_BITS', 'a': 'ilkDeğer', 'cc': 'C_derleyici', 'args': 'bağımsız_değişken_DİZİ', 'source_flags': 'özgünYapılandırma', 'ld': 'bağlayıcı_araç', 'method': 'metot_girdi', 'main': 'çalıştır', 'objcopy': 'nesne_dosyası_dönüştürücü', 'ROOT': 'işlem_kök', 'cxx': 'cppDerleyicisi', 'includes': 'içerirMi', 'compiler': 'derleyici_araç', 'build_users': 'açmak_kullanıcı_yer', 'f': 'Dosya_girdi', 'extra': 'ekBölge', 'exports': 'dışarı_aktarmak_tablo', 'jobs': 'derlemeGörevleri', 'run': 'yürütmek_komut', 'path': 'yol', 'REPO': 'depo_kök', 'tool': 'araçlar', 'classes': 'Sınıf_yol', 'output': 'çıktı', 'samples': 'örnekGirdileri', 'symbol': 'simge_değer', 'source': 'özgünVeri', 'name': 'İsim', 'build_network': 'açmak_ağ', 'font_info': 'yazı_tipi_bilgi', 'manifest': 'paket_iş_bildirim', 'work': 'çalışmaYolu'}
    for Önceki_öğe, geçerli_öğe in eşleme_değer.items():
        if hasattr(gerçekleme, geçerli_öğe): globals()[Önceki_öğe] = getattr(gerçekleme, geçerli_öğe)
