#!/usr/bin/env python3
"""기존 pad 호환 beginpunt. werkelijk_gegevens implementatie: ../hulpmiddelen/pc_Weergave.py"""
import importlib as NEMEN_WAARDE
import sys as besturingssysteem_WAARDE
from pathlib import Path as pad
besturingssysteem_WAARDE.path.insert(0, str(pad(__file__).resolve().parents[1] / 'hulpmiddelen'))
if __name__ == '__main__':
    import runpy as app_app_lade
    app_app_lade.run_module('pc_Weergave', run_name='__main__', alter_sys=True)
else:
    implementatie = NEMEN_WAARDE.import_module('pc_Weergave')
    toewijzing_WAARDE = {'count': 'invoer_AANTAL_8f7753a1', 'special': 'specialeToets', 'error': 'fout', 'exact': 'GELIJK_WAARDE', 'network': 'net', 'closed': 'informatie_afgesloten', 'length': 'tijdsduur_WAARDE', 'opened': 'geopend', 'ftp_port': 'bestandsoverdracht_poortnummer', 'server': 'server_WAARDE', 'resources': 'Bronnen', 'data': 'gegevens', 'shift': 'SHIFT_toets', 'send': 'e_mailen', 'run_desktop': 'uitvoeren_pc', 'protocol': 'NetwerkABI', 'forwards': 'doorstuurregels', 'host': 'host', 'text': 'tekst', 'korean': 'KoreaanseTaal', 'port': 'poortnummer', 'signum': 'signaal_nummer', 'version': 'versienummer', 'parser': 'parser', 'bridge': 'brug', 'kind': 'gebied_WAARDE', 'tail': 'eindgedeelte', 'size': 'Grootte', 'previous_buttons': 'vorigeKnoppen', 'key': 'ingedrukteWaarde', 'y': 'Y_coördinaat', 'prefix': 'interlinie_tegel', 'client': 'client', 'char': 'tekengegevens', 'work': 'werkpad', 'Keyboard': 'toetsenbord', 'x': 'x_coördinaat', 'down': 'wordtIngedrukt', 'net': 'brug_invoer', 'self': 'eigenWaarde', 'mode_changed': 'modusGewijzigd', 'serial': 'seriëleInEnUitvoer', 'args': 'argument_MATRIX', 'Hangul': 'stelHangulSamen', 'chunk': 'fragmentwaarde', 'proc': 'Proces', 'Desktop': 'VERBINDEN_pc', 'buttons': 'knoppen', 'thread': 'achtergrondwerker', 'pressed': 'isIngedrukt', 'previous': 'Vorige', 'toggle': 'switch_MODUS', 'command': 'opdracht', 'sock': 'socket_WAARDE', 'frame': 'uitvoerbewerking_frame', 'ctrl': 'Ctrl', 'path': 'pad', 'cp': 'tekencodering', 'terminate': 'beëindigen', 'security': 'Beveiliging', 'vnc_port': 'VNCPoort', 'body': 'hoofdtekst', 'index': 'ZOEKEN_INDEX', 'exited': 'isAfgesloten', 'keysym': 'toets_symbool', 'output': 'uitvoer', 'keyboard': 'toetsenbord_invoer', 'interrupted': 'onderbroken', 'listener': 'ontvangen_poort', 'reader': 'Lezer', 'NetworkBridge': 'brug_3de4fe3a', 'gui': 'tekening_scherm', 'worker': 'verwerking_taak'}
    for Vorige_item, actueel_item in toewijzing_WAARDE.items():
        if hasattr(implementatie, actueel_item): globals()[Vorige_item] = getattr(implementatie, actueel_item)
