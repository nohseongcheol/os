#!/usr/bin/env python3
"""독립 QEMU를 디스크 없이 실행해 ELF/GRUB ISO 및 последовательноеЗначение/PS2 입력을 검증한다."""
import json
from pathlib import Path
import select
import socket
import subprocess
import tempfile
import time

позиция = Path(__file__).resolve().parents[1]


def дождатьсяЗавершения(Проверки, описание, предельноеЗначение=15):
    конец = time.monotonic() + предельноеЗначение
    while time.monotonic() < конец:
        результат = Проверки()
        if результат:
            return результат
        time.sleep(0.05)
    raise AssertionError('значение_времени 초과: ' + описание)


def испытания(Вид_ЗНАЧЕН):
    with tempfile.TemporaryDirectory(prefix='jkoros-boot-test-') as временноеЗначение:
        временноеЗначение = Path(временноеЗначение)
        путьПоследовательногоУстройства = временноеЗначение / 'serial.sock'
        монитор_путь = временноеЗначение / 'monitor.sock'
        команда = ['qemu-system-i386', '-m', '64M', '-display', 'none', '-no-reboot',
                '-serial', 'unix:' + str(путьПоследовательногоУстройства) + ',server,nowait',
                '-monitor', 'unix:' + str(монитор_путь) + ',server,nowait']
        команда += ['-kernel', str(позиция / 'build/kernel.elf')] if Вид_ЗНАЧЕН == 'elf' else [
            '-cdrom', str(позиция / 'build/kernel.iso'), '-boot', 'd']
        # последовательноеЗначение 클라이언트가 연결되기 전에 출력이 유실되지 않도록 CPU를 일시 정지한다.
        команда += ['-S']
        Процесс_ЗНАЧЕН = subprocess.Popen(команда, stdout=subprocess.PIPE, stderr=subprocess.PIPE)
        последовательноеЗначение = socket.socket(socket.AF_UNIX)
        монитор_ЗНАЧЕН = socket.socket(socket.AF_UNIX)
        LOG_ЗАПИСЬ = bytearray()
        try:
            def Подготовить_сокет():
                if Процесс_ЗНАЧЕН.poll() is not None:
                    raise AssertionError(Процесс_ЗНАЧЕН.stderr.read().decode('utf-8', 'replace'))
                return путьПоследовательногоУстройства.exists() and монитор_путь.exists()
            дождатьсяЗавершения(Подготовить_сокет, 'QEMU сокет_ЗНАЧЕН')
            последовательноеЗначение.connect(str(путьПоследовательногоУстройства))
            монитор_ЗНАЧЕН.connect(str(монитор_путь))
            последовательноеЗначение.setblocking(False)
            монитор_ЗНАЧЕН.sendall(b'cont\n')

            def объявления(строка_ЗНАЧЕН, запустить=0):
                Чтение, _, _ = select.select([последовательноеЗначение], [], [], 0.1)
                if Чтение:
                    данные = последовательноеЗначение.recv(65536)
                    if not данные:
                        raise AssertionError('последовательноеЗначение Подключить Выход_программа')
                    LOG_ЗАПИСЬ.extend(данные)
                if Процесс_ЗНАЧЕН.poll() is not None:
                    raise AssertionError('QEMU 비정상 Выход_программа: ' + str(Процесс_ЗНАЧЕН.returncode))
                return строка_ЗНАЧЕН.encode('utf-8') in LOG_ЗАПИСЬ[запустить:]

            def проверитьКоманды(входные_данные_ЗНАЧЕН, ожидание):
                запустить = len(LOG_ЗАПИСЬ)
                последовательноеЗначение.sendall(входные_данные_ЗНАЧЕН.encode('ascii'))
                дождатьсяЗавершения(lambda: объявления(ожидание, запустить), ожидание)
                дождатьсяЗавершения(lambda: объявления('jkoros> ', запустить), 'команда последующееСостояние 프롬프트')

            дождатьсяЗавершения(lambda: объявления('READY'), Вид_ЗНАЧЕН + ' запуск_машины')
            assert b'JAVA SELFTEST PASS' in LOG_ЗАПИСЬ
            assert 'Java 기계어 ядро_ЗНАЧЕН запустить'.encode() in LOG_ЗАПИСЬ
            проверитьКоманды('info\r\n', 'embedded subset JVM / polling kernel')
            проверитьКоманды('help\n', 'free N | echo TEXT')
            проверитьКоманды('mem\n', ' / 8 (각 4096바이트)')
            проверитьКоманды('echo natix\bve\n', 'native\r\n')
            for ИНДЕКС in range(8):
                проверитьКоманды('alloc\n', 'раздел_ЗНАЧЕН_366e0bfa ИНДЕКС: ' + str(ИНДЕКС))
            проверитьКоманды('alloc\n', 'раздел_ЗНАЧЕН_366e0bfa ИНДЕКС: -1')
            проверитьКоманды('free 3\n', '반환됨')
            проверитьКоманды('free 3\n', '할당되지 않은 раздел_ЗНАЧЕН_366e0bfa')
            проверитьКоманды('free 99\n', '사용법: free 0..7')
            проверитьКоманды('alloc\n', 'раздел_ЗНАЧЕН_366e0bfa ИНДЕКС: 3')
            проверитьКоманды('free 0\n', '반환됨')
            проверитьКоманды('test\n', 'JAVA SELFTEST PASS')
            проверитьКоманды('unknown\n', '알 числоЗаписи 없는 명령입니다')
            проверитьКоманды('clear\n', 'jkoros> ')

            # GUI 자판과 동일한 PS/2 장치를 통해 명령을 주입한다.
            запустить = len(LOG_ЗАПИСЬ)
            for Ключ_ЗНАЧЕН in ('i', 'n', 'f', 'o', 'ret'):
                монитор_ЗНАЧЕН.sendall(('sendkey ' + Ключ_ЗНАЧЕН + ' 30\n').encode())
                time.sleep(0.09)
            дождатьсяЗавершения(lambda: объявления('embedded subset JVM / polling kernel', запустить), 'PS/2 info входные_данные_ЗНАЧЕН')
            проверитьКоманды('echo ' + 'a' * 150 + '\n', 'a' * 123)
            последовательноеЗначение.sendall(b'halt\n')
            дождатьсяЗавершения(lambda: объявления('HALTED'), 'остановитьИсполнение команда')
            assert b'PANIC' not in LOG_ЗАПИСЬ and b'SELFTEST FAIL' not in LOG_ЗАПИСЬ
            print('PASS: {} запуск_машины, Java свой испытания, последовательноеЗначение команда, PS/2 входные_данные_ЗНАЧЕН, выделить_Память/Возврат_KR, остановитьИсполнение'.format(Вид_ЗНАЧЕН))
            return LOG_ЗАПИСЬ.decode('utf-8', 'replace')
        finally:
            последовательноеЗначение.close()
            монитор_ЗНАЧЕН.close()
            Процесс_ЗНАЧЕН.terminate()
            try:
                Процесс_ЗНАЧЕН.wait(timeout=3)
            except subprocess.TimeoutExpired:
                Процесс_ЗНАЧЕН.kill()
                Процесс_ЗНАЧЕН.wait()


if __name__ == '__main__':
    результат = {Вид_ЗНАЧЕН: испытания(Вид_ЗНАЧЕН) for Вид_ЗНАЧЕН in ('elf', 'iso')}
    (позиция / 'build/проверитьЗагрузку.json').write_text(json.dumps(результат, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')
