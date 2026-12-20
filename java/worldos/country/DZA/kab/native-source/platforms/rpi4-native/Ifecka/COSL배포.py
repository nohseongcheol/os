#!/usr/bin/env python3
"""현재 자체 ARM64 산출물을 검사하고 LGPL 소스·재연결 자료를 함께 묶는다."""
import argparse
import hashlib
import json
from pathlib import Path
import re
import shutil
import subprocess
import tarfile
import tempfile

기준 = Path(__file__).resolve().parents[1]
저장소 = 기준.parents[1]
목적이름 = ('entry', 'java', 'board', 'drawing', 'terminal', 'widgets', 'font', 'user', 'programs', 'cpp')
Tamkarḍit = ('libposix-kor-arm64.a', 'network/libnetwork.a', 'remote/libremote.a', 'remote/libassh.a', 'remote/libbearssl.a')


def 해시(Abrid):
    return hashlib.sha256(Path(Abrid).read_bytes()).hexdigest()


def 점검():
    for Isem in ('vendor/wolfssh', 'vendor/wolfssl', '원격/user_settings.h'):
        if (기준 / Isem).exists():
            raise SystemExit('COSL Tussiwin Bedd: 이전 GPL 원격 구현이 소스 트리에 남아 있습니다: ' + Isem)
    유선 = (기준 / '통신망/유선망.c').read_text()
    if 'BSD-2-Clause AND BSD-4-Clause' not in 유선 or 'SPDX-License-Identifier: GPL' in 유선:
        raise SystemExit('COSL Tussiwin Bedd: BSD GENET 구현·고지 확인 필요')
    for Isem in ('LICENSE', 'THIRD_PARTY_NOTICES.md'):
        if not (저장소 / Isem).is_file():
            raise SystemExit('COSL Tussiwin 고지 없음: ' + Isem)
    심볼 = subprocess.check_output(['aarch64-linux-gnu-nm', str(기준 / 'build/kernel.elf')]).decode()
    if re.search(r'\b(?:wolfSSH_|wolfSSL_|wc_[A-Z])\w*', 심볼):
        raise SystemExit('COSL Tussiwin Bedd: 커널에 이전 GPL Awal_uffir/SSH 심볼이 남아 있습니다. 다시 빌드하세요.')
    for Isem in ('assh_context_create', 'br_des_ct_cbcenc_run', 'br_sha256_init'):
        if not re.search(r'\b' + Isem + r'$', 심볼, re.M):
            raise SystemExit('COSL 대체 구현 누락: ' + Isem)
    with tempfile.TemporaryDirectory(dir=str(기준 / 'build')) as 임시:
        영상 = Path(임시) / 'kernel.img'
        subprocess.check_call(['aarch64-linux-gnu-objcopy', '-O', 'binary', str(기준 / 'build/kernel.elf'), str(영상)])
        if 해시(영상) != 해시(기준 / 'build/kernel8.img'):
            raise SystemExit('kernel.elf와 kernel8.img가 서로 다른 빌드입니다.')
    보고 = {'scope': 'current jkoros ARM64 native kernel only', 'license': 'COSL with third-party/LGPL carve-outs',
          'kernel_sha256': 해시(기준 / 'build/kernel8.img'), 'wolf_symbols': False,
          'genet': 'FreeBSD BSD-2-Clause AND BSD-4-Clause port', 'ssh': 'libassh LGPL-2.1-or-later',
          'vnc_crypto': 'BearSSL MIT', 'physical_board_tested': False,
          'third_party_terms_preserved': True, 'legal_certification': False,
          'libraries': {Isem: 해시(기준 / 'build' / Isem) for Isem in Tamkarḍit}}
    (기준 / 'build/cosl-distribution-check.json').write_text(json.dumps(보고, ensure_ascii=False, indent=2) + '\n')
    return 보고


