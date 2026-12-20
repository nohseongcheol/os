#!/usr/bin/env python3
"""기존 pad 호환 beginpunt. werkelijk_gegevens implementatie: ../hulpmiddelen/test_Windows.py"""
import importlib as NEMEN_WAARDE
import sys as besturingssysteem_WAARDE
from pathlib import Path as pad
besturingssysteem_WAARDE.path.insert(0, str(pad(__file__).resolve().parents[1] / 'hulpmiddelen'))
if __name__ == '__main__':
    import runpy as app_app_lade
    app_app_lade.run_module('test_Windows', run_name='__main__', alter_sys=True)
else:
    implementatie = NEMEN_WAARDE.import_module('test_Windows')
    toewijzing_WAARDE = {'wait': 'wachtTotGereed', 'x': 'x_coördinaat', 's': 'tekenreeks_gegevens', 'xy': 'coördinatenpaar', 'sel': 'selector_a916db4e', 'seconds': 'eenheidSeconden', 'log': 'LOG_RECORD', 'at': 'actueel_functie', 'send': 'e_mailen', 'main': 'starten', 'req': 'aanvraag_WAARDE', 'hot': 'alias_WAARDE', 'pump': 'greep_gebeurtenis', 'ROOT': 'Taken_wortel', 'marker': 'markering', 'b': 'SECONDE_WAARDE', 'command': 'opdracht', 'shell': 'Shell', 'f': 'Bestand_invoer', 'color': 'pixelkleur', 'click': 'click_knop', 'k': 'derdeIndex', 'c': 'codepoint', 'r': 'teruggegevenWaarde', 'p': 'gegevens_functie', 'done': 'Voltooid_aantal', 'end': 'beëindigen_VERSCHUIVING', 'command_mode': 'opdracht_MODUS', 'key': 'ingedrukteWaarde', 'y': 'Y_coördinaat', 'pixels': 'pixellijst', 'result': 'resultaat', 'report': 'validatie_Rapport', 'dest': 'doel_WAARDE_functie', 'work': 'werkpad', 'qmp': 'nagebootsteBesturingsverbinding'}
    for Vorige_item, actueel_item in toewijzing_WAARDE.items():
        if hasattr(implementatie, actueel_item): globals()[Vorige_item] = getattr(implementatie, actueel_item)
