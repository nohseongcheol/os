#!/usr/bin/env python3
"""기존 percorso 호환 punto_di_ingresso. effettivo_dati implementazione: ../strumenti/test_PC.py"""
import importlib as INCLUDI_VALORE
import sys as sistema_operativo_VALORE
from pathlib import Path as percorso
sistema_operativo_VALORE.path.insert(0, str(percorso(__file__).resolve().parents[1] / 'strumenti'))
if __name__ == '__main__':
    import runpy as app_Launcher
    app_Launcher.run_module('test_PC', run_name='__main__', alter_sys=True)
else:
    implementazione = INCLUDI_VALORE.import_module('test_PC')
    mapping_VALORE = {'x': 'coordinata_x', 'typing': 'carattereInserito', 'message': 'informativa_SMS', 'start': 'avvia', 'down': 'tastoInPressione', 'exact': 'IDENTICO_VALORE', 'i': 'indiceOrdinale', 'press': 'premiTasto', 'rectangles': 'elencoDeiRettangoli', 'sym': 'simbolo', 'j': 'ordinaleInterno', 'deadline': 'scadenza_time', 'proc': 'Processi', 'data': 'dati', 'main': 'avvia', 'w': 'larghezzaRichiesta', 'init': 'valoreIniziale', 'block': 'blocco_di_dati', 'ROOT': 'azione_radice', 'text': 'testo', 'marker': 'marcatore', 'report': 'convalida_Report', 'until': 'finoAlLimite', 'clipboard': 'Appunti_VALORE', 'dst': 'meta_e_mail', 'seen': 'vociGiàViste', 'poll': 'monitorDiDisponibilità', 'transcript': 'trascrizione', 'port': 'numero_di_porta', 'offset': 'SCARTO_VALORE', 'h': 'richiesto_altezza_VALORE', 'src': 'indirizzoDiOrigine', 'event': 'Evento', 'encoding': 'set_di_caratteri', 'size': 'Dimensione', 'key': 'valoreDelTastoPremuto', 'pixels': 'elencoDeiPixel', 'y': 'Y_coordinata', 'output': 'output', 'symbol': 'simbolo_VALORE', 'client': 'client', 'char': 'dati_di_tipo_carattere', 'rgb': 'coloreRGB'}
    for Indietro_articolo, Regolari_articolo in mapping_VALORE.items():
        if hasattr(implementazione, Regolari_articolo): globals()[Indietro_articolo] = getattr(implementazione, Regolari_articolo)
