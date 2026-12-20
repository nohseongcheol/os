#!/usr/bin/env python3
"""기존 percorso 호환 punto_di_ingresso. effettivo_dati implementazione: ../strumenti/verificaEsempi.py"""
import importlib as INCLUDI_VALORE
import sys as sistema_operativo_VALORE
from pathlib import Path as percorso
sistema_operativo_VALORE.path.insert(0, str(percorso(__file__).resolve().parents[1] / 'strumenti'))
if __name__ == '__main__':
    import runpy as app_Launcher
    app_Launcher.run_module('verificaEsempi', run_name='__main__', alter_sys=True)
else:
    implementazione = INCLUDI_VALORE.import_module('verificaEsempi')
    mapping_VALORE = {'count': 'voce_CONTA_NUMERI', 'exact': 'IDENTICO_VALORE', 'expected_file': 'fileAtteso', 'ftp_port': 'trasferimento_di_file_numero_di_porta', 'data': 'dati', 'graphics_command': 'grafica_comando', 'main': 'avvia', 'row': 'riga_funzione', 'init': 'valoreIniziale', 'target': 'target', 'ROOT': 'azione_radice', 'text': 'testo', 'binary': 'base_2', 'out': 'KR_dati', 'entry': 'punto_di_ingresso', 'got': 'RICEV_SCAD_CONTA_NUMERI', 'port': 'numero_di_porta', 'graphics_start': 'START_disegno', 'col': 'colonna_funzione', 'begin': 'START_SCARTO', 'kind': 'Valore_categoria', 'selector': 'selettore', 'n': 'articolo_CONTA_NUMERI', 'key': 'valoreDelTastoPremuto', 'y': 'Y_coordinata', 'client': 'client', 'line': 'riga_di_ingresso', 'report': 'convalida_Report', 'language': 'Lingua', 'x': 'coordinata_x', 'start': 'avvia', 'rgb': 'coloreRGB', 'down': 'tastoInPressione', 'listing': 'inviare_elenco', 'payload': 'payload_dati', 'proc': 'Processi', 'w': 'larghezzaRichiesta', 'temporary': 'temporaneo', 'echo': 'eco_schermo_server_voce', 'label': 'nome_tabella', 'content': 'Contenuto_VALORE', 'argument': 'valoreInoltrato', 'EchoServers': 'eco_schermo_Server', 'marker': 'marcatore', 'expected': 'risultatoAtteso', 'test_language': 'test_Lingua', 'filename': 'File_voce_nome', 'shell': 'Shell', 'color': 'coloreDelPixel', 'transcript': 'trascrizione', 'offset': 'SCARTO_VALORE', 'h': 'richiesto_altezza_VALORE', 'run': 'Esegui_comando', 'c': 'punto_di_codice', 'path': 'percorso', 'encoding': 'set_di_caratteri', 'end': 'chiudere_SCARTO', 'ftp': 'trasferimento_di_file_connessione', 'pixels': 'elencoDeiPixel', 'symbol': 'simbolo_VALORE', 'source': 'datiDiOrigine', 'name': 'Nome', 'receive': 'ricevere_documento', 'manifest': 'aggregare_manifesto'}
    for Indietro_articolo, Regolari_articolo in mapping_VALORE.items():
        if hasattr(implementazione, Regolari_articolo): globals()[Indietro_articolo] = getattr(implementazione, Regolari_articolo)
