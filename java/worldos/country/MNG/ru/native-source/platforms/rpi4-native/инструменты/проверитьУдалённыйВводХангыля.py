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
from ВыполнитьСистемнуюКоманду import задача_корень


def запустить():
    KR_данные=задача_корень/'build/verification/remmina';KR_данные.mkdir(parents=True,exist_ok=True)
    проверка_Отчет={'passed':False,'linux_loaded':False,'kernel_sha256':hashlib.sha256((задача_корень/'build/kernel8.img').read_bytes()).hexdigest()}
    with tempfile.TemporaryDirectory(prefix='jkoros-remmina-') as рабочийПуть:
        рабочийПуть=Path(рабочийПуть);работающиеПроцессы=[];селектор=selectors.DefaultSelector();последовательныйВводВывод=bytearray()
        записиЖурнала=[]
        try:
            виртуальный_дисплей=shutil.which('Xvfb')
            if виртуальный_дисплей: сервер_ЗНАЧЕН=[виртуальный_дисплей]
            else:
                корневаяФайловаяСистема=задача_корень.parent/'rpi4/build/rootfs'
                сервер_ЗНАЧЕН=['qemu-aarch64','-L',str(корневаяФайловаяСистема),str(корневаяФайловаяСистема/'usr/bin/Xvfb')]
            def запустить(аргумент_МАССИВ,среда=None,**именованные_аргументы):
                LOG_ЗАПИСЬ=(KR_данные/('process-%d.log'%len(записиЖурнала))).open('wb');записиЖурнала.append(LOG_ЗАПИСЬ)
                данные_позиция=subprocess.Popen(аргумент_МАССИВ,env=среда,stdout=LOG_ЗАПИСЬ,stderr=subprocess.STDOUT,**именованные_аргументы)
                работающиеПроцессы.append(данные_позиция);return данные_позиция
            среда=dict(os.environ)
            for Название in ('DISPLAY','WAYLAND_DISPLAY','DBUS_SESSION_BUS_ADDRESS','XAUTHORITY'):среда.pop(Название,None)
            среда.update(GTK_IM_MODULE='gtk-im-context-simple',NO_AT_BRIDGE='1',
                XDG_CONFIG_HOME=str(рабочийПуть/'config'),XDG_DATA_HOME=str(рабочийПуть/'data'),XDG_CACHE_HOME=str(рабочийПуть/'cache'))
            числовоеЗначение=next(товар_СЧЁТ for товар_СЧЁТ in range(80,200) if not Path('/tmp/.X11-unix/X'+str(товар_СЧЁТ)).exists() and not Path('/tmp/.X%d-lock'%товар_СЧЁТ).exists())
            среда['DISPLAY']=':'+str(числовоеЗначение)
            дисплей=запустить(сервер_ЗНАЧЕН+[среда['DISPLAY'],'-screen','0','1024x768x24','-nolisten','tcp','-ac','-noreset','-extension','GLX'],среда=среда)
            крайний_срок_ВРЕМЯ=time.monotonic()+30
            while True:
                assert дисплей.poll() is None and time.monotonic()<крайний_срок_ВРЕМЯ,'Xvfb failed; see process-0.log'
                подготовкаЗавершена=subprocess.run(['xdotool','getdisplaygeometry'],env=среда,stdout=subprocess.DEVNULL,stderr=subprocess.DEVNULL)
                if подготовкаЗавершена.returncode==0:break
                time.sleep(.1)
            гость=subprocess.Popen(['python3',str(задача_корень/'инструменты/ВыполнитьСистемнуюКоманду.py'),'--desktop','--port','0'],
                stdin=subprocess.DEVNULL,stdout=subprocess.PIPE,stderr=subprocess.STDOUT,bufsize=0)
            работающиеПроцессы.append(гость);селектор.register(гость.stdout,selectors.EVENT_READ)
            def дождатьсяЗавершения(метка,СМЕЩ_ЗНАЧЕН=0):
                крайний_срок_ВРЕМЯ=time.monotonic()+45
                while метка not in последовательныйВводВывод[СМЕЩ_ЗНАЧЕН:]:
                    assert гость.poll() is None and time.monotonic()<крайний_срок_ВРЕМЯ,последовательныйВводВывод[СМЕЩ_ЗНАЧЕН:].decode('utf-8','replace')
                    for значениеНажатойКлавиши,_ in селектор.select(.1):
                        данные=значениеНажатойКлавиши.fileobj.read(65536)
                        if данные:последовательныйВводВывод.extend(данные)
            дождатьсяЗавершения(b'TERMINAL READY');дождатьсяЗавершения(b'jkoros-native> ',последовательныйВводВывод.rfind(b'TERMINAL READY'))
            номер_порта=int(re.search(rb'DESKTOP VNC 127.0.0.1:(\d+)',последовательныйВводВывод).group(1))
            Profile=рабочийПуть/'test.remmina'
            Profile.write_text('[remmina]\nname=JKOROS_KOREAN_TEST\nprotocol=VNC\nserver=127.0.0.1:%d\nviewmode=1\nquality=9\ncolordepth=32\nscale=0\nviewonly=0\n'%номер_порта)
            запустить(['dbus-run-session','--','remmina','-c',str(Profile)],среда=среда,start_new_session=True)
            def виртуальный_входные_данные_средство(*аргумент_МАССИВ):return subprocess.check_output(['xdotool']+list(аргумент_МАССИВ),env=среда,stderr=subprocess.STDOUT)
            крайний_срок_ВРЕМЯ=time.monotonic()+60;Окно=None
            while time.monotonic()<крайний_срок_ВРЕМЯ:
                ПОИСК_KR=subprocess.run(['xdotool','search','--onlyvisible','--name','JKOROS_KOREAN_TEST'],env=среда,stdout=subprocess.PIPE,stderr=subprocess.DEVNULL)
                if ПОИСК_KR.returncode==0:
                    соискатель=ПОИСК_KR.stdout.splitlines()[-1].decode()
                    time.sleep(.5)
                    Важное=subprocess.run(['xdotool','windowfocus','--sync',соискатель],env=среда,stdout=subprocess.PIPE,stderr=subprocess.STDOUT)
                    if Важное.returncode==0:Окно=соискатель;break
                time.sleep(.1)
            assert Окно,'Remmina window not found'
            # Click the VNC surface, away from its toolbar and title bar.
            виртуальный_входные_данные_средство('mousemove','--window',Окно,'280','240','click','1')
            time.sleep(1)
            def введённыйСимвол(текст):виртуальный_входные_данные_средство('type','--clearmodifiers','--delay','50',текст)
            def значениеНажатойКлавиши(*нажатыеКлавиши):виртуальный_входные_данные_средство('key','--clearmodifiers',*нажатыеКлавиши)
            СМЕЩ_ЗНАЧЕН=len(последовательныйВводВывод);введённыйСимвол('echo ');значениеНажатойКлавиши('F9');введённыйСимвол('dkssudgktpdy gksrmf');значениеНажатойКлавиши('F9','Return')
            дождатьсяЗавершения('\r\n안녕하세요 한글\r\njkoros-native> '.encode(),СМЕЩ_ЗНАЧЕН)
            СМЕЩ_ЗНАЧЕН=len(последовательныйВводВывод);введённыйСимвол('echo ');значениеНажатойКлавиши('shift+space');введённыйСимвол('rhk rkqtk');значениеНажатойКлавиши('shift+space','Return')
            дождатьсяЗавершения('\r\n과 갑사\r\njkoros-native> '.encode(),СМЕЩ_ЗНАЧЕН)
            СМЕЩ_ЗНАЧЕН=len(последовательныйВводВывод);введённыйСимвол('help ko');значениеНажатойКлавиши('Return')
            дождатьсяЗавершения('한/нуль_операнд Ключ_ЗНАЧЕН, Shift+Space 또는 F9'.encode(),СМЕЩ_ЗНАЧЕН);дождатьсяЗавершения(b'jkoros-native> ',СМЕЩ_ЗНАЧЕН)
            СМЕЩ_ЗНАЧЕН=len(последовательныйВводВывод);введённыйСимвол('echo ');значениеНажатойКлавиши('F9');введённыйСимвол('gksrmf dlfr')
            дождатьсяЗавершения('읽'.encode(),СМЕЩ_ЗНАЧЕН)
            subprocess.check_call(['import','-display',среда['DISPLAY'],'-window',Окно,str(KR_данные/'remmina-korean.png')])
            значениеНажатойКлавиши('F9','Return')
            дождатьсяЗавершения(b'jkoros-native> ',СМЕЩ_ЗНАЧЕН)
            # фактический_данные Remmina의 экран 여백을 찾아 게스트 모서리를 왼쪽으로 끈다.
            from PIL import Image
            рисунок_ЗНАЧЕН=Image.open(str(KR_данные/'remmina-korean.png')).convert('RGB')
            заголовок=None
            for Вертикаль_позиция in range(рисунок_ЗНАЧЕН.height):
                горизонтальныеПозиции=[горизонтальнаяПозиция for горизонтальнаяПозиция in range(рисунок_ЗНАЧЕН.width) if рисунок_ЗНАЧЕН.getpixel((горизонтальнаяПозиция,Вертикаль_позиция))==(32,80,144)]
                if len(горизонтальныеПозиции)>=500:заголовок=(min(горизонтальныеПозиции),Вертикаль_позиция);break
            assert заголовок,'native terminal title bar not found'
            горизонтальнаяПозиция,Вертикаль_позиция=заголовок[0]+564,заголовок[1]+356
            виртуальный_входные_данные_средство('mousemove','--window',Окно,str(горизонтальнаяПозиция),str(Вертикаль_позиция))
            def дождатьсяРастровогоИзображения(Название,списокТочек):
                крайний_срок_ЗНАЧЕН=time.monotonic()+15
                while True:
                    subprocess.check_call(['import','-display',среда['DISPLAY'],'-window',Окно,str(KR_данные/Название)])
                    точечный_рисунок_фото=Image.open(str(KR_данные/Название)).convert('RGB')
                    if all(точечный_рисунок_фото.getpixel(позиция)==ЦветПикселя for позиция,ЦветПикселя in списокТочек):return
                    assert time.monotonic()<крайний_срок_ЗНАЧЕН,'Remmina framebuffer did not settle: '+Название
                    time.sleep(.1)
            дождатьсяРастровогоИзображения('remmina-resize-cursor.png',[
                ((горизонтальнаяПозиция-7,Вертикаль_позиция-7),(255,255,255)),((горизонтальнаяПозиция+7,Вертикаль_позиция+7),(255,255,255))])
            виртуальный_входные_данные_средство('mousedown','1','mousemove','--window',Окно,str(горизонтальнаяПозиция-120),str(Вертикаль_позиция-80),'mouseup','1')
            time.sleep(.4)
            СМЕЩ_ЗНАЧЕН=len(последовательныйВводВывод);введённыйСимвол('terminal size');значениеНажатойКлавиши('Return')
            дождатьсяЗавершения(b'TERMINAL SIZE 53x14\r\n',СМЕЩ_ЗНАЧЕН)
            виртуальный_входные_данные_средство('mousemove','--window',Окно,'500','45')
            дождатьсяРастровогоИзображения('remmina-resized.png',[
                ((заголовок[0]+447,заголовок[1]+279),(39,49,64)),((горизонтальнаяПозиция,Вертикаль_позиция),(24,32,48))])
            if shutil.which('dpkg-query'):
                номер_версии=subprocess.check_output(['dpkg-query','-W','-f','${Version}','remmina']).decode().strip()
            else:
                номер_версии=subprocess.check_output(['remmina','--version'],env=среда,stderr=subprocess.STDOUT).decode('utf-8','replace')
            проверка_Отчет.update(passed=True,display=среда['DISPLAY'],remmina_version=номер_версии,
                checks=['actual Remmina VNC client, isolated X display and D-Bus',
                        'English ASCII keys -> F9 -> Korean composition -> English',
                        'Shift+Space toggles with compound vowels/final splitting',
                        'guest help ko advertises implemented shortcuts','KO title and Korean guest text screenshot',
                        'actual Remmina left-button corner resize changes grid to 53x14'])
            print('PASS: actual Remmina F9/Shift+Space Korean input and help',flush=True)
        finally:
            if not проверка_Отчет['passed'] and 'среда' in locals() and среда.get('DISPLAY','').startswith(':'):
                try:
                    subprocess.run(['import','-display',среда['DISPLAY'],'-window','root',str(KR_данные/'failure.png')],stdout=subprocess.DEVNULL,stderr=subprocess.DEVNULL,timeout=10)
                except (OSError,subprocess.TimeoutExpired):pass
            for данные_позиция in reversed(работающиеПроцессы):
                if данные_позиция.poll() is None:
                    if данные_позиция.args[0]=='dbus-run-session':
                        import signal
                        os.killpg(данные_позиция.pid,signal.SIGTERM)
                    else:данные_позиция.terminate()
                    try:данные_позиция.wait(timeout=5)
                    except subprocess.TimeoutExpired:данные_позиция.kill();данные_позиция.wait()
            селектор.close()
            for файл_ввод in записиЖурнала:файл_ввод.close()
            (KR_данные/'serial.log').write_bytes(последовательныйВводВывод)
            (KR_данные/'report.json').write_text(json.dumps(проверка_Отчет,ensure_ascii=False,indent=2)+'\n')


if __name__=='__main__':запустить()
