#!/usr/bin/env python3
"""기존 yol 호환 giriş_noktası. fiili_veri gerçekleme: ../araçlar/köprü_3de4fe3a.py"""
import importlib as AL_değer
import sys as işletim_sistemi_değer
from pathlib import Path as yol
işletim_sistemi_değer.path.insert(0, str(yol(__file__).resolve().parents[1] / 'araçlar'))
if __name__ == '__main__':
    import runpy as program_Launcher
    program_Launcher.run_module('köprü_3de4fe3a', run_name='__main__', alter_sys=True)
else:
    gerçekleme = AL_değer.import_module('köprü_3de4fe3a')
    eşleme_değer = {'response': 'cevap', 'parts': 'yol_bileşen', 's': 'dize_veri', 'i': 'sıraDizini', 'close': 'Kapat', 'forward': 'iletimKuralı', 'slip_input': 'Seri_Hat_İnternet_Protokolü_artış', 'self': 'özDeğer', 'item': 'girdi_değer', 'flags': 'Yapılandırma_BITS', 'ftp_port': 'dosya_aktarımı_bağlantı_noktası_numarası', 'args': 'bağımsız_değişken_DİZİ', 'server': 'sunucu_değer', 'data': 'veri', 'ethernet_input': 'Ethernet_artış', 'trace_packet': 'iz_paket', 'GATEWAY': 'ağ_geçidi_donanım_ADRES', 'rule': 'kural_değer', 'protocol': 'ağ_ABI', 'forwards': 'iletimKuralları', 'occupied': 'dolu', 'host': 'konak', 'ack': 'onayNumarası', 'serial_port': 'seriPortNumarası', 'readers': 'okuyucular', 'guest': 'konuk', 'destination': 'hedef_veri_ADRES', 'ethernet_port': 'Ethernet_bağlantı_noktası', 'b': 'SANİYE_değer', 'MAC': 'mutlak_adres', 'arp': 'ADRES_çözme_paket', 'writable': 'yazılabilir', 'direction': 'Yön', 'seq': 'sıraNumarası', 'frame': 'yürütme_kare', 'loop': 'Döngü_değer', 'port': 'bağlantı_noktası_numarası', 'offset': 'Ofset_değer', 'readable': 'okuyabilirMi', 'c': 'kod_noktası', 'p': 'veri_konum', 'writers': 'yazıcılar', 'IP': 'İnternet_adresi_değer', 'e': 'yardımcıGirdi', 'n': 'öğe_BAĞ_DEĞ_SAY', 'packet': 'paket_veri', 'arguments': 'iletilenArgüman', 'source': 'özgünVeri', 'NetworkBridge': 'köprü_3de4fe3a', 'window': 'Pencere', 'capture': 'çekmek'}
    for Önceki_öğe, geçerli_öğe in eşleme_değer.items():
        if hasattr(gerçekleme, geçerli_öğe): globals()[Önceki_öğe] = getattr(gerçekleme, geçerli_öğe)
