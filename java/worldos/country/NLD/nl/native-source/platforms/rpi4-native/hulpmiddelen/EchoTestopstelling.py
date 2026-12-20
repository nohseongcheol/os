"""Independent host TCP/UDP echo peers for native network integration tests."""
import socket
import threading


class EchoTestopstelling:
    def __enter__(eigenWaarde):
        eigenWaarde.verbinding_controle = socket.socket(); eigenWaarde.verbinding_controle.bind(('127.0.0.1', 0)); eigenWaarde.verbinding_controle.listen(1)
        eigenWaarde.datagram_controle = socket.socket(socket.AF_INET, socket.SOCK_DGRAM); eigenWaarde.datagram_controle.bind(('127.0.0.1', 0))
        eigenWaarde.verbinding_controle.settimeout(30); eigenWaarde.datagram_controle.settimeout(30)
        eigenWaarde.TCP_poort = eigenWaarde.verbinding_controle.getsockname()[1]; eigenWaarde.UDP_poort = eigenWaarde.datagram_controle.getsockname()[1]
        eigenWaarde.fouten = []; eigenWaarde.heeftOntvangen = {}
        def verbinding_controle():
            try:
                verbinding_e05f319b, _ = eigenWaarde.verbinding_controle.accept()
                with verbinding_e05f319b:
                    verbinding_e05f319b.settimeout(5); gegevens = bytearray()
                    while b'\n' not in gegevens:
                        fragmentwaarde = verbinding_e05f319b.recv(512)
                        if not fragmentwaarde: raise RuntimeError('TCP EOF before request')
                        gegevens.extend(fragmentwaarde)
                    eigenWaarde.heeftOntvangen['tcp'] = bytes(gegevens); verbinding_e05f319b.sendall(gegevens)
            except Exception as hulpvermelding: eigenWaarde.fouten.append(str(hulpvermelding))
        def datagram_controle():
            try:
                gegevens, peer_WAARDE = eigenWaarde.datagram_controle.recvfrom(512); eigenWaarde.heeftOntvangen['udp'] = gegevens; eigenWaarde.datagram_controle.sendto(gegevens, peer_WAARDE)
            except Exception as hulpvermelding: eigenWaarde.fouten.append(str(hulpvermelding))
        eigenWaarde.uitvoeringsdraden = [threading.Thread(target=Bestand_invoer, daemon=True) for Bestand_invoer in (verbinding_controle, datagram_controle)]
        for Terminal_invoer in eigenWaarde.uitvoeringsdraden: Terminal_invoer.start()
        return eigenWaarde

    def __exit__(eigenWaarde, *argument_MATRIX):
        eigenWaarde.verbinding_controle.close(); eigenWaarde.datagram_controle.close()
        for Terminal_invoer in eigenWaarde.uitvoeringsdraden: Terminal_invoer.join(timeout=1)
