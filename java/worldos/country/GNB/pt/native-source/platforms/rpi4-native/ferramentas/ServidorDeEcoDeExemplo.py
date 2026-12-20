#!/usr/bin/env python3
"""Português 네트워크 예제용 host TCP/UDP 응답기 (localhost)."""
import argparse
import socketserver
import threading
import time


class eco_Servidores:
    def __init__(valorPróprioDaInstância,porta_TCP=0,UDP_porta=0):
        valorPróprioDaInstância.jáRecebido=[];valorPróprioDaInstância.tarefasConcorrentes=[]
        jáRecebido=valorPróprioDaInstância.jáRecebido
        class alça_conexão_solicitação(socketserver.BaseRequestHandler):
            def handle(valorPróprioDaInstância):
                valorPróprioDaInstância.request.settimeout(5);dados=bytearray()
                while b'\n' not in dados and len(dados)<=512:
                    fragmento_VALOR=valorPróprioDaInstância.request.recv(512)
                    if not fragmento_VALOR:return
                    dados.extend(fragmento_VALOR)
                jáRecebido.append(('tcp',bytes(dados)));valorPróprioDaInstância.request.sendall(dados)
        class datagrama_alça_solicitação(socketserver.BaseRequestHandler):
            def handle(valorPróprioDaInstância):
                dados,soquete_VALOR=valorPróprioDaInstância.request;jáRecebido.append(('udp',dados));soquete_VALOR.sendto(dados,valorPróprioDaInstância.client_address)
        valorPróprioDaInstância.conexão_visual=socketserver.ThreadingTCPServer(('127.0.0.1',porta_TCP),alça_conexão_solicitação)
        try:valorPróprioDaInstância.datagrama_visual=socketserver.ThreadingUDPServer(('127.0.0.1',UDP_porta),datagrama_alça_solicitação)
        except Exception:valorPróprioDaInstância.conexão_visual.server_close();raise
        valorPróprioDaInstância.conexão_visual.daemon_threads=valorPróprioDaInstância.datagrama_visual.daemon_threads=True
        valorPróprioDaInstância.porta_TCP=valorPróprioDaInstância.conexão_visual.server_address[1];valorPróprioDaInstância.UDP_porta=valorPróprioDaInstância.datagrama_visual.server_address[1]

    def __enter__(valorPróprioDaInstância):
        for servidor_VALOR in (valorPróprioDaInstância.conexão_visual,valorPróprioDaInstância.datagrama_visual):
            tarefaSegundoPlano=threading.Thread(target=servidor_VALOR.serve_forever,kwargs={'poll_interval':.1},daemon=True)
            tarefaSegundoPlano.start();valorPróprioDaInstância.tarefasConcorrentes.append(tarefaSegundoPlano)
        return valorPróprioDaInstância

    def __exit__(valorPróprioDaInstância,*argumento_MATRIZ):
        for servidor_VALOR in (valorPróprioDaInstância.conexão_visual,valorPróprioDaInstância.datagrama_visual):servidor_VALOR.shutdown();servidor_VALOR.server_close()
        for tarefaSegundoPlano in valorPróprioDaInstância.tarefasConcorrentes:tarefaSegundoPlano.join(timeout=1)


if __name__=='__main__':
    analisador=argparse.ArgumentParser(description=__doc__)
    analisador.add_argument('--tcp-port',type=int,default=9000);analisador.add_argument('--udp-port',type=int,default=9001)
    argumento_MATRIZ=analisador.parse_args()
    with eco_Servidores(argumento_MATRIZ.tcp_port,argumento_MATRIZ.udp_port) as eco_servidor_entrada:
        print('host TCP {}, UDP {} Preparar. 게스트 Endereço: 10.0.2.2. sair_app: Ctrl+C'.format(eco_servidor_entrada.porta_TCP,eco_servidor_entrada.UDP_porta),flush=True)
        try:
            while True:time.sleep(.2)
        except KeyboardInterrupt:pass
