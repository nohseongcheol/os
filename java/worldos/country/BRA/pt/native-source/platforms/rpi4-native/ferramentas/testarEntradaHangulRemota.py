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
from Executar_comando import ação_raiz


def iniciar():
    RC_dados=ação_raiz/'build/verification/remmina';RC_dados.mkdir(parents=True,exist_ok=True)
    validação_relatar={'passed':False,'linux_loaded':False,'kernel_sha256':hashlib.sha256((ação_raiz/'build/kernel8.img').read_bytes()).hexdigest()}
    with tempfile.TemporaryDirectory(prefix='jkoros-remmina-') as caminhoDeTrabalho:
        caminhoDeTrabalho=Path(caminhoDeTrabalho);processosEmExecução=[];seletor=selectors.DefaultSelector();entradaSaídaSérie=bytearray()
        registrosDoHistórico=[]
        try:
            virtual_visor=shutil.which('Xvfb')
            if virtual_visor: servidor_VALOR=[virtual_visor]
            else:
                sistemaDeArquivosRaiz=ação_raiz.parent/'rpi4/build/rootfs'
                servidor_VALOR=['qemu-aarch64','-L',str(sistemaDeArquivosRaiz),str(sistemaDeArquivosRaiz/'usr/bin/Xvfb')]
            def iniciar(argumento_MATRIZ,ambiente=None,**argumento_nomeado):
                LOG_linha=(RC_dados/('process-%d.log'%len(registrosDoHistórico))).open('wb');registrosDoHistórico.append(LOG_linha)
                dados_cargo=subprocess.Popen(argumento_MATRIZ,env=ambiente,stdout=LOG_linha,stderr=subprocess.STDOUT,**argumento_nomeado)
                processosEmExecução.append(dados_cargo);return dados_cargo
            ambiente=dict(os.environ)
            for Nome in ('DISPLAY','WAYLAND_DISPLAY','DBUS_SESSION_BUS_ADDRESS','XAUTHORITY'):ambiente.pop(Nome,None)
            ambiente.update(GTK_IM_MODULE='gtk-im-context-simple',NO_AT_BRIDGE='1',
                XDG_CONFIG_HOME=str(caminhoDeTrabalho/'config'),XDG_DATA_HOME=str(caminhoDeTrabalho/'data'),XDG_CACHE_HOME=str(caminhoDeTrabalho/'cache'))
            valorNumérico=next(item_CONT_NÚM for item_CONT_NÚM in range(80,200) if not Path('/tmp/.X11-unix/X'+str(item_CONT_NÚM)).exists() and not Path('/tmp/.X%d-lock'%item_CONT_NÚM).exists())
            ambiente['DISPLAY']=':'+str(valorNumérico)
            visor=iniciar(servidor_VALOR+[ambiente['DISPLAY'],'-screen','0','1024x768x24','-nolisten','tcp','-ac','-noreset','-extension','GLX'],ambiente=ambiente)
            data_limite_time=time.monotonic()+30
            while True:
                assert visor.poll() is None and time.monotonic()<data_limite_time,'Xvfb failed; see process-0.log'
                preparaçãoConcluída=subprocess.run(['xdotool','getdisplaygeometry'],env=ambiente,stdout=subprocess.DEVNULL,stderr=subprocess.DEVNULL)
                if preparaçãoConcluída.returncode==0:break
                time.sleep(.1)
            convidado=subprocess.Popen(['python3',str(ação_raiz/'ferramentas/Executar_comando.py'),'--desktop','--port','0'],
                stdin=subprocess.DEVNULL,stdout=subprocess.PIPE,stderr=subprocess.STDOUT,bufsize=0)
            processosEmExecução.append(convidado);seletor.register(convidado.stdout,selectors.EVENT_READ)
            def aguardarConclusão(favorito,DESLOC_VALOR=0):
                data_limite_time=time.monotonic()+45
                while favorito not in entradaSaídaSérie[DESLOC_VALOR:]:
                    assert convidado.poll() is None and time.monotonic()<data_limite_time,entradaSaídaSérie[DESLOC_VALOR:].decode('utf-8','replace')
                    for valorDaTeclaPressionada,_ in seletor.select(.1):
                        dados=valorDaTeclaPressionada.fileobj.read(65536)
                        if dados:entradaSaídaSérie.extend(dados)
            aguardarConclusão(b'TERMINAL READY');aguardarConclusão(b'jkoros-native> ',entradaSaídaSérie.rfind(b'TERMINAL READY'))
            número_da_porta=int(re.search(rb'DESKTOP VNC 127.0.0.1:(\d+)',entradaSaídaSérie).group(1))
            Perfil=caminhoDeTrabalho/'test.remmina'
            Perfil.write_text('[remmina]\nname=JKOROS_KOREAN_TEST\nprotocol=VNC\nserver=127.0.0.1:%d\nviewmode=1\nquality=9\ncolordepth=32\nscale=0\nviewonly=0\n'%número_da_porta)
            iniciar(['dbus-run-session','--','remmina','-c',str(Perfil)],ambiente=ambiente,start_new_session=True)
            def virtual_entrada_ferramenta(*argumento_MATRIZ):return subprocess.check_output(['xdotool']+list(argumento_MATRIZ),env=ambiente,stderr=subprocess.STDOUT)
            data_limite_time=time.monotonic()+60;Janela=None
            while time.monotonic()<data_limite_time:
                busca_RC=subprocess.run(['xdotool','search','--onlyvisible','--name','JKOROS_KOREAN_TEST'],env=ambiente,stdout=subprocess.PIPE,stderr=subprocess.DEVNULL)
                if busca_RC.returncode==0:
                    candidato=busca_RC.stdout.splitlines()[-1].decode()
                    time.sleep(.5)
                    Destaques=subprocess.run(['xdotool','windowfocus','--sync',candidato],env=ambiente,stdout=subprocess.PIPE,stderr=subprocess.STDOUT)
                    if Destaques.returncode==0:Janela=candidato;break
                time.sleep(.1)
            assert Janela,'Remmina window not found'
            # Click the VNC surface, away from its toolbar and title bar.
            virtual_entrada_ferramenta('mousemove','--window',Janela,'280','240','click','1')
            time.sleep(1)
            def caractereIntroduzido(texto):virtual_entrada_ferramenta('type','--clearmodifiers','--delay','50',texto)
            def valorDaTeclaPressionada(*sequênciaDeTeclasPressionadas):virtual_entrada_ferramenta('key','--clearmodifiers',*sequênciaDeTeclasPressionadas)
            DESLOC_VALOR=len(entradaSaídaSérie);caractereIntroduzido('echo ');valorDaTeclaPressionada('F9');caractereIntroduzido('dkssudgktpdy gksrmf');valorDaTeclaPressionada('F9','Return')
            aguardarConclusão('\r\n안녕하세요 한글\r\njkoros-native> '.encode(),DESLOC_VALOR)
            DESLOC_VALOR=len(entradaSaídaSérie);caractereIntroduzido('echo ');valorDaTeclaPressionada('shift+space');caractereIntroduzido('rhk rkqtk');valorDaTeclaPressionada('shift+space','Return')
            aguardarConclusão('\r\n과 갑사\r\njkoros-native> '.encode(),DESLOC_VALOR)
            DESLOC_VALOR=len(entradaSaídaSérie);caractereIntroduzido('help ko');valorDaTeclaPressionada('Return')
            aguardarConclusão('한/zero_operando Chave_VALOR, Shift+Space 또는 F9'.encode(),DESLOC_VALOR);aguardarConclusão(b'jkoros-native> ',DESLOC_VALOR)
            DESLOC_VALOR=len(entradaSaídaSérie);caractereIntroduzido('echo ');valorDaTeclaPressionada('F9');caractereIntroduzido('gksrmf dlfr')
            aguardarConclusão('읽'.encode(),DESLOC_VALOR)
            subprocess.check_call(['import','-display',ambiente['DISPLAY'],'-window',Janela,str(RC_dados/'remmina-korean.png')])
            valorDaTeclaPressionada('F9','Return')
            aguardarConclusão(b'jkoros-native> ',DESLOC_VALOR)
            # real_dados Remmina의 tela 여백을 찾아 게스트 모서리를 왼쪽으로 끈다.
            from PIL import Image
            desenho_VALOR=Image.open(str(RC_dados/'remmina-korean.png')).convert('RGB')
            barra_de_título=None
            for Vertical_cargo in range(desenho_VALOR.height):
                posiçõesHorizontais=[posiçãoHorizontal for posiçãoHorizontal in range(desenho_VALOR.width) if desenho_VALOR.getpixel((posiçãoHorizontal,Vertical_cargo))==(32,80,144)]
                if len(posiçõesHorizontais)>=500:barra_de_título=(min(posiçõesHorizontais),Vertical_cargo);break
            assert barra_de_título,'native terminal title bar not found'
            posiçãoHorizontal,Vertical_cargo=barra_de_título[0]+564,barra_de_título[1]+356
            virtual_entrada_ferramenta('mousemove','--window',Janela,str(posiçãoHorizontal),str(Vertical_cargo))
            def aguardarPeloMapaDeBits(Nome,listaDePontos):
                data_limite_VALOR=time.monotonic()+15
                while True:
                    subprocess.check_call(['import','-display',ambiente['DISPLAY'],'-window',Janela,str(RC_dados/Nome)])
                    bitmap_foto=Image.open(str(RC_dados/Nome)).convert('RGB')
                    if all(bitmap_foto.getpixel(posição)==CorDoPixel for posição,CorDoPixel in listaDePontos):return
                    assert time.monotonic()<data_limite_VALOR,'Remmina framebuffer did not settle: '+Nome
                    time.sleep(.1)
            aguardarPeloMapaDeBits('remmina-resize-cursor.png',[
                ((posiçãoHorizontal-7,Vertical_cargo-7),(255,255,255)),((posiçãoHorizontal+7,Vertical_cargo+7),(255,255,255))])
            virtual_entrada_ferramenta('mousedown','1','mousemove','--window',Janela,str(posiçãoHorizontal-120),str(Vertical_cargo-80),'mouseup','1')
            time.sleep(.4)
            DESLOC_VALOR=len(entradaSaídaSérie);caractereIntroduzido('terminal size');valorDaTeclaPressionada('Return')
            aguardarConclusão(b'TERMINAL SIZE 53x14\r\n',DESLOC_VALOR)
            virtual_entrada_ferramenta('mousemove','--window',Janela,'500','45')
            aguardarPeloMapaDeBits('remmina-resized.png',[
                ((barra_de_título[0]+447,barra_de_título[1]+279),(39,49,64)),((posiçãoHorizontal,Vertical_cargo),(24,32,48))])
            if shutil.which('dpkg-query'):
                número_de_versão=subprocess.check_output(['dpkg-query','-W','-f','${Version}','remmina']).decode().strip()
            else:
                número_de_versão=subprocess.check_output(['remmina','--version'],env=ambiente,stderr=subprocess.STDOUT).decode('utf-8','replace')
            validação_relatar.update(passed=True,display=ambiente['DISPLAY'],remmina_version=número_de_versão,
                checks=['actual Remmina VNC client, isolated X display and D-Bus',
                        'English ASCII keys -> F9 -> Korean composition -> English',
                        'Shift+Space toggles with compound vowels/final splitting',
                        'guest help ko advertises implemented shortcuts','KO title and Korean guest text screenshot',
                        'actual Remmina left-button corner resize changes grid to 53x14'])
            print('PASS: actual Remmina F9/Shift+Space Korean input and help',flush=True)
        finally:
            if not validação_relatar['passed'] and 'ambiente' in locals() and ambiente.get('DISPLAY','').startswith(':'):
                try:
                    subprocess.run(['import','-display',ambiente['DISPLAY'],'-window','root',str(RC_dados/'failure.png')],stdout=subprocess.DEVNULL,stderr=subprocess.DEVNULL,timeout=10)
                except (OSError,subprocess.TimeoutExpired):pass
            for dados_cargo in reversed(processosEmExecução):
                if dados_cargo.poll() is None:
                    if dados_cargo.args[0]=='dbus-run-session':
                        import signal
                        os.killpg(dados_cargo.pid,signal.SIGTERM)
                    else:dados_cargo.terminate()
                    try:dados_cargo.wait(timeout=5)
                    except subprocess.TimeoutExpired:dados_cargo.kill();dados_cargo.wait()
            seletor.close()
            for Arquivo_entrada in registrosDoHistórico:Arquivo_entrada.close()
            (RC_dados/'serial.log').write_bytes(entradaSaídaSérie)
            (RC_dados/'report.json').write_text(json.dumps(validação_relatar,ensure_ascii=False,indent=2)+'\n')


if __name__=='__main__':iniciar()
