#!/usr/bin/env python3
"""Nederlands 네트워크 예제용 host TCP/UDP 응답기 (localhost)."""
import argparse
import socketserver
import threading
import time


class echo_Servers:
    def __init__(eigenWaarde,TCP_poort=0,UDP_poort=0):
        eigenWaarde.heeftOntvangen=[];eigenWaarde.uitvoeringsdraden=[]
        heeftOntvangen=eigenWaarde.heeftOntvangen
        class greep_verbinding_aanvraag(socketserver.BaseRequestHandler):
            def handle(eigenWaarde):
                eigenWaarde.request.settimeout(5);gegevens=bytearray()
                while b'\n' not in gegevens and len(gegevens)<=512:
                    fragmentwaarde=eigenWaarde.request.recv(512)
                    if not fragmentwaarde:return
                    gegevens.extend(fragmentwaarde)
                heeftOntvangen.append(('tcp',bytes(gegevens)));eigenWaarde.request.sendall(gegevens)
        class datagram_greep_aanvraag(socketserver.BaseRequestHandler):
            def handle(eigenWaarde):
                gegevens,socket_WAARDE=eigenWaarde.request;heeftOntvangen.append(('udp',gegevens));socket_WAARDE.sendto(gegevens,eigenWaarde.client_address)
        eigenWaarde.verbinding_controle=socketserver.ThreadingTCPServer(('127.0.0.1',TCP_poort),greep_verbinding_aanvraag)
        try:eigenWaarde.datagram_controle=socketserver.ThreadingUDPServer(('127.0.0.1',UDP_poort),datagram_greep_aanvraag)
        except Exception:eigenWaarde.verbinding_controle.server_close();raise
        eigenWaarde.verbinding_controle.daemon_threads=eigenWaarde.datagram_controle.daemon_threads=True
        eigenWaarde.TCP_poort=eigenWaarde.verbinding_controle.server_address[1];eigenWaarde.UDP_poort=eigenWaarde.datagram_controle.server_address[1]

    def __enter__(eigenWaarde):
        for server_WAARDE in (eigenWaarde.verbinding_controle,eigenWaarde.datagram_controle):
            achtergrondwerker=threading.Thread(target=server_WAARDE.serve_forever,kwargs={'poll_interval':.1},daemon=True)
            achtergrondwerker.start();eigenWaarde.uitvoeringsdraden.append(achtergrondwerker)
        return eigenWaarde

    def __exit__(eigenWaarde,*argument_MATRIX):
        for server_WAARDE in (eigenWaarde.verbinding_controle,eigenWaarde.datagram_controle):server_WAARDE.shutdown();server_WAARDE.server_close()
        for achtergrondwerker in eigenWaarde.uitvoeringsdraden:achtergrondwerker.join(timeout=1)


if __name__=='__main__':
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--tcp-port',type=int,default=9000);parser.add_argument('--udp-port',type=int,default=9001)
    argument_MATRIX=parser.parse_args()
    with echo_Servers(argument_MATRIX.tcp_port,argument_MATRIX.udp_port) as echo_server_invoer:
        print('host TCP {}, UDP {} Bereid_voor. 게스트 ADRES: 10.0.2.2. Einde_app: Ctrl+C'.format(echo_server_invoer.TCP_poort,echo_server_invoer.UDP_poort),flush=True)
        try:
            while True:time.sleep(.2)
        except KeyboardInterrupt:pass
