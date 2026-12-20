#!/usr/bin/env python3
"""OpenJDK와 Öz ARM64 커널에서 동일 class 파일을 실행하여 출력을 비교한다."""
import hashlib
import json
from pathlib import Path
import re
import subprocess
import tempfile
from yürütmek_komut import işlem_kök


def çalıştır():
    çıktı = işlem_kök / 'build/verification/jvm'
    Sınıf_yol = çıktı / 'classes'; Sınıf_yol.mkdir(parents=True, exist_ok=True)
    javaPaketi = işlem_kök / 'dist/jkoros-native-korean.jar'
    kaynaklar = sorted((işlem_kök / 'sınamalar/Java').rglob('*.java'))
    subprocess.check_call(['javac', '--release', '8', '-encoding', 'UTF-8', '-cp', str(javaPaketi), '-d', str(Sınıf_yol)] + [str(dize_veri) for dize_veri in kaynaklar])
    test_listesi = [('nesneleriSına', ['Arka_Plan_değer', 'dal_değer', 'hesaplanabilirMi']), ('istisnalarıSına', []), ('tahsilat_test', []),
             ('işParçacıklarınıSına', ['sayaç_değer', 'Görev_Eylem', 'yazışma_değer']), ('hangılıSına', []), ('test_Ağ', []), ('koreceAğİşlemleriniSına', []), ('koreceİstisnalarıSına', []), ('hangılKaynağı', []), ('sınırlarıSına', []), ('doğrulamak_5fb2b747.test_paket_iş', []), ('girdi_uyumluluk_test', [])]
    doğrulama_Rapor = {'passed': False, 'linux_loaded': False, 'machine': 'raspi4b',
              'kernel_sha256': hashlib.sha256((işlem_kök / 'build/kernel8.img').read_bytes()).hexdigest(),
              'korean_library_sha256': hashlib.sha256(javaPaketi.read_bytes()).hexdigest(), 'tests': []}
    try:
        for İsim, içerirMi in test_listesi:
            with tempfile.TemporaryDirectory(prefix='jkoros-reference-') as geçiciYol:
                beklenen = subprocess.check_output(['java', '-Xverify:all', '-cp', str(Sınıf_yol) + ':' + str(javaPaketi), İsim], cwd=geçiciYol, timeout=15).decode('utf-8')
            komutArgümanları = ['python3', str(işlem_kök / 'araçlar/yürütmek_Dosya.py'), str(Sınıf_yol / (İsim.replace('.', '/') + '.class'))]
            if '.' in İsim: komutArgümanları += ['--class-name', İsim]
            for içermek in içerirMi: komutArgümanları += ['--include', str(Sınıf_yol / (içermek + '.class'))]
            if İsim == 'hangılKaynağı': komutArgümanları[2] = str(işlem_kök / 'sınamalar/Java/hangılKaynağı.java')
            Bitenler_tutar = subprocess.run(komutArgümanları, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, timeout=90)
            fiili_KR = Bitenler_tutar.stdout.decode('utf-8').replace('\r\n', '\n')
            (çıktı / (İsim + '.log')).write_text(fiili_KR, encoding='utf-8')
            eşitMidir = re.search(r"(?:^|\n)jkoros-native> java [^\n]+\n(.*?)\nexit 0\n|^java [^\n]+\n(.*?)\nexit 0\n", fiili_KR, re.S)
            assert Bitenler_tutar.returncode == 0 and eşitMidir, (İsim, fiili_KR)
            sonuç = next(dize_veri for dize_veri in eşitMidir.groups() if dize_veri is not None) + '\n'
            assert sonuç == beklenen, (İsim, beklenen, sonuç)
            doğrulama_Rapor['tests'].append({'name': İsim, 'passed': True, 'openjdk_output_equal': True})
            print('PASS:', İsim, flush=True)
        # Öz JVM에 직접 연결한 Türkçe yazışma_değer/진입점은 OpenJDK용 래퍼가 아니다.
        Bitenler_tutar = subprocess.run(['python3', str(işlem_kök/'araçlar/yürütmek_Dosya.py'), str(Sınıf_yol/'koreceİşParçacıklarınıSına.class')],
                            stdout=subprocess.PIPE, stderr=subprocess.STDOUT, timeout=90)
        sonuç = Bitenler_tutar.stdout.decode('utf-8').replace('\r\n', '\n')
        (çıktı/'koreceİşParçacıklarınıSına.log').write_text(sonuç)
        assert Bitenler_tutar.returncode == 0 and 'Türkçe 직접 yazışma_değer geçirmek_değer\n' in sonuç and '\nexit 0\n' in sonuç, sonuç
        doğrulama_Rapor['direct_korean_thread_and_entry'] = True
        print('PASS: Türkçe 직접 yazışma_değer·Çalıştır·çalıştır giriş_noktası', flush=True)
        geçerli = (Sınıf_yol / 'nesneleriSına.class').read_bytes()
        test_çalışması = [('판거부', geçerli[:6] + b'\x00\x35' + geçerli[8:], 'supported class versions'),
                 ('잘린클래스', geçerli[:24], 'truncated class file')]
        doğrulama_Rapor['rejection_tests'] = []
        for İsim, yük_veri, uyarı_SMS in test_çalışması:
            test_veri = çıktı / (İsim + '.class'); test_veri.write_bytes(yük_veri)
            Bitenler_tutar = subprocess.run(['python3', str(işlem_kök / 'araçlar/yürütmek_Dosya.py'), str(test_veri)], stdout=subprocess.PIPE, stderr=subprocess.STDOUT, timeout=90)
            metin = Bitenler_tutar.stdout.decode('utf-8').replace('\r\n', '\n')
            (çıktı / (İsim + '.log')).write_text(metin, encoding='utf-8')
            assert Bitenler_tutar.returncode == 1 and uyarı_SMS in metin and 'exit 1\n' in metin, (İsim, metin)
            doğrulama_Rapor['rejection_tests'].append({'name': İsim, 'passed': True})
            print('PASS (rejected):', İsim, flush=True)
        doğrulama_Rapor['passed'] = True
    finally:
        (çıktı / 'report.json').write_text(json.dumps(doğrulama_Rapor, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')


if __name__ == '__main__':
    çalıştır()
