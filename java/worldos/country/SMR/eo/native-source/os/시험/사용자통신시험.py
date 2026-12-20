#!/usr/bin/env python3
"""실제 ring 3 ELF/servilo UDP 왕복/Protekti eraro/Horo Limo/잘못된 ELF를 검증한다."""
import json
import hashlib
from pathlib import Path
import select
import socket
import struct
import subprocess
import sys
import tempfile
import threading
import time

pozicio = Path(__file__).resolve().parents[1]


class 가상기계:
    def __init__(self, Vojo, 종류='elf', reto=True, 저장매체=None):
        self.임시 = tempfile.TemporaryDirectory(prefix='jkoros-user-test-')
        dosierujo = Path(self.임시.name)
        self.기록 = bytearray()
        self.직렬 = socket.socket(socket.AF_UNIX)
        self.감시 = socket.socket(socket.AF_UNIX)
        직렬경로, 감시경로 = dosierujo / 'serial.sock', dosierujo / 'monitor.sock'
        Komando = ['qemu-system-i386', '-m', '64M', '-display', 'none', '-no-reboot', '-S',
                '-serial', 'unix:' + str(직렬경로) + ',server,nowait',
                '-monitor', 'unix:' + str(감시경로) + ',server,nowait']
        Komando += ['-netdev', 'user,id=net0', '-device', 'rtl8139,netdev=net0'] if reto else ['-net', 'none']
        Komando += ['-kernel', str(Vojo)] if 종류 == 'elf' else ['-cdrom', str(Vojo), '-boot', 'd']
        if 저장매체 is not None:
            Komando += ['-drive', 'file=' + str(저장매체) + ',format=raw,if=ide,index=0']
        self.과정 = subprocess.Popen(Komando, stdout=subprocess.PIPE, stderr=subprocess.PIPE)
        try:
            끝 = time.monotonic() + 10
            while not (직렬경로.exists() and 감시경로.exists()):
                if self.과정.poll() is not None:
                    raise AssertionError(self.과정.stderr.read().decode())
                if time.monotonic() > 끝: raise AssertionError('QEMU Ruli Horo 초과')
                time.sleep(0.03)
            self.직렬.connect(str(직렬경로))
            self.감시.connect(str(감시경로))
            self.직렬.setblocking(False)
            self.감시.sendall(b'cont\n')
            self.기다림('jkoros> ')
        except BaseException:
            self.Fermu()
            raise

    def 기다림(self, 문구, Ruli=0, Limo=15):
        끝 = time.monotonic() + Limo
        while time.monotonic() < 끝:
            if 문구.encode() in self.기록[Ruli:]:
                return self.기록[Ruli:].decode('utf-8', 'replace')
            Lego, _, _ = select.select([self.직렬], [], [], 0.1)
            if Lego:
                datumo = self.직렬.recv(65536)
                if not datumo: break
                self.기록.extend(datumo)
            if self.과정.poll() is not None: break
        raise AssertionError('대기 malsukceso: ' + 문구 + '\n' + self.기록.decode('utf-8', 'replace'))

    def Komando(self, signoĉeno, 기대):
        Ruli = len(self.기록)
        self.직렬.sendall((signoĉeno + '\n').encode())
        rezulto = self.기다림('jkoros> ', Ruli)
        for 문구 in 기대:
            assert 문구 in rezulto, (signoĉeno, 문구, rezulto)
        assert 'PANIC' not in rezulto, rezulto
        return rezulto

    def Fermu(self):
        self.직렬.close()
        self.감시.close()
        if self.과정.poll() is None:
            self.과정.terminate()
            try: self.과정.wait(timeout=3)
            except subprocess.TimeoutExpired:
                self.과정.kill()
                self.과정.wait()
        self.과정.communicate()
        self.임시.cleanup()


