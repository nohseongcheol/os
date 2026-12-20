#!/usr/bin/env python3
"""Actual EL0 vi, independently preserved terminal sessions and process snapshots."""
import hashlib,json,re,selectors,socket,subprocess,tempfile,time
from pathlib import Path
from Executa_ordre import Project_rel,Ordre

def Executa_2():
    destinació_VALOR_càrrec=Project_rel/'build/verification/windows';destinació_VALOR_càrrec.mkdir(parents=True,exist_ok=True)
    validació_informe={'passed':False,'linux_loaded':False,'kernel_sha256':hashlib.sha256((Project_rel/'build/kernel8.img').read_bytes()).hexdigest()};LOG_fila=bytearray()
    with tempfile.TemporaryDirectory(prefix='native-windows-') as 작업경로:
        모의제어접속=Path(작업경로)/'qmp.sock'
        dades_càrrec=subprocess.Popen(Ordre()+['-display','none','-monitor','none','-serial','stdio','-qmp','unix:{},server=on,wait=off'.format(모의제어접속)],stdin=subprocess.PIPE,stdout=subprocess.PIPE,stderr=subprocess.STDOUT,bufsize=0)
        선택기=selectors.DefaultSelector();선택기.register(dades_càrrec.stdout,selectors.EVENT_READ)
        def control_incidència(초단위=.1):
            for 누름값,_ in 선택기.select(초단위):
                SEGON_VALOR=누름값.fileobj.read(65536)
                if SEGON_VALOR:LOG_fila.extend(SEGON_VALOR)
            assert b'PANIC:' not in LOG_fila and b'HALTED' not in LOG_fila,LOG_fila[-2048:]
        def 기다리기(확인표시,현재위치,초단위=50):
            finalitzar_DESPLAÇAMENT=time.monotonic()+초단위
            while 확인표시 not in LOG_fila[현재위치:]:
                if time.monotonic()>finalitzar_DESPLAÇAMENT or dades_càrrec.poll() is not None:raise AssertionError(LOG_fila[현재위치:].decode('utf-8','replace'))
                control_incidència()
            return bytes(LOG_fila[현재위치:])
        def enviar(SEGON_VALOR,확인표시=b'jkoros-native> '):
            현재위치=len(LOG_fila);dades_càrrec.stdin.write(SEGON_VALOR);dades_càrrec.stdin.flush();return 기다리기(확인표시,현재위치)
        def shell(cadena_dades):return enviar((cadena_dades+'; echo __DONE__').encode()+b'\n',b'\r\n__DONE__\r\n')
        def drecera_VALOR(셋째순번):return bytes([30,2,셋째순번,0,0,0,0])
        def clic_botó(X_coordenada,Y_coordenada):return bytes([30,1,1,X_coordenada&255,X_coordenada>>8,Y_coordenada&255,Y_coordenada>>8,30,1,0,X_coordenada&255,X_coordenada>>8,Y_coordenada&255,Y_coordenada>>8])
        def ordre_MODA():
            dades_càrrec.stdin.write(b'\x1b');dades_càrrec.stdin.flush();finalitzar_DESPLAÇAMENT=time.monotonic()+.2
            while time.monotonic()<finalitzar_DESPLAÇAMENT:control_incidència(.03)
        try:
            기다리기(b'jkoros-native> ',0)
            shell('terminal');control_incidència(.3)
            shell('mkdir first; cd first; export NAME=one')
            enviar('vi primer.py\n'.encode(),b'NORMAL')
            enviar('i값 = 21\nprint(VALOR * 2)\n'.encode(),b'INSERT')
            # A live editor survives the old two-second deadline and can be suspended.
            finalitzar_DESPLAÇAMENT=time.monotonic()+3
            while time.monotonic()<finalitzar_DESPLAÇAMENT:control_incidència(.1)
            enviar(drecera_VALOR(1),b'TERMINAL FOCUS 2');control_incidència(.2)
            assert b'/\r\n' in shell('pwd')
            shell('export NAME=two')
            enviar('vi segon.txt\n'.encode(),b'NORMAL')
            enviar('i두 번째 Finestra\n'.encode(),b'INSERT')
            enviar(clic_botó(180,12),b'TERMINAL FOCUS 1');control_incidència(.2)
            ordre_MODA();enviar(b':wq\r')
            assert b'one:/first' in shell('echo "$NAME:$PWD"')
            assert 'VALOR = 21\r\nprint(VALOR * 2)'.encode() in shell('cat primer.py')
            RESULTAT=shell('python primer.py');assert b'42\r\n' in RESULTAT,RESULTAT
            # Close the first shell with its actual title-bar X; second editor resumes.
            enviar(clic_botó(560,63),b'TERMINAL FOCUS 2');control_incidència(.2)
            ordre_MODA();enviar(b':wq\r')
            assert b'two:/' in shell('echo "$NAME:$PWD"')
            assert '두 번째 Finestra'.encode() in shell('cat segon.txt')
            # Edit persisted text, undo, refuse an unsaved quit, then explicitly discard.
            enviar('vi segon.txt\n'.encode(),b'NORMAL');enviar(b'xu',b'NORMAL')
            enviar(b'iX',b'INSERT');ordre_MODA();enviar(b':q\r',b'Unsaved')
            enviar(b':q!\r');assert '두 번째 Finestra'.encode() in shell('cat segon.txt')
            enviar(drecera_VALOR(1),b'TERMINAL FOCUS 1');control_incidència(.2)
            enviar(drecera_VALOR(1),b'TERMINAL FOCUS 3');control_incidència(.2)
            enviar(drecera_VALOR(1),b'TERMINAL FOCUS 4');control_incidència(.2)
            # Drag the fourth terminal, then close a running editor with unsaved text.
            dades_càrrec.stdin.write(bytes([30,1,1,200,0,116,0,30,1,1,170,0,96,0,30,1,0,170,0,96,0]));dades_càrrec.stdin.flush()
            shell('echo DRAGGED_OK')
            enviar('vi 버릴문서.txt\n'.encode(),b'NORMAL')
            enviar('i저장하지 않은 dades'.encode(),b'INSERT')
            enviar(clic_botó(578,97),b'TERMINAL FOCUS 3');control_incidència(.2)
            assert '버릴문서.txt'.encode() not in shell('ls')
            enviar(drecera_VALOR(1),b'TERMINAL FOCUS 4');control_incidència(.2)
            shell('echo REUSED_WINDOW_OK')
            Completades_quantitat=LOG_fila.rfind(b'\r\n__DONE__\r\n')+len(b'\r\n__DONE__\r\n')
            기다리기(b'jkoros-native> ',Completades_quantitat)
            # UART completion precedes the next QEMU display refresh.
            finalitzar_DESPLAÇAMENT=time.monotonic()+.3
            while time.monotonic()<finalitzar_DESPLAÇAMENT:control_incidència(.05)
            with socket.socket(socket.AF_UNIX) as codi_de_caràcter:
                codi_de_caràcter.settimeout(10);codi_de_caràcter.connect(str(모의제어접속))
                with codi_de_caràcter.makefile('rwb') as arxiu_introducció:
                    json.loads(arxiu_introducció.readline())
                    for sol_licitud_VALOR in ({'execute':'qmp_capabilities'},{'execute':'screendump','arguments':{'filename':str(destinació_VALOR_càrrec/'four-terminals.png'),'format':'png'}}):
                        arxiu_introducció.write((json.dumps(sol_licitud_VALOR)+'\n').encode());arxiu_introducció.flush()
                        while True:
                            반환값=json.loads(arxiu_introducció.readline())
                            if 'error' in 반환값:raise AssertionError(반환값)
                            if 'return' in 반환값:break
            from PIL import Image
            화소들=Image.open(str(destinació_VALOR_càrrec/'four-terminals.png')).convert('RGB')
            for coordenada_enllaçar,색상 in [((12,48),(56,68,96)),((590,66),(56,68,96)),((44,84),(56,68,96)),((60,102),(32,80,144))]:
                assert 화소들.getpixel(coordenada_enllaçar)==색상,(coordenada_enllaçar,화소들.getpixel(coordenada_enllaçar))
            shell('echo FOUR_WINDOWS_OK')
            validació_informe.update(passed=True,checks=['EL0 UTF-8 vi create/save/edit/undo/unsaved quit/discard','interactive editor survives 3 seconds','two suspended vi instances preserve memory/registers and independent cwd/env','dragged title-bar X terminates unsaved vi, frees process, and permits window reuse','four native terminal windows','Korean Python identifiers compile and run after vi save'])
            print('PASS: native four-window desktop, independent shells, suspended EL0 vi, Korean coding')
        finally:
            if dades_càrrec.poll() is None:dades_càrrec.terminate()
            try:dades_càrrec.wait(timeout=5)
            except subprocess.TimeoutExpired:dades_càrrec.kill();dades_càrrec.wait()
            선택기.close();dades_càrrec.stdin.close();dades_càrrec.stdout.close();(destinació_VALOR_càrrec/'serial.log').write_bytes(LOG_fila);(destinació_VALOR_càrrec/'report.json').write_text(json.dumps(validació_informe,ensure_ascii=False,indent=2)+'\n')
if __name__=='__main__':Executa_2()
