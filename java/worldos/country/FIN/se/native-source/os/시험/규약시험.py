#!/usr/bin/env python3
"""호스트 libc 없이 연결한 한국어 C 프로그램을 실제 ring 3에서 실행한다."""
import json
from pathlib import Path
import socket
import threading
from 사용자통신시험 import 가상기계

위치 = Path(__file__).resolve().parents[1]

def 실행():
    boađus = {}
    bálvá = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
    bálvá.bind(('127.0.0.1', 0))
    bálvá.settimeout(0.1)
    접속번호 = bálvá.getsockname()[1]
    받은자료 = []
    끝냄 = threading.Event()
    def 되보내기():
        while not 끝냄.is_set():
            try:
                자료, 주소 = bálvá.recvfrom(4096)
            except socket.timeout:
                continue
            받은자료.append(자료)
            bálvá.sendto(자료, 주소)
    일꾼 = threading.Thread(target=되보내기, daemon=True)
    일꾼.start()
    try:
        for 종류 in ('elf', 'iso'):
            mašiidna = 가상기계(위치 / ('build/kernel.' + 종류), 종류)
            try:
                for 반복 in range(2):
                    mašiidna.Gohččun('run posixcheck check', ['POSIX FILE CHECK PASS', 'Korean identifiers and C ABI PASS', 'Exit: 0'])
                    mašiidna.Gohččun('run posixudp ' + str(접속번호), ['POSIX UDP CHECK PASS', 'Exit: 0'])
                시작 = len(mašiidna.기록)
                mašiidna.직렬.sendall(b'run posixinput\n')
                mašiidna.기다림('POSIX INPUT READY', 시작)
                mašiidna.직렬.sendall(b'abcdef')
                출력 = mašiidna.기다림('jkoros> ', 시작)
                assert 'POSIX INPUT PASS' in 출력 and 'Exit: 0' in 출력, 출력
                mašiidna.Gohččun('javac Hello.java', ['Exit: 0'])
                mašiidna.Gohččun('java Hello', ['Hello from jkoros JVM!', '55', 'Exit: 0'])
                mašiidna.Gohččun('run hello recovered', ['arg: recovered', 'Exit: 0'])
                boađus[종류] = mašiidna.기록.decode('utf-8', 'replace')
                print('PASS:', 종류, 'POSIX Fiila/공유 위치/삭제 수명/주소 보호/UDP/표준 biebman/기존 Java', flush=True)
            finally:
                mašiidna.Gidde()
        assert b'posix-udp' in 받은자료 and b'truncate' in 받은자료 and b'' in 받은자료
    finally:
        끝냄.set(); 일꾼.join(timeout=2); bálvá.close()
    boađus['host_datagrams'] = [자료.decode() for 자료 in 받은자료]
    (위치 / 'build/규약시험.json').write_text(json.dumps(boađus, ensure_ascii=False, indent=2))

if __name__ == '__main__':
    실행()
