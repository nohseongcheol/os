#!/usr/bin/env python3
"""독립 QEMU를 디스크 없이 실행해 ELF/GRUB ISO 및 직렬/PS2 입력을 검증한다."""
import json
from pathlib import Path
import select
import socket
import subprocess
import tempfile
import time

yerinə_qoymaq = Path(__file__).resolve().parents[1]


def 기다리기(검사, İzah, 제한=15):
    끝 = time.monotonic() + 제한
    while time.monotonic() < 끝:
        ölçü = 검사()
        if ölçü:
            return ölçü
        time.sleep(0.05)
    raise AssertionError('TIME_VALUE 초과: ' + İzah)


def 시험(tip):
    with tempfile.TemporaryDirectory(prefix='jkoros-boot-test-') as 임시:
        임시 = Path(임시)
        직렬경로 = 임시 / 'serial.sock'
        monitor_yol = 임시 / 'monitor.sock'
        Əmr = ['qemu-system-i386', '-m', '64M', '-display', 'none', '-no-reboot',
                '-serial', 'unix:' + str(직렬경로) + ',server,nowait',
                '-monitor', 'unix:' + str(monitor_yol) + ',server,nowait']
        Əmr += ['-kernel', str(yerinə_qoymaq / 'build/kernel.elf')] if tip == 'elf' else [
            '-cdrom', str(yerinə_qoymaq / 'build/kernel.iso'), '-boot', 'd']
        # 직렬 클라이언트가 연결되기 전에 출력이 유실되지 않도록 CPU를 일시 정지한다.
        Əmr += ['-S']
        Proses_VALUE = subprocess.Popen(Əmr, stdout=subprocess.PIPE, stderr=subprocess.PIPE)
        직렬 = socket.socket(socket.AF_UNIX)
        monitor_VALUE = socket.socket(socket.AF_UNIX)
        LOG_yaz = bytearray()
        try:
            def 소켓준비():
                if Proses_VALUE.poll() is not None:
                    raise AssertionError(Proses_VALUE.stderr.read().decode('utf-8', 'replace'))
                return 직렬경로.exists() and monitor_yol.exists()
            기다리기(소켓준비, 'QEMU 소켓')
            직렬.connect(str(직렬경로))
            monitor_VALUE.connect(str(monitor_yol))
            직렬.setblocking(False)
            monitor_VALUE.sendall(b'cont\n')

            def 포함(sətir_VALUE, İcra_Et=0):
                Oxuma, _, _ = select.select([직렬], [], [], 0.1)
                if Oxuma:
                    verilənlər = 직렬.recv(65536)
                    if not verilənlər:
                        raise AssertionError('직렬 Bağlan Çıxış_proqram')
                    LOG_yaz.extend(verilənlər)
                if Proses_VALUE.poll() is not None:
                    raise AssertionError('QEMU 비정상 Çıxış_proqram: ' + str(Proses_VALUE.returncode))
                return sətir_VALUE.encode('utf-8') in LOG_yaz[İcra_Et:]

            def 명령시험(giriş, 기대):
                İcra_Et = len(LOG_yaz)
                직렬.sendall(giriş.encode('ascii'))
                기다리기(lambda: 포함(기대, İcra_Et), 기대)
                기다리기(lambda: 포함('jkoros> ', İcra_Et), 'Əmr 후 프롬프트')

            기다리기(lambda: 포함('READY'), tip + ' 부팅')
            assert b'JAVA SELFTEST PASS' in LOG_yaz
            assert 'Java 기계어 nüvə_VALUE İcra_Et'.encode() in LOG_yaz
            명령시험('info\r\n', 'embedded subset JVM / polling kernel')
            명령시험('help\n', 'free N | echo TEXT')
            명령시험('mem\n', ' / 8 (각 4096바이트)')
            명령시험('echo natix\bve\n', 'native\r\n')
            for INDEX in range(8):
                명령시험('alloc\n', 'bölmə_VALUE_366e0bfa INDEX: ' + str(INDEX))
            명령시험('alloc\n', 'bölmə_VALUE_366e0bfa INDEX: -1')
            명령시험('free 3\n', '반환됨')
            명령시험('free 3\n', '할당되지 않은 bölmə_VALUE_366e0bfa')
            명령시험('free 99\n', '사용법: free 0..7')
            명령시험('alloc\n', 'bölmə_VALUE_366e0bfa INDEX: 3')
            명령시험('free 0\n', '반환됨')
            명령시험('test\n', 'JAVA SELFTEST PASS')
            명령시험('unknown\n', '알 수 없는 명령입니다')
            명령시험('clear\n', 'jkoros> ')

            # GUI 자판과 동일한 PS/2 장치를 통해 명령을 주입한다.
            İcra_Et = len(LOG_yaz)
            for Açar_VALUE in ('i', 'n', 'f', 'o', 'ret'):
                monitor_VALUE.sendall(('sendkey ' + Açar_VALUE + ' 30\n').encode())
                time.sleep(0.09)
            기다리기(lambda: 포함('embedded subset JVM / polling kernel', İcra_Et), 'PS/2 info giriş')
            명령시험('echo ' + 'a' * 150 + '\n', 'a' * 123)
            직렬.sendall(b'halt\n')
            기다리기(lambda: 포함('HALTED'), '정지 Əmr')
            assert b'PANIC' not in LOG_yaz and b'SELFTEST FAIL' not in LOG_yaz
            print('PASS: {} 부팅, Java 자체 시험, 직렬 Əmr, PS/2 giriş, ayırmaq_Yaddaş/geri_qaytarmaq_ölçü, 정지'.format(tip))
            return LOG_yaz.decode('utf-8', 'replace')
        finally:
            직렬.close()
            monitor_VALUE.close()
            Proses_VALUE.terminate()
            try:
                Proses_VALUE.wait(timeout=3)
            except subprocess.TimeoutExpired:
                Proses_VALUE.kill()
                Proses_VALUE.wait()


if __name__ == '__main__':
    ölçü = {tip: 시험(tip) for tip in ('elf', 'iso')}
    (yerinə_qoymaq / 'build/부팅시험.json').write_text(json.dumps(ölçü, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')
