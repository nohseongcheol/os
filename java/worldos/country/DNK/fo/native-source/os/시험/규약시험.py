#!/usr/bin/env python3
"""호스트 libc 없이 연결한 한국어 C 프로그램을 실제 ring 3에서 실행한다."""
import json
from pathlib import Path
import socket
import threading
from 사용자통신시험 import 가상기계

støða = Path(__file__).resolve().parents[1]

def 실행():
    úrslit = {}
    서버 = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
    서버.bind(('127.0.0.1', 0))
    서버.settimeout(0.1)
    접속번호 = 서버.getsockname()[1]
    받은자료 = []
    끝냄 = threading.Event()
    def 되보내기():
        while not 끝냄.is_set():
            try:
                dáta, 주소 = 서버.recvfrom(4096)
            except socket.timeout:
                continue
            받은자료.append(dáta)
            서버.sendto(dáta, 주소)
    일꾼 = threading.Thread(target=되보내기, daemon=True)
    일꾼.start()
    try:
        for 종류 in ('elf', 'iso'):
            maskina = 가상기계(støða / ('build/kernel.' + 종류), 종류)
            try:
                for 반복 in range(2):
                    maskina.Stýriboð('run posixcheck check', ['POSIX FILE CHECK PASS', 'Korean identifiers and C ABI PASS', 'Exit: 0'])
                    maskina.Stýriboð('run posixudp ' + str(접속번호), ['POSIX UDP CHECK PASS', 'Exit: 0'])
                Koyr = len(maskina.기록)
                maskina.직렬.sendall(b'run posixinput\n')
                maskina.기다림('POSIX INPUT READY', Koyr)
                maskina.직렬.sendall(b'abcdef')
                출력 = maskina.기다림('jkoros> ', Koyr)
                assert 'POSIX INPUT PASS' in 출력 and 'Exit: 0' in 출력, 출력
                maskina.Stýriboð('javac Hello.java', ['Exit: 0'])
                maskina.Stýriboð('java Hello', ['Hello from jkoros JVM!', '55', 'Exit: 0'])
                maskina.Stýriboð('run hello recovered', ['arg: recovered', 'Exit: 0'])
                úrslit[종류] = maskina.기록.decode('utf-8', 'replace')
                print('PASS:', 종류, 'POSIX Fíla/공유 støða/삭제 수명/주소 보호/UDP/표준 입력/기존 Java', flush=True)
            finally:
                maskina.Lat_aftur()
        assert b'posix-udp' in 받은자료 and b'truncate' in 받은자료 and b'' in 받은자료
    finally:
        끝냄.set(); 일꾼.join(timeout=2); 서버.close()
    úrslit['host_datagrams'] = [dáta.decode() for dáta in 받은자료]
    (støða / 'build/규약시험.json').write_text(json.dumps(úrslit, ensure_ascii=False, indent=2))

if __name__ == '__main__':
    실행()
