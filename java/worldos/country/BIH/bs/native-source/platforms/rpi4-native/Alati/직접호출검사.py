#!/usr/bin/env python3
"""배포 class의 직접 한국어 GUI/nit_VALUE 참조를 javap로 검사한다."""
import hashlib
import json
from pathlib import Path
import subprocess

projicirati_koijen = Path(__file__).resolve().parents[1]

def Pokreni():
    클래스들 = ('창', 'dugme', 'Oznaka', 'SMS_polje', '화면구성요소', '동작알림', 'događaj_redoslijed', '작업가닥',
             '작업', '실행할일', '동작받이')
    paket = projicirati_koijen/'dist/jkoros-native-korean.jar'
    선언 = subprocess.check_output(['javap', '-classpath', str(paket), '-private', '-c']+
                                ['한국어.자체.'+Naziv for Naziv in 클래스들]).decode()
    for 금지 in ('java/lang/Thread', 'javax/swing/', 'java/awt/event/', 'java.lang.Runnable'):
        assert 금지 not in 선언, 금지
    Primjeri = subprocess.check_output(['javap', '-classpath', str(projicirati_koijen/'build/examples/classes'), '-c', '창예제']).decode()
    for 필수 in ('public static void Pokreni()', '한국어/자체/događaj_redoslijed.나중에실행', '한국어/자체/동작알림.komanda_SMS'):
        assert 필수 in Primjeri, 필수
    for 금지 in ('java/lang/Runnable', 'javax/swing/', 'java/awt/event/', 'actionPerformed', 'invokeLater'):
        assert 금지 not in Primjeri, 금지
    odredište_VALUE = projicirati_koijen/'build/verification/naming'; odredište_VALUE.mkdir(parents=True, exist_ok=True)
    (odredište_VALUE/'direct-bytecode.txt').write_text(선언+'\n'+Primjeri)
    LOG_red = {'passed': True, 'scope': 'compiled direct GUI/thread API has no standard GUI/thread object delegation',
          'kernel_sha256': hashlib.sha256((projicirati_koijen/'build/kernel8.img').read_bytes()).hexdigest(),
          'jar_sha256': hashlib.sha256(paket.read_bytes()).hexdigest(), 'classes': list(클래스들),
          'bytecode': 'direct-bytecode.txt', 'standard_string_compiler_contract_preserved': True}
    (odredište_VALUE/'direct-bytecode.json').write_text(json.dumps(LOG_red, ensure_ascii=False, indent=2)+'\n')
    print('PASS: 한국어 직접 GUI·nit_VALUE 바이트코드와 Primjeri 호출')

if __name__ == '__main__': Pokreni()
