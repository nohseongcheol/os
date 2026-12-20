#!/usr/bin/env python3
"""OpenJDK와 자체 ARM64 커널에서 동일 class 파일을 실행하여 출력을 비교한다."""
import hashlib
import json
from pathlib import Path
import re
import subprocess
import tempfile
from gukora_ibwiriza import 기준


def ihuriro():
    출력결과 = 기준 / 'build/verification/jvm'
    icyiciro_inzira = 출력결과 / 'classes'; icyiciro_inzira.mkdir(parents=True, exist_ok=True)
    자바꾸러미 = 기준 / 'dist/jkoros-native-korean.jar'
    원문목록 = sorted((기준 / '시험/Java').rglob('*.java'))
    subprocess.check_call(['javac', '--release', '8', '-encoding', 'UTF-8', '-cp', str(자바꾸러미), '-d', str(icyiciro_inzira)] + [str(igicenteruro_amakurushingiro) for igicenteruro_amakurushingiro in 원문목록])
    시험목록 = [('객체시험', ['Imbuganyuma_agaciro', 'ishami_agaciro', '계산가능']), ('예외시험', []), ('모음시험', []),
             ('가닥시험', ['mubazi_agaciro', 'umukoro_igikorwa', 'mugenaporogaramu_agaciro']), ('한글시험', []), ('통신시험', []), ('한국어통신시험', []), ('한국어예외시험', []), ('한글소스', []), ('경계시험', []), ('kwemeza.꾸러미시험', []), ('진입호환시험', [])]
    iyemeza_raporo = {'passed': False, 'linux_loaded': False, 'machine': 'raspi4b',
              'kernel_sha256': hashlib.sha256((기준 / 'build/kernel8.img').read_bytes()).hexdigest(),
              'korean_library_sha256': hashlib.sha256(자바꾸러미.read_bytes()).hexdigest(), 'tests': []}
    try:
        for Izina, 포함인수 in 시험목록:
            with tempfile.TemporaryDirectory(prefix='jkoros-reference-') as 임시경로:
                예상결과 = subprocess.check_output(['java', '-Xverify:all', '-cp', str(icyiciro_inzira) + ':' + str(자바꾸러미), Izina], cwd=임시경로, timeout=15).decode('utf-8')
            명령인수 = ['python3', str(기준 / 'Ibikoresho/gukora_dosiye.py'), str(icyiciro_inzira / (Izina.replace('.', '/') + '.class'))]
            if '.' in Izina: 명령인수 += ['--class-name', Izina]
            for 포함항목 in 포함인수: 명령인수 += ['--include', str(icyiciro_inzira / (포함항목 + '.class'))]
            if Izina == '한글소스': 명령인수[2] = str(기준 / '시험/Java/한글소스.java')
            완료량 = subprocess.run(명령인수, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, timeout=90)
            실제결과 = 완료량.stdout.decode('utf-8').replace('\r\n', '\n')
            (출력결과 / (Izina + '.log')).write_text(실제결과, encoding='utf-8')
            일치 = re.search(r"(?:^|\n)jkoros-native> java [^\n]+\n(.*?)\nexit 0\n|^java [^\n]+\n(.*?)\nexit 0\n", 실제결과, re.S)
            assert 완료량.returncode == 0 and 일치, (Izina, 실제결과)
            Igisubizo = next(igicenteruro_amakurushingiro for igicenteruro_amakurushingiro in 일치.groups() if igicenteruro_amakurushingiro is not None) + '\n'
            assert Igisubizo == 예상결과, (Izina, 예상결과, Igisubizo)
            iyemeza_raporo['tests'].append({'name': Izina, 'passed': True, 'openjdk_output_equal': True})
            print('PASS:', Izina, flush=True)
        # 자체 JVM에 직접 연결한 Ikinyarwanda mugenaporogaramu_agaciro/진입점은 OpenJDK용 래퍼가 아니다.
        완료량 = subprocess.run(['python3', str(기준/'Ibikoresho/gukora_dosiye.py'), str(icyiciro_inzira/'한국어가닥시험.class')],
                            stdout=subprocess.PIPE, stderr=subprocess.STDOUT, timeout=90)
        Igisubizo = 완료량.stdout.decode('utf-8').replace('\r\n', '\n')
        (출력결과/'한국어가닥시험.log').write_text(Igisubizo)
        assert 완료량.returncode == 0 and 'Ikinyarwanda 직접 mugenaporogaramu_agaciro 통과\n' in Igisubizo and '\nexit 0\n' in Igisubizo, Igisubizo
        iyemeza_raporo['direct_korean_thread_and_entry'] = True
        print('PASS: Ikinyarwanda 직접 mugenaporogaramu_agaciro·gukora_umukoro·ihuriro icyinjizwa_inota', flush=True)
        유효함 = (icyiciro_inzira / '객체시험.class').read_bytes()
        시험사례 = [('판거부', 유효함[:6] + b'\x00\x35' + 유효함[8:], 'supported class versions'),
                 ('잘린클래스', 유효함[:24], 'truncated class file')]
        iyemeza_raporo['rejection_tests'] = []
        for Izina, ibitwarwa_amakurushingiro, 알림문 in 시험사례:
            시험자료 = 출력결과 / (Izina + '.class'); 시험자료.write_bytes(ibitwarwa_amakurushingiro)
            완료량 = subprocess.run(['python3', str(기준 / 'Ibikoresho/gukora_dosiye.py'), str(시험자료)], stdout=subprocess.PIPE, stderr=subprocess.STDOUT, timeout=90)
            Umwandiko = 완료량.stdout.decode('utf-8').replace('\r\n', '\n')
            (출력결과 / (Izina + '.log')).write_text(Umwandiko, encoding='utf-8')
            assert 완료량.returncode == 1 and 알림문 in Umwandiko and 'exit 1\n' in Umwandiko, (Izina, Umwandiko)
            iyemeza_raporo['rejection_tests'].append({'name': Izina, 'passed': True})
            print('PASS (rejected):', Izina, flush=True)
        iyemeza_raporo['passed'] = True
    finally:
        (출력결과 / 'report.json').write_text(json.dumps(iyemeza_raporo, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')


if __name__ == '__main__':
    ihuriro()
