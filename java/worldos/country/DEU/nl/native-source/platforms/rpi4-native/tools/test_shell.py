#!/usr/bin/env python3
"""기존 pad 호환 beginpunt. werkelijk_gegevens implementatie: ../hulpmiddelen/test_Shell.py"""
import importlib as NEMEN_WAARDE
import sys as besturingssysteem_WAARDE
from pathlib import Path as pad
besturingssysteem_WAARDE.path.insert(0, str(pad(__file__).resolve().parents[1] / 'hulpmiddelen'))
if __name__ == '__main__':
    import runpy as app_app_lade
    app_app_lade.run_module('test_Shell', run_name='__main__', alter_sys=True)
else:
    implementatie = NEMEN_WAARDE.import_module('test_Shell')
    toewijzing_WAARDE = {'timeout': 'uitvoerbewerking_TIMEOUT', 'x': 'x_coördinaat', 'msg': 'net_e_mail', 'i': 'rangindex', 'reply': 'reactie', 'call': 'roepAan', 'args': 'argument_MATRIX', 'chunk': 'fragmentwaarde', 'data': 'gegevens', 'proc': 'Proces', 'long_text': 'langeTekst', 'restored': 'hersteldeGegevens', 'send': 'e_mailen', 'file': 'bestand', 'main': 'starten', 'found': 'Search_HR', 'ROOT': 'Taken_wortel', 'text': 'tekst', 'marker': 'markering', 'command': 'opdracht', 'expected': 'verwacht', 'pixel': 'pixel', 'shell': 'Shell', 'poll': 'bewakerVanGereedheid', 'transcript': 'transcriptie', 'end': 'beëindigen_VERSCHUIVING', 'image': 'kopie', 'key': 'ingedrukteWaarde', 'y': 'Y_coördinaat', 'output': 'uitvoer', 'result': 'resultaat', 'client': 'client', 'line': 'invoerregel', 'stream': 'Stream_WAARDE', 'name': 'Naam', 'value': 'WAARDE', 'receive': 'ontvangen_e_mail', 'report': 'validatie_Rapport', 'work': 'werkpad', 'qmp': 'nagebootsteBesturingsverbinding'}
    for Vorige_item, actueel_item in toewijzing_WAARDE.items():
        if hasattr(implementatie, actueel_item): globals()[Vorige_item] = getattr(implementatie, actueel_item)
