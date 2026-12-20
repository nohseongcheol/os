#!/usr/bin/env python3
"""OpenJDK와 자체 ARM64 커널에서 동일 class 파일을 실행하여 출력을 비교한다."""
import hashlib
import json
from pathlib import Path
import re
import subprocess
import tempfile
from ýerine_ýetir_buýruk import 기준


def Bitir():
    출력결과 = 기준 / 'build/verification/jvm'
    klas_ýol = 출력결과 / 'classes'; klas_ýol.mkdir(parents=True, exist_ok=True)
    자바꾸러미 = 기준 / 'dist/jkoros-native-korean.jar'
    원문목록 = sorted((기준 / '시험/Java').rglob('*.java'))
    subprocess.check_call(['javac', '--release', '8', '-encoding', 'UTF-8', '-cp', str(자바꾸러미), '-d', str(klas_ýol)] + [str(setir_maglumat) for setir_maglumat in 원문목록])
    시험목록 = [('객체시험', ['Fon_baha', 'şahalanma_baha', '계산가능']), ('예외시험', []), ('모음시험', []),
             ('가닥시험', ['sanaýjy_baha', 'tabşyryk_iş', 'akym_baha']), ('한글시험', []), ('통신시험', []), ('한국어통신시험', []), ('한국어예외시험', []), ('한글소스', []), ('경계시험', []), ('tassykla.꾸러미시험', []), ('진입호환시험', [])]
    barlag_hasabat = {'passed': False, 'linux_loaded': False, 'machine': 'raspi4b',
              'kernel_sha256': hashlib.sha256((기준 / 'build/kernel8.img').read_bytes()).hexdigest(),
              'korean_library_sha256': hashlib.sha256(자바꾸러미.read_bytes()).hexdigest(), 'tests': []}
    try:
        for Ad, 포함인수 in 시험목록:
            with tempfile.TemporaryDirectory(prefix='jkoros-reference-') as 임시경로:
                예상결과 = subprocess.check_output(['java', '-Xverify:all', '-cp', str(klas_ýol) + ':' + str(자바꾸러미), Ad], cwd=임시경로, timeout=15).decode('utf-8')
            명령인수 = ['python3', str(기준 / 'Gurallar/ýerine_ýetir_faýl.py'), str(klas_ýol / (Ad.replace('.', '/') + '.class'))]
            if '.' in Ad: 명령인수 += ['--class-name', Ad]
            for 포함항목 in 포함인수: 명령인수 += ['--include', str(klas_ýol / (포함항목 + '.class'))]
            if Ad == '한글소스': 명령인수[2] = str(기준 / '시험/Java/한글소스.java')
            완료량 = subprocess.run(명령인수, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, timeout=90)
            실제결과 = 완료량.stdout.decode('utf-8').replace('\r\n', '\n')
            (출력결과 / (Ad + '.log')).write_text(실제결과, encoding='utf-8')
            일치 = re.search(r"(?:^|\n)jkoros-native> java [^\n]+\n(.*?)\nexit 0\n|^java [^\n]+\n(.*?)\nexit 0\n", 실제결과, re.S)
            assert 완료량.returncode == 0 and 일치, (Ad, 실제결과)
            netije = next(setir_maglumat for setir_maglumat in 일치.groups() if setir_maglumat is not None) + '\n'
            assert netije == 예상결과, (Ad, 예상결과, netije)
            barlag_hasabat['tests'].append({'name': Ad, 'passed': True, 'openjdk_output_equal': True})
            print('PASS:', Ad, flush=True)
        # 자체 JVM에 직접 연결한 한국어 akym_baha/진입점은 OpenJDK용 래퍼가 아니다.
        완료량 = subprocess.run(['python3', str(기준/'Gurallar/ýerine_ýetir_faýl.py'), str(klas_ýol/'한국어가닥시험.class')],
                            stdout=subprocess.PIPE, stderr=subprocess.STDOUT, timeout=90)
        netije = 완료량.stdout.decode('utf-8').replace('\r\n', '\n')
        (출력결과/'한국어가닥시험.log').write_text(netije)
        assert 완료량.returncode == 0 and '한국어 직접 akym_baha 통과\n' in netije and '\nexit 0\n' in netije, netije
        barlag_hasabat['direct_korean_thread_and_entry'] = True
        print('PASS: 한국어 직접 akym_baha·ýerine_ýetir_tabşyryk·Bitir girizmeklik_utuk', flush=True)
        유효함 = (klas_ýol / '객체시험.class').read_bytes()
        시험사례 = [('판거부', 유효함[:6] + b'\x00\x35' + 유효함[8:], 'supported class versions'),
                 ('잘린클래스', 유효함[:24], 'truncated class file')]
        barlag_hasabat['rejection_tests'] = []
        for Ad, ýük_gutujygy_maglumat, 알림문 in 시험사례:
            시험자료 = 출력결과 / (Ad + '.class'); 시험자료.write_bytes(ýük_gutujygy_maglumat)
            완료량 = subprocess.run(['python3', str(기준 / 'Gurallar/ýerine_ýetir_faýl.py'), str(시험자료)], stdout=subprocess.PIPE, stderr=subprocess.STDOUT, timeout=90)
            Metin = 완료량.stdout.decode('utf-8').replace('\r\n', '\n')
            (출력결과 / (Ad + '.log')).write_text(Metin, encoding='utf-8')
            assert 완료량.returncode == 1 and 알림문 in Metin and 'exit 1\n' in Metin, (Ad, Metin)
            barlag_hasabat['rejection_tests'].append({'name': Ad, 'passed': True})
            print('PASS (rejected):', Ad, flush=True)
        barlag_hasabat['passed'] = True
    finally:
        (출력결과 / 'report.json').write_text(json.dumps(barlag_hasabat, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')


if __name__ == '__main__':
    Bitir()
