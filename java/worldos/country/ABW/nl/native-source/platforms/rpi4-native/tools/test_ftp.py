#!/usr/bin/env python3
"""기존 pad 호환 beginpunt. werkelijk_gegevens implementatie: ../hulpmiddelen/test_FTP.py"""
import importlib as NEMEN_WAARDE
import sys as besturingssysteem_WAARDE
from pathlib import Path as pad
besturingssysteem_WAARDE.path.insert(0, str(pad(__file__).resolve().parents[1] / 'hulpmiddelen'))
if __name__ == '__main__':
    import runpy as app_app_lade
    app_app_lade.run_module('test_FTP', run_name='__main__', alter_sys=True)
else:
    implementatie = NEMEN_WAARDE.import_module('test_FTP')
    toewijzing_WAARDE = {'timeout': 'uitvoerbewerking_TIMEOUT', 'payload': 'payload_gegevens', 'broken': 'defect', 'linux_example': 'linuxVoorbeeld', 'chunk': 'fragmentwaarde', 'data': 'gegevens', 'proc': 'Proces', 'code': 'instructie_REEKS', 'linux': 'linuxBestand', 'archive': 'Archief', 'main': 'starten', 'net_source': 'NET_bron', 'temporary': 'tijdelijk', 'static_source': 'statisch_bron', 'java_source': 'JavaBron', 'echo': 'echo_server_invoer', 'ROOT': 'Taken_wortel', 'text': 'tekst', 'marker': 'markering', 'EchoFixture': 'EchoTestopstelling', 'command': 'opdracht', 'out': 'HR_gegevens', 'expected': 'verwacht', 'server_source': 'server_bron', 'shell': 'Shell', 'upload': 'Upload_Files', 'transcript': 'transcriptie', 'port': 'poortnummer', 'native': 'systeemeigen', 'elf': 'uitvoerbaar_bestand', 'server_udp_port': 'server_datagram_poort', 'packed': 'ingepakt', 'bridge': 'brug', 'selector': 'selector', 'end': 'beëindigen_VERSCHUIVING', 'e': 'hulpvermelding', 'ftp': 'bestandsoverdracht_verbinding', 'key': 'ingedrukteWaarde', 'bytecode': 'bytecodeInstructies', 'peer': 'peer_WAARDE', 'result': 'resultaat', 'unchanged': 'bewaardeGegevens', 'line': 'invoerregel', 'server_tcp_port': 'server_Stream_poort', 'source': 'oorspronkelijkeGegevens', 'NetworkBridge': 'brug_3de4fe3a', 'jar': 'JavaBundel', 'receive': 'ontvangen_e_mail', 'report': 'validatie_Rapport'}
    for Vorige_item, actueel_item in toewijzing_WAARDE.items():
        if hasattr(implementatie, actueel_item): globals()[Vorige_item] = getattr(implementatie, actueel_item)
