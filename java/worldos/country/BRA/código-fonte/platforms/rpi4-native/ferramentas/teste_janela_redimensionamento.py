#!/usr/bin/env python3
"""real_dados QEMU/VNC에서 terminal valorDoCanto arrastar_VALOR·ponteiro·동적 caractere_VALOR slot_entrada·Editar_VALOR Conteúdo_VALOR 보존를 검사한다."""
import ftplib
import hashlib
import io
import json
import re
import selectors
import socket
import struct
import subprocess
import time
from PIL import Image
from desktop_Exibir import EXATO_VALOR
from Executar_comando import ação_raiz


def teste_janela_redimensionamento(valorDaLargura, altura_VALOR, RC_caminho):
    with socket.socket() as valorTemporário:
        valorTemporário.bind(('127.0.0.1', 0)); número_da_porta = valorTemporário.getsockname()[1]
    dimensionar_SMS = '{}x{}'.format(valorDaLargura, altura_VALOR)
    Processo_VALOR = subprocess.Popen(['python3', str(ação_raiz/'ferramentas/Executar_comando.py'), '--desktop', '--network', '--port', '0',
        '--ftp-port', str(número_da_porta), '--resolution', dimensionar_SMS], stdout=subprocess.PIPE, stderr=subprocess.STDOUT, bufsize=0)
    seletor_a916db4e = selectors.DefaultSelector(); seletor_a916db4e.register(Processo_VALOR.stdout, selectors.EVENT_READ)
    LOG_linha = bytearray(); remoto_VALOR = None; Transferir_VALOR = None; ponteiro_Oculta=[False]

    def aguardarConclusão(mostrar_VALOR, iniciar=0):
        data_limite_VALOR = time.monotonic() + 60
        while mostrar_VALOR not in LOG_linha[iniciar:]:
            if time.monotonic() > data_limite_VALOR or Processo_VALOR.poll() is not None or b'HALTED' in LOG_linha or b'PANIC:' in LOG_linha:
                raise AssertionError(LOG_linha[iniciar:].decode('utf-8', 'replace'))
            for Evento, _ in seletor_a916db4e.select(.1):
                dados = Evento.fileobj.read(65536)
                if dados: LOG_linha.extend(dados)
        return LOG_linha[iniciar:].decode('utf-8', 'replace')

    def clicar_botão(símbolo, estáPressionada=True): remoto_VALOR.sendall(struct.pack('>BBHI', 4, int(estáPressionada), 0, símbolo))

    def enviar_SMS(texto):
        iniciar = len(LOG_linha)
        for caractere_VALOR in texto:
            símbolo = 0xff0d if caractere_VALOR == '\n' else ord(caractere_VALOR) if ord(caractere_VALOR) < 256 else 0x1000000 | ord(caractere_VALOR)
            clicar_botão(símbolo); clicar_botão(símbolo, False)
        return iniciar

    def shell(texto): return aguardarConclusão(b'\r\n__RESIZE_DONE__\r\n', enviar_SMS(texto+'; echo __RESIZE_DONE__\n'))

    def apontarPara(posiçãoHorizontal, Vertical_cargo, estáPressionada): remoto_VALOR.sendall(struct.pack('>BBHH', 5, estáPressionada, posiçãoHorizontal, Vertical_cargo))

    def clicar_VALOR(posiçãoHorizontal, Vertical_cargo): apontarPara(posiçãoHorizontal, Vertical_cargo, 1); apontarPara(posiçãoHorizontal, Vertical_cargo, 0)

    def bitmap_foto():
        # 비증분 요청의 모든 사각형을 합친다. 각 화소의 stride도 real_dados 너비를 쓴다.
        remoto_VALOR.sendall(struct.pack('>BBHHHH', 3, 0, 0, 0, valorDaLargura, altura_VALOR))
        desenho_VALOR = Image.new('RGB', (valorDaLargura, altura_VALOR)); área_VALOR_9285603e = 0
        while True:
            Tipo_VALOR = EXATO_VALOR(remoto_VALOR, 1)[0]
            if Tipo_VALOR == 2: continue
            if Tipo_VALOR == 3:
                duração_VALOR = struct.unpack('>I', EXATO_VALOR(remoto_VALOR, 7)[3:])[0]; EXATO_VALOR(remoto_VALOR, duração_VALOR); continue
            assert Tipo_VALOR == 0, Tipo_VALOR
            item_CONT_NÚM = struct.unpack('>H', EXATO_VALOR(remoto_VALOR, 3)[1:])[0]
            for _ in range(item_CONT_NÚM):
                posiçãoHorizontal, Vertical_cargo, extensãoEmLargura, duração_VALOR, Codificação_VALOR = struct.unpack('>HHHHi', EXATO_VALOR(remoto_VALOR, 12))
                if Codificação_VALOR == -239:
                    assert extensãoEmLargura==0 and duração_VALOR==0, 'remote cursor must be hidden'
                    ponteiro_Oculta[0]=True
                    continue
                assert Codificação_VALOR == 0 and posiçãoHorizontal+extensãoEmLargura <= valorDaLargura and Vertical_cargo+duração_VALOR <= altura_VALOR
                desenho_VALOR.paste(Image.frombytes('RGB', (extensãoEmLargura, duração_VALOR), EXATO_VALOR(remoto_VALOR, extensãoEmLargura*duração_VALOR*4), 'raw', 'BGRX'), (posiçãoHorizontal, Vertical_cargo))
                área_VALOR_9285603e += extensãoEmLargura*duração_VALOR
            if área_VALOR_9285603e:
                assert área_VALOR_9285603e == valorDaLargura*altura_VALOR, área_VALOR_9285603e
                return desenho_VALOR

    def cheque_pixel(coordenada_VALOR, valorDaCor):
        data_limite_VALOR = time.monotonic()+10
        while True:
            desenho_VALOR = bitmap_foto()
            if desenho_VALOR.getpixel(coordenada_VALOR) == valorDaCor: return desenho_VALOR
            if time.monotonic() > data_limite_VALOR: raise AssertionError((coordenada_VALOR, desenho_VALOR.getpixel(coordenada_VALOR), valorDaCor))

    def Upload_Arquivos(Nome, dados): Transferir_VALOR.storbinary('STOR '+Nome, io.BytesIO(dados))

    try:
        aguardarConclusão(b'TERMINAL READY')
        assert ('FRAMEBUFFER PASS '+dimensionar_SMS+' RGB32').encode() in LOG_linha
        print('BOOT:', dimensionar_SMS, flush=True)
        remoto_número = int(re.search(rb'DESKTOP VNC 127.0.0.1:(\d+)', LOG_linha).group(1))
        remoto_VALOR = socket.create_connection(('127.0.0.1', remoto_número), timeout=20)
        assert EXATO_VALOR(remoto_VALOR, 12) == b'RFB 003.008\n'; remoto_VALOR.sendall(b'RFB 003.008\n')
        assert 1 in EXATO_VALOR(remoto_VALOR, EXATO_VALOR(remoto_VALOR, 1)[0]); remoto_VALOR.sendall(b'\x01')
        assert EXATO_VALOR(remoto_VALOR, 4) == b'\0'*4; remoto_VALOR.sendall(b'\x01')
        estado_inicial = EXATO_VALOR(remoto_VALOR, 24); assert struct.unpack('>HH', estado_inicial[:4]) == (valorDaLargura, altura_VALOR)
        EXATO_VALOR(remoto_VALOR, struct.unpack('>I', estado_inicial[20:])[0])
        remoto_VALOR.sendall(b'\0\0\0\0'+struct.pack('>BBBBHHHBBB3x', 32, 24, 0, 1, 255, 255, 255, 16, 8, 0))
        remoto_VALOR.sendall(struct.pack('>BBHii', 2, 0, 2, 0, -239))
        cheque_pixel((valorDaLargura-1, altura_VALOR-1), (24, 32, 48))
        def fazerPausaBreve(segundosDoRelógio=.25):
            extremidadeFinal=time.monotonic()+segundosDoRelógio
            while time.monotonic()<extremidadeFinal:
                for Evento,_ in seletor_a916db4e.select(.02):
                    dados=Evento.fileobj.read(65536)
                    if dados:LOG_linha.extend(dados)
        Janela=[12,48,568,360]
        def verificar_dimensionar():
            COL_VALOR,LIN_VALOR=(Janela[2]-24)//8,(Janela[3]-56)//16
            texto=shell('terminal size')
            assert 'TERMINAL SIZE {}x{}\r\n'.format(COL_VALOR,LIN_VALOR) in texto,texto
            # real_dados Janela 테두리: 단지 Tamanho consulta_VALOR 값만 바뀐 것이 아닌지 확인한다.
            apontarPara(valorDaLargura-1,10,0);fazerPausaBreve()
            cheque_pixel((Janela[0],Janela[1]),(32,80,144))
            desenho_VALOR=cheque_pixel((Janela[0]+Janela[2]-1,Janela[1]+Janela[3]-1),(39,49,64))
            return desenho_VALOR
        def valorDoCanto(direção):
            return (Janela[0]+(3 if direção in (1,3) else Janela[2]-4),Janela[1]+(3 if direção<=2 else Janela[3]-4))
        def redimensionar_arrastar(direção,valorDaDiferença,botão=1):
            primeiroOperando,valorTrês=valorDoCanto(direção);apontarPara(primeiroOperando,valorTrês,0);fazerPausaBreve()
            # 대각선 양방향 화살표의 흰 선과 반대 방향의 빈 점을 확인한다.
            pixelBranco=(primeiroOperando-7 if direção in (1,4) else primeiroOperando+7,valorTrês-7)
            cheque_pixel(pixelBranco,(255,255,255))
            apontarPara(primeiroOperando,valorTrês,botão)
            coordenadaHorizontalFinal=max(0,min(valorDaLargura-1,primeiroOperando+valorDaDiferença[0]));encerrar_Vertical=max(0,min(altura_VALOR-1,valorTrês+valorDaDiferença[1]))
            apontarPara(coordenadaHorizontalFinal,encerrar_Vertical,botão);apontarPara(coordenadaHorizontalFinal,encerrar_Vertical,0);fazerPausaBreve()
            if botão==1:
                ESQUERDA_VALOR,valorDoTopo,extensãoEmLargura,duração_VALOR=Janela;DIREITA_VALOR,valorDoFundo=ESQUERDA_VALOR+extensãoEmLargura,valorDoTopo+duração_VALOR
                if direção in (1,3):ESQUERDA_VALOR=max(0,min(DIREITA_VALOR-360,ESQUERDA_VALOR+coordenadaHorizontalFinal-primeiroOperando))
                else:DIREITA_VALOR=max(ESQUERDA_VALOR+360,min(valorDaLargura,DIREITA_VALOR+coordenadaHorizontalFinal-primeiroOperando))
                if direção<=2:valorDoTopo=max(34,min(valorDoFundo-216,valorDoTopo+encerrar_Vertical-valorTrês))
                else:valorDoFundo=max(valorDoTopo+216,min(altura_VALOR,valorDoFundo+encerrar_Vertical-valorTrês))
                Janela[:]=[ESQUERDA_VALOR,valorDoTopo,DIREITA_VALOR-ESQUERDA_VALOR,valorDoFundo-valorDoTopo]
        verificar_dimensionar();assert ponteiro_Oculta[0]
        redimensionar_arrastar(4,(-100,-60),4);verificar_dimensionar() # DIREITA 버튼은 크기를 바꾸지 않는다.
        for direção,valorDaDiferença in ((4,(-120,-80)),(1,(24,16)),(2,(40,16)),(3,(24,32))):
            redimensionar_arrastar(direção,valorDaDiferença);verificar_dimensionar()
        # entrada_VALOR 중인 긴 textoEmHangul 명령은 mudançaDeLinha/posiçãoHorizontal 스크롤과 무관하게 그대로 실행된다.
        textoLongo='크기가 바뀌어도 입력한 한글 명령이 그대로 남습니다 '*3
        enviar_SMS("echo '"+textoLongo+"'");fazerPausaBreve()
        redimensionar_arrastar(4,(-1000,-1000));assert Janela[2:]==[360,216]
        redimensionar_arrastar(4,(valorDaLargura,altura_VALOR))
        iniciar=enviar_SMS('\n');aguardarConclusão(('\r\n'+textoLongo+'\r\n').encode(),iniciar);verificar_dimensionar()
        # vi가 Editar_VALOR 중에 tela 크기를 repetir_VALOR 읽고, 저장하지 않은 한글도 유지한다.
        shell('ftpd start')
        Transferir_VALOR=ftplib.FTP();Transferir_VALOR.encoding='utf-8';Transferir_VALOR.connect('127.0.0.1',número_da_porta,timeout=20);Transferir_VALOR.login()
        aguardarConclusão(b'NORMAL',enviar_SMS('vi /크기자료.txt\n'))
        aguardarConclusão(b'INSERT',enviar_SMS('i미저장 한글 dados\n'));fazerPausaBreve()
        redimensionar_arrastar(4,(-valorDaLargura,-altura_VALOR))
        # ANSI LIN_VALOR 이동에 새 LIN_VALOR 수가 나타나는지, 한 글자도 입력하지 않고 확인한다.
        assert ('\x1b[{};1H'.format((Janela[3]-56)//16)).encode() in LOG_linha[-4096:]
        enviar_SMS('작은 창에서도 valorDeContinuação Escrita\n');fazerPausaBreve()
        redimensionar_arrastar(4,(valorDaLargura,altura_VALOR))
        enviar_SMS('큰 창에서도 valorDeContinuação Escrita\n');fazerPausaBreve()
        clicar_botão(0xff1b);clicar_botão(0xff1b,False);fazerPausaBreve()
        aguardarConclusão(b'jkoros-native> ',enviar_SMS(':wq\n'))
        Conteúdo_VALOR=bytearray();Transferir_VALOR.retrbinary('RETR 크기자료.txt',Conteúdo_VALOR.extend)
        assert Conteúdo_VALOR=='미저장 한글 dados\n작은 창에서도 valorDeContinuação Escrita\n큰 창에서도 valorDeContinuação Escrita\n'.encode(),Conteúdo_VALOR
        verificar_dimensionar().save(str(RC_caminho/(dimensionar_SMS+'-large.png')))
        # 두 번째 창은 valor_padrão Tamanho, repetir_VALOR primeiroElemento 창을 고르면 앞에서 바꾼 크기가 유지된다.
        iniciar=len(LOG_linha);clicar_VALOR(70,16);aguardarConclusão(b'TERMINAL FOCUS 2',iniciar)
        assert 'TERMINAL SIZE 68x19' in shell('terminal size')
        iniciar=len(LOG_linha);clicar_VALOR(180,16);aguardarConclusão(b'TERMINAL FOCUS 1',iniciar);verificar_dimensionar()
        redimensionar_arrastar(4,(-valorDaLargura,-altura_VALOR));verificar_dimensionar().save(str(RC_caminho/(dimensionar_SMS+'-small.png')))
        # Tamanho alterar_VALOR BACK_VALOR X 닫기도 새로운 DIREITA 가장자리를 사용한다.
        iniciar=len(LOG_linha);clicar_VALOR(Janela[0]+Janela[2]-20,Janela[1]+15);aguardarConclusão(b'TERMINAL FOCUS 2',iniciar)
        assert 'RESIZE CLOSED' in shell('echo RESIZE CLOSED')
        print('PASS:',dimensionar_SMS,'four corners, left drag, cursor, limits, live shell/vi, independent windows',flush=True)
    finally:
        if Transferir_VALOR:Transferir_VALOR.close()
        if remoto_VALOR:remoto_VALOR.close()
        if Processo_VALOR.poll() is None:
            Processo_VALOR.terminate()
            try:Processo_VALOR.wait(timeout=8)
            except subprocess.TimeoutExpired:Processo_VALOR.kill();Processo_VALOR.wait()
        seletor_a916db4e.close();Processo_VALOR.stdout.close();(RC_caminho/(dimensionar_SMS+'.log')).write_bytes(LOG_linha)


def iniciar():
    RC_caminho=ação_raiz/'build/verification/resize';RC_caminho.mkdir(parents=True,exist_ok=True)
    LOG_linha={'passed':False,'kernel_sha256':hashlib.sha256((ação_raiz/'build/kernel8.img').read_bytes()).hexdigest(),'resolutions':[]}
    try:
        for valorDaLargura,altura_VALOR in ((640,480),(1920,1080)):
            teste_janela_redimensionamento(valorDaLargura,altura_VALOR,RC_caminho);LOG_linha['resolutions'].append([valorDaLargura,altura_VALOR])
        LOG_linha.update(passed=True,checks=['native diagonal cursor pixels and hidden RFB cursor','all four corners use left drag; right drag ignored',
            'minimum/maximum geometry and current text rows/columns','long Korean shell input and unsaved vi text preserved',
            'vi redraws during idle resize','per-window geometry and resized X close'])
    finally:(RC_caminho/'report.json').write_text(json.dumps(LOG_linha,ensure_ascii=False,indent=2)+'\n')

if __name__=='__main__':iniciar()
