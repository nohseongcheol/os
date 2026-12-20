#!/usr/bin/env python3
"""기존 yol 호환 giriş_noktası. fiili_veri gerçekleme: ../araçlar/örnekleriSına.py"""
import importlib as AL_değer
import sys as işletim_sistemi_değer
from pathlib import Path as yol
işletim_sistemi_değer.path.insert(0, str(yol(__file__).resolve().parents[1] / 'araçlar'))
if __name__ == '__main__':
    import runpy as program_Launcher
    program_Launcher.run_module('örnekleriSına', run_name='__main__', alter_sys=True)
else:
    gerçekleme = AL_değer.import_module('örnekleriSına')
    eşleme_değer = {'count': 'girdi_BAĞ_DEĞ_SAY', 'exact': 'ÖZDEŞ_değer', 'expected_file': 'beklenenDosya', 'ftp_port': 'dosya_aktarımı_bağlantı_noktası_numarası', 'data': 'veri', 'graphics_command': 'grafik_komut', 'main': 'çalıştır', 'row': 'SATIR_konum', 'init': 'başlangıçDeğeri', 'target': 'hedef', 'ROOT': 'işlem_kök', 'text': 'metin', 'binary': 'ikili', 'out': 'KR_veri', 'entry': 'giriş_noktası', 'got': 'GETİRİ_BAĞ_DEĞ_SAY', 'port': 'bağlantı_noktası_numarası', 'graphics_start': 'Start_çizim', 'col': 'SÜTUN_konum', 'begin': 'Start_Ofset', 'kind': 'alan_değer', 'selector': 'seçici', 'n': 'öğe_BAĞ_DEĞ_SAY', 'key': 'basılanDeğer', 'y': 'Y_koordinat', 'client': 'istemci', 'line': 'girdi_satırı', 'report': 'doğrulama_Rapor', 'language': 'Dil', 'x': 'x_koordinatı', 'start': 'çalıştır', 'rgb': 'kırmızıYeşilMaviRenk', 'down': 'basılıyorMu', 'listing': 'göndermek_Liste', 'payload': 'yük_veri', 'proc': 'Süreç', 'w': 'istenenGenişlikDeğeri', 'temporary': 'geçici', 'echo': 'yankı_sunucu_girdi', 'label': 'ad_tablo', 'content': 'içerik_değer', 'argument': 'iletilenDeğer', 'EchoServers': 'yankı_Sunucular', 'marker': 'işaret', 'expected': 'beklenen', 'test_language': 'test_Dil', 'filename': 'Dosya_girdi_ad', 'shell': 'kabuk', 'color': 'pikselRengi', 'transcript': 'döküm', 'offset': 'Ofset_değer', 'h': 'istenenYükseklikDeğeri', 'run': 'yürütmek_komut', 'c': 'kod_noktası', 'path': 'yol', 'encoding': 'karakter_kümesi', 'end': 'Bitiş_Ofset', 'ftp': 'dosya_aktarımı_cxn', 'pixels': 'pikselListesi', 'symbol': 'simge_değer', 'source': 'özgünVeri', 'name': 'İsim', 'receive': 'almak_belge', 'manifest': 'paket_iş_bildirim'}
    for Önceki_öğe, geçerli_öğe in eşleme_değer.items():
        if hasattr(gerçekleme, geçerli_öğe): globals()[Önceki_öğe] = getattr(gerçekleme, geçerli_öğe)
