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
from Uitvoeren_opdracht import Taken_wortel


def starten():
    HR_gegevens=Taken_wortel/'build/verification/remmina';HR_gegevens.mkdir(parents=True,exist_ok=True)
    validatie_Rapport={'passed':False,'linux_loaded':False,'kernel_sha256':hashlib.sha256((Taken_wortel/'build/kernel8.img').read_bytes()).hexdigest()}
    with tempfile.TemporaryDirectory(prefix='jkoros-remmina-') as werkpad:
        werkpad=Path(werkpad);lopendeProcessen=[];selector=selectors.DefaultSelector();seriëleInEnUitvoer=bytearray()
        logboekvermeldingen=[]
        try:
            virtueel_weergeven=shutil.which('Xvfb')
            if virtueel_weergeven: server_WAARDE=[virtueel_weergeven]
            else:
                hoofdBestandssysteem=Taken_wortel.parent/'rpi4/build/rootfs'
                server_WAARDE=['qemu-aarch64','-L',str(hoofdBestandssysteem),str(hoofdBestandssysteem/'usr/bin/Xvfb')]
            def starten(argument_MATRIX,omgeving=None,**benoemd_argument):
                LOG_RECORD=(HR_gegevens/('process-%d.log'%len(logboekvermeldingen))).open('wb');logboekvermeldingen.append(LOG_RECORD)
                gegevens_functie=subprocess.Popen(argument_MATRIX,env=omgeving,stdout=LOG_RECORD,stderr=subprocess.STDOUT,**benoemd_argument)
                lopendeProcessen.append(gegevens_functie);return gegevens_functie
            omgeving=dict(os.environ)
            for Naam in ('DISPLAY','WAYLAND_DISPLAY','DBUS_SESSION_BUS_ADDRESS','XAUTHORITY'):omgeving.pop(Naam,None)
            omgeving.update(GTK_IM_MODULE='gtk-im-context-simple',NO_AT_BRIDGE='1',
                XDG_CONFIG_HOME=str(werkpad/'config'),XDG_DATA_HOME=str(werkpad/'data'),XDG_CACHE_HOME=str(werkpad/'cache'))
            numeriekeWaarde=next(item_AANTAL for item_AANTAL in range(80,200) if not Path('/tmp/.X11-unix/X'+str(item_AANTAL)).exists() and not Path('/tmp/.X%d-lock'%item_AANTAL).exists())
            omgeving['DISPLAY']=':'+str(numeriekeWaarde)
            beeldscherm=starten(server_WAARDE+[omgeving['DISPLAY'],'-screen','0','1024x768x24','-nolisten','tcp','-ac','-noreset','-extension','GLX'],omgeving=omgeving)
            deadline_TIJD=time.monotonic()+30
            while True:
                assert beeldscherm.poll() is None and time.monotonic()<deadline_TIJD,'Xvfb failed; see process-0.log'
                voorbereidingVoltooid=subprocess.run(['xdotool','getdisplaygeometry'],env=omgeving,stdout=subprocess.DEVNULL,stderr=subprocess.DEVNULL)
                if voorbereidingVoltooid.returncode==0:break
                time.sleep(.1)
            gast=subprocess.Popen(['python3',str(Taken_wortel/'hulpmiddelen/Uitvoeren_opdracht.py'),'--desktop','--port','0'],
                stdin=subprocess.DEVNULL,stdout=subprocess.PIPE,stderr=subprocess.STDOUT,bufsize=0)
            lopendeProcessen.append(gast);selector.register(gast.stdout,selectors.EVENT_READ)
            def wachtTotGereed(markering,VERSCHUIVING_WAARDE=0):
                deadline_TIJD=time.monotonic()+45
                while markering not in seriëleInEnUitvoer[VERSCHUIVING_WAARDE:]:
                    assert gast.poll() is None and time.monotonic()<deadline_TIJD,seriëleInEnUitvoer[VERSCHUIVING_WAARDE:].decode('utf-8','replace')
                    for ingedrukteWaarde,_ in selector.select(.1):
                        gegevens=ingedrukteWaarde.fileobj.read(65536)
                        if gegevens:seriëleInEnUitvoer.extend(gegevens)
            wachtTotGereed(b'TERMINAL READY');wachtTotGereed(b'jkoros-native> ',seriëleInEnUitvoer.rfind(b'TERMINAL READY'))
            poortnummer=int(re.search(rb'DESKTOP VNC 127.0.0.1:(\d+)',seriëleInEnUitvoer).group(1))
            Profiel=werkpad/'test.remmina'
            Profiel.write_text('[remmina]\nname=JKOROS_KOREAN_TEST\nprotocol=VNC\nserver=127.0.0.1:%d\nviewmode=1\nquality=9\ncolordepth=32\nscale=0\nviewonly=0\n'%poortnummer)
            starten(['dbus-run-session','--','remmina','-c',str(Profiel)],omgeving=omgeving,start_new_session=True)
            def virtueel_invoer_hulpmiddel(*argument_MATRIX):return subprocess.check_output(['xdotool']+list(argument_MATRIX),env=omgeving,stderr=subprocess.STDOUT)
            deadline_TIJD=time.monotonic()+60;Venster=None
            while time.monotonic()<deadline_TIJD:
                Search_HR=subprocess.run(['xdotool','search','--onlyvisible','--name','JKOROS_KOREAN_TEST'],env=omgeving,stdout=subprocess.PIPE,stderr=subprocess.DEVNULL)
                if Search_HR.returncode==0:
                    sollicitant=Search_HR.stdout.splitlines()[-1].decode()
                    time.sleep(.5)
                    Prioriteit=subprocess.run(['xdotool','windowfocus','--sync',sollicitant],env=omgeving,stdout=subprocess.PIPE,stderr=subprocess.STDOUT)
                    if Prioriteit.returncode==0:Venster=sollicitant;break
                time.sleep(.1)
            assert Venster,'Remmina window not found'
            # Click the VNC surface, away from its toolbar and title bar.
            virtueel_invoer_hulpmiddel('mousemove','--window',Venster,'280','240','click','1')
            time.sleep(1)
            def ingevoerdTeken(tekst):virtueel_invoer_hulpmiddel('type','--clearmodifiers','--delay','50',tekst)
            def ingedrukteWaarde(*ingedrukteToetsen):virtueel_invoer_hulpmiddel('key','--clearmodifiers',*ingedrukteToetsen)
            VERSCHUIVING_WAARDE=len(seriëleInEnUitvoer);ingevoerdTeken('echo ');ingedrukteWaarde('F9');ingevoerdTeken('dkssudgktpdy gksrmf');ingedrukteWaarde('F9','Return')
            wachtTotGereed('\r\n안녕하세요 한글\r\njkoros-native> '.encode(),VERSCHUIVING_WAARDE)
            VERSCHUIVING_WAARDE=len(seriëleInEnUitvoer);ingevoerdTeken('echo ');ingedrukteWaarde('shift+space');ingevoerdTeken('rhk rkqtk');ingedrukteWaarde('shift+space','Return')
            wachtTotGereed('\r\n과 갑사\r\njkoros-native> '.encode(),VERSCHUIVING_WAARDE)
            VERSCHUIVING_WAARDE=len(seriëleInEnUitvoer);ingevoerdTeken('help ko');ingedrukteWaarde('Return')
            wachtTotGereed('한/nul_operand toets_WAARDE, Shift+Space 또는 F9'.encode(),VERSCHUIVING_WAARDE);wachtTotGereed(b'jkoros-native> ',VERSCHUIVING_WAARDE)
            VERSCHUIVING_WAARDE=len(seriëleInEnUitvoer);ingevoerdTeken('echo ');ingedrukteWaarde('F9');ingevoerdTeken('gksrmf dlfr')
            wachtTotGereed('읽'.encode(),VERSCHUIVING_WAARDE)
            subprocess.check_call(['import','-display',omgeving['DISPLAY'],'-window',Venster,str(HR_gegevens/'remmina-korean.png')])
            ingedrukteWaarde('F9','Return')
            wachtTotGereed(b'jkoros-native> ',VERSCHUIVING_WAARDE)
            # werkelijk_gegevens Remmina의 scherm 여백을 찾아 게스트 모서리를 왼쪽으로 끈다.
            from PIL import Image
            tekening_WAARDE=Image.open(str(HR_gegevens/'remmina-korean.png')).convert('RGB')
            titelbalk=None
            for Verticaal_functie in range(tekening_WAARDE.height):
                horizontalePosities=[horizontalePositie for horizontalePositie in range(tekening_WAARDE.width) if tekening_WAARDE.getpixel((horizontalePositie,Verticaal_functie))==(32,80,144)]
                if len(horizontalePosities)>=500:titelbalk=(min(horizontalePosities),Verticaal_functie);break
            assert titelbalk,'native terminal title bar not found'
            horizontalePositie,Verticaal_functie=titelbalk[0]+564,titelbalk[1]+356
            virtueel_invoer_hulpmiddel('mousemove','--window',Venster,str(horizontalePositie),str(Verticaal_functie))
            def wachtOpBitmap(Naam,puntenlijst):
                deadline_WAARDE=time.monotonic()+15
                while True:
                    subprocess.check_call(['import','-display',omgeving['DISPLAY'],'-window',Venster,str(HR_gegevens/Naam)])
                    bitmap_kopie=Image.open(str(HR_gegevens/Naam)).convert('RGB')
                    if all(bitmap_kopie.getpixel(positie)==Kleurwaarde for positie,Kleurwaarde in puntenlijst):return
                    assert time.monotonic()<deadline_WAARDE,'Remmina framebuffer did not settle: '+Naam
                    time.sleep(.1)
            wachtOpBitmap('remmina-resize-cursor.png',[
                ((horizontalePositie-7,Verticaal_functie-7),(255,255,255)),((horizontalePositie+7,Verticaal_functie+7),(255,255,255))])
            virtueel_invoer_hulpmiddel('mousedown','1','mousemove','--window',Venster,str(horizontalePositie-120),str(Verticaal_functie-80),'mouseup','1')
            time.sleep(.4)
            VERSCHUIVING_WAARDE=len(seriëleInEnUitvoer);ingevoerdTeken('terminal size');ingedrukteWaarde('Return')
            wachtTotGereed(b'TERMINAL SIZE 53x14\r\n',VERSCHUIVING_WAARDE)
            virtueel_invoer_hulpmiddel('mousemove','--window',Venster,'500','45')
            wachtOpBitmap('remmina-resized.png',[
                ((titelbalk[0]+447,titelbalk[1]+279),(39,49,64)),((horizontalePositie,Verticaal_functie),(24,32,48))])
            if shutil.which('dpkg-query'):
                versienummer=subprocess.check_output(['dpkg-query','-W','-f','${Version}','remmina']).decode().strip()
            else:
                versienummer=subprocess.check_output(['remmina','--version'],env=omgeving,stderr=subprocess.STDOUT).decode('utf-8','replace')
            validatie_Rapport.update(passed=True,display=omgeving['DISPLAY'],remmina_version=versienummer,
                checks=['actual Remmina VNC client, isolated X display and D-Bus',
                        'English ASCII keys -> F9 -> Korean composition -> English',
                        'Shift+Space toggles with compound vowels/final splitting',
                        'guest help ko advertises implemented shortcuts','KO title and Korean guest text screenshot',
                        'actual Remmina left-button corner resize changes grid to 53x14'])
            print('PASS: actual Remmina F9/Shift+Space Korean input and help',flush=True)
        finally:
            if not validatie_Rapport['passed'] and 'omgeving' in locals() and omgeving.get('DISPLAY','').startswith(':'):
                try:
                    subprocess.run(['import','-display',omgeving['DISPLAY'],'-window','root',str(HR_gegevens/'failure.png')],stdout=subprocess.DEVNULL,stderr=subprocess.DEVNULL,timeout=10)
                except (OSError,subprocess.TimeoutExpired):pass
            for gegevens_functie in reversed(lopendeProcessen):
                if gegevens_functie.poll() is None:
                    if gegevens_functie.args[0]=='dbus-run-session':
                        import signal
                        os.killpg(gegevens_functie.pid,signal.SIGTERM)
                    else:gegevens_functie.terminate()
                    try:gegevens_functie.wait(timeout=5)
                    except subprocess.TimeoutExpired:gegevens_functie.kill();gegevens_functie.wait()
            selector.close()
            for Bestand_invoer in logboekvermeldingen:Bestand_invoer.close()
            (HR_gegevens/'serial.log').write_bytes(seriëleInEnUitvoer)
            (HR_gegevens/'report.json').write_text(json.dumps(validatie_Rapport,ensure_ascii=False,indent=2)+'\n')


if __name__=='__main__':starten()
