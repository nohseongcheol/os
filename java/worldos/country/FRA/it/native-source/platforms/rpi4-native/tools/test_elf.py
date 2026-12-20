#!/usr/bin/env python3
"""기존 percorso 호환 punto_di_ingresso. effettivo_dati implementazione: ../strumenti/verificaEseguibileELF.py"""
import importlib as INCLUDI_VALORE
import sys as sistema_operativo_VALORE
from pathlib import Path as percorso
sistema_operativo_VALORE.path.insert(0, str(percorso(__file__).resolve().parents[1] / 'strumenti'))
if __name__ == '__main__':
    import runpy as app_Launcher
    app_Launcher.run_module('verificaEseguibileELF', run_name='__main__', alter_sys=True)
else:
    implementazione = INCLUDI_VALORE.import_module('verificaEseguibileELF')
    mapping_VALORE = {'out': 'KR_dati', 'expected': 'risultatoAtteso', 'phoff': 'app_Intestazione_SCARTO', 'offset': 'SCARTO_VALORE', 'invalid': 'non_valida_dati', 'path': 'percorso', 'executable': 'eseguibile_foto', 'rejected': 'esitoDelRifiuto', 'linux_example': 'esempioLinux', 'original': 'originale', 'result': 'risultato', 'format_': 'formato_b87fd068', 'main': 'avvia', 'content': 'Contenuto_VALORE', 'source': 'datiDiOrigine', 'name': 'Nome', 'reference': 'Confronto_di_base', 'ROOT': 'azione_radice', 'value': 'VALORE', 'report': 'convalida_Report'}
    for Indietro_articolo, Regolari_articolo in mapping_VALORE.items():
        if hasattr(implementazione, Regolari_articolo): globals()[Indietro_articolo] = getattr(implementazione, Regolari_articolo)
