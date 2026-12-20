#!/usr/bin/env python3
"""실제 ring 3 ELF/호스트 UDP 왕복/Заштити ГРЕШКА/време 제한/잘못된 ELF를 검증한다."""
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

Положај = Path(__file__).resolve().parents[1]


class 가상기계:
    def __init__(self, ПУТАЊА, 종류='elf', рачунарска_мрежа=True, 저장매체=None):
        self.임시 = tempfile.TemporaryDirectory(prefix='jkoros-user-test-')
        директоријум = Path(self.임시.name)
        self.기록 = bytearray()
        self.직렬 = socket.socket(socket.AF_UNIX)
        self.감시 = socket.socket(socket.AF_UNIX)
        직렬경로, 감시경로 = директоријум / 'serial.sock', директоријум / 'monitor.sock'
        Наредба = ['qemu-system-i386', '-m', '64M', '-display', 'none', '-no-reboot', '-S',
                '-serial', 'unix:' + str(직렬경로) + ',server,nowait',
                '-monitor', 'unix:' + str(감시경로) + ',server,nowait']
        Наредба += ['-netdev', 'user,id=net0', '-device', 'rtl8139,netdev=net0'] if рачунарска_мрежа else ['-net', 'none']
        Наредба += ['-kernel', str(ПУТАЊА)] if 종류 == 'elf' else ['-cdrom', str(ПУТАЊА), '-boot', 'd']
        if 저장매체 is not None:
            Наредба += ['-drive', 'file=' + str(저장매체) + ',format=raw,if=ide,index=0']
        self.과정 = subprocess.Popen(Наредба, stdout=subprocess.PIPE, stderr=subprocess.PIPE)
        try:
            끝 = time.monotonic() + 10
            while not (직렬경로.exists() and 감시경로.exists()):
                if self.과정.poll() is not None:
                    raise AssertionError(self.과정.stderr.read().decode())
                if time.monotonic() > 끝: raise AssertionError('QEMU Покрени време 초과')
                time.sleep(0.03)
            self.직렬.connect(str(직렬경로))
            self.감시.connect(str(감시경로))
            self.직렬.setblocking(False)
            self.감시.sendall(b'cont\n')
            self.기다림('jkoros> ')
        except BaseException:
            self.Затворен()
            raise

    def 기다림(self, 문구, Покрени=0, 제한=15):
        끝 = time.monotonic() + 제한
        while time.monotonic() < 끝:
            if 문구.encode() in self.기록[Покрени:]:
                return self.기록[Покрени:].decode('utf-8', 'replace')
            Чита, _, _ = select.select([self.직렬], [], [], 0.1)
            if Чита:
                податак = self.직렬.recv(65536)
                if not податак: break
                self.기록.extend(податак)
            if self.과정.poll() is not None: break
        raise AssertionError('대기 실패: ' + 문구 + '\n' + self.기록.decode('utf-8', 'replace'))

    def Наредба(self, 문자열, 기대):
        Покрени = len(self.기록)
        self.직렬.sendall((문자열 + '\n').encode())
        ИСХОД = self.기다림('jkoros> ', Покрени)
        for 문구 in 기대:
            assert 문구 in ИСХОД, (문자열, 문구, ИСХОД)
        assert 'PANIC' not in ИСХОД, ИСХОД
        return ИСХОД

    def Затворен(self):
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


def 보호커널(директоријум):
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
    항목들 = ['hello=' + str(Положај / 'build/apps/hello.elf')]
    for Назив, Садржај in 사례들.items():
        ИЗВОР = директоријум / (Назив + '.s')
        ИЗВОР.write_text('.code32\n.text\n.globl _start\n_start:\n' + Садржај +
                       '\nmovl $99,%ebx\nxorl %eax,%eax\nint $0x80\n.section .note.GNU-stack,"",@progbits\n')
        subprocess.run(['as', '--32', '-o', str(директоријум / (Назив + '.o')), str(ИЗВОР)], check=True)
        subprocess.run(['ld', '-m', 'elf_i386', '-T', str(Положај.parent / 'compiler/사용자배치.ld'),
                        '-o', str(директоријум / (Назив + '.elf')), str(директоријум / (Назив + '.o'))], check=True)
        항목들.append(Назив + '=' + str(директоријум / (Назив + '.elf')))
    정상 = bytearray((Положај / 'build/apps/hello.elf').read_bytes())
    변형들 = {}
    잘못 = bytearray(정상); 잘못[0] = 0; 변형들['badelf'] = 잘못
    잘못 = bytearray(정상); struct.pack_into('<I', 잘못, 24, 0x00100000); 변형들['badentry'] = 잘못
    잘못 = bytearray(정상); struct.pack_into('<I', 잘못, 28, 0x7fffffff); 변형들['badtable'] = 잘못
    잘못 = bytearray(정상); Табела = struct.unpack_from('<I', 잘못, 28)[0]
    struct.pack_into('<I', 잘못, Табела + 20, 0x7fffffff); 변형들['badsize'] = 잘못
    for Назив, податак in 변형들.items():
        Датотека = директоријум / (Назив + '.elf'); Датотека.write_bytes(податак)
        항목들.append(Назив + '=' + str(Датотека))
    subprocess.run([sys.executable, str(Положај / 'Алати/묶기.py'), '-o', str(директоријум / 'apps.bin')] + 항목들, check=True)
    ИЗВОР = директоријум / 'apps.s'
    ИЗВОР.write_text('.section .rodata.apps,"a"\n.globl app_blob_start,app_blob_end\napp_blob_start:\n.incbin "' +
                   str(директоријум / 'apps.bin') + '"\napp_blob_end:\n.section .note.GNU-stack,"",@progbits\n')
    subprocess.run(['as', '--32', '-o', str(директоријум / 'apps.o'), str(ИЗВОР)], check=True)
    커널 = директоријум / 'kernel.elf'
    subprocess.run(['ld', '-m', 'elf_i386', '-T', str(Положај / '부팅/배치.ld'), '-o', str(커널),
                    str(Положај / 'build/boot.o'), str(Положај / 'build/java.o'), str(Положај / 'build/user.o'), str(директоријум / 'apps.o')], check=True)
    return 커널


