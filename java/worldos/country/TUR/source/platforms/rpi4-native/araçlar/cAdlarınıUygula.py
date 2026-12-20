#!/usr/bin/env python3
"""bildirim 고유번호와 UTF-8 bayt_değer 위치로 Öz C 이름을 옮기는 일회성 이행 araçlar.

dış_değer 구조체의 멤버, dize_değer, C 표준 işlev_değer, Taşıma 규약은 보존한다.
입력은 değiştirmek_değer öncekiDeğer 소스에 대한 cAdlarınıÇözümle.py 결과여야 한다.
"""
import json
import re
from collections import defaultdict
from pathlib import Path

işlem_kök = Path(__file__).resolve().parents[1]

def yürütmek_komut():
    Analiz_değer = json.loads((işlem_kök/'build/한국어화/시언어분석.json').read_text())
    if Analiz_değer['hata']: raise SystemExit('Analiz_değer 오류를 먼저 해결해야 합니다.')
    ad_tablo = json.loads((işlem_kök/'adlandırma/cAdları.json').read_text())
    SD = set(json.loads((işlem_kök/'adlandırma/standartAdlar.json').read_text()))
    bildirim_tablo = Analiz_değer['bildirim']
    değiştirilecekBildirim = {BENZERSİZ_değer:ad_tablo[girdi_değer['İsim']] for BENZERSİZ_değer,girdi_değer in bildirim_tablo.items()
                if girdi_değer['İsim'] in ad_tablo and girdi_değer['İsim'] not in SD}
    cxn_tablo = {girdi_değer['İsim']:ad_tablo[girdi_değer['İsim']] for girdi_değer in bildirim_tablo.values()
              if girdi_değer.get('Bağlan')==4 and girdi_değer['Tip_değer'] in (8,9)
              and girdi_değer['İsim'] in ad_tablo and girdi_değer['İsim'] not in SD}
    # oluşturmak AOT C·어셈블리·공개 SDK가 공유하는 바이너리 Bağlan 이름만 유지한다.
    başDeğeri = ['/* Türkçe kaynak_ağaç 이름과 기존 makine Bağlan sözleşme_değeri. 자동 oluşturmak: adlandırma/cAdları.json */',
           '#ifndef yerelMakineBağlantıAdlarıBaşlığı', '#define yerelMakineBağlantıAdlarıBaşlığı']
    başDeğeri += ['#define '+Yeni_ad+' '+eskiAd for eskiAd,Yeni_ad in sorted(cxn_tablo.items())]
    başDeğeri += ['#endif','']
    (işlem_kök/'adlandırma/makineBağlantıAdları.h').write_text('\n'.join(başDeğeri))
    Değişiklikler_Liste = defaultdict(dict)
    for dosya,Ofset_değer,İsim,BENZERSİZ_değer in Analiz_değer['Başvuru']:
        if BENZERSİZ_değer in değiştirilecekBildirim:
            Değişiklikler_Liste[dosya][Ofset_değer] = (İsim,değiştirilecekBildirim[BENZERSİZ_değer])
    LOG_KAYIT = ['dosya\t원래바이트위치\t이전이름\t한국어이름']
    yoksaymak_değer = []
    for dosya,değiştirmek_değer in Değişiklikler_Liste.items():
        yol = Path(dosya); asıl = yol.read_bytes(); veri = asıl
        for Ofset_değer,(eskiAd,Yeni_ad) in sorted(değiştirmek_değer.items(),reverse=True):
            sonlanış = Ofset_değer+len(eskiAd.encode())
            if asıl[Ofset_değer:sonlanış] != eskiAd.encode():
                yoksaymak_değer.append((str(yol.relative_to(işlem_kök)),Ofset_değer,eskiAd));continue
            veri = veri[:Ofset_değer]+Yeni_ad.encode()+veri[sonlanış:]
            LOG_KAYIT.append('{}\t{}\t{}\t{}'.format(yol.relative_to(işlem_kök),Ofset_değer,eskiAd,Yeni_ad))
        yol.write_bytes(veri)
    # kaynağıÖnİşle 매개변수는 AST의 선언으로 나타나지 않는다. kaynağıÖnİşle 줄만 보완한다.
    sözBirimi = re.compile(r'"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|//[^\n]*|/\*[\s\S]*?\*/|\b[A-Za-z_]\w*\b')
    makro_değer = {girdi_değer['İsim']:ad_tablo[girdi_değer['İsim']] for girdi_değer in bildirim_tablo.values()
              if girdi_değer['Tip_değer']==501 and girdi_değer['İsim'] in ad_tablo and girdi_değer['İsim'] not in SD}
    for yol in sorted({Path(girdi_değer['dosya']) for girdi_değer in bildirim_tablo.values()}):
        hat_Liste = yol.read_text().splitlines(True); devamBaytıMı = False
        for Dizin,girdi_satırı in enumerate(hat_Liste):
            kaynağıÖnİşle = devamBaytıMı or bool(re.match(r'\s*#',girdi_satırı))
            devamBaytıMı = kaynağıÖnİşle and girdi_satırı.rstrip().endswith('\\')
            if kaynağıÖnİşle:
                arama_tablosu = ad_tablo if re.match(r'\s*#\s*define\b',girdi_satırı) or devamBaytıMı else makro_değer
                hat_Liste[Dizin] = sözBirimi.sub(lambda eşleştiMi: arama_tablosu.get(eşleştiMi[0],eşleştiMi[0]) if eşleştiMi[0] not in SD else eşleştiMi[0],girdi_satırı)
        yol.write_text(''.join(hat_Liste))
    # 각 Öz çevir_kaynak 단위에만 연결표를 넣는다. dış_değer 배포본에는 전파하지 않는다.
    for yol in sorted({Path(girdi_değer['dosya']) for girdi_değer in bildirim_tablo.values()}):
        if yol.suffix not in ('.c','.cpp'):continue
        eş_değer = '../' * len(yol.relative_to(işlem_kök).parts[:-1]) + 'adlandırma/makineBağlantıAdları.h'
        yol.write_text('#include "'+eş_değer+'"\n'+yol.read_text())
    (işlem_kök/'adlandırma/C_ad_eşleme.tsv').write_text('\n'.join(LOG_KAYIT)+'\n')
    (işlem_kök/'build/한국어화/전처리참조.json').write_text(json.dumps(yoksaymak_değer,ensure_ascii=False,indent=2)+'\n')
    print('değiştirmek_değer',len(LOG_KAYIT)-1,'kaynağıÖnİşle 재검토',len(yoksaymak_değer),'makine Bağlan',len(cxn_tablo))

if __name__=='__main__': yürütmek_komut()
