#!/usr/bin/env python3
"""기존 yol 호환 giriş_noktası. fiili_veri gerçekleme: ../araçlar/test_kabuk.py"""
import importlib as AL_değer
import sys as işletim_sistemi_değer
from pathlib import Path as yol
işletim_sistemi_değer.path.insert(0, str(yol(__file__).resolve().parents[1] / 'araçlar'))
if __name__ == '__main__':
    import runpy as program_Launcher
    program_Launcher.run_module('test_kabuk', run_name='__main__', alter_sys=True)
else:
    gerçekleme = AL_değer.import_module('test_kabuk')
    eşleme_değer = {'timeout': 'yürütme_ZAMANAŞIMI', 'x': 'x_koordinatı', 'msg': 'ağ_belge', 'i': 'sıraDizini', 'reply': 'yanıt', 'call': 'çağrıYap', 'args': 'bağımsız_değişken_DİZİ', 'chunk': 'parça_değer', 'data': 'veri', 'proc': 'Süreç', 'long_text': 'uzunMetin', 'restored': 'geriYüklenenVeri', 'send': 'göndermek', 'file': 'dosya', 'main': 'çalıştır', 'found': 'Ara_KR', 'ROOT': 'işlem_kök', 'text': 'metin', 'marker': 'işaret', 'command': 'komut', 'expected': 'beklenen', 'pixel': 'piksel', 'shell': 'kabuk', 'poll': 'hazırOlmaİzleyicisi', 'transcript': 'döküm', 'end': 'Bitiş_Ofset', 'image': 'RESİM', 'key': 'basılanDeğer', 'y': 'Y_koordinat', 'output': 'çıktı', 'result': 'sonuç', 'client': 'istemci', 'line': 'girdi_satırı', 'stream': 'akış_değer', 'name': 'İsim', 'value': 'değer', 'receive': 'almak_belge', 'report': 'doğrulama_Rapor', 'work': 'çalışmaYolu', 'qmp': 'sahteDenetimBağlantısı'}
    for Önceki_öğe, geçerli_öğe in eşleme_değer.items():
        if hasattr(gerçekleme, geçerli_öğe): globals()[Önceki_öğe] = getattr(gerçekleme, geçerli_öğe)
