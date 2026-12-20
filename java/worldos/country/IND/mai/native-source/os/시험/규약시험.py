#!/usr/bin/env python3
"""호스트 libc 없이 연결한 한국어 C 프로그램을 실제 ring 3에서 실행한다."""
import json
from pathlib import Path
import socket
import threading
from 사용자통신시험 import 가상기계

स्थिति = Path(__file__).resolve().parents[1]

def 실행():
    नतीजा = {}
    서버 = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
    서버.bind(('127.0.0.1', 0))
    서버.settimeout(0.1)
    접속번호 = 서버.getsockname()[1]
    받은자료 = []
    끝냄 = threading.Event()
    def 되보내기():
        while not 끝냄.is_set():
            try:
                자료, पता = 서버.recvfrom(4096)
            except socket.timeout:
                continue
            받은자료.append(자료)
            서버.sendto(자료, पता)
    일꾼 = threading.Thread(target=되보내기, daemon=True)
    일꾼.start()
    try:
        for 종류 in ('elf', 'iso'):
            기계 = 가상기계(स्थिति / ('build/kernel.' + 종류), 종류)
            try:
                for 반복 in range(2):
                    기계.कमांड('run posixcheck check', ['POSIX FILE CHECK PASS', 'Korean identifiers and C ABI PASS', 'Exit: 0'])
                    기계.कमांड('run posixudp ' + str(접속번호), ['POSIX UDP CHECK PASS', 'Exit: 0'])
                चलाबू = len(기계.기록)
                기계.직렬.sendall(b'run posixinput\n')
                기계.기다림('POSIX INPUT READY', चलाबू)
                기계.직렬.sendall(b'abcdef')
                आउटपुट = 기계.기다림('jkoros> ', चलाबू)
                assert 'POSIX INPUT PASS' in आउटपुट and 'Exit: 0' in आउटपुट, आउटपुट
                기계.कमांड('javac Hello.java', ['Exit: 0'])
                기계.कमांड('java Hello', ['Hello from jkoros JVM!', '55', 'Exit: 0'])
                기계.कमांड('run hello recovered', ['arg: recovered', 'Exit: 0'])
                नतीजा[종류] = 기계.기록.decode('utf-8', 'replace')
                print('PASS:', 종류, 'POSIX फाइल/공유 स्थिति/삭제 수명/पता 보호/UDP/표준 इनपुट/기존 Java', flush=True)
            finally:
                기계.बन्न_करू()
        assert b'posix-udp' in 받은자료 and b'truncate' in 받은자료 and b'' in 받은자료
    finally:
        끝냄.set(); 일꾼.join(timeout=2); 서버.close()
    नतीजा['host_datagrams'] = [자료.decode() for 자료 in 받은자료]
    (स्थिति / 'build/규약시험.json').write_text(json.dumps(नतीजा, ensure_ascii=False, indent=2))

if __name__ == '__main__':
    실행()
