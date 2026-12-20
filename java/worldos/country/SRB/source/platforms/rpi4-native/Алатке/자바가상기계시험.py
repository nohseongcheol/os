#!/usr/bin/env python3
"""OpenJDK와 자체 ARM64 커널에서 동일 class 파일을 실행하여 출력을 비교한다."""
import hashlib
import json
from pathlib import Path
import re
import subprocess
import tempfile
from Изврши_команда import пројектовати_корен


def Покрени():
    출력결과 = пројектовати_корен / 'build/verification/jvm'
    класа_пут = 출력결과 / 'classes'; класа_пут.mkdir(parents=True, exist_ok=True)
    자바꾸러미 = пројектовати_корен / 'dist/jkoros-native-korean.jar'
    원문목록 = sorted((пројектовати_корен / '시험/Јава').rglob('*.java'))
    subprocess.check_call(['javac', '--release', '8', '-encoding', 'UTF-8', '-cp', str(자바꾸러미), '-d', str(класа_пут)] + [str(ниска_подаци) for ниска_подаци in 원문목록])
    시험목록 = [('객체시험', ['постер_вриједност', 'грана_вриједност', '계산가능']), ('예외시험', []), ('모음시험', []),
             ('가닥시험', ['бројач_вриједност', 'задатак_радња', 'нит_вриједност']), ('한글시험', []), ('통신시험', []), ('한국어통신시험', []), ('한국어예외시험', []), ('한글소스', []), ('경계시험', []), ('потврдити_5fb2b747.꾸러미시험', []), ('진입호환시험', [])]
    провјера_извештај = {'passed': False, 'linux_loaded': False, 'machine': 'raspi4b',
              'kernel_sha256': hashlib.sha256((пројектовати_корен / 'build/kernel8.img').read_bytes()).hexdigest(),
              'korean_library_sha256': hashlib.sha256(자바꾸러미.read_bytes()).hexdigest(), 'tests': []}
    try:
        for Назив, 포함인수 in 시험목록:
            with tempfile.TemporaryDirectory(prefix='jkoros-reference-') as 임시경로:
                예상결과 = subprocess.check_output(['java', '-Xverify:all', '-cp', str(класа_пут) + ':' + str(자바꾸러미), Назив], cwd=임시경로, timeout=15).decode('utf-8')
            명령인수 = ['python3', str(пројектовати_корен / 'Алатке/Изврши_фајл.py'), str(класа_пут / (Назив.replace('.', '/') + '.class'))]
            if '.' in Назив: 명령인수 += ['--class-name', Назив]
            for 포함항목 in 포함인수: 명령인수 += ['--include', str(класа_пут / (포함항목 + '.class'))]
            if Назив == '한글소스': 명령인수[2] = str(пројектовати_корен / '시험/Јава/한글소스.java')
            Довршено_износ = subprocess.run(명령인수, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, timeout=90)
            стваран_мера = Довршено_износ.stdout.decode('utf-8').replace('\r\n', '\n')
            (출력결과 / (Назив + '.log')).write_text(стваран_мера, encoding='utf-8')
            일치 = re.search(r"(?:^|\n)jkoros-native> java [^\n]+\n(.*?)\nexit 0\n|^java [^\n]+\n(.*?)\nexit 0\n", стваран_мера, re.S)
            assert Довршено_износ.returncode == 0 and 일치, (Назив, стваран_мера)
            ИСХОД = next(ниска_подаци for ниска_подаци in 일치.groups() if ниска_подаци is not None) + '\n'
            assert ИСХОД == 예상결과, (Назив, 예상결과, ИСХОД)
            провјера_извештај['tests'].append({'name': Назив, 'passed': True, 'openjdk_output_equal': True})
            print('PASS:', Назив, flush=True)
        # 자체 JVM에 직접 연결한 한국어 нит_вриједност/진입점은 OpenJDK용 래퍼가 아니다.
        Довршено_износ = subprocess.run(['python3', str(пројектовати_корен/'Алатке/Изврши_фајл.py'), str(класа_пут/'한국어가닥시험.class')],
                            stdout=subprocess.PIPE, stderr=subprocess.STDOUT, timeout=90)
        ИСХОД = Довршено_износ.stdout.decode('utf-8').replace('\r\n', '\n')
        (출력결과/'한국어가닥시험.log').write_text(ИСХОД)
        assert Довршено_износ.returncode == 0 and '한국어 직접 нит_вриједност пребацити_вриједност\n' in ИСХОД and '\nexit 0\n' in ИСХОД, ИСХОД
        провјера_извештај['direct_korean_thread_and_entry'] = True
        print('PASS: 한국어 직접 нит_вриједност·Изврши·Покрени унос_поен', flush=True)
        유효함 = (класа_пут / '객체시험.class').read_bytes()
        시험사례 = [('판거부', 유효함[:6] + b'\x00\x35' + 유효함[8:], 'supported class versions'),
                 ('잘린클래스', 유효함[:24], 'truncated class file')]
        провјера_извештај['rejection_tests'] = []
        for Назив, корисни_подаци_подаци, 알림문 in 시험사례:
            시험자료 = 출력결과 / (Назив + '.class'); 시험자료.write_bytes(корисни_подаци_подаци)
            Довршено_износ = subprocess.run(['python3', str(пројектовати_корен / 'Алатке/Изврши_фајл.py'), str(시험자료)], stdout=subprocess.PIPE, stderr=subprocess.STDOUT, timeout=90)
            Текст = Довршено_износ.stdout.decode('utf-8').replace('\r\n', '\n')
            (출력결과 / (Назив + '.log')).write_text(Текст, encoding='utf-8')
            assert Довршено_износ.returncode == 1 and 알림문 in Текст and 'exit 1\n' in Текст, (Назив, Текст)
            провјера_извештај['rejection_tests'].append({'name': Назив, 'passed': True})
            print('PASS (rejected):', Назив, flush=True)
        провјера_извештај['passed'] = True
    finally:
        (출력결과 / 'report.json').write_text(json.dumps(провјера_извештај, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')


if __name__ == '__main__':
    Покрени()
