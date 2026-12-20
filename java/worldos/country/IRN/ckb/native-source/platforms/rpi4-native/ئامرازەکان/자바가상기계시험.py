#!/usr/bin/env python3
"""OpenJDK와 자체 ARM64 커널에서 동일 class 파일을 실행하여 출력을 비교한다."""
import hashlib
import json
from pathlib import Path
import re
import subprocess
import tempfile
from جێبەجێکردن_فەرمان import 기준


def ڕادان():
    출력결과 = 기준 / 'build/verification/jvm'
    کلاس_گوزەر = 출력결과 / 'classes'; کلاس_گوزەر.mkdir(parents=True, exist_ok=True)
    자바꾸러미 = 기준 / 'dist/jkoros-native-korean.jar'
    원문목록 = sorted((기준 / '시험/جاڤا').rglob('*.java'))
    subprocess.check_call(['javac', '--release', '8', '-encoding', 'UTF-8', '-cp', str(자바꾸러미), '-d', str(کلاس_گوزەر)] + [str(رست_دەیتا) for رست_دەیتا in 원문목록])
    시험목록 = [('객체시험', ['بن_زمینه_نرخ', 'لق_نرخ', '계산가능']), ('예외시험', []), ('모음시험', []),
             ('가닥시험', ['ژمێرەر_نرخ', 'ئەرک_ئاکشن', 'ڕستە_نرخ']), ('한글시험', []), ('통신시험', []), ('한국어통신시험', []), ('한국어예외시험', []), ('한글소스', []), ('경계시험', []), ('ڕەوایی.꾸러미시험', []), ('진입호환시험', [])]
    ڕەواکردن_ڕاپۆرت = {'passed': False, 'linux_loaded': False, 'machine': 'raspi4b',
              'kernel_sha256': hashlib.sha256((기준 / 'build/kernel8.img').read_bytes()).hexdigest(),
              'korean_library_sha256': hashlib.sha256(자바꾸러미.read_bytes()).hexdigest(), 'tests': []}
    try:
        for ناو, 포함인수 in 시험목록:
            with tempfile.TemporaryDirectory(prefix='jkoros-reference-') as 임시경로:
                예상결과 = subprocess.check_output(['java', '-Xverify:all', '-cp', str(کلاس_گوزەر) + ':' + str(자바꾸러미), ناو], cwd=임시경로, timeout=15).decode('utf-8')
            명령인수 = ['python3', str(기준 / 'ئامرازەکان/جێبەجێکردن_فایل.py'), str(کلاس_گوزەر / (ناو.replace('.', '/') + '.class'))]
            if '.' in ناو: 명령인수 += ['--class-name', ناو]
            for 포함항목 in 포함인수: 명령인수 += ['--include', str(کلاس_گوزەر / (포함항목 + '.class'))]
            if ناو == '한글소스': 명령인수[2] = str(기준 / '시험/جاڤا/한글소스.java')
            완료량 = subprocess.run(명령인수, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, timeout=90)
            실제결과 = 완료량.stdout.decode('utf-8').replace('\r\n', '\n')
            (출력결과 / (ناو + '.log')).write_text(실제결과, encoding='utf-8')
            일치 = re.search(r"(?:^|\n)jkoros-native> java [^\n]+\n(.*?)\nexit 0\n|^java [^\n]+\n(.*?)\nexit 0\n", 실제결과, re.S)
            assert 완료량.returncode == 0 and 일치, (ناو, 실제결과)
            ئەنجام = next(رست_دەیتا for رست_دەیتا in 일치.groups() if رست_دەیتا is not None) + '\n'
            assert ئەنجام == 예상결과, (ناو, 예상결과, ئەنجام)
            ڕەواکردن_ڕاپۆرت['tests'].append({'name': ناو, 'passed': True, 'openjdk_output_equal': True})
            print('PASS:', ناو, flush=True)
        # 자체 JVM에 직접 연결한 한국어 ڕستە_نرخ/진입점은 OpenJDK용 래퍼가 아니다.
        완료량 = subprocess.run(['python3', str(기준/'ئامرازەکان/جێبەجێکردن_فایل.py'), str(کلاس_گوزەر/'한국어가닥시험.class')],
                            stdout=subprocess.PIPE, stderr=subprocess.STDOUT, timeout=90)
        ئەنجام = 완료량.stdout.decode('utf-8').replace('\r\n', '\n')
        (출력결과/'한국어가닥시험.log').write_text(ئەنجام)
        assert 완료량.returncode == 0 and '한국어 직접 ڕستە_نرخ 통과\n' in ئەنجام and '\nexit 0\n' in ئەنجام, ئەنجام
        ڕەواکردن_ڕاپۆرت['direct_korean_thread_and_entry'] = True
        print('PASS: 한국어 직접 ڕستە_نرخ·جێبەجێکردن_ئەرک·ڕادان تێنووسین_خاڵ', flush=True)
        유효함 = (کلاس_گوزەر / '객체시험.class').read_bytes()
        시험사례 = [('판거부', 유효함[:6] + b'\x00\x35' + 유효함[8:], 'supported class versions'),
                 ('잘린클래스', 유효함[:24], 'truncated class file')]
        ڕەواکردن_ڕاپۆرت['rejection_tests'] = []
        for ناو, بارگەى_كرێ_دەیتا, 알림문 in 시험사례:
            시험자료 = 출력결과 / (ناو + '.class'); 시험자료.write_bytes(بارگەى_كرێ_دەیتا)
            완료량 = subprocess.run(['python3', str(기준 / 'ئامرازەکان/جێبەجێکردن_فایل.py'), str(시험자료)], stdout=subprocess.PIPE, stderr=subprocess.STDOUT, timeout=90)
            دەق = 완료량.stdout.decode('utf-8').replace('\r\n', '\n')
            (출력결과 / (ناو + '.log')).write_text(دەق, encoding='utf-8')
            assert 완료량.returncode == 1 and 알림문 in دەق and 'exit 1\n' in دەق, (ناو, دەق)
            ڕەواکردن_ڕاپۆرت['rejection_tests'].append({'name': ناو, 'passed': True})
            print('PASS (rejected):', ناو, flush=True)
        ڕەواکردن_ڕاپۆرت['passed'] = True
    finally:
        (출력결과 / 'report.json').write_text(json.dumps(ڕەواکردن_ڕاپۆرت, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')


if __name__ == '__main__':
    ڕادان()
