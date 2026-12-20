#!/usr/bin/env python3
"""독립 QEMU를 디스크 없이 실행해 ELF/GRUB ISO 및 직렬/PS2 입력을 검증한다."""
import json
from pathlib import Path
import select
import socket
import subprocess
import tempfile
import time

위치 = Path(__file__).resolve().parents[1]


def 기다리기(검사, 설명, 제한=15):
    끝 = time.monotonic() + 제한
    while time.monotonic() < 끝:
        نَتِیجَہ = 검사()
        if نَتِیجَہ:
            return نَتِیجَہ
        time.sleep(0.05)
    raise AssertionError('시간 초과: ' + 설명)


def 시험(قسم):
    with tempfile.TemporaryDirectory(prefix='jkoros-boot-test-') as 임시:
        임시 = Path(임시)
        직렬경로 = 임시 / 'serial.sock'
        مانیٹر_راہ = 임시 / 'monitor.sock'
        حکم = ['qemu-system-i386', '-m', '64M', '-display', 'none', '-no-reboot',
                '-serial', 'unix:' + str(직렬경로) + ',server,nowait',
                '-monitor', 'unix:' + str(مانیٹر_راہ) + ',server,nowait']
        حکم += ['-kernel', str(위치 / 'build/kernel.elf')] if قسم == 'elf' else [
            '-cdrom', str(위치 / 'build/kernel.iso'), '-boot', 'd']
        # 직렬 클라이언트가 연결되기 전에 출력이 유실되지 않도록 CPU를 일시 정지한다.
        حکم += ['-S']
        عمل_قدر = subprocess.Popen(حکم, stdout=subprocess.PIPE, stderr=subprocess.PIPE)
        직렬 = socket.socket(socket.AF_UNIX)
        مانیٹر_قدر = socket.socket(socket.AF_UNIX)
        لاگ_صف = bytearray()
        try:
            def 소켓준비():
                if عمل_قدر.poll() is not None:
                    raise AssertionError(عمل_قدر.stderr.read().decode('utf-8', 'replace'))
                return 직렬경로.exists() and مانیٹر_راہ.exists()
            기다리기(소켓준비, 'QEMU 소켓')
            직렬.connect(str(직렬경로))
            مانیٹر_قدر.connect(str(مانیٹر_راہ))
            직렬.setblocking(False)
            مانیٹر_قدر.sendall(b'cont\n')

            def 포함(سٹرنگ_قدر, چلاؤ=0):
                읽기, _, _ = select.select([직렬], [], [], 0.1)
                if 읽기:
                    کوائف = 직렬.recv(65536)
                    if not کوائف:
                        raise AssertionError('직렬 جڑو خارج_کرو_ایپ')
                    لاگ_صف.extend(کوائف)
                if عمل_قدر.poll() is not None:
                    raise AssertionError('QEMU 비정상 خارج_کرو_ایپ: ' + str(عمل_قدر.returncode))
                return سٹرنگ_قدر.encode('utf-8') in لاگ_صف[چلاؤ:]

            def 명령시험(입력, 기대):
                چلاؤ = len(لاگ_صف)
                직렬.sendall(입력.encode('ascii'))
                기다리기(lambda: 포함(기대, چلاؤ), 기대)
                기다리기(lambda: 포함('jkoros> ', چلاؤ), 'حکم 후 프롬프트')

            기다리기(lambda: 포함('READY'), قسم + ' 부팅')
            assert b'JAVA SELFTEST PASS' in لاگ_صف
            assert 'Java 기계어 کرنل_قدر چلاؤ'.encode() in لاگ_صف
            명령시험('info\r\n', 'embedded subset JVM / polling kernel')
            명령시험('help\n', 'free N | echo TEXT')
            명령시험('mem\n', ' / 8 (각 4096바이트)')
            명령시험('echo natix\bve\n', 'native\r\n')
            for اشاریہ in range(8):
                명령시험('alloc\n', 'سیکشن_قدر اشاریہ: ' + str(اشاریہ))
            명령시험('alloc\n', 'سیکشن_قدر اشاریہ: -1')
            명령시험('free 3\n', '반환됨')
            명령시험('free 3\n', '할당되지 않은 سیکشن_قدر')
            명령시험('free 99\n', '사용법: free 0..7')
            명령시험('alloc\n', 'سیکشن_قدر اشاریہ: 3')
            명령시험('free 0\n', '반환됨')
            명령시험('test\n', 'JAVA SELFTEST PASS')
            명령시험('unknown\n', '알 수 없는 명령입니다')
            명령시험('clear\n', 'jkoros> ')

            # GUI 자판과 동일한 PS/2 장치를 통해 명령을 주입한다.
            چلاؤ = len(لاگ_صف)
            for کلید_قدر in ('i', 'n', 'f', 'o', 'ret'):
                مانیٹر_قدر.sendall(('sendkey ' + کلید_قدر + ' 30\n').encode())
                time.sleep(0.09)
            기다리기(lambda: 포함('embedded subset JVM / polling kernel', چلاؤ), 'PS/2 info 입력')
            명령시험('echo ' + 'a' * 150 + '\n', 'a' * 123)
            직렬.sendall(b'halt\n')
            기다리기(lambda: 포함('HALTED'), '정지 حکم')
            assert b'PANIC' not in لاگ_صف and b'SELFTEST FAIL' not in لاگ_صف
            print('PASS: {} 부팅, Java 자체 시험, 직렬 حکم, PS/2 입력, مختص_کرو_ذخیرہ/반환, 정지'.format(قسم))
            return لاگ_صف.decode('utf-8', 'replace')
        finally:
            직렬.close()
            مانیٹر_قدر.close()
            عمل_قدر.terminate()
            try:
                عمل_قدر.wait(timeout=3)
            except subprocess.TimeoutExpired:
                عمل_قدر.kill()
                عمل_قدر.wait()


if __name__ == '__main__':
    نَتِیجَہ = {قسم: 시험(قسم) for قسم in ('elf', 'iso')}
    (위치 / 'build/부팅시험.json').write_text(json.dumps(نَتِیجَہ, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')
