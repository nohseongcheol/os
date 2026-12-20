#!/usr/bin/env python3
"""werkelijk_gegevens RFB 클라이언트로 QEMU 창의 한글/toets_WAARDE/클립보드/마우스와 scherm 전송을 검사한다."""
import hashlib
import json
import re
import selectors
import socket
import struct
import subprocess
import time
from pathlib import Path
from pc_Weergave import GELIJK_WAARDE
from Uitvoeren_opdracht import Taken_wortel


def starten():
    uitvoer=Taken_wortel/'build/verification/desktop'; uitvoer.mkdir(parents=True,exist_ok=True)
    Proces=subprocess.Popen(['python3',str(Taken_wortel/'hulpmiddelen/pc_Weergave.py'),'--port','0'],stdout=subprocess.PIPE,stderr=subprocess.STDOUT,bufsize=0)
    bewakerVanGereedheid=selectors.DefaultSelector(); bewakerVanGereedheid.register(Proces.stdout,selectors.EVENT_READ)
    transcriptie=bytearray(); validatie_Rapport={'passed':False,'linux_loaded':False,'kernel_sha256':hashlib.sha256((Taken_wortel/'build/kernel8.img').read_bytes()).hexdigest()}
    def totAan(markering,starten=0):
        deadline_TIJD=time.monotonic()+45
        while markering not in transcriptie[starten:]:
            if time.monotonic()>deadline_TIJD or Proces.poll() is not None: raise AssertionError(transcriptie[starten:].decode('utf-8','replace'))
            for ingedrukteWaarde,_ in bewakerVanGereedheid.select(.1):
                gegevens=ingedrukteWaarde.fileobj.read(4096)
                if gegevens: transcriptie.extend(gegevens)
        return bytes(transcriptie[starten:])
    try:
        totAan(b'TERMINAL READY')
        poortnummer=int(re.search(rb'DESKTOP VNC 127.0.0.1:(\d+)',transcriptie).group(1))
        with socket.create_connection(('127.0.0.1',poortnummer),timeout=10) as client:
            assert GELIJK_WAARDE(client,12)==b'RFB 003.008\n'; client.sendall(b'RFB 003.008\n')
            assert 1 in GELIJK_WAARDE(client,GELIJK_WAARDE(client,1)[0]); client.sendall(b'\x01'); assert GELIJK_WAARDE(client,4)==b'\0'*4
            client.sendall(b'\x01'); beginwaarde=GELIJK_WAARDE(client,24); assert struct.unpack('>HH',beginwaarde[:4])==(640,480); GELIJK_WAARDE(client,struct.unpack('>I',beginwaarde[20:])[0])
            client.sendall(b'\x00\x00\x00\x00'+struct.pack('>BBBBHHHBBB3x',32,24,0,1,255,255,255,16,8,0))
            client.sendall(struct.pack('>BBHi',2,0,1,0))
            def ingedrukteWaarde(symbool_WAARDE,wordtIngedrukt=True): client.sendall(struct.pack('>BBHI',4,int(wordtIngedrukt),0,symbool_WAARDE))
            def ingevoerdTeken(tekst):
                for tekengegevens in tekst:
                    symbool=0xff0d if tekengegevens=='\n' else ord(tekengegevens) if ord(tekengegevens)<256 else 0x01000000|ord(tekengegevens)
                    ingedrukteWaarde(symbool); ingedrukteWaarde(symbool,False)
            def drukToetsIn(symbool_WAARDE): ingedrukteWaarde(symbool_WAARDE); ingedrukteWaarde(symbool_WAARDE,False)
            # Start with English keys only, as delivered without a host IME.
            VERSCHUIVING_WAARDE=len(transcriptie); ingevoerdTeken('echo '); drukToetsIn(0xffc6)
            ingevoerdTeken('dkssudgktpdy gksrmf'); drukToetsIn(0xffc6); ingevoerdTeken('\n')
            totAan('\r\n안녕하세요 한글\r\njkoros-native> '.encode(),VERSCHUIVING_WAARDE)
            VERSCHUIVING_WAARDE=len(transcriptie); ingevoerdTeken('echo ')
            ingedrukteWaarde(0xffe1); drukToetsIn(32); ingedrukteWaarde(0xffe1,False)
            ingevoerdTeken('dlfr'); drukToetsIn(0xff08); drukToetsIn(0xff08); ingevoerdTeken('fr')
            drukToetsIn(0xff31); ingevoerdTeken(' EN\n')
            totAan('\r\n읽 EN\r\njkoros-native> '.encode(),VERSCHUIVING_WAARDE)
            VERSCHUIVING_WAARDE=len(transcriptie); ingevoerdTeken('echo '); drukToetsIn(0xff31)
            ingevoerdTeken('rhk rkqtk RkRnd'); drukToetsIn(0xff31); ingevoerdTeken('\n')
            totAan('\r\n과 갑사 까꿍\r\njkoros-native> '.encode(),VERSCHUIVING_WAARDE)
            # The same composition edits UTF-8 text in the native vi editor.
            VERSCHUIVING_WAARDE=len(transcriptie); ingevoerdTeken('vi HangulInvoer.txt\n'); totAan(b'NORMAL',VERSCHUIVING_WAARDE)
            ingevoerdTeken('i'); drukToetsIn(0xffc6); ingevoerdTeken('gksrmf dlfr'); drukToetsIn(0xffc6)
            drukToetsIn(0xff1b); ingevoerdTeken(':wq\n'); totAan(b'jkoros-native> ',VERSCHUIVING_WAARDE)
            VERSCHUIVING_WAARDE=len(transcriptie); ingevoerdTeken('cat HangulInvoer.txt\n')
            totAan('한글 읽'.encode(),VERSCHUIVING_WAARDE); totAan(b'jkoros-native> ',VERSCHUIVING_WAARDE)
            VERSCHUIVING_WAARDE=len(transcriptie); ingevoerdTeken('help ko\n')
            totAan('한/nul_operand toets_WAARDE, Shift+Space 또는 F9'.encode(),VERSCHUIVING_WAARDE); totAan(b'jkoros-native> ',VERSCHUIVING_WAARDE)
            VERSCHUIVING_WAARDE=len(transcriptie); ingevoerdTeken('clear\necho "VNC 한글 invoer_WAARDE 😀"\n'); totAan('VNC 한글 invoer_WAARDE 😀\r\n'.encode(),VERSCHUIVING_WAARDE)
            VERSCHUIVING_WAARDE=len(transcriptie); ingedrukteWaarde(0xffe3); ingedrukteWaarde(ord('u')); ingedrukteWaarde(ord('u'),False); ingedrukteWaarde(0xffe3,False); ingevoerdTeken('echo CONTROL_OK\n'); totAan(b'\r\nCONTROL_OK\r\n',VERSCHUIVING_WAARDE)
            # A shared clipboard is not a paste command. Require explicit Ctrl+Shift+V.
            klembord_WAARDE='echo "plakken_WAARDE isVoltooid"\n'.encode(); VERSCHUIVING_WAARDE=len(transcriptie)
            client.sendall(struct.pack('>B3xI',6,len(klembord_WAARDE))+klembord_WAARDE)
            for Gebeurtenis,_ in bewakerVanGereedheid.select(.15):
                gegevensblok=Gebeurtenis.fileobj.read(4096)
                if gegevensblok: transcriptie.extend(gegevensblok)
            assert 'plakken_WAARDE isVoltooid'.encode() not in transcriptie[VERSCHUIVING_WAARDE:]
            ingedrukteWaarde(0xffe3); ingedrukteWaarde(0xffe1); ingedrukteWaarde(ord('v')); ingedrukteWaarde(ord('v'),False); ingedrukteWaarde(0xffe1,False); ingedrukteWaarde(0xffe3,False)
            # The prompt follows the guest's terminal redraw after command completion.
            totAan('\r\n붙여넣기 isVoltooid\r\njkoros-native> '.encode(),VERSCHUIVING_WAARDE)
            client.sendall(struct.pack('>BBHHHH',3,0,0,0,640,480))
            RGBKleur=bytearray(640*480*3); gezieneVermeldingen=False
            while not gezieneVermeldingen:
                kennisgeving_sms=GELIJK_WAARDE(client,1)[0]
                if kennisgeving_sms==2: continue
                if kennisgeving_sms==3:
                    Grootte=struct.unpack('>I',GELIJK_WAARDE(client,7)[3:])[0]; GELIJK_WAARDE(client,Grootte); continue
                assert kennisgeving_sms==0,kennisgeving_sms
                rechthoekenlijst=struct.unpack('>H',GELIJK_WAARDE(client,3)[1:])[0]
                for _ in range(rechthoekenlijst):
                    x_coördinaat,Y_coördinaat,aangevraagdeBreedte,aangevraagd_hoogte_WAARDE,tekenset=struct.unpack('>HHHHi',GELIJK_WAARDE(client,12)); assert tekenset==0,tekenset
                    pixellijst=GELIJK_WAARDE(client,aangevraagdeBreedte*aangevraagd_hoogte_WAARDE*4)
                    for internVolgnummer in range(aangevraagd_hoogte_WAARDE):
                        for rangindex in range(aangevraagdeBreedte):
                            oorspronkelijkAdres=(internVolgnummer*aangevraagdeBreedte+rangindex)*4; doel_ADRES_08bbd577=((Y_coördinaat+internVolgnummer)*640+x_coördinaat+rangindex)*3
                            RGBKleur[doel_ADRES_08bbd577:doel_ADRES_08bbd577+3]=bytes((pixellijst[oorspronkelijkAdres+2],pixellijst[oorspronkelijkAdres+1],pixellijst[oorspronkelijkAdres]))
                    gezieneVermeldingen=True
            assert RGBKleur[(48*640+12)*3:(48*640+12)*3+3]==bytes((32,80,144))
            (uitvoer/'vnc-terminal.ppm').write_bytes(b'P6\n640 480\n255\n'+RGBKleur)
            from PIL import Image
            Image.frombytes('RGB',(640,480),bytes(RGBKleur)).save(str(uitvoer/'vnc-terminal.png'))
            VERSCHUIVING_WAARDE=len(transcriptie)
            ingedrukteWaarde(0xffe3); ingedrukteWaarde(0xffe1); ingedrukteWaarde(ord('t')); ingedrukteWaarde(ord('t'),False); ingedrukteWaarde(0xffe1,False); ingedrukteWaarde(0xffe3,False)
            totAan(b'TERMINAL FOCUS 2',VERSCHUIVING_WAARDE)
            VERSCHUIVING_WAARDE=len(transcriptie); ingevoerdTeken('echo SECOND_VNC_WINDOW\n'); totAan(b'\r\nSECOND_VNC_WINDOW\r\n',VERSCHUIVING_WAARDE)
            VERSCHUIVING_WAARDE=len(transcriptie); client.sendall(struct.pack('>BBHH',5,1,576,81)); client.sendall(struct.pack('>BBHH',5,0,576,81)); totAan(b'TERMINAL FOCUS 1',VERSCHUIVING_WAARDE)
            VERSCHUIVING_WAARDE=len(transcriptie); ingevoerdTeken('python -c \'print("x"*9000)\'\n'); totAan(b'\r\njkoros-native> ',VERSCHUIVING_WAARDE)
            assert len(transcriptie)-VERSCHUIVING_WAARDE>8192,'exercise output longer than bridge status buffer'
            VERSCHUIVING_WAARDE=len(transcriptie); client.sendall(struct.pack('>BBHH',5,1,560,63)); client.sendall(struct.pack('>BBHH',5,0,560,63)); totAan(b'TERMINAL FOCUS 1',VERSCHUIVING_WAARDE)
            VERSCHUIVING_WAARDE=len(transcriptie); client.sendall(struct.pack('>BBHH',5,1,80,16)); client.sendall(struct.pack('>BBHH',5,0,80,16)); totAan(b'TERMINAL FOCUS 1',VERSCHUIVING_WAARDE)
            VERSCHUIVING_WAARDE=len(transcriptie); ingevoerdTeken('echo REOPENED_VNC_WINDOW\n'); totAan(b'\r\nREOPENED_VNC_WINDOW\r\n',VERSCHUIVING_WAARDE)
            VERSCHUIVING_WAARDE=len(transcriptie); ingevoerdTeken('gui\n'); totAan(b'GUI READY:',VERSCHUIVING_WAARDE)
            VERSCHUIVING_WAARDE=len(transcriptie); client.sendall(struct.pack('>BBHH',5,1,80,332)); client.sendall(struct.pack('>BBHH',5,0,80,332)); totAan(b'TERMINAL READY',VERSCHUIVING_WAARDE)
            validatie_Rapport.update(passed=True,checks=['RFB 3.8 handshake and actual 640x480 raw framebuffer','F9, Shift+Space and Hangul toggle: ASCII two-set keys compose Korean in shell and vi','compound vowels/finals, resyllabification and composition Backspace','help ko lists implemented shortcuts','Unicode Hangul/emoji keysyms -> guest shell','Ctrl modifiers and explicit clipboard paste; no clipboard auto-execution','Ctrl+Shift+T creates second native terminal, mouse X closes it','mouse close after 9 KiB output, desktop new-terminal button and legacy launcher button'])
        print('PASS: actual VNC keyboard/Unicode/paste/mouse/framebuffer -> native terminal')
    finally:
        if Proces.poll() is None:
            Proces.terminate()
            try: Proces.wait(timeout=8)
            except subprocess.TimeoutExpired: Proces.kill(); Proces.wait()
        bewakerVanGereedheid.close(); Proces.stdout.close()
        (uitvoer/'serial.log').write_bytes(transcriptie)
        (uitvoer/'report.json').write_text(json.dumps(validatie_Rapport,indent=2)+'\n')


if __name__=='__main__': starten()
