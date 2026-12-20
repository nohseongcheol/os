#!/usr/bin/env python3
"""기존 pad 호환 beginpunt. werkelijk_gegevens implementatie: ../hulpmiddelen/maken_kopie.py"""
import importlib as NEMEN_WAARDE
import sys as besturingssysteem_WAARDE
from pathlib import Path as pad
besturingssysteem_WAARDE.path.insert(0, str(pad(__file__).resolve().parents[1] / 'hulpmiddelen'))
if __name__ == '__main__':
    import runpy as app_app_lade
    app_app_lade.run_module('maken_kopie', run_name='__main__', alter_sys=True)
else:
    implementatie = NEMEN_WAARDE.import_module('maken_kopie')
    toewijzing_WAARDE = {'total': 'totaal_capaciteit', 'start': 'starten', 'firmware': 'firmware_WAARDE', 'files': 'bestandslijst', 'archive_base': 'Archief_BASIS', 'partition': 'partitie_Bestand', 'archive': 'Archief', 'main': 'starten', 'block': 'gegevensblok', 'ROOT': 'Taken_wortel', 'boot': 'opstartpad', 'stage': 'fase_WAARDE', 'out': 'HR_gegevens', 'expected': 'verwacht', 'f': 'Bestand_invoer', 'src': 'oorspronkelijkAdres', 'path': 'pad', 'p': 'gegevens_functie', 'extracted': 'uitgepaktOnderdeel', 'member': 'lid', 'mbr': 'hoofdopstartrecord', 'image': 'kopie', 'sector_count': 'aantalSectoren', 'dist': 'distributie_pad', 'sha': 'berekenHash', 'license_': 'licentie', 'source': 'oorspronkelijkeGegevens', 'name': 'Naam', 'value': 'WAARDE', 'manifest': 'bundel_manifest', 'dest': 'doel_WAARDE_functie', 'work': 'werkpad'}
    for Vorige_item, actueel_item in toewijzing_WAARDE.items():
        if hasattr(implementatie, actueel_item): globals()[Vorige_item] = getattr(implementatie, actueel_item)
