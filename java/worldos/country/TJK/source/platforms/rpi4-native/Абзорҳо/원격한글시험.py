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
from иҷро_кардан_фармон import 기준


def порча():
    결과자료=기준/'build/verification/remmina';결과자료.mkdir(parents=True,exist_ok=True)
    санҷиши_эътибор_гузориш={'passed':False,'linux_loaded':False,'kernel_sha256':hashlib.sha256((기준/'build/kernel8.img').read_bytes()).hexdigest()}
    with tempfile.TemporaryDirectory(prefix='jkoros-remmina-') as 작업경로:
        작업경로=Path(작업경로);실행과정들=[];интихобкунанда=selectors.DefaultSelector();직렬입출력=bytearray()
        기록들=[]
        try:
            виртуалӣ_дисплей=shutil.which('Xvfb')
            if виртуалӣ_дисплей: сервер_қимат=[виртуалӣ_дисплей]
            else:
                뿌리파일계층=기준.parent/'rpi4/build/rootfs'
                сервер_қимат=['qemu-aarch64','-L',str(뿌리파일계층),str(뿌리파일계층/'usr/bin/Xvfb')]
            def порча(аргумент_қатор,Муҳит=None,**이름붙인인수):
                сабт_кардан_сабт=(결과자료/('process-%d.log'%len(기록들))).open('wb');기록들.append(сабт_кардан_сабт)
                자료위치=subprocess.Popen(аргумент_қатор,env=Муҳит,stdout=сабт_кардан_сабт,stderr=subprocess.STDOUT,**이름붙인인수)
                실행과정들.append(자료위치);return 자료위치
            Муҳит=dict(os.environ)
            for Ном in ('DISPLAY','WAYLAND_DISPLAY','DBUS_SESSION_BUS_ADDRESS','XAUTHORITY'):Муҳит.pop(Ном,None)
            Муҳит.update(GTK_IM_MODULE='gtk-im-context-simple',NO_AT_BRIDGE='1',
                XDG_CONFIG_HOME=str(작업경로/'config'),XDG_DATA_HOME=str(작업경로/'data'),XDG_CACHE_HOME=str(작업경로/'cache'))
            수치=next(개수 for 개수 in range(80,200) if not Path('/tmp/.X11-unix/X'+str(개수)).exists() and not Path('/tmp/.X%d-lock'%개수).exists())
            Муҳит['DISPLAY']=':'+str(수치)
            дисплей=порча(сервер_қимат+[Муҳит['DISPLAY'],'-screen','0','1024x768x24','-nolisten','tcp','-ac','-noreset','-extension','GLX'],Муҳит=Муҳит)
            마감시각=time.monotonic()+30
            while True:
                assert дисплей.poll() is None and time.monotonic()<마감시각,'Xvfb failed; see process-0.log'
                준비완료=subprocess.run(['xdotool','getdisplaygeometry'],env=Муҳит,stdout=subprocess.DEVNULL,stderr=subprocess.DEVNULL)
                if 준비완료.returncode==0:break
                time.sleep(.1)
            меҳмон=subprocess.Popen(['python3',str(기준/'Абзорҳо/иҷро_кардан_фармон.py'),'--desktop','--port','0'],
                stdin=subprocess.DEVNULL,stdout=subprocess.PIPE,stderr=subprocess.STDOUT,bufsize=0)
            실행과정들.append(меҳмон);интихобкунанда.register(меҳмон.stdout,selectors.EVENT_READ)
            def 기다리기(확인표시,Интиқолшавӣ_қимат=0):
                마감시각=time.monotonic()+45
                while 확인표시 not in 직렬입출력[Интиқолшавӣ_қимат:]:
                    assert меҳмон.poll() is None and time.monotonic()<마감시각,직렬입출력[Интиқолшавӣ_қимат:].decode('utf-8','replace')
                    for 누름값,_ in интихобкунанда.select(.1):
                        иттилоот=누름값.fileobj.read(65536)
                        if иттилоот:직렬입출력.extend(иттилоот)
            기다리기(b'TERMINAL READY');기다리기(b'jkoros-native> ',직렬입출력.rfind(b'TERMINAL READY'))
            접속번호=int(re.search(rb'DESKTOP VNC 127.0.0.1:(\d+)',직렬입출력).group(1))
            Профил=작업경로/'test.remmina'
            Профил.write_text('[remmina]\nname=JKOROS_KOREAN_TEST\nprotocol=VNC\nserver=127.0.0.1:%d\nviewmode=1\nquality=9\ncolordepth=32\nscale=0\nviewonly=0\n'%접속번호)
            порча(['dbus-run-session','--','remmina','-c',str(Профил)],Муҳит=Муҳит,start_new_session=True)
            def 가상입력도구(*аргумент_қатор):return subprocess.check_output(['xdotool']+list(аргумент_қатор),env=Муҳит,stderr=subprocess.STDOUT)
            마감시각=time.monotonic()+60;равзана=None
            while time.monotonic()<마감시각:
                찾은결과=subprocess.run(['xdotool','search','--onlyvisible','--name','JKOROS_KOREAN_TEST'],env=Муҳит,stdout=subprocess.PIPE,stderr=subprocess.DEVNULL)
                if 찾은결과.returncode==0:
                    номзад=찾은결과.stdout.splitlines()[-1].decode()
                    time.sleep(.5)
                    Мураттаб=subprocess.run(['xdotool','windowfocus','--sync',номзад],env=Муҳит,stdout=subprocess.PIPE,stderr=subprocess.STDOUT)
                    if Мураттаб.returncode==0:равзана=номзад;break
                time.sleep(.1)
            assert равзана,'Remmina window not found'
            # Click the VNC surface, away from its toolbar and title bar.
            가상입력도구('mousemove','--window',равзана,'280','240','click','1')
            time.sleep(1)
            def 글자입력(Матн):가상입력도구('type','--clearmodifiers','--delay','50',Матн)
            def 누름값(*누름열):가상입력도구('key','--clearmodifiers',*누름열)
            Интиқолшавӣ_қимат=len(직렬입출력);글자입력('echo ');누름값('F9');글자입력('dkssudgktpdy gksrmf');누름값('F9','Return')
            기다리기('\r\n안녕하세요 한글\r\njkoros-native> '.encode(),Интиқолшавӣ_қимат)
            Интиқолшавӣ_қимат=len(직렬입출력);글자입력('echo ');누름값('shift+space');글자입력('rhk rkqtk');누름값('shift+space','Return')
            기다리기('\r\n과 갑사\r\njkoros-native> '.encode(),Интиқолшавӣ_қимат)
            Интиқолшавӣ_қимат=len(직렬입출력);글자입력('help ko');누름값('Return')
            기다리기('한/영 калид_қимат, Shift+Space 또는 F9'.encode(),Интиқолшавӣ_қимат);기다리기(b'jkoros-native> ',Интиқолшавӣ_қимат)
            Интиқолшавӣ_қимат=len(직렬입출력);글자입력('echo ');누름값('F9');글자입력('gksrmf dlfr')
            기다리기('읽'.encode(),Интиқолшавӣ_қимат)
            subprocess.check_call(['import','-display',Муҳит['DISPLAY'],'-window',равзана,str(결과자료/'remmina-korean.png')])
            누름값('F9','Return')
            기다리기(b'jkoros-native> ',Интиқолшавӣ_қимат)
            # воқеӣ_иттилоот Remmina의 экран 여백을 찾아 게스트 모서리를 왼쪽으로 끈다.
            from PIL import Image
            нақша_қимат=Image.open(str(결과자료/'remmina-korean.png')).convert('RGB')
            навори_унвон=None
            for 세로 in range(нақша_қимат.height):
                가로들=[가로 for 가로 in range(нақша_қимат.width) if нақша_қимат.getpixel((가로,세로))==(32,80,144)]
                if len(가로들)>=500:навори_унвон=(min(가로들),세로);break
            assert навори_унвон,'native terminal title bar not found'
            가로,세로=навори_унвон[0]+564,навори_унвон[1]+356
            가상입력도구('mousemove','--window',равзана,str(가로),str(세로))
            def 화상기다리기(Ном,점들):
                마감=time.monotonic()+15
                while True:
                    subprocess.check_call(['import','-display',Муҳит['DISPLAY'],'-window',равзана,str(결과자료/Ном)])
                    нақши_нуқтаӣ_расм=Image.open(str(결과자료/Ном)).convert('RGB')
                    if all(нақши_нуқтаӣ_расм.getpixel(макон)==빛 for макон,빛 in 점들):return
                    assert time.monotonic()<마감,'Remmina framebuffer did not settle: '+Ном
                    time.sleep(.1)
            화상기다리기('remmina-resize-cursor.png',[
                ((가로-7,세로-7),(255,255,255)),((가로+7,세로+7),(255,255,255))])
            가상입력도구('mousedown','1','mousemove','--window',равзана,str(가로-120),str(세로-80),'mouseup','1')
            time.sleep(.4)
            Интиқолшавӣ_қимат=len(직렬입출력);글자입력('terminal size');누름값('Return')
            기다리기(b'TERMINAL SIZE 53x14\r\n',Интиқолшавӣ_қимат)
            가상입력도구('mousemove','--window',равзана,'500','45')
            화상기다리기('remmina-resized.png',[
                ((навори_унвон[0]+447,навори_унвон[1]+279),(39,49,64)),((가로,세로),(24,32,48))])
            if shutil.which('dpkg-query'):
                Нусха=subprocess.check_output(['dpkg-query','-W','-f','${Version}','remmina']).decode().strip()
            else:
                Нусха=subprocess.check_output(['remmina','--version'],env=Муҳит,stderr=subprocess.STDOUT).decode('utf-8','replace')
            санҷиши_эътибор_гузориш.update(passed=True,display=Муҳит['DISPLAY'],remmina_version=Нусха,
                checks=['actual Remmina VNC client, isolated X display and D-Bus',
                        'English ASCII keys -> F9 -> Korean composition -> English',
                        'Shift+Space toggles with compound vowels/final splitting',
                        'guest help ko advertises implemented shortcuts','KO title and Korean guest text screenshot',
                        'actual Remmina left-button corner resize changes grid to 53x14'])
            print('PASS: actual Remmina F9/Shift+Space Korean input and help',flush=True)
        finally:
            if not санҷиши_эътибор_гузориш['passed'] and 'Муҳит' in locals() and Муҳит.get('DISPLAY','').startswith(':'):
                try:
                    subprocess.run(['import','-display',Муҳит['DISPLAY'],'-window','root',str(결과자료/'failure.png')],stdout=subprocess.DEVNULL,stderr=subprocess.DEVNULL,timeout=10)
                except (OSError,subprocess.TimeoutExpired):pass
            for 자료위치 in reversed(실행과정들):
                if 자료위치.poll() is None:
                    if 자료위치.args[0]=='dbus-run-session':
                        import signal
                        os.killpg(자료위치.pid,signal.SIGTERM)
                    else:자료위치.terminate()
                    try:자료위치.wait(timeout=5)
                    except subprocess.TimeoutExpired:자료위치.kill();자료위치.wait()
            интихобкунанда.close()
            for файл_ворида in 기록들:файл_ворида.close()
            (결과자료/'serial.log').write_bytes(직렬입출력)
            (결과자료/'report.json').write_text(json.dumps(санҷиши_эътибор_гузориш,ensure_ascii=False,indent=2)+'\n')


if __name__=='__main__':порча()