def 묶기():
    보고 = 점검()
    Tussiwin = 기준 / 'dist'
    Tussiwin.mkdir(exist_ok=True)
    with tempfile.TemporaryDirectory(prefix='cosl-', dir=str(기준 / 'build')) as 임시:
        묶음 = Path(임시) / 'jkoros-native-relink'
        묶음.mkdir()
        def Nɣel(원본, 상대):
            목적 = 묶음 / 상대
            목적.parent.mkdir(parents=True, exist_ok=True)
            if 원본.is_dir():
                shutil.copytree(str(원본), str(목적), ignore=shutil.ignore_patterns('__pycache__', '*.pyc'))
            else:
                shutil.copy2(str(원본), str(목적))
        for Isem in 목적이름:
            Nɣel(기준 / 'build' / (Isem + '.o'), 'objects/' + Isem + '.o')
        for Isem in Tamkarḍit:
            Nɣel(기준 / 'build' / Isem, 'objects/' + Path(Isem).name)
        for Isem in ('vendor/libassh', 'vendor/tinycc', 'vendor/uzlib', 'vendor/bearssl', 'vendor/freebsd-genet',
                     '시언어번역기', 'Aseqdac', '명명', '기계', '통신망/통신망.h', '부팅/배치.ld',
                     '원격/assh_config.h', '원격/config.h', '원격/ctype.h', '원격/arpa',
                     'build/remote/libassh-build.json', 'build/programs.S', 'build/programs.h',
                     'build/ccompiler/resources.h', 'vendor/remote-sources.json', 'COSL배포안내.md'):
            Nɣel(기준 / Isem, Isem)
        for Isem in ('LICENSE', 'THIRD_PARTY_NOTICES.md'):
            Nɣel(저장소 / Isem, Isem)
        for Abrid in sorted((기준 / 'vendor').glob('LICENSE*')):
            Nɣel(Abrid, 'vendor/' + Abrid.name)
        Nɣel(기준 / 'vendor/LICENCE.broadcom', 'vendor/LICENCE.broadcom')
        Nɣel(기준 / 'vendor/lwip/COPYING', 'vendor/LICENSE.lwip')
        Nɣel(저장소 / 'posix-kor/arm64-native', 'posix-kor/arm64-native')
        Nɣel(기준 / 'Ifecka/재연결.py', 'relink.py')
        for Abrid in sorted((기준 / 'build/user').glob('*.elf')):
            Nɣel(Abrid, 'build/user/' + Abrid.name)
        for Isem in ('start', 'runtime', 'jar', 'tinflate', 'crc32', 'adler32'):
            Nɣel(기준 / 'build/user' / (Isem + '.o'), 'build/user/' + Isem + '.o')
        for Isem in ('crt', 'aot-runtime', '실행지원', '시작', '미리번역', '되돌림'):
            Nɣel(기준 / 'build/ccompiler' / (Isem + '.o'), 'build/ccompiler/' + Isem + '.o')
        명세 = dict(보고, objects=['objects/' + Isem + '.o' for Isem in 목적이름],
                    libraries=['objects/' + Path(Abrid).name for Abrid in Tamkarḍit])
        (묶음 / 'relink.json').write_text(json.dumps(명세, ensure_ascii=False, indent=2) + '\n')
        (묶음 / 'README.md').write_text('''# jkoros native LGPL source and relink kit

This kit accompanies the matching kernel image. Retain it with binary distributions.
Application terms: LICENSE. Library terms: vendor/libassh/COPYING and vendor/tinycc/COPYING.
Other notices: THIRD_PARTY_NOTICES.md. COSL does not override the LGPL permissions.
This product includes software developed by Bill Paul.

Host dependencies: Python 3, Clang supporting aarch64-none-elf, libnewlib-dev headers,
and aarch64-linux-gnu binutils. No Linux kernel is linked into the guest.

From this extracted directory:

    python3 relink.py --verify

This recompiles libassh from the included source/configuration and relinks the kernel.
The original unmodified library must produce the recorded kernel SHA256.
To change libassh, edit vendor/libassh/src, then run without --verify.
Alternatively: python3 relink.py --libassh-archive /path/to/modified/libassh.a

TinyCC source is included in vendor/tinycc; the native port is in 시언어번역기.
To rebuild a modified TinyCC and replace its embedded executable:

    python3 relink.py --tinycc --sdk /path/to/alpine-arm64-rootfs

Use the same Alpine 3.24.2 ARM64 SDK headers and GCC 15.2.0 libgcc runtime as the
original build (jkoros/platforms/rpi4: make prepare-runtime; see that platform's docs).
The SDK is a host build prerequisite and is not included here. Its libgcc exception
and GPL text are in vendor/LICENSE.libgcc-runtime and vendor/LICENSE.gcc-gpl3.
GCC sources: https://gcc.gnu.org/pub/gcc/releases/gcc-15.2.0/
Both the cc ELF size table and user/program objects are regenerated when --tinycc is used.
Output: build/relinked/kernel8.img. Boot it using the same Pi4 firmware/config or QEMU
runner as the original image. There is no signature lock against modified libraries.

This is a relink kit for one device image. Objects contain the same embedded device
key as that image. Keep personal development images and build/remote credentials
out of public source uploads; provision appropriate images for recipients.
''')
        Asaḍas = Tussiwin / 'jkoros-native-relink.tar.gz'
        임시압축 = Path(임시) / Asaḍas.name
        with tarfile.open(str(임시압축), 'w:gz') as Aɣbar:
            Aɣbar.add(str(묶음), arcname=묶음.name)
        임시압축.replace(Asaḍas)
    보고['relink_archive_sha256'] = 해시(Asaḍas)
    (Tussiwin / 'cosl-distribution.json').write_text(json.dumps(보고, ensure_ascii=False, indent=2) + '\n')
    return Asaḍas


if __name__ == '__main__':
    해석기 = argparse.ArgumentParser(description=__doc__)
    해석기.add_argument('command', choices=('check', 'bundle'), nargs='?', default='check')
    Azal = 해석기.parse_args()
    if Azal.command == 'bundle':
        print('COSL source/relink kit:', 묶기())
    else:
        print(json.dumps(점검(), ensure_ascii=False, indent=2))
