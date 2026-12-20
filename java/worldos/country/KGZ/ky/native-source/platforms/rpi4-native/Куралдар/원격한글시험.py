#!/usr/bin/env python3
"""Exercise the installed Remmina in an isolated X display and D-Bus session.

Needs Remmina's VNC plugin, xdotool, Xvfb (or the existing ARM64 Xvfb rootfs
and qemu-aarch64), dbus-run-session, and ImageMagick import. Never uses :0.
"""
import hashlib
import json
import os
from pathlib import Path
import re
import selectors
import shutil
import subprocess
import tempfile
import time
from аткаруу_буйрук import 기준


def Жүргүзүү():
    결과자료=기준/'build/verification/remmina';결과자료.mkdir(parents=True,exist_ok=True)
    ырастоо_отчет={'passed':False,'linux_loaded':False,'kernel_sha256':hashlib.sha256((기준/'build/kernel8.img').read_bytes()).hexdigest()}
    with tempfile.TemporaryDirectory(prefix='jkoros-remmina-') as 작업경로:
        작업경로=Path(작업경로);실행과정들=[];селектор=selectors.DefaultSelector();직렬입출력=bytearray()
        기록들=[]
        try:
            виртуалдык_дисплей=shutil.which('Xvfb')
            if виртуалдык_дисплей: сервер_маани=[виртуалдык_дисплей]
            else:
                뿌리파일계층=기준.parent/'rpi4/build/rootfs'
                сервер_маани=['qemu-aarch64','-L',str(뿌리파일계층),str(뿌리파일계층/'usr/bin/Xvfb')]
            def Жүргүзүү(аргумент_МАССИВ,환경=None,**이름붙인인수):
                жазуу_катар=(결과자료/('process-%d.log'%len(기록들))).open('wb');기록들.append(жазуу_катар)
                자료위치=subprocess.Popen(аргумент_МАССИВ,env=환경,stdout=жазуу_катар,stderr=subprocess.STDOUT,**이름붙인인수)
                실행과정들.append(자료위치);return 자료위치
            환경=dict(os.environ)
            for Аты in ('DISPLAY','WAYLAND_DISPLAY','DBUS_SESSION_BUS_ADDRESS','XAUTHORITY'):환경.pop(Аты,None)
            환경.update(GTK_IM_MODULE='gtk-im-context-simple',NO_AT_BRIDGE='1',
                XDG_CONFIG_HOME=str(작업경로/'config'),XDG_DATA_HOME=str(작업경로/'data'),XDG_CACHE_HOME=str(작업경로/'cache'))
            수치=next(개수 for 개수 in range(80,200) if not Path('/tmp/.X11-unix/X'+str(개수)).exists() and not Path('/tmp/.X%d-lock'%개수).exists())
            환경['DISPLAY']=':'+str(수치)
            дисплей=Жүргүзүү(сервер_маани+[환경['DISPLAY'],'-screen','0','1024x768x24','-nolisten','tcp','-ac','-noreset','-extension','GLX'],환경=환경)
            마감시각=time.monotonic()+30
            while True:
                assert дисплей.poll() is None and time.monotonic()<마감시각,'Xvfb failed; see process-0.log'
                준비완료=subprocess.run(['xdotool','getdisplaygeometry'],env=환경,stdout=subprocess.DEVNULL,stderr=subprocess.DEVNULL)
                if 준비완료.returncode==0:break
                time.sleep(.1)
            커널실행=subprocess.Popen(['python3',str(기준/'Куралдар/аткаруу_буйрук.py'),'--desktop','--port','0'],
                stdin=subprocess.DEVNULL,stdout=subprocess.PIPE,stderr=subprocess.STDOUT,bufsize=0)
            실행과정들.append(커널실행);селектор.register(커널실행.stdout,selectors.EVENT_READ)
            def 기다리기(확인표시,Жылбышуу_маани=0):
                마감시각=time.monotonic()+45
                while 확인표시 not in 직렬입출력[Жылбышуу_маани:]:
                    assert 커널실행.poll() is None and time.monotonic()<마감시각,직렬입출력[Жылбышуу_маани:].decode('utf-8','replace')
                    for 누름값,_ in селектор.select(.1):
                        берилмелер=누름값.fileobj.read(65536)
                        if берилмелер:직렬입출력.extend(берилмелер)
            기다리기(b'TERMINAL READY');기다리기(b'jkoros-native> ',직렬입출력.rfind(b'TERMINAL READY'))
            접속번호=int(re.search(rb'DESKTOP VNC 127.0.0.1:(\d+)',직렬입출력).group(1))
            Профиль=작업경로/'test.remmina'
            Профиль.write_text('[remmina]\nname=JKOROS_KOREAN_TEST\nprotocol=VNC\nserver=127.0.0.1:%d\nviewmode=1\nquality=9\ncolordepth=32\nscale=0\nviewonly=0\n'%접속번호)
            Жүргүзүү(['dbus-run-session','--','remmina','-c',str(Профиль)],환경=환경,start_new_session=True)
            def 가상입력도구(*аргумент_МАССИВ):return subprocess.check_output(['xdotool']+list(аргумент_МАССИВ),env=환경,stderr=subprocess.STDOUT)
            마감시각=time.monotonic()+60;терезе=None
            while time.monotonic()<마감시각:
                찾은결과=subprocess.run(['xdotool','search','--onlyvisible','--name','JKOROS_KOREAN_TEST'],env=환경,stdout=subprocess.PIPE,stderr=subprocess.DEVNULL)
                if 찾은결과.returncode==0:
                    후보=찾은결과.stdout.splitlines()[-1].decode()
                    time.sleep(.5)
                    Маанилүү=subprocess.run(['xdotool','windowfocus','--sync',후보],env=환경,stdout=subprocess.PIPE,stderr=subprocess.STDOUT)
                    if Маанилүү.returncode==0:терезе=후보;break
                time.sleep(.1)
            assert терезе,'Remmina window not found'
            # Click the VNC surface, away from its toolbar and title bar.
            가상입력도구('mousemove','--window',терезе,'280','240','click','1')
            time.sleep(1)
            def 글자입력(Текст):가상입력도구('type','--clearmodifiers','--delay','50',Текст)
            def 누름값(*누름열):가상입력도구('key','--clearmodifiers',*누름열)
            Жылбышуу_маани=len(직렬입출력);글자입력('echo ');누름값('F9');글자입력('dkssudgktpdy gksrmf');누름값('F9','Return')
            기다리기('\r\n안녕하세요 한글\r\njkoros-native> '.encode(),Жылбышуу_маани)
            Жылбышуу_маани=len(직렬입출력);글자입력('echo ');누름값('shift+space');글자입력('rhk rkqtk');누름값('shift+space','Return')
            기다리기('\r\n과 갑사\r\njkoros-native> '.encode(),Жылбышуу_маани)
            Жылбышуу_маани=len(직렬입출력);글자입력('help ko');누름값('Return')
            기다리기('한/영 ачкыч_маани, Shift+Space 또는 F9'.encode(),Жылбышуу_маани);기다리기(b'jkoros-native> ',Жылбышуу_маани)
            Жылбышуу_маани=len(직렬입출력);글자입력('echo ');누름값('F9');글자입력('gksrmf dlfr')
            기다리기('읽'.encode(),Жылбышуу_маани)
            subprocess.check_call(['import','-display',환경['DISPLAY'],'-window',терезе,str(결과자료/'remmina-korean.png')])
            누름값('F9','Return')
            기다리기(b'jkoros-native> ',Жылбышуу_маани)
            # актуалдуу_берилмелер Remmina의 экран 여백을 찾아 게스트 모서리를 왼쪽으로 끈다.
            from PIL import Image
            чийүү_маани=Image.open(str(결과자료/'remmina-korean.png')).convert('RGB')
            башжазуу_тилкеси=None
            for 세로 in range(чийүү_маани.height):
                가로들=[가로 for 가로 in range(чийүү_маани.width) if чийүү_маани.getpixel((가로,세로))==(32,80,144)]
                if len(가로들)>=500:башжазуу_тилкеси=(min(가로들),세로);break
            assert башжазуу_тилкеси,'native terminal title bar not found'
            가로,세로=башжазуу_тилкеси[0]+564,башжазуу_тилкеси[1]+356
            가상입력도구('mousemove','--window',терезе,str(가로),str(세로))
            def 화상기다리기(Аты,점들):
                마감=time.monotonic()+15
                while True:
                    subprocess.check_call(['import','-display',환경['DISPLAY'],'-window',терезе,str(결과자료/Аты)])
                    битмап_сүрөт=Image.open(str(결과자료/Аты)).convert('RGB')
                    if all(битмап_сүрөт.getpixel(Турган_жери)==빛 for Турган_жери,빛 in 점들):return
                    assert time.monotonic()<마감,'Remmina framebuffer did not settle: '+Аты
                    time.sleep(.1)
            화상기다리기('remmina-resize-cursor.png',[
                ((가로-7,세로-7),(255,255,255)),((가로+7,세로+7),(255,255,255))])
            가상입력도구('mousedown','1','mousemove','--window',терезе,str(가로-120),str(세로-80),'mouseup','1')
            time.sleep(.4)
            Жылбышуу_маани=len(직렬입출력);글자입력('terminal size');누름값('Return')
            기다리기(b'TERMINAL SIZE 53x14\r\n',Жылбышуу_маани)
            가상입력도구('mousemove','--window',терезе,'500','45')
            화상기다리기('remmina-resized.png',[
                ((башжазуу_тилкеси[0]+447,башжазуу_тилкеси[1]+279),(39,49,64)),((가로,세로),(24,32,48))])
            if shutil.which('dpkg-query'):
                Нуска=subprocess.check_output(['dpkg-query','-W','-f','${Version}','remmina']).decode().strip()
            else:
                Нуска=subprocess.check_output(['remmina','--version'],env=환경,stderr=subprocess.STDOUT).decode('utf-8','replace')
            ырастоо_отчет.update(passed=True,display=환경['DISPLAY'],remmina_version=Нуска,
                checks=['actual Remmina VNC client, isolated X display and D-Bus',
                        'English ASCII keys -> F9 -> Korean composition -> English',
                        'Shift+Space toggles with compound vowels/final splitting',
                        'guest help ko advertises implemented shortcuts','KO title and Korean guest text screenshot',
                        'actual Remmina left-button corner resize changes grid to 53x14'])
            print('PASS: actual Remmina F9/Shift+Space Korean input and help',flush=True)
        finally:
            if not ырастоо_отчет['passed'] and '환경' in locals() and 환경.get('DISPLAY','').startswith(':'):
                try:
                    subprocess.run(['import','-display',환경['DISPLAY'],'-window','root',str(결과자료/'failure.png')],stdout=subprocess.DEVNULL,stderr=subprocess.DEVNULL,timeout=10)
                except (OSError,subprocess.TimeoutExpired):pass
            for 자료위치 in reversed(실행과정들):
                if 자료위치.poll() is None:
                    if 자료위치.args[0]=='dbus-run-session':
                        import signal
                        os.killpg(자료위치.pid,signal.SIGTERM)
                    else:자료위치.terminate()
                    try:자료위치.wait(timeout=5)
                    except subprocess.TimeoutExpired:자료위치.kill();자료위치.wait()
            селектор.close()
            for файл_киргизме_жазуу in 기록들:файл_киргизме_жазуу.close()
            (결과자료/'serial.log').write_bytes(직렬입출력)
            (결과자료/'report.json').write_text(json.dumps(ырастоо_отчет,ensure_ascii=False,indent=2)+'\n')


if __name__=='__main__':Жүргүзүү()
