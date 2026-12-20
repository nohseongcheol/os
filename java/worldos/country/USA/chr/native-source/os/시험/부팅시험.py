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


def 기다리기(검사, ᏄᏍᏛ_ᏗᎧᏃᏗ, 제한=15):
    끝 = time.monotonic() + 제한
    while time.monotonic() < 끝:
        결과 = 검사()
        if 결과:
            return 결과
        time.sleep(0.05)
    raise AssertionError('ᎠᎴᏰᏑ 초과: ' + ᏄᏍᏛ_ᏗᎧᏃᏗ)


def 시험(ᎢᏳᏍᏗ):
    with tempfile.TemporaryDirectory(prefix='jkoros-boot-test-') as 임시:
        임시 = Path(임시)
        직렬경로 = 임시 / 'serial.sock'
        ᎠᏓᏴᎵᏛᏍᎩ_ᎠᏍᏓᏩᏛᏍᏗ = 임시 / 'monitor.sock'
        ᎤᏁᏤᎸᎩ = ['qemu-system-i386', '-m', '64M', '-display', 'none', '-no-reboot',
                '-serial', 'unix:' + str(직렬경로) + ',server,nowait',
                '-monitor', 'unix:' + str(ᎠᏓᏴᎵᏛᏍᎩ_ᎠᏍᏓᏩᏛᏍᏗ) + ',server,nowait']
        ᎤᏁᏤᎸᎩ += ['-kernel', str(위치 / 'build/kernel.elf')] if ᎢᏳᏍᏗ == 'elf' else [
            '-cdrom', str(위치 / 'build/kernel.iso'), '-boot', 'd']
        # 직렬 클라이언트가 연결되기 전에 출력이 유실되지 않도록 CPU를 일시 정지한다.
        ᎤᏁᏤᎸᎩ += ['-S']
        ᎢᏯᏛᏁᎵᏓᏍᏗ_ᏧᎬᏩᎶᏗᏯ = subprocess.Popen(ᎤᏁᏤᎸᎩ, stdout=subprocess.PIPE, stderr=subprocess.PIPE)
        직렬 = socket.socket(socket.AF_UNIX)
        ᎠᏓᏴᎵᏛᏍᎩ_ᏧᎬᏩᎶᏗᏯ = socket.socket(socket.AF_UNIX)
        ᎸᏛᏁᎸ_ᎪᏪᎳᏅᎢ_ᎤᏓᏅᏅ = bytearray()
        try:
            def 소켓준비():
                if ᎢᏯᏛᏁᎵᏓᏍᏗ_ᏧᎬᏩᎶᏗᏯ.poll() is not None:
                    raise AssertionError(ᎢᏯᏛᏁᎵᏓᏍᏗ_ᏧᎬᏩᎶᏗᏯ.stderr.read().decode('utf-8', 'replace'))
                return 직렬경로.exists() and ᎠᏓᏴᎵᏛᏍᎩ_ᎠᏍᏓᏩᏛᏍᏗ.exists()
            기다리기(소켓준비, 'QEMU 소켓')
            직렬.connect(str(직렬경로))
            ᎠᏓᏴᎵᏛᏍᎩ_ᏧᎬᏩᎶᏗᏯ.connect(str(ᎠᏓᏴᎵᏛᏍᎩ_ᎠᏍᏓᏩᏛᏍᏗ))
            직렬.setblocking(False)
            ᎠᏓᏴᎵᏛᏍᎩ_ᏧᎬᏩᎶᏗᏯ.sendall(b'cont\n')

            def 포함(ᎠᏍᏘ_ᏧᎬᏩᎶᏗᏯ, ᎠᎢᏎᏍᏗ=0):
                읽기, _, _ = select.select([직렬], [], [], 0.1)
                if 읽기:
                    ᎦᏟᏌᏅᎯ = 직렬.recv(65536)
                    if not ᎦᏟᏌᏅᎯ:
                        raise AssertionError('직렬 ᎫᏓᎳ ᎦᏅᎪᎢᏍᏗ_ᎬᏙᏗ')
                    ᎸᏛᏁᎸ_ᎪᏪᎳᏅᎢ_ᎤᏓᏅᏅ.extend(ᎦᏟᏌᏅᎯ)
                if ᎢᏯᏛᏁᎵᏓᏍᏗ_ᏧᎬᏩᎶᏗᏯ.poll() is not None:
                    raise AssertionError('QEMU 비정상 ᎦᏅᎪᎢᏍᏗ_ᎬᏙᏗ: ' + str(ᎢᏯᏛᏁᎵᏓᏍᏗ_ᏧᎬᏩᎶᏗᏯ.returncode))
                return ᎠᏍᏘ_ᏧᎬᏩᎶᏗᏯ.encode('utf-8') in ᎸᏛᏁᎸ_ᎪᏪᎳᏅᎢ_ᎤᏓᏅᏅ[ᎠᎢᏎᏍᏗ:]

            def 명령시험(입력, 기대):
                ᎠᎢᏎᏍᏗ = len(ᎸᏛᏁᎸ_ᎪᏪᎳᏅᎢ_ᎤᏓᏅᏅ)
                직렬.sendall(입력.encode('ascii'))
                기다리기(lambda: 포함(기대, ᎠᎢᏎᏍᏗ), 기대)
                기다리기(lambda: 포함('jkoros> ', ᎠᎢᏎᏍᏗ), 'ᎤᏁᏤᎸᎩ 후 프롬프트')

            기다리기(lambda: 포함('READY'), ᎢᏳᏍᏗ + ' 부팅')
            assert b'JAVA SELFTEST PASS' in ᎸᏛᏁᎸ_ᎪᏪᎳᏅᎢ_ᎤᏓᏅᏅ
            assert 'Java 기계어 kernel_ᏧᎬᏩᎶᏗᏯ ᎠᎢᏎᏍᏗ'.encode() in ᎸᏛᏁᎸ_ᎪᏪᎳᏅᎢ_ᎤᏓᏅᏅ
            명령시험('info\r\n', 'embedded subset JVM / polling kernel')
            명령시험('help\n', 'free N | echo TEXT')
            명령시험('mem\n', ' / 8 (각 4096바이트)')
            명령시험('echo natix\bve\n', 'native\r\n')
            for ᏂᎬᎿᏅ_ᎠᏓᏎᎮᎯ in range(8):
                명령시험('alloc\n', 'ᎤᏓᎯᏢᎢ_ᏧᎬᏩᎶᏗᏯ ᏂᎬᎿᏅ_ᎠᏓᏎᎮᎯ: ' + str(ᏂᎬᎿᏅ_ᎠᏓᏎᎮᎯ))
            명령시험('alloc\n', 'ᎤᏓᎯᏢᎢ_ᏧᎬᏩᎶᏗᏯ ᏂᎬᎿᏅ_ᎠᏓᏎᎮᎯ: -1')
            명령시험('free 3\n', '반환됨')
            명령시험('free 3\n', '할당되지 않은 ᎤᏓᎯᏢᎢ_ᏧᎬᏩᎶᏗᏯ')
            명령시험('free 99\n', '사용법: free 0..7')
            명령시험('alloc\n', 'ᎤᏓᎯᏢᎢ_ᏧᎬᏩᎶᏗᏯ ᏂᎬᎿᏅ_ᎠᏓᏎᎮᎯ: 3')
            명령시험('free 0\n', '반환됨')
            명령시험('test\n', 'JAVA SELFTEST PASS')
            명령시험('unknown\n', '알 ᏎᏍᏗ 없는 명령입니다')
            명령시험('clear\n', 'jkoros> ')

            # GUI 자판과 동일한 PS/2 장치를 통해 명령을 주입한다.
            ᎠᎢᏎᏍᏗ = len(ᎸᏛᏁᎸ_ᎪᏪᎳᏅᎢ_ᎤᏓᏅᏅ)
            for ᏍᏚᎢᏍᏗ_ᏧᎬᏩᎶᏗᏯ in ('i', 'n', 'f', 'o', 'ret'):
                ᎠᏓᏴᎵᏛᏍᎩ_ᏧᎬᏩᎶᏗᏯ.sendall(('sendkey ' + ᏍᏚᎢᏍᏗ_ᏧᎬᏩᎶᏗᏯ + ' 30\n').encode())
                time.sleep(0.09)
            기다리기(lambda: 포함('embedded subset JVM / polling kernel', ᎠᎢᏎᏍᏗ), 'PS/2 info 입력')
            명령시험('echo ' + 'a' * 150 + '\n', 'a' * 123)
            직렬.sendall(b'halt\n')
            기다리기(lambda: 포함('HALTED'), '정지 ᎤᏁᏤᎸᎩ')
            assert b'PANIC' not in ᎸᏛᏁᎸ_ᎪᏪᎳᏅᎢ_ᎤᏓᏅᏅ and b'SELFTEST FAIL' not in ᎸᏛᏁᎸ_ᎪᏪᎳᏅᎢ_ᎤᏓᏅᏅ
            print('PASS: {} 부팅, Java 자체 시험, 직렬 ᎤᏁᏤᎸᎩ, PS/2 입력, 할당/반환, 정지'.format(ᎢᏳᏍᏗ))
            return ᎸᏛᏁᎸ_ᎪᏪᎳᏅᎢ_ᎤᏓᏅᏅ.decode('utf-8', 'replace')
        finally:
            직렬.close()
            ᎠᏓᏴᎵᏛᏍᎩ_ᏧᎬᏩᎶᏗᏯ.close()
            ᎢᏯᏛᏁᎵᏓᏍᏗ_ᏧᎬᏩᎶᏗᏯ.terminate()
            try:
                ᎢᏯᏛᏁᎵᏓᏍᏗ_ᏧᎬᏩᎶᏗᏯ.wait(timeout=3)
            except subprocess.TimeoutExpired:
                ᎢᏯᏛᏁᎵᏓᏍᏗ_ᏧᎬᏩᎶᏗᏯ.kill()
                ᎢᏯᏛᏁᎵᏓᏍᏗ_ᏧᎬᏩᎶᏗᏯ.wait()


if __name__ == '__main__':
    결과 = {ᎢᏳᏍᏗ: 시험(ᎢᏳᏍᏗ) for ᎢᏳᏍᏗ in ('elf', 'iso')}
    (위치 / 'build/부팅시험.json').write_text(json.dumps(결과, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')
