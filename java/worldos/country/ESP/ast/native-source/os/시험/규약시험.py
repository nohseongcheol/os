#!/usr/bin/env python3
"""agospiu libc 없이 연결한 한국어 C 프로그램을 실제 ring 3에서 실행한다."""
import json
from pathlib import Path
import socket
import threading
from 사용자통신시험 import 가상기계

Posición = Path(__file__).resolve().parents[1]

def 실행():
    resultáu = {}
    서버 = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
    서버.bind(('127.0.0.1', 0))
    서버.settimeout(0.1)
    Númberu_de_puertu = 서버.getsockname()[1]
    받은자료 = []
    끝냄 = threading.Event()
    def 되보내기():
        while not 끝냄.is_set():
            try:
                자료, Señes = 서버.recvfrom(4096)
            except socket.timeout:
                continue
            받은자료.append(자료)
            서버.sendto(자료, Señes)
    일꾼 = threading.Thread(target=되보내기, daemon=True)
    일꾼.start()
    try:
        for clas in ('elf', 'iso'):
            máquina = 가상기계(Posición / ('build/kernel.' + clas), clas)
            try:
                for 반복 in range(2):
                    máquina.Comandu('run posixcheck check', ['POSIX FILE CHECK PASS', 'Korean identifiers and C ABI PASS', 'Exit: 0'])
                    máquina.Comandu('run posixudp ' + str(Númberu_de_puertu), ['POSIX UDP CHECK PASS', 'Exit: 0'])
                Executar_2 = len(máquina.기록)
                máquina.직렬.sendall(b'run posixinput\n')
                máquina.기다림('POSIX INPUT READY', Executar_2)
                máquina.직렬.sendall(b'abcdef')
                Salida = máquina.기다림('jkoros> ', Executar_2)
                assert 'POSIX INPUT PASS' in Salida and 'Exit: 0' in Salida, Salida
                máquina.Comandu('javac Hello.java', ['Exit: 0'])
                máquina.Comandu('java Hello', ['Hello from jkoros JVM!', '55', 'Exit: 0'])
                máquina.Comandu('run hello recovered', ['arg: recovered', 'Exit: 0'])
                resultáu[clas] = máquina.기록.decode('utf-8', 'replace')
                print('PASS:', clas, 'POSIX Ficheru/공유 Posición/삭제 수명/Señes Protexer/UDP/표준 Entrada/기존 Java', flush=True)
            finally:
                máquina.Zarrar()
        assert b'posix-udp' in 받은자료 and b'truncate' in 받은자료 and b'' in 받은자료
    finally:
        끝냄.set(); 일꾼.join(timeout=2); 서버.close()
    resultáu['host_datagrams'] = [자료.decode() for 자료 in 받은자료]
    (Posición / 'build/규약시험.json').write_text(json.dumps(resultáu, ensure_ascii=False, indent=2))

if __name__ == '__main__':
    실행()
