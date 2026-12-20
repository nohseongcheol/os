#!/usr/bin/env python3
"""SD용 MBR/FAT32 이미지만 생성한다. 물리 디스크는 열지 않는다."""
import argparse
import hashlib
import json
import os
from pathlib import Path
import shutil
import struct
import subprocess
import tarfile
import tempfile
from पाळो_दिवचो_आदेश import प्रॉजॅक्ट_रूट
from COSL배포 import 묶기


def 해시계산(पाथ):
    मोल = hashlib.sha256()
    with पाथ.open('rb') as फायल_प्रवेश:
        for डेटा_आडावचें in iter(lambda: फायल_प्रवेश.read(1024 * 1024), b''): मोल.update(डेटा_आडावचें)
    return मोल.hexdigest()


def चलोवप():
    해석기 = argparse.ArgumentParser(description=__doc__)
    해석기.add_argument('--resolution', choices=('640x480', '1280x720', '1920x1080'), default='640x480', help='SD 부팅 HDMI/프레임버퍼 आवाठ')
    रिजोल्युशन_मोल = 해석기.parse_args().resolution
    रुंदाय, उंचाय = map(int, रिजोल्युशन_मोल.split('x'))
    화면무리, 화면방식 = {'640x480': (2, 4), '1280x720': (1, 4), '1920x1080': (1, 16)}[रिजोल्युशन_मोल]
    기초제어프로그램 = प्रॉजॅक्ट_रूट / 'vendor/pi4-firmware.tar.gz'
    예상결과 = 기초제어프로그램.with_name(기초제어프로그램.name + '.sha256')
    परवानो_दिवचो = प्रॉजॅक्ट_रूट / 'vendor/LICENCE.broadcom'
    if not 기초제어프로그램.is_file() or not 예상결과.is_file():
        raise SystemExit('공식 Pi 부팅 펌웨어 गट_मोल 필요: ' + str(기초제어프로그램))
    if 해시계산(기초제어프로그램) != 예상결과.read_text().split()[0]:
        raise SystemExit('펌웨어 गट_मोल SHA256 불일치')
    if not परवानो_दिवचो.is_file():
        raise SystemExit('부팅 펌웨어 라이선스 फायल 없음: ' + str(परवानो_दिवचो))
    배포경로 = प्रॉजॅक्ट_रूट / 'dist'
    배포경로.mkdir(exist_ok=True)
    재연결꾸러미 = 묶기()
    총량, चलोवप = 128 * 1024 * 1024, 2048
    섹터개수 = 총량 // 512 - चलोवप
    with tempfile.TemporaryDirectory(prefix='image-', dir=str(प्रॉजॅक्ट_रूट / 'build')) as 작업경로:
        पांवडो_मोल = Path(작업경로)
        부팅경로 = पांवडो_मोल / 'boot'
        (부팅경로 / 'overlays').mkdir(parents=True)
        फायल_सुची = ['start4.elf', 'fixup4.dat', 'bcm2711-rpi-4-b.dtb', 'overlays/disable-bt.dtbo']
        with tarfile.open(str(기초제어프로그램)) as संग्रह:
            for नांव in फायल_सुची:
                वांगडी = संग्रह.getmember('./' + नांव)
                if not वांगडी.isfile(): raise SystemExit('펌웨어에 일반 파일이 아님: ' + नांव)
                with संग्रह.extractfile(वांगडी) as 원본주소, (부팅경로 / नांव).open('wb') as नियुक्त_स्थान_मोल_स्थिती:
                    shutil.copyfileobj(원본주소, नियुक्त_स्थान_मोल_स्थिती)
        shutil.copyfile(str(प्रॉजॅक्ट_रूट / 'build/kernel8.img'), str(부팅경로 / 'kernel8.img'))
        मांडावळी = (प्रॉजॅक्ट_रूट / '부팅/config.txt').read_text()
        मांडावळी = मांडावळी.replace('hdmi_group=2', 'hdmi_group=' + str(화면무리)).replace('hdmi_mode=4', 'hdmi_mode=' + str(화면방식))
        मांडावळी = मांडावळी.replace('framebuffer_width=640', 'framebuffer_width=' + str(रुंदाय)).replace('framebuffer_height=480', 'framebuffer_height=' + str(उंचाय))
        (부팅경로 / 'config.txt').write_text(मांडावळी)
        shutil.copyfile(str(परवानो_दिवचो), str(부팅경로 / 'LICENCE.broadcom'))
        shutil.copyfile(str(प्रॉजॅक्ट_रूट / 'vendor/LICENSE.micropython'), str(부팅경로 / 'LICENSE.micropython'))
        for नांव in ('LICENSE', 'THIRD_PARTY_NOTICES.md'):
            shutil.copyfile(str(प्रॉजॅक्ट_रूट.parents[1] / नांव), str(부팅경로 / नांव))
        shutil.copyfile(str(재연결꾸러미), str(부팅경로 / 재연결꾸러미.name))
        for 원본자료, नांव in ((प्रॉजॅक्ट_रूट/'vendor/lwip/COPYING','LICENSE.lwip'),
                             (प्रॉजॅक्ट_रूट/'vendor/libassh/COPYING','LICENSE.libassh'),
                             (प्रॉजॅक्ट_रूट/'vendor/bearssl/LICENSE.txt','LICENSE.bearssl'),
                             (प्रॉजॅक्ट_रूट/'vendor/LICENSE.genet','LICENSE.genet'),
                             (प्रॉजॅक्ट_रूट/'vendor/tinycc/COPYING','LICENSE.tinycc'),
                             (प्रॉजॅक्ट_रूट/'vendor/uzlib/uzlib.h','LICENSE.uzlib'),
                             (प्रॉजॅक्ट_रूट/'vendor/LICENSE.libgcc-runtime','LICENSE.libgcc-runtime'),
                             (प्रॉजॅक्ट_रूट/'vendor/LICENSE.gcc-gpl3','LICENSE.gcc-gpl3')):
            shutil.copyfile(str(원본자료), str(부팅경로/नांव))
        for नांव in ('LICENSE.fonts-noto-cjk', 'LICENSE.fonts-dejavu-core', 'terminal-font.json'):
            shutil.copyfile(str(प्रॉजॅक्ट_रूट / 'vendor' / नांव), str(부팅경로 / नांव))
        (부팅경로 / 'README.txt').write_text('JKOROS own Java AOT kernel for Raspberry Pi 4.\n'
            'COSL commercial terms apply to author-owned code; third-party terms take precedence.\n'
            'LGPL libassh/TinyCC sources and relink material: jkoros-native-relink.tar.gz (included).\n'
            'This product includes software developed by Bill Paul.\n'
            'Guest subset javac/JVM/JAR, jaot static-subset native compiler, TinyCC, MicroPython, ELF64/C++.\n'
            'Guest lwIP TCP/UDP/ARP, Pi4 GENET + DHCP (physical hardware untested), QEMU UART1 SLIP. No Wi-Fi.\n'
            'Native SSH :22 and VNC :5900 auto-start. Separate device passwords: build/remote/access.json on build PC.\n'
            'QEMU: python3 साधनां/पाळो_दिवचो_आदेश.py --remote --network-host 0.0.0.0; SSH :2222, VNC :5903.\n'
            'SSH shares the kernel console. VNC pixels are not encrypted. No RDP/SFTP/SSH forwarding.\n'
            'ELF names need no suffix; run --linux FILE opts into limited static ARM64 Linux syscall ABI.\n'
            'No Linux kernel/full OpenJDK/CPython/full Swing. UART 115200 8N1. Commands: help, vi FILE, terminal, gui.\n'
            'QEMU GUI + network: python3 साधनां/पाळो_दिवचो_आदेश.py --desktop --network --resolution 1920x1080; Remmina VNC 127.0.0.1:5902.\n'
            'Guest ftpd start: localhost FTP 2121. Korean examples: example java | example c | example python.\n'
            'All 13 examples are ready at boot in /example/java, /example/c and /example/python (64 RAM files).\n'
            'Remmina Hangul: F9 / Shift+Space / Hangul key toggles EN/KO two-set input. Guest help ko.\n'
            'RAM files are volatile. See platforms/rpi4-native/README_eb81d7d9.md.\n')
        विभागणी_फायल = पांवडो_मोल / 'boot.fat'
        with विभागणी_फायल.open('wb') as फायल_प्रवेश: फायल_प्रवेश.truncate(섹터개수 * 512)
        subprocess.check_call(['mkfs.vfat', '-F', '32', '-h', str(चलोवप), '-n', 'JKJAVA', str(विभागणी_फायल)])
        subprocess.check_call(['mcopy', '-i', str(विभागणी_फायल), '-s'] + [str(डेटा_स्थिती) for डेटा_स्थिती in sorted(부팅경로.iterdir())] + ['::/'])
        # 이미지에서 꺼낸 커널이 दाळचे_प्रणाली 결과와 같은지 확인한다.
        추출자료 = पांवडो_मोल / 'checked-kernel.img'
        subprocess.check_call(['mcopy', '-i', str(विभागणी_फायल), '::/kernel8.img', str(추출자료)])
        if 해시계산(추출자료) != 해시계산(प्रॉजॅक्ट_रूट / 'build/kernel8.img'):
            raise SystemExit('FAT 이미지에서 읽은 कर्नेल_मोल SHA256 불일치')
        IMAGE = पांवडो_मोल / 'jkoros-native-rpi4.img'
        주부트기록 = bytearray(512)
        주부트기록[446:462] = struct.pack('<B3sB3sII', 0x80, b'\xfe\xff\xff', 0x0c, b'\xfe\xff\xff', चलोवप, 섹터개수)
        주부트기록[510:512] = b'\x55\xaa'
        with IMAGE.open('wb') as मेजप_डेटा:
            मेजप_डेटा.truncate(총량); मेजप_डेटा.write(주부트기록); मेजप_डेटा.seek(चलोवप * 512)
            with विभागणी_फायल.open('rb') as 원본주소: shutil.copyfileobj(원본주소, मेजप_डेटा)
        꾸러미명세 = {'target': 'Pi4 own Java kernel, protected user execution', 'linux': False,
                    'license': 'COSL with third-party/LGPL carve-outs',
                    'relink_archive': 재연결꾸러미.name, 'relink_sha256': 해시계산(재연결꾸러미),
                    'user_abi': 1, 'elf_extension_required': False, 'linux_static_elf_subset': True,
                    'full_linux_binary_compatibility': False,
                    'openjdk': False, 'guest_java': 'jkoros JVM 0.4 subset/JAR with Korean library and native Swing subset',
                    'guest_c_compiler': 'TinyCC ARM64, own ABI', 'guest_aot': 'static Java int/reference subset to native ARM64 ELF',
                    'all_class_or_jar_compatible': False,
                    'python': 'MicroPython 1.24.1 integer build', 'cpython': False,
                    'network': 'lwIP IPv4 TCP/UDP/ARP/ICMP; GENET v5 DHCP or QEMU UART1 SLIP', 'ftp': 'guest anonymous passive RAM service',
                    'genet_ethernet': True, 'physical_network_tested': False,
                    'ssh': 'native libassh server :22, shared console', 'vnc': 'native authenticated RFB 3.8 :5900', 'rdp': False,
                    'gui': 'four resizable terminal windows and native Swing subset peers',
                    'terminal_resize': 'hover corner; hold left mouse button and drag; live shell/vi grid',
                    'java_gui_example': '/example/java/창예제.java; run: java 창예제',
                    'framebuffer_resolution': [रुंदाय, उंचाय], 'framebuffer_format': 'RGB32',
                    'vi': 'EL0 vi command subset', 'cooperative_user_sessions': 4, 'full_swing': False,
                    'shell': 'directories, scripts, variables, sequential 16 KiB pipes, redirects',
                    'qemu_input': 'host VNC-to-UART bridge', 'native_usb_input': False,
                    'qemu_desktop_and_network': True, 'korean_examples': ['java', 'c', 'python'],
                    'example_count': 13, 'example_sources': 'jkoros/example',
                    'examples_ready_at_boot': True, 'ram_file_slots': 64,
                    'vnc_hangul_input': 'two-set, F9 / Shift+Space / Hangul key, EN/KO title indicator',
                    'physical_board_tested': False, 'data_persistence': False,
                    'source_archive': 기초제어프로그램.name, 'source_sha256': 해시계산(기초제어프로그램),
                    'image_sha256': 해시계산(IMAGE), 'boot_files': {}}
        for डेटा_स्थिती in sorted(부팅경로.rglob('*')):
            if डेटा_स्थिती.is_file(): 꾸러미명세['boot_files'][str(डेटा_स्थिती.relative_to(부팅경로))] = 해시계산(डेटा_स्थिती)
        # 네이티브 산출물 이름으로만 교체: 기존 Linux दाळचे_IMAGE/उपेगकर्तो 디스크는 건드리지 않는다.
        os.replace(str(IMAGE), str(배포경로 / IMAGE.name))
        संग्रह_BASE = पांवडो_मोल / 'jkoros-native-rpi4-boot'
        shutil.make_archive(str(संग्रह_BASE), 'zip', str(부팅경로))
        os.replace(str(संग्रह_BASE) + '.zip', str(배포경로 / 'jkoros-native-rpi4-boot.zip'))
        (배포경로 / 'manifest.json').write_text(json.dumps(꾸러미명세, indent=2) + '\n')
    print('तयार_करचें:', 배포경로 / 'jkoros-native-rpi4.img')
    print('प्रत्यक्ष_डेटा Pi4 펌웨어 부팅은 아직 미검증. QEMU는 kernel8.img를 직접 적재합니다.')


if __name__ == '__main__':
    चलोवप()
