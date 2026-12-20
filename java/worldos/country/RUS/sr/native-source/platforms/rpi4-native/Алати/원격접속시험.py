#!/usr/bin/env python3
"""실제 OpenSSH 클라이언트와 RFB 클라이언트로 게스트 서비스를 검증한다."""
import argparse
import hashlib
import json
import os
from pathlib import Path
import socket
import struct
import subprocess
import tempfile
import threading
import time
import selectors
from Crypto.Cipher import DES
from 실행 import 기준, Наредба
from 통신다리 import 통신다리


def Покрени():
    해석기 = argparse.ArgumentParser(description=__doc__)
    해석기.add_argument('--kernel', type=Path, default=기준 / 'build/kernel8.img')
    해석기.add_argument('--access', type=Path, default=기준 / 'build/remote/access.json')
    해석기.add_argument('--output', type=Path, default=기준 / 'build/verification/native-remote')
    Аргументи = 해석기.parse_args()
    Излаз = Аргументи.output
    Излаз.mkdir(parents=True, exist_ok=True)
    Поставке = json.loads(Аргументи.access.read_text())
    보고 = {'passed': False, 'physical_board_tested': False, 'linux_loaded': False,
          'kernel_sha256': hashlib.sha256(Аргументи.kernel.read_bytes()).hexdigest(), 'checks': []}
    def 빈포트():
        with socket.socket() as Повежи_се:
            Повежи_се.bind(('127.0.0.5', 0))
            return Повежи_се.getsockname()[1]
    셸포트, 화면포트, 파일포트 = 빈포트(), 빈포트(), 빈포트()
    기록 = bytearray()
    과정 = None
    try:
        with tempfile.TemporaryDirectory(prefix='jkoros-remote-') as 임시, 통신다리(파일포트,
                ['tcp:{}:22'.format(셸포트), 'tcp:{}:5900'.format(화면포트)], 호스트주소='127.0.0.5') as 다리:
            실행인수 = Наредба()
            실행인수[실행인수.index('-kernel') + 1] = str(Аргументи.kernel.resolve())
            과정 = subprocess.Popen(실행인수 + ['-display','none','-monitor','none','-serial','stdio'] + 다리.전달인수(),
                    stdin=subprocess.PIPE, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, bufsize=0)
            def 수집():
                while True:
                    податак = 과정.stdout.read(4096)
                    if not податак: break
                    기록.extend(податак)
            가닥 = threading.Thread(target=수집, daemon=True)
            가닥.start()
            def 기다림(말, 처음=0, 제한=60):
                끝 = time.monotonic() + 제한
                while 말 not in 기록[처음:]:
                    if time.monotonic()>끝 or 과정.poll() is not None:
                        raise AssertionError('Missing '+repr(말)+'\n'+기록[처음:].decode('utf-8','replace'))
                    time.sleep(.02)
            기다림(b'jkoros-native> ')
            도우미 = Path(임시)/'askpass'
            도우미.write_text('#!/usr/bin/python3\nimport os\nprint(os.environ["JKOROS_TEST_PASSWORD"])\n')
            도우미.chmod(0o700)
            Окружење = dict(os.environ, DISPLAY=':999', SSH_ASKPASS=str(도우미), SSH_ASKPASS_REQUIRE='force')
            def 보안셸(Лозинка, 명령어, 추가=()):
                Окружење['JKOROS_TEST_PASSWORD']=Лозинка
                Аргументи=['ssh','-v']+list(추가)+['-p',str(셸포트),'-o','StrictHostKeyChecking=no','-o','UserKnownHostsFile='+str(Path(임시)/'known_hosts'),
                    '-o','PreferredAuthentications=password','-o','PubkeyAuthentication=no','-o','NumberOfPasswordPrompts=1',
                    '-o','ConnectTimeout=20','user@127.0.0.5',명령어]
                ИСХОД=subprocess.run(Аргументи,stdin=subprocess.DEVNULL,stdout=subprocess.PIPE,stderr=subprocess.PIPE,
                                    env=Окружење,start_new_session=True,timeout=50)
                return ИСХОД
            ИСХОД=보안셸('!' + Поставке['ssh_password'], 'echo SHOULD_NOT_RUN')
            (Излаз/'ssh-rejected.log').write_bytes(ИСХОД.stderr)
            assert ИСХОД.returncode!=0 and b'Permission denied' in ИСХОД.stderr and b'SHOULD_NOT_RUN' not in 기록, ИСХОД.stderr
            보고['checks'].append('SSH incorrect password rejected')
            time.sleep(.5)
            ИСХОД=보안셸(Поставке['ssh_password'], 'echo SSH_NATIVE_PASS')
            (Излаз/'ssh.log').write_bytes(ИСХОД.stderr)
            (Излаз/'ssh-output.txt').write_bytes(ИСХОД.stdout)
            assert ИСХОД.returncode==0 and b'SSH_NATIVE_PASS' in ИСХОД.stdout, (ИСХОД.returncode,ИСХОД.stdout,ИСХОД.stderr)
            보고['checks'].append('OpenSSH password authentication and native shell exec')
            assert b'cipher: aes128-ctr MAC: hmac-sha2-256' in ИСХОД.stderr, ИСХОД.stderr
            보고['checks'].append('Negotiated allowlisted AES-CTR / HMAC-SHA256')
            print('SSH authentication / exec PASS',flush=True)
            time.sleep(.3)
            ИСХОД=보안셸(Поставке['ssh_password'], 'cd /example/java; java 출력예제; cd /')
            assert ИСХОД.returncode==0 and 'JAVA Излаз: 안녕하세요 😀'.encode() in ИСХОД.stdout,ИСХОД.stdout
            보고['checks'].append('SSH executes EL0 Java example with UTF-8 output')
            time.sleep(.3)
            ИСХОД=보안셸(Поставке['ssh_password'], 'missing_remote_command')
            assert ИСХОД.returncode==127,ИСХОД.returncode
            보고['checks'].append('SSH nonzero command exit status')
            time.sleep(.3)
            ИСХОД=보안셸(Поставке['ssh_password'], 'cat /example/java/창예제.java', ('-o', 'RekeyLimit=1K'))
            (Излаз/'ssh-rekey.log').write_bytes(ИСХОД.stderr)
            assert ИСХОД.returncode==0 and 'class 창예제'.encode() in ИСХОД.stdout, (ИСХОД.returncode,ИСХОД.stdout,ИСХОД.stderr)
            assert ИСХОД.stderr.count(b'SSH2_MSG_NEWKEYS received')>=2, ИСХОД.stderr
            보고['checks'].append('OpenSSH rekey during native command output')
            time.sleep(.3)
            대화인수=['ssh','-tt','-p',str(셸포트),'-o','StrictHostKeyChecking=yes','-o','UserKnownHostsFile='+str(Path(임시)/'known_hosts'),
                '-o','PreferredAuthentications=password','-o','PubkeyAuthentication=no','-o','NumberOfPasswordPrompts=1','user@127.0.0.5']
            대화=subprocess.Popen(대화인수,stdin=subprocess.PIPE,stdout=subprocess.PIPE,stderr=subprocess.PIPE,env=Окружење,start_new_session=True,bufsize=0)
            대화기록=bytearray();Избор=selectors.DefaultSelector();Избор.register(대화.stdout,selectors.EVENT_READ)
            def 대화읽기(표시):
                마감=time.monotonic()+30
                while 표시 not in 대화기록:
                    if time.monotonic()>마감 or 대화.poll() is not None:raise AssertionError('SSH interactive missing '+repr(표시)+' '+repr(bytes(대화기록)))
                    for 항목,_ in Избор.select(.1):
                        조각=항목.fileobj.read(4096)
                        if 조각:대화기록.extend(조각)
            try:
                대화읽기(b'shared native console')
                대화.stdin.write(b'echo SSH_INTERACTIVE_PASS\r');대화.stdin.flush();대화읽기(b'\r\nSSH_INTERACTIVE_PASS\r\n')
                대화.stdin.write(b'\x04');대화.stdin.flush();나머지,ГРЕШКА=대화.communicate(timeout=15)
                assert 대화.returncode==0 and b'PTY allocation request failed' not in ГРЕШКА,(대화.returncode,ГРЕШКА)
                (Излаз/'ssh-interactive.txt').write_bytes(대화기록+나머지)
            finally:
                Избор.close()
                if 대화.poll() is None:대화.kill();대화.wait()
            보고['checks'].append('SSH interactive terminal request, command, Ctrl-D disconnect')
            def 정확히(Повежи_се, број):
                податак=bytearray()
                while len(податак)<број:
                    덩이=Повежи_се.recv(број-len(податак))
                    if not 덩이: raise AssertionError('RFB EOF')
                    податак.extend(덩이)
                return bytes(податак)
            def 화면인증(Лозинка):
                Повежи_се=socket.create_connection(('127.0.0.5',화면포트),10);Повежи_се.settimeout(30)
                assert 정확히(Повежи_се,12)==b'RFB 003.008\n'
                Повежи_се.sendall(b'RFB 003.008\n');assert 정확히(Повежи_се,2)==b'\x01\x02'
                Повежи_се.sendall(b'\x02');도전=정확히(Повежи_се,16)
                입력암호=Лозинка.encode('ascii')[:8].ljust(8, b'\0')
                열쇠=bytes(int('{:08b}'.format(број)[::-1],2) for број in 입력암호)
                Повежи_се.sendall(DES.new(열쇠,DES.MODE_ECB).encrypt(도전))
                상태=struct.unpack('!I',정확히(Повежи_се,4))[0]
                return Повежи_се,상태
            잘못된암호='!' if not Поставке['vnc_password'].startswith('!') else '?'
            Повежи_се,상태=화면인증(잘못된암호);assert 상태==1;Повежи_се.close();time.sleep(.6)
            보고['checks'].append('VNC incorrect password rejected')
            Повежи_се,상태=화면인증(Поставке['vnc_password']);assert 상태==0
            with Повежи_се:
                Повежи_се.sendall(b'\x01');초기=정확히(Повежи_се,24);ширина,висина=struct.unpack('!HH',초기[:4]);Назив=정확히(Повежи_се,struct.unpack('!I',초기[20:24])[0])
                assert (ширина,висина)==(640,480) and b'jkoros native'==Назив
                def Екран(증분=0):
                    Повежи_се.sendall(struct.pack('!BBHHHH',3,증분,0,0,ширина,висина));머리=정확히(Повежи_се,4);број=struct.unpack('!H',머리[2:])[0];합계=0
                    Цртеж=bytearray(ширина*висина*4)
                    for _ in range(број):
                        가로좌표,세로좌표,영역너비,영역높이,방식=struct.unpack('!HHHHi',정확히(Повежи_се,12));assert 방식==0 and 가로좌표+영역너비<=ширина and 세로좌표+영역높이<=висина
                        пиксел=정확히(Повежи_се,영역너비*영역높이*4);합계+=len(пиксел)
                        for Ред in range(영역높이):Цртеж[((세로좌표+Ред)*ширина+가로좌표)*4:((세로좌표+Ред)*ширина+가로좌표+영역너비)*4]=пиксел[Ред*영역너비*4:(Ред+1)*영역너비*4]
                    if not 증분:
                        from PIL import Image
                        Image.frombytes('RGB',(ширина,висина),bytes(Цртеж),'raw','BGRX').save(str(Излаз/'native-vnc.png'))
                    return број,합계
                број,합계=Екран();assert број>0 and 합계==ширина*висина*4
                보고['checks'].append('Native framebuffer RFB full update {} bytes'.format(합계))
                број,합계=Екран(1);assert 합계<ширина*висина*4
                보고['checks'].append('RFB incremental update')
                처음=len(기록)
                for Знак in 'echo VNC_NATIVE_PASS\r':
                    симбол=0xff0d if Знак=='\r' else ord(Знак)
                    Повежи_се.sendall(struct.pack('!BBHI',4,1,0,симбол));Повежи_се.sendall(struct.pack('!BBHI',4,0,0,симбол))
                기다림(b'VNC_NATIVE_PASS',처음)
                보고['checks'].append('Authenticated VNC keyboard executes guest shell command')
                def 글쇠(симбол,누름=1):Повежи_се.sendall(struct.pack('!BBHI',4,누름,0,симбол))
                처음=len(기록)
                for Знак in 'echo ':글쇠(ord(Знак))
                글쇠(0xffc6)
                for Знак in 'gksrmf':글쇠(ord(Знак))
                글쇠(0xffc6);글쇠(0xff0d)
                기다림('\r\n한글\r\n'.encode(),처음)
                보고['checks'].append('Native VNC F9 two-set Hangul composition')
                Повежи_се.sendall(struct.pack('!BBHH',5,0,120,100))
                보고['checks'].append('VNC pointer input accepted')
            과정.stdin.write(b'poweroff\n');과정.stdin.flush();과정.wait(timeout=15);assert 과정.returncode==0
            보고['passed']=True
    finally:
        if 과정 and 과정.poll() is None:
            과정.terminate()
            try: 과정.wait(timeout=5)
            except subprocess.TimeoutExpired: 과정.kill();과정.wait()
        (Излаз/'serial.log').write_bytes(기록)
        (Излаз/'report.json').write_text(json.dumps(보고,ensure_ascii=False,indent=2)+'\n')
    print(json.dumps(보고,ensure_ascii=False,indent=2))


if __name__=='__main__': Покрени()
