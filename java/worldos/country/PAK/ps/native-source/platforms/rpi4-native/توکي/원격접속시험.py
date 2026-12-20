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
from 실행 import 기준, بولۍ
from 통신다리 import 통신다리


def ځغلول():
    해석기 = argparse.ArgumentParser(description=__doc__)
    해석기.add_argument('--kernel', type=Path, default=기준 / 'build/kernel8.img')
    해석기.add_argument('--access', type=Path, default=기준 / 'build/remote/access.json')
    해석기.add_argument('--output', type=Path, default=기준 / 'build/verification/native-remote')
    인수 = 해석기.parse_args()
    출력 = 인수.output
    출력.mkdir(parents=True, exist_ok=True)
    امستنې = json.loads(인수.access.read_text())
    راپور_ارزښت = {'passed': False, 'physical_board_tested': False, 'linux_loaded': False,
          'kernel_sha256': hashlib.sha256(인수.kernel.read_bytes()).hexdigest(), 'checks': []}
    def 빈포트():
        with socket.socket() as نښلېدل:
            نښلېدل.bind(('127.0.0.5', 0))
            return نښلېدل.getsockname()[1]
    سیپۍ_درشل, 화면포트, دوتنه_درشل = 빈포트(), 빈포트(), 빈포트()
    خبرال_کیل = bytearray()
    과정 = None
    try:
        with tempfile.TemporaryDirectory(prefix='jkoros-remote-') as 임시, 통신다리(دوتنه_درشل,
                ['tcp:{}:22'.format(سیپۍ_درشل), 'tcp:{}:5900'.format(화면포트)], کوربه_پته='127.0.0.5') as 다리:
            실행인수 = بولۍ()
            실행인수[실행인수.index('-kernel') + 1] = str(인수.kernel.resolve())
            과정 = subprocess.Popen(실행인수 + ['-display','none','-monitor','none','-serial','stdio'] + 다리.전달인수(),
                    stdin=subprocess.PIPE, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, bufsize=0)
            def 수집():
                while True:
                    اومتوک = 과정.stdout.read(4096)
                    if not اومتوک: break
                    خبرال_کیل.extend(اومتوک)
            مزى_ارزښت = threading.Thread(target=수집, daemon=True)
            مزى_ارزښت.start()
            def 기다림(말, 처음=0, 제한=60):
                끝 = time.monotonic() + 제한
                while 말 not in خبرال_کیل[처음:]:
                    if time.monotonic()>끝 or 과정.poll() is not None:
                        raise AssertionError('Missing '+repr(말)+'\n'+خبرال_کیل[처음:].decode('utf-8','replace'))
                    time.sleep(.02)
            기다림(b'jkoros-native> ')
            도우미 = Path(임시)/'askpass'
            도우미.write_text('#!/usr/bin/python3\nimport os\nprint(os.environ["JKOROS_TEST_PASSWORD"])\n')
            도우미.chmod(0o700)
            환경 = dict(os.environ, DISPLAY=':999', SSH_ASKPASS=str(도우미), SSH_ASKPASS_REQUIRE='force')
            def 보안셸(تېرنويى_ارزښت, چارښودنه_ارزښت, 추가=()):
                환경['JKOROS_TEST_PASSWORD']=تېرنويى_ارزښت
                인수=['ssh','-v']+list(추가)+['-p',str(سیپۍ_درشل),'-o','StrictHostKeyChecking=no','-o','UserKnownHostsFile='+str(Path(임시)/'known_hosts'),
                    '-o','PreferredAuthentications=password','-o','PubkeyAuthentication=no','-o','NumberOfPasswordPrompts=1',
                    '-o','ConnectTimeout=20','user@127.0.0.5',چارښودنه_ارزښت]
                نتيجه=subprocess.run(인수,stdin=subprocess.DEVNULL,stdout=subprocess.PIPE,stderr=subprocess.PIPE,
                                    env=환경,start_new_session=True,timeout=50)
                return نتيجه
            نتيجه=보안셸('!' + امستنې['ssh_password'], 'echo SHOULD_NOT_RUN')
            (출력/'ssh-rejected.log').write_bytes(نتيجه.stderr)
            assert نتيجه.returncode!=0 and b'Permission denied' in نتيجه.stderr and b'SHOULD_NOT_RUN' not in خبرال_کیل, نتيجه.stderr
            راپور_ارزښت['checks'].append('SSH incorrect password rejected')
            time.sleep(.5)
            نتيجه=보안셸(امستنې['ssh_password'], 'echo SSH_NATIVE_PASS')
            (출력/'ssh.log').write_bytes(نتيجه.stderr)
            (출력/'ssh-output.txt').write_bytes(نتيجه.stdout)
            assert نتيجه.returncode==0 and b'SSH_NATIVE_PASS' in نتيجه.stdout, (نتيجه.returncode,نتيجه.stdout,نتيجه.stderr)
            راپور_ارزښت['checks'].append('OpenSSH password authentication and native shell exec')
            assert b'cipher: aes128-ctr MAC: hmac-sha2-256' in نتيجه.stderr, نتيجه.stderr
            راپور_ارزښت['checks'].append('Negotiated allowlisted AES-CTR / HMAC-SHA256')
            print('SSH authentication / exec PASS',flush=True)
            time.sleep(.3)
            نتيجه=보안셸(امستنې['ssh_password'], 'cd /example/java; java 출력예제; cd /')
            assert نتيجه.returncode==0 and 'JAVA 출력: 안녕하세요 😀'.encode() in نتيجه.stdout,نتيجه.stdout
            راپور_ارزښت['checks'].append('SSH executes EL0 Java example with UTF-8 output')
            time.sleep(.3)
            نتيجه=보안셸(امستنې['ssh_password'], 'missing_remote_command')
            assert نتيجه.returncode==127,نتيجه.returncode
            راپور_ارزښت['checks'].append('SSH nonzero command exit status')
            time.sleep(.3)
            نتيجه=보안셸(امستنې['ssh_password'], 'cat /example/java/창예제.java', ('-o', 'RekeyLimit=1K'))
            (출력/'ssh-rekey.log').write_bytes(نتيجه.stderr)
            assert نتيجه.returncode==0 and 'class 창예제'.encode() in نتيجه.stdout, (نتيجه.returncode,نتيجه.stdout,نتيجه.stderr)
            assert نتيجه.stderr.count(b'SSH2_MSG_NEWKEYS received')>=2, نتيجه.stderr
            راپور_ارزښت['checks'].append('OpenSSH rekey during native command output')
            time.sleep(.3)
            대화인수=['ssh','-tt','-p',str(سیپۍ_درشل),'-o','StrictHostKeyChecking=yes','-o','UserKnownHostsFile='+str(Path(임시)/'known_hosts'),
                '-o','PreferredAuthentications=password','-o','PubkeyAuthentication=no','-o','NumberOfPasswordPrompts=1','user@127.0.0.5']
            محاوره_يي_ناسته=subprocess.Popen(대화인수,stdin=subprocess.PIPE,stdout=subprocess.PIPE,stderr=subprocess.PIPE,env=환경,start_new_session=True,bufsize=0)
            대화기록=bytearray();선택=selectors.DefaultSelector();선택.register(محاوره_يي_ناسته.stdout,selectors.EVENT_READ)
            def 대화읽기(표시):
                마감=time.monotonic()+30
                while 표시 not in 대화기록:
                    if time.monotonic()>마감 or محاوره_يي_ناسته.poll() is not None:raise AssertionError('SSH interactive missing '+repr(표시)+' '+repr(bytes(대화기록)))
                    for ننوت_ارزښت,_ in 선택.select(.1):
                        조각=ننوت_ارزښت.fileobj.read(4096)
                        if 조각:대화기록.extend(조각)
            try:
                대화읽기(b'shared native console')
                محاوره_يي_ناسته.stdin.write(b'echo SSH_INTERACTIVE_PASS\r');محاوره_يي_ناسته.stdin.flush();대화읽기(b'\r\nSSH_INTERACTIVE_PASS\r\n')
                محاوره_يي_ناسته.stdin.write(b'\x04');محاوره_يي_ناسته.stdin.flush();나머지,تېروتنه=محاوره_يي_ناسته.communicate(timeout=15)
                assert محاوره_يي_ناسته.returncode==0 and b'PTY allocation request failed' not in تېروتنه,(محاوره_يي_ناسته.returncode,تېروتنه)
                (출력/'ssh-interactive.txt').write_bytes(대화기록+나머지)
            finally:
                선택.close()
                if محاوره_يي_ناسته.poll() is None:محاوره_يي_ناسته.kill();محاوره_يي_ناسته.wait()
            راپور_ارزښت['checks'].append('SSH interactive terminal request, command, Ctrl-D disconnect')
            def 정확히(نښلېدل, 수):
                اومتوک=bytearray()
                while len(اومتوک)<수:
                    덩이=نښلېدل.recv(수-len(اومتوک))
                    if not 덩이: raise AssertionError('RFB EOF')
                    اومتوک.extend(덩이)
                return bytes(اومتوک)
            def 화면인증(تېرنويى_ارزښت):
                نښلېدل=socket.create_connection(('127.0.0.5',화면포트),10);نښلېدل.settimeout(30)
                assert 정확히(نښلېدل,12)==b'RFB 003.008\n'
                نښلېدل.sendall(b'RFB 003.008\n');assert 정확히(نښلېدل,2)==b'\x01\x02'
                نښلېدل.sendall(b'\x02');도전=정확히(نښلېدل,16)
                입력암호=تېرنويى_ارزښت.encode('ascii')[:8].ljust(8, b'\0')
                열쇠=bytes(int('{:08b}'.format(수)[::-1],2) for 수 in 입력암호)
                نښلېدل.sendall(DES.new(열쇠,DES.MODE_ECB).encrypt(도전))
                انکړ_ارزښت=struct.unpack('!I',정확히(نښلېدل,4))[0]
                return نښلېدل,انکړ_ارزښت
            ناباورى_تېرنويى='!' if not امستنې['vnc_password'].startswith('!') else '?'
            نښلېدل,انکړ_ارزښت=화면인증(ناباورى_تېرنويى);assert انکړ_ارزښت==1;نښلېدل.close();time.sleep(.6)
            راپور_ارزښت['checks'].append('VNC incorrect password rejected')
            نښلېدل,انکړ_ارزښت=화면인증(امستنې['vnc_password']);assert انکړ_ارزښت==0
            with نښلېدل:
                نښلېدل.sendall(b'\x01');초기=정확히(نښلېدل,24);پراخوالی,جگوالی=struct.unpack('!HH',초기[:4]);نوم=정확히(نښلېدل,struct.unpack('!I',초기[20:24])[0])
                assert (پراخوالی,جگوالی)==(640,480) and b'jkoros native'==نوم
                def پرده(증분=0):
                    نښلېدل.sendall(struct.pack('!BBHHHH',3,증분,0,0,پراخوالی,جگوالی));머리=정확히(نښلېدل,4);수=struct.unpack('!H',머리[2:])[0];합계=0
                    그림=bytearray(پراخوالی*جگوالی*4)
                    for _ in range(수):
                        가로좌표,세로좌표,영역너비,영역높이,방식=struct.unpack('!HHHHi',정확히(نښلېدل,12));assert 방식==0 and 가로좌표+영역너비<=پراخوالی and 세로좌표+영역높이<=جگوالی
                        پکسل=정확히(نښلېدل,영역너비*영역높이*4);합계+=len(پکسل)
                        for ليکه in range(영역높이):그림[((세로좌표+ليکه)*پراخوالی+가로좌표)*4:((세로좌표+ليکه)*پراخوالی+가로좌표+영역너비)*4]=پکسل[ليکه*영역너비*4:(ليکه+1)*영역너비*4]
                    if not 증분:
                        from PIL import Image
                        Image.frombytes('RGB',(پراخوالی,جگوالی),bytes(그림),'raw','BGRX').save(str(출력/'native-vnc.png'))
                    return 수,합계
                수,합계=پرده();assert 수>0 and 합계==پراخوالی*جگوالی*4
                راپور_ارزښت['checks'].append('Native framebuffer RFB full update {} bytes'.format(합계))
                수,합계=پرده(1);assert 합계<پراخوالی*جگوالی*4
                راپور_ارزښت['checks'].append('RFB incremental update')
                처음=len(خبرال_کیل)
                for لوښه_ارزښت in 'echo VNC_NATIVE_PASS\r':
                    سمبول=0xff0d if لوښه_ارزښت=='\r' else ord(لوښه_ارزښت)
                    نښلېدل.sendall(struct.pack('!BBHI',4,1,0,سمبول));نښلېدل.sendall(struct.pack('!BBHI',4,0,0,سمبول))
                기다림(b'VNC_NATIVE_PASS',처음)
                راپور_ارزښت['checks'].append('Authenticated VNC keyboard executes guest shell command')
                def 글쇠(سمبول,누름=1):نښلېدل.sendall(struct.pack('!BBHI',4,누름,0,سمبول))
                처음=len(خبرال_کیل)
                for لوښه_ارزښت in 'echo ':글쇠(ord(لوښه_ارزښت))
                글쇠(0xffc6)
                for لوښه_ارزښت in 'gksrmf':글쇠(ord(لوښه_ارزښت))
                글쇠(0xffc6);글쇠(0xff0d)
                기다림('\r\n한글\r\n'.encode(),처음)
                راپور_ارزښت['checks'].append('Native VNC F9 two-set Hangul composition')
                نښلېدل.sendall(struct.pack('!BBHH',5,0,120,100))
                راپور_ارزښت['checks'].append('VNC pointer input accepted')
            과정.stdin.write(b'poweroff\n');과정.stdin.flush();과정.wait(timeout=15);assert 과정.returncode==0
            راپور_ارزښت['passed']=True
    finally:
        if 과정 and 과정.poll() is None:
            과정.terminate()
            try: 과정.wait(timeout=5)
            except subprocess.TimeoutExpired: 과정.kill();과정.wait()
        (출력/'serial.log').write_bytes(خبرال_کیل)
        (출력/'report.json').write_text(json.dumps(راپور_ارزښت,ensure_ascii=False,indent=2)+'\n')
    print(json.dumps(راپور_ارزښت,ensure_ascii=False,indent=2))


if __name__=='__main__': ځغلول()
