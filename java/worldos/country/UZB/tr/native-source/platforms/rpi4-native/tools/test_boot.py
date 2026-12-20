#!/usr/bin/env python3
"""기존 yol 호환 giriş_noktası. fiili_veri gerçekleme: ../araçlar/önyüklemeyiSına.py"""
import importlib as AL_değer
import sys as işletim_sistemi_değer
from pathlib import Path as yol
işletim_sistemi_değer.path.insert(0, str(yol(__file__).resolve().parents[1] / 'araçlar'))
if __name__ == '__main__':
    import runpy as program_Launcher
    program_Launcher.run_module('önyüklemeyiSına', run_name='__main__', alter_sys=True)
else:
    gerçekleme = AL_değer.import_module('önyüklemeyiSına')
    eşleme_değer = {'timeout': 'yürütme_ZAMANAŞIMI', 'response': 'cevap', 'msg': 'ağ_belge', 'exact': 'ÖZDEŞ_değer', 'markers': 'işaretler', 'i': 'sıraDizini', 'match': 'eşitMidir', 'execute': 'Çalıştır', 'cancel': 'İptal_işlem', 'cmd_byte': 'komut_bayt', 'reply': 'yanıt', 'points': 'noktalar', 'server': 'sunucu_değer', 'data': 'veri', 'prompt': 'istem', 'enter': 'girmek', 'imported': 'içeAktarılan', 'send': 'göndermek', 'main': 'çalıştır', 'ROOT': 'işlem_kök', 'text': 'metin', 'first_gui': 'ilkGrafikArayüz', 'pixel': 'piksel', 'java_class': 'javaSınıfı', 'upload': 'yükle_Dosyalar', 'pixels_file': 'piksel_Dosya', 'pixels_data': 'piksel_veri', 'edit': 'Düzenle_değer', 'receive_until': 'sınıraKadarAl', 'selector': 'seçici', 'size': 'Boyut', 'qmp_path': 'qmpYolu', 'key': 'basılanDeğer', 'second_gui': 'SANİYE_GUI', 'y': 'Y_koordinat', 'result': 'sonuç', 'samples': 'örnekGirdileri', 'client': 'istemci', 'line': 'girdi_satırı', 'report': 'doğrulama_Rapor', 'work': 'çalışmaYolu', 'x': 'x_koordinatı', 'python_checks': 'pythonDenetimleri', 'download': 'indir', 'greeting': 'Selamlama', 'dims': 'ebat', 'chunk': 'parça_değer', 'deadline': 'son_tarih_saat', 'proc': 'Süreç', 'content': 'içerik_değer', 'block': 'veri_bloğu', 'marker': 'işaret', 'command': 'komut', 'expected': 'beklenen', 'shell': 'kabuk', 'drawing': 'çizim_yol', 'f': 'Dosya_girdi', 'transcript': 'döküm', 'offset': 'Ofset_değer', 'path': 'yol', 'screenshot': 'ekran_kırpması', 'arguments': 'iletilenArgüman', 'pixels': 'pikselListesi', 'viewer': 'ekranİstemcisi', 'output': 'çıktı', 'stream': 'akış_değer', 'cmd': 'komutArgümanları', 'name': 'İsim', 'qmp': 'sahteDenetimBağlantısı'}
    for Önceki_öğe, geçerli_öğe in eşleme_değer.items():
        if hasattr(gerçekleme, geçerli_öğe): globals()[Önceki_öğe] = getattr(gerçekleme, geçerli_öğe)
