#!/usr/bin/env python3
"""nativo 커널의 Shell, 프로세스 I_O, Unicode GUI 터미널을 effettivo_dati raspi4b에서 prove."""
import hashlib
import json
from pathlib import Path
import re
import selectors
import socket
import subprocess
import tempfile
import time
from Esegui_comando import azione_radice, comando


def avvia():
    output = azione_radice / 'build/verification/shell'; output.mkdir(parents=True, exist_ok=True)
    convalida_Report = {'passed': False, 'linux_loaded': False, 'checks': [], 'kernel_sha256': hashlib.sha256((azione_radice / 'build/kernel8.img').read_bytes()).hexdigest()}
    trascrizione = bytearray()
    with tempfile.TemporaryDirectory(prefix='native-shell-') as percorsoDiLavoro:
        connessioneDiControlloSimulata = Path(percorsoDiLavoro) / 'qmp.sock'
        Processi = subprocess.Popen(comando()+['-display','none','-monitor','none','-serial','stdio','-qmp','unix:{},server=on,wait=off'.format(connessioneDiControlloSimulata)],stdin=subprocess.PIPE,stdout=subprocess.PIPE,stderr=subprocess.STDOUT,bufsize=0)
        monitorDiDisponibilità=selectors.DefaultSelector(); monitorDiDisponibilità.register(Processi.stdout,selectors.EVENT_READ)
        def ricevere_documento(marcatore, esecuzione_TIMEOUT=45):
            dati=bytearray(); chiudere_SCARTO=time.monotonic()+esecuzione_TIMEOUT
            while marcatore not in dati:
                if time.monotonic()>chiudere_SCARTO or Processi.poll() is not None: raise AssertionError('UART timeout/exit: '+dati.decode('utf-8','replace'))
                for valoreDelTastoPremuto,_ in monitorDiDisponibilità.select(.1):
                    blocco_VALORE_652d4b53=valoreDelTastoPremuto.fileobj.read(4096)
                    if blocco_VALORE_652d4b53: dati.extend(blocco_VALORE_652d4b53); trascrizione.extend(blocco_VALORE_652d4b53)
                if b'PANIC:' in dati or b'FAIL ' in dati: raise AssertionError(dati)
            return dati.decode('utf-8','replace').replace('\r\n','\n')
        def inviare(dati, marcatore=b'jkoros-native> '):
            Processi.stdin.write(dati); Processi.stdin.flush(); return ricevere_documento(marcatore)
        def Shell(riga_di_ingresso, *risultatoAtteso):
            risultato=inviare(riga_di_ingresso.encode()+b'\n')
            for VALORE in risultatoAtteso: assert VALORE in risultato, (riga_di_ingresso,VALORE,risultato)
            return risultato
        def file(Nome):
            testo=Shell('hex '+Nome,'HEX BEGIN','HEX END'); Cerca_KR=re.search(r'HEX BEGIN (\d+)\n(.*?)HEX END',testo,re.S)
            dati=bytes.fromhex(''.join(Cerca_KR.group(2).split())); assert len(dati)==int(Cerca_KR.group(1)); return dati
        try:
            ricevere_documento(b'jkoros-native> ')
            Shell('mkdir Attività; cd Attività; pwd','/Attività')
            Shell('mkdir 하위; echo "한글 dati 😀" > messaggio_di_saluto_ae353e94.txt')
            assert file('messaggio_di_saluto_ae353e94.txt')=='한글 dati 😀\n'.encode()
            Shell('cp messaggio_di_saluto_ae353e94.txt copiare_VALORE.txt; mv copiare_VALORE.txt 하위/옮김.txt; cat 하위/옮김.txt','한글 dati 😀')
            Shell('cd 하위; cat ../messaggio_di_saluto_ae353e94.txt; cat /Attività/messaggio_di_saluto_ae353e94.txt; pwd','한글 dati 😀','/Attività/하위')
            Shell('cd ..; rmdir 하위; echo $?','1\n')
            Shell('rm 하위/옮김.txt; rmdir 하위; touch 빈파일; wc -c 빈파일','0\n')
            Shell('cp messaggio_di_saluto_ae353e94.txt messaggio_di_saluto_ae353e94.txt; echo $?','1\n'); assert file('messaggio_di_saluto_ae353e94.txt')=='한글 dati 😀\n'.encode()
            Shell('export messaggio_di_saluto_ae353e94=누리; echo "$인사:${PWD}"; false && echo BAD || echo GOOD','누리:/Attività','GOOD')
            assert b'BAD\n' not in file('messaggio_di_saluto_ae353e94.txt')
            Shell("echo '$인사' > 리터럴; echo $인사 >> 리터럴")
            assert file('리터럴')=='$인사\n누리\n'.encode()
            Shell('echo one > istruzione_VALORE; echo two >> istruzione_VALORE; echo three >> istruzione_VALORE')
            Shell('cat < istruzione_VALORE | grep t | tee 추림 | wc -l','2\n'); assert file('추림')==b'two\nthree\n'
            Shell('head -n 1 istruzione_VALORE > frontale_VALORE; tail -n 1 istruzione_VALORE > BACK_VALORE'); assert file('앞')==b'one\n'; assert file('뒤')==b'three\n'
            Shell('grep absent istruzione_VALORE; echo $?','1\n')
            Shell('echo untouched > proteggere_VALORE')
            Shell('echo destroyed > proteggere_VALORE |','명령이 빠졌습니다'); assert file('proteggere_VALORE')==b'untouched\n'
            Shell('echo "oops','따옴표가 닫히지 않았습니다')
            Shell('echo bad &','뒤에서 실행하는 작업은 지원하지 않습니다')
            Shell('echo bad 2> proteggere_VALORE','번호를 지정한 file descrittore_voce I_O SWITCH_MODA'); assert file('proteggere_VALORE')==b'untouched\n'
            Shell('rm 빈파일 리터럴 istruzione_VALORE 추림 frontale_VALORE BACK_VALORE proteggere_VALORE')
            convalida_Report['checks'].append('directories/relative and absolute paths/cp/mv/unlink/rmdir/variables/conditions/redirects/pipes/filters/errors')
            # EL0 stdout reaches pipeline, without the shell exit marker leaking into data.
            Shell("python -c 'print(123)' | wc -c",'4\n')
            Shell("python -c 'print(456)' > app_f5044b9b.txt"); assert file('app_f5044b9b.txt')==b'456\n'
            Shell("echo input | python -c 'import jkoros; print(jkoros.stdin(64)); print(jkoros.stdin(64))'", "b'input\\n'", "b''")
            Shell("python -c 'import jkoros; print(jkoros.stdin(64)); print(jkoros.stdin(64))' < app_f5044b9b.txt", "b'456\\n'", "b''")
            Shell("python -c 'print(\"x\"*17000)' | wc -c", 'errore -28')
            Shell('echo recovered | wc -c','10\n')
            Shell("python -c 'import jkoros; print(jkoros.read("+'"/Attività/app_f5044b9b.txt"'+"))'",'456','exit 0')
            Shell('cd /; javac Hello.java','Compiled:','exit 0')
            Shell('java Hello > /Attività/Java.txt'); assert '안녕하세요'.encode() in file('/Attività/Java.txt')
            Shell('cd Attività; echo "echo script > esecuzione_KR" > comando.sh; echo "false || echo recovered >> esecuzione_KR" >> comando.sh; sh comando.sh')
            assert file('esecuzione_KR')==b'script\nrecovered\n'
            Shell('rm esecuzione_KR; echo "exit 7" > Esci_app.sh; sh Esci_app.sh; echo $?','7\n')
            Shell('rm Esci_app.sh comando.sh app_f5044b9b.txt Java.txt messaggio_di_saluto_ae353e94.txt; cd /; rmdir Attività')
            convalida_Report['checks'].append('EL0 Python/Java stdout routing and absolute VFS paths; script execution and exit status')
            Shell('echo history-proof','history-proof')
            risultato=inviare(b'\x1b[A\n',b'\r\nhistory-proof\r\njkoros-native> '); assert risultato.count('history-proof')>=2, risultato
            inviare(b'echo eraseX\x7f\n',b'\r\nerase\r\njkoros-native> ')
            risultato=inviare(b'echo ac\x1b[Db\n',b'\r\nabc\r\njkoros-native> '); assert '\nabc\n' in risultato, risultato
            risultato=inviare(b'ec\tcomplete\n',b'\r\ncomplete\r\njkoros-native> '); assert '\ncomplete\n' in risultato,risultato
            risultato=inviare('echo 한글X'.encode()+b'\x7f\n', '\r\n한글\r\njkoros-native> '.encode()); assert '\n한글\n' in risultato,risultato
            testoLungo='한글'*50
            risultato=inviare(('echo '+testoLungo+'X').encode()+b'\x7f\x01\x05\n', ('\r\n'+testoLungo+'\r\njkoros-native> ').encode()); assert '\n'+testoLungo+'\n' in risultato
            Shell('terminal','TERMINAL READY')
            Shell('clear')
            Shell('echo "한글 terminale ABC xyz 012 😀"','한글 terminale ABC xyz 012 😀')
            with socket.socket(socket.AF_UNIX) as client:
                client.settimeout(10); client.connect(str(connessioneDiControlloSimulata))
                with client.makefile('rwb') as Stream_VALORE:
                    json.loads(Stream_VALORE.readline())
                    def invocaRoutine(Nome,argomento_array=None):
                        rete_documento={'execute':Nome}
                        if argomento_array: rete_documento['arguments']=argomento_array
                        Stream_VALORE.write((json.dumps(rete_documento)+'\n').encode()); Stream_VALORE.flush()
                        while True:
                            replica=json.loads(Stream_VALORE.readline())
                            if 'error' in replica: raise AssertionError(replica)
                            if 'return' in replica: return replica['return']
                    invocaRoutine('qmp_capabilities')
                    foto=output/'terminal.ppm'; invocaRoutine('screendump',{'filename':str(foto),'format':'ppm'})
                    invocaRoutine('screendump',{'filename':str(output/'terminal.png'),'format':'png'})
                    dati=foto.read_bytes().split(b'\n',3)[3]
                    def pixel(coordinata_x,Y_coordinata): return tuple(dati[(Y_coordinata*640+coordinata_x)*3:(Y_coordinata*640+coordinata_x)*3+3])
                    assert pixel(12,48)==(32,80,144),pixel(12,48)
                    assert len(set(pixel(coordinata_x,Y_coordinata) for Y_coordinata in range(100,116) for coordinata_x in range(24,56)))>1,'Hangul glyphs missing'
                    Shell('python -c \'print("GUI PROCESS OUTPUT")\'','GUI PROCESS OUTPUT','exit 0')
                    Shell("python -c 'import jkoros; jkoros.rect(0,0,640,480,0)'", 'exit 0')
                    invocaRoutine('screendump',{'filename':str(foto),'format':'ppm'})
                    datiRipristinati=foto.read_bytes().split(b'\n',3)[3]
                    assert tuple(datiRipristinati[(48*640+12)*3:(48*640+12)*3+3])==(32,80,144),'terminal frame not restored after graphics program'
                    Shell('echo test > visible.txt; cat visible.txt','test')
                    for indiceOrdinale in range(27): Shell('echo scroll-'+str(indiceOrdinale),'scroll-'+str(indiceOrdinale))
                    inviare(b'\x1b[5~\x1b[6~\n')
                    invocaRoutine('screendump',{'filename':str(output/'terminal-scroll.png'),'format':'png'})
                    risultato=inviare(b'\x1b[24~\n',b'jkoros-native> '); assert 'TERMINAL CLOSED' in risultato,risultato
                    Shell('rm visible.txt')
                    invocaRoutine('quit')
            Processi.wait(timeout=5)
            convalida_Report['checks'].append('history/arrows/UTF-8 deletion/completion/terminal open/close/scrollback/Hangul framebuffer pixels/EL0 GUI output')
            convalida_Report['passed']=True; print('PASS: native shell, directories, redirects/pipelines, scripts, editor, Unicode terminal')
        finally:
            if Processi.poll() is None:
                Processi.terminate()
                try: Processi.wait(timeout=5)
                except subprocess.TimeoutExpired: Processi.kill(); Processi.wait()
            monitorDiDisponibilità.close(); Processi.stdin.close(); Processi.stdout.close()
            (output/'serial.log').write_bytes(trascrizione)
            (output/'report.json').write_text(json.dumps(convalida_Report,ensure_ascii=False,indent=2)+'\n')


if __name__=='__main__': avvia()
