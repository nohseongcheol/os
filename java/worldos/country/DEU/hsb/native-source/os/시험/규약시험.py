#!/usr/bin/env python3
"""Host libc 없이 연결한 한국어 C 프로그램을 실제 ring 3에서 실행한다."""
import json
from pathlib import Path
import socket
import threading
from 사용자통신시험 import 가상기계

Pozicija = Path(__file__).resolve().parents[1]

def 실행():
    Wuslědk = {}
    Serwer = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
    Serwer.bind(('127.0.0.1', 0))
    Serwer.settimeout(0.1)
    Portowe_čisło = Serwer.getsockname()[1]
    받은자료 = []
    끝냄 = threading.Event()
    def 되보내기():
        while not 끝냄.is_set():
            try:
                자료, Adresa = Serwer.recvfrom(4096)
            except socket.timeout:
                continue
            받은자료.append(자료)
            Serwer.sendto(자료, Adresa)
    일꾼 = threading.Thread(target=되보내기, daemon=True)
    일꾼.start()
    try:
        for 종류 in ('elf', 'iso'):
            기계 = 가상기계(Pozicija / ('build/kernel.' + 종류), 종류)
            try:
                for 반복 in range(2):
                    기계.명령('run posixcheck check', ['POSIX FILE CHECK PASS', 'Korean identifiers and C ABI PASS', 'Exit: 0'])
                    기계.명령('run posixudp ' + str(Portowe_čisło), ['POSIX UDP CHECK PASS', 'Exit: 0'])
                시작 = len(기계.기록)
                기계.직렬.sendall(b'run posixinput\n')
                기계.기다림('POSIX INPUT READY', 시작)
                기계.직렬.sendall(b'abcdef')
                Wudaće = 기계.기다림('jkoros> ', 시작)
                assert 'POSIX INPUT PASS' in Wudaće and 'Exit: 0' in Wudaće, Wudaće
                기계.명령('javac Hello.java', ['Exit: 0'])
                기계.명령('java Hello', ['Hello from jkoros JVM!', '55', 'Exit: 0'])
                기계.명령('run hello recovered', ['arg: recovered', 'Exit: 0'])
                Wuslědk[종류] = 기계.기록.decode('utf-8', 'replace')
                print('PASS:', 종류, 'POSIX Dataja/공유 Pozicija/삭제 수명/Adresa Škitać/UDP/표준 Zapodaće/기존 Java', flush=True)
            finally:
                기계.Začinić()
        assert b'posix-udp' in 받은자료 and b'truncate' in 받은자료 and b'' in 받은자료
    finally:
        끝냄.set(); 일꾼.join(timeout=2); Serwer.close()
    Wuslědk['host_datagrams'] = [자료.decode() for 자료 in 받은자료]
    (Pozicija / 'build/규약시험.json').write_text(json.dumps(Wuslědk, ensure_ascii=False, indent=2))

if __name__ == '__main__':
    실행()
