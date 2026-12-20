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


def 기다리기(검사, Faramfacce, 제한=15):
    끝 = time.monotonic() + 제한
    while time.monotonic() < 끝:
        결과 = 검사()
        if 결과:
            return 결과
        time.sleep(0.05)
    raise AssertionError('시간 초과: ' + Faramfacce)


def 시험(종류):
    with tempfile.TemporaryDirectory(prefix='jkoros-boot-test-') as 임시:
        임시 = Path(임시)
        직렬경로 = 임시 / 'serial.sock'
        wonekaay_Yoonu_jëmale = 임시 / 'monitor.sock'
        ndigel = ['qemu-system-i386', '-m', '64M', '-display', 'none', '-no-reboot',
                '-serial', 'unix:' + str(직렬경로) + ',server,nowait',
                '-monitor', 'unix:' + str(wonekaay_Yoonu_jëmale) + ',server,nowait']
        ndigel += ['-kernel', str(위치 / 'build/kernel.elf')] if 종류 == 'elf' else [
            '-cdrom', str(위치 / 'build/kernel.iso'), '-boot', 'd']
        # 직렬 클라이언트가 연결되기 전에 출력이 유실되지 않도록 CPU를 일시 정지한다.
        ndigel += ['-S']
        yokkute_xëyma = subprocess.Popen(ndigel, stdout=subprocess.PIPE, stderr=subprocess.PIPE)
        직렬 = socket.socket(socket.AF_UNIX)
        wonekaay_xëyma = socket.socket(socket.AF_UNIX)
        làq_Dënk = bytearray()
        try:
            def 소켓준비():
                if yokkute_xëyma.poll() is not None:
                    raise AssertionError(yokkute_xëyma.stderr.read().decode('utf-8', 'replace'))
                return 직렬경로.exists() and wonekaay_Yoonu_jëmale.exists()
            기다리기(소켓준비, 'QEMU 소켓')
            직렬.connect(str(직렬경로))
            wonekaay_xëyma.connect(str(wonekaay_Yoonu_jëmale))
            직렬.setblocking(False)
            wonekaay_xëyma.sendall(b'cont\n')

            def 포함(araf_yu_bennoo_xëyma, daw=0):
                읽기, _, _ = select.select([직렬], [], [], 0.1)
                if 읽기:
                    mbir = 직렬.recv(65536)
                    if not mbir:
                        raise AssertionError('직렬 JOKKOO Génn_jëfekaay')
                    làq_Dënk.extend(mbir)
                if yokkute_xëyma.poll() is not None:
                    raise AssertionError('QEMU 비정상 Génn_jëfekaay: ' + str(yokkute_xëyma.returncode))
                return araf_yu_bennoo_xëyma.encode('utf-8') in làq_Dënk[daw:]

            def 명령시험(입력, 기대):
                daw = len(làq_Dënk)
                직렬.sendall(입력.encode('ascii'))
                기다리기(lambda: 포함(기대, daw), 기대)
                기다리기(lambda: 포함('jkoros> ', daw), 'ndigel 후 프롬프트')

            기다리기(lambda: 포함('READY'), 종류 + ' 부팅')
            assert b'JAVA SELFTEST PASS' in làq_Dënk
            assert 'Java 기계어 xoox_xëyma daw'.encode() in làq_Dënk
            명령시험('info\r\n', 'embedded subset JVM / polling kernel')
            명령시험('help\n', 'free N | echo TEXT')
            명령시험('mem\n', ' / 8 (각 4096바이트)')
            명령시험('echo natix\bve\n', 'native\r\n')
            for àlluwa_tur in range(8):
                명령시험('alloc\n', 'dog_xëyma àlluwa_tur: ' + str(àlluwa_tur))
            명령시험('alloc\n', 'dog_xëyma àlluwa_tur: -1')
            명령시험('free 3\n', '반환됨')
            명령시험('free 3\n', '할당되지 않은 dog_xëyma')
            명령시험('free 99\n', '사용법: free 0..7')
            명령시험('alloc\n', 'dog_xëyma àlluwa_tur: 3')
            명령시험('free 0\n', '반환됨')
            명령시험('test\n', 'JAVA SELFTEST PASS')
            명령시험('unknown\n', '알 lim 없는 명령입니다')
            명령시험('clear\n', 'jkoros> ')

            # GUI 자판과 동일한 PS/2 장치를 통해 명령을 주입한다.
            daw = len(làq_Dënk)
            for kër_xëyma in ('i', 'n', 'f', 'o', 'ret'):
                wonekaay_xëyma.sendall(('sendkey ' + kër_xëyma + ' 30\n').encode())
                time.sleep(0.09)
            기다리기(lambda: 포함('embedded subset JVM / polling kernel', daw), 'PS/2 info 입력')
            명령시험('echo ' + 'a' * 150 + '\n', 'a' * 123)
            직렬.sendall(b'halt\n')
            기다리기(lambda: 포함('HALTED'), '정지 ndigel')
            assert b'PANIC' not in làq_Dënk and b'SELFTEST FAIL' not in làq_Dënk
            print('PASS: {} 부팅, Java 자체 시험, 직렬 ndigel, PS/2 입력, jagleel_Dencukaay/반환, 정지'.format(종류))
            return làq_Dënk.decode('utf-8', 'replace')
        finally:
            직렬.close()
            wonekaay_xëyma.close()
            yokkute_xëyma.terminate()
            try:
                yokkute_xëyma.wait(timeout=3)
            except subprocess.TimeoutExpired:
                yokkute_xëyma.kill()
                yokkute_xëyma.wait()


if __name__ == '__main__':
    결과 = {종류: 시험(종류) for 종류 in ('elf', 'iso')}
    (위치 / 'build/부팅시험.json').write_text(json.dumps(결과, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')
