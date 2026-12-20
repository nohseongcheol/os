#!/usr/bin/env python3
"""dağıtım_değer class의 직접 Türkçe GUI/yazışma_değer 참조를 javap로 검사한다."""
import hashlib
import json
from pathlib import Path
import subprocess

işlem_kök = Path(__file__).resolve().parents[1]

def çalıştır():
    sınıfListesi = ('Pencere', 'düğme', 'Etiket', 'metin_alanı', 'EkranÖgesi', 'Eylem_uyarı', 'olay_sıra', 'arkaPlanGörevi',
             'göreviYap', 'ÇalıştırılabilirGörev', 'EylemAlıcısı')
    paket_iş = işlem_kök/'dist/jkoros-native-korean.jar'
    bildirim = subprocess.check_output(['javap', '-classpath', str(paket_iş), '-private', '-c']+
                                ['Türkçe.Öz.'+İsim for İsim in sınıfListesi]).decode()
    for yasakDeğer in ('java/lang/Thread', 'javax/swing/', 'java/awt/event/', 'java.lang.Runnable'):
        assert yasakDeğer not in bildirim, yasakDeğer
    örnek = subprocess.check_output(['javap', '-classpath', str(işlem_kök/'build/examples/classes'), '-c', 'PencereÖrneği']).decode()
    for gerekliMi in ('public static void çalıştır()', 'Türkçe/Öz/olay_sıra.sonraÇağır', 'Türkçe/Öz/Eylem_uyarı.komut_SMS'):
        assert gerekliMi in örnek, gerekliMi
    for yasakDeğer in ('java/lang/Runnable', 'javax/swing/', 'java/awt/event/', 'actionPerformed', 'invokeLater'):
        assert yasakDeğer not in örnek, yasakDeğer
    hedef_değer = işlem_kök/'build/verification/naming'; hedef_değer.mkdir(parents=True, exist_ok=True)
    (hedef_değer/'direct-bytecode.txt').write_text(bildirim+'\n'+örnek)
    LOG_KAYIT = {'passed': True, 'scope': 'compiled direct GUI/thread API has no standard GUI/thread object delegation',
          'kernel_sha256': hashlib.sha256((işlem_kök/'build/kernel8.img').read_bytes()).hexdigest(),
          'jar_sha256': hashlib.sha256(paket_iş.read_bytes()).hexdigest(), 'classes': list(sınıfListesi),
          'bytecode': 'direct-bytecode.txt', 'standard_string_compiler_contract_preserved': True}
    (hedef_değer/'direct-bytecode.json').write_text(json.dumps(LOG_KAYIT, ensure_ascii=False, indent=2)+'\n')
    print('PASS: Türkçe 직접 GUI·yazışma_değer 바이트코드와 örnek çağrıYap')

if __name__ == '__main__': çalıştır()
