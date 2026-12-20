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
from 실행 import 기준, Comant
from 통신다리 import 통신다리


def Eseguis():
    해석기 = argparse.ArgumentParser(description=__doc__)
    해석기.add_argument('--kernel', type=Path, default=기준 / 'build/kernel8.img')
    해석기.add_argument('--access', type=Path, default=기준 / 'build/remote/access.json')
    해석기.add_argument('--output', type=Path, default=기준 / 'build/verification/native-remote')
    Argoments = 해석기.parse_args()
    Jessude = Argoments.output
    Jessude.mkdir(parents=True, exist_ok=True)
    Impostazions = json.loads(Argoments.access.read_text())
    보고 = {'passed': False, 'physical_board_tested': False, 'linux_loaded': False,
          'kernel_sha256': hashlib.sha256(Argoments.kernel.read_bytes()).hexdigest(), 'checks': []}
    def 빈포트():
        with socket.socket() as Conetiti:
            Conetiti.bind(('127.0.0.5', 0))
            return Conetiti.getsockname()[1]
    셸포트, 화면포트, 파일포트 = 빈포트(), 빈포트(), 빈포트()
    기록 = bytearray()
    과정 = None
    try:
        with tempfile.TemporaryDirectory(prefix='jkoros-remote-') as 임시, 통신다리(파일포트,
                ['tcp:{}:22'.format(셸포트), 'tcp:{}:5900'.format(화면포트)], 호스트주소='127.0.0.5') as 다리:
            실행인수 = Comant()
            실행인수[실행인수.index('-kernel') + 1] = str(Argoments.kernel.resolve())
            과정 = subprocess.Popen(실행인수 + ['-display','none','-monitor','none','-serial','stdio'] + 다리.전달인수(),
                    stdin=subprocess.PIPE, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, bufsize=0)
            def 수집():
                while True:
                    자료 = 과정.stdout.read(4096)
                    if not 자료: break
                    기록.extend(자료)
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
            Ambient = dict(os.environ, DISPLAY=':999', SSH_ASKPASS=str(도우미), SSH_ASKPASS_REQUIRE='force')
            def 보안셸(Password, 명령어, 추가=()):
                Ambient['JKOROS_TEST_PASSWORD']=Password
                Argoments=['ssh','-v']+list(추가)+['-p',str(셸포트),'-o','StrictHostKeyChecking=no','-o','UserKnownHostsFile='+str(Path(임시)/'known_hosts'),
                    '-o','PreferredAuthentications=password','-o','PubkeyAuthentication=no','-o','NumberOfPasswordPrompts=1',
                    '-o','ConnectTimeout=20','user@127.0.0.5',명령어]
                ôfrin=subprocess.run(Argoments,stdin=subprocess.DEVNULL,stdout=subprocess.PIPE,stderr=subprocess.PIPE,
                                    env=Ambient,start_new_session=True,timeout=50)
                return ôfrin
            ôfrin=보안셸('!' + Impostazions['ssh_password'], 'echo SHOULD_NOT_RUN')
            (Jessude/'ssh-rejected.log').write_bytes(ôfrin.stderr)
            assert ôfrin.returncode!=0 and b'Permission denied' in ôfrin.stderr and b'SHOULD_NOT_RUN' not in 기록, ôfrin.stderr
            보고['checks'].append('SSH incorrect password rejected')
            time.sleep(.5)
            ôfrin=보안셸(Impostazions['ssh_password'], 'echo SSH_NATIVE_PASS')
            (Jessude/'ssh.log').write_bytes(ôfrin.stderr)
            (Jessude/'ssh-output.txt').write_bytes(ôfrin.stdout)
            assert ôfrin.returncode==0 and b'SSH_NATIVE_PASS' in ôfrin.stdout, (ôfrin.returncode,ôfrin.stdout,ôfrin.stderr)
            보고['checks'].append('OpenSSH password authentication and native shell exec')
            assert b'cipher: aes128-ctr MAC: hmac-sha2-256' in ôfrin.stderr, ôfrin.stderr
            보고['checks'].append('Negotiated allowlisted AES-CTR / HMAC-SHA256')
            print('SSH authentication / exec PASS',flush=True)
            time.sleep(.3)
            ôfrin=보안셸(Impostazions['ssh_password'], 'cd /example/java; java 출력예제; cd /')
            assert ôfrin.returncode==0 and 'JAVA Jessude: 안녕하세요 😀'.encode() in ôfrin.stdout,ôfrin.stdout
            보고['checks'].append('SSH executes EL0 Java example with UTF-8 output')
            time.sleep(.3)
            ôfrin=보안셸(Impostazions['ssh_password'], 'missing_remote_command')
            assert ôfrin.returncode==127,ôfrin.returncode
            보고['checks'].append('SSH nonzero command exit status')
            time.sleep(.3)
            ôfrin=보안셸(Impostazions['ssh_password'], 'cat /example/java/창예제.java', ('-o', 'RekeyLimit=1K'))
            (Jessude/'ssh-rekey.log').write_bytes(ôfrin.stderr)
            assert ôfrin.returncode==0 and 'class 창예제'.encode() in ôfrin.stdout, (ôfrin.returncode,ôfrin.stdout,ôfrin.stderr)
            assert ôfrin.stderr.count(b'SSH2_MSG_NEWKEYS received')>=2, ôfrin.stderr
            보고['checks'].append('OpenSSH rekey during native command output')
            time.sleep(.3)
            대화인수=['ssh','-tt','-p',str(셸포트),'-o','StrictHostKeyChecking=yes','-o','UserKnownHostsFile='+str(Path(임시)/'known_hosts'),
                '-o','PreferredAuthentications=password','-o','PubkeyAuthentication=no','-o','NumberOfPasswordPrompts=1','user@127.0.0.5']
            대화=subprocess.Popen(대화인수,stdin=subprocess.PIPE,stdout=subprocess.PIPE,stderr=subprocess.PIPE,env=Ambient,start_new_session=True,bufsize=0)
            대화기록=bytearray();Selezion=selectors.DefaultSelector();Selezion.register(대화.stdout,selectors.EVENT_READ)
            def 대화읽기(표시):
                마감=time.monotonic()+30
                while 표시 not in 대화기록:
                    if time.monotonic()>마감 or 대화.poll() is not None:raise AssertionError('SSH interactive missing '+repr(표시)+' '+repr(bytes(대화기록)))
                    for 항목,_ in Selezion.select(.1):
                        조각=항목.fileobj.read(4096)
                        if 조각:대화기록.extend(조각)
            try:
                대화읽기(b'shared native console')
                대화.stdin.write(b'echo SSH_INTERACTIVE_PASS\r');대화.stdin.flush();대화읽기(b'\r\nSSH_INTERACTIVE_PASS\r\n')
                대화.stdin.write(b'\x04');대화.stdin.flush();나머지,Erôr=대화.communicate(timeout=15)
                assert 대화.returncode==0 and b'PTY allocation request failed' not in Erôr,(대화.returncode,Erôr)
                (Jessude/'ssh-interactive.txt').write_bytes(대화기록+나머지)
            finally:
                Selezion.close()
                if 대화.poll() is None:대화.kill();대화.wait()
            보고['checks'].append('SSH interactive terminal request, command, Ctrl-D disconnect')
            def 정확히(Conetiti, numar):
                자료=bytearray()
                while len(자료)<numar:
                    덩이=Conetiti.recv(numar-len(자료))
                    if not 덩이: raise AssertionError('RFB EOF')
                    자료.extend(덩이)
                return bytes(자료)
            def 화면인증(Password):
                Conetiti=socket.create_connection(('127.0.0.5',화면포트),10);Conetiti.settimeout(30)
                assert 정확히(Conetiti,12)==b'RFB 003.008\n'
                Conetiti.sendall(b'RFB 003.008\n');assert 정확히(Conetiti,2)==b'\x01\x02'
                Conetiti.sendall(b'\x02');도전=정확히(Conetiti,16)
                입력암호=Password.encode('ascii')[:8].ljust(8, b'\0')
                열쇠=bytes(int('{:08b}'.format(numar)[::-1],2) for numar in 입력암호)
                Conetiti.sendall(DES.new(열쇠,DES.MODE_ECB).encrypt(도전))
                Stât=struct.unpack('!I',정확히(Conetiti,4))[0]
                return Conetiti,Stât
            잘못된암호='!' if not Impostazions['vnc_password'].startswith('!') else '?'
            Conetiti,Stât=화면인증(잘못된암호);assert Stât==1;Conetiti.close();time.sleep(.6)
            보고['checks'].append('VNC incorrect password rejected')
            Conetiti,Stât=화면인증(Impostazions['vnc_password']);assert Stât==0
            with Conetiti:
                Conetiti.sendall(b'\x01');초기=정확히(Conetiti,24);Largjece,altece=struct.unpack('!HH',초기[:4]);Nom=정확히(Conetiti,struct.unpack('!I',초기[20:24])[0])
                assert (Largjece,altece)==(640,480) and b'jkoros native'==Nom
                def Schermi(증분=0):
                    Conetiti.sendall(struct.pack('!BBHHHH',3,증분,0,0,Largjece,altece));머리=정확히(Conetiti,4);numar=struct.unpack('!H',머리[2:])[0];합계=0
                    그림=bytearray(Largjece*altece*4)
                    for _ in range(numar):
                        가로좌표,세로좌표,영역너비,영역높이,방식=struct.unpack('!HHHHi',정확히(Conetiti,12));assert 방식==0 and 가로좌표+영역너비<=Largjece and 세로좌표+영역높이<=altece
                        화소=정확히(Conetiti,영역너비*영역높이*4);합계+=len(화소)
                        for Rie in range(영역높이):그림[((세로좌표+Rie)*Largjece+가로좌표)*4:((세로좌표+Rie)*Largjece+가로좌표+영역너비)*4]=화소[Rie*영역너비*4:(Rie+1)*영역너비*4]
                    if not 증분:
                        from PIL import Image
                        Image.frombytes('RGB',(Largjece,altece),bytes(그림),'raw','BGRX').save(str(Jessude/'native-vnc.png'))
                    return numar,합계
                numar,합계=Schermi();assert numar>0 and 합계==Largjece*altece*4
                보고['checks'].append('Native framebuffer RFB full update {} bytes'.format(합계))
                numar,합계=Schermi(1);assert 합계<Largjece*altece*4
                보고['checks'].append('RFB incremental update')
                처음=len(기록)
                for 글자 in 'echo VNC_NATIVE_PASS\r':
                    기호=0xff0d if 글자=='\r' else ord(글자)
                    Conetiti.sendall(struct.pack('!BBHI',4,1,0,기호));Conetiti.sendall(struct.pack('!BBHI',4,0,0,기호))
                기다림(b'VNC_NATIVE_PASS',처음)
                보고['checks'].append('Authenticated VNC keyboard executes guest shell command')
                def 글쇠(기호,누름=1):Conetiti.sendall(struct.pack('!BBHI',4,누름,0,기호))
                처음=len(기록)
                for 글자 in 'echo ':글쇠(ord(글자))
                글쇠(0xffc6)
                for 글자 in 'gksrmf':글쇠(ord(글자))
                글쇠(0xffc6);글쇠(0xff0d)
                기다림('\r\n한글\r\n'.encode(),처음)
                보고['checks'].append('Native VNC F9 two-set Hangul composition')
                Conetiti.sendall(struct.pack('!BBHH',5,0,120,100))
                보고['checks'].append('VNC pointer input accepted')
            과정.stdin.write(b'poweroff\n');과정.stdin.flush();과정.wait(timeout=15);assert 과정.returncode==0
            보고['passed']=True
    finally:
        if 과정 and 과정.poll() is None:
            과정.terminate()
            try: 과정.wait(timeout=5)
            except subprocess.TimeoutExpired: 과정.kill();과정.wait()
        (Jessude/'serial.log').write_bytes(기록)
        (Jessude/'report.json').write_text(json.dumps(보고,ensure_ascii=False,indent=2)+'\n')
    print(json.dumps(보고,ensure_ascii=False,indent=2))


if __name__=='__main__': Eseguis()
