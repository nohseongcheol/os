#!/usr/bin/env python3
"""실제 ring 3 ELF/host UDP 왕복/Šćitaś Zmólka/cas Limit/잘못된 ELF를 검증한다."""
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

Pozicija = Path(__file__).resolve().parents[1]


class 가상기계:
    def __init__(self, 경로, 종류='elf', 망=True, 저장매체=None):
        self.임시 = tempfile.TemporaryDirectory(prefix='jkoros-user-test-')
        zarědnik = Path(self.임시.name)
        self.기록 = bytearray()
        self.직렬 = socket.socket(socket.AF_UNIX)
        self.감시 = socket.socket(socket.AF_UNIX)
        직렬경로, 감시경로 = zarědnik / 'serial.sock', zarědnik / 'monitor.sock'
        명령 = ['qemu-system-i386', '-m', '64M', '-display', 'none', '-no-reboot', '-S',
                '-serial', 'unix:' + str(직렬경로) + ',server,nowait',
                '-monitor', 'unix:' + str(감시경로) + ',server,nowait']
        명령 += ['-netdev', 'user,id=net0', '-device', 'rtl8139,netdev=net0'] if 망 else ['-net', 'none']
        명령 += ['-kernel', str(경로)] if 종류 == 'elf' else ['-cdrom', str(경로), '-boot', 'd']
        if 저장매체 is not None:
            명령 += ['-drive', 'file=' + str(저장매체) + ',format=raw,if=ide,index=0']
        self.과정 = subprocess.Popen(명령, stdout=subprocess.PIPE, stderr=subprocess.PIPE)
        try:
            끝 = time.monotonic() + 10
            while not (직렬경로.exists() and 감시경로.exists()):
                if self.과정.poll() is not None:
                    raise AssertionError(self.과정.stderr.read().decode())
                if time.monotonic() > 끝: raise AssertionError('QEMU 시작 cas 초과')
                time.sleep(0.03)
            self.직렬.connect(str(직렬경로))
            self.감시.connect(str(감시경로))
            self.직렬.setblocking(False)
            self.감시.sendall(b'cont\n')
            self.기다림('jkoros> ')
        except BaseException:
            self.Zacyniś()
            raise

    def 기다림(self, 문구, 시작=0, Limit=15):
        끝 = time.monotonic() + Limit
        while time.monotonic() < 끝:
            if 문구.encode() in self.기록[시작:]:
                return self.기록[시작:].decode('utf-8', 'replace')
            읽기, _, _ = select.select([self.직렬], [], [], 0.1)
            if 읽기:
                자료 = self.직렬.recv(65536)
                if not 자료: break
                self.기록.extend(자료)
            if self.과정.poll() is not None: break
        raise AssertionError('대기 실패: ' + 문구 + '\n' + self.기록.decode('utf-8', 'replace'))

    def 명령(self, 문자열, 기대):
        시작 = len(self.기록)
        self.직렬.sendall((문자열 + '\n').encode())
        wuslědk = self.기다림('jkoros> ', 시작)
        for 문구 in 기대:
            assert 문구 in wuslědk, (문자열, 문구, wuslědk)
        assert 'PANIC' not in wuslědk, wuslědk
        return wuslědk

    def Zacyniś(self):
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


def 보호커널(zarědnik):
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
    항목들 = ['hello=' + str(Pozicija / 'build/apps/hello.elf')]
    for mě, Wopśimjeśe in 사례들.items():
        Žrědłowy_kod = zarědnik / (mě + '.s')
        Žrědłowy_kod.write_text('.code32\n.text\n.globl _start\n_start:\n' + Wopśimjeśe +
                       '\nmovl $99,%ebx\nxorl %eax,%eax\nint $0x80\n.section .note.GNU-stack,"",@progbits\n')
        subprocess.run(['as', '--32', '-o', str(zarědnik / (mě + '.o')), str(Žrědłowy_kod)], check=True)
        subprocess.run(['ld', '-m', 'elf_i386', '-T', str(Pozicija.parent / 'compiler/사용자배치.ld'),
                        '-o', str(zarědnik / (mě + '.elf')), str(zarědnik / (mě + '.o'))], check=True)
        항목들.append(mě + '=' + str(zarědnik / (mě + '.elf')))
    정상 = bytearray((Pozicija / 'build/apps/hello.elf').read_bytes())
    변형들 = {}
    잘못 = bytearray(정상); 잘못[0] = 0; 변형들['badelf'] = 잘못
    잘못 = bytearray(정상); struct.pack_into('<I', 잘못, 24, 0x00100000); 변형들['badentry'] = 잘못
    잘못 = bytearray(정상); struct.pack_into('<I', 잘못, 28, 0x7fffffff); 변형들['badtable'] = 잘못
    잘못 = bytearray(정상); Tabela = struct.unpack_from('<I', 잘못, 28)[0]
    struct.pack_into('<I', 잘못, Tabela + 20, 0x7fffffff); 변형들['badsize'] = 잘못
    for mě, 자료 in 변형들.items():
        Dataja = zarědnik / (mě + '.elf'); Dataja.write_bytes(자료)
        항목들.append(mě + '=' + str(Dataja))
    subprocess.run([sys.executable, str(Pozicija / 'Rědy/묶기.py'), '-o', str(zarědnik / 'apps.bin')] + 항목들, check=True)
    Žrědłowy_kod = zarědnik / 'apps.s'
    Žrědłowy_kod.write_text('.section .rodata.apps,"a"\n.globl app_blob_start,app_blob_end\napp_blob_start:\n.incbin "' +
                   str(zarědnik / 'apps.bin') + '"\napp_blob_end:\n.section .note.GNU-stack,"",@progbits\n')
    subprocess.run(['as', '--32', '-o', str(zarědnik / 'apps.o'), str(Žrědłowy_kod)], check=True)
    커널 = zarědnik / 'kernel.elf'
    subprocess.run(['ld', '-m', 'elf_i386', '-T', str(Pozicija / '부팅/배치.ld'), '-o', str(커널),
                    str(Pozicija / 'build/boot.o'), str(Pozicija / 'build/java.o'), str(Pozicija / 'build/user.o'), str(zarědnik / 'apps.o')], check=True)
    return 커널


