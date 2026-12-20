#!/usr/bin/env python3
"""독립 QEMU를 디스크 없이 실행해 ELF/GRUB ISO 및 직렬/PS2 입력을 검증한다."""
import json
from pathlib import Path
import select
import socket
import subprocess
import tempfile
import time

Položaj = Path(__file__).resolve().parents[1]


def 기다리기(검사, Opis, Ograničenje=15):
    끝 = time.monotonic() + Ograničenje
    while time.monotonic() < 끝:
        REZULTAT = 검사()
        if REZULTAT:
            return REZULTAT
        time.sleep(0.05)
    raise AssertionError('TIME_VALUE 초과: ' + Opis)


def Testovi(종류):
    with tempfile.TemporaryDirectory(prefix='jkoros-boot-test-') as 임시:
        임시 = Path(임시)
        직렬경로 = 임시 / 'serial.sock'
        monitor_put = 임시 / 'monitor.sock'
        Naredba = ['qemu-system-i386', '-m', '64M', '-display', 'none', '-no-reboot',
                '-serial', 'unix:' + str(직렬경로) + ',server,nowait',
                '-monitor', 'unix:' + str(monitor_put) + ',server,nowait']
        Naredba += ['-kernel', str(Položaj / 'build/kernel.elf')] if 종류 == 'elf' else [
            '-cdrom', str(Položaj / 'build/kernel.iso'), '-boot', 'd']
        # 직렬 클라이언트가 연결되기 전에 출력이 유실되지 않도록 CPU를 일시 정지한다.
        Naredba += ['-S']
        Proces_VALUE = subprocess.Popen(Naredba, stdout=subprocess.PIPE, stderr=subprocess.PIPE)
        직렬 = socket.socket(socket.AF_UNIX)
        monitor_VALUE = socket.socket(socket.AF_UNIX)
        LOG_zapis = bytearray()
        try:
            def 소켓준비():
                if Proces_VALUE.poll() is not None:
                    raise AssertionError(Proces_VALUE.stderr.read().decode('utf-8', 'replace'))
                return 직렬경로.exists() and monitor_put.exists()
            기다리기(소켓준비, 'QEMU Priključak')
            직렬.connect(str(직렬경로))
            monitor_VALUE.connect(str(monitor_put))
            직렬.setblocking(False)
            monitor_VALUE.sendall(b'cont\n')

            def 포함(niz_VALUE, Pokreni=0):
                Čitaj, _, _ = select.select([직렬], [], [], 0.1)
                if Čitaj:
                    podaci = 직렬.recv(65536)
                    if not podaci:
                        raise AssertionError('직렬 Spoji_se Izlaz_program')
                    LOG_zapis.extend(podaci)
                if Proces_VALUE.poll() is not None:
                    raise AssertionError('QEMU 비정상 Izlaz_program: ' + str(Proces_VALUE.returncode))
                return niz_VALUE.encode('utf-8') in LOG_zapis[Pokreni:]

            def 명령시험(Unos, 기대):
                Pokreni = len(LOG_zapis)
                직렬.sendall(Unos.encode('ascii'))
                기다리기(lambda: 포함(기대, Pokreni), 기대)
                기다리기(lambda: 포함('jkoros> ', Pokreni), 'Naredba 후 프롬프트')

            기다리기(lambda: 포함('READY'), 종류 + ' 부팅')
            assert b'JAVA SELFTEST PASS' in LOG_zapis
            assert 'Java 기계어 jezgra_sustava_VALUE Pokreni'.encode() in LOG_zapis
            명령시험('info\r\n', 'embedded subset JVM / polling kernel')
            명령시험('help\n', 'free N | echo TEXT')
            명령시험('mem\n', ' / 8 (각 4096바이트)')
            명령시험('echo natix\bve\n', 'native\r\n')
            for INDEX in range(8):
                명령시험('alloc\n', 'sekcija_VALUE INDEX: ' + str(INDEX))
            명령시험('alloc\n', 'sekcija_VALUE INDEX: -1')
            명령시험('free 3\n', '반환됨')
            명령시험('free 3\n', '할당되지 않은 sekcija_VALUE')
            명령시험('free 99\n', '사용법: free 0..7')
            명령시험('alloc\n', 'sekcija_VALUE INDEX: 3')
            명령시험('free 0\n', '반환됨')
            명령시험('test\n', 'JAVA SELFTEST PASS')
            명령시험('unknown\n', '알 broj 없는 명령입니다')
            명령시험('clear\n', 'jkoros> ')

            # GUI 자판과 동일한 PS/2 장치를 통해 명령을 주입한다.
            Pokreni = len(LOG_zapis)
            for Ključ_VALUE in ('i', 'n', 'f', 'o', 'ret'):
                monitor_VALUE.sendall(('sendkey ' + Ključ_VALUE + ' 30\n').encode())
                time.sleep(0.09)
            기다리기(lambda: 포함('embedded subset JVM / polling kernel', Pokreni), 'PS/2 info Unos')
            명령시험('echo ' + 'a' * 150 + '\n', 'a' * 123)
            직렬.sendall(b'halt\n')
            기다리기(lambda: 포함('HALTED'), '정지 Naredba')
            assert b'PANIC' not in LOG_zapis and b'SELFTEST FAIL' not in LOG_zapis
            print('PASS: {} 부팅, Java vlastiti Testovi, 직렬 Naredba, PS/2 Unos, dodijeli_Pohrana/vratiti_KR, 정지'.format(종류))
            return LOG_zapis.decode('utf-8', 'replace')
        finally:
            직렬.close()
            monitor_VALUE.close()
            Proces_VALUE.terminate()
            try:
                Proces_VALUE.wait(timeout=3)
            except subprocess.TimeoutExpired:
                Proces_VALUE.kill()
                Proces_VALUE.wait()


if __name__ == '__main__':
    REZULTAT = {종류: Testovi(종류) for 종류 in ('elf', 'iso')}
    (Položaj / 'build/부팅시험.json').write_text(json.dumps(REZULTAT, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')
