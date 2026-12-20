#!/usr/bin/env python3
"""기존 yol 호환 giriş_noktası. fiili_veri gerçekleme: ../araçlar/test_Masaüstü.py"""
import importlib as AL_değer
import sys as işletim_sistemi_değer
from pathlib import Path as yol
işletim_sistemi_değer.path.insert(0, str(yol(__file__).resolve().parents[1] / 'araçlar'))
if __name__ == '__main__':
    import runpy as program_Launcher
    program_Launcher.run_module('test_Masaüstü', run_name='__main__', alter_sys=True)
else:
    gerçekleme = AL_değer.import_module('test_Masaüstü')
    eşleme_değer = {'x': 'x_koordinatı', 'typing': 'girilenKarakter', 'message': 'uyarı_SMS', 'start': 'çalıştır', 'down': 'basılıyorMu', 'exact': 'ÖZDEŞ_değer', 'i': 'sıraDizini', 'press': 'bas_tuş', 'rectangles': 'dikdörtgenListesi', 'sym': 'simge', 'j': 'içSıra', 'deadline': 'son_tarih_saat', 'proc': 'Süreç', 'data': 'veri', 'main': 'çalıştır', 'w': 'istenenGenişlikDeğeri', 'init': 'başlangıçDeğeri', 'block': 'veri_bloğu', 'ROOT': 'işlem_kök', 'text': 'metin', 'marker': 'işaret', 'report': 'doğrulama_Rapor', 'until': 'bitişSınırı', 'clipboard': 'pano_değer', 'dst': 'hedef_ADRES_08bbd577', 'seen': 'görülmüşGirdiler', 'poll': 'hazırOlmaİzleyicisi', 'transcript': 'döküm', 'port': 'bağlantı_noktası_numarası', 'offset': 'Ofset_değer', 'h': 'istenenYükseklikDeğeri', 'src': 'özgünAdres', 'event': 'Olay', 'encoding': 'karakter_kümesi', 'size': 'Boyut', 'key': 'basılanDeğer', 'pixels': 'pikselListesi', 'y': 'Y_koordinat', 'output': 'çıktı', 'symbol': 'simge_değer', 'client': 'istemci', 'char': 'karakter_verileri', 'rgb': 'kırmızıYeşilMaviRenk'}
    for Önceki_öğe, geçerli_öğe in eşleme_değer.items():
        if hasattr(gerçekleme, geçerli_öğe): globals()[Önceki_öğe] = getattr(gerçekleme, geçerli_öğe)
