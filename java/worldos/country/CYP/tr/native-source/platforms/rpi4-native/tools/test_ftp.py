#!/usr/bin/env python3
"""기존 yol 호환 giriş_noktası. fiili_veri gerçekleme: ../araçlar/test_FTP.py"""
import importlib as AL_değer
import sys as işletim_sistemi_değer
from pathlib import Path as yol
işletim_sistemi_değer.path.insert(0, str(yol(__file__).resolve().parents[1] / 'araçlar'))
if __name__ == '__main__':
    import runpy as program_Launcher
    program_Launcher.run_module('test_FTP', run_name='__main__', alter_sys=True)
else:
    gerçekleme = AL_değer.import_module('test_FTP')
    eşleme_değer = {'timeout': 'yürütme_ZAMANAŞIMI', 'payload': 'yük_veri', 'broken': 'bozuk', 'linux_example': 'linuxÖrneği', 'chunk': 'parça_değer', 'data': 'veri', 'proc': 'Süreç', 'code': 'komutDizisi', 'linux': 'linuxDosyası', 'archive': 'Arşiv', 'main': 'çalıştır', 'net_source': 'NET_kaynak', 'temporary': 'geçici', 'static_source': 'statik_kaynak', 'java_source': 'javaKaynağı', 'echo': 'yankı_sunucu_girdi', 'ROOT': 'işlem_kök', 'text': 'metin', 'marker': 'işaret', 'EchoFixture': 'yankı_düzen', 'command': 'komut', 'out': 'KR_veri', 'expected': 'beklenen', 'server_source': 'sunucu_kaynak', 'shell': 'kabuk', 'upload': 'yükle_Dosyalar', 'transcript': 'döküm', 'port': 'bağlantı_noktası_numarası', 'native': 'yerel_fd019377', 'elf': 'çalıştırılabilir', 'server_udp_port': 'sunucu_veri_birimi_taşımak', 'packed': 'paketlenmiş', 'bridge': 'köprü', 'selector': 'seçici', 'end': 'Bitiş_Ofset', 'e': 'yardımcıGirdi', 'ftp': 'dosya_aktarımı_cxn', 'key': 'basılanDeğer', 'bytecode': 'baytKodu', 'peer': 'eş_değer', 'result': 'sonuç', 'unchanged': 'korunanVeri', 'line': 'girdi_satırı', 'server_tcp_port': 'sunucu_akış_taşımak', 'source': 'özgünVeri', 'NetworkBridge': 'köprü_3de4fe3a', 'jar': 'javaPaketi', 'receive': 'almak_belge', 'report': 'doğrulama_Rapor'}
    for Önceki_öğe, geçerli_öğe in eşleme_değer.items():
        if hasattr(gerçekleme, geçerli_öğe): globals()[Önceki_öğe] = getattr(gerçekleme, geçerli_öğe)