def 실행():
    wuslědk = {}
    Serwer = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
    Serwer.bind(('127.0.0.1', 0))
    Serwer.settimeout(0.1)
    창구 = Serwer.getsockname()[1]
    받은것 = []
    종료 = threading.Event()
    def 되보내기():
        while not 종료.is_set():
            try: 자료, 상대 = Serwer.recvfrom(4096)
            except socket.timeout: continue
            받은것.append(자료)
            if 자료 != b'drop-me': Serwer.sendto(자료, 상대)
    일꾼 = threading.Thread(target=되보내기, daemon=True)
    일꾼.start()
    try:
        for 종류 in ('elf', 'iso'):
            mašina = 가상기계(Pozicija / ('build/kernel.elf' if 종류 == 'elf' else 'build/kernel.iso'), 종류)
            try:
                mašina.명령('apps', ['hello', 'udp', 'netcheck', 'stress'])
                mašina.명령('run hello first second', ['separate Java ELF', 'USER MODE ring 3', 'arg: first', 'arg: second', 'Exit: 0'])
                mašina.명령('run missing', ['Exit: -2'])
                mašina.명령('net', ['NET RTL8139'])
                mašina.명령('run netcheck', ['UDP API CHECK PASS', 'Exit: 0'])
                for Wopśimjeśe in ('hello-network', 'odd', 'even', 'repeat-123'):
                    mašina.명령('run udp 10.0.2.2 {} {}'.format(창구, Wopśimjeśe), ['UDP SENT', 'UDP ECHO PASS', 'Exit: 0'])
                    assert Wopśimjeśe.encode() in 받은것, 'host 서버에서 자료를 받지 못함'
                mašina.명령('run stress {}'.format(창구), ['UDP STRESS PASS', 'Exit: 0'])
                mašina.명령('run udp 10.0.2.2 {} drop-me'.format(창구), ['UDP SENT', 'UDP RECEIVE TIMEOUT/ERROR', 'Exit: 5'])
                mašina.명령('run hello recovered', ['arg: recovered', 'Exit: 0'])
                wuslědk[종류] = mašina.기록.decode('utf-8', 'replace')
                print('PASS: {} Wužywaŕ ELF/ring 3/인수/UDP host 왕복/cas 초과/셸 복귀'.format(종류), flush=True)
            finally:
                try: mašina.명령('net', [])
                except Exception: pass
                (Pozicija / 'build/사용자통신-last.log').write_bytes(mašina.기록)
                mašina.Zacyniś()
        mašina = 가상기계(Pozicija / 'build/kernel.elf', 망=False)
        try:
            mašina.명령('net', ['NET unavailable'])
            mašina.명령('run udp 10.0.2.2 9 hello', ['UDP OPEN FAILED', 'Exit: 3'])
            mašina.명령('run hello', ['USER MODE ring 3', 'Exit: 0'])
            wuslědk['no_nic'] = mašina.기록.decode()
        finally: mašina.Zacyniś()
        with tempfile.TemporaryDirectory(prefix='jkoros-protection-test-') as 임시:
            mašina = 가상기계(보호커널(Path(임시)), 망=False)
            try:
                for mě, 상태 in [('badmem', 142), ('badport', 141), ('badptr', 0), ('badfile', 0), ('fault', 134),
                                   ('spin', 124), ('badelf', -8), ('badentry', -8), ('badtable', -8), ('badsize', -8)]:
                    mašina.명령('run ' + mě, ['Exit: ' + str(상태)])
                    mašina.명령('run hello', ['USER MODE ring 3', 'Exit: 0'])
                wuslědk['protection'] = mašina.기록.decode()
                print('PASS: Wužywaŕ 메모리/포트 격리, 잘못된 포인터/ELF, CPU 예외, 무한 반복 Limit', flush=True)
            finally:
                (Pozicija / 'build/보호시험-last.log').write_bytes(mašina.기록)
                mašina.Zacyniś()
    finally:
        종료.set()
        일꾼.join(timeout=2)
        Serwer.close()
    wuslědk['host_udp_received'] = [{'length': len(자료), 'sha256': hashlib.sha256(자료).hexdigest()} for 자료 in 받은것]
    (Pozicija / 'build/사용자통신시험.json').write_text(json.dumps(wuslědk, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')


if __name__ == '__main__':
    실행()
