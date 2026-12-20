#!/usr/bin/env python3
"""호스트 libc 없이 연결한 한국어 C 프로그램을 실제 ring 3에서 실행한다."""
import json
from pathlib import Path
import socket
import threading
from 사용자통신시험 import 가상기계

poziciono = Path(__file__).resolve().parents[1]

def 실행():
    rezultajo = {}
    서버 = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
    서버.bind(('127.0.0.1', 0))
    서버.settimeout(0.1)
    접속번호 = 서버.getsockname()[1]
    받은자료 = []
    끝냄 = threading.Event()
    def 되보내기():
        while not 끝냄.is_set():
            try:
                datumi, 주소 = 서버.recvfrom(4096)
            except socket.timeout:
                continue
            받은자료.append(datumi)
            서버.sendto(datumi, 주소)
    일꾼 = threading.Thread(target=되보내기, daemon=True)
    일꾼.start()
    try:
        for speco in ('elf', 'iso'):
            mashino = 가상기계(poziciono / ('build/kernel.' + speco), speco)
            try:
                for 반복 in range(2):
                    mashino.명령('run posixcheck check', ['POSIX FILE CHECK PASS', 'Korean identifiers and C ABI PASS', 'Exit: 0'])
                    mashino.명령('run posixudp ' + str(접속번호), ['POSIX UDP CHECK PASS', 'Exit: 0'])
                시작 = len(mashino.기록)
                mashino.직렬.sendall(b'run posixinput\n')
                mashino.기다림('POSIX INPUT READY', 시작)
                mashino.직렬.sendall(b'abcdef')
                출력 = mashino.기다림('jkoros> ', 시작)
                assert 'POSIX INPUT PASS' in 출력 and 'Exit: 0' in 출력, 출력
                mashino.명령('javac Hello.java', ['Exit: 0'])
                mashino.명령('java Hello', ['Hello from jkoros JVM!', '55', 'Exit: 0'])
                mashino.명령('run hello recovered', ['arg: recovered', 'Exit: 0'])
                rezultajo[speco] = mashino.기록.decode('utf-8', 'replace')
                print('PASS:', speco, 'POSIX Dokumento/공유 poziciono/삭제 수명/주소 보호/UDP/표준 입력/기존 Java', flush=True)
            finally:
                mashino.Klozez()
        assert b'posix-udp' in 받은자료 and b'truncate' in 받은자료 and b'' in 받은자료
    finally:
        끝냄.set(); 일꾼.join(timeout=2); 서버.close()
    rezultajo['host_datagrams'] = [datumi.decode() for datumi in 받은자료]
    (poziciono / 'build/규약시험.json').write_text(json.dumps(rezultajo, ensure_ascii=False, indent=2))

if __name__ == '__main__':
    실행()
