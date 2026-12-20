#!/usr/bin/env python3
"""기존 yol 호환 giriş_noktası. fiili_veri gerçekleme: ../araçlar/elfiSına.py"""
import importlib as AL_değer
import sys as işletim_sistemi_değer
from pathlib import Path as yol
işletim_sistemi_değer.path.insert(0, str(yol(__file__).resolve().parents[1] / 'araçlar'))
if __name__ == '__main__':
    import runpy as program_Launcher
    program_Launcher.run_module('elfiSına', run_name='__main__', alter_sys=True)
else:
    gerçekleme = AL_değer.import_module('elfiSına')
    eşleme_değer = {'out': 'KR_veri', 'expected': 'beklenen', 'phoff': 'program_Başlık_Ofset', 'offset': 'Ofset_değer', 'invalid': 'geçersiz_veri', 'path': 'yol', 'executable': 'yürütülebilir_RESİM', 'rejected': 'retSonucu', 'linux_example': 'linuxÖrneği', 'original': 'asıl', 'result': 'sonuç', 'format_': 'biçim_b87fd068', 'main': 'çalıştır', 'content': 'içerik_değer', 'source': 'özgünVeri', 'name': 'İsim', 'reference': 'Karşılaştırma_temel', 'ROOT': 'işlem_kök', 'value': 'değer', 'report': 'doğrulama_Rapor'}
    for Önceki_öğe, geçerli_öğe in eşleme_değer.items():
        if hasattr(gerçekleme, geçerli_öğe): globals()[Önceki_öğe] = getattr(gerçekleme, geçerli_öğe)
