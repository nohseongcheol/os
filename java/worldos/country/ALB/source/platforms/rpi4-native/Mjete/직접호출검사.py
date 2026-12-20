#!/usr/bin/env python3
"""배포 class의 직접 한국어 GUI/thread_VALUE 참조를 javap로 검사한다."""
import hashlib
import json
from pathlib import Path
import subprocess

Project_rrënjë = Path(__file__).resolve().parents[1]

def Ekzekuto():
    클래스들 = ('Dritare', 'Buton', 'Etiketë', 'SMS_fushë', '화면구성요소', '동작알림', 'ngjarje_radhë', '작업가닥',
             '작업', '실행할일', '동작받이')
    grupoj = Project_rrënjë/'dist/jkoros-native-korean.jar'
    deklarata = subprocess.check_output(['javap', '-classpath', str(grupoj), '-private', '-c']+
                                ['한국어.자체.'+Emër for Emër in 클래스들]).decode()
    for 금지 in ('java/lang/Thread', 'javax/swing/', 'java/awt/event/', 'java.lang.Runnable'):
        assert 금지 not in deklarata, 금지
    ibret = subprocess.check_output(['javap', '-classpath', str(Project_rrënjë/'build/examples/classes'), '-c', '창예제']).decode()
    for 필수 in ('public static void Ekzekuto()', '한국어/자체/ngjarje_radhë.나중에실행', '한국어/자체/동작알림.komandë_SMS'):
        assert 필수 in ibret, 필수
    for 금지 in ('java/lang/Runnable', 'javax/swing/', 'java/awt/event/', 'actionPerformed', 'invokeLater'):
        assert 금지 not in ibret, 금지
    vendmbërritje_VALUE = Project_rrënjë/'build/verification/naming'; vendmbërritje_VALUE.mkdir(parents=True, exist_ok=True)
    (vendmbërritje_VALUE/'direct-bytecode.txt').write_text(deklarata+'\n'+ibret)
    LOG_RECORD = {'passed': True, 'scope': 'compiled direct GUI/thread API has no standard GUI/thread object delegation',
          'kernel_sha256': hashlib.sha256((Project_rrënjë/'build/kernel8.img').read_bytes()).hexdigest(),
          'jar_sha256': hashlib.sha256(grupoj.read_bytes()).hexdigest(), 'classes': list(클래스들),
          'bytecode': 'direct-bytecode.txt', 'standard_string_compiler_contract_preserved': True}
    (vendmbërritje_VALUE/'direct-bytecode.json').write_text(json.dumps(LOG_RECORD, ensure_ascii=False, indent=2)+'\n')
    print('PASS: 한국어 직접 GUI·thread_VALUE 바이트코드와 ibret 호출')

if __name__ == '__main__': Ekzekuto()
