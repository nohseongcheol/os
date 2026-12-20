#!/usr/bin/env python3
"""Ostiz libc 없이 연결한 한국어 C 프로그램을 실제 ring 3에서 실행한다."""
import json
from pathlib import Path
import socket
import threading
from 사용자통신시험 import 가상기계

Lec_hiadur = Path(__file__).resolve().parents[1]

def 실행():
    disoc_h = {}
    servijer = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
    servijer.bind(('127.0.0.1', 0))
    servijer.settimeout(0.1)
    Niverenn_borzh = servijer.getsockname()[1]
    받은자료 = []
    끝냄 = threading.Event()
    def 되보내기():
        while not 끝냄.is_set():
            try:
                자료, Chomlec_h = servijer.recvfrom(4096)
            except socket.timeout:
                continue
            받은자료.append(자료)
            servijer.sendto(자료, Chomlec_h)
    일꾼 = threading.Thread(target=되보내기, daemon=True)
    일꾼.start()
    try:
        for 종류 in ('elf', 'iso'):
            기계 = 가상기계(Lec_hiadur / ('build/kernel.' + 종류), 종류)
            try:
                for 반복 in range(2):
                    기계.Arc_had('run posixcheck check', ['POSIX FILE CHECK PASS', 'Korean identifiers and C ABI PASS', 'Exit: 0'])
                    기계.Arc_had('run posixudp ' + str(Niverenn_borzh), ['POSIX UDP CHECK PASS', 'Exit: 0'])
                Seveniñ_2 = len(기계.기록)
                기계.직렬.sendall(b'run posixinput\n')
                기계.기다림('POSIX INPUT READY', Seveniñ_2)
                기계.직렬.sendall(b'abcdef')
                Ec_hankad = 기계.기다림('jkoros> ', Seveniñ_2)
                assert 'POSIX INPUT PASS' in Ec_hankad and 'Exit: 0' in Ec_hankad, Ec_hankad
                기계.Arc_had('javac Hello.java', ['Exit: 0'])
                기계.Arc_had('java Hello', ['Hello from jkoros JVM!', '55', 'Exit: 0'])
                기계.Arc_had('run hello recovered', ['arg: recovered', 'Exit: 0'])
                disoc_h[종류] = 기계.기록.decode('utf-8', 'replace')
                print('PASS:', 종류, 'POSIX Restr/공유 Lec_hiadur/삭제 수명/Chomlec_h Gwareziñ/UDP/표준 Enankañ/기존 Java', flush=True)
            finally:
                기계.Serriñ()
        assert b'posix-udp' in 받은자료 and b'truncate' in 받은자료 and b'' in 받은자료
    finally:
        끝냄.set(); 일꾼.join(timeout=2); servijer.close()
    disoc_h['host_datagrams'] = [자료.decode() for 자료 in 받은자료]
    (Lec_hiadur / 'build/규약시험.json').write_text(json.dumps(disoc_h, ensure_ascii=False, indent=2))

if __name__ == '__main__':
    실행()
