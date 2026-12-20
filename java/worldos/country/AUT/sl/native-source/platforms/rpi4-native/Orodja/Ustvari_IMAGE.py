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
from Izvedi_ukaz import pobuda_koren
from COSL배포 import BIND_končna_točka


def 해시계산(POT):
    VALUE = hashlib.sha256()
    with POT.open('rb') as Datoteka_vnos:
        for blok_podatkov in iter(lambda: Datoteka_vnos.read(1024 * 1024), b''): VALUE.update(blok_podatkov)
    return VALUE.hexdigest()


def Zaženi():
    razčlenjevalnik_48ee4b1b = argparse.ArgumentParser(description=__doc__)
    razčlenjevalnik_48ee4b1b.add_argument('--resolution', choices=('640x480', '1280x720', '1920x1080'), default='640x480', help='SD 부팅 HDMI/프레임버퍼 Velikost')
    ločljivost_VALUE = razčlenjevalnik_48ee4b1b.parse_args().resolution
    širina, višina_VALUE = map(int, ločljivost_VALUE.split('x'))
    화면무리, 화면방식 = {'640x480': (2, 4), '1280x720': (1, 4), '1920x1080': (1, 16)}[ločljivost_VALUE]
    vdelana_programska_oprema_VALUE = pobuda_koren / 'vendor/pi4-firmware.tar.gz'
    예상결과 = vdelana_programska_oprema_VALUE.with_name(vdelana_programska_oprema_VALUE.name + '.sha256')
    licenca = pobuda_koren / 'vendor/LICENCE.broadcom'
    if not vdelana_programska_oprema_VALUE.is_file() or not 예상결과.is_file():
        raise SystemExit('공식 Pi 부팅 펌웨어 Skupina_VALUE 필요: ' + str(vdelana_programska_oprema_VALUE))
    if 해시계산(vdelana_programska_oprema_VALUE) != 예상결과.read_text().split()[0]:
        raise SystemExit('펌웨어 Skupina_VALUE SHA256 불일치')
    if not licenca.is_file():
        raise SystemExit('부팅 펌웨어 라이선스 Datoteka 없음: ' + str(licenca))
    배포경로 = pobuda_koren / 'dist'
    배포경로.mkdir(exist_ok=True)
    재연결꾸러미 = BIND_končna_točka()
    skupaj_zmogljivost, Zaženi = 128 * 1024 * 1024, 2048
    섹터개수 = skupaj_zmogljivost // 512 - Zaženi
    with tempfile.TemporaryDirectory(prefix='image-', dir=str(pobuda_koren / 'build')) as 작업경로:
        območje_VALUE_29ee1bb7 = Path(작업경로)
        부팅경로 = območje_VALUE_29ee1bb7 / 'boot'
        (부팅경로 / 'overlays').mkdir(parents=True)
        Datoteka_Seznam = ['start4.elf', 'fixup4.dat', 'bcm2711-rpi-4-b.dtb', 'overlays/disable-bt.dtbo']
        with tarfile.open(str(vdelana_programska_oprema_VALUE)) as Arhiv:
            for Ime in Datoteka_Seznam:
                član = Arhiv.getmember('./' + Ime)
                if not član.isfile(): raise SystemExit('펌웨어에 일반 파일이 아님: ' + Ime)
                with Arhiv.extractfile(član) as 원본주소, (부팅경로 / Ime).open('wb') as cilj_VALUE_položaj:
                    shutil.copyfileobj(원본주소, cilj_VALUE_položaj)
        shutil.copyfile(str(pobuda_koren / 'build/kernel8.img'), str(부팅경로 / 'kernel8.img'))
        Nastavitve = (pobuda_koren / '부팅/config.txt').read_text()
        Nastavitve = Nastavitve.replace('hdmi_group=2', 'hdmi_group=' + str(화면무리)).replace('hdmi_mode=4', 'hdmi_mode=' + str(화면방식))
        Nastavitve = Nastavitve.replace('framebuffer_width=640', 'framebuffer_width=' + str(širina)).replace('framebuffer_height=480', 'framebuffer_height=' + str(višina_VALUE))
        (부팅경로 / 'config.txt').write_text(Nastavitve)
        shutil.copyfile(str(licenca), str(부팅경로 / 'LICENCE.broadcom'))
        shutil.copyfile(str(pobuda_koren / 'vendor/LICENSE.micropython'), str(부팅경로 / 'LICENSE.micropython'))
        for Ime in ('LICENSE', 'THIRD_PARTY_NOTICES.md'):
            shutil.copyfile(str(pobuda_koren.parents[1] / Ime), str(부팅경로 / Ime))
        shutil.copyfile(str(재연결꾸러미), str(부팅경로 / 재연결꾸러미.name))
        for 원본자료, Ime in ((pobuda_koren/'vendor/lwip/COPYING','LICENSE.lwip'),
                             (pobuda_koren/'vendor/libassh/COPYING','LICENSE.libassh'),
                             (pobuda_koren/'vendor/bearssl/LICENSE.txt','LICENSE.bearssl'),
                             (pobuda_koren/'vendor/LICENSE.genet','LICENSE.genet'),
                             (pobuda_koren/'vendor/tinycc/COPYING','LICENSE.tinycc'),
                             (pobuda_koren/'vendor/uzlib/uzlib.h','LICENSE.uzlib'),
                             (pobuda_koren/'vendor/LICENSE.libgcc-runtime','LICENSE.libgcc-runtime'),
                             (pobuda_koren/'vendor/LICENSE.gcc-gpl3','LICENSE.gcc-gpl3')):
            shutil.copyfile(str(원본자료), str(부팅경로/Ime))
        for Ime in ('LICENSE.fonts-noto-cjk', 'LICENSE.fonts-dejavu-core', 'terminal-font.json'):
            shutil.copyfile(str(pobuda_koren / 'vendor' / Ime), str(부팅경로 / Ime))
        (부팅경로 / 'README.txt').write_text('JKOROS own Java AOT kernel for Raspberry Pi 4.\n'
            'COSL commercial terms apply to author-owned code; third-party terms take precedence.\n'
            'LGPL libassh/TinyCC sources and relink material: jkoros-native-relink.tar.gz (included).\n'
            'This product includes software developed by Bill Paul.\n'
            'Guest subset javac/JVM/JAR, jaot static-subset native compiler, TinyCC, MicroPython, ELF64/C++.\n'
            'Guest lwIP TCP/UDP/ARP, Pi4 GENET + DHCP (physical hardware untested), QEMU UART1 SLIP. No Wi-Fi.\n'
            'Native SSH :22 and VNC :5900 auto-start. Separate device passwords: build/remote/access.json on build PC.\n'
            'QEMU: python3 Orodja/Izvedi_ukaz.py --remote --network-host 0.0.0.0; SSH :2222, VNC :5903.\n'
            'SSH shares the kernel console. VNC pixels are not encrypted. No RDP/SFTP/SSH forwarding.\n'
            'ELF names need no suffix; run --linux FILE opts into limited static ARM64 Linux syscall ABI.\n'
            'No Linux kernel/full OpenJDK/CPython/full Swing. UART 115200 8N1. Commands: help, vi FILE, terminal, gui.\n'
            'QEMU GUI + network: python3 Orodja/Izvedi_ukaz.py --desktop --network --resolution 1920x1080; Remmina VNC 127.0.0.1:5902.\n'
            'Guest ftpd start: localhost FTP 2121. Korean examples: example java | example c | example python.\n'
            'All 13 examples are ready at boot in /example/java, /example/c and /example/python (64 RAM files).\n'
            'Remmina Hangul: F9 / Shift+Space / Hangul key toggles EN/KO two-set input. Guest help ko.\n'
            'RAM files are volatile. See platforms/rpi4-native/안내.md.\n')
        particija_Datoteka = območje_VALUE_29ee1bb7 / 'boot.fat'
        with particija_Datoteka.open('wb') as Datoteka_vnos: Datoteka_vnos.truncate(섹터개수 * 512)
        subprocess.check_call(['mkfs.vfat', '-F', '32', '-h', str(Zaženi), '-n', 'JKJAVA', str(particija_Datoteka)])
        subprocess.check_call(['mcopy', '-i', str(particija_Datoteka), '-s'] + [str(podatki_položaj) for podatki_položaj in sorted(부팅경로.iterdir())] + ['::/'])
        # 이미지에서 꺼낸 커널이 graditev_sistem 결과와 같은지 확인한다.
        추출자료 = območje_VALUE_29ee1bb7 / 'checked-kernel.img'
        subprocess.check_call(['mcopy', '-i', str(particija_Datoteka), '::/kernel8.img', str(추출자료)])
        if 해시계산(추출자료) != 해시계산(pobuda_koren / 'build/kernel8.img'):
            raise SystemExit('FAT 이미지에서 읽은 jedro_VALUE SHA256 불일치')
        IMAGE = območje_VALUE_29ee1bb7 / 'jkoros-native-rpi4.img'
        sektor_MBR = bytearray(512)
        sektor_MBR[446:462] = struct.pack('<B3sB3sII', 0x80, b'\xfe\xff\xff', 0x0c, b'\xfe\xff\xff', Zaženi, 섹터개수)
        sektor_MBR[510:512] = b'\x55\xaa'
        with IMAGE.open('wb') as KR_podatki:
            KR_podatki.truncate(skupaj_zmogljivost); KR_podatki.write(sektor_MBR); KR_podatki.seek(Zaženi * 512)
            with particija_Datoteka.open('rb') as 원본주소: shutil.copyfileobj(원본주소, KR_podatki)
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
                    'java_gui_example': '/example/java/PrimerOkna.java; run: java PrimerOkna',
                    'framebuffer_resolution': [širina, višina_VALUE], 'framebuffer_format': 'RGB32',
                    'vi': 'EL0 vi command subset', 'cooperative_user_sessions': 4, 'full_swing': False,
                    'shell': 'directories, scripts, variables, sequential 16 KiB pipes, redirects',
                    'qemu_input': 'host VNC-to-UART bridge', 'native_usb_input': False,
                    'qemu_desktop_and_network': True, 'korean_examples': ['java', 'c', 'python'],
                    'example_count': 13, 'example_sources': 'jkoros/example',
                    'examples_ready_at_boot': True, 'ram_file_slots': 64,
                    'vnc_hangul_input': 'two-set, F9 / Shift+Space / Hangul key, EN/KO title indicator',
                    'physical_board_tested': False, 'data_persistence': False,
                    'source_archive': vdelana_programska_oprema_VALUE.name, 'source_sha256': 해시계산(vdelana_programska_oprema_VALUE),
                    'image_sha256': 해시계산(IMAGE), 'boot_files': {}}
        for podatki_položaj in sorted(부팅경로.rglob('*')):
            if podatki_položaj.is_file(): 꾸러미명세['boot_files'][str(podatki_položaj.relative_to(부팅경로))] = 해시계산(podatki_položaj)
        # 네이티브 산출물 이름으로만 교체: 기존 Linux graditev_IMAGE/uporabnik 디스크는 건드리지 않는다.
        os.replace(str(IMAGE), str(배포경로 / IMAGE.name))
        Arhiv_BASE = območje_VALUE_29ee1bb7 / 'jkoros-native-rpi4-boot'
        shutil.make_archive(str(Arhiv_BASE), 'zip', str(부팅경로))
        os.replace(str(Arhiv_BASE) + '.zip', str(배포경로 / 'jkoros-native-rpi4-boot.zip'))
        (배포경로 / 'manifest.json').write_text(json.dumps(꾸러미명세, indent=2) + '\n')
    print('ustvariti:', 배포경로 / 'jkoros-native-rpi4.img')
    print('dejanski_podatki Pi4 펌웨어 부팅은 아직 미검증. QEMU는 kernel8.img를 직접 적재합니다.')


if __name__ == '__main__':
    Zaženi()