def 보호커널(dosierujo):
    사례들 = {
        'badmem': 'movl $7, 0x00100000',
        'badport': 'movw $0x3f8, %dx\noutb %al, %dx',
        'spin': '1: jmp 1b',
        'badptr': 'movl $1,%eax\nmovl $0x00100000,%ebx\nint $0x80\ncmpl $-14,%eax\njne fail\n'
                  'movl $999,%eax\nint $0x80\ncmpl $-38,%eax\njne fail\n'
                  'xorl %ebx,%ebx\nxorl %eax,%eax\nint $0x80\nfail: movl $1,%ebx\nxorl %eax,%eax\nint $0x80',
        'fault': 'ud2',
        'badfile': '''
            movl $20,%eax
            movl $0x00100000,%ebx
            movl $empty,%ecx
            int $0x80
            cmpl $-14,%eax
            jne fail
            movl $20,%eax
            movl $name,%ebx
            movl $0x00100000,%ecx
            int $0x80
            cmpl $-14,%eax
            jne fail
            movl $21,%eax
            movl $name,%ebx
            movl $negative,%ecx
            xorl %edx,%edx
            int $0x80
            cmpl $-14,%eax
            jne fail
            movl $21,%eax
            movl $name,%ebx
            movl $empty,%ecx
            movl $1,%edx
            int $0x80
            cmpl $-22,%eax
            jne fail
            movl $20,%eax
            movl $empty,%ebx
            movl $empty,%ecx
            int $0x80
            cmpl $-22,%eax
            jne fail
            xorl %eax,%eax
            xorl %ebx,%ebx
            int $0x80
        fail:
            xorl %eax,%eax
            movl $1,%ebx
            int $0x80
        .balign 4
        name: .long 1,88
        empty: .long 0
        negative: .long -1
        ''',
    }
    항목들 = ['hello=' + str(pozicio / 'build/apps/hello.elf')]
    for Nomo, enhavo in 사례들.items():
        FONTO = dosierujo / (Nomo + '.s')
        FONTO.write_text('.code32\n.text\n.globl _start\n_start:\n' + enhavo +
                       '\nmovl $99,%ebx\nxorl %eax,%eax\nint $0x80\n.section .note.GNU-stack,"",@progbits\n')
        subprocess.run(['as', '--32', '-o', str(dosierujo / (Nomo + '.o')), str(FONTO)], check=True)
        subprocess.run(['ld', '-m', 'elf_i386', '-T', str(pozicio.parent / 'compiler/사용자배치.ld'),
                        '-o', str(dosierujo / (Nomo + '.elf')), str(dosierujo / (Nomo + '.o'))], check=True)
        항목들.append(Nomo + '=' + str(dosierujo / (Nomo + '.elf')))
    정상 = bytearray((pozicio / 'build/apps/hello.elf').read_bytes())
    변형들 = {}
    잘못 = bytearray(정상); 잘못[0] = 0; 변형들['badelf'] = 잘못
    잘못 = bytearray(정상); struct.pack_into('<I', 잘못, 24, 0x00100000); 변형들['badentry'] = 잘못
    잘못 = bytearray(정상); struct.pack_into('<I', 잘못, 28, 0x7fffffff); 변형들['badtable'] = 잘못
    잘못 = bytearray(정상); Tabelo = struct.unpack_from('<I', 잘못, 28)[0]
    struct.pack_into('<I', 잘못, Tabelo + 20, 0x7fffffff); 변형들['badsize'] = 잘못
    for Nomo, datumo in 변형들.items():
        Dosiero = dosierujo / (Nomo + '.elf'); Dosiero.write_bytes(datumo)
        항목들.append(Nomo + '=' + str(Dosiero))
    subprocess.run([sys.executable, str(pozicio / 'Iloj/묶기.py'), '-o', str(dosierujo / 'apps.bin')] + 항목들, check=True)
    FONTO = dosierujo / 'apps.s'
    FONTO.write_text('.section .rodata.apps,"a"\n.globl app_blob_start,app_blob_end\napp_blob_start:\n.incbin "' +
                   str(dosierujo / 'apps.bin') + '"\napp_blob_end:\n.section .note.GNU-stack,"",@progbits\n')
    subprocess.run(['as', '--32', '-o', str(dosierujo / 'apps.o'), str(FONTO)], check=True)
    커널 = dosierujo / 'kernel.elf'
    subprocess.run(['ld', '-m', 'elf_i386', '-T', str(pozicio / '부팅/배치.ld'), '-o', str(커널),
                    str(pozicio / 'build/boot.o'), str(pozicio / 'build/java.o'), str(pozicio / 'build/user.o'), str(dosierujo / 'apps.o')], check=True)
    return 커널


