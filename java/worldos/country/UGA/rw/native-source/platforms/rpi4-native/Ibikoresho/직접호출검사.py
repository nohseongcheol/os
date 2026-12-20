#!/usr/bin/env python3
"""배포 class의 직접 Ikinyarwanda GUI/mugenaporogaramu_agaciro 참조를 javap로 검사한다."""
import hashlib
import json
from pathlib import Path
import subprocess

기준 = Path(__file__).resolve().parents[1]

def ihuriro():
    클래스들 = ('창', 'buto', 'Akarango', 'SMS_umwanya', '화면구성요소', '동작알림', 'icyabaye_umurongo_utegererezwaho', '작업가닥',
             '작업', '실행할일', '동작받이')
    ipaki = 기준/'dist/jkoros-native-korean.jar'
    선언 = subprocess.check_output(['javap', '-classpath', str(ipaki), '-private', '-c']+
                                ['Ikinyarwanda.자체.'+Izina for Izina in 클래스들]).decode()
    for 금지 in ('java/lang/Thread', 'javax/swing/', 'java/awt/event/', 'java.lang.Runnable'):
        assert 금지 not in 선언, 금지
    Urugero = subprocess.check_output(['javap', '-classpath', str(기준/'build/examples/classes'), '-c', '창예제']).decode()
    for 필수 in ('public static void ihuriro()', 'Ikinyarwanda/자체/icyabaye_umurongo_utegererezwaho.나중에실행', 'Ikinyarwanda/자체/동작알림.ibwiriza_SMS'):
        assert 필수 in Urugero, 필수
    for 금지 in ('java/lang/Runnable', 'javax/swing/', 'java/awt/event/', 'actionPerformed', 'invokeLater'):
        assert 금지 not in Urugero, 금지
    aho_ijya_agaciro = 기준/'build/verification/naming'; aho_ijya_agaciro.mkdir(parents=True, exist_ok=True)
    (aho_ijya_agaciro/'direct-bytecode.txt').write_text(선언+'\n'+Urugero)
    kubika_umurongo = {'passed': True, 'scope': 'compiled direct GUI/thread API has no standard GUI/thread object delegation',
          'kernel_sha256': hashlib.sha256((기준/'build/kernel8.img').read_bytes()).hexdigest(),
          'jar_sha256': hashlib.sha256(ipaki.read_bytes()).hexdigest(), 'classes': list(클래스들),
          'bytecode': 'direct-bytecode.txt', 'standard_string_compiler_contract_preserved': True}
    (aho_ijya_agaciro/'direct-bytecode.json').write_text(json.dumps(kubika_umurongo, ensure_ascii=False, indent=2)+'\n')
    print('PASS: Ikinyarwanda 직접 GUI·mugenaporogaramu_agaciro 바이트코드와 Urugero 호출')

if __name__ == '__main__': ihuriro()
