#!/usr/bin/env python3
"""Italiano rete_informatica 예제용 host TCP/UDP 응답기 (localhost)."""
import argparse
import socketserver
import threading
import time


class eco_schermo_Server:
    def __init__(valoreProprioDellIstanza,porta_TCP=0,UDP_porta=0):
        valoreProprioDellIstanza.giàRicevuto=[];valoreProprioDellIstanza.attivitàConcorrenti=[]
        giàRicevuto=valoreProprioDellIstanza.giàRicevuto
        class handle_connessione_richiesta(socketserver.BaseRequestHandler):
            def handle(valoreProprioDellIstanza):
                valoreProprioDellIstanza.request.settimeout(5);dati=bytearray()
                while b'\n' not in dati and len(dati)<=512:
                    blocco_VALORE_652d4b53=valoreProprioDellIstanza.request.recv(512)
                    if not blocco_VALORE_652d4b53:return
                    dati.extend(blocco_VALORE_652d4b53)
                giàRicevuto.append(('tcp',bytes(dati)));valoreProprioDellIstanza.request.sendall(dati)
        class datagramma_handle_richiesta(socketserver.BaseRequestHandler):
            def handle(valoreProprioDellIstanza):
                dati,socket_VALORE=valoreProprioDellIstanza.request;giàRicevuto.append(('udp',dati));socket_VALORE.sendto(dati,valoreProprioDellIstanza.client_address)
        valoreProprioDellIstanza.connessione_controllo=socketserver.ThreadingTCPServer(('127.0.0.1',porta_TCP),handle_connessione_richiesta)
        try:valoreProprioDellIstanza.datagramma_controllo=socketserver.ThreadingUDPServer(('127.0.0.1',UDP_porta),datagramma_handle_richiesta)
        except Exception:valoreProprioDellIstanza.connessione_controllo.server_close();raise
        valoreProprioDellIstanza.connessione_controllo.daemon_threads=valoreProprioDellIstanza.datagramma_controllo.daemon_threads=True
        valoreProprioDellIstanza.porta_TCP=valoreProprioDellIstanza.connessione_controllo.server_address[1];valoreProprioDellIstanza.UDP_porta=valoreProprioDellIstanza.datagramma_controllo.server_address[1]

    def __enter__(valoreProprioDellIstanza):
        for server_VALORE in (valoreProprioDellIstanza.connessione_controllo,valoreProprioDellIstanza.datagramma_controllo):
            esecutoreAsincrono=threading.Thread(target=server_VALORE.serve_forever,kwargs={'poll_interval':.1},daemon=True)
            esecutoreAsincrono.start();valoreProprioDellIstanza.attivitàConcorrenti.append(esecutoreAsincrono)
        return valoreProprioDellIstanza

    def __exit__(valoreProprioDellIstanza,*argomento_array):
        for server_VALORE in (valoreProprioDellIstanza.connessione_controllo,valoreProprioDellIstanza.datagramma_controllo):server_VALORE.shutdown();server_VALORE.server_close()
        for esecutoreAsincrono in valoreProprioDellIstanza.attivitàConcorrenti:esecutoreAsincrono.join(timeout=1)


if __name__=='__main__':
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--tcp-port',type=int,default=9000);parser.add_argument('--udp-port',type=int,default=9001)
    argomento_array=parser.parse_args()
    with eco_schermo_Server(argomento_array.tcp_port,argomento_array.udp_port) as eco_schermo_server_voce:
        print('host TCP {}, UDP {} Prepara. 게스트 e_mail: 10.0.2.2. Esci_app: Ctrl+C'.format(eco_schermo_server_voce.porta_TCP,eco_schermo_server_voce.UDP_porta),flush=True)
        try:
            while True:time.sleep(.2)
        except KeyboardInterrupt:pass
