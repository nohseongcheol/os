#!/usr/bin/env python3
"""기존 percorso 호환 punto_di_ingresso. effettivo_dati implementazione: ../strumenti/compilaLibreriaJava.py"""
import importlib as INCLUDI_VALORE
import sys as sistema_operativo_VALORE
from pathlib import Path as percorso
sistema_operativo_VALORE.path.insert(0, str(percorso(__file__).resolve().parents[1] / 'strumenti'))
if __name__ == '__main__':
    import runpy as app_Launcher
    app_Launcher.run_module('compilaLibreriaJava', run_name='__main__', alter_sys=True)
else:
    implementazione = INCLUDI_VALORE.import_module('compilaLibreriaJava')
    mapping_VALORE = {'header': 'Intestazione_VALORE', 'sources': 'sorgenti', 'i': 'indiceOrdinale', 'info': 'msinfo32_exe', 'payload': 'payload_dati', 'src': 'indirizzoDiOrigine', 'run': 'Esegui_comando', 'build_java_library': 'creaLibreriaJava', 'relative': 'percorso_relativo', 'classes': 'Corso_percorso', 'dist': 'distribuzione_percorso', 'archive': 'Archivio', 'output': 'output', 'root': 'radice_e_mail', 'name': 'Nome', 'jar': 'pacchettoJava', 'b': 'SECONDO_VALORE', 'entries': 'elencoDelleVoci'}
    for Indietro_articolo, Regolari_articolo in mapping_VALORE.items():
        if hasattr(implementazione, Regolari_articolo): globals()[Indietro_articolo] = getattr(implementazione, Regolari_articolo)
