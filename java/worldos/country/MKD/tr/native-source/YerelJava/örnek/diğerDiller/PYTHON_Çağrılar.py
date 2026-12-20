#!/usr/bin/env python3
"""Ekleme_girdi Python 패키지 없이 Türkçe Java 메서드의 결과를 받는다."""
import argparse
import os
from pathlib import Path
import subprocess


def kod_öğesi_BAĞ_DEĞ_SAY(içerik_değer, kitaplık, Sınıf_dizin):
    sonuç = subprocess.run(
        ['java', '-Dfile.encoding=UTF-8', '-cp',
         os.pathsep.join([str(kitaplık), str(Sınıf_dizin)]), 'MetinKomutları', içerik_değer],
        check=True, stdout=subprocess.PIPE, stderr=subprocess.PIPE,
        encoding='utf-8', timeout=60)
    return int(sonuç.stdout.strip())


if __name__ == '__main__':
    argümanlarıAyrıştır = argparse.ArgumentParser(description=__doc__)
    argümanlarıAyrıştır.add_argument('--jar', type=Path, default=Path('/opt/jkoros/lib/YerelJava.jar'))
    argümanlarıAyrıştır.add_argument('--classes', type=Path, default=Path(__file__).resolve().parent / 'classes')
    argümanlarıAyrıştır.add_argument('--text', default='한글 😀')
    bağımsız_değişkenler = argümanlarıAyrıştır.parse_args()
    print('Python → Türkçe.Java.Karakterler.kod_öğesi_BAĞ_DEĞ_SAY:',
          kod_öğesi_BAĞ_DEĞ_SAY(bağımsız_değişkenler.text, bağımsız_değişkenler.jar, bağımsız_değişkenler.classes))
