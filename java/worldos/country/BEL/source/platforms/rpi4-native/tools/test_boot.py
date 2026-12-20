#!/usr/bin/env python3
"""기존 pad 호환 beginpunt. werkelijk_gegevens implementatie: ../hulpmiddelen/testOpstarten.py"""
import importlib as NEMEN_WAARDE
import sys as besturingssysteem_WAARDE
from pathlib import Path as pad
besturingssysteem_WAARDE.path.insert(0, str(pad(__file__).resolve().parents[1] / 'hulpmiddelen'))
if __name__ == '__main__':
    import runpy as app_app_lade
    app_app_lade.run_module('testOpstarten', run_name='__main__', alter_sys=True)
else:
    implementatie = NEMEN_WAARDE.import_module('testOpstarten')
    toewijzing_WAARDE = {'timeout': 'uitvoerbewerking_TIMEOUT', 'response': 'reactie_1262b476', 'msg': 'net_e_mail', 'exact': 'GELIJK_WAARDE', 'markers': 'markeringen', 'i': 'rangindex', 'match': 'isGelijk', 'execute': 'Uitvoeren', 'cancel': 'Annuleren_operatie', 'cmd_byte': 'opdracht_byte', 'reply': 'reactie', 'points': 'trajectpunten', 'server': 'server_WAARDE', 'data': 'gegevens', 'prompt': 'prompt', 'enter': 'invoeren', 'imported': 'geïmporteerd', 'send': 'e_mailen', 'main': 'starten', 'ROOT': 'Taken_wortel', 'text': 'tekst', 'first_gui': 'eersteGrafischeOmgeving', 'pixel': 'pixel', 'java_class': 'JavaKlasse', 'upload': 'Upload_Files', 'pixels_file': 'pixel_Bestand', 'pixels_data': 'pixel_gegevens', 'edit': 'Bewerk_WAARDE', 'receive_until': 'ontvangTot', 'selector': 'selector', 'size': 'Grootte', 'qmp_path': 'padNaarQMP', 'key': 'ingedrukteWaarde', 'second_gui': 'SECONDE_GUI', 'y': 'Y_coördinaat', 'result': 'resultaat', 'samples': 'voorbeeldvermeldingen', 'client': 'client', 'line': 'invoerregel', 'report': 'validatie_Rapport', 'work': 'werkpad', 'x': 'x_coördinaat', 'python_checks': 'PythonControles', 'download': 'download', 'greeting': 'Begroeting', 'dims': 'afmetingenwaarde', 'chunk': 'fragmentwaarde', 'deadline': 'deadline_TIJD', 'proc': 'Proces', 'content': 'Inhoud_WAARDE', 'block': 'gegevensblok', 'marker': 'markering', 'command': 'opdracht', 'expected': 'verwacht', 'shell': 'Shell', 'drawing': 'tekening_pad', 'f': 'Bestand_invoer', 'transcript': 'transcriptie', 'offset': 'VERSCHUIVING_WAARDE', 'path': 'pad', 'screenshot': 'schermopname', 'arguments': 'doorgestuurdArgument', 'pixels': 'pixellijst', 'viewer': 'scherm_client', 'output': 'uitvoer', 'stream': 'Stream_WAARDE', 'cmd': 'opdrachtargumenten', 'name': 'Naam', 'qmp': 'nagebootsteBesturingsverbinding'}
    for Vorige_item, actueel_item in toewijzing_WAARDE.items():
        if hasattr(implementatie, actueel_item): globals()[Vorige_item] = getattr(implementatie, actueel_item)
