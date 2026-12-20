#!/usr/bin/env python3
"""호스트 libc 없이 연결한 한국어 C 프로그램을 실제 ring 3에서 실행한다."""
import json
from pathlib import Path
import socket
import threading
from 사용자통신시험 import 가상기계

Положај = Path(__file__).resolve().parents[1]

def 실행():
    ИСХОД = {}
    Сервер = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
    Сервер.bind(('127.0.0.1', 0))
    Сервер.settimeout(0.1)
    접속번호 = Сервер.getsockname()[1]
    받은자료 = []
    끝냄 = threading.Event()
    def 되보내기():
        while not 끝냄.is_set():
            try:
                податак, Адреса = Сервер.recvfrom(4096)
            except socket.timeout:
                continue
            받은자료.append(податак)
            Сервер.sendto(податак, Адреса)
    일꾼 = threading.Thread(target=되보내기, daemon=True)
    일꾼.start()
    try:
        for 종류 in ('elf', 'iso'):
            기계 = 가상기계(Положај / ('build/kernel.' + 종류), 종류)
            try:
                for 반복 in range(2):
                    기계.Наредба('run posixcheck check', ['POSIX FILE CHECK PASS', 'Korean identifiers and C ABI PASS', 'Exit: 0'])
                    기계.Наредба('run posixudp ' + str(접속번호), ['POSIX UDP CHECK PASS', 'Exit: 0'])
                Покрени = len(기계.기록)
                기계.직렬.sendall(b'run posixinput\n')
                기계.기다림('POSIX INPUT READY', Покрени)
                기계.직렬.sendall(b'abcdef')
                Излаз = 기계.기다림('jkoros> ', Покрени)
                assert 'POSIX INPUT PASS' in Излаз and 'Exit: 0' in Излаз, Излаз
                기계.Наредба('javac Hello.java', ['Exit: 0'])
                기계.Наредба('java Hello', ['Hello from jkoros JVM!', '55', 'Exit: 0'])
                기계.Наредба('run hello recovered', ['arg: recovered', 'Exit: 0'])
                ИСХОД[종류] = 기계.기록.decode('utf-8', 'replace')
                print('PASS:', 종류, 'POSIX Датотека/공유 Положај/삭제 수명/Адреса Заштити/UDP/표준 Унос/기존 Java', flush=True)
            finally:
                기계.Затворен()
        assert b'posix-udp' in 받은자료 and b'truncate' in 받은자료 and b'' in 받은자료
    finally:
        끝냄.set(); 일꾼.join(timeout=2); Сервер.close()
    ИСХОД['host_datagrams'] = [податак.decode() for податак in 받은자료]
    (Положај / 'build/규약시험.json').write_text(json.dumps(ИСХОД, ensure_ascii=False, indent=2))

if __name__ == '__main__':
    실행()
