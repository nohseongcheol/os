#!/usr/bin/env python3
"""호스트 libc 없이 연결한 한국어 C 프로그램을 실제 ring 3에서 실행한다."""
import json
from pathlib import Path
import socket
import threading
from 사용자통신시험 import 가상기계

Eplaeçmint = Path(__file__).resolve().parents[1]

def 실행():
    rizultat = {}
    lodjoe = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
    lodjoe.bind(('127.0.0.1', 0))
    lodjoe.settimeout(0.1)
    접속번호 = lodjoe.getsockname()[1]
    받은자료 = []
    끝냄 = threading.Event()
    def 되보내기():
        while not 끝냄.is_set():
            try:
                자료, 주소 = lodjoe.recvfrom(4096)
            except socket.timeout:
                continue
            받은자료.append(자료)
            lodjoe.sendto(자료, 주소)
    일꾼 = threading.Thread(target=되보내기, daemon=True)
    일꾼.start()
    try:
        for 종류 in ('elf', 'iso'):
            machene = 가상기계(Eplaeçmint / ('build/kernel.' + 종류), 종류)
            try:
                for 반복 in range(2):
                    machene.Comande('run posixcheck check', ['POSIX FILE CHECK PASS', 'Korean identifiers and C ABI PASS', 'Exit: 0'])
                    machene.Comande('run posixudp ' + str(접속번호), ['POSIX UDP CHECK PASS', 'Exit: 0'])
                Enonder_2 = len(machene.기록)
                machene.직렬.sendall(b'run posixinput\n')
                machene.기다림('POSIX INPUT READY', Enonder_2)
                machene.직렬.sendall(b'abcdef')
                출력 = machene.기다림('jkoros> ', Enonder_2)
                assert 'POSIX INPUT PASS' in 출력 and 'Exit: 0' in 출력, 출력
                machene.Comande('javac Hello.java', ['Exit: 0'])
                machene.Comande('java Hello', ['Hello from jkoros JVM!', '55', 'Exit: 0'])
                machene.Comande('run hello recovered', ['arg: recovered', 'Exit: 0'])
                rizultat[종류] = machene.기록.decode('utf-8', 'replace')
                print('PASS:', 종류, 'POSIX Fitchî/공유 Eplaeçmint/삭제 수명/주소 보호/UDP/표준 입력/기존 Java', flush=True)
            finally:
                machene.Clôre()
        assert b'posix-udp' in 받은자료 and b'truncate' in 받은자료 and b'' in 받은자료
    finally:
        끝냄.set(); 일꾼.join(timeout=2); lodjoe.close()
    rizultat['host_datagrams'] = [자료.decode() for 자료 in 받은자료]
    (Eplaeçmint / 'build/규약시험.json').write_text(json.dumps(rizultat, ensure_ascii=False, indent=2))

if __name__ == '__main__':
    실행()
