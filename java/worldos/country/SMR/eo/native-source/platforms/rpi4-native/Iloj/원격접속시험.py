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
from 실행 import 기준, Komando
from 통신다리 import 통신다리


def Ruli():
    해석기 = argparse.ArgumentParser(description=__doc__)
    해석기.add_argument('--kernel', type=Path, default=기준 / 'build/kernel8.img')
    해석기.add_argument('--access', type=Path, default=기준 / 'build/remote/access.json')
    해석기.add_argument('--output', type=Path, default=기준 / 'build/verification/native-remote')
    Argumentoj = 해석기.parse_args()
    Eligo = Argumentoj.output
    Eligo.mkdir(parents=True, exist_ok=True)
    Agordoj = json.loads(Argumentoj.access.read_text())
    보고 = {'passed': False, 'physical_board_tested': False, 'linux_loaded': False,
          'kernel_sha256': hashlib.sha256(Argumentoj.kernel.read_bytes()).hexdigest(), 'checks': []}
    def 빈포트():
        with socket.socket() as Konekti:
            Konekti.bind(('127.0.0.5', 0))
            return Konekti.getsockname()[1]
    셸포트, 화면포트, 파일포트 = 빈포트(), 빈포트(), 빈포트()
    기록 = bytearray()
    과정 = None
    try:
        with tempfile.TemporaryDirectory(prefix='jkoros-remote-') as 임시, 통신다리(파일포트,
                ['tcp:{}:22'.format(셸포트), 'tcp:{}:5900'.format(화면포트)], 호스트주소='127.0.0.5') as 다리:
            실행인수 = Komando()
            실행인수[실행인수.index('-kernel') + 1] = str(Argumentoj.kernel.resolve())
            과정 = subprocess.Popen(실행인수 + ['-display','none','-monitor','none','-serial','stdio'] + 다리.전달인수(),
                    stdin=subprocess.PIPE, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, bufsize=0)
            def 수집():
                while True:
                    datumo = 과정.stdout.read(4096)
                    if not datumo: break
                    기록.extend(datumo)
            가닥 = threading.Thread(target=수집, daemon=True)
            가닥.start()
            def 기다림(말, 처음=0, Limo=60):
                끝 = time.monotonic() + Limo
                while 말 not in 기록[처음:]:
                    if time.monotonic()>끝 or 과정.poll() is not None:
                        raise AssertionError('Missing '+repr(말)+'\n'+기록[처음:].decode('utf-8','replace'))
                    time.sleep(.02)
            기다림(b'jkoros-native> ')
            도우미 = Path(임시)/'askpass'
            도우미.write_text('#!/usr/bin/python3\nimport os\nprint(os.environ["JKOROS_TEST_PASSWORD"])\n')
            도우미.chmod(0o700)
            Medio = dict(os.environ, DISPLAY=':999', SSH_ASKPASS=str(도우미), SSH_ASKPASS_REQUIRE='force')
            def 보안셸(Pasvorto, 명령어, 추가=()):
                Medio['JKOROS_TEST_PASSWORD']=Pasvorto
                Argumentoj=['ssh','-v']+list(추가)+['-p',str(셸포트),'-o','StrictHostKeyChecking=no','-o','UserKnownHostsFile='+str(Path(임시)/'known_hosts'),
                    '-o','PreferredAuthentications=password','-o','PubkeyAuthentication=no','-o','NumberOfPasswordPrompts=1',
                    '-o','ConnectTimeout=20','user@127.0.0.5',명령어]
                rezulto=subprocess.run(Argumentoj,stdin=subprocess.DEVNULL,stdout=subprocess.PIPE,stderr=subprocess.PIPE,
                                    env=Medio,start_new_session=True,timeout=50)
                return rezulto
            rezulto=보안셸('!' + Agordoj['ssh_password'], 'echo SHOULD_NOT_RUN')
            (Eligo/'ssh-rejected.log').write_bytes(rezulto.stderr)
            assert rezulto.returncode!=0 and b'Permission denied' in rezulto.stderr and b'SHOULD_NOT_RUN' not in 기록, rezulto.stderr
            보고['checks'].append('SSH incorrect password rejected')
            time.sleep(.5)
            rezulto=보안셸(Agordoj['ssh_password'], 'echo SSH_NATIVE_PASS')
            (Eligo/'ssh.log').write_bytes(rezulto.stderr)
            (Eligo/'ssh-output.txt').write_bytes(rezulto.stdout)
            assert rezulto.returncode==0 and b'SSH_NATIVE_PASS' in rezulto.stdout, (rezulto.returncode,rezulto.stdout,rezulto.stderr)
            보고['checks'].append('OpenSSH password authentication and native shell exec')
            assert b'cipher: aes128-ctr MAC: hmac-sha2-256' in rezulto.stderr, rezulto.stderr
            보고['checks'].append('Negotiated allowlisted AES-CTR / HMAC-SHA256')
            print('SSH authentication / exec PASS',flush=True)
            time.sleep(.3)
            rezulto=보안셸(Agordoj['ssh_password'], 'cd /example/java; java 출력예제; cd /')
            assert rezulto.returncode==0 and 'JAVA Eligo: 안녕하세요 😀'.encode() in rezulto.stdout,rezulto.stdout
            보고['checks'].append('SSH executes EL0 Java example with UTF-8 output')
            time.sleep(.3)
            rezulto=보안셸(Agordoj['ssh_password'], 'missing_remote_command')
            assert rezulto.returncode==127,rezulto.returncode
            보고['checks'].append('SSH nonzero command exit status')
            time.sleep(.3)
            rezulto=보안셸(Agordoj['ssh_password'], 'cat /example/java/창예제.java', ('-o', 'RekeyLimit=1K'))
            (Eligo/'ssh-rekey.log').write_bytes(rezulto.stderr)
            assert rezulto.returncode==0 and 'class 창예제'.encode() in rezulto.stdout, (rezulto.returncode,rezulto.stdout,rezulto.stderr)
            assert rezulto.stderr.count(b'SSH2_MSG_NEWKEYS received')>=2, rezulto.stderr
            보고['checks'].append('OpenSSH rekey during native command output')
            time.sleep(.3)
            대화인수=['ssh','-tt','-p',str(셸포트),'-o','StrictHostKeyChecking=yes','-o','UserKnownHostsFile='+str(Path(임시)/'known_hosts'),
                '-o','PreferredAuthentications=password','-o','PubkeyAuthentication=no','-o','NumberOfPasswordPrompts=1','user@127.0.0.5']
            대화=subprocess.Popen(대화인수,stdin=subprocess.PIPE,stdout=subprocess.PIPE,stderr=subprocess.PIPE,env=Medio,start_new_session=True,bufsize=0)
            대화기록=bytearray();Elekto=selectors.DefaultSelector();Elekto.register(대화.stdout,selectors.EVENT_READ)
            def 대화읽기(표시):
                limdato=time.monotonic()+30
                while 표시 not in 대화기록:
                    if time.monotonic()>limdato or 대화.poll() is not None:raise AssertionError('SSH interactive missing '+repr(표시)+' '+repr(bytes(대화기록)))
                    for 항목,_ in Elekto.select(.1):
                        조각=항목.fileobj.read(4096)
                        if 조각:대화기록.extend(조각)
            try:
                대화읽기(b'shared native console')
                대화.stdin.write(b'echo SSH_INTERACTIVE_PASS\r');대화.stdin.flush();대화읽기(b'\r\nSSH_INTERACTIVE_PASS\r\n')
                대화.stdin.write(b'\x04');대화.stdin.flush();나머지,eraro=대화.communicate(timeout=15)
                assert 대화.returncode==0 and b'PTY allocation request failed' not in eraro,(대화.returncode,eraro)
                (Eligo/'ssh-interactive.txt').write_bytes(대화기록+나머지)
            finally:
                Elekto.close()
                if 대화.poll() is None:대화.kill();대화.wait()
            보고['checks'].append('SSH interactive terminal request, command, Ctrl-D disconnect')
            def 정확히(Konekti, nombro):
                datumo=bytearray()
                while len(datumo)<nombro:
                    덩이=Konekti.recv(nombro-len(datumo))
                    if not 덩이: raise AssertionError('RFB EOF')
                    datumo.extend(덩이)
                return bytes(datumo)
            def 화면인증(Pasvorto):
                Konekti=socket.create_connection(('127.0.0.5',화면포트),10);Konekti.settimeout(30)
                assert 정확히(Konekti,12)==b'RFB 003.008\n'
                Konekti.sendall(b'RFB 003.008\n');assert 정확히(Konekti,2)==b'\x01\x02'
                Konekti.sendall(b'\x02');도전=정확히(Konekti,16)
                입력암호=Pasvorto.encode('ascii')[:8].ljust(8, b'\0')
                열쇠=bytes(int('{:08b}'.format(nombro)[::-1],2) for nombro in 입력암호)
                Konekti.sendall(DES.new(열쇠,DES.MODE_ECB).encrypt(도전))
                Stato=struct.unpack('!I',정확히(Konekti,4))[0]
                return Konekti,Stato
            Nevalida_pasvorto='!' if not Agordoj['vnc_password'].startswith('!') else '?'
            Konekti,Stato=화면인증(Nevalida_pasvorto);assert Stato==1;Konekti.close();time.sleep(.6)
            보고['checks'].append('VNC incorrect password rejected')
            Konekti,Stato=화면인증(Agordoj['vnc_password']);assert Stato==0
            with Konekti:
                Konekti.sendall(b'\x01');초기=정확히(Konekti,24);larĝeco,alteco=struct.unpack('!HH',초기[:4]);Nomo=정확히(Konekti,struct.unpack('!I',초기[20:24])[0])
                assert (larĝeco,alteco)==(640,480) and b'jkoros native'==Nomo
                def ekrano(증분=0):
                    Konekti.sendall(struct.pack('!BBHHHH',3,증분,0,0,larĝeco,alteco));머리=정확히(Konekti,4);nombro=struct.unpack('!H',머리[2:])[0];합계=0
                    desegnado=bytearray(larĝeco*alteco*4)
                    for _ in range(nombro):
                        가로좌표,세로좌표,영역너비,영역높이,방식=struct.unpack('!HHHHi',정확히(Konekti,12));assert 방식==0 and 가로좌표+영역너비<=larĝeco and 세로좌표+영역높이<=alteco
                        rastrumero=정확히(Konekti,영역너비*영역높이*4);합계+=len(rastrumero)
                        for Linio in range(영역높이):desegnado[((세로좌표+Linio)*larĝeco+가로좌표)*4:((세로좌표+Linio)*larĝeco+가로좌표+영역너비)*4]=rastrumero[Linio*영역너비*4:(Linio+1)*영역너비*4]
                    if not 증분:
                        from PIL import Image
                        Image.frombytes('RGB',(larĝeco,alteco),bytes(desegnado),'raw','BGRX').save(str(Eligo/'native-vnc.png'))
                    return nombro,합계
                nombro,합계=ekrano();assert nombro>0 and 합계==larĝeco*alteco*4
                보고['checks'].append('Native framebuffer RFB full update {} bytes'.format(합계))
                nombro,합계=ekrano(1);assert 합계<larĝeco*alteco*4
                보고['checks'].append('RFB incremental update')
                처음=len(기록)
                for signo in 'echo VNC_NATIVE_PASS\r':
                    simbolo=0xff0d if signo=='\r' else ord(signo)
                    Konekti.sendall(struct.pack('!BBHI',4,1,0,simbolo));Konekti.sendall(struct.pack('!BBHI',4,0,0,simbolo))
                기다림(b'VNC_NATIVE_PASS',처음)
                보고['checks'].append('Authenticated VNC keyboard executes guest shell command')
                def klavo(simbolo,누름=1):Konekti.sendall(struct.pack('!BBHI',4,누름,0,simbolo))
                처음=len(기록)
                for signo in 'echo ':klavo(ord(signo))
                klavo(0xffc6)
                for signo in 'gksrmf':klavo(ord(signo))
                klavo(0xffc6);klavo(0xff0d)
                기다림('\r\n한글\r\n'.encode(),처음)
                보고['checks'].append('Native VNC F9 two-set Hangul composition')
                Konekti.sendall(struct.pack('!BBHH',5,0,120,100))
                보고['checks'].append('VNC pointer input accepted')
            과정.stdin.write(b'poweroff\n');과정.stdin.flush();과정.wait(timeout=15);assert 과정.returncode==0
            보고['passed']=True
    finally:
        if 과정 and 과정.poll() is None:
            과정.terminate()
            try: 과정.wait(timeout=5)
            except subprocess.TimeoutExpired: 과정.kill();과정.wait()
        (Eligo/'serial.log').write_bytes(기록)
        (Eligo/'report.json').write_text(json.dumps(보고,ensure_ascii=False,indent=2)+'\n')
    print(json.dumps(보고,ensure_ascii=False,indent=2))


if __name__=='__main__': Ruli()
