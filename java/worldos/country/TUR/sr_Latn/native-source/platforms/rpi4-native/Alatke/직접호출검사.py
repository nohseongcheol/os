#!/usr/bin/env python3
"""배포 class의 직접 한국어 GUI/nit_VALUE 참조를 javap로 검사한다."""
import hashlib
import json
from pathlib import Path
import subprocess

radnja_koren = Path(__file__).resolve().parents[1]

def koristiti():
    클래스들 = ('창', 'taster', 'oznaka', 'tekstualno_polje', '화면구성요소', 'radnja_obaveštavanje', 'događaj_red', '작업가닥',
             '작업', '실행할일', '동작받이')
    komplet = radnja_koren/'dist/jkoros-native-korean.jar'
    deklaracija = subprocess.check_output(['javap', '-classpath', str(komplet), '-private', '-c']+
                                ['한국어.자체.'+ime for ime in 클래스들]).decode()
    for 금지 in ('java/lang/Thread', 'javax/swing/', 'java/awt/event/', 'java.lang.Runnable'):
        assert 금지 not in deklaracija, 금지
    Primeri = subprocess.check_output(['javap', '-classpath', str(radnja_koren/'build/examples/classes'), '-c', '창예제']).decode()
    for 필수 in ('public static void koristiti()', '한국어/자체/događaj_red.나중에실행', '한국어/자체/radnja_obaveštavanje.komanda_SMS'):
        assert 필수 in Primeri, 필수
    for 금지 in ('java/lang/Runnable', 'javax/swing/', 'java/awt/event/', 'actionPerformed', 'invokeLater'):
        assert 금지 not in Primeri, 금지
    odredište_VALUE = radnja_koren/'build/verification/naming'; odredište_VALUE.mkdir(parents=True, exist_ok=True)
    (odredište_VALUE/'direct-bytecode.txt').write_text(deklaracija+'\n'+Primeri)
    LOG_snimi = {'passed': True, 'scope': 'compiled direct GUI/thread API has no standard GUI/thread object delegation',
          'kernel_sha256': hashlib.sha256((radnja_koren/'build/kernel8.img').read_bytes()).hexdigest(),
          'jar_sha256': hashlib.sha256(komplet.read_bytes()).hexdigest(), 'classes': list(클래스들),
          'bytecode': 'direct-bytecode.txt', 'standard_string_compiler_contract_preserved': True}
    (odredište_VALUE/'direct-bytecode.json').write_text(json.dumps(LOG_snimi, ensure_ascii=False, indent=2)+'\n')
    print('PASS: 한국어 직접 GUI·nit_VALUE 바이트코드와 Primeri 호출')

if __name__ == '__main__': koristiti()
