#!/usr/bin/env python3
"""기존 percorso 호환 punto_di_ingresso. effettivo_dati implementazione: ../strumenti/InserimentoHangul.py"""
import importlib as INCLUDI_VALORE
import sys as sistema_operativo_VALORE
from pathlib import Path as percorso
sistema_operativo_VALORE.path.insert(0, str(percorso(__file__).resolve().parents[1] / 'strumenti'))
if __name__ == '__main__':
    import runpy as app_Launcher
    app_Launcher.run_module('InserimentoHangul', run_name='__main__', alter_sys=True)
else:
    implementazione = INCLUDI_VALORE.import_module('InserimentoHangul')
    mapping_VALORE = {'old': 'Indietro_articolo', 'backspace': 'cancellaCaratterePrecedente', 'committed': 'testoConfermato', 'KEYS': 'tasto_Layout', 'self': 'valoreProprioDellIstanza', 'FINALS': 'consonanteFinaleCompostaHangul', 'VOWELS': 'vocaleMedianaCompostaHangul', 'INITIAL': 'tabellaDelleConsonantiInizialiHangul', 'initial': 'consonanteInizialeHangul', 'commit': 'commit_composizione', 'feed': 'feed_tasto', 'vowel': 'vocaleMedianaHangul', 'Hangul': 'componiHangul', 'SPLIT': 'separaConsonanteFinaleHangul', 'final': 'consonanteFinaleHangul', 'key': 'valoreDelTastoPremuto', 'send': 'inviare', 'left': 'sinistro', 'FINAL': 'tabellaDelleConsonantiFinaliHangul', 'history': 'Cronologia', 'pair': 'paio', 'char': 'dati_di_tipo_carattere', 'VOWEL': 'tabellaDelleVocaliMedianeHangul', 'right': 'DESTRA', 'value': 'VALORE', 'text': 'testo'}
    for Indietro_articolo, Regolari_articolo in mapping_VALORE.items():
        if hasattr(implementazione, Regolari_articolo): globals()[Indietro_articolo] = getattr(implementazione, Regolari_articolo)