def 실행():
    rezulto = {}
    Servilo = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
    Servilo.bind(('127.0.0.1', 0))
    Servilo.settimeout(0.1)
    창구 = Servilo.getsockname()[1]
    받은것 = []
    종료 = threading.Event()
    def 되보내기():
        while not 종료.is_set():
            try: datumo, 상대 = Servilo.recvfrom(4096)
            except socket.timeout: continue
            받은것.append(datumo)
            if datumo != b'drop-me': Servilo.sendto(datumo, 상대)
    일꾼 = threading.Thread(target=되보내기, daemon=True)
    일꾼.start()
    try:
        for 종류 in ('elf', 'iso'):
            maŝino = 가상기계(pozicio / ('build/kernel.elf' if 종류 == 'elf' else 'build/kernel.iso'), 종류)
            try:
                maŝino.Komando('apps', ['hello', 'udp', 'netcheck', 'stress'])
                maŝino.Komando('run hello first second', ['separate Java ELF', 'USER MODE ring 3', 'arg: first', 'arg: second', 'Exit: 0'])
                maŝino.Komando('run missing', ['Exit: -2'])
                maŝino.Komando('net', ['NET RTL8139'])
                maŝino.Komando('run netcheck', ['UDP API CHECK PASS', 'Exit: 0'])
                for enhavo in ('hello-network', 'odd', 'even', 'repeat-123'):
                    maŝino.Komando('run udp 10.0.2.2 {} {}'.format(창구, enhavo), ['UDP SENT', 'UDP ECHO PASS', 'Exit: 0'])
                    assert enhavo.encode() in 받은것, 'servilo 서버에서 자료를 받지 못함'
                maŝino.Komando('run stress {}'.format(창구), ['UDP STRESS PASS', 'Exit: 0'])
                maŝino.Komando('run udp 10.0.2.2 {} drop-me'.format(창구), ['UDP SENT', 'UDP RECEIVE TIMEOUT/ERROR', 'Exit: 5'])
                maŝino.Komando('run hello recovered', ['arg: recovered', 'Exit: 0'])
                rezulto[종류] = maŝino.기록.decode('utf-8', 'replace')
                print('PASS: {} Uzanto ELF/ring 3/Argumentoj/UDP servilo 왕복/Horo 초과/셸 복귀'.format(종류), flush=True)
            finally:
                try: maŝino.Komando('net', [])
                except Exception: pass
                (pozicio / 'build/사용자통신-last.log').write_bytes(maŝino.기록)
                maŝino.Fermu()
        maŝino = 가상기계(pozicio / 'build/kernel.elf', reto=False)
        try:
            maŝino.Komando('net', ['NET unavailable'])
            maŝino.Komando('run udp 10.0.2.2 9 hello', ['UDP OPEN FAILED', 'Exit: 3'])
            maŝino.Komando('run hello', ['USER MODE ring 3', 'Exit: 0'])
            rezulto['no_nic'] = maŝino.기록.decode()
        finally: maŝino.Fermu()
        with tempfile.TemporaryDirectory(prefix='jkoros-protection-test-') as 임시:
            maŝino = 가상기계(보호커널(Path(임시)), reto=False)
            try:
                for Nomo, Stato in [('badmem', 142), ('badport', 141), ('badptr', 0), ('badfile', 0), ('fault', 134),
                                   ('spin', 124), ('badelf', -8), ('badentry', -8), ('badtable', -8), ('badsize', -8)]:
                    maŝino.Komando('run ' + Nomo, ['Exit: ' + str(Stato)])
                    maŝino.Komando('run hello', ['USER MODE ring 3', 'Exit: 0'])
                rezulto['protection'] = maŝino.기록.decode()
                print('PASS: Uzanto 메모리/포트 격리, 잘못된 포인터/ELF, CPU 예외, 무한 반복 Limo', flush=True)
            finally:
                (pozicio / 'build/보호시험-last.log').write_bytes(maŝino.기록)
                maŝino.Fermu()
    finally:
        종료.set()
        일꾼.join(timeout=2)
        Servilo.close()
    rezulto['host_udp_received'] = [{'length': len(datumo), 'sha256': hashlib.sha256(datumo).hexdigest()} for datumo in 받은것]
    (pozicio / 'build/사용자통신시험.json').write_text(json.dumps(rezulto, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')


if __name__ == '__main__':
    실행()
