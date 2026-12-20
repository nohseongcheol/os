#!/usr/bin/env python3
"""독립 QEMU를 디스크 없이 실행해 ELF/GRUB ISO 및 직렬/PS2 입력을 검증한다."""
import json
from pathlib import Path
import select
import socket
import subprocess
import tempfile
import time

Posicion = Path(__file__).resolve().parents[1]


def 기다리기(검사, Descripcion, Limit=15):
    끝 = time.monotonic() + Limit
    while time.monotonic() < 끝:
        resultat = 검사()
        if resultat:
            return resultat
        time.sleep(0.05)
    raise AssertionError('Ora 초과: ' + Descripcion)


def 시험(종류):
    with tempfile.TemporaryDirectory(prefix='jkoros-boot-test-') as 임시:
        임시 = Path(임시)
        직렬경로 = 임시 / 'serial.sock'
        감시경로 = 임시 / 'monitor.sock'
        Comanda = ['qemu-system-i386', '-m', '64M', '-display', 'none', '-no-reboot',
                '-serial', 'unix:' + str(직렬경로) + ',server,nowait',
                '-monitor', 'unix:' + str(감시경로) + ',server,nowait']
        Comanda += ['-kernel', str(Posicion / 'build/kernel.elf')] if 종류 == 'elf' else [
            '-cdrom', str(Posicion / 'build/kernel.iso'), '-boot', 'd']
        # 직렬 클라이언트가 연결되기 전에 출력이 유실되지 않도록 CPU를 일시 정지한다.
        Comanda += ['-S']
        과정 = subprocess.Popen(Comanda, stdout=subprocess.PIPE, stderr=subprocess.PIPE)
        직렬 = socket.socket(socket.AF_UNIX)
        감시 = socket.socket(socket.AF_UNIX)
        기록 = bytearray()
        try:
            def 소켓준비():
                if 과정.poll() is not None:
                    raise AssertionError(과정.stderr.read().decode('utf-8', 'replace'))
                return 직렬경로.exists() and 감시경로.exists()
            기다리기(소켓준비, 'QEMU Socket')
            직렬.connect(str(직렬경로))
            감시.connect(str(감시경로))
            직렬.setblocking(False)
            감시.sendall(b'cont\n')

            def 포함(문자열, Executar_2=0):
                Lectura, _, _ = select.select([직렬], [], [], 0.1)
                if Lectura:
                    자료 = 직렬.recv(65536)
                    if not 자료:
                        raise AssertionError('직렬 Se_connectar 종료')
                    기록.extend(자료)
                if 과정.poll() is not None:
                    raise AssertionError('QEMU 비정상 종료: ' + str(과정.returncode))
                return 문자열.encode('utf-8') in 기록[Executar_2:]

            def 명령시험(Entrada, 기대):
                Executar_2 = len(기록)
                직렬.sendall(Entrada.encode('ascii'))
                기다리기(lambda: 포함(기대, Executar_2), 기대)
                기다리기(lambda: 포함('jkoros> ', Executar_2), 'Comanda 후 프롬프트')

            기다리기(lambda: 포함('READY'), 종류 + ' 부팅')
            assert b'JAVA SELFTEST PASS' in 기록
            assert 'Java 기계어 커널 Executar_2'.encode() in 기록
            명령시험('info\r\n', 'embedded subset JVM / polling kernel')
            명령시험('help\n', 'free N | echo TEXT')
            명령시험('mem\n', ' / 8 (각 4096바이트)')
            명령시험('echo natix\bve\n', 'native\r\n')
            for 번호 in range(8):
                명령시험('alloc\n', '구역 번호: ' + str(번호))
            명령시험('alloc\n', '구역 번호: -1')
            명령시험('free 3\n', '반환됨')
            명령시험('free 3\n', '할당되지 않은 구역')
            명령시험('free 99\n', '사용법: free 0..7')
            명령시험('alloc\n', '구역 번호: 3')
            명령시험('free 0\n', '반환됨')
            명령시험('test\n', 'JAVA SELFTEST PASS')
            명령시험('unknown\n', '알 수 없는 명령입니다')
            명령시험('clear\n', 'jkoros> ')

            # GUI 자판과 동일한 PS/2 장치를 통해 명령을 주입한다.
            Executar_2 = len(기록)
            for 키 in ('i', 'n', 'f', 'o', 'ret'):
                감시.sendall(('sendkey ' + 키 + ' 30\n').encode())
                time.sleep(0.09)
            기다리기(lambda: 포함('embedded subset JVM / polling kernel', Executar_2), 'PS/2 info Entrada')
            명령시험('echo ' + 'a' * 150 + '\n', 'a' * 123)
            직렬.sendall(b'halt\n')
            기다리기(lambda: 포함('HALTED'), '정지 Comanda')
            assert b'PANIC' not in 기록 and b'SELFTEST FAIL' not in 기록
            print('PASS: {} 부팅, Java 자체 시험, 직렬 Comanda, PS/2 Entrada, 할당/반환, 정지'.format(종류))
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
    resultat = {종류: 시험(종류) for 종류 in ('elf', 'iso')}
    (Posicion / 'build/부팅시험.json').write_text(json.dumps(resultat, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')
