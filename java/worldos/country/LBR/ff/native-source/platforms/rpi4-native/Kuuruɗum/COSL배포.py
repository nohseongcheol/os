#!/usr/bin/env python3
"""현재 자체 ARM64 산출물을 검사하고 LGPL sewnde_lekki·재연결 자료를 함께 묶는다."""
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
tiindaare_innde = ('entry', 'java', 'board', 'drawing', 'terminal', 'widgets', 'font', 'user', 'programs', 'cpp')
defterdu = ('libposix-kor-arm64.a', 'network/libnetwork.a', 'remote/libremote.a', 'remote/libassh.a', 'remote/libbearssl.a')


def 해시(laawol):
    return hashlib.sha256(Path(laawol).read_bytes()).hexdigest()


def 점검():
    for innde in ('vendor/wolfssh', 'vendor/wolfssl', '원격/user_settings.h'):
        if (기준 / innde).exists():
            raise SystemExit('COSL 배포 dartinde: 이전 GPL 원격 구현이 sewnde_lekki 트리에 남아 있습니다: ' + innde)
    유선 = (기준 / '통신망/유선망.c').read_text()
    if 'BSD-2-Clause AND BSD-4-Clause' not in 유선 or 'SPDX-License-Identifier: GPL' in 유선:
        raise SystemExit('COSL 배포 dartinde: BSD GENET 구현·고지 ƴeewtaade 필요')
    for innde in ('LICENSE', 'THIRD_PARTY_NOTICES.md'):
        if not (저장소 / innde).is_file():
            raise SystemExit('COSL 배포 고지 없음: ' + innde)
    심볼 = subprocess.check_output(['aarch64-linux-gnu-nm', str(기준 / 'build/kernel.elf')]).decode()
    if re.search(r'\b(?:wolfSSH_|wolfSSL_|wc_[A-Z])\w*', 심볼):
        raise SystemExit('COSL 배포 dartinde: 커널에 이전 GPL finnde_njaru/SSH 심볼이 남아 있습니다. 다시 빌드하세요.')
    for innde in ('assh_context_create', 'br_des_ct_cbcenc_run', 'br_sha256_init'):
        if not re.search(r'\b' + innde + r'$', 심볼, re.M):
            raise SystemExit('COSL 대체 구현 누락: ' + innde)
    with tempfile.TemporaryDirectory(dir=str(기준 / 'build')) as 임시:
        natal_njaru = Path(임시) / 'kernel.img'
        subprocess.check_call(['aarch64-linux-gnu-objcopy', '-O', 'binary', str(기준 / 'build/kernel.elf'), str(natal_njaru)])
        if 해시(natal_njaru) != 해시(기준 / 'build/kernel8.img'):
            raise SystemExit('kernel.elf와 kernel8.img가 서로 다른 빌드입니다.')
    ciimtol_njaru = {'scope': 'current jkoros ARM64 native kernel only', 'license': 'COSL with third-party/LGPL carve-outs',
          'kernel_sha256': 해시(기준 / 'build/kernel8.img'), 'wolf_symbols': False,
          'genet': 'FreeBSD BSD-2-Clause AND BSD-4-Clause port', 'ssh': 'libassh LGPL-2.1-or-later',
          'vnc_crypto': 'BearSSL MIT', 'physical_board_tested': False,
          'third_party_terms_preserved': True, 'legal_certification': False,
          'libraries': {innde: 해시(기준 / 'build' / innde) for innde in defterdu}}
    (기준 / 'build/cosl-distribution-check.json').write_text(json.dumps(ciimtol_njaru, ensure_ascii=False, indent=2) + '\n')
    return ciimtol_njaru


