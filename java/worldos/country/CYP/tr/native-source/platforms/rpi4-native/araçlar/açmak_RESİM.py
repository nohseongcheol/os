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
from yürütmek_komut import işlem_kök
from COSLDağıtımı import BIND_uç_nokta


def özetiHesapla(yol):
    değer = hashlib.sha256()
    with yol.open('rb') as Dosya_girdi:
        for veri_bloğu in iter(lambda: Dosya_girdi.read(1024 * 1024), b''): değer.update(veri_bloğu)
    return değer.hexdigest()


def çalıştır():
    ayrıştırıcı_48ee4b1b = argparse.ArgumentParser(description=__doc__)
    ayrıştırıcı_48ee4b1b.add_argument('--resolution', choices=('640x480', '1280x720', '1920x1080'), default='640x480', help='SD makine_başlatma HDMI/프레임버퍼 Boyut')
    çözme_değer = ayrıştırıcı_48ee4b1b.parse_args().resolution
    genişliği, boyu = map(int, çözme_değer.split('x'))
    ekranGrubu, ekranKipi = {'640x480': (2, 4), '1280x720': (1, 4), '1920x1080': (1, 16)}[çözme_değer]
    üretici_yazılımı_değer = işlem_kök / 'vendor/pi4-firmware.tar.gz'
    beklenen = üretici_yazılımı_değer.with_name(üretici_yazılımı_değer.name + '.sha256')
    lisans = işlem_kök / 'vendor/LICENCE.broadcom'
    if not üretici_yazılımı_değer.is_file() or not beklenen.is_file():
        raise SystemExit('공식 Pi makine_başlatma 펌웨어 Grup_değer gerekenDeğer: ' + str(üretici_yazılımı_değer))
    if özetiHesapla(üretici_yazılımı_değer) != beklenen.read_text().split()[0]:
        raise SystemExit('펌웨어 Grup_değer SHA256 불일치')
    if not lisans.is_file():
        raise SystemExit('makine_başlatma 펌웨어 라이선스 dosya 없음: ' + str(lisans))
    dağıtım_yol = işlem_kök / 'dist'
    dağıtım_yol.mkdir(exist_ok=True)
    paketiYenidenBağla = BIND_uç_nokta()
    toplam_kapasite, çalıştır = 128 * 1024 * 1024, 2048
    sektörSayısı = toplam_kapasite // 512 - çalıştır
    with tempfile.TemporaryDirectory(prefix='image-', dir=str(işlem_kök / 'build')) as çalışmaYolu:
        aşama_değer = Path(çalışmaYolu)
        önyüklemeYolu = aşama_değer / 'boot'
        (önyüklemeYolu / 'overlays').mkdir(parents=True)
        dosya_listesi = ['start4.elf', 'fixup4.dat', 'bcm2711-rpi-4-b.dtb', 'overlays/disable-bt.dtbo']
        with tarfile.open(str(üretici_yazılımı_değer)) as Arşiv:
            for İsim in dosya_listesi:
                üye = Arşiv.getmember('./' + İsim)
                if not üye.isfile(): raise SystemExit('펌웨어에 일반 파일이 아님: ' + İsim)
                with Arşiv.extractfile(üye) as özgünAdres, (önyüklemeYolu / İsim).open('wb') as hedef_değer_konum:
                    shutil.copyfileobj(özgünAdres, hedef_değer_konum)
        shutil.copyfile(str(işlem_kök / 'build/kernel8.img'), str(önyüklemeYolu / 'kernel8.img'))
        Ayarlar = (işlem_kök / 'makine_başlatma/config.txt').read_text()
        Ayarlar = Ayarlar.replace('hdmi_group=2', 'hdmi_group=' + str(ekranGrubu)).replace('hdmi_mode=4', 'hdmi_mode=' + str(ekranKipi))
        Ayarlar = Ayarlar.replace('framebuffer_width=640', 'framebuffer_width=' + str(genişliği)).replace('framebuffer_height=480', 'framebuffer_height=' + str(boyu))
        (önyüklemeYolu / 'config.txt').write_text(Ayarlar)
        shutil.copyfile(str(lisans), str(önyüklemeYolu / 'LICENCE.broadcom'))
        shutil.copyfile(str(işlem_kök / 'vendor/LICENSE.micropython'), str(önyüklemeYolu / 'LICENSE.micropython'))
        for İsim in ('LICENSE', 'THIRD_PARTY_NOTICES.md'):
            shutil.copyfile(str(işlem_kök.parents[1] / İsim), str(önyüklemeYolu / İsim))
        shutil.copyfile(str(paketiYenidenBağla), str(önyüklemeYolu / paketiYenidenBağla.name))
        for özgünVeri, İsim in ((işlem_kök/'vendor/lwip/COPYING','LICENSE.lwip'),
                             (işlem_kök/'vendor/libassh/COPYING','LICENSE.libassh'),
                             (işlem_kök/'vendor/bearssl/LICENSE.txt','LICENSE.bearssl'),
                             (işlem_kök/'vendor/LICENSE.genet','LICENSE.genet'),
                             (işlem_kök/'vendor/tinycc/COPYING','LICENSE.tinycc'),
                             (işlem_kök/'vendor/uzlib/uzlib.h','LICENSE.uzlib'),
                             (işlem_kök/'vendor/LICENSE.libgcc-runtime','LICENSE.libgcc-runtime'),
                             (işlem_kök/'vendor/LICENSE.gcc-gpl3','LICENSE.gcc-gpl3')):
            shutil.copyfile(str(özgünVeri), str(önyüklemeYolu/İsim))
        for İsim in ('LICENSE.fonts-noto-cjk', 'LICENSE.fonts-dejavu-core', 'terminal-font.json'):
            shutil.copyfile(str(işlem_kök / 'vendor' / İsim), str(önyüklemeYolu / İsim))
        (önyüklemeYolu / 'README.txt').write_text('JKOROS own Java AOT kernel for Raspberry Pi 4.\n'
            'COSL commercial terms apply to author-owned code; third-party terms take precedence.\n'
            'LGPL libassh/TinyCC sources and relink material: jkoros-native-relink.tar.gz (included).\n'
            'This product includes software developed by Bill Paul.\n'
            'Guest subset javac/JVM/JAR, jaot static-subset native compiler, TinyCC, MicroPython, ELF64/C++.\n'
            'Guest lwIP TCP/UDP/ARP, Pi4 GENET + DHCP (physical hardware untested), QEMU UART1 SLIP. No Wi-Fi.\n'
            'Native SSH :22 and VNC :5900 auto-start. Separate device passwords: build/remote/access.json on build PC.\n'
            'QEMU: python3 araçlar/yürütmek_komut.py --remote --network-host 0.0.0.0; SSH :2222, VNC :5903.\n'
            'SSH shares the kernel console. VNC pixels are not encrypted. No RDP/SFTP/SSH forwarding.\n'
            'ELF names need no suffix; run --linux FILE opts into limited static ARM64 Linux syscall ABI.\n'
            'No Linux kernel/full OpenJDK/CPython/full Swing. UART 115200 8N1. Commands: help, vi FILE, terminal, gui.\n'
            'QEMU GUI + network: python3 araçlar/yürütmek_komut.py --desktop --network --resolution 1920x1080; Remmina VNC 127.0.0.1:5902.\n'
            'Guest ftpd start: localhost FTP 2121. Korean examples: example java | example c | example python.\n'
            'All 13 examples are ready at boot in /example/java, /example/c and /example/python (64 RAM files).\n'
            'Remmina Hangul: F9 / Shift+Space / Hangul key toggles EN/KO two-set input. Guest help ko.\n'
            'RAM files are volatile. See platforms/rpi4-native/BeniOku.md.\n')
        bölüm_Dosya = aşama_değer / 'boot.fat'
        with bölüm_Dosya.open('wb') as Dosya_girdi: Dosya_girdi.truncate(sektörSayısı * 512)
        subprocess.check_call(['mkfs.vfat', '-F', '32', '-h', str(çalıştır), '-n', 'JKJAVA', str(bölüm_Dosya)])
        subprocess.check_call(['mcopy', '-i', str(bölüm_Dosya), '-s'] + [str(veri_konum) for veri_konum in sorted(önyüklemeYolu.iterdir())] + ['::/'])
        # 이미지에서 꺼낸 커널이 oluştur 결과와 eşitMi 확인한다.
        ayıklanmış = aşama_değer / 'checked-kernel.img'
        subprocess.check_call(['mcopy', '-i', str(bölüm_Dosya), '::/kernel8.img', str(ayıklanmış)])
        if özetiHesapla(ayıklanmış) != özetiHesapla(işlem_kök / 'build/kernel8.img'):
            raise SystemExit('FAT 이미지에서 읽은 çekirdek_değer SHA256 불일치')
        RESİM = aşama_değer / 'jkoros-native-rpi4.img'
        ana_önyükleme_kaydı = bytearray(512)
        ana_önyükleme_kaydı[446:462] = struct.pack('<B3sB3sII', 0x80, b'\xfe\xff\xff', 0x0c, b'\xfe\xff\xff', çalıştır, sektörSayısı)
        ana_önyükleme_kaydı[510:512] = b'\x55\xaa'
        with RESİM.open('wb') as KR_veri:
            KR_veri.truncate(toplam_kapasite); KR_veri.write(ana_önyükleme_kaydı); KR_veri.seek(çalıştır * 512)
            with bölüm_Dosya.open('rb') as özgünAdres: shutil.copyfileobj(özgünAdres, KR_veri)
        paket_iş_bildirim = {'target': 'Pi4 own Java kernel, protected user execution', 'linux': False,
                    'license': 'COSL with third-party/LGPL carve-outs',
                    'relink_archive': paketiYenidenBağla.name, 'relink_sha256': özetiHesapla(paketiYenidenBağla),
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
                    'java_gui_example': '/example/java/PencereÖrneği.java; run: java PencereÖrneği',
                    'framebuffer_resolution': [genişliği, boyu], 'framebuffer_format': 'RGB32',
                    'vi': 'EL0 vi command subset', 'cooperative_user_sessions': 4, 'full_swing': False,
                    'shell': 'directories, scripts, variables, sequential 16 KiB pipes, redirects',
                    'qemu_input': 'host VNC-to-UART bridge', 'native_usb_input': False,
                    'qemu_desktop_and_network': True, 'korean_examples': ['java', 'c', 'python'],
                    'example_count': 13, 'example_sources': 'jkoros/example',
                    'examples_ready_at_boot': True, 'ram_file_slots': 64,
                    'vnc_hangul_input': 'two-set, F9 / Shift+Space / Hangul key, EN/KO title indicator',
                    'physical_board_tested': False, 'data_persistence': False,
                    'source_archive': üretici_yazılımı_değer.name, 'source_sha256': özetiHesapla(üretici_yazılımı_değer),
                    'image_sha256': özetiHesapla(RESİM), 'boot_files': {}}
        for veri_konum in sorted(önyüklemeYolu.rglob('*')):
            if veri_konum.is_file(): paket_iş_bildirim['boot_files'][str(veri_konum.relative_to(önyüklemeYolu))] = özetiHesapla(veri_konum)
        # 네이티브 산출물 이름으로만 교체: 기존 Linux BLD_RESİM/kullanıcı_alanı 디스크는 건드리지 않는다.
        os.replace(str(RESİM), str(dağıtım_yol / RESİM.name))
        Arşiv_TABAN = aşama_değer / 'jkoros-native-rpi4-boot'
        shutil.make_archive(str(Arşiv_TABAN), 'zip', str(önyüklemeYolu))
        os.replace(str(Arşiv_TABAN) + '.zip', str(dağıtım_yol / 'jkoros-native-rpi4-boot.zip'))
        (dağıtım_yol / 'manifest.json').write_text(json.dumps(paket_iş_bildirim, indent=2) + '\n')
    print('oluşturmak:', dağıtım_yol / 'jkoros-native-rpi4.img')
    print('fiili_veri Pi4 펌웨어 부팅은 아직 미검증. QEMU는 kernel8.img를 직접 적재합니다.')


if __name__ == '__main__':
    çalıştır()
