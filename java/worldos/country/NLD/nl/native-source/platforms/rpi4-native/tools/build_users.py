#!/usr/bin/env python3
"""기존 pad 호환 beginpunt. werkelijk_gegevens implementatie: ../hulpmiddelen/build_gebruiker_Space.py"""
import importlib as NEMEN_WAARDE
import sys as besturingssysteem_WAARDE
from pathlib import Path as pad
besturingssysteem_WAARDE.path.insert(0, str(pad(__file__).resolve().parents[1] / 'hulpmiddelen'))
if __name__ == '__main__':
    import runpy as app_app_lade
    app_app_lade.run_module('build_gebruiker_Space', run_name='__main__', alter_sys=True)
else:
    implementatie = NEMEN_WAARDE.import_module('build_gebruiker_Space')
    toewijzing_WAARDE = {'mode': 'methode_MODUS', 'header': 'header_WAARDE', 'i': 'rangindex', 'build_ccompiler': 'maken_C_compiler', 'ar': 'Archief_hulpmiddel', 'posix': 'padNaarPOSIXBroncode', 'payload': 'payload_gegevens', 'flags': 'configuratie_BITS', 'cases': 'test_case', 'cc': 'C_compiler', 'data': 'gegevens', 'build_java_library': 'maakJavaBibliotheek', 'ld': 'linker_hulpmiddel', 'repo': 'opslagplaats_pad', 'build_python': 'maken_PYTHON', 'inc': 'bevatten_pad', 'argument': 'doorgestuurdeWaarde', 'text': 'tekst', 'headers': 'header_Lijst', 'cxx': 'CppCompiler', 'valid': 'geldig', 'build': 'build', 'build_users': 'maken_gebruiker_Space', 'compiler': 'compiler_hulpmiddel', 'uzlib': 'padNaarUzlibBroncode', 'extra': 'aanvullendGebied', 'phoff': 'app_header_VERSCHUIVING', 'offset': 'VERSCHUIVING_WAARDE', 'text_address': 'opdracht_ADRES', 'abi': 'AanroepABI', 'assembly': 'assembly', 'run': 'Uitvoeren_opdracht', 'path': 'pad', 'p': 'gegevens_functie', 'changed': 'gewijzigd', 'n': 'item_AANTAL', 'flag': 'Instellingen_WAARDE', 'index': 'ZOEKEN_INDEX', 'classes': 'les_pad', 'output': 'uitvoer', 'loads': 'laadbewerkingen', 'data_address': 'gegevens_ADRES', 'symbol': 'symbool_WAARDE', 'root': 'wortel_ADRES', 'patches': 'wijzigingen', 'source': 'oorspronkelijkeGegevens', 'sizes': 'groottes', 'blobs': 'binaireGegevensblokken', 'name': 'Naam', 'value': 'WAARDE', 'fmt': 'indeling', 'work': 'werkpad'}
    for Vorige_item, actueel_item in toewijzing_WAARDE.items():
        if hasattr(implementatie, actueel_item): globals()[Vorige_item] = getattr(implementatie, actueel_item)
