#!/usr/bin/env python3
"""real_dados RFB 클라이언트로 QEMU 창의 한글/Chave_VALOR/클립보드/마우스와 tela 전송을 검사한다."""
import hashlib
import json
import re
import selectors
import socket
import struct
import subprocess
import time
from pathlib import Path
from desktop_Exibir import EXATO_VALOR
from Executar_comando import ação_raiz


def iniciar():
    saída=ação_raiz/'build/verification/desktop'; saída.mkdir(parents=True,exist_ok=True)
    Processo=subprocess.Popen(['python3',str(ação_raiz/'ferramentas/desktop_Exibir.py'),'--port','0'],stdout=subprocess.PIPE,stderr=subprocess.STDOUT,bufsize=0)
    monitorDeProntidão=selectors.DefaultSelector(); monitorDeProntidão.register(Processo.stdout,selectors.EVENT_READ)
    transcrição=bytearray(); validação_relatar={'passed':False,'linux_loaded':False,'kernel_sha256':hashlib.sha256((ação_raiz/'build/kernel8.img').read_bytes()).hexdigest()}
    def atéAoLimite(favorito,iniciar=0):
        data_limite_time=time.monotonic()+45
        while favorito not in transcrição[iniciar:]:
            if time.monotonic()>data_limite_time or Processo.poll() is not None: raise AssertionError(transcrição[iniciar:].decode('utf-8','replace'))
            for valorDaTeclaPressionada,_ in monitorDeProntidão.select(.1):
                dados=valorDaTeclaPressionada.fileobj.read(4096)
                if dados: transcrição.extend(dados)
        return bytes(transcrição[iniciar:])
    try:
        atéAoLimite(b'TERMINAL READY')
        número_da_porta=int(re.search(rb'DESKTOP VNC 127.0.0.1:(\d+)',transcrição).group(1))
        with socket.create_connection(('127.0.0.1',número_da_porta),timeout=10) as cliente:
            assert EXATO_VALOR(cliente,12)==b'RFB 003.008\n'; cliente.sendall(b'RFB 003.008\n')
            assert 1 in EXATO_VALOR(cliente,EXATO_VALOR(cliente,1)[0]); cliente.sendall(b'\x01'); assert EXATO_VALOR(cliente,4)==b'\0'*4
            cliente.sendall(b'\x01'); valorInicial=EXATO_VALOR(cliente,24); assert struct.unpack('>HH',valorInicial[:4])==(640,480); EXATO_VALOR(cliente,struct.unpack('>I',valorInicial[20:])[0])
            cliente.sendall(b'\x00\x00\x00\x00'+struct.pack('>BBBBHHHBBB3x',32,24,0,1,255,255,255,16,8,0))
            cliente.sendall(struct.pack('>BBHi',2,0,1,0))
            def valorDaTeclaPressionada(símbolo_VALOR,teclaEmPressão=True): cliente.sendall(struct.pack('>BBHI',4,int(teclaEmPressão),0,símbolo_VALOR))
            def caractereIntroduzido(texto):
                for dados_de_caractere in texto:
                    símbolo=0xff0d if dados_de_caractere=='\n' else ord(dados_de_caractere) if ord(dados_de_caractere)<256 else 0x01000000|ord(dados_de_caractere)
                    valorDaTeclaPressionada(símbolo); valorDaTeclaPressionada(símbolo,False)
            def pressionarTecla(símbolo_VALOR): valorDaTeclaPressionada(símbolo_VALOR); valorDaTeclaPressionada(símbolo_VALOR,False)
            # Start with English keys only, as delivered without a host IME.
            DESLOC_VALOR=len(transcrição); caractereIntroduzido('echo '); pressionarTecla(0xffc6)
            caractereIntroduzido('dkssudgktpdy gksrmf'); pressionarTecla(0xffc6); caractereIntroduzido('\n')
            atéAoLimite('\r\n안녕하세요 한글\r\njkoros-native> '.encode(),DESLOC_VALOR)
            DESLOC_VALOR=len(transcrição); caractereIntroduzido('echo ')
            valorDaTeclaPressionada(0xffe1); pressionarTecla(32); valorDaTeclaPressionada(0xffe1,False)
            caractereIntroduzido('dlfr'); pressionarTecla(0xff08); pressionarTecla(0xff08); caractereIntroduzido('fr')
            pressionarTecla(0xff31); caractereIntroduzido(' EN\n')
            atéAoLimite('\r\n읽 EN\r\njkoros-native> '.encode(),DESLOC_VALOR)
            DESLOC_VALOR=len(transcrição); caractereIntroduzido('echo '); pressionarTecla(0xff31)
            caractereIntroduzido('rhk rkqtk RkRnd'); pressionarTecla(0xff31); caractereIntroduzido('\n')
            atéAoLimite('\r\n과 갑사 까꿍\r\njkoros-native> '.encode(),DESLOC_VALOR)
            # The same composition edits UTF-8 text in the native vi editor.
            DESLOC_VALOR=len(transcrição); caractereIntroduzido('vi EntradaEmHangul.txt\n'); atéAoLimite(b'NORMAL',DESLOC_VALOR)
            caractereIntroduzido('i'); pressionarTecla(0xffc6); caractereIntroduzido('gksrmf dlfr'); pressionarTecla(0xffc6)
            pressionarTecla(0xff1b); caractereIntroduzido(':wq\n'); atéAoLimite(b'jkoros-native> ',DESLOC_VALOR)
            DESLOC_VALOR=len(transcrição); caractereIntroduzido('cat EntradaEmHangul.txt\n')
            atéAoLimite('한글 읽'.encode(),DESLOC_VALOR); atéAoLimite(b'jkoros-native> ',DESLOC_VALOR)
            DESLOC_VALOR=len(transcrição); caractereIntroduzido('help ko\n')
            atéAoLimite('한/zero_operando Chave_VALOR, Shift+Space 또는 F9'.encode(),DESLOC_VALOR); atéAoLimite(b'jkoros-native> ',DESLOC_VALOR)
            DESLOC_VALOR=len(transcrição); caractereIntroduzido('clear\necho "VNC 한글 entrada_VALOR 😀"\n'); atéAoLimite('VNC 한글 entrada_VALOR 😀\r\n'.encode(),DESLOC_VALOR)
            DESLOC_VALOR=len(transcrição); valorDaTeclaPressionada(0xffe3); valorDaTeclaPressionada(ord('u')); valorDaTeclaPressionada(ord('u'),False); valorDaTeclaPressionada(0xffe3,False); caractereIntroduzido('echo CONTROL_OK\n'); atéAoLimite(b'\r\nCONTROL_OK\r\n',DESLOC_VALOR)
            # A shared clipboard is not a paste command. Require explicit Ctrl+Shift+V.
            área_de_transferência_VALOR='echo "colar_VALOR estáConcluído"\n'.encode(); DESLOC_VALOR=len(transcrição)
            cliente.sendall(struct.pack('>B3xI',6,len(área_de_transferência_VALOR))+área_de_transferência_VALOR)
            for Evento,_ in monitorDeProntidão.select(.15):
                bloco_de_dados=Evento.fileobj.read(4096)
                if bloco_de_dados: transcrição.extend(bloco_de_dados)
            assert 'colar_VALOR estáConcluído'.encode() not in transcrição[DESLOC_VALOR:]
            valorDaTeclaPressionada(0xffe3); valorDaTeclaPressionada(0xffe1); valorDaTeclaPressionada(ord('v')); valorDaTeclaPressionada(ord('v'),False); valorDaTeclaPressionada(0xffe1,False); valorDaTeclaPressionada(0xffe3,False)
            # The prompt follows the guest's terminal redraw after command completion.
            atéAoLimite('\r\n붙여넣기 estáConcluído\r\njkoros-native> '.encode(),DESLOC_VALOR)
            cliente.sendall(struct.pack('>BBHHHH',3,0,0,0,640,480))
            corRGB=bytearray(640*480*3); entradasJáVistas=False
            while not entradasJáVistas:
                aviso_SMS=EXATO_VALOR(cliente,1)[0]
                if aviso_SMS==2: continue
                if aviso_SMS==3:
                    Tamanho=struct.unpack('>I',EXATO_VALOR(cliente,7)[3:])[0]; EXATO_VALOR(cliente,Tamanho); continue
                assert aviso_SMS==0,aviso_SMS
                listaDeRetângulos=struct.unpack('>H',EXATO_VALOR(cliente,3)[1:])[0]
                for _ in range(listaDeRetângulos):
                    coordenada_X,Y_coordenada,larguraPedida,solicitado_altura_VALOR,conjunto_de_caracteres=struct.unpack('>HHHHi',EXATO_VALOR(cliente,12)); assert conjunto_de_caracteres==0,conjunto_de_caracteres
                    listaDePixels=EXATO_VALOR(cliente,larguraPedida*solicitado_altura_VALOR*4)
                    for ordinalInterno in range(solicitado_altura_VALOR):
                        for índiceOrdinal in range(larguraPedida):
                            endereçoDeOrigem=(ordinalInterno*larguraPedida+índiceOrdinal)*4; destino_email=((Y_coordenada+ordinalInterno)*640+coordenada_X+índiceOrdinal)*3
                            corRGB[destino_email:destino_email+3]=bytes((listaDePixels[endereçoDeOrigem+2],listaDePixels[endereçoDeOrigem+1],listaDePixels[endereçoDeOrigem]))
                    entradasJáVistas=True
            assert corRGB[(48*640+12)*3:(48*640+12)*3+3]==bytes((32,80,144))
            (saída/'vnc-terminal.ppm').write_bytes(b'P6\n640 480\n255\n'+corRGB)
            from PIL import Image
            Image.frombytes('RGB',(640,480),bytes(corRGB)).save(str(saída/'vnc-terminal.png'))
            DESLOC_VALOR=len(transcrição)
            valorDaTeclaPressionada(0xffe3); valorDaTeclaPressionada(0xffe1); valorDaTeclaPressionada(ord('t')); valorDaTeclaPressionada(ord('t'),False); valorDaTeclaPressionada(0xffe1,False); valorDaTeclaPressionada(0xffe3,False)
            atéAoLimite(b'TERMINAL FOCUS 2',DESLOC_VALOR)
            DESLOC_VALOR=len(transcrição); caractereIntroduzido('echo SECOND_VNC_WINDOW\n'); atéAoLimite(b'\r\nSECOND_VNC_WINDOW\r\n',DESLOC_VALOR)
            DESLOC_VALOR=len(transcrição); cliente.sendall(struct.pack('>BBHH',5,1,576,81)); cliente.sendall(struct.pack('>BBHH',5,0,576,81)); atéAoLimite(b'TERMINAL FOCUS 1',DESLOC_VALOR)
            DESLOC_VALOR=len(transcrição); caractereIntroduzido('python -c \'print("x"*9000)\'\n'); atéAoLimite(b'\r\njkoros-native> ',DESLOC_VALOR)
            assert len(transcrição)-DESLOC_VALOR>8192,'exercise output longer than bridge status buffer'
            DESLOC_VALOR=len(transcrição); cliente.sendall(struct.pack('>BBHH',5,1,560,63)); cliente.sendall(struct.pack('>BBHH',5,0,560,63)); atéAoLimite(b'TERMINAL FOCUS 1',DESLOC_VALOR)
            DESLOC_VALOR=len(transcrição); cliente.sendall(struct.pack('>BBHH',5,1,80,16)); cliente.sendall(struct.pack('>BBHH',5,0,80,16)); atéAoLimite(b'TERMINAL FOCUS 1',DESLOC_VALOR)
            DESLOC_VALOR=len(transcrição); caractereIntroduzido('echo REOPENED_VNC_WINDOW\n'); atéAoLimite(b'\r\nREOPENED_VNC_WINDOW\r\n',DESLOC_VALOR)
            DESLOC_VALOR=len(transcrição); caractereIntroduzido('gui\n'); atéAoLimite(b'GUI READY:',DESLOC_VALOR)
            DESLOC_VALOR=len(transcrição); cliente.sendall(struct.pack('>BBHH',5,1,80,332)); cliente.sendall(struct.pack('>BBHH',5,0,80,332)); atéAoLimite(b'TERMINAL READY',DESLOC_VALOR)
            validação_relatar.update(passed=True,checks=['RFB 3.8 handshake and actual 640x480 raw framebuffer','F9, Shift+Space and Hangul toggle: ASCII two-set keys compose Korean in shell and vi','compound vowels/finals, resyllabification and composition Backspace','help ko lists implemented shortcuts','Unicode Hangul/emoji keysyms -> guest shell','Ctrl modifiers and explicit clipboard paste; no clipboard auto-execution','Ctrl+Shift+T creates second native terminal, mouse X closes it','mouse close after 9 KiB output, desktop new-terminal button and legacy launcher button'])
        print('PASS: actual VNC keyboard/Unicode/paste/mouse/framebuffer -> native terminal')
    finally:
        if Processo.poll() is None:
            Processo.terminate()
            try: Processo.wait(timeout=8)
            except subprocess.TimeoutExpired: Processo.kill(); Processo.wait()
        monitorDeProntidão.close(); Processo.stdout.close()
        (saída/'serial.log').write_bytes(transcrição)
        (saída/'report.json').write_text(json.dumps(validação_relatar,indent=2)+'\n')


if __name__=='__main__': iniciar()
