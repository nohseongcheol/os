#!/usr/bin/env python3
"""OpenJDK와 자체 ARM64 커널에서 동일 class 파일을 실행하여 출력을 비교한다."""
import hashlib
import json
from pathlib import Path
import re
import subprocess
import tempfile
from 실행 import 기준


def Executar_2():
    출력결과 = 기준 / 'build/verification/jvm'
    Camin_de_classa = 출력결과 / 'classes'; Camin_de_classa.mkdir(parents=True, exist_ok=True)
    자바꾸러미 = 기준 / 'dist/jkoros-native-korean.jar'
    원문목록 = sorted((기준 / '시험/Java').rglob('*.java'))
    subprocess.check_call(['javac', '--release', '8', '-encoding', 'UTF-8', '-cp', str(자바꾸러미), '-d', str(Camin_de_classa)] + [str(문자열값) for 문자열값 in 원문목록])
    시험목록 = [('객체시험', ['바탕', '가지', '계산가능']), ('예외시험', []), ('모음시험', []),
             ('가닥시험', ['셈통', '할일', '가닥']), ('한글시험', []), ('통신시험', []), ('한국어통신시험', []), ('한국어예외시험', []), ('한글소스', []), ('경계시험', []), ('검증.꾸러미시험', []), ('진입호환시험', [])]
    검증기록 = {'passed': False, 'linux_loaded': False, 'machine': 'raspi4b',
              'kernel_sha256': hashlib.sha256((기준 / 'build/kernel8.img').read_bytes()).hexdigest(),
              'korean_library_sha256': hashlib.sha256(자바꾸러미.read_bytes()).hexdigest(), 'tests': []}
    try:
        for Nom, 포함인수 in 시험목록:
            with tempfile.TemporaryDirectory(prefix='jkoros-reference-') as 임시경로:
                예상결과 = subprocess.check_output(['java', '-Xverify:all', '-cp', str(Camin_de_classa) + ':' + str(자바꾸러미), Nom], cwd=임시경로, timeout=15).decode('utf-8')
            명령인수 = ['python3', str(기준 / 'Aisinas/파일실행.py'), str(Camin_de_classa / (Nom.replace('.', '/') + '.class'))]
            if '.' in Nom: 명령인수 += ['--class-name', Nom]
            for 포함항목 in 포함인수: 명령인수 += ['--include', str(Camin_de_classa / (포함항목 + '.class'))]
            if Nom == '한글소스': 명령인수[2] = str(기준 / '시험/Java/한글소스.java')
            완료량 = subprocess.run(명령인수, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, timeout=90)
            실제결과 = 완료량.stdout.decode('utf-8').replace('\r\n', '\n')
            (출력결과 / (Nom + '.log')).write_text(실제결과, encoding='utf-8')
            일치 = re.search(r"(?:^|\n)jkoros-native> java [^\n]+\n(.*?)\nexit 0\n|^java [^\n]+\n(.*?)\nexit 0\n", 실제결과, re.S)
            assert 완료량.returncode == 0 and 일치, (Nom, 실제결과)
            resultat = next(문자열값 for 문자열값 in 일치.groups() if 문자열값 is not None) + '\n'
            assert resultat == 예상결과, (Nom, 예상결과, resultat)
            검증기록['tests'].append({'name': Nom, 'passed': True, 'openjdk_output_equal': True})
            print('PASS:', Nom, flush=True)
        # 자체 JVM에 직접 연결한 한국어 가닥/진입점은 OpenJDK용 래퍼가 아니다.
        완료량 = subprocess.run(['python3', str(기준/'Aisinas/파일실행.py'), str(Camin_de_classa/'한국어가닥시험.class')],
                            stdout=subprocess.PIPE, stderr=subprocess.STDOUT, timeout=90)
        resultat = 완료량.stdout.decode('utf-8').replace('\r\n', '\n')
        (출력결과/'한국어가닥시험.log').write_text(resultat)
        assert 완료량.returncode == 0 and '한국어 직접 가닥 통과\n' in resultat and '\nexit 0\n' in resultat, resultat
        검증기록['direct_korean_thread_and_entry'] = True
        print('PASS: 한국어 직접 가닥·Executar·Executar_2 진입점', flush=True)
        유효함 = (Camin_de_classa / '객체시험.class').read_bytes()
        시험사례 = [('판거부', 유효함[:6] + b'\x00\x35' + 유효함[8:], 'supported class versions'),
                 ('잘린클래스', 유효함[:24], 'truncated class file')]
        검증기록['rejection_tests'] = []
        for Nom, 내용자료, 알림문 in 시험사례:
            시험자료 = 출력결과 / (Nom + '.class'); 시험자료.write_bytes(내용자료)
            완료량 = subprocess.run(['python3', str(기준 / 'Aisinas/파일실행.py'), str(시험자료)], stdout=subprocess.PIPE, stderr=subprocess.STDOUT, timeout=90)
            Tèxte = 완료량.stdout.decode('utf-8').replace('\r\n', '\n')
            (출력결과 / (Nom + '.log')).write_text(Tèxte, encoding='utf-8')
            assert 완료량.returncode == 1 and 알림문 in Tèxte and 'exit 1\n' in Tèxte, (Nom, Tèxte)
            검증기록['rejection_tests'].append({'name': Nom, 'passed': True})
            print('PASS (rejected):', Nom, flush=True)
        검증기록['passed'] = True
    finally:
        (출력결과 / 'report.json').write_text(json.dumps(검증기록, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')


if __name__ == '__main__':
    Executar_2()
