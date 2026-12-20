#!/usr/bin/env python3
"""독립 QEMU를 디스크 없이 실행해 ELF/GRUB ISO 및 직렬/PS2 입력을 검증한다."""
import json
from pathlib import Path
import select
import socket
import subprocess
import tempfile
import time

pozicio = Path(__file__).resolve().parents[1]


def 기다리기(검사, Priskribo, Limo=15):
    끝 = time.monotonic() + Limo
    while time.monotonic() < 끝:
        rezulto = 검사()
        if rezulto:
            return rezulto
        time.sleep(0.05)
    raise AssertionError('Horo 초과: ' + Priskribo)


def 시험(종류):
    with tempfile.TemporaryDirectory(prefix='jkoros-boot-test-') as 임시:
        임시 = Path(임시)
        직렬경로 = 임시 / 'serial.sock'
        감시경로 = 임시 / 'monitor.sock'
        Komando = ['qemu-system-i386', '-m', '64M', '-display', 'none', '-no-reboot',
                '-serial', 'unix:' + str(직렬경로) + ',server,nowait',
                '-monitor', 'unix:' + str(감시경로) + ',server,nowait']
        Komando += ['-kernel', str(pozicio / 'build/kernel.elf')] if 종류 == 'elf' else [
            '-cdrom', str(pozicio / 'build/kernel.iso'), '-boot', 'd']
        # 직렬 클라이언트가 연결되기 전에 출력이 유실되지 않도록 CPU를 일시 정지한다.
        Komando += ['-S']
        과정 = subprocess.Popen(Komando, stdout=subprocess.PIPE, stderr=subprocess.PIPE)
        직렬 = socket.socket(socket.AF_UNIX)
        감시 = socket.socket(socket.AF_UNIX)
        기록 = bytearray()
        try:
            def 소켓준비():
                if 과정.poll() is not None:
                    raise AssertionError(과정.stderr.read().decode('utf-8', 'replace'))
                return 직렬경로.exists() and 감시경로.exists()
            기다리기(소켓준비, 'QEMU Konekt_interfaco')
            직렬.connect(str(직렬경로))
            감시.connect(str(감시경로))
            직렬.setblocking(False)
            감시.sendall(b'cont\n')

            def 포함(signoĉeno, Ruli=0):
                Lego, _, _ = select.select([직렬], [], [], 0.1)
                if Lego:
                    datumo = 직렬.recv(65536)
                    if not datumo:
                        raise AssertionError('직렬 Konekti 종료')
                    기록.extend(datumo)
                if 과정.poll() is not None:
                    raise AssertionError('QEMU 비정상 종료: ' + str(과정.returncode))
                return signoĉeno.encode('utf-8') in 기록[Ruli:]

            def 명령시험(Enigo, 기대):
                Ruli = len(기록)
                직렬.sendall(Enigo.encode('ascii'))
                기다리기(lambda: 포함(기대, Ruli), 기대)
                기다리기(lambda: 포함('jkoros> ', Ruli), 'Komando 후 프롬프트')

            기다리기(lambda: 포함('READY'), 종류 + ' 부팅')
            assert b'JAVA SELFTEST PASS' in 기록
            assert 'Java 기계어 커널 Ruli'.encode() in 기록
            명령시험('info\r\n', 'embedded subset JVM / polling kernel')
            명령시험('help\n', 'free N | echo TEXT')
            명령시험('mem\n', ' / 8 (각 4096바이트)')
            명령시험('echo natix\bve\n', 'native\r\n')
            for indekso in range(8):
                명령시험('alloc\n', '구역 indekso: ' + str(indekso))
            명령시험('alloc\n', '구역 indekso: -1')
            명령시험('free 3\n', '반환됨')
            명령시험('free 3\n', '할당되지 않은 구역')
            명령시험('free 99\n', '사용법: free 0..7')
            명령시험('alloc\n', '구역 indekso: 3')
            명령시험('free 0\n', '반환됨')
            명령시험('test\n', 'JAVA SELFTEST PASS')
            명령시험('unknown\n', '알 nombro 없는 명령입니다')
            명령시험('clear\n', 'jkoros> ')

            # GUI 자판과 동일한 PS/2 장치를 통해 명령을 주입한다.
            Ruli = len(기록)
            for 키 in ('i', 'n', 'f', 'o', 'ret'):
                감시.sendall(('sendkey ' + 키 + ' 30\n').encode())
                time.sleep(0.09)
            기다리기(lambda: 포함('embedded subset JVM / polling kernel', Ruli), 'PS/2 info Enigo')
            명령시험('echo ' + 'a' * 150 + '\n', 'a' * 123)
            직렬.sendall(b'halt\n')
            기다리기(lambda: 포함('HALTED'), '정지 Komando')
            assert b'PANIC' not in 기록 and b'SELFTEST FAIL' not in 기록
            print('PASS: {} 부팅, Java 자체 시험, 직렬 Komando, PS/2 Enigo, 할당/반환, 정지'.format(종류))
            return 기록.decode('utf-8', 'replace')
        finally:
            직렬.close()
            감시.close()
            과정.terminate()
            try:
                과정.wait(timeout=3)
            except subprocess.TimeoutExpired:
                과정.kill()
                과정.wait()


if __name__ == '__main__':
    rezulto = {종류: 시험(종류) for 종류 in ('elf', 'iso')}
    (pozicio / 'build/부팅시험.json').write_text(json.dumps(rezulto, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')
