#!/usr/bin/env python3
"""OpenJDK와 Eigen ARM64 커널에서 동일 class 파일을 실행하여 출력을 비교한다."""
import hashlib
import json
from pathlib import Path
import re
import subprocess
import tempfile
from Uitvoeren_opdracht import Taken_wortel


def starten():
    uitvoer = Taken_wortel / 'build/verification/jvm'
    les_pad = uitvoer / 'classes'; les_pad.mkdir(parents=True, exist_ok=True)
    JavaBundel = Taken_wortel / 'dist/jkoros-native-korean.jar'
    bronbestanden = sorted((Taken_wortel / 'tests/Javataal').rglob('*.java'))
    subprocess.check_call(['javac', '--release', '8', '-encoding', 'UTF-8', '-cp', str(JavaBundel), '-d', str(les_pad)] + [str(tekenreeks_gegevens) for tekenreeks_gegevens in bronbestanden])
    test_Lijst = [('testObjecten', ['Achtergrond_WAARDE', 'branch_WAARDE', 'kanBerekenen']), ('testUitzonderingen', []), ('incasso_test', []),
             ('testUitvoeringsdraden', ['teller_WAARDE', 'taak_Actie', 'thread_WAARDE']), ('testHangul', []), ('test_Netwerken', []), ('testKoreaansNetwerk', []), ('testKoreaanseUitzonderingen', []), ('HangulBron', []), ('testGrensgevallen', []), ('valideren.test_bundel', []), ('invoer_compatibiliteit_test', [])]
    validatie_Rapport = {'passed': False, 'linux_loaded': False, 'machine': 'raspi4b',
              'kernel_sha256': hashlib.sha256((Taken_wortel / 'build/kernel8.img').read_bytes()).hexdigest(),
              'korean_library_sha256': hashlib.sha256(JavaBundel.read_bytes()).hexdigest(), 'tests': []}
    try:
        for Naam, bevatElement in test_Lijst:
            with tempfile.TemporaryDirectory(prefix='jkoros-reference-') as tijdelijkPad:
                verwacht = subprocess.check_output(['java', '-Xverify:all', '-cp', str(les_pad) + ':' + str(JavaBundel), Naam], cwd=tijdelijkPad, timeout=15).decode('utf-8')
            opdrachtargumenten = ['python3', str(Taken_wortel / 'hulpmiddelen/Uitvoeren_Bestand.py'), str(les_pad / (Naam.replace('.', '/') + '.class'))]
            if '.' in Naam: opdrachtargumenten += ['--class-name', Naam]
            for bevatten in bevatElement: opdrachtargumenten += ['--include', str(les_pad / (bevatten + '.class'))]
            if Naam == 'HangulBron': opdrachtargumenten[2] = str(Taken_wortel / 'tests/Javataal/HangulBron.java')
            Voltooid_aantal = subprocess.run(opdrachtargumenten, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, timeout=90)
            werkelijk_HR = Voltooid_aantal.stdout.decode('utf-8').replace('\r\n', '\n')
            (uitvoer / (Naam + '.log')).write_text(werkelijk_HR, encoding='utf-8')
            isGelijk = re.search(r"(?:^|\n)jkoros-native> java [^\n]+\n(.*?)\nexit 0\n|^java [^\n]+\n(.*?)\nexit 0\n", werkelijk_HR, re.S)
            assert Voltooid_aantal.returncode == 0 and isGelijk, (Naam, werkelijk_HR)
            resultaat = next(tekenreeks_gegevens for tekenreeks_gegevens in isGelijk.groups() if tekenreeks_gegevens is not None) + '\n'
            assert resultaat == verwacht, (Naam, verwacht, resultaat)
            validatie_Rapport['tests'].append({'name': Naam, 'passed': True, 'openjdk_output_equal': True})
            print('PASS:', Naam, flush=True)
        # Eigen JVM에 직접 연결한 Nederlands thread_WAARDE/진입점은 OpenJDK용 래퍼가 아니다.
        Voltooid_aantal = subprocess.run(['python3', str(Taken_wortel/'hulpmiddelen/Uitvoeren_Bestand.py'), str(les_pad/'testKoreaanseUitvoeringsdraden.class')],
                            stdout=subprocess.PIPE, stderr=subprocess.STDOUT, timeout=90)
        resultaat = Voltooid_aantal.stdout.decode('utf-8').replace('\r\n', '\n')
        (uitvoer/'testKoreaanseUitvoeringsdraden.log').write_text(resultaat)
        assert Voltooid_aantal.returncode == 0 and 'Nederlands 직접 thread_WAARDE doorgeven_WAARDE\n' in resultaat and '\nexit 0\n' in resultaat, resultaat
        validatie_Rapport['direct_korean_thread_and_entry'] = True
        print('PASS: Nederlands 직접 thread_WAARDE·Uitvoeren·starten beginpunt', flush=True)
        geldig = (les_pad / 'testObjecten.class').read_bytes()
        test_case = [('판거부', geldig[:6] + b'\x00\x35' + geldig[8:], 'supported class versions'),
                 ('잘린클래스', geldig[:24], 'truncated class file')]
        validatie_Rapport['rejection_tests'] = []
        for Naam, payload_gegevens, kennisgeving_sms in test_case:
            test_gegevens = uitvoer / (Naam + '.class'); test_gegevens.write_bytes(payload_gegevens)
            Voltooid_aantal = subprocess.run(['python3', str(Taken_wortel / 'hulpmiddelen/Uitvoeren_Bestand.py'), str(test_gegevens)], stdout=subprocess.PIPE, stderr=subprocess.STDOUT, timeout=90)
            tekst = Voltooid_aantal.stdout.decode('utf-8').replace('\r\n', '\n')
            (uitvoer / (Naam + '.log')).write_text(tekst, encoding='utf-8')
            assert Voltooid_aantal.returncode == 1 and kennisgeving_sms in tekst and 'exit 1\n' in tekst, (Naam, tekst)
            validatie_Rapport['rejection_tests'].append({'name': Naam, 'passed': True})
            print('PASS (rejected):', Naam, flush=True)
        validatie_Rapport['passed'] = True
    finally:
        (uitvoer / 'report.json').write_text(json.dumps(validatie_Rapport, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')


if __name__ == '__main__':
    starten()
