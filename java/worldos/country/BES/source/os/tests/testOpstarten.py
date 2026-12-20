#!/usr/bin/env python3
"""독립 QEMU를 디스크 없이 실행해 ELF/GRUB ISO 및 seriëleWaarde/PS2 입력을 검증한다."""
import json
from pathlib import Path
import select
import socket
import subprocess
import tempfile
import time

positie = Path(__file__).resolve().parents[1]


def wachtTotGereed(Controles, Beschrijving, limietwaarde=15):
    einde = time.monotonic() + limietwaarde
    while time.monotonic() < einde:
        resultaat = Controles()
        if resultaat:
            return resultaat
        time.sleep(0.05)
    raise AssertionError('TIJD_WAARDE 초과: ' + Beschrijving)


def tests(soort_WAARDE):
    with tempfile.TemporaryDirectory(prefix='jkoros-boot-test-') as tijdelijkeWaarde:
        tijdelijkeWaarde = Path(tijdelijkeWaarde)
        serieelApparaatpad = tijdelijkeWaarde / 'serial.sock'
        monitor_pad = tijdelijkeWaarde / 'monitor.sock'
        opdracht = ['qemu-system-i386', '-m', '64M', '-display', 'none', '-no-reboot',
                '-serial', 'unix:' + str(serieelApparaatpad) + ',server,nowait',
                '-monitor', 'unix:' + str(monitor_pad) + ',server,nowait']
        opdracht += ['-kernel', str(positie / 'build/kernel.elf')] if soort_WAARDE == 'elf' else [
            '-cdrom', str(positie / 'build/kernel.iso'), '-boot', 'd']
        # seriëleWaarde 클라이언트가 연결되기 전에 출력이 유실되지 않도록 CPU를 일시 정지한다.
        opdracht += ['-S']
        Proces_WAARDE = subprocess.Popen(opdracht, stdout=subprocess.PIPE, stderr=subprocess.PIPE)
        seriëleWaarde = socket.socket(socket.AF_UNIX)
        monitor_WAARDE = socket.socket(socket.AF_UNIX)
        LOG_RECORD = bytearray()
        try:
            def Bereid_voor_socket():
                if Proces_WAARDE.poll() is not None:
                    raise AssertionError(Proces_WAARDE.stderr.read().decode('utf-8', 'replace'))
                return serieelApparaatpad.exists() and monitor_pad.exists()
            wachtTotGereed(Bereid_voor_socket, 'QEMU socket_WAARDE')
            seriëleWaarde.connect(str(serieelApparaatpad))
            monitor_WAARDE.connect(str(monitor_pad))
            seriëleWaarde.setblocking(False)
            monitor_WAARDE.sendall(b'cont\n')

            def declaraties(tekenreeks_WAARDE, starten=0):
                Lezen, _, _ = select.select([seriëleWaarde], [], [], 0.1)
                if Lezen:
                    gegevens = seriëleWaarde.recv(65536)
                    if not gegevens:
                        raise AssertionError('seriëleWaarde Verbinden Einde_app')
                    LOG_RECORD.extend(gegevens)
                if Proces_WAARDE.poll() is not None:
                    raise AssertionError('QEMU 비정상 Einde_app: ' + str(Proces_WAARDE.returncode))
                return tekenreeks_WAARDE.encode('utf-8') in LOG_RECORD[starten:]

            def testOpdrachten(invoer_WAARDE, verwachting):
                starten = len(LOG_RECORD)
                seriëleWaarde.sendall(invoer_WAARDE.encode('ascii'))
                wachtTotGereed(lambda: declaraties(verwachting, starten), verwachting)
                wachtTotGereed(lambda: declaraties('jkoros> ', starten), 'opdracht toestandErna 프롬프트')

            wachtTotGereed(lambda: declaraties('READY'), soort_WAARDE + ' machineopstart')
            assert b'JAVA SELFTEST PASS' in LOG_RECORD
            assert 'Javataal 기계어 kernel_WAARDE starten'.encode() in LOG_RECORD
            testOpdrachten('info\r\n', 'embedded subset JVM / polling kernel')
            testOpdrachten('help\n', 'free N | echo TEXT')
            testOpdrachten('mem\n', ' / 8 (각 4096바이트)')
            testOpdrachten('echo natix\bve\n', 'native\r\n')
            for INDEX in range(8):
                testOpdrachten('alloc\n', 'sectie_WAARDE INDEX: ' + str(INDEX))
            testOpdrachten('alloc\n', 'sectie_WAARDE INDEX: -1')
            testOpdrachten('free 3\n', '반환됨')
            testOpdrachten('free 3\n', '할당되지 않은 sectie_WAARDE')
            testOpdrachten('free 99\n', '사용법: free 0..7')
            testOpdrachten('alloc\n', 'sectie_WAARDE INDEX: 3')
            testOpdrachten('free 0\n', '반환됨')
            testOpdrachten('test\n', 'JAVA SELFTEST PASS')
            testOpdrachten('unknown\n', '알 nummer 없는 명령입니다')
            testOpdrachten('clear\n', 'jkoros> ')

            # GUI 자판과 동일한 PS/2 장치를 통해 명령을 주입한다.
            starten = len(LOG_RECORD)
            for toets_WAARDE in ('i', 'n', 'f', 'o', 'ret'):
                monitor_WAARDE.sendall(('sendkey ' + toets_WAARDE + ' 30\n').encode())
                time.sleep(0.09)
            wachtTotGereed(lambda: declaraties('embedded subset JVM / polling kernel', starten), 'PS/2 info invoer_WAARDE')
            testOpdrachten('echo ' + 'a' * 150 + '\n', 'a' * 123)
            seriëleWaarde.sendall(b'halt\n')
            wachtTotGereed(lambda: declaraties('HALTED'), 'stopUitvoering opdracht')
            assert b'PANIC' not in LOG_RECORD and b'SELFTEST FAIL' not in LOG_RECORD
            print('PASS: {} machineopstart, Java Eigen tests, seriëleWaarde opdracht, PS/2 invoer_WAARDE, toewijzen_Opslag/Retour_HR, stopUitvoering'.format(soort_WAARDE))
            return LOG_RECORD.decode('utf-8', 'replace')
        finally:
            seriëleWaarde.close()
            monitor_WAARDE.close()
            Proces_WAARDE.terminate()
            try:
                Proces_WAARDE.wait(timeout=3)
            except subprocess.TimeoutExpired:
                Proces_WAARDE.kill()
                Proces_WAARDE.wait()


if __name__ == '__main__':
    resultaat = {soort_WAARDE: tests(soort_WAARDE) for soort_WAARDE in ('elf', 'iso')}
    (positie / 'build/testOpstarten.json').write_text(json.dumps(resultaat, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')
