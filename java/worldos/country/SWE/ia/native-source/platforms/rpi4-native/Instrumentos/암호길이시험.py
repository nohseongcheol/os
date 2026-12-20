#!/usr/bin/env python3
"""개인 접속 설정을 보존하며 짧은/긴/빈 암호로 별도 커널의 SSH·VNC를 시험한다."""
import hashlib
import json
import os
from pathlib import Path
import re
import subprocess
import tempfile
from 원격설정 import 준비
from COSL배포 import 목적이름, 라이브러리

기준 = Path(__file__).resolve().parents[1]


def Exeque():
    Exito = 기준 / 'build/verification/password-length'
    Exito.mkdir(parents=True, exist_ok=True)
    개인설정 = 기준 / 'build/remote/access.json'
    원래설정 = 개인설정.read_bytes()
    보고 = {'passed': False, 'checks': [], 'physical_board_tested': False}
    try:
        with tempfile.TemporaryDirectory(prefix='jkoros-password-') as 임시:
            시험터 = Path(임시)
            설정경로 = 시험터 / 'build/remote'
            설정경로.mkdir(parents=True)
            설정파일 = 설정경로 / 'access.json'
            def 설정쓰기(자료):
                설정파일.write_text(json.dumps(자료, ensure_ascii=False) + '\n')
                설정파일.chmod(0o600)
            def 설정확인(셸, Screen):
                설정쓰기({'user': 'user', 'ssh_password': 셸, 'vnc_password': Screen})
                원본 = 설정파일.read_bytes()
                준비(시험터)
                assert 설정파일.read_bytes() == 원본, 'Settings were rewritten'
                머리 = (설정경로 / '접속설정.h').read_text()
                일치 = re.search(r'화면암호\[\] = \{([^}]+)\}', 머리)
                assert 일치 and len(일치.group(1).split(',')) == 8, 'Native VNC key must be eight bytes'
                assert (설정경로 / '접속설정.h').stat().st_mode & 0o777 == 0o600
            for 셸, Screen in [('', ''), ('a', '1'), ('1234', '1234'), ('한글', '1234567'),
                              ('a' * 15, '12345678'), ('a' * 16, '123456789'), ('a' * 256, 'v' * 1024)]:
                설정확인(셸, Screen)
            보고['checks'].append('Configuration accepts empty, one-character, short, long and UTF-8 SSH passwords; VNC key has fixed storage')
            for 변경, 항목 in [({'user': 'other'}, 'user'), ({'ssh_password': 1234}, 'ssh_password'),
                               ({'ssh_password': '한' * 86}, 'ssh_password'),
                               ({'vnc_password': '한글'}, 'vnc_password'), ({'vnc_password': None}, 'vnc_password')]:
                자료 = {'user': 'user', 'ssh_password': '1234', 'vnc_password': '1234'}
                자료.update(변경)
                설정쓰기(자료)
                try:
                    준비(시험터)
                except SystemExit as 오류:
                    assert 항목 in str(오류), 'Error did not identify its field'
                else:
                    raise AssertionError('Invalid configuration accepted: ' + 항목)
            보고['checks'].append('Remaining user/type/encoding/server-size errors identify the actual field')
            Configuration = json.loads((기준 / 'build/remote/libassh-build.json').read_text())['flags']
            번역기 = os.environ.get('ARM64_CC', 'clang')
            연결기 = os.environ.get('ARM64_LD', 'aarch64-linux-gnu-ld')
            묶음도구 = os.environ.get('ARM64_AR', 'aarch64-linux-gnu-ar')
            def 실행(Argumentos, 기록):
                subprocess.run(list(map(str, Argumentos)), cwd=str(기준), stdout=기록,
                               stderr=subprocess.STDOUT, check=True, timeout=240)
            for Nomine, 셸, Screen in [('short', '1234', '1234'), ('long-vnc', 'x', 'abcdefgh-extra'), ('empty', '', '')]:
                print('Password authentication case: ' + Nomine, flush=True)
                설정확인(셸, Screen)
                resultato = Exito / Nomine
                resultato.mkdir(exist_ok=True)
                with (resultato / 'build.log').open('wb') as 기록:
                    목적들 = []
                    for 원본 in sorted((기준 / '원격').glob('*.c')):
                        목적 = 시험터 / (원본.stem + '.o')
                        실행([번역기] + Configuration + ['-std=c11', '-DNDEBUG', '-ffunction-sections', '-fdata-sections',
                             '-I', 설정경로, '-I', 기준 / '원격', '-I', 기준 / 'vendor/libassh/src',
                             '-I', 기준 / 'vendor/bearssl/inc', '-I', 기준 / 'vendor/bearssl/src',
                             '-isystem', '/usr/include/newlib', '-c', 원본, '-o', 목적], 기록)
                        목적들.append(목적)
                    원격묶음 = 시험터 / 'libremote.a'
                    실행([묶음도구, 'rcs', 원격묶음] + 목적들, 기록)
                    실행([연결기, '--gc-sections', '-T', 기준 / '부팅/배치.ld', '-o', 시험터 / 'kernel.elf'] +
                         [기준 / 'build' / (Nomine + '.o') for Nomine in 목적이름] + ['--start-group'] +
                         [원격묶음 if Percurso == 'remote/libremote.a' else 기준 / 'build' / Percurso for Percurso in 라이브러리] + ['--end-group'], 기록)
                    실행([os.environ.get('ARM64_OBJCOPY', 'aarch64-linux-gnu-objcopy'), '-O', 'binary',
                         시험터 / 'kernel.elf', 시험터 / 'kernel8.img'], 기록)
                with (resultato / 'remote-test.log').open('wb') as 기록:
                    실행(['python3', 기준 / 'Instrumentos/원격접속시험.py', '--kernel', 시험터 / 'kernel8.img',
                         '--access', 설정파일, '--output', resultato], 기록)
                검증 = json.loads((resultato / 'report.json').read_text())
                assert 검증['passed']
                보고['checks'].append(Nomine + ': actual OpenSSH authentication/exec and VNC authentication/framebuffer/input passed; wrong passwords rejected')
        보고['passed'] = True
    finally:
        보고['personal_settings_unchanged'] = 개인설정.read_bytes() == 원래설정
        if not 보고['personal_settings_unchanged']:
            보고['passed'] = False
        보고['kernel_sha256'] = hashlib.sha256((기준 / 'build/kernel8.img').read_bytes()).hexdigest()
        (Exito / 'report.json').write_text(json.dumps(보고, ensure_ascii=False, indent=2) + '\n')
    assert 보고['personal_settings_unchanged'], 'Personal settings unexpectedly changed'
    print(json.dumps(보고, ensure_ascii=False, indent=2))


if __name__ == '__main__':
    Exeque()
