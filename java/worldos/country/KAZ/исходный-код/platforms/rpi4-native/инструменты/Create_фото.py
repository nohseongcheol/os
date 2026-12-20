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
from ВыполнитьСистемнуюКоманду import задача_корень
from РаспространениеCOSL import BIND_участник


def вычислитьХеш(путь):
    ЗНАЧЕН = hashlib.sha256()
    with путь.open('rb') as файл_ввод:
        for блок_данных in iter(lambda: файл_ввод.read(1024 * 1024), b''): ЗНАЧЕН.update(блок_данных)
    return ЗНАЧЕН.hexdigest()


def запустить():
    анализатор_48ee4b1b = argparse.ArgumentParser(description=__doc__)
    анализатор_48ee4b1b.add_argument('--resolution', choices=('640x480', '1280x720', '1920x1080'), default='640x480', help='SD запуск_машины HDMI/프레임버퍼 Размер')
    разрешение_ЗНАЧЕН = анализатор_48ee4b1b.parse_args().resolution
    ширина, высота = map(int, разрешение_ЗНАЧЕН.split('x'))
    экран_Группа, экран_МОДА = {'640x480': (2, 4), '1280x720': (1, 4), '1920x1080': (1, 16)}[разрешение_ЗНАЧЕН]
    встроенное_ПО_ЗНАЧЕН = задача_корень / 'vendor/pi4-firmware.tar.gz'
    ожидаемыйРезультат = встроенное_ПО_ЗНАЧЕН.with_name(встроенное_ПО_ЗНАЧЕН.name + '.sha256')
    лицензия = задача_корень / 'vendor/LICENCE.broadcom'
    if not встроенное_ПО_ЗНАЧЕН.is_file() or not ожидаемыйРезультат.is_file():
        raise SystemExit('공식 Pi запуск_машины 펌웨어 Группа_ЗНАЧЕН необходимоеЗначение: ' + str(встроенное_ПО_ЗНАЧЕН))
    if вычислитьХеш(встроенное_ПО_ЗНАЧЕН) != ожидаемыйРезультат.read_text().split()[0]:
        raise SystemExit('펌웨어 Группа_ЗНАЧЕН SHA256 불일치')
    if not лицензия.is_file():
        raise SystemExit('запуск_машины 펌웨어 라이선스 файл 없음: ' + str(лицензия))
    распределение_путь = задача_корень / 'dist'
    распределение_путь.mkdir(exist_ok=True)
    пересвязатьПакет = BIND_участник()
    итог_емкость, запустить = 128 * 1024 * 1024, 2048
    числоСекторов = итог_емкость // 512 - запустить
    with tempfile.TemporaryDirectory(prefix='image-', dir=str(задача_корень / 'build')) as рабочийПуть:
        этап_ЗНАЧЕН = Path(рабочийПуть)
        путьЗагрузки = этап_ЗНАЧЕН / 'boot'
        (путьЗагрузки / 'overlays').mkdir(parents=True)
        список_файлов = ['start4.elf', 'fixup4.dat', 'bcm2711-rpi-4-b.dtb', 'overlays/disable-bt.dtbo']
        with tarfile.open(str(встроенное_ПО_ЗНАЧЕН)) as Архив:
            for Название in список_файлов:
                член = Архив.getmember('./' + Название)
                if not член.isfile(): raise SystemExit('펌웨어에 일반 파일이 아님: ' + Название)
                with Архив.extractfile(член) as исходныйАдрес, (путьЗагрузки / Название).open('wb') as цель_ЗНАЧЕН_позиция:
                    shutil.copyfileobj(исходныйАдрес, цель_ЗНАЧЕН_позиция)
        shutil.copyfile(str(задача_корень / 'build/kernel8.img'), str(путьЗагрузки / 'kernel8.img'))
        Настройки = (задача_корень / 'запуск_машины/config.txt').read_text()
        Настройки = Настройки.replace('hdmi_group=2', 'hdmi_group=' + str(экран_Группа)).replace('hdmi_mode=4', 'hdmi_mode=' + str(экран_МОДА))
        Настройки = Настройки.replace('framebuffer_width=640', 'framebuffer_width=' + str(ширина)).replace('framebuffer_height=480', 'framebuffer_height=' + str(высота))
        (путьЗагрузки / 'config.txt').write_text(Настройки)
        shutil.copyfile(str(лицензия), str(путьЗагрузки / 'LICENCE.broadcom'))
        shutil.copyfile(str(задача_корень / 'vendor/LICENSE.micropython'), str(путьЗагрузки / 'LICENSE.micropython'))
        for Название in ('LICENSE', 'THIRD_PARTY_NOTICES.md'):
            shutil.copyfile(str(задача_корень.parents[1] / Название), str(путьЗагрузки / Название))
        shutil.copyfile(str(пересвязатьПакет), str(путьЗагрузки / пересвязатьПакет.name))
        for исходныеДанные, Название in ((задача_корень/'vendor/lwip/COPYING','LICENSE.lwip'),
                             (задача_корень/'vendor/libassh/COPYING','LICENSE.libassh'),
                             (задача_корень/'vendor/bearssl/LICENSE.txt','LICENSE.bearssl'),
                             (задача_корень/'vendor/LICENSE.genet','LICENSE.genet'),
                             (задача_корень/'vendor/tinycc/COPYING','LICENSE.tinycc'),
                             (задача_корень/'vendor/uzlib/uzlib.h','LICENSE.uzlib'),
                             (задача_корень/'vendor/LICENSE.libgcc-runtime','LICENSE.libgcc-runtime'),
                             (задача_корень/'vendor/LICENSE.gcc-gpl3','LICENSE.gcc-gpl3')):
            shutil.copyfile(str(исходныеДанные), str(путьЗагрузки/Название))
        for Название in ('LICENSE.fonts-noto-cjk', 'LICENSE.fonts-dejavu-core', 'terminal-font.json'):
            shutil.copyfile(str(задача_корень / 'vendor' / Название), str(путьЗагрузки / Название))
        (путьЗагрузки / 'README.txt').write_text('JKOROS own Java AOT kernel for Raspberry Pi 4.\n'
            'COSL commercial terms apply to author-owned code; third-party terms take precedence.\n'
            'LGPL libassh/TinyCC sources and relink material: jkoros-native-relink.tar.gz (included).\n'
            'This product includes software developed by Bill Paul.\n'
            'Guest subset javac/JVM/JAR, jaot static-subset native compiler, TinyCC, MicroPython, ELF64/C++.\n'
            'Guest lwIP TCP/UDP/ARP, Pi4 GENET + DHCP (physical hardware untested), QEMU UART1 SLIP. No Wi-Fi.\n'
            'Native SSH :22 and VNC :5900 auto-start. Separate device passwords: build/remote/access.json on build PC.\n'
            'QEMU: python3 инструменты/ВыполнитьСистемнуюКоманду.py --remote --network-host 0.0.0.0; SSH :2222, VNC :5903.\n'
            'SSH shares the kernel console. VNC pixels are not encrypted. No RDP/SFTP/SSH forwarding.\n'
            'ELF names need no suffix; run --linux FILE opts into limited static ARM64 Linux syscall ABI.\n'
            'No Linux kernel/full OpenJDK/CPython/full Swing. UART 115200 8N1. Commands: help, vi FILE, terminal, gui.\n'
            'QEMU GUI + network: python3 инструменты/ВыполнитьСистемнуюКоманду.py --desktop --network --resolution 1920x1080; Remmina VNC 127.0.0.1:5902.\n'
            'Guest ftpd start: localhost FTP 2121. Korean examples: example java | example c | example python.\n'
            'All 13 examples are ready at boot in /example/java, /example/c and /example/python (64 RAM files).\n'
            'Remmina Hangul: F9 / Shift+Space / Hangul key toggles EN/KO two-set input. Guest help ko.\n'
            'RAM files are volatile. See platforms/rpi4-native/файл_сведений_eb81d7d9.md.\n')
        раздел_файл = этап_ЗНАЧЕН / 'boot.fat'
        with раздел_файл.open('wb') as файл_ввод: файл_ввод.truncate(числоСекторов * 512)
        subprocess.check_call(['mkfs.vfat', '-F', '32', '-h', str(запустить), '-n', 'JKJAVA', str(раздел_файл)])
        subprocess.check_call(['mcopy', '-i', str(раздел_файл), '-s'] + [str(данные_позиция) for данные_позиция in sorted(путьЗагрузки.iterdir())] + ['::/'])
        # 이미지에서 꺼낸 커널이 сборка 결과와 равныПоЗначению 확인한다.
        извлечено = этап_ЗНАЧЕН / 'checked-kernel.img'
        subprocess.check_call(['mcopy', '-i', str(раздел_файл), '::/kernel8.img', str(извлечено)])
        if вычислитьХеш(извлечено) != вычислитьХеш(задача_корень / 'build/kernel8.img'):
            raise SystemExit('FAT 이미지에서 읽은 ядро_ЗНАЧЕН SHA256 불일치')
        фото = этап_ЗНАЧЕН / 'jkoros-native-rpi4.img'
        главная_загрузочная_запись = bytearray(512)
        главная_загрузочная_запись[446:462] = struct.pack('<B3sB3sII', 0x80, b'\xfe\xff\xff', 0x0c, b'\xfe\xff\xff', запустить, числоСекторов)
        главная_загрузочная_запись[510:512] = b'\x55\xaa'
        with фото.open('wb') as KR_данные:
            KR_данные.truncate(итог_емкость); KR_данные.write(главная_загрузочная_запись); KR_данные.seek(запустить * 512)
            with раздел_файл.open('rb') as исходныйАдрес: shutil.copyfileobj(исходныйАдрес, KR_данные)
        пакет_манифест = {'target': 'Pi4 own Java kernel, protected user execution', 'linux': False,
                    'license': 'COSL with third-party/LGPL carve-outs',
                    'relink_archive': пересвязатьПакет.name, 'relink_sha256': вычислитьХеш(пересвязатьПакет),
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
                    'java_gui_example': '/example/java/ПримерОкна.java; run: java ПримерОкна',
                    'framebuffer_resolution': [ширина, высота], 'framebuffer_format': 'RGB32',
                    'vi': 'EL0 vi command subset', 'cooperative_user_sessions': 4, 'full_swing': False,
                    'shell': 'directories, scripts, variables, sequential 16 KiB pipes, redirects',
                    'qemu_input': 'host VNC-to-UART bridge', 'native_usb_input': False,
                    'qemu_desktop_and_network': True, 'korean_examples': ['java', 'c', 'python'],
                    'example_count': 13, 'example_sources': 'jkoros/example',
                    'examples_ready_at_boot': True, 'ram_file_slots': 64,
                    'vnc_hangul_input': 'two-set, F9 / Shift+Space / Hangul key, EN/KO title indicator',
                    'physical_board_tested': False, 'data_persistence': False,
                    'source_archive': встроенное_ПО_ЗНАЧЕН.name, 'source_sha256': вычислитьХеш(встроенное_ПО_ЗНАЧЕН),
                    'image_sha256': вычислитьХеш(фото), 'boot_files': {}}
        for данные_позиция in sorted(путьЗагрузки.rglob('*')):
            if данные_позиция.is_file(): пакет_манифест['boot_files'][str(данные_позиция.relative_to(путьЗагрузки))] = вычислитьХеш(данные_позиция)
        # 네이티브 산출물 이름으로만 교체: 기존 Linux BLD_фото/пространство_пользователя 디스크는 건드리지 않는다.
        os.replace(str(фото), str(распределение_путь / фото.name))
        Архив_база = этап_ЗНАЧЕН / 'jkoros-native-rpi4-boot'
        shutil.make_archive(str(Архив_база), 'zip', str(путьЗагрузки))
        os.replace(str(Архив_база) + '.zip', str(распределение_путь / 'jkoros-native-rpi4-boot.zip'))
        (распределение_путь / 'manifest.json').write_text(json.dumps(пакет_манифест, indent=2) + '\n')
    print('генерировать:', распределение_путь / 'jkoros-native-rpi4.img')
    print('фактический_данные Pi4 펌웨어 부팅은 아직 미검증. QEMU는 kernel8.img를 직접 적재합니다.')


if __name__ == '__main__':
    запустить()
