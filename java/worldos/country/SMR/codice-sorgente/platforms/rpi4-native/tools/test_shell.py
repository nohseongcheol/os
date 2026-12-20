#!/usr/bin/env python3
"""기존 percorso 호환 punto_di_ingresso. effettivo_dati implementazione: ../strumenti/test_Shell.py"""
import importlib as INCLUDI_VALORE
import sys as sistema_operativo_VALORE
from pathlib import Path as percorso
sistema_operativo_VALORE.path.insert(0, str(percorso(__file__).resolve().parents[1] / 'strumenti'))
if __name__ == '__main__':
    import runpy as app_Launcher
    app_Launcher.run_module('test_Shell', run_name='__main__', alter_sys=True)
else:
    implementazione = INCLUDI_VALORE.import_module('test_Shell')
    mapping_VALORE = {'timeout': 'esecuzione_TIMEOUT', 'x': 'coordinata_x', 'msg': 'rete_documento', 'i': 'indiceOrdinale', 'reply': 'replica', 'call': 'invocaRoutine', 'args': 'argomento_array', 'chunk': 'blocco_VALORE_652d4b53', 'data': 'dati', 'proc': 'Processi', 'long_text': 'testoLungo', 'restored': 'datiRipristinati', 'send': 'inviare', 'file': 'file', 'main': 'avvia', 'found': 'Cerca_KR', 'ROOT': 'azione_radice', 'text': 'testo', 'marker': 'marcatore', 'command': 'comando', 'expected': 'risultatoAtteso', 'pixel': 'pixel', 'shell': 'Shell', 'poll': 'monitorDiDisponibilità', 'transcript': 'trascrizione', 'end': 'chiudere_SCARTO', 'image': 'foto', 'key': 'valoreDelTastoPremuto', 'y': 'Y_coordinata', 'output': 'output', 'result': 'risultato', 'client': 'client', 'line': 'riga_di_ingresso', 'stream': 'Stream_VALORE', 'name': 'Nome', 'value': 'VALORE', 'receive': 'ricevere_documento', 'report': 'convalida_Report', 'work': 'percorsoDiLavoro', 'qmp': 'connessioneDiControlloSimulata'}
    for Indietro_articolo, Regolari_articolo in mapping_VALORE.items():
        if hasattr(implementazione, Regolari_articolo): globals()[Indietro_articolo] = getattr(implementazione, Regolari_articolo)
