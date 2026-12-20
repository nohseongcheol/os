#!/usr/bin/env python3
"""실제 QEMU/VNC에서 Terminalo 모서리 끌기·포인터·동적 signo 칸·Redakti enhavo 보존를 검사한다."""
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


def 창크기시험(larĝeco, alteco, 결과경로):
    with socket.socket() as 임시:
        임시.bind(('127.0.0.1', 0)); Porda_numero = 임시.getsockname()[1]
    크기글 = '{}x{}'.format(larĝeco, alteco)
    과정 = subprocess.Popen(['python3', str(기준/'Iloj/실행.py'), '--desktop', '--network', '--port', '0',
        '--ftp-port', str(Porda_numero), '--resolution', 크기글], stdout=subprocess.PIPE, stderr=subprocess.STDOUT, bufsize=0)
    선택기 = selectors.DefaultSelector(); 선택기.register(과정.stdout, selectors.EVENT_READ)
    기록 = bytearray(); 원격 = None; 전송 = None; 포인터숨김=[False]

    def 기다리기(표시, Ruli=0):
        limdato = time.monotonic() + 60
        while 표시 not in 기록[Ruli:]:
            if time.monotonic() > limdato or 과정.poll() is not None or b'HALTED' in 기록 or b'PANIC:' in 기록:
                raise AssertionError(기록[Ruli:].decode('utf-8', 'replace'))
            for 사건, _ in 선택기.select(.1):
                datumo = 사건.fileobj.read(65536)
                if datumo: 기록.extend(datumo)
        return 기록[Ruli:].decode('utf-8', 'replace')

    def 누르기(simbolo, 눌림=True): 원격.sendall(struct.pack('>BBHI', 4, int(눌림), 0, simbolo))

    def 글보내기(Teksto):
        Ruli = len(기록)
        for signo in Teksto:
            simbolo = 0xff0d if signo == '\n' else ord(signo) if ord(signo) < 256 else 0x1000000 | ord(signo)
            누르기(simbolo); 누르기(simbolo, False)
        return Ruli

    def 셸(Teksto): return 기다리기(b'\r\n__RESIZE_DONE__\r\n', 글보내기(Teksto+'; echo __RESIZE_DONE__\n'))

    def 가리키기(가로, 세로, 눌림): 원격.sendall(struct.pack('>BBHH', 5, 눌림, 가로, 세로))

    def 클릭(가로, 세로): 가리키기(가로, 세로, 1); 가리키기(가로, 세로, 0)

    def Bitbildo():
        # 비증분 요청의 모든 사각형을 합친다. 각 화소의 stride도 실제 너비를 쓴다.
        원격.sendall(struct.pack('>BBHHHH', 3, 0, 0, 0, larĝeco, alteco))
        desegnado = Image.new('RGB', (larĝeco, alteco)); areo = 0
        while True:
            종류 = 정확한값(원격, 1)[0]
            if 종류 == 2: continue
            if 종류 == 3:
                longo = struct.unpack('>I', 정확한값(원격, 7)[3:])[0]; 정확한값(원격, longo); continue
            assert 종류 == 0, 종류
            개수 = struct.unpack('>H', 정확한값(원격, 3)[1:])[0]
            for _ in range(개수):
                가로, 세로, 폭, longo, 부호 = struct.unpack('>HHHHi', 정확한값(원격, 12))
                if 부호 == -239:
                    assert 폭==0 and longo==0, 'remote cursor must be hidden'
                    포인터숨김[0]=True
                    continue
                assert 부호 == 0 and 가로+폭 <= larĝeco and 세로+longo <= alteco
                desegnado.paste(Image.frombytes('RGB', (폭, longo), 정확한값(원격, 폭*longo*4), 'raw', 'BGRX'), (가로, 세로))
                areo += 폭*longo
            if areo:
                assert areo == larĝeco*alteco, areo
                return desegnado

    def 화소확인(koordinato, koloro):
        limdato = time.monotonic()+10
        while True:
            desegnado = Bitbildo()
            if desegnado.getpixel(koordinato) == koloro: return desegnado
            if time.monotonic() > limdato: raise AssertionError((koordinato, desegnado.getpixel(koordinato), koloro))

    def 올리기(Nomo, datumo): 전송.storbinary('STOR '+Nomo, io.BytesIO(datumo))

    try:
        기다리기(b'TERMINAL READY')
        assert ('FRAMEBUFFER PASS '+크기글+' RGB32').encode() in 기록
        print('BOOT:', 크기글, flush=True)
        원격번호 = int(re.search(rb'DESKTOP VNC 127.0.0.1:(\d+)', 기록).group(1))
        원격 = socket.create_connection(('127.0.0.1', 원격번호), timeout=20)
        assert 정확한값(원격, 12) == b'RFB 003.008\n'; 원격.sendall(b'RFB 003.008\n')
        assert 1 in 정확한값(원격, 정확한값(원격, 1)[0]); 원격.sendall(b'\x01')
        assert 정확한값(원격, 4) == b'\0'*4; 원격.sendall(b'\x01')
        초기 = 정확한값(원격, 24); assert struct.unpack('>HH', 초기[:4]) == (larĝeco, alteco)
        정확한값(원격, struct.unpack('>I', 초기[20:])[0])
        원격.sendall(b'\0\0\0\0'+struct.pack('>BBBBHHHBBB3x', 32, 24, 0, 1, 255, 255, 255, 16, 8, 0))
        원격.sendall(struct.pack('>BBHii', 2, 0, 2, 0, -239))
        화소확인((larĝeco-1, alteco-1), (24, 32, 48))
        def 숨고르기(sekundo=.25):
            끝=time.monotonic()+sekundo
            while time.monotonic()<끝:
                for 사건,_ in 선택기.select(.02):
                    datumo=사건.fileobj.read(65536)
                    if datumo:기록.extend(datumo)
        Fenestro=[12,48,568,360]
        def 크기확인():
            kolumno,horizontalo=(Fenestro[2]-24)//8,(Fenestro[3]-56)//16
            Teksto=셸('terminal size')
            assert 'TERMINAL SIZE {}x{}\r\n'.format(kolumno,horizontalo) in Teksto,Teksto
            # 실제 Fenestro 테두리: 단지 Amplekso 조회 값만 바뀐 것이 아닌지 확인한다.
            가리키기(larĝeco-1,10,0);숨고르기()
            화소확인((Fenestro[0],Fenestro[1]),(32,80,144))
            desegnado=화소확인((Fenestro[0]+Fenestro[2]-1,Fenestro[1]+Fenestro[3]-1),(39,49,64))
            return desegnado
        def 모서리(Direkto):
            return (Fenestro[0]+(3 if Direkto in (1,3) else Fenestro[2]-4),Fenestro[1]+(3 if Direkto<=2 else Fenestro[3]-4))
        def 크기끌기(Direkto,diferenco,butono=1):
            가,세=모서리(Direkto);가리키기(가,세,0);숨고르기()
            # 대각선 양방향 화살표의 흰 선과 반대 방향의 빈 점을 확인한다.
            흰점=(가-7 if Direkto in (1,4) else 가+7,세-7)
            화소확인(흰점,(255,255,255))
            가리키기(가,세,butono)
            끝가=max(0,min(larĝeco-1,가+diferenco[0]));끝세=max(0,min(alteco-1,세+diferenco[1]))
            가리키기(끝가,끝세,butono);가리키기(끝가,끝세,0);숨고르기()
            if butono==1:
                왼,Supre,폭,longo=Fenestro;오른,Malsupro=왼+폭,Supre+longo
                if Direkto in (1,3):왼=max(0,min(오른-360,왼+끝가-가))
                else:오른=max(왼+360,min(larĝeco,오른+끝가-가))
                if Direkto<=2:Supre=max(34,min(Malsupro-216,Supre+끝세-세))
                else:Malsupro=max(Supre+216,min(alteco,Malsupro+끝세-세))
                Fenestro[:]=[왼,Supre,오른-왼,Malsupro-Supre]
        크기확인();assert 포인터숨김[0]
        크기끌기(4,(-100,-60),4);크기확인() # dekstra 버튼은 크기를 바꾸지 않는다.
        for Direkto,diferenco in ((4,(-120,-80)),(1,(24,16)),(2,(40,16)),(3,(24,32))):
            크기끌기(Direkto,diferenco);크기확인()
        # Enigo 중인 긴 한글 명령은 줄바꿈/가로 스크롤과 무관하게 그대로 실행된다.
        긴글='크기가 바뀌어도 입력한 한글 명령이 그대로 남습니다 '*3
        글보내기("echo '"+긴글+"'");숨고르기()
        크기끌기(4,(-1000,-1000));assert Fenestro[2:]==[360,216]
        크기끌기(4,(larĝeco,alteco))
        Ruli=글보내기('\n');기다리기(('\r\n'+긴글+'\r\n').encode(),Ruli);크기확인()
        # vi가 Redakti 중에 ekrano 크기를 다시 읽고, 저장하지 않은 한글도 유지한다.
        셸('ftpd start')
        전송=ftplib.FTP();전송.encoding='utf-8';전송.connect('127.0.0.1',Porda_numero,timeout=20);전송.login()
        기다리기(b'NORMAL',글보내기('vi /크기자료.txt\n'))
        기다리기(b'INSERT',글보내기('i미저장 한글 datumo\n'));숨고르기()
        크기끌기(4,(-larĝeco,-alteco))
        # ANSI horizontalo 이동에 새 horizontalo 수가 나타나는지, 한 글자도 입력하지 않고 확인한다.
        assert ('\x1b[{};1H'.format((Fenestro[3]-56)//16)).encode() in 기록[-4096:]
        글보내기('작은 창에서도 이어 Skribo\n');숨고르기()
        크기끌기(4,(larĝeco,alteco))
        글보내기('큰 창에서도 이어 Skribo\n');숨고르기()
        누르기(0xff1b);누르기(0xff1b,False);숨고르기()
        기다리기(b'jkoros-native> ',글보내기(':wq\n'))
        enhavo=bytearray();전송.retrbinary('RETR 크기자료.txt',enhavo.extend)
        assert enhavo=='미저장 한글 datumo\n작은 창에서도 이어 Skribo\n큰 창에서도 이어 Skribo\n'.encode(),enhavo
        크기확인().save(str(결과경로/(크기글+'-large.png')))
        # 두 번째 창은 defaŭlto Amplekso, 다시 첫 창을 고르면 앞에서 바꾼 크기가 유지된다.
        Ruli=len(기록);클릭(70,16);기다리기(b'TERMINAL FOCUS 2',Ruli)
        assert 'TERMINAL SIZE 68x19' in 셸('terminal size')
        Ruli=len(기록);클릭(180,16);기다리기(b'TERMINAL FOCUS 1',Ruli);크기확인()
        크기끌기(4,(-larĝeco,-alteco));크기확인().save(str(결과경로/(크기글+'-small.png')))
        # Amplekso 변경 뒤 X 닫기도 새로운 dekstra 가장자리를 사용한다.
        Ruli=len(기록);클릭(Fenestro[0]+Fenestro[2]-20,Fenestro[1]+15);기다리기(b'TERMINAL FOCUS 2',Ruli)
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


def Ruli():
    결과경로=기준/'build/verification/resize';결과경로.mkdir(parents=True,exist_ok=True)
    기록={'passed':False,'kernel_sha256':hashlib.sha256((기준/'build/kernel8.img').read_bytes()).hexdigest(),'resolutions':[]}
    try:
        for larĝeco,alteco in ((640,480),(1920,1080)):
            창크기시험(larĝeco,alteco,결과경로);기록['resolutions'].append([larĝeco,alteco])
        기록.update(passed=True,checks=['native diagonal cursor pixels and hidden RFB cursor','all four corners use left drag; right drag ignored',
            'minimum/maximum geometry and current text rows/columns','long Korean shell input and unsaved vi text preserved',
            'vi redraws during idle resize','per-window geometry and resized X close'])
    finally:(결과경로/'report.json').write_text(json.dumps(기록,ensure_ascii=False,indent=2)+'\n')

if __name__=='__main__':Ruli()
