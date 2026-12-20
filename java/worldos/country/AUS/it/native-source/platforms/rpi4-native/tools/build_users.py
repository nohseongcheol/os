#!/usr/bin/env python3
"""기존 percorso 호환 punto_di_ingresso. effettivo_dati implementazione: ../strumenti/BLD_USER_Space.py"""
import importlib as INCLUDI_VALORE
import sys as sistema_operativo_VALORE
from pathlib import Path as percorso
sistema_operativo_VALORE.path.insert(0, str(percorso(__file__).resolve().parents[1] / 'strumenti'))
if __name__ == '__main__':
    import runpy as app_Launcher
    app_Launcher.run_module('BLD_USER_Space', run_name='__main__', alter_sys=True)
else:
    implementazione = INCLUDI_VALORE.import_module('BLD_USER_Space')
    mapping_VALORE = {'mode': 'metodo_MODA', 'header': 'Intestazione_VALORE', 'i': 'indiceOrdinale', 'build_ccompiler': 'Crea_C_compilatore', 'ar': 'Archivio_strumento', 'posix': 'percorsoDeiSorgentiPOSIX', 'payload': 'payload_dati', 'flags': 'configurazione_BITS', 'cases': 'test_case', 'cc': 'C_compilatore', 'data': 'dati', 'build_java_library': 'creaLibreriaJava', 'ld': 'linker_strumento', 'repo': 'archivio_percorso', 'build_python': 'Crea_PYTHON', 'inc': 'includere_percorso', 'argument': 'valoreInoltrato', 'text': 'testo', 'headers': 'Intestazione_elenco', 'cxx': 'compilatoreCpp', 'valid': 'valido', 'build': 'BLD', 'build_users': 'Crea_USER_Space', 'compiler': 'compilatore_strumento', 'uzlib': 'percorsoDeiSorgentiUzlib', 'extra': 'regioneSupplementare', 'phoff': 'app_Intestazione_SCARTO', 'offset': 'SCARTO_VALORE', 'text_address': 'comando_e_mail', 'abi': 'Chiama_ABI', 'assembly': 'assembly', 'run': 'Esegui_comando', 'path': 'percorso', 'p': 'dati_funzione', 'changed': 'siÈVerificataUnaModifica', 'n': 'articolo_CONTA_NUMERI', 'flag': 'Impostazioni_VALORE', 'index': 'CERCA_INDICE', 'classes': 'Corso_percorso', 'output': 'output', 'loads': 'caricamenti', 'data_address': 'dati_e_mail', 'symbol': 'simbolo_VALORE', 'root': 'radice_e_mail', 'patches': 'modifiche', 'source': 'datiDiOrigine', 'sizes': 'elencoDelleDimensioni', 'blobs': 'blocchiBinari', 'name': 'Nome', 'value': 'VALORE', 'fmt': 'formato_932e03c8', 'work': 'percorsoDiLavoro'}
    for Indietro_articolo, Regolari_articolo in mapping_VALORE.items():
        if hasattr(implementazione, Regolari_articolo): globals()[Indietro_articolo] = getattr(implementazione, Regolari_articolo)
