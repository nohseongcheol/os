#!/usr/bin/env python3
"""کوربه javac/Clang으로 Linux 없이 실행되는 Pi4 커널을 만든다."""
import hashlib
import json
import os
from pathlib import Path
import shutil
import subprocess
import tempfile
from جوړول_کارن_تشې_پټۍ import 사용자영역만들기
from جوړول_جال import 통신망만들기
from 예제빌드 import 예제만들기
from 원격빌드 import 원격만들기

기준 = Path(__file__).resolve().parents[1]
저장소 = 기준.parents[1]
جوړول_يونلور = 기준 / 'build'


def 실행(ارزښتوړى_لړوند):
    subprocess.check_call([str(첫째값) for 첫째값 in ارزښتوړى_لړوند], cwd=str(기준))


def ځغلول():
    جوړول_يونلور.mkdir(exist_ok=True)
    시언어번역기 = os.environ.get('ARM64_CC', 'clang')
    시플플번역기 = os.environ.get('ARM64_CXX', 'clang++')
    연결편집기 = os.environ.get('ARM64_LD', 'aarch64-linux-gnu-ld')
    목적파일변환기 = os.environ.get('ARM64_OBJCOPY', 'aarch64-linux-gnu-objcopy')
    ارشیف_توکى = os.environ.get('ARM64_AR', 'aarch64-linux-gnu-ar')
    for توکي in ('javac', 시언어번역기, 시플플번역기, 연결편집기, 목적파일변환기, ارشیف_توکى):
        if not shutil.which(توکي):
            raise SystemExit('필요한 جوړول_غونډال توکي 없음: ' + توکي)
    글꼴정보 = json.loads((기준 / 'vendor/terminal-font.json').read_text())
    ليکبڼه_اومتوک = (기준 / 'vendor/terminal-font.bin').read_bytes()
    if len(ليکبڼه_اومتوک) != 65616 * 32 or hashlib.sha256(ليکبڼه_اومتوک).hexdigest() != 글꼴정보['sha256']:
        raise SystemExit('پايالی ليکبڼه_ارزښت کچ/SHA256 불일치')
    بهرول_لښتيال = {'jshell_interactive': '셸입출력.대화가능', 'jshell_output': '셸입출력.출력', 'jshell_input': '셸입출력.입력', 'java_task': 'نوغی.작업', 'jfs_path_start': '기억파일.يونلور_پيل',
               'jfs_path_byte': '기억파일.يونلور_بايټ', 'jfs_open': '기억파일.پرانيستل',
               'jfs_read': '기억파일.لوستل', 'jfs_write': '기억파일.لوستل_2',
               'jfs_seek': '기억파일.옮기기', 'jfs_close': '기억파일.بندول',
               'jfs_size': '기억파일.کچ', 'jfs_unlink': '기억파일.ړنګول',
               'jfs_truncate': '기억파일.길이정하기'}
    بهرول_لښتيال.update({'jfs_entry_count': '기억파일.파일한도', 'jfs_entry_length': '기억파일.공개이름길이', 'jfs_entry_byte': '기억파일.공개이름바이트', 'jfs_entry_size': '기억파일.공개파일크기'})
    بهرول_لښتيال.update({'jdraw_prepare': '화면합성.준비', 'jdraw_width': '화면합성.너비얻기',
        'jdraw_height': '화면합성.높이얻기', 'jdraw_count_low': '화면합성.기록아래얻기',
        'jdraw_count_high': '화면합성.기록위얻기', 'jdraw_clip': '화면합성.ټوټه',
        'jdraw_clip_value': '화면합성.ټوټه_ارزښت', 'jdraw_begin': '화면합성.ځغلول',
        'jdraw_end': '화면합성.마침', 'jdraw_pixel': '화면합성.پکسل',
        'jdraw_rectangle': '화면합성.사각그림', 'jdraw_pointer': '화면합성.포인터'})
    بهرول_لښتيال.update({'jfs_mkdir': '기억파일.폴더만들기', 'jfs_rmdir': '기억파일.폴더지우기', 'jfs_kind': '기억파일.항목종류'})
    بهرول_لښتيال.update({'jnet_socket': '되돌림망.만들기', 'jnet_bind': '되돌림망.묶기',
        'jnet_put': '되돌림망.자료넣기', 'jnet_get': '되돌림망.자료읽기', 'jnet_send': '되돌림망.استول',
        'jnet_recv': '되돌림망.받기', 'jnet_port': '되돌림망.창구읽기', 'jnet_address': '되돌림망.주소읽기',
        'jnet_peer': '되돌림망.보낸곳', 'jnet_close': '되돌림망.بندول'})
    بهرول_لښتيال.update({'jstream_create': 'بهنګ_جال.만들기', 'jstream_bind': 'بهنګ_جال.묶기', 'jstream_listen': 'بهنګ_جال.듣기', 'jstream_connect': 'بهنګ_جال.نښلېدل', 'jstream_accept': 'بهنګ_جال.받음', 'jstream_read': 'بهنګ_جال.لوستل', 'jstream_write': 'بهنګ_جال.لوستل_2', 'jstream_port': 'بهنګ_جال.창구읽기', 'jstream_peer': 'بهنګ_جال.상대창구읽기', 'jstream_close': 'بهنګ_جال.بندول'})
    for 심볼 in list(بهرول_لښتيال):
        if 심볼.startswith('jstream_') or 심볼.startswith('jnet_') and 심볼 not in ('jnet_put', 'jnet_get'):
            بهرول_لښتيال[심볼.replace('jstream_', 'jloopstream_').replace('jnet_', 'jloopnet_')] = بهرول_لښتيال.pop(심볼)
    예제들 = ['public final class 꾸러미 { public static void 준비() {']
    for يونلور in sorted((기준 / '예제').iterdir()):
        if يونلور.is_file():
            예제들.append('명령해석기.ولاړ_دوتنه(%s, %s);' %
                (json.dumps(يونلور.name), json.dumps(يونلور.read_text(encoding='utf-8'), ensure_ascii=True)))
    (جوړول_يونلور / '꾸러미.java').write_text('\n'.join(예제들 + ['}}']), encoding='utf-8')
    예제만들기(기준, 저장소, 실행)
    with tempfile.TemporaryDirectory(prefix='classes-', dir=str(جوړول_يونلور)) as 작업경로:
        پاړکى_يونلور = Path(작업경로)
        실행(['javac', '--release', '8', '-encoding', 'UTF-8', '-proc:none',
             '-classpath', پاړکى_يونلور, '-sourcepath', پاړکى_يونلور, '-d', پاړکى_يونلور] + sorted((기준 / 'سرچينه').glob('*.java')) + [جوړول_يونلور / '꾸러미.java', جوړول_يونلور / '예제꾸러미.java'])
        # دوتنه·سیپۍ·کړکۍ 세션·통신과 Java پرده 합성 배열을 모두 수용한다.
        ارزښتوړى_لړوند = ['sh', 저장소 / 'compiler/미리번역.sh', '--entry', 'نوغی.ځغلول', '--heap-words', '1048576', '-o', جوړول_يونلور / 'kernel-java.c']
        for 심볼, 메소드 in sorted(بهرول_لښتيال.items()):
            ارزښتوړى_لړوند += ['--export', 심볼 + '=' + 메소드]
        실행(ارزښتوړى_لړوند + sorted(پاړکى_يونلور.glob('*.class')))
    (جوړول_يونلور / 'terminal-font.S').write_text('.section .rodata.font,"a"\n.balign 16\n.global terminal_font\nterminal_font:\n.incbin "vendor/terminal-font.bin"\n.section .note.GNU-stack,"",%progbits\n')
    설정비트 = ['--target=aarch64-none-elf', '-mcpu=cortex-a72', '-mgeneral-regs-only',
             '-ffreestanding', '-fno-builtin', '-fno-stack-protector', '-fno-pic',
             '-fno-unwind-tables', '-fno-asynchronous-unwind-tables', '-O2']
    포직스경로 = 저장소 / 'posix-kor/arm64-native'
    사용자영역만들기(기준, 저장소, 시언어번역기, 시플플번역기, 연결편집기, ارشیف_توکى, 설정비트, 실행)
    جال = 통신망만들기(기준, 시언어번역기, ارشیف_توکى, 설정비트, 실행)
    원격사용 = 원격만들기(기준, 시언어번역기, ارشیف_توکى, 설정비트, 실행)
    포함인수 = ['-I', 포직스경로 / '포함', '-I', جوړول_يونلور]
    빌드작업 = [(시언어번역기, [], جوړول_يونلور / 'terminal-font.S', 'font.o'),
            (시언어번역기, ['-std=c11', '-Wall', '-Wextra', '-Werror'], 기준 / 'ماشين/پايالی.c', 'terminal.o'),
            (시언어번역기, ['-std=c11', '-Wall', '-Wextra', '-Werror'], 기준 / 'ماشين/화면요소.c', 'widgets.o'),
            (시언어번역기, ['-std=c11'], جوړول_يونلور / 'kernel-java.c', 'java.o'),
            (시언어번역기, ['-std=c11', '-Wall', '-Wextra', '-Werror'], 기준 / 'ماشين/보드.c', 'board.o'),
            (시언어번역기, ['-std=c11', '-Wall', '-Wextra', '-Werror'], 기준 / 'ماشين/화면그림.c', 'drawing.o'),
            (시언어번역기, ['-std=c11', '-Wall', '-Wextra', '-Werror'], 기준 / 'ماشين/کارن.c', 'user.o'),
            (시언어번역기, [], 기준 / '부팅/ننوت_ټکى_ارزښت.S', 'entry.o'),
            (시언어번역기, ['-std=c11', '-Wall', '-Wextra', '-Werror'], 포직스경로 / 'نښلېدل.c', 'posix.o'),
            (시플플번역기, ['-std=c++11', '-fno-exceptions', '-fno-rtti', '-Wall', '-Wextra', '-Werror'], 기준 / '시험/파일호출.cpp', 'cpp.o')]
    for 번역기, 추가영역, 원본자료, 출력결과 in 빌드작업:
        원본설정 = [دوتنه_ننوت for دوتنه_ننوت in 설정비트 if دوتنه_ننوت != '-mgeneral-regs-only'] if 원본자료.suffix == '.S' else 설정비트
        실행([번역기] + 원본설정 + 추가영역 + 포함인수 + ['-c', 원본자료, '-o', جوړول_يونلور / 출력결과])
    실행([ارشیف_توکى, 'rcs', جوړول_يونلور / 'libposix-kor-arm64.a', جوړول_يونلور / 'posix.o'])
    실행([연결편집기, '--gc-sections', '-T', 기준 / '부팅/پيوند_هډوانه.ld', '-Map', جوړول_يونلور / 'kernel.map', '-o', جوړول_يونلور / 'kernel.elf'] +
        [جوړول_يونلور / نوم for نوم in ('entry.o', 'java.o', 'board.o', 'drawing.o', 'terminal.o', 'widgets.o', 'font.o', 'user.o', 'programs.o', 'cpp.o')] + ['--start-group', جوړول_يونلور / 'libposix-kor-arm64.a', جال, 원격사용, جوړول_يونلور / 'remote/libassh.a', جوړول_يونلور / 'remote/libbearssl.a', '--end-group'])
    실행([목적파일변환기, '-O', 'binary', جوړول_يونلور / 'kernel.elf', جوړول_يونلور / 'kernel8.img'])
    꾸러미명세 = {'target': 'raspberry-pi-4-bare-metal-aarch64', 'linux': False,
                'java': 'static subset AOT through freestanding C',
                'openjdk': False, 'guest_java': 'jkoros JVM 0.4, class 45..52 and JAR subset; subset source compiler',
                'guest_c_compiler': 'TinyCC ARM64, native ABI, freestanding C / Korean POSIX',
                'guest_aot': 'jaot: static Java 8 int/reference subset -> TinyCC -> native ARM64 ELF',
                'all_class_or_jar_compatible': False,
                'java_runtime': {'classes': 16, 'threads': 4, 'heap_slots': 32768,
                                 'objects': True, 'exceptions': 'subset', 'gc': 'mark-sweep',
                                 'network': 'java.net datagram and stream IPv4 subset; lwIP/SLIP plus Java loopback', 'korean_package': '한국어.자체', 'korean_exceptions': 20,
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
    for نوم in ('kernel8.img', 'kernel.elf', 'libposix-kor-arm64.a', 'libposix-kor-user.a', 'user/demo.elf', 'user/fault.elf', 'user/network.elf', 'user/java-tools.elf', 'user/python.elf', 'user/vi.elf', 'user/cc.elf'):
        꾸러미명세['sha256'][نوم] = hashlib.sha256((جوړول_يونلور / نوم).read_bytes()).hexdigest()
    (جوړول_يونلور / 'build.json').write_text(json.dumps(꾸러미명세, indent=2) + '\n')
    print('완료:', جوړول_يونلور / 'kernel8.img')


if __name__ == '__main__':
    ځغلول()
