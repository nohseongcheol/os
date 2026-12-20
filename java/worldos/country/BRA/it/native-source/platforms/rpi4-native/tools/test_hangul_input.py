#!/usr/bin/env python3
"""기존 percorso 호환 punto_di_ingresso. effettivo_dati implementazione: ../strumenti/VerificaInserimentoHangul.py"""
import importlib as INCLUDI_VALORE
import sys as sistema_operativo_VALORE
from pathlib import Path as percorso
sistema_operativo_VALORE.path.insert(0, str(percorso(__file__).resolve().parents[1] / 'strumenti'))
if __name__ == '__main__':
    import runpy as app_Launcher
    app_Launcher.run_module('VerificaInserimentoHangul', run_name='__main__', alter_sys=True)
else:
    implementazione = INCLUDI_VALORE.import_module('VerificaInserimentoHangul')
    mapping_VALORE = {'expected': 'risultatoAtteso', 'Keyboard': 'tastiera', 'press': 'premiTasto', 'self': 'valoreProprioDellIstanza', 'test_modes_repeat_and_commit': 'test_alterna_modalità_ripete_e_conferma', 'keys': 'sequenzaDeiTastiPremuti', 'test_paste_and_unicode': 'test_incollare_E_UNICODE', 'data': 'dati', 'key': 'valoreDelTastoPremuto', 'send': 'inviare', 'test_words': 'test_elementi_lessicali', 'InputTests': 'VerificaInserimentoHangul', 'test_backspace': 'test_cancella_il_carattere_precedente', 'symbol': 'simbolo_VALORE', 'char': 'dati_di_tipo_carattere', 'type': 'TIPO_area'}
    for Indietro_articolo, Regolari_articolo in mapping_VALORE.items():
        if hasattr(implementazione, Regolari_articolo): globals()[Indietro_articolo] = getattr(implementazione, Regolari_articolo)
