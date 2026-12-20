#!/usr/bin/env python3
"""기존 pad 호환 beginpunt. werkelijk_gegevens implementatie: ../hulpmiddelen/test_pc.py"""
import importlib as NEMEN_WAARDE
import sys as besturingssysteem_WAARDE
from pathlib import Path as pad
besturingssysteem_WAARDE.path.insert(0, str(pad(__file__).resolve().parents[1] / 'hulpmiddelen'))
if __name__ == '__main__':
    import runpy as app_app_lade
    app_app_lade.run_module('test_pc', run_name='__main__', alter_sys=True)
else:
    implementatie = NEMEN_WAARDE.import_module('test_pc')
    toewijzing_WAARDE = {'x': 'x_coördinaat', 'typing': 'ingevoerdTeken', 'message': 'kennisgeving_sms', 'start': 'starten', 'down': 'wordtIngedrukt', 'exact': 'GELIJK_WAARDE', 'i': 'rangindex', 'press': 'drukToetsIn', 'rectangles': 'rechthoekenlijst', 'sym': 'symbool', 'j': 'internVolgnummer', 'deadline': 'deadline_TIJD', 'proc': 'Proces', 'data': 'gegevens', 'main': 'starten', 'w': 'aangevraagdeBreedte', 'init': 'beginwaarde', 'block': 'gegevensblok', 'ROOT': 'Taken_wortel', 'text': 'tekst', 'marker': 'markering', 'report': 'validatie_Rapport', 'until': 'totAan', 'clipboard': 'klembord_WAARDE', 'dst': 'doel_ADRES_08bbd577', 'seen': 'gezieneVermeldingen', 'poll': 'bewakerVanGereedheid', 'transcript': 'transcriptie', 'port': 'poortnummer', 'offset': 'VERSCHUIVING_WAARDE', 'h': 'aangevraagd_hoogte_WAARDE', 'src': 'oorspronkelijkAdres', 'event': 'Gebeurtenis', 'encoding': 'tekenset', 'size': 'Grootte', 'key': 'ingedrukteWaarde', 'pixels': 'pixellijst', 'y': 'Y_coördinaat', 'output': 'uitvoer', 'symbol': 'symbool_WAARDE', 'client': 'client', 'char': 'tekengegevens', 'rgb': 'RGBKleur'}
    for Vorige_item, actueel_item in toewijzing_WAARDE.items():
        if hasattr(implementatie, actueel_item): globals()[Vorige_item] = getattr(implementatie, actueel_item)
