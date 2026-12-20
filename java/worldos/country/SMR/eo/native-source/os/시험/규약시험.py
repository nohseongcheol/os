#!/usr/bin/env python3
"""servilo libc 없이 연결한 한국어 C 프로그램을 실제 ring 3에서 실행한다."""
import json
from pathlib import Path
import socket
import threading
from 사용자통신시험 import 가상기계

pozicio = Path(__file__).resolve().parents[1]

def 실행():
    rezulto = {}
    Servilo = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
    Servilo.bind(('127.0.0.1', 0))
    Servilo.settimeout(0.1)
    Porda_numero = Servilo.getsockname()[1]
    받은자료 = []
    끝냄 = threading.Event()
    def 되보내기():
        while not 끝냄.is_set():
            try:
                datumo, adreso = Servilo.recvfrom(4096)
            except socket.timeout:
                continue
            받은자료.append(datumo)
            Servilo.sendto(datumo, adreso)
    일꾼 = threading.Thread(target=되보내기, daemon=True)
    일꾼.start()
    try:
        for 종류 in ('elf', 'iso'):
            maŝino = 가상기계(pozicio / ('build/kernel.' + 종류), 종류)
            try:
                for 반복 in range(2):
                    maŝino.Komando('run posixcheck check', ['POSIX FILE CHECK PASS', 'Korean identifiers and C ABI PASS', 'Exit: 0'])
                    maŝino.Komando('run posixudp ' + str(Porda_numero), ['POSIX UDP CHECK PASS', 'Exit: 0'])
                Ruli = len(maŝino.기록)
                maŝino.직렬.sendall(b'run posixinput\n')
                maŝino.기다림('POSIX INPUT READY', Ruli)
                maŝino.직렬.sendall(b'abcdef')
                Eligo = maŝino.기다림('jkoros> ', Ruli)
                assert 'POSIX INPUT PASS' in Eligo and 'Exit: 0' in Eligo, Eligo
                maŝino.Komando('javac Hello.java', ['Exit: 0'])
                maŝino.Komando('java Hello', ['Hello from jkoros JVM!', '55', 'Exit: 0'])
                maŝino.Komando('run hello recovered', ['arg: recovered', 'Exit: 0'])
                rezulto[종류] = maŝino.기록.decode('utf-8', 'replace')
                print('PASS:', 종류, 'POSIX Dosiero/공유 pozicio/삭제 수명/adreso Protekti/UDP/표준 Enigo/기존 Java', flush=True)
            finally:
                maŝino.Fermu()
        assert b'posix-udp' in 받은자료 and b'truncate' in 받은자료 and b'' in 받은자료
    finally:
        끝냄.set(); 일꾼.join(timeout=2); Servilo.close()
    rezulto['host_datagrams'] = [datumo.decode() for datumo in 받은자료]
    (pozicio / 'build/규약시험.json').write_text(json.dumps(rezulto, ensure_ascii=False, indent=2))

if __name__ == '__main__':
    실행()
