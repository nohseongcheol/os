#!/usr/bin/env python3
"""hos javac/Clang으로 Linux 없이 실행되는 Pi4 커널을 만든다."""
import hashlib
import json
import os
from pathlib import Path
import shutil
import subprocess
import tempfile
from bina_pengguna_SPACE import cipta_pengguna_SPACE
from bina_rangkaian import cipta_rangkaian
from 예제빌드 import 예제만들기
from bina_jauh import cipta_jauh

projek_akar = Path(__file__).resolve().parents[1]
repositori_akar = projek_akar.parents[1]
bina_laluan = projek_akar / 'build'


def laksanakan_perintah(argumen_ARRAY):
    subprocess.check_call([str(첫째값) for 첫째값 in argumen_ARRAY], cwd=str(projek_akar))


def Jalan():
    bina_laluan.mkdir(exist_ok=True)
    시언어번역기 = os.environ.get('ARM64_CC', 'clang')
    시플플번역기 = os.environ.get('ARM64_CXX', 'clang++')
    pemaut_alat = os.environ.get('ARM64_LD', 'aarch64-linux-gnu-ld')
    objek_fail_penukar = os.environ.get('ARM64_OBJCOPY', 'aarch64-linux-gnu-objcopy')
    Arkib_alat = os.environ.get('ARM64_AR', 'aarch64-linux-gnu-ar')
    for alat in ('javac', 시언어번역기, 시플플번역기, pemaut_alat, objek_fail_penukar, Arkib_alat):
        if not shutil.which(alat):
            raise SystemExit('필요한 bina_sistem alat 없음: ' + alat)
    fon_info = json.loads((projek_akar / 'vendor/terminal-font.json').read_text())
    fon_data = (projek_akar / 'vendor/terminal-font.bin').read_bytes()
    if len(fon_data) != 65616 * 32 or hashlib.sha256(fon_data).hexdigest() != fon_info['sha256']:
        raise SystemExit('Terminal fon_VALUE Saiz/SHA256 불일치')
    Eksport_jadual = {'jshell_interactive': '셸입출력.teknologi_maklumat_interaktif', 'jshell_output': '셸입출력.output', 'jshell_input': '셸입출력.입력', 'java_task': 'kernel.작업', 'jfs_path_start': 'Memori_Fail.laluan_Mula',
               'jfs_path_byte': 'Memori_Fail.laluan_bait', 'jfs_open': 'Memori_Fail.Buka',
               'jfs_read': 'Memori_Fail.Baca', 'jfs_write': 'Memori_Fail.Tulis',
               'jfs_seek': 'Memori_Fail.cari_jawatan', 'jfs_close': 'Memori_Fail.Tutup',
               'jfs_size': 'Memori_Fail.Saiz', 'jfs_unlink': 'Memori_Fail.padam_pemasukan',
               'jfs_truncate': 'Memori_Fail.set_kepanjangan'}
    Eksport_jadual.update({'jfs_entry_count': 'Memori_Fail.파일한도', 'jfs_entry_length': 'Memori_Fail.공개이름길이', 'jfs_entry_byte': 'Memori_Fail.공개이름바이트', 'jfs_entry_size': 'Memori_Fail.공개파일크기'})
    Eksport_jadual.update({'jdraw_prepare': '화면합성.Sediakan', 'jdraw_width': '화면합성.너비얻기',
        'jdraw_height': '화면합성.높이얻기', 'jdraw_count_low': '화면합성.기록아래얻기',
        'jdraw_count_high': '화면합성.기록위얻기', 'jdraw_clip': '화면합성.klip',
        'jdraw_clip_value': '화면합성.klip_VALUE', 'jdraw_begin': '화면합성.Jalan',
        'jdraw_end': '화면합성.Tamat', 'jdraw_pixel': '화면합성.pel',
        'jdraw_rectangle': '화면합성.segi_empat_tepat_isi', 'jdraw_pointer': '화면합성.penuding'})
    Eksport_jadual.update({'jfs_mkdir': 'Memori_Fail.cipta_direktori', 'jfs_rmdir': 'Memori_Fail.alih_keluar_direktori', 'jfs_kind': 'Memori_Fail.항목종류'})
    Eksport_jadual.update({'jnet_socket': '되돌림망.cipta_pemasukan', 'jnet_bind': '되돌림망.ikat_peserta',
        'jnet_put': '되돌림망.자료넣기', 'jnet_get': '되돌림망.자료읽기', 'jnet_send': '되돌림망.e_mel_9aee63bd',
        'jnet_recv': '되돌림망.받기', 'jnet_port': '되돌림망.창구읽기', 'jnet_address': '되돌림망.주소읽기',
        'jnet_peer': '되돌림망.penghantar_peserta', 'jnet_close': '되돌림망.Tutup'})
    Eksport_jadual.update({'jstream_create': 'strim_rangkaian.cipta_pemasukan', 'jstream_bind': 'strim_rangkaian.ikat_peserta', 'jstream_listen': 'strim_rangkaian.dengar_peserta', 'jstream_connect': 'strim_rangkaian.Sambung', 'jstream_accept': 'strim_rangkaian.terima_hubungan', 'jstream_read': 'strim_rangkaian.Baca', 'jstream_write': 'strim_rangkaian.Tulis', 'jstream_port': 'strim_rangkaian.창구읽기', 'jstream_peer': 'strim_rangkaian.상대창구읽기', 'jstream_close': 'strim_rangkaian.Tutup'})
    for simbol_VALUE in list(Eksport_jadual):
        if simbol_VALUE.startswith('jstream_') or simbol_VALUE.startswith('jnet_') and simbol_VALUE not in ('jnet_put', 'jnet_get'):
            Eksport_jadual[simbol_VALUE.replace('jstream_', 'jloopstream_').replace('jnet_', 'jloopnet_')] = Eksport_jadual.pop(simbol_VALUE)
    예제들 = ['public final class pakej { public static void Sediakan() {']
    for LALUAN in sorted((projek_akar / 'contoh').iterdir()):
        if LALUAN.is_file():
            예제들.append('pentafsir_perintah.statik_fail(%s, %s);' %
                (json.dumps(LALUAN.name), json.dumps(LALUAN.read_text(encoding='utf-8'), ensure_ascii=True)))
    (bina_laluan / 'pakej.java').write_text('\n'.join(예제들 + ['}}']), encoding='utf-8')
    예제만들기(projek_akar, repositori_akar, laksanakan_perintah)
    with tempfile.TemporaryDirectory(prefix='classes-', dir=str(bina_laluan)) as 작업경로:
        Kelas_laluan = Path(작업경로)
        laksanakan_perintah(['javac', '--release', '8', '-encoding', 'UTF-8', '-proc:none',
             '-classpath', Kelas_laluan, '-sourcepath', Kelas_laluan, '-d', Kelas_laluan] + sorted((projek_akar / 'SUMBER').glob('*.java')) + [bina_laluan / 'pakej.java', bina_laluan / '예제꾸러미.java'])
        # Fail·cangkerang·Tetingkap 세션·통신과 Java skrin 합성 배열을 모두 수용한다.
        argumen_ARRAY = ['sh', repositori_akar / 'compiler/미리번역.sh', '--entry', 'kernel.Jalan', '--heap-words', '1048576', '-o', bina_laluan / 'kernel-java.c']
        for simbol_VALUE, kaedah_pemasukan in sorted(Eksport_jadual.items()):
            argumen_ARRAY += ['--export', simbol_VALUE + '=' + kaedah_pemasukan]
        laksanakan_perintah(argumen_ARRAY + sorted(Kelas_laluan.glob('*.class')))
    (bina_laluan / 'terminal-font.S').write_text('.section .rodata.font,"a"\n.balign 16\n.global terminal_font\nterminal_font:\n.incbin "vendor/terminal-font.bin"\n.section .note.GNU-stack,"",%progbits\n')
    konfigurasi_Background_Intelligent_Transfer_Service = ['--target=aarch64-none-elf', '-mcpu=cortex-a72', '-mgeneral-regs-only',
             '-ffreestanding', '-fno-builtin', '-fno-stack-protector', '-fno-pic',
             '-fno-unwind-tables', '-fno-asynchronous-unwind-tables', '-O2']
    포직스경로 = repositori_akar / 'posix-kor/arm64-native'
    cipta_pengguna_SPACE(projek_akar, repositori_akar, 시언어번역기, 시플플번역기, pemaut_alat, Arkib_alat, konfigurasi_Background_Intelligent_Transfer_Service, laksanakan_perintah)
    rangkaian = cipta_rangkaian(projek_akar, 시언어번역기, Arkib_alat, konfigurasi_Background_Intelligent_Transfer_Service, laksanakan_perintah)
    원격사용 = cipta_jauh(projek_akar, 시언어번역기, Arkib_alat, konfigurasi_Background_Intelligent_Transfer_Service, laksanakan_perintah)
    포함인수 = ['-I', 포직스경로 / 'pengisytiharan', '-I', bina_laluan]
    빌드작업 = [(시언어번역기, [], bina_laluan / 'terminal-font.S', 'font.o'),
            (시언어번역기, ['-std=c11', '-Wall', '-Wextra', '-Werror'], projek_akar / 'mesin/Terminal.c', 'terminal.o'),
            (시언어번역기, ['-std=c11', '-Wall', '-Wextra', '-Werror'], projek_akar / 'mesin/unsur_skrin.c', 'widgets.o'),
            (시언어번역기, ['-std=c11'], bina_laluan / 'kernel-java.c', 'java.o'),
            (시언어번역기, ['-std=c11', '-Wall', '-Wextra', '-Werror'], projek_akar / 'mesin/Papan.c', 'board.o'),
            (시언어번역기, ['-std=c11', '-Wall', '-Wextra', '-Werror'], projek_akar / 'mesin/화면그림.c', 'drawing.o'),
            (시언어번역기, ['-std=c11', '-Wall', '-Wextra', '-Werror'], projek_akar / 'mesin/ruang_pengguna.c', 'user.o'),
            (시언어번역기, [], projek_akar / 'permulaan_mesin/titik_permulaan_VALUE.S', 'entry.o'),
            (시언어번역기, ['-std=c11', '-Wall', '-Wextra', '-Werror'], 포직스경로 / 'Sambung.c', 'posix.o'),
            (시플플번역기, ['-std=c++11', '-fno-exceptions', '-fno-rtti', '-Wall', '-Wextra', '-Werror'], projek_akar / 'ujian/fail_Panggilan.cpp', 'cpp.o')]
    for 번역기, 추가영역, 원본자료, 출력결과 in 빌드작업:
        원본설정 = [fail_pemasukan for fail_pemasukan in konfigurasi_Background_Intelligent_Transfer_Service if fail_pemasukan != '-mgeneral-regs-only'] if 원본자료.suffix == '.S' else konfigurasi_Background_Intelligent_Transfer_Service
        laksanakan_perintah([번역기] + 원본설정 + 추가영역 + 포함인수 + ['-c', 원본자료, '-o', bina_laluan / 출력결과])
    laksanakan_perintah([Arkib_alat, 'rcs', bina_laluan / 'libposix-kor-arm64.a', bina_laluan / 'posix.o'])
    laksanakan_perintah([pemaut_alat, '--gc-sections', '-T', projek_akar / 'permulaan_mesin/susun_atur_pautan.ld', '-Map', bina_laluan / 'kernel.map', '-o', bina_laluan / 'kernel.elf'] +
        [bina_laluan / Nama for Nama in ('entry.o', 'java.o', 'board.o', 'drawing.o', 'terminal.o', 'widgets.o', 'font.o', 'user.o', 'programs.o', 'cpp.o')] + ['--start-group', bina_laluan / 'libposix-kor-arm64.a', rangkaian, 원격사용, bina_laluan / 'remote/libassh.a', bina_laluan / 'remote/libbearssl.a', '--end-group'])
    laksanakan_perintah([objek_fail_penukar, '-O', 'binary', bina_laluan / 'kernel.elf', bina_laluan / 'kernel8.img'])
    pakej_manifes_aplikasi = {'target': 'raspberry-pi-4-bare-metal-aarch64', 'linux': False,
                'java': 'static subset AOT through freestanding C',
                'openjdk': False, 'guest_java': 'jkoros JVM 0.4, class 45..52 and JAR subset; subset source compiler',
                'guest_c_compiler': 'TinyCC ARM64, native ABI, freestanding C / Korean POSIX',
                'guest_aot': 'jaot: static Java 8 int/reference subset -> TinyCC -> native ARM64 ELF',
                'all_class_or_jar_compatible': False,
                'java_runtime': {'classes': 16, 'threads': 4, 'heap_slots': 32768,
                                 'objects': True, 'exceptions': 'subset', 'gc': 'mark-sweep',
                                 'network': 'java.net datagram and stream IPv4 subset; lwIP/SLIP plus Java loopback', 'korean_package': 'Melayu.Asli', 'korean_exceptions': 20,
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
    for Nama in ('kernel8.img', 'kernel.elf', 'libposix-kor-arm64.a', 'libposix-kor-user.a', 'user/demo.elf', 'user/fault.elf', 'user/network.elf', 'user/java-tools.elf', 'user/python.elf', 'user/vi.elf', 'user/cc.elf'):
        pakej_manifes_aplikasi['sha256'][Nama] = hashlib.sha256((bina_laluan / Nama).read_bytes()).hexdigest()
    (bina_laluan / 'build.json').write_text(json.dumps(pakej_manifes_aplikasi, indent=2) + '\n')
    print('완료:', bina_laluan / 'kernel8.img')


if __name__ == '__main__':
    Jalan()
