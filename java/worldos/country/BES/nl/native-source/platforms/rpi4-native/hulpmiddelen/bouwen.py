#!/usr/bin/env python3
"""host javac/Clang으로 Linux 없이 실행되는 Pi4 커널을 만든다."""
import hashlib
import json
import os
from pathlib import Path
import shutil
import subprocess
import tempfile
from build_gebruiker_Space import maken_gebruiker_Space
from build_net import maken_net
from bouwVoorbeelden import maakVoorbeelden
from build_extern import maken_extern

Taken_wortel = Path(__file__).resolve().parents[1]
opslagplaats_wortel = Taken_wortel.parents[1]
build_pad = Taken_wortel / 'build'


def Uitvoeren_opdracht(argument_MATRIX):
    subprocess.check_call([str(eersteWaarde) for eersteWaarde in argument_MATRIX], cwd=str(Taken_wortel))


def starten():
    build_pad.mkdir(exist_ok=True)
    C_compiler = os.environ.get('ARM64_CC', 'clang')
    CppCompiler = os.environ.get('ARM64_CXX', 'clang++')
    linker_hulpmiddel = os.environ.get('ARM64_LD', 'aarch64-linux-gnu-ld')
    object_Bestand_conversieprogramma = os.environ.get('ARM64_OBJCOPY', 'aarch64-linux-gnu-objcopy')
    Archief_hulpmiddel = os.environ.get('ARM64_AR', 'aarch64-linux-gnu-ar')
    for hulpmiddelen in ('javac', C_compiler, CppCompiler, linker_hulpmiddel, object_Bestand_conversieprogramma, Archief_hulpmiddel):
        if not shutil.which(hulpmiddelen):
            raise SystemExit('필요한 bouwen hulpmiddelen 없음: ' + hulpmiddelen)
    lettertype_info = json.loads((Taken_wortel / 'vendor/terminal-font.json').read_text())
    lettertype_gegevens = (Taken_wortel / 'vendor/terminal-font.bin').read_bytes()
    if len(lettertype_gegevens) != 65616 * 32 or hashlib.sha256(lettertype_gegevens).hexdigest() != lettertype_info['sha256']:
        raise SystemExit('terminal lettertype_WAARDE Grootte/SHA256 불일치')
    exporteren_tabel = {'jshell_interactive': 'ShellInEnUitvoer.informatie_interactief', 'jshell_output': 'ShellInEnUitvoer.tekstuitvoer', 'jshell_input': 'ShellInEnUitvoer.invoer_WAARDE', 'java_task': 'Kern.voerTaakUit', 'jfs_path_start': 'GeheugenBestanden.pad_START',
               'jfs_path_byte': 'GeheugenBestanden.pad_byte', 'jfs_open': 'GeheugenBestanden.Openen',
               'jfs_read': 'GeheugenBestanden.Lezen', 'jfs_write': 'GeheugenBestanden.Schrijven',
               'jfs_seek': 'GeheugenBestanden.zoeken_functie', 'jfs_close': 'GeheugenBestanden.Sluiten',
               'jfs_size': 'GeheugenBestanden.Grootte', 'jfs_unlink': 'GeheugenBestanden.wissen_invoer',
               'jfs_truncate': 'GeheugenBestanden.set_tijdsduur'}
    exporteren_tabel.update({'jfs_entry_count': 'GeheugenBestanden.bestandslimiet', 'jfs_entry_length': 'GeheugenBestanden.lengteVanGeëxporteerdeNaam', 'jfs_entry_byte': 'GeheugenBestanden.byteVanGeëxporteerdeNaam', 'jfs_entry_size': 'GeheugenBestanden.grootteVanGeëxporteerdBestand'})
    exporteren_tabel.update({'jdraw_prepare': 'Beeldbuffersamensteller.Bereid_voor', 'jdraw_width': 'Beeldbuffersamensteller.leesBreedte',
        'jdraw_height': 'Beeldbuffersamensteller.ophalen_hoogte', 'jdraw_count_low': 'Beeldbuffersamensteller.leesLaagTellerwoord',
        'jdraw_count_high': 'Beeldbuffersamensteller.leesHoogTellerwoord', 'jdraw_clip': 'Beeldbuffersamensteller.clip',
        'jdraw_clip_value': 'Beeldbuffersamensteller.clip_WAARDE', 'jdraw_begin': 'Beeldbuffersamensteller.starten',
        'jdraw_end': 'Beeldbuffersamensteller.Voltooien', 'jdraw_pixel': 'Beeldbuffersamensteller.pixel',
        'jdraw_rectangle': 'Beeldbuffersamensteller.rechthoek_vullen', 'jdraw_pointer': 'Beeldbuffersamensteller.wijzer'})
    exporteren_tabel.update({'jfs_mkdir': 'GeheugenBestanden.maken_map', 'jfs_rmdir': 'GeheugenBestanden.verwijderen_map', 'jfs_kind': 'GeheugenBestanden.invoer_soort'})
    exporteren_tabel.update({'jnet_socket': 'loopback_net.maken_invoer', 'jnet_bind': 'loopback_net.BIND_eindpunt',
        'jnet_put': 'loopback_net.plaatsGegevens', 'jnet_get': 'loopback_net.leesGegevens', 'jnet_send': 'loopback_net.e_mailen',
        'jnet_recv': 'loopback_net.ontvangen', 'jnet_port': 'loopback_net.leesPoortVanEindpunt', 'jnet_address': 'loopback_net.leesAdres',
        'jnet_peer': 'loopback_net.afzender_eindpunt', 'jnet_close': 'loopback_net.Sluiten'})
    exporteren_tabel.update({'jstream_create': 'Stream_net.maken_invoer', 'jstream_bind': 'Stream_net.BIND_eindpunt', 'jstream_listen': 'Stream_net.luisterOpEindpunt', 'jstream_connect': 'Stream_net.Verbinden', 'jstream_accept': 'Stream_net.accepteren_verbinding', 'jstream_read': 'Stream_net.Lezen', 'jstream_write': 'Stream_net.Schrijven', 'jstream_port': 'Stream_net.leesPoortVanEindpunt', 'jstream_peer': 'Stream_net.leesPoortVanWederpartij', 'jstream_close': 'Stream_net.Sluiten'})
    for symbool_WAARDE in list(exporteren_tabel):
        if symbool_WAARDE.startswith('jstream_') or symbool_WAARDE.startswith('jnet_') and symbool_WAARDE not in ('jnet_put', 'jnet_get'):
            exporteren_tabel[symbool_WAARDE.replace('jstream_', 'jloopstream_').replace('jnet_', 'jloopnet_')] = exporteren_tabel.pop(symbool_WAARDE)
    voorbeeldvermeldingen = ['public final class bundel { public static void Bereid_voor() {']
    for pad in sorted((Taken_wortel / 'voorbeeld').iterdir()):
        if pad.is_file():
            voorbeeldvermeldingen.append('Opdrachtvertolker.statisch_Bestand(%s, %s);' %
                (json.dumps(pad.name), json.dumps(pad.read_text(encoding='utf-8'), ensure_ascii=True)))
    (build_pad / 'bundel.java').write_text('\n'.join(voorbeeldvermeldingen + ['}}']), encoding='utf-8')
    maakVoorbeelden(Taken_wortel, opslagplaats_wortel, Uitvoeren_opdracht)
    with tempfile.TemporaryDirectory(prefix='classes-', dir=str(build_pad)) as werkpad:
        les_pad = Path(werkpad)
        Uitvoeren_opdracht(['javac', '--release', '8', '-encoding', 'UTF-8', '-proc:none',
             '-classpath', les_pad, '-sourcepath', les_pad, '-d', les_pad] + sorted((Taken_wortel / 'broncode').glob('*.java')) + [build_pad / 'bundel.java', build_pad / 'Voorbeeldbundel.java'])
        # bestand·Shell·Venster 세션·통신과 Java scherm 합성 배열을 bouwAlles 수용한다.
        argument_MATRIX = ['sh', opslagplaats_wortel / 'compiler/voorafVertaald.sh', '--entry', 'Kern.starten', '--heap-words', '1048576', '-o', build_pad / 'kernel-java.c']
        for symbool_WAARDE, methode_invoer in sorted(exporteren_tabel.items()):
            argument_MATRIX += ['--export', symbool_WAARDE + '=' + methode_invoer]
        Uitvoeren_opdracht(argument_MATRIX + sorted(les_pad.glob('*.class')))
    (build_pad / 'terminal-font.S').write_text('.section .rodata.font,"a"\n.balign 16\n.global terminal_font\nterminal_font:\n.incbin "vendor/terminal-font.bin"\n.section .note.GNU-stack,"",%progbits\n')
    configuratie_BITS = ['--target=aarch64-none-elf', '-mcpu=cortex-a72', '-mgeneral-regs-only',
             '-ffreestanding', '-fno-builtin', '-fno-stack-protector', '-fno-pic',
             '-fno-unwind-tables', '-fno-asynchronous-unwind-tables', '-O2']
    padNaarPOSIXBroncode = opslagplaats_wortel / 'posix-kor/arm64-native'
    maken_gebruiker_Space(Taken_wortel, opslagplaats_wortel, C_compiler, CppCompiler, linker_hulpmiddel, Archief_hulpmiddel, configuratie_BITS, Uitvoeren_opdracht)
    net = maken_net(Taken_wortel, C_compiler, Archief_hulpmiddel, configuratie_BITS, Uitvoeren_opdracht)
    extern_gebruik = maken_extern(Taken_wortel, C_compiler, Archief_hulpmiddel, configuratie_BITS, Uitvoeren_opdracht)
    bevatElement = ['-I', padNaarPOSIXBroncode / 'declaraties', '-I', build_pad]
    bouwtaken = [(C_compiler, [], build_pad / 'terminal-font.S', 'font.o'),
            (C_compiler, ['-std=c11', '-Wall', '-Wextra', '-Werror'], Taken_wortel / 'machine/terminal.c', 'terminal.o'),
            (C_compiler, ['-std=c11', '-Wall', '-Wextra', '-Werror'], Taken_wortel / 'machine/schermelement.c', 'widgets.o'),
            (C_compiler, ['-std=c11'], build_pad / 'kernel-java.c', 'java.o'),
            (C_compiler, ['-std=c11', '-Wall', '-Wextra', '-Werror'], Taken_wortel / 'machine/Bord.c', 'board.o'),
            (C_compiler, ['-std=c11', '-Wall', '-Wextra', '-Werror'], Taken_wortel / 'machine/scherm_tekening.c', 'drawing.o'),
            (C_compiler, ['-std=c11', '-Wall', '-Wextra', '-Werror'], Taken_wortel / 'machine/gebruikersruimte.c', 'user.o'),
            (C_compiler, [], Taken_wortel / 'machineopstart/beginpunt_WAARDE.S', 'entry.o'),
            (C_compiler, ['-std=c11', '-Wall', '-Wextra', '-Werror'], padNaarPOSIXBroncode / 'Verbinden.c', 'posix.o'),
            (CppCompiler, ['-std=c++11', '-fno-exceptions', '-fno-rtti', '-Wall', '-Wextra', '-Werror'], Taken_wortel / 'tests/Bestand_Oproepen.cpp', 'cpp.o')]
    for compiler_hulpmiddel, aanvullendGebied, oorspronkelijkeGegevens, uitvoer in bouwtaken:
        oorspronkelijkeConfiguratie = [Bestand_invoer for Bestand_invoer in configuratie_BITS if Bestand_invoer != '-mgeneral-regs-only'] if oorspronkelijkeGegevens.suffix == '.S' else configuratie_BITS
        Uitvoeren_opdracht([compiler_hulpmiddel] + oorspronkelijkeConfiguratie + aanvullendGebied + bevatElement + ['-c', oorspronkelijkeGegevens, '-o', build_pad / uitvoer])
    Uitvoeren_opdracht([Archief_hulpmiddel, 'rcs', build_pad / 'libposix-kor-arm64.a', build_pad / 'posix.o'])
    Uitvoeren_opdracht([linker_hulpmiddel, '--gc-sections', '-T', Taken_wortel / 'machineopstart/koppelindeling.ld', '-Map', build_pad / 'kernel.map', '-o', build_pad / 'kernel.elf'] +
        [build_pad / Naam for Naam in ('entry.o', 'java.o', 'board.o', 'drawing.o', 'terminal.o', 'widgets.o', 'font.o', 'user.o', 'programs.o', 'cpp.o')] + ['--start-group', build_pad / 'libposix-kor-arm64.a', net, extern_gebruik, build_pad / 'remote/libassh.a', build_pad / 'remote/libbearssl.a', '--end-group'])
    Uitvoeren_opdracht([object_Bestand_conversieprogramma, '-O', 'binary', build_pad / 'kernel.elf', build_pad / 'kernel8.img'])
    bundel_manifest = {'target': 'raspberry-pi-4-bare-metal-aarch64', 'linux': False,
                'java': 'static subset AOT through freestanding C',
                'openjdk': False, 'guest_java': 'jkoros JVM 0.4, class 45..52 and JAR subset; subset source compiler',
                'guest_c_compiler': 'TinyCC ARM64, native ABI, freestanding C / Korean POSIX',
                'guest_aot': 'jaot: static Java 8 int/reference subset -> TinyCC -> native ARM64 ELF',
                'all_class_or_jar_compatible': False,
                'java_runtime': {'classes': 16, 'threads': 4, 'heap_slots': 32768,
                                 'objects': True, 'exceptions': 'subset', 'gc': 'mark-sweep',
                                 'network': 'java.net datagram and stream IPv4 subset; lwIP/SLIP plus Java loopback', 'korean_package': 'Nederlands.Eigen', 'korean_exceptions': 20,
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
    for Naam in ('kernel8.img', 'kernel.elf', 'libposix-kor-arm64.a', 'libposix-kor-user.a', 'user/demo.elf', 'user/fault.elf', 'user/network.elf', 'user/java-tools.elf', 'user/python.elf', 'user/vi.elf', 'user/cc.elf'):
        bundel_manifest['sha256'][Naam] = hashlib.sha256((build_pad / Naam).read_bytes()).hexdigest()
    (build_pad / 'build.json').write_text(json.dumps(bundel_manifest, indent=2) + '\n')
    print('isVoltooid:', build_pad / 'kernel8.img')


if __name__ == '__main__':
    starten()
