#!/usr/bin/env python3
"""Türkçe C 식별자만 UCN으로 옮긴다. dize_değer·Karakterler·주석·include 파일명은 보존한다."""
import argparse
from pathlib import Path
import re

belirteç_değer = re.compile(r'(?P<보존>//[^\n]*|/\*.*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|^[ \t]*#[ \t]*include[ \t]*<[^>]*>)|(?P<tanımlayıcı_değer>[^\W\d]\w*)', re.S | re.M)

def ÇEVİR_değer(kaynakKod):
    def DEĞİŞTİR_değer(eşitMidir):
        if eşitMidir.lastgroup == '보존':
            return eşitMidir[0]
        return ''.join(karakter_değer if ord(karakter_değer) < 128 else
                       ('\\u%04x' if ord(karakter_değer) <= 65535 else '\\U%08x') % ord(karakter_değer)
                       for karakter_değer in eşitMidir[0])
    return belirteç_değer.sub(DEĞİŞTİR_değer, kaynakKod)

def yürütmek_komut():
    ayrıştırıcı_48ee4b1b = argparse.ArgumentParser()
    ayrıştırıcı_48ee4b1b.add_argument('asıl', type=Path)
    ayrıştırıcı_48ee4b1b.add_argument('metinÇıktısı', type=Path)
    bağımsız_değişkenler = ayrıştırıcı_48ee4b1b.parse_args()
    for dosya in sorted(bağımsız_değişkenler.asıl.rglob('*')):
        if dosya.suffix not in ('.c', '.h'):
            continue
        metinÇıktısı = bağımsız_değişkenler.metinÇıktısı / dosya.relative_to(bağımsız_değişkenler.asıl)
        metinÇıktısı.parent.mkdir(parents=True, exist_ok=True)
        yeniKaynak = ÇEVİR_değer(dosya.read_text())
        if not metinÇıktısı.exists() or metinÇıktısı.read_text() != yeniKaynak:
            metinÇıktısı.write_text(yeniKaynak)

if __name__ == '__main__':
    yürütmek_komut()