def 실행():
    ИСХОД = {}
    Сервер = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
    Сервер.bind(('127.0.0.1', 0))
    Сервер.settimeout(0.1)
    창구 = Сервер.getsockname()[1]
    받은것 = []
    종료 = threading.Event()
    def 되보내기():
        while not 종료.is_set():
            try: податак, 상대 = Сервер.recvfrom(4096)
            except socket.timeout: continue
            받은것.append(податак)
            if податак != b'drop-me': Сервер.sendto(податак, 상대)
    일꾼 = threading.Thread(target=되보내기, daemon=True)
    일꾼.start()
    try:
        for 종류 in ('elf', 'iso'):
            기계 = 가상기계(Положај / ('build/kernel.elf' if 종류 == 'elf' else 'build/kernel.iso'), 종류)
            try:
                기계.Наредба('apps', ['hello', 'udp', 'netcheck', 'stress'])
                기계.Наредба('run hello first second', ['separate Java ELF', 'USER MODE ring 3', 'arg: first', 'arg: second', 'Exit: 0'])
                기계.Наредба('run missing', ['Exit: -2'])
                기계.Наредба('net', ['NET RTL8139'])
                기계.Наредба('run netcheck', ['UDP API CHECK PASS', 'Exit: 0'])
                for Садржај in ('hello-network', 'odd', 'even', 'repeat-123'):
                    기계.Наредба('run udp 10.0.2.2 {} {}'.format(창구, Садржај), ['UDP SENT', 'UDP ECHO PASS', 'Exit: 0'])
                    assert Садржај.encode() in 받은것, '호스트 서버에서 자료를 받지 못함'
                기계.Наредба('run stress {}'.format(창구), ['UDP STRESS PASS', 'Exit: 0'])
                기계.Наредба('run udp 10.0.2.2 {} drop-me'.format(창구), ['UDP SENT', 'UDP RECEIVE TIMEOUT/ERROR', 'Exit: 5'])
                기계.Наредба('run hello recovered', ['arg: recovered', 'Exit: 0'])
                ИСХОД[종류] = 기계.기록.decode('utf-8', 'replace')
                print('PASS: {} Корисник ELF/ring 3/Аргументи/UDP 호스트 왕복/време 초과/셸 복귀'.format(종류), flush=True)
            finally:
                try: 기계.Наредба('net', [])
                except Exception: pass
                (Положај / 'build/사용자통신-last.log').write_bytes(기계.기록)
                기계.Затворен()
        기계 = 가상기계(Положај / 'build/kernel.elf', рачунарска_мрежа=False)
        try:
            기계.Наредба('net', ['NET unavailable'])
            기계.Наредба('run udp 10.0.2.2 9 hello', ['UDP OPEN FAILED', 'Exit: 3'])
            기계.Наредба('run hello', ['USER MODE ring 3', 'Exit: 0'])
            ИСХОД['no_nic'] = 기계.기록.decode()
        finally: 기계.Затворен()
        with tempfile.TemporaryDirectory(prefix='jkoros-protection-test-') as 임시:
            기계 = 가상기계(보호커널(Path(임시)), рачунарска_мрежа=False)
            try:
                for Назив, 상태 in [('badmem', 142), ('badport', 141), ('badptr', 0), ('badfile', 0), ('fault', 134),
                                   ('spin', 124), ('badelf', -8), ('badentry', -8), ('badtable', -8), ('badsize', -8)]:
                    기계.Наредба('run ' + Назив, ['Exit: ' + str(상태)])
                    기계.Наредба('run hello', ['USER MODE ring 3', 'Exit: 0'])
                ИСХОД['protection'] = 기계.기록.decode()
                print('PASS: Корисник 메모리/포트 격리, 잘못된 포인터/ELF, CPU 예외, 무한 반복 제한', flush=True)
            finally:
                (Положај / 'build/보호시험-last.log').write_bytes(기계.기록)
                기계.Затворен()
    finally:
        종료.set()
        일꾼.join(timeout=2)
        Сервер.close()
    ИСХОД['host_udp_received'] = [{'length': len(податак), 'sha256': hashlib.sha256(податак).hexdigest()} for податак in 받은것]
    (Положај / 'build/사용자통신시험.json').write_text(json.dumps(ИСХОД, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')


if __name__ == '__main__':
    실행()
