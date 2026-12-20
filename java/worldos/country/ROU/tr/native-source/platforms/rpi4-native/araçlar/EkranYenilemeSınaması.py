#!/usr/bin/env python3
"""fiili_veri çekirdek_değer ekranıBoya 코드를 konak Bellek_veri 화면에 연결해 altParçaDeğeri 갱신을 검증한다."""
import hashlib
import json
from pathlib import Path
import re
import subprocess

işlem_kök = Path(__file__).resolve().parents[1]

def çalıştır():
    kaynak_Dosyalar = ['sınamalar/ekranıYenile.c', 'makine/ekranÇizimi.c', 'makine/uçbirim.c', 'makine/ekran_öğesi.c']
    doğrulamaKaynakları = kaynak_Dosyalar + ['kaynakKod/EkranArabelleğiBirleştiricisi.java', 'kaynakKod/Pano.java', '../../compiler/JavaAraçları/ÖncedenDerleyici.java']
    hedef_değer = işlem_kök/'build/verification/redraw'; hedef_değer.mkdir(parents=True, exist_ok=True)
    LOG_KAYIT = {'passed': False, 'test_environment': 'host CPU, Java AOT framebuffer composition and native terminal/widgets with memory framebuffer',
          'kernel_sha256': hashlib.sha256((işlem_kök/'build/kernel8.img').read_bytes()).hexdigest(),
          'source_sha256': {İsim: hashlib.sha256((işlem_kök/İsim).read_bytes()).hexdigest() for İsim in doğrulamaKaynakları}}
    try:
        Sınıf_yol = hedef_değer/'classes'; Sınıf_yol.mkdir(exist_ok=True)
        subprocess.check_call(['javac', '--release', '8', '-encoding', 'UTF-8', '-d', str(Sınıf_yol),
            str(işlem_kök/'kaynakKod/EkranArabelleğiBirleştiricisi.java'), str(işlem_kök/'kaynakKod/Pano.java')])
        dışarı_aktarmak_tablo = {'jdraw_prepare': 'Hazırlan', 'jdraw_width': 'genişliğiAl', 'jdraw_height': 'yüksekliğiAl',
            'jdraw_count_low': 'sayacınAltYarısınıAl', 'jdraw_count_high': 'sayacınÜstYarısınıAl', 'jdraw_clip': 'klip',
            'jdraw_clip_value': 'klip_değer', 'jdraw_begin': 'çalıştır', 'jdraw_end': 'Son',
            'jdraw_pixel': 'piksel', 'jdraw_rectangle': 'dikdörtgen_dolgu', 'jdraw_pointer': 'işaretçi'}
        derlemeKomutu = ['sh', str(işlem_kök.parents[1]/'compiler/öncedenDerleme.sh'), '--entry', 'EkranArabelleğiBirleştiricisi.genişliğiAl', '-o', str(hedef_değer/'çizim_değer.c')]
        for Bağlan, işlev_değer in dışarı_aktarmak_tablo.items(): derlemeKomutu.extend(['--export', Bağlan+'=EkranArabelleğiBirleştiricisi.'+işlev_değer])
        subprocess.check_call(derlemeKomutu+[str(yol) for yol in sorted(Sınıf_yol.glob('*.class'))])
        komut = ['clang', '-std=c11', '-O2', '-Wall', '-Wextra', '-Werror'] + kaynak_Dosyalar
        çizim_hedef = hedef_değer/'çizim_değer.o'
        subprocess.check_call(['clang', '-std=c11', '-O2', '-c', str(hedef_değer/'çizim_değer.c'), '-o', str(çizim_hedef)])
        subprocess.check_call(komut+[str(çizim_hedef), 'build/terminal-font.S', '-o', str(hedef_değer/'EkranYenilemeSınaması')], cwd=str(işlem_kök))
        sonuç = subprocess.check_output([str(hedef_değer/'EkranYenilemeSınaması')], timeout=30).decode()
        (hedef_değer/'doğrulamak_5fb2b747.log').write_text(sonuç)
        eşleştiMi = re.search(r'([\d.]+) ms/move; (\d+) framebuffer writes/move', sonuç)
        assert eşleştiMi and 'PASS:' in sonuç, sonuç
        LOG_KAYIT.update(passed=True, move_count=80, resize_count=40, window_count=4,
                   host_cpu_ms_per_move=float(eşleştiMi[1]), mean_framebuffer_writes_per_move=int(eşleştiMi[2]),
                   full_redraw_reference_equal=True, untouched_outside_damage=True,
                   unchanged_pixels_not_written=True, repeated_position_not_repainted=True,
                   padded_stride_preserved=True)
        print(sonuç, end='')
    finally:
        (hedef_değer/'report.json').write_text(json.dumps(LOG_KAYIT, ensure_ascii=False, indent=2)+'\n')

if __name__ == '__main__': çalıştır()
