#!/usr/bin/env python3
"""host libc 없이 연결한 한국어 C 프로그램을 실제 ring 3에서 실행한다."""
import json
from pathlib import Path
import socket
import threading
from 사용자통신시험 import 가상기계

Pozicija = Path(__file__).resolve().parents[1]

def 실행():
    wuslědk = {}
    Serwer = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
    Serwer.bind(('127.0.0.1', 0))
    Serwer.settimeout(0.1)
    Portowy_numer = Serwer.getsockname()[1]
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
            mašina = 가상기계(Pozicija / ('build/kernel.' + 종류), 종류)
            try:
                for 반복 in range(2):
                    mašina.명령('run posixcheck check', ['POSIX FILE CHECK PASS', 'Korean identifiers and C ABI PASS', 'Exit: 0'])
                    mašina.명령('run posixudp ' + str(Portowy_numer), ['POSIX UDP CHECK PASS', 'Exit: 0'])
                시작 = len(mašina.기록)
                mašina.직렬.sendall(b'run posixinput\n')
                mašina.기다림('POSIX INPUT READY', 시작)
                mašina.직렬.sendall(b'abcdef')
                Wudaśe = mašina.기다림('jkoros> ', 시작)
                assert 'POSIX INPUT PASS' in Wudaśe and 'Exit: 0' in Wudaśe, Wudaśe
                mašina.명령('javac Hello.java', ['Exit: 0'])
                mašina.명령('java Hello', ['Hello from jkoros JVM!', '55', 'Exit: 0'])
                mašina.명령('run hello recovered', ['arg: recovered', 'Exit: 0'])
                wuslědk[종류] = mašina.기록.decode('utf-8', 'replace')
                print('PASS:', 종류, 'POSIX Dataja/공유 Pozicija/삭제 수명/Adresa Šćitaś/UDP/표준 Zapódaśe/기존 Java', flush=True)
            finally:
                mašina.Zacyniś()
        assert b'posix-udp' in 받은자료 and b'truncate' in 받은자료 and b'' in 받은자료
    finally:
        끝냄.set(); 일꾼.join(timeout=2); Serwer.close()
    wuslědk['host_datagrams'] = [자료.decode() for 자료 in 받은자료]
    (Pozicija / 'build/규약시험.json').write_text(json.dumps(wuslědk, ensure_ascii=False, indent=2))

if __name__ == '__main__':
    실행()
