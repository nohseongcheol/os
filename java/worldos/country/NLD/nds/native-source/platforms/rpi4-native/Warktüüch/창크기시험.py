#!/usr/bin/env python3
"""실제 QEMU/VNC에서 Konsool 모서리 끌기·포인터·동적 글자 칸·Bewarken 내용 보존를 검사한다."""
import ftplib
import hashlib
import io
import json
import re
import selectors
import socket
import struct
import subprocess
import time
from PIL import Image
from 바탕화면 import 정확한값
from 실행 import 기준


def 창크기시험(Brede, Höögd, 결과경로):
    with socket.socket() as 임시:
        임시.bind(('127.0.0.1', 0)); 접속번호 = 임시.getsockname()[1]
    크기글 = '{}x{}'.format(Brede, Höögd)
    과정 = subprocess.Popen(['python3', str(기준/'Warktüüch/실행.py'), '--desktop', '--network', '--port', '0',
        '--ftp-port', str(접속번호), '--resolution', 크기글], stdout=subprocess.PIPE, stderr=subprocess.STDOUT, bufsize=0)
    선택기 = selectors.DefaultSelector(); 선택기.register(과정.stdout, selectors.EVENT_READ)
    기록 = bytearray(); 원격 = None; 전송 = None; 포인터숨김=[False]

    def 기다리기(표시, Starte=0):
        마감 = time.monotonic() + 60
        while 표시 not in 기록[Starte:]:
            if time.monotonic() > 마감 or 과정.poll() is not None or b'HALTED' in 기록 or b'PANIC:' in 기록:
                raise AssertionError(기록[Starte:].decode('utf-8', 'replace'))
            for 사건, _ in 선택기.select(.1):
                자료 = 사건.fileobj.read(65536)
                if 자료: 기록.extend(자료)
        return 기록[Starte:].decode('utf-8', 'replace')

    def 누르기(Teken, 눌림=True): 원격.sendall(struct.pack('>BBHI', 4, int(눌림), 0, Teken))

    def 글보내기(Text):
        Starte = len(기록)
        for 글자 in Text:
            Teken = 0xff0d if 글자 == '\n' else ord(글자) if ord(글자) < 256 else 0x1000000 | ord(글자)
            누르기(Teken); 누르기(Teken, False)
        return Starte

    def 셸(Text): return 기다리기(b'\r\n__RESIZE_DONE__\r\n', 글보내기(Text+'; echo __RESIZE_DONE__\n'))

    def 가리키기(가로, 세로, 눌림): 원격.sendall(struct.pack('>BBHH', 5, 눌림, 가로, 세로))

    def 클릭(가로, 세로): 가리키기(가로, 세로, 1); 가리키기(가로, 세로, 0)

    def 화상():
        # 비증분 요청의 모든 사각형을 합친다. 각 화소의 stride도 실제 너비를 쓴다.
        원격.sendall(struct.pack('>BBHHHH', 3, 0, 0, 0, Brede, Höögd))
        그림 = Image.new('RGB', (Brede, Höögd)); 면적 = 0
        while True:
            종류 = 정확한값(원격, 1)[0]
            if 종류 == 2: continue
            if 종류 == 3:
                Längd = struct.unpack('>I', 정확한값(원격, 7)[3:])[0]; 정확한값(원격, Längd); continue
            assert 종류 == 0, 종류
            개수 = struct.unpack('>H', 정확한값(원격, 3)[1:])[0]
            for _ in range(개수):
                가로, 세로, 폭, Längd, 부호 = struct.unpack('>HHHHi', 정확한값(원격, 12))
                if 부호 == -239:
                    assert 폭==0 and Längd==0, 'remote cursor must be hidden'
                    포인터숨김[0]=True
                    continue
                assert 부호 == 0 and 가로+폭 <= Brede and 세로+Längd <= Höögd
                그림.paste(Image.frombytes('RGB', (폭, Längd), 정확한값(원격, 폭*Längd*4), 'raw', 'BGRX'), (가로, 세로))
                면적 += 폭*Längd
            if 면적:
                assert 면적 == Brede*Höögd, 면적
                return 그림

    def 화소확인(좌표, Klöör):
        마감 = time.monotonic()+10
        while True:
            그림 = 화상()
            if 그림.getpixel(좌표) == Klöör: return 그림
            if time.monotonic() > 마감: raise AssertionError((좌표, 그림.getpixel(좌표), Klöör))

    def 올리기(Naam, 자료): 전송.storbinary('STOR '+Naam, io.BytesIO(자료))

    try:
        기다리기(b'TERMINAL READY')
        assert ('FRAMEBUFFER PASS '+크기글+' RGB32').encode() in 기록
        print('BOOT:', 크기글, flush=True)
        원격번호 = int(re.search(rb'DESKTOP VNC 127.0.0.1:(\d+)', 기록).group(1))
        원격 = socket.create_connection(('127.0.0.1', 원격번호), timeout=20)
        assert 정확한값(원격, 12) == b'RFB 003.008\n'; 원격.sendall(b'RFB 003.008\n')
        assert 1 in 정확한값(원격, 정확한값(원격, 1)[0]); 원격.sendall(b'\x01')
        assert 정확한값(원격, 4) == b'\0'*4; 원격.sendall(b'\x01')
        초기 = 정확한값(원격, 24); assert struct.unpack('>HH', 초기[:4]) == (Brede, Höögd)
        정확한값(원격, struct.unpack('>I', 초기[20:])[0])
        원격.sendall(b'\0\0\0\0'+struct.pack('>BBBBHHHBBB3x', 32, 24, 0, 1, 255, 255, 255, 16, 8, 0))
        원격.sendall(struct.pack('>BBHii', 2, 0, 2, 0, -239))
        화소확인((Brede-1, Höögd-1), (24, 32, 48))
        def 숨고르기(Sekunnen=.25):
            끝=time.monotonic()+Sekunnen
            while time.monotonic()<끝:
                for 사건,_ in 선택기.select(.02):
                    자료=사건.fileobj.read(65536)
                    if 자료:기록.extend(자료)
        Finster=[12,48,568,360]
        def 크기확인():
            열,행=(Finster[2]-24)//8,(Finster[3]-56)//16
            Text=셸('terminal size')
            assert 'TERMINAL SIZE {}x{}\r\n'.format(열,행) in Text,Text
            # 실제 Finster 테두리: 단지 Gröte 조회 값만 바뀐 것이 아닌지 확인한다.
            가리키기(Brede-1,10,0);숨고르기()
            화소확인((Finster[0],Finster[1]),(32,80,144))
            그림=화소확인((Finster[0]+Finster[2]-1,Finster[1]+Finster[3]-1),(39,49,64))
            return 그림
        def 모서리(Weg):
            return (Finster[0]+(3 if Weg in (1,3) else Finster[2]-4),Finster[1]+(3 if Weg<=2 else Finster[3]-4))
        def 크기끌기(Weg,차이,단추=1):
            가,세=모서리(Weg);가리키기(가,세,0);숨고르기()
            # 대각선 양방향 화살표의 흰 선과 반대 방향의 빈 점을 확인한다.
            흰점=(가-7 if Weg in (1,4) else 가+7,세-7)
            화소확인(흰점,(255,255,255))
            가리키기(가,세,단추)
            끝가=max(0,min(Brede-1,가+차이[0]));끝세=max(0,min(Höögd-1,세+차이[1]))
            가리키기(끝가,끝세,단추);가리키기(끝가,끝세,0);숨고르기()
            if 단추==1:
                왼,위,폭,Längd=Finster;오른,아래=왼+폭,위+Längd
                if Weg in (1,3):왼=max(0,min(오른-360,왼+끝가-가))
                else:오른=max(왼+360,min(Brede,오른+끝가-가))
                if Weg<=2:위=max(34,min(아래-216,위+끝세-세))
                else:아래=max(위+216,min(Höögd,아래+끝세-세))
                Finster[:]=[왼,위,오른-왼,아래-위]
        크기확인();assert 포인터숨김[0]
        크기끌기(4,(-100,-60),4);크기확인() # rechts 버튼은 크기를 바꾸지 않는다.
        for Weg,차이 in ((4,(-120,-80)),(1,(24,16)),(2,(40,16)),(3,(24,32))):
            크기끌기(Weg,차이);크기확인()
        # 입력 중인 긴 한글 명령은 줄바꿈/가로 스크롤과 무관하게 그대로 실행된다.
        긴글='크기가 바뀌어도 입력한 한글 명령이 그대로 남습니다 '*3
        글보내기("echo '"+긴글+"'");숨고르기()
        크기끌기(4,(-1000,-1000));assert Finster[2:]==[360,216]
        크기끌기(4,(Brede,Höögd))
        Starte=글보내기('\n');기다리기(('\r\n'+긴글+'\r\n').encode(),Starte);크기확인()
        # vi가 Bewarken 중에 Billschirm 크기를 다시 읽고, 저장하지 않은 한글도 유지한다.
        셸('ftpd start')
        전송=ftplib.FTP();전송.encoding='utf-8';전송.connect('127.0.0.1',접속번호,timeout=20);전송.login()
        기다리기(b'NORMAL',글보내기('vi /크기자료.txt\n'))
        기다리기(b'INSERT',글보내기('i미저장 한글 자료\n'));숨고르기()
        크기끌기(4,(-Brede,-Höögd))
        # ANSI 행 이동에 새 행 수가 나타나는지, 한 글자도 입력하지 않고 확인한다.
        assert ('\x1b[{};1H'.format((Finster[3]-56)//16)).encode() in 기록[-4096:]
        글보내기('작은 창에서도 이어 Schrieven\n');숨고르기()
        크기끌기(4,(Brede,Höögd))
        글보내기('큰 창에서도 이어 Schrieven\n');숨고르기()
        누르기(0xff1b);누르기(0xff1b,False);숨고르기()
        기다리기(b'jkoros-native> ',글보내기(':wq\n'))
        내용=bytearray();전송.retrbinary('RETR 크기자료.txt',내용.extend)
        assert 내용=='미저장 한글 자료\n작은 창에서도 이어 Schrieven\n큰 창에서도 이어 Schrieven\n'.encode(),내용
        크기확인().save(str(결과경로/(크기글+'-large.png')))
        # 두 번째 창은 기본 Gröte, 다시 첫 창을 고르면 앞에서 바꾼 크기가 유지된다.
        Starte=len(기록);클릭(70,16);기다리기(b'TERMINAL FOCUS 2',Starte)
        assert 'TERMINAL SIZE 68x19' in 셸('terminal size')
        Starte=len(기록);클릭(180,16);기다리기(b'TERMINAL FOCUS 1',Starte);크기확인()
        크기끌기(4,(-Brede,-Höögd));크기확인().save(str(결과경로/(크기글+'-small.png')))
        # Gröte 변경 뒤 X 닫기도 새로운 rechts 가장자리를 사용한다.
        Starte=len(기록);클릭(Finster[0]+Finster[2]-20,Finster[1]+15);기다리기(b'TERMINAL FOCUS 2',Starte)
        assert 'RESIZE CLOSED' in 셸('echo RESIZE CLOSED')
        print('PASS:',크기글,'four corners, left drag, cursor, limits, live shell/vi, independent windows',flush=True)
    finally:
        if 전송:전송.close()
        if 원격:원격.close()
        if 과정.poll() is None:
            과정.terminate()
            try:과정.wait(timeout=8)
            except subprocess.TimeoutExpired:과정.kill();과정.wait()
        선택기.close();과정.stdout.close();(결과경로/(크기글+'.log')).write_bytes(기록)


def Starte():
    결과경로=기준/'build/verification/resize';결과경로.mkdir(parents=True,exist_ok=True)
    기록={'passed':False,'kernel_sha256':hashlib.sha256((기준/'build/kernel8.img').read_bytes()).hexdigest(),'resolutions':[]}
    try:
        for Brede,Höögd in ((640,480),(1920,1080)):
            창크기시험(Brede,Höögd,결과경로);기록['resolutions'].append([Brede,Höögd])
        기록.update(passed=True,checks=['native diagonal cursor pixels and hidden RFB cursor','all four corners use left drag; right drag ignored',
            'minimum/maximum geometry and current text rows/columns','long Korean shell input and unsaved vi text preserved',
            'vi redraws during idle resize','per-window geometry and resized X close'])
    finally:(결과경로/'report.json').write_text(json.dumps(기록,ensure_ascii=False,indent=2)+'\n')

if __name__=='__main__':Starte()
