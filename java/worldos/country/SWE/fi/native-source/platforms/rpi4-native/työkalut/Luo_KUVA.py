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
from Suorita_komento import aloite_juuri
from COSL배포 import BIND_päätepiste


def 해시계산(polku_2):
    ARVO = hashlib.sha256()
    with polku_2.open('rb') as Tiedosto_merkintä:
        for tietolohko in iter(lambda: Tiedosto_merkintä.read(1024 * 1024), b''): ARVO.update(tietolohko)
    return ARVO.hexdigest()


def Suorita_2():
    jäsennin_48ee4b1b = argparse.ArgumentParser(description=__doc__)
    jäsennin_48ee4b1b.add_argument('--resolution', choices=('640x480', '1280x720', '1920x1080'), default='640x480', help='SD koneen_käynnistys HDMI/프레임버퍼 Koko')
    tarkkuus_ARVO = jäsennin_48ee4b1b.parse_args().resolution
    leveys, korkeus = map(int, tarkkuus_ARVO.split('x'))
    화면무리, 화면방식 = {'640x480': (2, 4), '1280x720': (1, 4), '1920x1080': (1, 16)}[tarkkuus_ARVO]
    laiteohjelmisto_ARVO = aloite_juuri / 'vendor/pi4-firmware.tar.gz'
    예상결과 = laiteohjelmisto_ARVO.with_name(laiteohjelmisto_ARVO.name + '.sha256')
    lisenssi = aloite_juuri / 'vendor/LICENCE.broadcom'
    if not laiteohjelmisto_ARVO.is_file() or not 예상결과.is_file():
        raise SystemExit('공식 Pi koneen_käynnistys 펌웨어 Ryhmä_ARVO 필요: ' + str(laiteohjelmisto_ARVO))
    if 해시계산(laiteohjelmisto_ARVO) != 예상결과.read_text().split()[0]:
        raise SystemExit('펌웨어 Ryhmä_ARVO SHA256 불일치')
    if not lisenssi.is_file():
        raise SystemExit('koneen_käynnistys 펌웨어 라이선스 tiedoston_nimi 없음: ' + str(lisenssi))
    jakelu_polku = aloite_juuri / 'dist'
    jakelu_polku.mkdir(exist_ok=True)
    재연결꾸러미 = BIND_päätepiste()
    summa_kapasiteetti, Suorita_2 = 128 * 1024 * 1024, 2048
    섹터개수 = summa_kapasiteetti // 512 - Suorita_2
    with tempfile.TemporaryDirectory(prefix='image-', dir=str(aloite_juuri / 'build')) as 작업경로:
        vaihe_ARVO = Path(작업경로)
        부팅경로 = vaihe_ARVO / 'boot'
        (부팅경로 / 'overlays').mkdir(parents=True)
        tiedostoluettelo = ['start4.elf', 'fixup4.dat', 'bcm2711-rpi-4-b.dtb', 'overlays/disable-bt.dtbo']
        with tarfile.open(str(laiteohjelmisto_ARVO)) as Arkisto:
            for Nimi in tiedostoluettelo:
                jäsen = Arkisto.getmember('./' + Nimi)
                if not jäsen.isfile(): raise SystemExit('펌웨어에 일반 파일이 아님: ' + Nimi)
                with Arkisto.extractfile(jäsen) as 원본주소, (부팅경로 / Nimi).open('wb') as kohde_ARVO_toimi:
                    shutil.copyfileobj(원본주소, kohde_ARVO_toimi)
        shutil.copyfile(str(aloite_juuri / 'build/kernel8.img'), str(부팅경로 / 'kernel8.img'))
        Asetukset = (aloite_juuri / 'koneen_käynnistys/config.txt').read_text()
        Asetukset = Asetukset.replace('hdmi_group=2', 'hdmi_group=' + str(화면무리)).replace('hdmi_mode=4', 'hdmi_mode=' + str(화면방식))
        Asetukset = Asetukset.replace('framebuffer_width=640', 'framebuffer_width=' + str(leveys)).replace('framebuffer_height=480', 'framebuffer_height=' + str(korkeus))
        (부팅경로 / 'config.txt').write_text(Asetukset)
        shutil.copyfile(str(lisenssi), str(부팅경로 / 'LICENCE.broadcom'))
        shutil.copyfile(str(aloite_juuri / 'vendor/LICENSE.micropython'), str(부팅경로 / 'LICENSE.micropython'))
        for Nimi in ('LICENSE', 'THIRD_PARTY_NOTICES.md'):
            shutil.copyfile(str(aloite_juuri.parents[1] / Nimi), str(부팅경로 / Nimi))
        shutil.copyfile(str(재연결꾸러미), str(부팅경로 / 재연결꾸러미.name))
        for 원본자료, Nimi in ((aloite_juuri/'vendor/lwip/COPYING','LICENSE.lwip'),
                             (aloite_juuri/'vendor/libassh/COPYING','LICENSE.libassh'),
                             (aloite_juuri/'vendor/bearssl/LICENSE.txt','LICENSE.bearssl'),
                             (aloite_juuri/'vendor/LICENSE.genet','LICENSE.genet'),
                             (aloite_juuri/'vendor/tinycc/COPYING','LICENSE.tinycc'),
                             (aloite_juuri/'vendor/uzlib/uzlib.h','LICENSE.uzlib'),
                             (aloite_juuri/'vendor/LICENSE.libgcc-runtime','LICENSE.libgcc-runtime'),
                             (aloite_juuri/'vendor/LICENSE.gcc-gpl3','LICENSE.gcc-gpl3')):
            shutil.copyfile(str(원본자료), str(부팅경로/Nimi))
        for Nimi in ('LICENSE.fonts-noto-cjk', 'LICENSE.fonts-dejavu-core', 'terminal-font.json'):
            shutil.copyfile(str(aloite_juuri / 'vendor' / Nimi), str(부팅경로 / Nimi))
        (부팅경로 / 'README.txt').write_text('JKOROS own Java AOT kernel for Raspberry Pi 4.\n'
            'COSL commercial terms apply to author-owned code; third-party terms take precedence.\n'
            'LGPL libassh/TinyCC sources and relink material: jkoros-native-relink.tar.gz (included).\n'
            'This product includes software developed by Bill Paul.\n'
            'Guest subset javac/JVM/JAR, jaot static-subset native compiler, TinyCC, MicroPython, ELF64/C++.\n'
            'Guest lwIP TCP/UDP/ARP, Pi4 GENET + DHCP (physical hardware untested), QEMU UART1 SLIP. No Wi-Fi.\n'
            'Native SSH :22 and VNC :5900 auto-start. Separate device passwords: build/remote/access.json on build PC.\n'
            'QEMU: python3 työkalut/Suorita_komento.py --remote --network-host 0.0.0.0; SSH :2222, VNC :5903.\n'
            'SSH shares the kernel console. VNC pixels are not encrypted. No RDP/SFTP/SSH forwarding.\n'
            'ELF names need no suffix; run --linux FILE opts into limited static ARM64 Linux syscall ABI.\n'
            'No Linux kernel/full OpenJDK/CPython/full Swing. UART 115200 8N1. Commands: help, vi FILE, terminal, gui.\n'
            'QEMU GUI + network: python3 työkalut/Suorita_komento.py --desktop --network --resolution 1920x1080; Remmina VNC 127.0.0.1:5902.\n'
            'Guest ftpd start: localhost FTP 2121. Korean examples: example java | example c | example python.\n'
            'All 13 examples are ready at boot in /example/java, /example/c and /example/python (64 RAM files).\n'
            'Remmina Hangul: F9 / Shift+Space / Hangul key toggles EN/KO two-set input. Guest help ko.\n'
            'RAM files are volatile. See platforms/rpi4-native/Lueminut_eb81d7d9.md.\n')
        osio_Tiedosto = vaihe_ARVO / 'boot.fat'
        with osio_Tiedosto.open('wb') as Tiedosto_merkintä: Tiedosto_merkintä.truncate(섹터개수 * 512)
        subprocess.check_call(['mkfs.vfat', '-F', '32', '-h', str(Suorita_2), '-n', 'JKJAVA', str(osio_Tiedosto)])
        subprocess.check_call(['mcopy', '-i', str(osio_Tiedosto), '-s'] + [str(data_toimi) for data_toimi in sorted(부팅경로.iterdir())] + ['::/'])
        # 이미지에서 꺼낸 커널이 kääntää_Järjestelmä 결과와 같은지 확인한다.
        추출자료 = vaihe_ARVO / 'checked-kernel.img'
        subprocess.check_call(['mcopy', '-i', str(osio_Tiedosto), '::/kernel8.img', str(추출자료)])
        if 해시계산(추출자료) != 해시계산(aloite_juuri / 'build/kernel8.img'):
            raise SystemExit('FAT 이미지에서 읽은 ydin_ARVO SHA256 불일치')
        KUVA = vaihe_ARVO / 'jkoros-native-rpi4.img'
        pääkäynnistystietue = bytearray(512)
        pääkäynnistystietue[446:462] = struct.pack('<B3sB3sII', 0x80, b'\xfe\xff\xff', 0x0c, b'\xfe\xff\xff', Suorita_2, 섹터개수)
        pääkäynnistystietue[510:512] = b'\x55\xaa'
        with KUVA.open('wb') as KR_data:
            KR_data.truncate(summa_kapasiteetti); KR_data.write(pääkäynnistystietue); KR_data.seek(Suorita_2 * 512)
            with osio_Tiedosto.open('rb') as 원본주소: shutil.copyfileobj(원본주소, KR_data)
        nippu_kokoonpanotiedot = {'target': 'Pi4 own Java kernel, protected user execution', 'linux': False,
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
                    'java_gui_example': '/example/java/Ikkunaesimerkki.java; run: java Ikkunaesimerkki',
                    'framebuffer_resolution': [leveys, korkeus], 'framebuffer_format': 'RGB32',
                    'vi': 'EL0 vi command subset', 'cooperative_user_sessions': 4, 'full_swing': False,
                    'shell': 'directories, scripts, variables, sequential 16 KiB pipes, redirects',
                    'qemu_input': 'host VNC-to-UART bridge', 'native_usb_input': False,
                    'qemu_desktop_and_network': True, 'korean_examples': ['java', 'c', 'python'],
                    'example_count': 13, 'example_sources': 'jkoros/example',
                    'examples_ready_at_boot': True, 'ram_file_slots': 64,
                    'vnc_hangul_input': 'two-set, F9 / Shift+Space / Hangul key, EN/KO title indicator',
                    'physical_board_tested': False, 'data_persistence': False,
                    'source_archive': laiteohjelmisto_ARVO.name, 'source_sha256': 해시계산(laiteohjelmisto_ARVO),
                    'image_sha256': 해시계산(KUVA), 'boot_files': {}}
        for data_toimi in sorted(부팅경로.rglob('*')):
            if data_toimi.is_file(): nippu_kokoonpanotiedot['boot_files'][str(data_toimi.relative_to(부팅경로))] = 해시계산(data_toimi)
        # 네이티브 산출물 이름으로만 교체: 기존 Linux kääntää_KUVA/käyttäjätila 디스크는 건드리지 않는다.
        os.replace(str(KUVA), str(jakelu_polku / KUVA.name))
        Arkisto_PERUS = vaihe_ARVO / 'jkoros-native-rpi4-boot'
        shutil.make_archive(str(Arkisto_PERUS), 'zip', str(부팅경로))
        os.replace(str(Arkisto_PERUS) + '.zip', str(jakelu_polku / 'jkoros-native-rpi4-boot.zip'))
        (jakelu_polku / 'manifest.json').write_text(json.dumps(nippu_kokoonpanotiedot, indent=2) + '\n')
    print('generoida:', jakelu_polku / 'jkoros-native-rpi4.img')
    print('todellinen_data Pi4 펌웨어 부팅은 아직 미검증. QEMU는 kernel8.img를 직접 적재합니다.')


if __name__ == '__main__':
    Suorita_2()
