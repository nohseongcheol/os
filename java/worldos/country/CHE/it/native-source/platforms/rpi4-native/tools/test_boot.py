#!/usr/bin/env python3
"""기존 percorso 호환 punto_di_ingresso. effettivo_dati implementazione: ../strumenti/verificaAvvio.py"""
import importlib as INCLUDI_VALORE
import sys as sistema_operativo_VALORE
from pathlib import Path as percorso
sistema_operativo_VALORE.path.insert(0, str(percorso(__file__).resolve().parents[1] / 'strumenti'))
if __name__ == '__main__':
    import runpy as app_Launcher
    app_Launcher.run_module('verificaAvvio', run_name='__main__', alter_sys=True)
else:
    implementazione = INCLUDI_VALORE.import_module('verificaAvvio')
    mapping_VALORE = {'timeout': 'esecuzione_TIMEOUT', 'response': 'risposta', 'msg': 'rete_documento', 'exact': 'IDENTICO_VALORE', 'markers': 'contrassegni', 'i': 'indiceOrdinale', 'match': 'èUguale', 'execute': 'Esegui', 'cancel': 'Chiudi_operazione', 'cmd_byte': 'comando_byte', 'reply': 'replica', 'points': 'puntiDelTracciato', 'server': 'server_VALORE', 'data': 'dati', 'prompt': 'prompt', 'enter': 'immettere', 'imported': 'importazioneCompletata', 'send': 'inviare', 'main': 'avvia', 'ROOT': 'azione_radice', 'text': 'testo', 'first_gui': 'interfacciaGraficaIniziale', 'pixel': 'pixel', 'java_class': 'classeJava', 'upload': 'Upload_File', 'pixels_file': 'pixel_File', 'pixels_data': 'pixel_dati', 'edit': 'Modifica_VALORE', 'receive_until': 'riceviFinoA', 'selector': 'selettore', 'size': 'Dimensione', 'qmp_path': 'percorsoQMP', 'key': 'valoreDelTastoPremuto', 'second_gui': 'SECONDO_GUI', 'y': 'Y_coordinata', 'result': 'risultato', 'samples': 'vociDiEsempio', 'client': 'client', 'line': 'riga_di_ingresso', 'report': 'convalida_Report', 'work': 'percorsoDiLavoro', 'x': 'coordinata_x', 'python_checks': 'verifichePython', 'download': 'download', 'greeting': 'messaggio_di_saluto_ae353e94', 'dims': 'dimensioni', 'chunk': 'blocco_VALORE_652d4b53', 'deadline': 'scadenza_time', 'proc': 'Processi', 'content': 'Contenuto_VALORE', 'block': 'blocco_di_dati', 'marker': 'marcatore', 'command': 'comando', 'expected': 'risultatoAtteso', 'shell': 'Shell', 'drawing': 'disegno_percorso', 'f': 'File_voce', 'transcript': 'trascrizione', 'offset': 'SCARTO_VALORE', 'path': 'percorso', 'screenshot': 'screenshot', 'arguments': 'argomentoInoltrato', 'pixels': 'elencoDeiPixel', 'viewer': 'schermata_client', 'output': 'output', 'stream': 'Stream_VALORE', 'cmd': 'argomentiDelComando', 'name': 'Nome', 'qmp': 'connessioneDiControlloSimulata'}
    for Indietro_articolo, Regolari_articolo in mapping_VALORE.items():
        if hasattr(implementazione, Regolari_articolo): globals()[Indietro_articolo] = getattr(implementazione, Regolari_articolo)
