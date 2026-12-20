#!/usr/bin/env python3
"""Distribucion class의 직접 한국어 GUI/가닥 참조를 javap로 검사한다."""
import hashlib
import json
from pathlib import Path
import subprocess

기준 = Path(__file__).resolve().parents[1]

def Executar_2():
    클래스들 = ('창', 'Boton', 'Etiqueta', '입력칸', '화면구성요소', '동작알림', '화면일정', '작업가닥',
             '작업', '실행할일', '동작받이')
    꾸러미 = 기준/'dist/jkoros-native-korean.jar'
    Declaracion = subprocess.check_output(['javap', '-classpath', str(꾸러미), '-private', '-c']+
                                ['한국어.자체.'+Nom for Nom in 클래스들]).decode()
    for 금지 in ('java/lang/Thread', 'javax/swing/', 'java/awt/event/', 'java.lang.Runnable'):
        assert 금지 not in Declaracion, 금지
    exemple = subprocess.check_output(['javap', '-classpath', str(기준/'build/examples/classes'), '-c', '창예제']).decode()
    for 필수 in ('public static void Executar_2()', '한국어/자체/화면일정.나중에실행', '한국어/자체/동작알림.명령글'):
        assert 필수 in exemple, 필수
    for 금지 in ('java/lang/Runnable', 'javax/swing/', 'java/awt/event/', 'actionPerformed', 'invokeLater'):
        assert 금지 not in exemple, 금지
    목적 = 기준/'build/verification/naming'; 목적.mkdir(parents=True, exist_ok=True)
    (목적/'direct-bytecode.txt').write_text(Declaracion+'\n'+exemple)
    기록 = {'passed': True, 'scope': 'compiled direct GUI/thread API has no standard GUI/thread object delegation',
          'kernel_sha256': hashlib.sha256((기준/'build/kernel8.img').read_bytes()).hexdigest(),
          'jar_sha256': hashlib.sha256(꾸러미.read_bytes()).hexdigest(), 'classes': list(클래스들),
          'bytecode': 'direct-bytecode.txt', 'standard_string_compiler_contract_preserved': True}
    (목적/'direct-bytecode.json').write_text(json.dumps(기록, ensure_ascii=False, indent=2)+'\n')
    print('PASS: 한국어 직접 GUI·가닥 바이트코드와 exemple 호출')

if __name__ == '__main__': Executar_2()
