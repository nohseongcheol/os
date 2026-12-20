#!/usr/bin/env python3
"""자체 커널의 셸, 프로세스 입출력, Unicode GUI 터미널을 실제 raspi4b에서 시험."""
import hashlib
import json
from pathlib import Path
import re
import selectors
import socket
import subprocess
import tempfile
import time
from 실행 import 기준, Comanda


def Executar_2():
    출력결과 = 기준 / 'build/verification/shell'; 출력결과.mkdir(parents=True, exist_ok=True)
    검증기록 = {'passed': False, 'linux_loaded': False, 'checks': [], 'kernel_sha256': hashlib.sha256((기준 / 'build/kernel8.img').read_bytes()).hexdigest()}
    대화기록 = bytearray()
    with tempfile.TemporaryDirectory(prefix='native-shell-') as 작업경로:
        모의제어접속 = Path(작업경로) / 'qmp.sock'
        Processus = subprocess.Popen(Comanda()+['-display','none','-monitor','none','-serial','stdio','-qmp','unix:{},server=on,wait=off'.format(모의제어접속)],stdin=subprocess.PIPE,stdout=subprocess.PIPE,stderr=subprocess.STDOUT,bufsize=0)
        준비살피미=selectors.DefaultSelector(); 준비살피미.register(Processus.stdout,selectors.EVENT_READ)
        def 수신하기(확인표시, 시간제한=45):
            자료=bytearray(); 끝위치=time.monotonic()+시간제한
            while 확인표시 not in 자료:
                if time.monotonic()>끝위치 or Processus.poll() is not None: raise AssertionError('UART timeout/exit: '+자료.decode('utf-8','replace'))
                for 누름값,_ in 준비살피미.select(.1):
                    조각=누름값.fileobj.read(4096)
                    if 조각: 자료.extend(조각); 대화기록.extend(조각)
                if b'PANIC:' in 자료 or b'FAIL ' in 자료: raise AssertionError(자료)
            return 자료.decode('utf-8','replace').replace('\r\n','\n')
        def Mandar(자료, 확인표시=b'jkoros-native> '):
            Processus.stdin.write(자료); Processus.stdin.flush(); return 수신하기(확인표시)
        def 셸(Linha, *예상결과):
            resultat=Mandar(Linha.encode()+b'\n')
            for Valor in 예상결과: assert Valor in resultat, (Linha,Valor,resultat)
            return resultat
        def Fichièr(Nom):
            Tèxte=셸('hex '+Nom,'HEX BEGIN','HEX END'); 찾은결과=re.search(r'HEX BEGIN (\d+)\n(.*?)HEX END',Tèxte,re.S)
            자료=bytes.fromhex(''.join(찾은결과.group(2).split())); assert len(자료)==int(찾은결과.group(1)); return 자료
        try:
            수신하기(b'jkoros-native> ')
            셸('mkdir 작업; cd 작업; pwd','/작업')
            셸('mkdir 하위; echo "한글 자료 😀" > 인사.txt')
            assert Fichièr('인사.txt')=='한글 자료 😀\n'.encode()
            셸('cp 인사.txt Copiar.txt; mv Copiar.txt 하위/옮김.txt; cat 하위/옮김.txt','한글 자료 😀')
            셸('cd 하위; cat ../인사.txt; cat /작업/인사.txt; pwd','한글 자료 😀','/작업/하위')
            셸('cd ..; rmdir 하위; echo $?','1\n')
            셸('rm 하위/옮김.txt; rmdir 하위; touch 빈파일; wc -c 빈파일','0\n')
            셸('cp 인사.txt 인사.txt; echo $?','1\n'); assert Fichièr('인사.txt')=='한글 자료 😀\n'.encode()
            셸('export 인사=누리; echo "$인사:${PWD}"; false && echo BAD || echo GOOD','누리:/작업','GOOD')
            assert b'BAD\n' not in Fichièr('인사.txt')
            셸("echo '$인사' > 리터럴; echo $인사 >> 리터럴")
            assert Fichièr('리터럴')=='$인사\n누리\n'.encode()
            셸('echo one > 문장; echo two >> 문장; echo three >> 문장')
            셸('cat < 문장 | grep t | tee 추림 | wc -l','2\n'); assert Fichièr('추림')==b'two\nthree\n'
            셸('head -n 1 문장 > 앞; tail -n 1 문장 > 뒤'); assert Fichièr('앞')==b'one\n'; assert Fichièr('뒤')==b'three\n'
            셸('grep absent 문장; echo $?','1\n')
            셸('echo untouched > Protegir')
            셸('echo destroyed > Protegir |','명령이 빠졌습니다'); assert Fichièr('Protegir')==b'untouched\n'
            셸('echo "oops','따옴표가 닫히지 않았습니다')
            셸('echo bad &','뒤에서 실행하는 작업은 지원하지 않습니다')
            셸('echo bad 2> Protegir','번호를 지정한 Fichièr 서술자 입출력 전환'); assert Fichièr('Protegir')==b'untouched\n'
            셸('rm 빈파일 리터럴 문장 추림 앞 뒤 Protegir')
            검증기록['checks'].append('directories/relative and absolute paths/cp/mv/unlink/rmdir/variables/conditions/redirects/pipes/filters/errors')
            # EL0 stdout reaches pipeline, without the shell exit marker leaking into data.
            셸("python -c 'print(123)' | wc -c",'4\n')
            셸("python -c 'print(456)' > Programa.txt"); assert Fichièr('Programa.txt')==b'456\n'
            셸("echo input | python -c 'import jkoros; print(jkoros.stdin(64)); print(jkoros.stdin(64))'", "b'input\\n'", "b''")
            셸("python -c 'import jkoros; print(jkoros.stdin(64)); print(jkoros.stdin(64))' < Programa.txt", "b'456\\n'", "b''")
            셸("python -c 'print(\"x\"*17000)' | wc -c", 'ERROR -28')
            셸('echo recovered | wc -c','10\n')
            셸("python -c 'import jkoros; print(jkoros.read("+'"/작업/Programa.txt"'+"))'",'456','exit 0')
            셸('cd /; javac Hello.java','Compiled:','exit 0')
            셸('java Hello > /작업/Java.txt'); assert '안녕하세요'.encode() in Fichièr('/작업/Java.txt')
            셸('cd 작업; echo "echo script > 실행결과" > Comanda.sh; echo "false || echo recovered >> 실행결과" >> Comanda.sh; sh Comanda.sh')
            assert Fichièr('실행결과')==b'script\nrecovered\n'
            셸('rm 실행결과; echo "exit 7" > 종료.sh; sh 종료.sh; echo $?','7\n')
            셸('rm 종료.sh Comanda.sh Programa.txt Java.txt 인사.txt; cd /; rmdir 작업')
            검증기록['checks'].append('EL0 Python/Java stdout routing and absolute VFS paths; script execution and exit status')
            셸('echo history-proof','history-proof')
            resultat=Mandar(b'\x1b[A\n',b'\r\nhistory-proof\r\njkoros-native> '); assert resultat.count('history-proof')>=2, resultat
            Mandar(b'echo eraseX\x7f\n',b'\r\nerase\r\njkoros-native> ')
            resultat=Mandar(b'echo ac\x1b[Db\n',b'\r\nabc\r\njkoros-native> '); assert '\nabc\n' in resultat, resultat
            resultat=Mandar(b'ec\tcomplete\n',b'\r\ncomplete\r\njkoros-native> '); assert '\ncomplete\n' in resultat,resultat
            resultat=Mandar('echo 한글X'.encode()+b'\x7f\n', '\r\n한글\r\njkoros-native> '.encode()); assert '\n한글\n' in resultat,resultat
            긴글='한글'*50
            resultat=Mandar(('echo '+긴글+'X').encode()+b'\x7f\x01\x05\n', ('\r\n'+긴글+'\r\njkoros-native> ').encode()); assert '\n'+긴글+'\n' in resultat
            셸('terminal','TERMINAL READY')
            셸('clear')
            셸('echo "한글 Terminal ABC xyz 012 😀"','한글 Terminal ABC xyz 012 😀')
            with socket.socket(socket.AF_UNIX) as 접속자:
                접속자.settimeout(10); 접속자.connect(str(모의제어접속))
                with 접속자.makefile('rwb') as 흐름:
                    json.loads(흐름.readline())
                    def 호출(Nom,인수배열=None):
                        통신문={'execute':Nom}
                        if 인수배열: 통신문['arguments']=인수배열
                        흐름.write((json.dumps(통신문)+'\n').encode()); 흐름.flush()
                        while True:
                            응답=json.loads(흐름.readline())
                            if 'error' in 응답: raise AssertionError(응답)
                            if 'return' in 응답: return 응답['return']
                    호출('qmp_capabilities')
                    실행영상=출력결과/'terminal.ppm'; 호출('screendump',{'filename':str(실행영상),'format':'ppm'})
                    호출('screendump',{'filename':str(출력결과/'terminal.png'),'format':'png'})
                    자료=실행영상.read_bytes().split(b'\n',3)[3]
                    def pixèl(가로좌표,세로좌표): return tuple(자료[(세로좌표*640+가로좌표)*3:(세로좌표*640+가로좌표)*3+3])
                    assert pixèl(12,48)==(32,80,144),pixèl(12,48)
                    assert len(set(pixèl(가로좌표,세로좌표) for 세로좌표 in range(100,116) for 가로좌표 in range(24,56)))>1,'Hangul glyphs missing'
                    셸('python -c \'print("GUI PROCESS OUTPUT")\'','GUI PROCESS OUTPUT','exit 0')
                    셸("python -c 'import jkoros; jkoros.rect(0,0,640,480,0)'", 'exit 0')
                    호출('screendump',{'filename':str(실행영상),'format':'ppm'})
                    복원자료=실행영상.read_bytes().split(b'\n',3)[3]
                    assert tuple(복원자료[(48*640+12)*3:(48*640+12)*3+3])==(32,80,144),'terminal frame not restored after graphics program'
                    셸('echo test > visible.txt; cat visible.txt','test')
                    for 순번 in range(27): 셸('echo scroll-'+str(순번),'scroll-'+str(순번))
                    Mandar(b'\x1b[5~\x1b[6~\n')
                    호출('screendump',{'filename':str(출력결과/'terminal-scroll.png'),'format':'png'})
                    resultat=Mandar(b'\x1b[24~\n',b'jkoros-native> '); assert 'TERMINAL CLOSED' in resultat,resultat
                    셸('rm visible.txt')
                    호출('quit')
            Processus.wait(timeout=5)
            검증기록['checks'].append('history/arrows/UTF-8 deletion/completion/terminal open/close/scrollback/Hangul framebuffer pixels/EL0 GUI output')
            검증기록['passed']=True; print('PASS: native shell, directories, redirects/pipelines, scripts, editor, Unicode terminal')
        finally:
            if Processus.poll() is None:
                Processus.terminate()
                try: Processus.wait(timeout=5)
                except subprocess.TimeoutExpired: Processus.kill(); Processus.wait()
            준비살피미.close(); Processus.stdin.close(); Processus.stdout.close()
            (출력결과/'serial.log').write_bytes(대화기록)
            (출력결과/'report.json').write_text(json.dumps(검증기록,ensure_ascii=False,indent=2)+'\n')


if __name__=='__main__': Executar_2()
