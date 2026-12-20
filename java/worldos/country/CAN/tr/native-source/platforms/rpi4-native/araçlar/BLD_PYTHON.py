"""고정한 공식 MicroPython 소스로 Öz SVC용 EL0 실행기를 빌드한다."""
import hashlib
import os
from pathlib import Path
import subprocess
import tarfile

sürüm_değer_237a4c94 = '1.24.1'
doğrulama_özet = 'a291173de1d680786a66dd2381805b6d134defaecea670a560dc7e7d8de540ad'


def açmak_PYTHON(kök_yol, C_derleyici, bağlayıcı_araç):
    İsim = 'micropython-' + sürüm_değer_237a4c94
    Arşiv = kök_yol / 'vendor' / (İsim + '.tar.gz')
    if not Arşiv.is_file() or hashlib.sha256(Arşiv.read_bytes()).hexdigest() != doğrulama_özet:
        raise SystemExit('MicroPython kaynak_ağaç 없음/özet_Dosya 불일치: ' + str(Arşiv))
    özgünVeri = kök_yol / 'build' / İsim
    if not (özgünVeri / '.jkoros-source-sha256').is_file():
        with tarfile.open(str(Arşiv)) as tarPaketi:
            for üye in tarPaketi.getmembers():
                yol = Path(üye.name)
                if yol.is_absolute() or '..' in yol.parts or yol.parts[0] != İsim:
                    raise SystemExit('안전하지 않은 kaynak_ağaç yol')
                if üye.isfile() or üye.isdir():
                    tarPaketi.extract(üye, str(kök_yol / 'build'))
        (özgünVeri / '.jkoros-source-sha256').write_text(doğrulama_özet + '\n')
    newlibBaşlıkDosyalarıYolu = os.environ.get('NEWLIB_INCLUDE', '/usr/include/newlib')
    if not (Path(newlibBaşlıkDosyalarıYolu) / 'stdio.h').is_file():
        raise SystemExit('libnewlib-dev 헤더 또는 NEWLIB_INCLUDE gerekenDeğer')
    subprocess.check_call(['make', '-j2', 'CC=' + C_derleyici, 'LD=' + bağlayıcı_araç, 'NEWLIB_INCLUDE=' + newlibBaşlıkDosyalarıYolu], cwd=str(kök_yol / 'PYTHON_köprü'))
