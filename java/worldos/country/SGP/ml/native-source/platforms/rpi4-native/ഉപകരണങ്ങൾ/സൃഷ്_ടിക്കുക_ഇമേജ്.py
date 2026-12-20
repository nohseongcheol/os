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
from നടപ്പാക്കുക_കമാന്_ഡ് import പ്രൊജക്റ്റ്_ചെയ്യുക_വർഗ്ഗമൂലം
from COSL배포 import బైండ్_చేయి_അവസാനബിന്ദു


def 해시계산(വഴി):
    മൂല്യം = hashlib.sha256()
    with വഴി.open('rb') as ഫയല്_എന്_ട്രി:
        for ഡാറ്റാ_തടയുക in iter(lambda: ഫയല്_എന്_ട്രി.read(1024 * 1024), b''): മൂല്യം.update(ഡാറ്റാ_തടയുക)
    return മൂല്യം.hexdigest()


def നടപ്പിലാക്കുക():
    പാഴ്_സർ_48ee4b1b = argparse.ArgumentParser(description=__doc__)
    പാഴ്_സർ_48ee4b1b.add_argument('--resolution', choices=('640x480', '1280x720', '1920x1080'), default='640x480', help='SD 부팅 HDMI/프레임버퍼 വലിപ്പം')
    റെസലൂഷന്_മൂല്യം = പാഴ്_സർ_48ee4b1b.parse_args().resolution
    വീതി, ഉയരം = map(int, റെസലൂഷന്_മൂല്യം.split('x'))
    화면무리, 화면방식 = {'640x480': (2, 4), '1280x720': (1, 4), '1920x1080': (1, 16)}[റെസലൂഷന്_മൂല്യം]
    기초제어프로그램 = പ്രൊജക്റ്റ്_ചെയ്യുക_വർഗ്ഗമൂലം / 'vendor/pi4-firmware.tar.gz'
    예상결과 = 기초제어프로그램.with_name(기초제어프로그램.name + '.sha256')
    ലൈസൻസ് = പ്രൊജക്റ്റ്_ചെയ്യുക_വർഗ്ഗമൂലം / 'vendor/LICENCE.broadcom'
    if not 기초제어프로그램.is_file() or not 예상결과.is_file():
        raise SystemExit('공식 Pi 부팅 펌웨어 സംഘം_മൂല്യം 필요: ' + str(기초제어프로그램))
    if 해시계산(기초제어프로그램) != 예상결과.read_text().split()[0]:
        raise SystemExit('펌웨어 സംഘം_മൂല്യം SHA256 불일치')
    if not ലൈസൻസ്.is_file():
        raise SystemExit('부팅 펌웨어 라이선스 ഫയല് 없음: ' + str(ലൈസൻസ്))
    배포경로 = പ്രൊജക്റ്റ്_ചെയ്യുക_വർഗ്ഗമൂലം / 'dist'
    배포경로.mkdir(exist_ok=True)
    재연결꾸러미 = బైండ్_చేయి_അവസാനബിന്ദു()
    총량, നടപ്പിലാക്കുക = 128 * 1024 * 1024, 2048
    섹터개수 = 총량 // 512 - നടപ്പിലാക്കുക
    with tempfile.TemporaryDirectory(prefix='image-', dir=str(പ്രൊജക്റ്റ്_ചെയ്യുക_വർഗ്ഗമൂലം / 'build')) as 작업경로:
        വേദി_മൂല്യം = Path(작업경로)
        부팅경로 = വേദി_മൂല്യം / 'boot'
        (부팅경로 / 'overlays').mkdir(parents=True)
        ഫയല്_ലിസ്റ്റ് = ['start4.elf', 'fixup4.dat', 'bcm2711-rpi-4-b.dtb', 'overlays/disable-bt.dtbo']
        with tarfile.open(str(기초제어프로그램)) as ശേഖരം:
            for പേരു് in ഫയല്_ലിസ്റ്റ്:
                അംഗം = ശേഖരം.getmember('./' + പേരു്)
                if not അംഗം.isfile(): raise SystemExit('펌웨어에 일반 파일이 아님: ' + പേരു്)
                with ശേഖരം.extractfile(അംഗം) as 원본주소, (부팅경로 / പേരു്).open('wb') as ഉദ്ദിഷ്ടസ്ഥാനം_മൂല്യം_പദവി:
                    shutil.copyfileobj(원본주소, ഉദ്ദിഷ്ടസ്ഥാനം_മൂല്യം_പദവി)
        shutil.copyfile(str(പ്രൊജക്റ്റ്_ചെയ്യുക_വർഗ്ഗമൂലം / 'build/kernel8.img'), str(부팅경로 / 'kernel8.img'))
        സജ്ജീകരണം = (പ്രൊജക്റ്റ്_ചെയ്യുക_വർഗ്ഗമൂലം / '부팅/config.txt').read_text()
        സജ്ജീകരണം = സജ്ജീകരണം.replace('hdmi_group=2', 'hdmi_group=' + str(화면무리)).replace('hdmi_mode=4', 'hdmi_mode=' + str(화면방식))
        സജ്ജീകരണം = സജ്ജീകരണം.replace('framebuffer_width=640', 'framebuffer_width=' + str(വീതി)).replace('framebuffer_height=480', 'framebuffer_height=' + str(ഉയരം))
        (부팅경로 / 'config.txt').write_text(സജ്ജീകരണം)
        shutil.copyfile(str(ലൈസൻസ്), str(부팅경로 / 'LICENCE.broadcom'))
        shutil.copyfile(str(പ്രൊജക്റ്റ്_ചെയ്യുക_വർഗ്ഗമൂലം / 'vendor/LICENSE.micropython'), str(부팅경로 / 'LICENSE.micropython'))
        for പേരു് in ('LICENSE', 'THIRD_PARTY_NOTICES.md'):
            shutil.copyfile(str(പ്രൊജക്റ്റ്_ചെയ്യുക_വർഗ്ഗമൂലം.parents[1] / പേരു്), str(부팅경로 / പേരു്))
        shutil.copyfile(str(재연결꾸러미), str(부팅경로 / 재연결꾸러미.name))
        for 원본자료, പേരു് in ((പ്രൊജക്റ്റ്_ചെയ്യുക_വർഗ്ഗമൂലം/'vendor/lwip/COPYING','LICENSE.lwip'),
                             (പ്രൊജക്റ്റ്_ചെയ്യുക_വർഗ്ഗമൂലം/'vendor/libassh/COPYING','LICENSE.libassh'),
                             (പ്രൊജക്റ്റ്_ചെയ്യുക_വർഗ്ഗമൂലം/'vendor/bearssl/LICENSE.txt','LICENSE.bearssl'),
                             (പ്രൊജക്റ്റ്_ചെയ്യുക_വർഗ്ഗമൂലം/'vendor/LICENSE.genet','LICENSE.genet'),
                             (പ്രൊജക്റ്റ്_ചെയ്യുക_വർഗ്ഗമൂലം/'vendor/tinycc/COPYING','LICENSE.tinycc'),
                             (പ്രൊജക്റ്റ്_ചെയ്യുക_വർഗ്ഗമൂലം/'vendor/uzlib/uzlib.h','LICENSE.uzlib'),
                             (പ്രൊജക്റ്റ്_ചെയ്യുക_വർഗ്ഗമൂലം/'vendor/LICENSE.libgcc-runtime','LICENSE.libgcc-runtime'),
                             (പ്രൊജക്റ്റ്_ചെയ്യുക_വർഗ്ഗമൂലം/'vendor/LICENSE.gcc-gpl3','LICENSE.gcc-gpl3')):
            shutil.copyfile(str(원본자료), str(부팅경로/പേരു്))
        for പേരു് in ('LICENSE.fonts-noto-cjk', 'LICENSE.fonts-dejavu-core', 'terminal-font.json'):
            shutil.copyfile(str(പ്രൊജക്റ്റ്_ചെയ്യുക_വർഗ്ഗമൂലം / 'vendor' / പേരു്), str(부팅경로 / പേരു്))
        (부팅경로 / 'README.txt').write_text('JKOROS own Java AOT kernel for Raspberry Pi 4.\n'
            'COSL commercial terms apply to author-owned code; third-party terms take precedence.\n'
            'LGPL libassh/TinyCC sources and relink material: jkoros-native-relink.tar.gz (included).\n'
            'This product includes software developed by Bill Paul.\n'
            'Guest subset javac/JVM/JAR, jaot static-subset native compiler, TinyCC, MicroPython, ELF64/C++.\n'
            'Guest lwIP TCP/UDP/ARP, Pi4 GENET + DHCP (physical hardware untested), QEMU UART1 SLIP. No Wi-Fi.\n'
            'Native SSH :22 and VNC :5900 auto-start. Separate device passwords: build/remote/access.json on build PC.\n'
            'QEMU: python3 ഉപകരണങ്ങൾ/നടപ്പാക്കുക_കമാന്_ഡ്.py --remote --network-host 0.0.0.0; SSH :2222, VNC :5903.\n'
            'SSH shares the kernel console. VNC pixels are not encrypted. No RDP/SFTP/SSH forwarding.\n'
            'ELF names need no suffix; run --linux FILE opts into limited static ARM64 Linux syscall ABI.\n'
            'No Linux kernel/full OpenJDK/CPython/full Swing. UART 115200 8N1. Commands: help, vi FILE, terminal, gui.\n'
            'QEMU GUI + network: python3 ഉപകരണങ്ങൾ/നടപ്പാക്കുക_കമാന്_ഡ്.py --desktop --network --resolution 1920x1080; Remmina VNC 127.0.0.1:5902.\n'
            'Guest ftpd start: localhost FTP 2121. Korean examples: example java | example c | example python.\n'
            'All 13 examples are ready at boot in /example/java, /example/c and /example/python (64 RAM files).\n'
            'Remmina Hangul: F9 / Shift+Space / Hangul key toggles EN/KO two-set input. Guest help ko.\n'
            'RAM files are volatile. See platforms/rpi4-native/readme_ഫയല്_eb81d7d9.md.\n')
        വിഭജനം_ഫയല് = വേദി_മൂല്യം / 'boot.fat'
        with വിഭജനം_ഫയല്.open('wb') as ഫയല്_എന്_ട്രി: ഫയല്_എന്_ട്രി.truncate(섹터개수 * 512)
        subprocess.check_call(['mkfs.vfat', '-F', '32', '-h', str(നടപ്പിലാക്കുക), '-n', 'JKJAVA', str(വിഭജനം_ഫയല്)])
        subprocess.check_call(['mcopy', '-i', str(വിഭജനം_ഫയല്), '-s'] + [str(ഡാറ്റാ_പദവി) for ഡാറ്റാ_പദവി in sorted(부팅경로.iterdir())] + ['::/'])
        # 이미지에서 꺼낸 커널이 ബിൽഡ്_సిస్టమ్ 결과와 같은지 확인한다.
        추출자료 = വേദി_മൂല്യം / 'checked-kernel.img'
        subprocess.check_call(['mcopy', '-i', str(വിഭജനം_ഫയല്), '::/kernel8.img', str(추출자료)])
        if 해시계산(추출자료) != 해시계산(പ്രൊജക്റ്റ്_ചെയ്യുക_വർഗ്ഗമൂലം / 'build/kernel8.img'):
            raise SystemExit('FAT 이미지에서 읽은 കെര്_ണല്_മൂല്യം SHA256 불일치')
        ഇമേജ് = വേദി_മൂല്യം / 'jkoros-native-rpi4.img'
        주부트기록 = bytearray(512)
        주부트기록[446:462] = struct.pack('<B3sB3sII', 0x80, b'\xfe\xff\xff', 0x0c, b'\xfe\xff\xff', നടപ്പിലാക്കുക, 섹터개수)
        주부트기록[510:512] = b'\x55\xaa'
        with ഇമേജ്.open('wb') as അളവ്_ഡാറ്റാ:
            അളവ്_ഡാറ്റാ.truncate(총량); അളവ്_ഡാറ്റാ.write(주부트기록); അളവ്_ഡാറ്റാ.seek(നടപ്പിലാക്കുക * 512)
            with വിഭജനം_ഫയല്.open('rb') as 원본주소: shutil.copyfileobj(원본주소, അളവ്_ഡാറ്റാ)
        ബണ്ടിൽ_ആവിഷ്കാരം = {'target': 'Pi4 own Java kernel, protected user execution', 'linux': False,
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
                    'framebuffer_resolution': [വീതി, ഉയരം], 'framebuffer_format': 'RGB32',
                    'vi': 'EL0 vi command subset', 'cooperative_user_sessions': 4, 'full_swing': False,
                    'shell': 'directories, scripts, variables, sequential 16 KiB pipes, redirects',
                    'qemu_input': 'host VNC-to-UART bridge', 'native_usb_input': False,
                    'qemu_desktop_and_network': True, 'korean_examples': ['java', 'c', 'python'],
                    'example_count': 13, 'example_sources': 'jkoros/example',
                    'examples_ready_at_boot': True, 'ram_file_slots': 64,
                    'vnc_hangul_input': 'two-set, F9 / Shift+Space / Hangul key, EN/KO title indicator',
                    'physical_board_tested': False, 'data_persistence': False,
                    'source_archive': 기초제어프로그램.name, 'source_sha256': 해시계산(기초제어프로그램),
                    'image_sha256': 해시계산(ഇമേജ്), 'boot_files': {}}
        for ഡാറ്റാ_പദവി in sorted(부팅경로.rglob('*')):
            if ഡാറ്റാ_പദവി.is_file(): ബണ്ടിൽ_ആവിഷ്കാരം['boot_files'][str(ഡാറ്റാ_പദവി.relative_to(부팅경로))] = 해시계산(ഡാറ്റാ_പദവി)
        # 네이티브 산출물 이름으로만 교체: 기존 Linux ബിൽഡ്_ഇമേജ്/ഉപയോക്താവ് 디스크는 건드리지 않는다.
        os.replace(str(ഇമേജ്), str(배포경로 / ഇമേജ്.name))
        압축기준 = വേദി_മൂല്യം / 'jkoros-native-rpi4-boot'
        shutil.make_archive(str(압축기준), 'zip', str(부팅경로))
        os.replace(str(압축기준) + '.zip', str(배포경로 / 'jkoros-native-rpi4-boot.zip'))
        (배포경로 / 'manifest.json').write_text(json.dumps(ബണ്ടിൽ_ആവിഷ്കാരം, indent=2) + '\n')
    print('സൃഷ്_ടിക്കുക:', 배포경로 / 'jkoros-native-rpi4.img')
    print('വാസ്തവമായ_ഡാറ്റാ Pi4 펌웨어 부팅은 아직 미검증. QEMU는 kernel8.img를 직접 적재합니다.')


if __name__ == '__main__':
    നടപ്പിലാക്കുക()
