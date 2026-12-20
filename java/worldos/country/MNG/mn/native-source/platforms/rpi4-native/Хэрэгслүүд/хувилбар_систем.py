#!/usr/bin/env python3
"""хост javac/Clang으로 Linux 없이 실행되는 Pi4 커널을 만든다."""
import hashlib
import json
import os
from pathlib import Path
import shutil
import subprocess
import tempfile
from хувилбар_хэрэглэгч_орон_зай import үүсгэх_хэрэглэгч_орон_зай
from хувилбар_Сүлжээ import үүсгэх_Сүлжээ
from 예제빌드 import 예제만들기
from хувилбар_алсын import үүсгэх_алсын

기준 = Path(__file__).resolve().parents[1]
저장소 = 기준.parents[1]
хувилбар_зам = 기준 / 'build'


def Гүйцэтгэх_команд(аргумент_олонлог):
    subprocess.check_call([str(첫째값) for 첫째값 in аргумент_олонлог], cwd=str(기준))


def Ажиллуулах():
    хувилбар_зам.mkdir(exist_ok=True)
    시언어번역기 = os.environ.get('ARM64_CC', 'clang')
    시플플번역기 = os.environ.get('ARM64_CXX', 'clang++')
    연결편집기 = os.environ.get('ARM64_LD', 'aarch64-linux-gnu-ld')
    объект_файл_хувиргуур = os.environ.get('ARM64_OBJCOPY', 'aarch64-linux-gnu-objcopy')
    Архив_хэрэгсэл = os.environ.get('ARM64_AR', 'aarch64-linux-gnu-ar')
    for Хэрэгслүүд in ('javac', 시언어번역기, 시플플번역기, 연결편집기, объект_файл_хувиргуур, Архив_хэрэгсэл):
        if not shutil.which(Хэрэгслүүд):
            raise SystemExit('필요한 хувилбар_систем Хэрэгслүүд 없음: ' + Хэрэгслүүд)
    үсгийн_хэв_мэдээлэл = json.loads((기준 / 'vendor/terminal-font.json').read_text())
    үсгийн_хэв_өгөгдөл = (기준 / 'vendor/terminal-font.bin').read_bytes()
    if len(үсгийн_хэв_өгөгдөл) != 65616 * 32 or hashlib.sha256(үсгийн_хэв_өгөгдөл).hexdigest() != үсгийн_хэв_мэдээлэл['sha256']:
        raise SystemExit('Терминал үсгийн_хэв_утга Хэмжээ/SHA256 불일치')
    экспортлох_хүснэгт = {'jshell_interactive': '셸입출력.대화가능', 'jshell_output': '셸입출력.Хариу', 'jshell_input': '셸입출력.Оролт', 'java_task': 'кернел.작업', 'jfs_path_start': 'санах_ой_Файлууд.зам_Эхлэл',
               'jfs_path_byte': 'санах_ой_Файлууд.зам_байт', 'jfs_open': 'санах_ой_Файлууд.Нээх',
               'jfs_read': 'санах_ой_Файлууд.Унших', 'jfs_write': 'санах_ой_Файлууд.Бичих',
               'jfs_seek': 'санах_ой_Файлууд.옮기기', 'jfs_close': 'санах_ой_Файлууд.Хаах',
               'jfs_size': 'санах_ой_Файлууд.Хэмжээ', 'jfs_unlink': 'санах_ой_Файлууд.지우기',
               'jfs_truncate': 'санах_ой_Файлууд.багц_урт'}
    экспортлох_хүснэгт.update({'jfs_entry_count': 'санах_ой_Файлууд.파일한도', 'jfs_entry_length': 'санах_ой_Файлууд.공개이름길이', 'jfs_entry_byte': 'санах_ой_Файлууд.공개이름바이트', 'jfs_entry_size': 'санах_ой_Файлууд.공개파일크기'})
    экспортлох_хүснэгт.update({'jdraw_prepare': '화면합성.Бэлтгэх', 'jdraw_width': '화면합성.너비얻기',
        'jdraw_height': '화면합성.높이얻기', 'jdraw_count_low': '화면합성.기록아래얻기',
        'jdraw_count_high': '화면합성.기록위얻기', 'jdraw_clip': '화면합성.клип',
        'jdraw_clip_value': '화면합성.клип_утга', 'jdraw_begin': '화면합성.Ажиллуулах',
        'jdraw_end': '화면합성.Дуусгах', 'jdraw_pixel': '화면합성.нягтрал',
        'jdraw_rectangle': '화면합성.사각그림', 'jdraw_pointer': '화면합성.заагч'})
    экспортлох_хүснэгт.update({'jfs_mkdir': 'санах_ой_Файлууд.үүсгэх_лавлах', 'jfs_rmdir': 'санах_ой_Файлууд.арилгах_лавлах', 'jfs_kind': 'санах_ой_Файлууд.항목종류'})
    экспортлох_хүснэгт.update({'jnet_socket': '되돌림망.үүсгэх_оролт', 'jnet_bind': '되돌림망.묶기',
        'jnet_put': '되돌림망.자료넣기', 'jnet_get': '되돌림망.자료읽기', 'jnet_send': '되돌림망.илгээх',
        'jnet_recv': '되돌림망.받기', 'jnet_port': '되돌림망.창구읽기', 'jnet_address': '되돌림망.주소읽기',
        'jnet_peer': '되돌림망.보낸곳', 'jnet_close': '되돌림망.Хаах'})
    экспортлох_хүснэгт.update({'jstream_create': 'урсгал_Сүлжээ.үүсгэх_оролт', 'jstream_bind': 'урсгал_Сүлжээ.묶기', 'jstream_listen': 'урсгал_Сүлжээ.듣기', 'jstream_connect': 'урсгал_Сүлжээ.Холбох', 'jstream_accept': 'урсгал_Сүлжээ.зөвшөөрөх_холболт', 'jstream_read': 'урсгал_Сүлжээ.Унших', 'jstream_write': 'урсгал_Сүлжээ.Бичих', 'jstream_port': 'урсгал_Сүлжээ.창구읽기', 'jstream_peer': 'урсгал_Сүлжээ.상대창구읽기', 'jstream_close': 'урсгал_Сүлжээ.Хаах'})
    for тэмдэг_утга in list(экспортлох_хүснэгт):
        if тэмдэг_утга.startswith('jstream_') or тэмдэг_утга.startswith('jnet_') and тэмдэг_утга not in ('jnet_put', 'jnet_get'):
            экспортлох_хүснэгт[тэмдэг_утга.replace('jstream_', 'jloopstream_').replace('jnet_', 'jloopnet_')] = экспортлох_хүснэгт.pop(тэмдэг_утга)
    예제들 = ['public final class багц { public static void Бэлтгэх() {']
    for ЗАМ in sorted((기준 / 'жишээ').iterdir()):
        if ЗАМ.is_file():
            예제들.append('명령해석기.статик_файл(%s, %s);' %
                (json.dumps(ЗАМ.name), json.dumps(ЗАМ.read_text(encoding='utf-8'), ensure_ascii=True)))
    (хувилбар_зам / 'багц.java').write_text('\n'.join(예제들 + ['}}']), encoding='utf-8')
    예제만들기(기준, 저장소, Гүйцэтгэх_команд)
    with tempfile.TemporaryDirectory(prefix='classes-', dir=str(хувилбар_зам)) as 작업경로:
        класс_зам = Path(작업경로)
        Гүйцэтгэх_команд(['javac', '--release', '8', '-encoding', 'UTF-8', '-proc:none',
             '-classpath', класс_зам, '-sourcepath', класс_зам, '-d', класс_зам] + sorted((기준 / 'ЭХ').glob('*.java')) + [хувилбар_зам / 'багц.java', хувилбар_зам / '예제꾸러미.java'])
        # Файл·бүрхүүл·цонх 세션·통신과 Java 화면 합성 배열을 모두 수용한다.
        аргумент_олонлог = ['sh', 저장소 / 'compiler/미리번역.sh', '--entry', 'кернел.Ажиллуулах', '--heap-words', '1048576', '-o', хувилбар_зам / 'kernel-java.c']
        for тэмдэг_утга, арга_оролт in sorted(экспортлох_хүснэгт.items()):
            аргумент_олонлог += ['--export', тэмдэг_утга + '=' + арга_оролт]
        Гүйцэтгэх_команд(аргумент_олонлог + sorted(класс_зам.glob('*.class')))
    (хувилбар_зам / 'terminal-font.S').write_text('.section .rodata.font,"a"\n.balign 16\n.global terminal_font\nterminal_font:\n.incbin "vendor/terminal-font.bin"\n.section .note.GNU-stack,"",%progbits\n')
    설정비트 = ['--target=aarch64-none-elf', '-mcpu=cortex-a72', '-mgeneral-regs-only',
             '-ffreestanding', '-fno-builtin', '-fno-stack-protector', '-fno-pic',
             '-fno-unwind-tables', '-fno-asynchronous-unwind-tables', '-O2']
    포직스경로 = 저장소 / 'posix-kor/arm64-native'
    үүсгэх_хэрэглэгч_орон_зай(기준, 저장소, 시언어번역기, 시플플번역기, 연결편집기, Архив_хэрэгсэл, 설정비트, Гүйцэтгэх_команд)
    Сүлжээ = үүсгэх_Сүлжээ(기준, 시언어번역기, Архив_хэрэгсэл, 설정비트, Гүйцэтгэх_команд)
    원격사용 = үүсгэх_алсын(기준, 시언어번역기, Архив_хэрэгсэл, 설정비트, Гүйцэтгэх_команд)
    포함인수 = ['-I', 포직스경로 / '포함', '-I', хувилбар_зам]
    빌드작업 = [(시언어번역기, [], хувилбар_зам / 'terminal-font.S', 'font.o'),
            (시언어번역기, ['-std=c11', '-Wall', '-Wextra', '-Werror'], 기준 / 'компьютер/Терминал.c', 'terminal.o'),
            (시언어번역기, ['-std=c11', '-Wall', '-Wextra', '-Werror'], 기준 / 'компьютер/виджэт.c', 'widgets.o'),
            (시언어번역기, ['-std=c11'], хувилбар_зам / 'kernel-java.c', 'java.o'),
            (시언어번역기, ['-std=c11', '-Wall', '-Wextra', '-Werror'], 기준 / 'компьютер/보드.c', 'board.o'),
            (시언어번역기, ['-std=c11', '-Wall', '-Wextra', '-Werror'], 기준 / 'компьютер/화면그림.c', 'drawing.o'),
            (시언어번역기, ['-std=c11', '-Wall', '-Wextra', '-Werror'], 기준 / 'компьютер/хэрэглэгч.c', 'user.o'),
            (시언어번역기, [], 기준 / '부팅/оролт_цэг_утга.S', 'entry.o'),
            (시언어번역기, ['-std=c11', '-Wall', '-Wextra', '-Werror'], 포직스경로 / 'Холбох.c', 'posix.o'),
            (시플플번역기, ['-std=c++11', '-fno-exceptions', '-fno-rtti', '-Wall', '-Wextra', '-Werror'], 기준 / '시험/파일호출.cpp', 'cpp.o')]
    for 번역기, 추가영역, 원본자료, 출력결과 in 빌드작업:
        원본설정 = [файл_оролт for файл_оролт in 설정비트 if файл_оролт != '-mgeneral-regs-only'] if 원본자료.suffix == '.S' else 설정비트
        Гүйцэтгэх_команд([번역기] + 원본설정 + 추가영역 + 포함인수 + ['-c', 원본자료, '-o', хувилбар_зам / 출력결과])
    Гүйцэтгэх_команд([Архив_хэрэгсэл, 'rcs', хувилбар_зам / 'libposix-kor-arm64.a', хувилбар_зам / 'posix.o'])
    Гүйцэтгэх_команд([연결편집기, '--gc-sections', '-T', 기준 / '부팅/Холбох_Бүдүүвч.ld', '-Map', хувилбар_зам / 'kernel.map', '-o', хувилбар_зам / 'kernel.elf'] +
        [хувилбар_зам / Нэр for Нэр in ('entry.o', 'java.o', 'board.o', 'drawing.o', 'terminal.o', 'widgets.o', 'font.o', 'user.o', 'programs.o', 'cpp.o')] + ['--start-group', хувилбар_зам / 'libposix-kor-arm64.a', Сүлжээ, 원격사용, хувилбар_зам / 'remote/libassh.a', хувилбар_зам / 'remote/libbearssl.a', '--end-group'])
    Гүйцэтгэх_команд([объект_файл_хувиргуур, '-O', 'binary', хувилбар_зам / 'kernel.elf', хувилбар_зам / 'kernel8.img'])
    꾸러미명세 = {'target': 'raspberry-pi-4-bare-metal-aarch64', 'linux': False,
                'java': 'static subset AOT through freestanding C',
                'openjdk': False, 'guest_java': 'jkoros JVM 0.4, class 45..52 and JAR subset; subset source compiler',
                'guest_c_compiler': 'TinyCC ARM64, native ABI, freestanding C / Korean POSIX',
                'guest_aot': 'jaot: static Java 8 int/reference subset -> TinyCC -> native ARM64 ELF',
                'all_class_or_jar_compatible': False,
                'java_runtime': {'classes': 16, 'threads': 4, 'heap_slots': 32768,
                                 'objects': True, 'exceptions': 'subset', 'gc': 'mark-sweep',
                                 'network': 'java.net datagram and stream IPv4 subset; lwIP/SLIP plus Java loopback', 'korean_package': 'Монгол.자체', 'korean_exceptions': 20,
                                 'full_awt_swing': False, 'swing_subset': ['JFrame','JPanel','JLabel','JButton','JTextField','ActionListener','SwingUtilities.invokeLater'], 'java_se_certified': False},
                'python': 'MicroPython 1.24.1 integer build', 'cpython': False,
                'pip': {'kind': 'source installer with host PyPI HTTPS relay', 'commands': ['install','list','uninstall'], 'cpython_pip': False, 'dependencies': False, 'persistent': False},
                'korean_c_api': 'independent structs, enum constants and real function symbols',
                'framebuffer': {'format': 'RGB32', 'default': [640,480], 'maximum': [1920,1080], 'boot_configurable': True, 'size_syscall': 22},
                'shell': 'UTF-8 editor/history, directories, variables, scripts, sequential pipes, redirects, ELF execution',
                'system_commands': ['ipconfig','ip','ifconfig','ping','route','netstat','ss','ps','top','free','df','uptime','poweroff'],
                'system_status': 'real lwIP interface/endpoints, native task/session PIDs, AOT heap pools, RAM filesystem slots',
                'ip_configuration': 'GENET DHCP on real Pi4; static IPv4/netmask/gateway; volatile; close active sockets before address changes',
                'ping': 'real ICMPv4 echo, numeric addresses, count/timeout/RTT; no DNS resolver',
                'poweroff': 'BCM2835 PM firmware-halt watchdog; QEMU guest shutdown; physical Pi untested',
                'pipe_capacity_bytes': 16384, 'posix_shell_complete': False,
                'ram_files': {'count': 64, 'bytes_each': 16384, 'directories': 16, 'persistent': False},
                'user_abi': 1, 'user_elf64': True, 'elf_extension_required': False,
                'linux_static_elf_subset': True, 'full_linux_binary_compatibility': False,
                'mmu': True, 'user_timeout_seconds': 2, 'cooperative_user_sessions': 4,
                'interactive_wait_renews_deadline': True, 'vi': 'native EL0 UTF-8 vi subset',
                'network': 'lwIP 2.2.0 IPv4 TCP/UDP/ARP/ICMP; GENET v5 Ethernet or UART1 SLIP', 'external_network': True,
                'external_network_transport': 'Pi4 GENET (hardware untested); QEMU auxiliary UART SLIP bridge',
                'ftp': 'guest service, passive binary transfers, anonymous root RAM workspace',
                'genet_ethernet': True, 'genet_driver_status': 'implemented; MMIO/MDIO model tests only', 'physical_network_tested': False,
                'ssh': {'implementation': 'guest libassh 1.1 / LGPL-2.1-or-later', 'port': 22, 'password_auth': True, 'console': 'shared kernel shell', 'independent_sessions': False, 'sftp': False, 'port_forwarding': False},
                'vnc': {'implementation': 'guest RFB 3.8 / VNC authentication / raw incremental tiles', 'port': 5900, 'encrypted_pixels': False, 'clients': 1, 'korean_input': 'native two-set F9/Shift+Space'},
                'rdp': False,
                'gui': 'four native terminal windows and Swing subset peers; guest VNC server with native input; optional QEMU VNC bridge',
                'native_usb_input': False, 'full_swing': False, 'swing_subset': True, 'sha256': {}}
    for Нэр in ('kernel8.img', 'kernel.elf', 'libposix-kor-arm64.a', 'libposix-kor-user.a', 'user/demo.elf', 'user/fault.elf', 'user/network.elf', 'user/java-tools.elf', 'user/python.elf', 'user/vi.elf', 'user/cc.elf'):
        꾸러미명세['sha256'][Нэр] = hashlib.sha256((хувилбар_зам / Нэр).read_bytes()).hexdigest()
    (хувилбар_зам / 'build.json').write_text(json.dumps(꾸러미명세, indent=2) + '\n')
    print('완료:', хувилбар_зам / 'kernel8.img')


if __name__ == '__main__':
    Ажиллуулах()
