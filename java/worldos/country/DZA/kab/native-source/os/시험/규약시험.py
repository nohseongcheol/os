#!/usr/bin/env python3
"""Asneftaɣ libc 없이 연결한 한국어 C 프로그램을 실제 ring 3에서 실행한다."""
import json
from pathlib import Path
import socket
import threading
from 사용자통신시험 import 가상기계

Adeg = Path(__file__).resolve().parents[1]

def 실행():
    Agmuḍ = {}
    Aqeddac = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
    Aqeddac.bind(('127.0.0.1', 0))
    Aqeddac.settimeout(0.1)
    Uṭṭun_n_tewwurt = Aqeddac.getsockname()[1]
    받은자료 = []
    끝냄 = threading.Event()
    def 되보내기():
        while not 끝냄.is_set():
            try:
                자료, Tansa = Aqeddac.recvfrom(4096)
            except socket.timeout:
                continue
            받은자료.append(자료)
            Aqeddac.sendto(자료, Tansa)
    일꾼 = threading.Thread(target=되보내기, daemon=True)
    일꾼.start()
    try:
        for 종류 in ('elf', 'iso'):
            기계 = 가상기계(Adeg / ('build/kernel.' + 종류), 종류)
            try:
                for 반복 in range(2):
                    기계.명령('run posixcheck check', ['POSIX FILE CHECK PASS', 'Korean identifiers and C ABI PASS', 'Exit: 0'])
                    기계.명령('run posixudp ' + str(Uṭṭun_n_tewwurt), ['POSIX UDP CHECK PASS', 'Exit: 0'])
                시작 = len(기계.기록)
                기계.직렬.sendall(b'run posixinput\n')
                기계.기다림('POSIX INPUT READY', 시작)
                기계.직렬.sendall(b'abcdef')
                tuffɣa = 기계.기다림('jkoros> ', 시작)
                assert 'POSIX INPUT PASS' in tuffɣa and 'Exit: 0' in tuffɣa, tuffɣa
                기계.명령('javac Hello.java', ['Exit: 0'])
                기계.명령('java Hello', ['Hello from jkoros JVM!', '55', 'Exit: 0'])
                기계.명령('run hello recovered', ['arg: recovered', 'Exit: 0'])
                Agmuḍ[종류] = 기계.기록.decode('utf-8', 'replace')
                print('PASS:', 종류, 'POSIX Afaylu/공유 Adeg/삭제 수명/Tansa Mesten/UDP/표준 Anekcam/기존 Java', flush=True)
            finally:
                기계.Mdel()
        assert b'posix-udp' in 받은자료 and b'truncate' in 받은자료 and b'' in 받은자료
    finally:
        끝냄.set(); 일꾼.join(timeout=2); Aqeddac.close()
    Agmuḍ['host_datagrams'] = [자료.decode() for 자료 in 받은자료]
    (Adeg / 'build/규약시험.json').write_text(json.dumps(Agmuḍ, ensure_ascii=False, indent=2))

if __name__ == '__main__':
    실행()
