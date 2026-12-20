#!/usr/bin/env python3
"""기존 pad 호환 beginpunt. werkelijk_gegevens implementatie: ../hulpmiddelen/echoVoorbeeld.py"""
import importlib as NEMEN_WAARDE
import sys as besturingssysteem_WAARDE
from pathlib import Path as pad
besturingssysteem_WAARDE.path.insert(0, str(pad(__file__).resolve().parents[1] / 'hulpmiddelen'))
if __name__ == '__main__':
    import runpy as app_app_lade
    app_app_lade.run_module('echoVoorbeeld', run_name='__main__', alter_sys=True)
else:
    implementatie = NEMEN_WAARDE.import_module('echoVoorbeeld')
    toewijzing_WAARDE = {'data': 'gegevens', 'sock': 'socket_WAARDE', 'tcp_port': 'TCP_poort', 'chunk': 'fragmentwaarde', 'received': 'heeftOntvangen', 'self': 'eigenWaarde', 'UDP': 'datagram_greep_aanvraag', 'thread': 'achtergrondwerker', 'echo': 'echo_server_invoer', 'TCP': 'greep_verbinding_aanvraag', 'EchoServers': 'echo_Servers', 'parser': 'parser', 'server': 'server_WAARDE', 'udp_port': 'UDP_poort', 'args': 'argument_MATRIX'}
    for Vorige_item, actueel_item in toewijzing_WAARDE.items():
        if hasattr(implementatie, actueel_item): globals()[Vorige_item] = getattr(implementatie, actueel_item)
