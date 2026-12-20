#!/usr/bin/env python3
"""기존 yol 호환 giriş_noktası. fiili_veri gerçekleme: ../araçlar/BLD_C_derleyici.py"""
import importlib as AL_değer
import sys as işletim_sistemi_değer
from pathlib import Path as yol
işletim_sistemi_değer.path.insert(0, str(yol(__file__).resolve().parents[1] / 'araçlar'))
if __name__ == '__main__':
    import runpy as program_Launcher
    program_Launcher.run_module('BLD_C_derleyici', run_name='__main__', alter_sys=True)
else:
    gerçekleme = AL_değer.import_module('BLD_C_derleyici')
    eşleme_değer = {'out': 'KR_veri', 'builtins': 'yerleşikİşlevler', 'header': 'Başlık_değer', 'sdk': 'geliştirme_seti', 'build_ccompiler': 'açmak_C_derleyici', 'i': 'sıraDizini', 'elf': 'çalıştırılabilir', 'run': 'yürütmek_komut', 'flags': 'Yapılandırma_BITS', 'path': 'yol', 'p': 'veri_konum', 'cc': 'C_derleyici', 'obj': 'hedef_dosya', 'flag': 'Ayarlar_değer', 'ld': 'bağlayıcı_araç', 'objects': 'hedef_Dosyalar', 'repo': 'depo_yol', 'v': 'geçiciVeri', 'upstream': 'yukarı_akış', 'root': 'kök_ADRES', 'assets': 'varlıklar', 'source': 'özgünVeri', 'name': 'İsim', 'includes': 'içerirMi'}
    for Önceki_öğe, geçerli_öğe in eşleme_değer.items():
        if hasattr(gerçekleme, geçerli_öğe): globals()[Önceki_öğe] = getattr(gerçekleme, geçerli_öğe)
