#!/usr/bin/env python3
"""기존 yol 호환 giriş_noktası. fiili_veri gerçekleme: ../araçlar/Masaüstü_Görünüm.py"""
import importlib as AL_değer
import sys as işletim_sistemi_değer
from pathlib import Path as yol
işletim_sistemi_değer.path.insert(0, str(yol(__file__).resolve().parents[1] / 'araçlar'))
if __name__ == '__main__':
    import runpy as program_Launcher
    program_Launcher.run_module('Masaüstü_Görünüm', run_name='__main__', alter_sys=True)
else:
    gerçekleme = AL_değer.import_module('Masaüstü_Görünüm')
    eşleme_değer = {'count': 'girdi_BAĞ_DEĞ_SAY', 'special': 'özelTuş', 'error': 'hata', 'exact': 'ÖZDEŞ_değer', 'network': 'ağ', 'closed': 'bilgi_teknolojisi_kapalı', 'length': 'süre_değer', 'opened': 'açıldı', 'ftp_port': 'dosya_aktarımı_bağlantı_noktası_numarası', 'server': 'sunucu_değer', 'resources': 'Kaynaklar', 'data': 'veri', 'shift': 'SHIFT_tuşu', 'send': 'göndermek', 'run_desktop': 'çalıştırma_Masaüstü', 'protocol': 'ağ_ABI', 'forwards': 'iletimKuralları', 'host': 'konak', 'text': 'metin', 'korean': 'korece', 'port': 'bağlantı_noktası_numarası', 'signum': 'sinyalNumarası', 'version': 'sürüm_numarası', 'parser': 'ayrıştırıcı', 'bridge': 'köprü', 'kind': 'alan_değer', 'tail': 'bitişParçası', 'size': 'Boyut', 'previous_buttons': 'öncekiDüğmeler', 'key': 'basılanDeğer', 'y': 'Y_koordinat', 'prefix': 'satır_aralığı_parça', 'client': 'istemci', 'char': 'karakter_verileri', 'work': 'çalışmaYolu', 'Keyboard': 'klavye', 'x': 'x_koordinatı', 'down': 'basılıyorMu', 'net': 'köprü_girdi', 'self': 'özDeğer', 'mode_changed': 'kipDeğişti', 'serial': 'seriGirdiÇıktı', 'args': 'bağımsız_değişken_DİZİ', 'Hangul': 'hangılBirleştir', 'chunk': 'parça_değer', 'proc': 'Süreç', 'Desktop': 'bağla_Masaüstü', 'buttons': 'düğmeler', 'thread': 'arkaPlanGörevi', 'pressed': 'basılıMı', 'previous': 'Önceki', 'toggle': 'geçiş_mod', 'command': 'komut', 'sock': 'yuva_değer', 'frame': 'yürütme_kare', 'ctrl': 'CTRL', 'path': 'yol', 'cp': 'karakter_kodlaması', 'terminate': 'sonlandırmak', 'security': 'Güvenlik', 'vnc_port': 'vncPortu', 'body': 'gövde_metni', 'index': 'ARA_Dizin', 'exited': 'çıkışYapıldıMı', 'keysym': 'tuş_simge', 'output': 'çıktı', 'keyboard': 'klavye_girdi', 'interrupted': 'kesintiyeUğradı', 'listener': 'almak_taşımak', 'reader': 'Okuyucu', 'NetworkBridge': 'köprü_3de4fe3a', 'gui': 'çizimEkranı', 'worker': 'işleniyor_Görev'}
    for Önceki_öğe, geçerli_öğe in eşleme_değer.items():
        if hasattr(gerçekleme, geçerli_öğe): globals()[Önceki_öğe] = getattr(gerçekleme, geçerli_öğe)
