#!/usr/bin/env python3
"""OpenJDK와 свой ARM64 커널에서 동일 class 파일을 실행하여 출력을 비교한다."""
import hashlib
import json
from pathlib import Path
import re
import subprocess
import tempfile
from ВыполнитьСистемнуюКоманду import задача_корень


def запустить():
    выход = задача_корень / 'build/verification/jvm'
    Класс_путь = выход / 'classes'; Класс_путь.mkdir(parents=True, exist_ok=True)
    пакетJava = задача_корень / 'dist/jkoros-native-korean.jar'
    исходныеТексты = sorted((задача_корень / 'испытания/Java').rglob('*.java'))
    subprocess.check_call(['javac', '--release', '8', '-encoding', 'UTF-8', '-cp', str(пакетJava), '-d', str(Класс_путь)] + [str(строка_данные) for строка_данные in исходныеТексты])
    список_тестов = [('проверитьОбъекты', ['фон_ЗНАЧЕН', 'ветвь_ЗНАЧЕН', 'можноВычислить']), ('проверитьИсключения', []), ('сбор_тест', []),
             ('проверитьПотоки', ['счетчик_ЗНАЧЕН', 'дело_задача', 'поток_ЗНАЧЕН_5b72a632']), ('проверитьХангыль', []), ('тест_Сеть', []), ('ПроверкаСвязиНаКорейском', []), ('ПроверкаИсключенийНаКорейском', []), ('ИсходникНаХангыле', []), ('проверитьГраницы', []), ('проверить.тест_пакет', []), ('ввод_совместимость_тест', [])]
    проверка_Отчет = {'passed': False, 'linux_loaded': False, 'machine': 'raspi4b',
              'kernel_sha256': hashlib.sha256((задача_корень / 'build/kernel8.img').read_bytes()).hexdigest(),
              'korean_library_sha256': hashlib.sha256(пакетJava.read_bytes()).hexdigest(), 'tests': []}
    try:
        for Название, включаемыеЗаголовки in список_тестов:
            with tempfile.TemporaryDirectory(prefix='jkoros-reference-') as временныйПуть:
                ожидаемыйРезультат = subprocess.check_output(['java', '-Xverify:all', '-cp', str(Класс_путь) + ':' + str(пакетJava), Название], cwd=временныйПуть, timeout=15).decode('utf-8')
            аргументыКоманды = ['python3', str(задача_корень / 'инструменты/Выполнить_файл.py'), str(Класс_путь / (Название.replace('.', '/') + '.class'))]
            if '.' in Название: аргументыКоманды += ['--class-name', Название]
            for включать in включаемыеЗаголовки: аргументыКоманды += ['--include', str(Класс_путь / (включать + '.class'))]
            if Название == 'ИсходникНаХангыле': аргументыКоманды[2] = str(задача_корень / 'испытания/Java/ИсходникНаХангыле.java')
            завершено_объем = subprocess.run(аргументыКоманды, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, timeout=90)
            фактический_KR = завершено_объем.stdout.decode('utf-8').replace('\r\n', '\n')
            (выход / (Название + '.log')).write_text(фактический_KR, encoding='utf-8')
            равно = re.search(r"(?:^|\n)jkoros-native> java [^\n]+\n(.*?)\nexit 0\n|^java [^\n]+\n(.*?)\nexit 0\n", фактический_KR, re.S)
            assert завершено_объем.returncode == 0 and равно, (Название, фактический_KR)
            результат = next(строка_данные for строка_данные in равно.groups() if строка_данные is not None) + '\n'
            assert результат == ожидаемыйРезультат, (Название, ожидаемыйРезультат, результат)
            проверка_Отчет['tests'].append({'name': Название, 'passed': True, 'openjdk_output_equal': True})
            print('PASS:', Название, flush=True)
        # свой JVM에 직접 연결한 русский поток_ЗНАЧЕН_5b72a632/진입점은 OpenJDK용 래퍼가 아니다.
        завершено_объем = subprocess.run(['python3', str(задача_корень/'инструменты/Выполнить_файл.py'), str(Класс_путь/'ПроверкаПотоковНаКорейском.class')],
                            stdout=subprocess.PIPE, stderr=subprocess.STDOUT, timeout=90)
        результат = завершено_объем.stdout.decode('utf-8').replace('\r\n', '\n')
        (выход/'ПроверкаПотоковНаКорейском.log').write_text(результат)
        assert завершено_объем.returncode == 0 and 'русский 직접 поток_ЗНАЧЕН_5b72a632 передать_ЗНАЧЕН\n' in результат and '\nexit 0\n' in результат, результат
        проверка_Отчет['direct_korean_thread_and_entry'] = True
        print('PASS: русский 직접 поток_ЗНАЧЕН_5b72a632·Выполнить·запустить точка_входа', flush=True)
        допустимый = (Класс_путь / 'проверитьОбъекты.class').read_bytes()
        тестовый_случай = [('판거부', допустимый[:6] + b'\x00\x35' + допустимый[8:], 'supported class versions'),
                 ('잘린클래스', допустимый[:24], 'truncated class file')]
        проверка_Отчет['rejection_tests'] = []
        for Название, полезные_данные_данные, уведомление_SMS in тестовый_случай:
            тест_данные = выход / (Название + '.class'); тест_данные.write_bytes(полезные_данные_данные)
            завершено_объем = subprocess.run(['python3', str(задача_корень / 'инструменты/Выполнить_файл.py'), str(тест_данные)], stdout=subprocess.PIPE, stderr=subprocess.STDOUT, timeout=90)
            текст = завершено_объем.stdout.decode('utf-8').replace('\r\n', '\n')
            (выход / (Название + '.log')).write_text(текст, encoding='utf-8')
            assert завершено_объем.returncode == 1 and уведомление_SMS in текст and 'exit 1\n' in текст, (Название, текст)
            проверка_Отчет['rejection_tests'].append({'name': Название, 'passed': True})
            print('PASS (rejected):', Название, flush=True)
        проверка_Отчет['passed'] = True
    finally:
        (выход / 'report.json').write_text(json.dumps(проверка_Отчет, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')


if __name__ == '__main__':
    запустить()
