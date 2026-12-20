#!/usr/bin/env python3
"""مہمان_b78e430d libc 없이 연결한 한국어 C 프로그램을 اصلی_کوائف ring 3에서 실행한다."""
import json
from pathlib import Path
import socket
import threading
from 사용자통신시험 import مجازی_مشین

위치 = Path(__file__).resolve().parents[1]

def نفاذ_کرو_حکم():
    نَتِیجَہ = {}
    سرور_قدر = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
    سرور_قدر.bind(('127.0.0.1', 0))
    سرور_قدر.settimeout(0.1)
    접속번호 = سرور_قدر.getsockname()[1]
    받은자료 = []
    끝냄 = threading.Event()
    def 되보내기():
        while not 끝냄.is_set():
            try:
                کوائف, پتا = سرور_قدر.recvfrom(4096)
            except socket.timeout:
                continue
            받은자료.append(کوائف)
            سرور_قدر.sendto(کوائف, پتا)
    일꾼 = threading.Thread(target=되보내기, daemon=True)
    일꾼.start()
    try:
        for قسم in ('elf', 'iso'):
            مشین = مجازی_مشین(위치 / ('build/kernel.' + قسم), قسم)
            try:
                for تکرار_قدر in range(2):
                    مشین.حکم('run posixcheck check', ['POSIX FILE CHECK PASS', 'Korean identifiers and C ABI PASS', 'Exit: 0'])
                    مشین.حکم('run posixudp ' + str(접속번호), ['POSIX UDP CHECK PASS', 'Exit: 0'])
                چلاؤ = len(مشین.لاگ_صف)
                مشین.직렬.sendall(b'run posixinput\n')
                مشین.기다림('POSIX INPUT READY', چلاؤ)
                مشین.직렬.sendall(b'abcdef')
                출력 = مشین.기다림('jkoros> ', چلاؤ)
                assert 'POSIX INPUT PASS' in 출력 and 'Exit: 0' in 출력, 출력
                مشین.حکم('javac Hello.java', ['Exit: 0'])
                مشین.حکم('java Hello', ['Hello from jkoros JVM!', '55', 'Exit: 0'])
                مشین.حکم('run hello recovered', ['arg: recovered', 'Exit: 0'])
                نَتِیجَہ[قسم] = مشین.لاگ_صف.decode('utf-8', 'replace')
                print('PASS:', قسم, 'POSIX فائل/공유 위치/삭제 수명/پتا حفاظت_کرو_قدر/UDP/표준 입력/기존 Java', flush=True)
            finally:
                مشین.بند_کرو()
        assert b'posix-udp' in 받은자료 and b'truncate' in 받은자료 and b'' in 받은자료
    finally:
        끝냄.set(); 일꾼.join(timeout=2); سرور_قدر.close()
    نَتِیجَہ['host_datagrams'] = [کوائف.decode() for کوائف in 받은자료]
    (위치 / 'build/규약시험.json').write_text(json.dumps(نَتِیجَہ, ensure_ascii=False, indent=2))

if __name__ == '__main__':
    نفاذ_کرو_حکم()
