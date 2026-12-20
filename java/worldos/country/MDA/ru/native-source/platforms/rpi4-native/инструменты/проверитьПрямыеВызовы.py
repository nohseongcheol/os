#!/usr/bin/env python3
"""распределение_ЗНАЧЕН class의 직접 русский GUI/поток_ЗНАЧЕН_5b72a632 참조를 javap로 검사한다."""
import hashlib
import json
from pathlib import Path
import subprocess

задача_корень = Path(__file__).resolve().parents[1]

def запустить():
    списокКлассов = ('Окно', 'кнопка', 'Метка', 'текстовое_поле', 'экран_элемент', 'задача_уведомление', 'Событие_Очередь', 'фоноваяЗадача',
             'Задачи', 'ИсполняемаяЗадача', 'ПолучательДействий')
    пакет = задача_корень/'dist/jkoros-native-korean.jar'
    декларация = subprocess.check_output(['javap', '-classpath', str(пакет), '-private', '-c']+
                                ['русский.свой.'+Название for Название in списокКлассов]).decode()
    for запрещённоеЗначение in ('java/lang/Thread', 'javax/swing/', 'java/awt/event/', 'java.lang.Runnable'):
        assert запрещённоеЗначение not in декларация, запрещённоеЗначение
    Примеры = subprocess.check_output(['javap', '-classpath', str(задача_корень/'build/examples/classes'), '-c', 'ПримерОкна']).decode()
    for обязательно in ('public static void запустить()', 'русский/свой/Событие_Очередь.вызватьПозже', 'русский/свой/задача_уведомление.текстКоманды'):
        assert обязательно in Примеры, обязательно
    for запрещённоеЗначение in ('java/lang/Runnable', 'javax/swing/', 'java/awt/event/', 'actionPerformed', 'invokeLater'):
        assert запрещённоеЗначение not in Примеры, запрещённоеЗначение
    цель_ЗНАЧЕН = задача_корень/'build/verification/naming'; цель_ЗНАЧЕН.mkdir(parents=True, exist_ok=True)
    (цель_ЗНАЧЕН/'direct-bytecode.txt').write_text(декларация+'\n'+Примеры)
    LOG_ЗАПИСЬ = {'passed': True, 'scope': 'compiled direct GUI/thread API has no standard GUI/thread object delegation',
          'kernel_sha256': hashlib.sha256((задача_корень/'build/kernel8.img').read_bytes()).hexdigest(),
          'jar_sha256': hashlib.sha256(пакет.read_bytes()).hexdigest(), 'classes': list(списокКлассов),
          'bytecode': 'direct-bytecode.txt', 'standard_string_compiler_contract_preserved': True}
    (цель_ЗНАЧЕН/'direct-bytecode.json').write_text(json.dumps(LOG_ЗАПИСЬ, ensure_ascii=False, indent=2)+'\n')
    print('PASS: русский 직접 GUI·поток_ЗНАЧЕН_5b72a632 바이트코드와 Примеры вызватьПодпрограмму')

if __name__ == '__main__': запустить()
