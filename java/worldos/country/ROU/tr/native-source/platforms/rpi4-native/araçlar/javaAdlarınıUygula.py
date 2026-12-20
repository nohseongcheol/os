#!/usr/bin/env python3
"""Öz Java yerel_Scope 이름을 바꾼다. dize_değer·주석·dış_değer 멤버 이름은 보존한다."""
import json
import re
from pathlib import Path

işlem_kök = Path(__file__).resolve().parents[1]
eşleme_değer = json.loads((işlem_kök / 'adlandırma/javaAdları.json').read_text())
öbek_ifade = re.compile(r'//[^\n]*|/\*[\s\S]*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|[\w$]+|[^\w\s]', re.UNICODE)
LOG_KAYIT = []
for dizin_değer in ('kaynakKod', 'kullanıcı_alanı/Java', 'YerelJava'):
    for yol in sorted((işlem_kök / dizin_değer).rglob('*.java')):
        kaynakKod = yol.read_text()
        öbekListesi = list(öbek_ifade.finditer(kaynakKod))
        kullanılanAd = {öbek_girdi.group() for öbek_girdi in öbekListesi if re.search('[birinciİşlenen-힣]', öbek_girdi.group())}
        dosya_eşlemesi = {}
        for Önceki_öğe, sonrakiİşlemDeğeri in eşleme_değer.items():
            # A pre-existing Korean binding must never be shadowed by renaming.
            yeniAd = sonrakiİşlemDeğeri
            while yeniAd in kullanılanAd: yeniAd = 'yerel_Scope' + yeniAd
            dosya_eşlemesi[Önceki_öğe] = yeniAd
        değeriDeğiştir = []
        Önceki_öbek = ''
        for öbek_girdi in öbekListesi:
            sözBirimi = öbek_girdi.group()
            if sözBirimi.startswith(('//', '/*', '"', "'")): continue
            if sözBirimi in dosya_eşlemesi and Önceki_öbek != '.':
                değeriDeğiştir.append((öbek_girdi.start(), öbek_girdi.end(), dosya_eşlemesi[sözBirimi]))
                LOG_KAYIT.append((str(yol.relative_to(işlem_kök)), sözBirimi, dosya_eşlemesi[sözBirimi]))
            Önceki_öbek = sözBirimi
        for çalıştır, sonlanış, yeniAd in reversed(değeriDeğiştir): kaynakKod = kaynakKod[:çalıştır] + yeniAd + kaynakKod[sonlanış:]
        if değeriDeğiştir: yol.write_text(kaynakKod)
(işlem_kök / 'adlandırma/javaAdEşlemesi.tsv').write_text('dosya\t이전\t이후\n' + ''.join('\t'.join(girdi_değer)+'\n' for girdi_değer in sorted(set(LOG_KAYIT))))
print('Java İsim Başvuru değiştirmek_değer:', len(LOG_KAYIT))