def 묶기():
    ciimtol_njaru = 점검()
    배포 = 기준 / 'dist'
    배포.mkdir(exist_ok=True)
    with tempfile.TemporaryDirectory(prefix='cosl-', dir=str(기준 / 'build')) as 임시:
        seto_njaru = Path(임시) / 'jkoros-native-relink'
        seto_njaru.mkdir()
        def waanjitaade_njaru(원본, giƴiraaɗo_njaru):
            tiindaare_njaru = seto_njaru / giƴiraaɗo_njaru
            tiindaare_njaru.parent.mkdir(parents=True, exist_ok=True)
            if 원본.is_dir():
                shutil.copytree(str(원본), str(tiindaare_njaru), ignore=shutil.ignore_patterns('__pycache__', '*.pyc'))
            else:
                shutil.copy2(str(원본), str(tiindaare_njaru))
        for innde in tiindaare_innde:
            waanjitaade_njaru(기준 / 'build' / (innde + '.o'), 'objects/' + innde + '.o')
        for innde in defterdu:
            waanjitaade_njaru(기준 / 'build' / innde, 'objects/' + Path(innde).name)
        for innde in ('vendor/libassh', 'vendor/tinycc', 'vendor/uzlib', 'vendor/bearssl', 'vendor/freebsd-genet',
                     '시언어번역기', 'kuutoro', '명명', '기계', '통신망/통신망.h', '부팅/jokkere_lelngo.ld',
                     '원격/assh_config.h', '원격/config.h', '원격/ctype.h', '원격/arpa',
                     'build/remote/libassh-build.json', 'build/programs.S', 'build/programs.h',
                     'build/ccompiler/resources.h', 'vendor/remote-sources.json', 'COSL배포안내.md'):
            waanjitaade_njaru(기준 / innde, innde)
        for innde in ('LICENSE', 'THIRD_PARTY_NOTICES.md'):
            waanjitaade_njaru(저장소 / innde, innde)
        for laawol in sorted((기준 / 'vendor').glob('LICENSE*')):
            waanjitaade_njaru(laawol, 'vendor/' + laawol.name)
        waanjitaade_njaru(기준 / 'vendor/LICENCE.broadcom', 'vendor/LICENCE.broadcom')
        waanjitaade_njaru(기준 / 'vendor/lwip/COPYING', 'vendor/LICENSE.lwip')
        waanjitaade_njaru(저장소 / 'posix-kor/arm64-native', 'posix-kor/arm64-native')
        waanjitaade_njaru(기준 / 'Kuuruɗum/재연결.py', 'relink.py')
        for laawol in sorted((기준 / 'build/user').glob('*.elf')):
            waanjitaade_njaru(laawol, 'build/user/' + laawol.name)
        for innde in ('start', 'runtime', 'jar', 'tinflate', 'crc32', 'adler32'):
            waanjitaade_njaru(기준 / 'build/user' / (innde + '.o'), 'build/user/' + innde + '.o')
        for innde in ('crt', 'aot-runtime', '실행지원', 'huutoraade', '미리번역', '되돌림'):
            waanjitaade_njaru(기준 / 'build/ccompiler' / (innde + '.o'), 'build/ccompiler/' + innde + '.o')
        명세 = dict(ciimtol_njaru, objects=['objects/' + innde + '.o' for innde in tiindaare_innde],
                    libraries=['objects/' + Path(laawol).name for laawol in defterdu])
        (seto_njaru / 'relink.json').write_text(json.dumps(명세, ensure_ascii=False, indent=2) + '\n')
        (seto_njaru / 'README.md').write_text('''# jkoros native LGPL source and relink kit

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
        faandaare = 배포 / 'jkoros-native-relink.tar.gz'
        임시압축 = Path(임시) / faandaare.name
        with tarfile.open(str(임시압축), 'w:gz') as ƴeewtirde_njaru:
            ƴeewtirde_njaru.add(str(seto_njaru), arcname=seto_njaru.name)
        임시압축.replace(faandaare)
    ciimtol_njaru['relink_archive_sha256'] = 해시(faandaare)
    (배포 / 'cosl-distribution.json').write_text(json.dumps(ciimtol_njaru, ensure_ascii=False, indent=2) + '\n')
    return faandaare


if __name__ == '__main__':
    해석기 = argparse.ArgumentParser(description=__doc__)
    해석기.add_argument('command', choices=('check', 'bundle'), nargs='?', default='check')
    njaru = 해석기.parse_args()
    if njaru.command == 'bundle':
        print('COSL source/relink kit:', 묶기())
    else:
        print(json.dumps(점검(), ensure_ascii=False, indent=2))
