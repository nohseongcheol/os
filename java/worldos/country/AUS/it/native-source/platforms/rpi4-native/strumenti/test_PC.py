#!/usr/bin/env python3
"""effettivo_dati RFB 클라이언트로 QEMU 창의 한글/tasto_VALORE/클립보드/마우스와 schermata 전송을 검사한다."""
import hashlib
import json
import re
import selectors
import socket
import struct
import subprocess
import time
from pathlib import Path
from PC_Vista import IDENTICO_VALORE
from Esegui_comando import azione_radice


def avvia():
    output=azione_radice/'build/verification/desktop'; output.mkdir(parents=True,exist_ok=True)
    Processi=subprocess.Popen(['python3',str(azione_radice/'strumenti/PC_Vista.py'),'--port','0'],stdout=subprocess.PIPE,stderr=subprocess.STDOUT,bufsize=0)
    monitorDiDisponibilità=selectors.DefaultSelector(); monitorDiDisponibilità.register(Processi.stdout,selectors.EVENT_READ)
    trascrizione=bytearray(); convalida_Report={'passed':False,'linux_loaded':False,'kernel_sha256':hashlib.sha256((azione_radice/'build/kernel8.img').read_bytes()).hexdigest()}
    def finoAlLimite(marcatore,avvia=0):
        scadenza_time=time.monotonic()+45
        while marcatore not in trascrizione[avvia:]:
            if time.monotonic()>scadenza_time or Processi.poll() is not None: raise AssertionError(trascrizione[avvia:].decode('utf-8','replace'))
            for valoreDelTastoPremuto,_ in monitorDiDisponibilità.select(.1):
                dati=valoreDelTastoPremuto.fileobj.read(4096)
                if dati: trascrizione.extend(dati)
        return bytes(trascrizione[avvia:])
    try:
        finoAlLimite(b'TERMINAL READY')
        numero_di_porta=int(re.search(rb'DESKTOP VNC 127.0.0.1:(\d+)',trascrizione).group(1))
        with socket.create_connection(('127.0.0.1',numero_di_porta),timeout=10) as client:
            assert IDENTICO_VALORE(client,12)==b'RFB 003.008\n'; client.sendall(b'RFB 003.008\n')
            assert 1 in IDENTICO_VALORE(client,IDENTICO_VALORE(client,1)[0]); client.sendall(b'\x01'); assert IDENTICO_VALORE(client,4)==b'\0'*4
            client.sendall(b'\x01'); valoreIniziale=IDENTICO_VALORE(client,24); assert struct.unpack('>HH',valoreIniziale[:4])==(640,480); IDENTICO_VALORE(client,struct.unpack('>I',valoreIniziale[20:])[0])
            client.sendall(b'\x00\x00\x00\x00'+struct.pack('>BBBBHHHBBB3x',32,24,0,1,255,255,255,16,8,0))
            client.sendall(struct.pack('>BBHi',2,0,1,0))
            def valoreDelTastoPremuto(simbolo_VALORE,tastoInPressione=True): client.sendall(struct.pack('>BBHI',4,int(tastoInPressione),0,simbolo_VALORE))
            def carattereInserito(testo):
                for dati_di_tipo_carattere in testo:
                    simbolo=0xff0d if dati_di_tipo_carattere=='\n' else ord(dati_di_tipo_carattere) if ord(dati_di_tipo_carattere)<256 else 0x01000000|ord(dati_di_tipo_carattere)
                    valoreDelTastoPremuto(simbolo); valoreDelTastoPremuto(simbolo,False)
            def premiTasto(simbolo_VALORE): valoreDelTastoPremuto(simbolo_VALORE); valoreDelTastoPremuto(simbolo_VALORE,False)
            # Start with English keys only, as delivered without a host IME.
            SCARTO_VALORE=len(trascrizione); carattereInserito('echo '); premiTasto(0xffc6)
            carattereInserito('dkssudgktpdy gksrmf'); premiTasto(0xffc6); carattereInserito('\n')
            finoAlLimite('\r\n안녕하세요 한글\r\njkoros-native> '.encode(),SCARTO_VALORE)
            SCARTO_VALORE=len(trascrizione); carattereInserito('echo ')
            valoreDelTastoPremuto(0xffe1); premiTasto(32); valoreDelTastoPremuto(0xffe1,False)
            carattereInserito('dlfr'); premiTasto(0xff08); premiTasto(0xff08); carattereInserito('fr')
            premiTasto(0xff31); carattereInserito(' EN\n')
            finoAlLimite('\r\n읽 EN\r\njkoros-native> '.encode(),SCARTO_VALORE)
            SCARTO_VALORE=len(trascrizione); carattereInserito('echo '); premiTasto(0xff31)
            carattereInserito('rhk rkqtk RkRnd'); premiTasto(0xff31); carattereInserito('\n')
            finoAlLimite('\r\n과 갑사 까꿍\r\njkoros-native> '.encode(),SCARTO_VALORE)
            # The same composition edits UTF-8 text in the native vi editor.
            SCARTO_VALORE=len(trascrizione); carattereInserito('vi InserimentoHangul.txt\n'); finoAlLimite(b'NORMAL',SCARTO_VALORE)
            carattereInserito('i'); premiTasto(0xffc6); carattereInserito('gksrmf dlfr'); premiTasto(0xffc6)
            premiTasto(0xff1b); carattereInserito(':wq\n'); finoAlLimite(b'jkoros-native> ',SCARTO_VALORE)
            SCARTO_VALORE=len(trascrizione); carattereInserito('cat InserimentoHangul.txt\n')
            finoAlLimite('한글 읽'.encode(),SCARTO_VALORE); finoAlLimite(b'jkoros-native> ',SCARTO_VALORE)
            SCARTO_VALORE=len(trascrizione); carattereInserito('help ko\n')
            finoAlLimite('한/zero_operando tasto_VALORE, Shift+Space 또는 F9'.encode(),SCARTO_VALORE); finoAlLimite(b'jkoros-native> ',SCARTO_VALORE)
            SCARTO_VALORE=len(trascrizione); carattereInserito('clear\necho "VNC 한글 input_VALORE 😀"\n'); finoAlLimite('VNC 한글 input_VALORE 😀\r\n'.encode(),SCARTO_VALORE)
            SCARTO_VALORE=len(trascrizione); valoreDelTastoPremuto(0xffe3); valoreDelTastoPremuto(ord('u')); valoreDelTastoPremuto(ord('u'),False); valoreDelTastoPremuto(0xffe3,False); carattereInserito('echo CONTROL_OK\n'); finoAlLimite(b'\r\nCONTROL_OK\r\n',SCARTO_VALORE)
            # A shared clipboard is not a paste command. Require explicit Ctrl+Shift+V.
            Appunti_VALORE='echo "incollare_VALORE èCompletato"\n'.encode(); SCARTO_VALORE=len(trascrizione)
            client.sendall(struct.pack('>B3xI',6,len(Appunti_VALORE))+Appunti_VALORE)
            for Evento,_ in monitorDiDisponibilità.select(.15):
                blocco_di_dati=Evento.fileobj.read(4096)
                if blocco_di_dati: trascrizione.extend(blocco_di_dati)
            assert 'incollare_VALORE èCompletato'.encode() not in trascrizione[SCARTO_VALORE:]
            valoreDelTastoPremuto(0xffe3); valoreDelTastoPremuto(0xffe1); valoreDelTastoPremuto(ord('v')); valoreDelTastoPremuto(ord('v'),False); valoreDelTastoPremuto(0xffe1,False); valoreDelTastoPremuto(0xffe3,False)
            # The prompt follows the guest's terminal redraw after command completion.
            finoAlLimite('\r\n붙여넣기 èCompletato\r\njkoros-native> '.encode(),SCARTO_VALORE)
            client.sendall(struct.pack('>BBHHHH',3,0,0,0,640,480))
            coloreRGB=bytearray(640*480*3); vociGiàViste=False
            while not vociGiàViste:
                informativa_SMS=IDENTICO_VALORE(client,1)[0]
                if informativa_SMS==2: continue
                if informativa_SMS==3:
                    Dimensione=struct.unpack('>I',IDENTICO_VALORE(client,7)[3:])[0]; IDENTICO_VALORE(client,Dimensione); continue
                assert informativa_SMS==0,informativa_SMS
                elencoDeiRettangoli=struct.unpack('>H',IDENTICO_VALORE(client,3)[1:])[0]
                for _ in range(elencoDeiRettangoli):
                    coordinata_x,Y_coordinata,larghezzaRichiesta,richiesto_altezza_VALORE,set_di_caratteri=struct.unpack('>HHHHi',IDENTICO_VALORE(client,12)); assert set_di_caratteri==0,set_di_caratteri
                    elencoDeiPixel=IDENTICO_VALORE(client,larghezzaRichiesta*richiesto_altezza_VALORE*4)
                    for ordinaleInterno in range(richiesto_altezza_VALORE):
                        for indiceOrdinale in range(larghezzaRichiesta):
                            indirizzoDiOrigine=(ordinaleInterno*larghezzaRichiesta+indiceOrdinale)*4; meta_e_mail=((Y_coordinata+ordinaleInterno)*640+coordinata_x+indiceOrdinale)*3
                            coloreRGB[meta_e_mail:meta_e_mail+3]=bytes((elencoDeiPixel[indirizzoDiOrigine+2],elencoDeiPixel[indirizzoDiOrigine+1],elencoDeiPixel[indirizzoDiOrigine]))
                    vociGiàViste=True
            assert coloreRGB[(48*640+12)*3:(48*640+12)*3+3]==bytes((32,80,144))
            (output/'vnc-terminal.ppm').write_bytes(b'P6\n640 480\n255\n'+coloreRGB)
            from PIL import Image
            Image.frombytes('RGB',(640,480),bytes(coloreRGB)).save(str(output/'vnc-terminal.png'))
            SCARTO_VALORE=len(trascrizione)
            valoreDelTastoPremuto(0xffe3); valoreDelTastoPremuto(0xffe1); valoreDelTastoPremuto(ord('t')); valoreDelTastoPremuto(ord('t'),False); valoreDelTastoPremuto(0xffe1,False); valoreDelTastoPremuto(0xffe3,False)
            finoAlLimite(b'TERMINAL FOCUS 2',SCARTO_VALORE)
            SCARTO_VALORE=len(trascrizione); carattereInserito('echo SECOND_VNC_WINDOW\n'); finoAlLimite(b'\r\nSECOND_VNC_WINDOW\r\n',SCARTO_VALORE)
            SCARTO_VALORE=len(trascrizione); client.sendall(struct.pack('>BBHH',5,1,576,81)); client.sendall(struct.pack('>BBHH',5,0,576,81)); finoAlLimite(b'TERMINAL FOCUS 1',SCARTO_VALORE)
            SCARTO_VALORE=len(trascrizione); carattereInserito('python -c \'print("x"*9000)\'\n'); finoAlLimite(b'\r\njkoros-native> ',SCARTO_VALORE)
            assert len(trascrizione)-SCARTO_VALORE>8192,'exercise output longer than bridge status buffer'
            SCARTO_VALORE=len(trascrizione); client.sendall(struct.pack('>BBHH',5,1,560,63)); client.sendall(struct.pack('>BBHH',5,0,560,63)); finoAlLimite(b'TERMINAL FOCUS 1',SCARTO_VALORE)
            SCARTO_VALORE=len(trascrizione); client.sendall(struct.pack('>BBHH',5,1,80,16)); client.sendall(struct.pack('>BBHH',5,0,80,16)); finoAlLimite(b'TERMINAL FOCUS 1',SCARTO_VALORE)
            SCARTO_VALORE=len(trascrizione); carattereInserito('echo REOPENED_VNC_WINDOW\n'); finoAlLimite(b'\r\nREOPENED_VNC_WINDOW\r\n',SCARTO_VALORE)
            SCARTO_VALORE=len(trascrizione); carattereInserito('gui\n'); finoAlLimite(b'GUI READY:',SCARTO_VALORE)
            SCARTO_VALORE=len(trascrizione); client.sendall(struct.pack('>BBHH',5,1,80,332)); client.sendall(struct.pack('>BBHH',5,0,80,332)); finoAlLimite(b'TERMINAL READY',SCARTO_VALORE)
            convalida_Report.update(passed=True,checks=['RFB 3.8 handshake and actual 640x480 raw framebuffer','F9, Shift+Space and Hangul toggle: ASCII two-set keys compose Korean in shell and vi','compound vowels/finals, resyllabification and composition Backspace','help ko lists implemented shortcuts','Unicode Hangul/emoji keysyms -> guest shell','Ctrl modifiers and explicit clipboard paste; no clipboard auto-execution','Ctrl+Shift+T creates second native terminal, mouse X closes it','mouse close after 9 KiB output, desktop new-terminal button and legacy launcher button'])
        print('PASS: actual VNC keyboard/Unicode/paste/mouse/framebuffer -> native terminal')
    finally:
        if Processi.poll() is None:
            Processi.terminate()
            try: Processi.wait(timeout=8)
            except subprocess.TimeoutExpired: Processi.kill(); Processi.wait()
        monitorDiDisponibilità.close(); Processi.stdout.close()
        (output/'serial.log').write_bytes(trascrizione)
        (output/'report.json').write_text(json.dumps(convalida_Report,indent=2)+'\n')


if __name__=='__main__': avvia()
