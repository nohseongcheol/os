"""Layer-2/SLIP bridge. TCP, UDP and FTP are processed by the guest, not Python.

QEMU's user network supplies NAT/host forwarding. raspi4b has no emulated GENET,
so a second UART carries IPv4 packets to the guest's lwIP stack.
"""
import select
import socket
import struct
import threading
import time
import ipaddress
import sys
from pathlib import Path
sys.path.insert(0, str(Path(__file__).resolve().parents[1] / 'tools'))
from ip_config import read_config, qemu_network

endereço_real = bytes.fromhex('525400123456')
gateway_hardware_email = bytes.fromhex('52550a000202')
endereço_na_Internet_VALOR = ipaddress.IPv4Address(read_config(Path(__file__).resolve().parents[1])['IP']).packed


class ponte_3de4fe3a:
    def __init__(valorPróprioDaInstância, transferência_de_arquivo_número_da_porta=2121, regrasDeEncaminhamento=(), Captura=False, convidado_email=None, ID_do_host='127.0.0.1'):
        if not 1024 <= transferência_de_arquivo_número_da_porta <= 65535 or 50000 <= transferência_de_arquivo_número_da_porta <= 50007:
            raise ValueError('FTP host port must be 1024..65535 excluding 50000..50007')
        valorPróprioDaInstância.transferência_de_arquivo_número_da_porta = transferência_de_arquivo_número_da_porta
        valorPróprioDaInstância.ip_config = read_config(Path(__file__).resolve().parents[1])
        convidado_email = convidado_email or valorPróprioDaInstância.ip_config['IP']
        qemu_network(valorPróprioDaInstância.ip_config, convidado_email)
        Endereço=ipaddress.IPv4Address(convidado_email)
        valorPróprioDaInstância.convidado_email=str(Endereço); valorPróprioDaInstância.em_dia_email=Endereço.packed
        Endereço=ipaddress.IPv4Address(ID_do_host)
        if Endereço.is_multicast or str(Endereço)=='255.255.255.255':raise ValueError('Network forwarding host must be a unicast IPv4 address or 0.0.0.0')
        valorPróprioDaInstância.ID_do_host=str(Endereço)
        valorPróprioDaInstância.Captura = Captura; valorPróprioDaInstância.log_de_rastreamento = []
        valorPróprioDaInstância.regrasDeEncaminhamento = []
        ocupado = {('tcp', transferência_de_arquivo_número_da_porta)} | {('tcp', dados_cargo) for dados_cargo in range(50000,50008)}
        for regra_VALOR in regrasDeEncaminhamento:
            caminho_componente = regra_VALOR.split(':')
            if len(caminho_componente) != 3 or caminho_componente[0] not in ('tcp', 'udp'):
                raise ValueError('forward must be tcp:HOST_PORT:GUEST_PORT or udp:HOST_PORT:GUEST_PORT')
            rede_ABI, host, convidado = caminho_componente[0], int(caminho_componente[1]), int(caminho_componente[2])
            if not 1024 <= host <= 65535 or not 1 <= convidado <= 65535 or (rede_ABI, host) in ocupado:
                raise ValueError('invalid or duplicate forward: ' + regra_VALOR)
            ocupado.add((rede_ABI, host)); valorPróprioDaInstância.regrasDeEncaminhamento.append((rede_ABI, host, convidado))
        valorPróprioDaInstância.portasDeRecepção = []
        for _ in range(2):
            servidor_VALOR = socket.socket()
            servidor_VALOR.bind(('127.0.0.1', 0)); servidor_VALOR.listen(1); servidor_VALOR.setblocking(False)
            valorPróprioDaInstância.portasDeRecepção.append(servidor_VALOR)
        valorPróprioDaInstância.clientes = [None, None]
        valorPróprioDaInstância.TI_Pendente = [bytearray(), bytearray()]
        valorPróprioDaInstância.Ethernet = bytearray(); valorPróprioDaInstância.datagramaSérie = bytearray(); valorPróprioDaInstância.jáEscapado = valorPróprioDaInstância.TI_inválido = False
        valorPróprioDaInstância.Pausar_Evento = threading.Event(); valorPróprioDaInstância.erro = None
        valorPróprioDaInstância.quadrosParaOConvidado = valorPróprioDaInstância.quadrosDoConvidado = 0
        valorPróprioDaInstância.tarefaSegundoPlano = threading.Thread(target=valorPróprioDaInstância.Ciclo_VALOR, daemon=True)
        valorPróprioDaInstância.tarefaSegundoPlano.start()

    def argumentoEncaminhado(valorPróprioDaInstância):
        porta_COM_número, porta_de_rede = [cadeia_dados.getsockname()[1] for cadeia_dados in valorPróprioDaInstância.portasDeRecepção]
        regraDeEncaminhamento = 'user,id=wan,' + qemu_network(valorPróprioDaInstância.ip_config, valorPróprioDaInstância.convidado_email) + ',hostfwd=tcp:127.0.0.1:{}-{}:21'.format(valorPróprioDaInstância.transferência_de_arquivo_número_da_porta, valorPróprioDaInstância.convidado_email)
        for número_da_porta in range(50000, 50008):
            regraDeEncaminhamento += ',hostfwd=tcp:127.0.0.1:{0}-{1}:{0}'.format(número_da_porta, valorPróprioDaInstância.convidado_email)
        for rede_ABI, host, convidado in valorPróprioDaInstância.regrasDeEncaminhamento:
            regraDeEncaminhamento += ',hostfwd={}:127.0.0.1:{}-{}:{}'.format(rede_ABI, host, valorPróprioDaInstância.convidado_email, convidado)
        regraDeEncaminhamento=regraDeEncaminhamento.replace('127.0.0.1:',valorPróprioDaInstância.ID_do_host+':')
        return ['-chardev', 'socket,id=slip,host=127.0.0.1,port={}'.format(porta_COM_número),
                '-serial', 'chardev:slip', '-netdev', regraDeEncaminhamento,
                '-netdev', 'socket,id=wire,connect=127.0.0.1:{}'.format(porta_de_rede),
                '-netdev', 'hubport,id=wanhub,hubid=0,netdev=wan',
                '-netdev', 'hubport,id=wirehub,hubid=0,netdev=wire']

    def execução_quadro(valorPróprioDaInstância, pacote_dados):
        valorPróprioDaInstância.TI_Pendente[1] += struct.pack('!I', len(pacote_dados)) + pacote_dados

    def rastrear_pacote(valorPróprioDaInstância, direção, pacote_dados):
        if not valorPróprioDaInstância.Captura or len(pacote_dados)<20: return
        DESLOC_VALOR=(pacote_dados[0]&15)*4
        entrada_VALOR_962f286b={'time':time.monotonic(),'direction':direção,'bytes':len(pacote_dados),'protocol':pacote_dados[9]}
        if pacote_dados[9]==6 and len(pacote_dados)>=DESLOC_VALOR+20:
            dadosDeOrigem,destino_dados_email,ordem_número,númeroDeConfirmação,Configuração_BITS,Janela=struct.unpack_from('!HHIIHH',pacote_dados,DESLOC_VALOR)
            entrada_VALOR_962f286b.update(source=dadosDeOrigem,destination=destino_dados_email,seq=ordem_número,ack=númeroDeConfirmação,flags=Configuração_BITS&255,window=Janela,
                        payload=len(pacote_dados)-DESLOC_VALOR-((pacote_dados[DESLOC_VALOR+12]>>4)*4))
        valorPróprioDaInstância.log_de_rastreamento.append(entrada_VALOR_962f286b)
        if len(valorPróprioDaInstância.log_de_rastreamento)>2048: del valorPróprioDaInstância.log_de_rastreamento[:1024]

    def protocolo_SLIP_entrada(valorPróprioDaInstância, dados):
        for ponto_de_código in dados:
            if ponto_de_código == 192:
                if valorPróprioDaInstância.datagramaSérie and not valorPróprioDaInstância.TI_inválido and not valorPróprioDaInstância.jáEscapado:
                    # Learn the actual SLIP source after guest ipconfig changes.
                    # The bridge still only answers ARP for one current address.
                    if len(valorPróprioDaInstância.datagramaSérie)>=20 and valorPróprioDaInstância.datagramaSérie[0]>>4==4:
                        Endereço=bytes(valorPróprioDaInstância.datagramaSérie[12:16])
                        try:
                            qemu_network(valorPróprioDaInstância.ip_config, str(ipaddress.IPv4Address(Endereço)))
                            valorPróprioDaInstância.em_dia_email=Endereço
                        except ValueError:
                            pass
                    valorPróprioDaInstância.rastrear_pacote('from_guest',valorPróprioDaInstância.datagramaSérie)
                    valorPróprioDaInstância.execução_quadro(gateway_hardware_email + endereço_real + b'\x08\x00' + valorPróprioDaInstância.datagramaSérie)
                    valorPróprioDaInstância.quadrosDoConvidado += 1
                valorPróprioDaInstância.datagramaSérie.clear(); valorPróprioDaInstância.jáEscapado = valorPróprioDaInstância.TI_inválido = False
            elif ponto_de_código == 219 and not valorPróprioDaInstância.jáEscapado:
                valorPróprioDaInstância.jáEscapado = True
            else:
                if valorPróprioDaInstância.jáEscapado:
                    if ponto_de_código not in (220, 221): valorPróprioDaInstância.TI_inválido = True
                    ponto_de_código = 192 if ponto_de_código == 220 else 219
                    valorPróprioDaInstância.jáEscapado = False
                if len(valorPróprioDaInstância.datagramaSérie) < 1600: valorPróprioDaInstância.datagramaSérie.append(ponto_de_código)
                else: valorPróprioDaInstância.TI_inválido = True

    def Ethernet_entrada(valorPróprioDaInstância, dados):
        valorPróprioDaInstância.Ethernet += dados
        while len(valorPróprioDaInstância.Ethernet) >= 4:
            item_CONT_NÚM = struct.unpack_from('!I', valorPróprioDaInstância.Ethernet)[0]
            if item_CONT_NÚM > 65536: raise ValueError('oversized QEMU Ethernet frame')
            if len(valorPróprioDaInstância.Ethernet) < item_CONT_NÚM + 4: return
            execução_quadro = bytes(valorPróprioDaInstância.Ethernet[4:4+item_CONT_NÚM]); del valorPróprioDaInstância.Ethernet[:4+item_CONT_NÚM]
            if len(execução_quadro) < 14: continue
            if execução_quadro[12:14] == b'\x08\x06' and len(execução_quadro) >= 42:
                resolução_de_endereço_pacote = execução_quadro[14:42]
                if resolução_de_endereço_pacote[:8] == b'\x00\x01\x08\x00\x06\x04\x00\x01' and resolução_de_endereço_pacote[24:28] == valorPróprioDaInstância.em_dia_email:
                    réplica = resolução_de_endereço_pacote[:6] + b'\x00\x02' + endereço_real + valorPróprioDaInstância.em_dia_email + resolução_de_endereço_pacote[8:18]
                    valorPróprioDaInstância.execução_quadro(execução_quadro[6:12] + endereço_real + b'\x08\x06' + réplica)
            elif execução_quadro[12:14] == b'\x08\x00':
                pacote_dados = execução_quadro[14:]
                valorPróprioDaInstância.rastrear_pacote('to_guest',pacote_dados)
                valorPróprioDaInstância.TI_Pendente[0] += b'\xc0' + pacote_dados.replace(b'\xdb', b'\xdb\xdd').replace(b'\xc0', b'\xdb\xdc') + b'\xc0'
                valorPróprioDaInstância.quadrosParaOConvidado += 1

    def Ciclo_VALOR(valorPróprioDaInstância):
        try:
            while not valorPróprioDaInstância.Pausar_Evento.is_set():
                entidadesDeLeitura = [cadeia_dados for índiceOrdinal, cadeia_dados in enumerate(valorPróprioDaInstância.portasDeRecepção) if valorPróprioDaInstância.clientes[índiceOrdinal] is None]
                entidadesDeLeitura += [cadeia_dados for cadeia_dados in valorPróprioDaInstância.clientes if cadeia_dados is not None]
                entidadesDeEscrita = [cadeia_dados for índiceOrdinal, cadeia_dados in enumerate(valorPróprioDaInstância.clientes) if cadeia_dados is not None and valorPróprioDaInstância.TI_Pendente[índiceOrdinal]]
                permiteLeitura, gravável, _ = select.select(entidadesDeLeitura, entidadesDeEscrita, [], .05)
                for cadeia_dados in permiteLeitura:
                    if cadeia_dados in valorPróprioDaInstância.portasDeRecepção:
                        índiceOrdinal = valorPróprioDaInstância.portasDeRecepção.index(cadeia_dados); valorPróprioDaInstância.clientes[índiceOrdinal], _ = cadeia_dados.accept(); valorPróprioDaInstância.clientes[índiceOrdinal].setblocking(False)
                    else:
                        índiceOrdinal = valorPróprioDaInstância.clientes.index(cadeia_dados); dados = cadeia_dados.recv(16384)
                        if not dados: return
                        (valorPróprioDaInstância.protocolo_SLIP_entrada if índiceOrdinal == 0 else valorPróprioDaInstância.Ethernet_entrada)(dados)
                for cadeia_dados in gravável:
                    índiceOrdinal = valorPróprioDaInstância.clientes.index(cadeia_dados)
                    try: item_CONT_NÚM = cadeia_dados.send(valorPróprioDaInstância.TI_Pendente[índiceOrdinal])
                    except BlockingIOError: continue
                    del valorPróprioDaInstância.TI_Pendente[índiceOrdinal][:item_CONT_NÚM]
                if any(len(SEGUNDO_VALOR) > 1024 * 1024 for SEGUNDO_VALOR in valorPróprioDaInstância.TI_Pendente):
                    raise RuntimeError('SLIP bridge queue exhausted')
        except Exception as entradaAuxiliar:
            if not valorPróprioDaInstância.Pausar_Evento.is_set(): valorPróprioDaInstância.erro = str(entradaAuxiliar)

    def Fechar(valorPróprioDaInstância):
        valorPróprioDaInstância.Pausar_Evento.set(); valorPróprioDaInstância.tarefaSegundoPlano.join(timeout=2)
        for cadeia_dados in valorPróprioDaInstância.portasDeRecepção + valorPróprioDaInstância.clientes:
            if cadeia_dados is not None: cadeia_dados.close()

    def __enter__(valorPróprioDaInstância): return valorPróprioDaInstância
    def __exit__(valorPróprioDaInstância, *argumento_MATRIZ): valorPróprioDaInstância.Fechar()
