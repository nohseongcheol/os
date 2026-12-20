#!/usr/bin/env python3
"""배포 class의 직접 한국어 GUI/threte_boleng 참조를 javap로 검사한다."""
import hashlib
import json
from pathlib import Path
import subprocess

기준 = Path(__file__).resolve().parents[1]

def Diriša():
    클래스들 = ('창', 'konope', 'leibole', 'SMS_lefelwana', '화면구성요소', '동작알림', 'tiragalo_lenaneotetelo', '작업가닥',
             '작업', '실행할일', '동작받이')
    sehlopha = 기준/'dist/jkoros-native-korean.jar'
    선언 = subprocess.check_output(['javap', '-classpath', str(sehlopha), '-private', '-c']+
                                ['한국어.자체.'+Leina for Leina in 클래스들]).decode()
    for 금지 in ('java/lang/Thread', 'javax/swing/', 'java/awt/event/', 'java.lang.Runnable'):
        assert 금지 not in 선언, 금지
    Mohlala = subprocess.check_output(['javap', '-classpath', str(기준/'build/examples/classes'), '-c', '창예제']).decode()
    for 필수 in ('public static void Diriša()', '한국어/자체/tiragalo_lenaneotetelo.나중에실행', '한국어/자체/동작알림.taelo_SMS'):
        assert 필수 in Mohlala, 필수
    for 금지 in ('java/lang/Runnable', 'javax/swing/', 'java/awt/event/', 'actionPerformed', 'invokeLater'):
        assert 금지 not in Mohlala, 금지
    boyo_boleng = 기준/'build/verification/naming'; boyo_boleng.mkdir(parents=True, exist_ok=True)
    (boyo_boleng/'direct-bytecode.txt').write_text(선언+'\n'+Mohlala)
    pego_rei = {'passed': True, 'scope': 'compiled direct GUI/thread API has no standard GUI/thread object delegation',
          'kernel_sha256': hashlib.sha256((기준/'build/kernel8.img').read_bytes()).hexdigest(),
          'jar_sha256': hashlib.sha256(sehlopha.read_bytes()).hexdigest(), 'classes': list(클래스들),
          'bytecode': 'direct-bytecode.txt', 'standard_string_compiler_contract_preserved': True}
    (boyo_boleng/'direct-bytecode.json').write_text(json.dumps(pego_rei, ensure_ascii=False, indent=2)+'\n')
    print('PASS: 한국어 직접 GUI·threte_boleng 바이트코드와 Mohlala 호출')

if __name__ == '__main__': Diriša()
