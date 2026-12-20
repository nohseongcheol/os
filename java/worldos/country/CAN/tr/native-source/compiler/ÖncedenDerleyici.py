#!/usr/bin/env python3
"""Önceki_öğe Python 경로를 Java 미리 번역기에 연결한다. çevir_kaynak 구현은 JavaAraçları/에 있다."""
from pathlib import Path
import subprocess
import sys
import tempfile
from derleyici import derleme_hatası

işlem_kök = Path(__file__).resolve().parent

class makine_KOD_derleyici:
    def __init__(özDeğer, girdiSınıfları, yürütme_hedef='kernel', yığın_Word_BAĞ_DEĞ_SAY=262144):
        özDeğer.yol_Liste = [veri.yol for veri in girdiSınıfları]
        özDeğer.yürütme_hedef = yürütme_hedef
        özDeğer.yığın_Word_BAĞ_DEĞ_SAY = yığın_Word_BAĞ_DEĞ_SAY

    def oluşturmak(özDeğer, giriş_noktası, dışaAktarımGirdileri, evrenselKarakterGösterimi=False):
        with tempfile.TemporaryDirectory(prefix='java-aot-') as göreviYap:
            KR_yol = Path(göreviYap)/'generated.c'
            komut = ['sh', str(işlem_kök/'öncedenDerleme.sh'), '--entry', giriş_noktası,
                    '--profile', özDeğer.yürütme_hedef, '--heap-words', str(özDeğer.yığın_Word_BAĞ_DEĞ_SAY), '-o', str(KR_yol)]
            if evrenselKarakterGösterimi: komut.append('--ucn')
            for Ata_değer in dışaAktarımGirdileri: komut.extend(['--export', Ata_değer])
            komut.extend(str(yol) for yol in özDeğer.yol_Liste)
            sonuç = subprocess.run(komut, stdout=subprocess.PIPE, stderr=subprocess.PIPE)
            if sonuç.returncode: raise derleme_hatası(sonuç.stderr.decode('utf-8', 'replace'))
            return KR_yol.read_text()

def çalıştır():
    raise SystemExit(subprocess.call(['sh', str(işlem_kök/'öncedenDerleme.sh')] + sys.argv[1:]))

if __name__ == '__main__': çalıştır()
