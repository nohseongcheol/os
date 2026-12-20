#!/usr/bin/env python3
"""기존 percorso 호환 punto_di_ingresso. effettivo_dati implementazione: ../strumenti/verificaInserimentoHangulRemoto.py"""
import importlib as INCLUDI_VALORE
import sys as sistema_operativo_VALORE
from pathlib import Path as percorso
sistema_operativo_VALORE.path.insert(0, str(percorso(__file__).resolve().parents[1] / 'strumenti'))
if __name__ == '__main__':
    import runpy as app_Launcher
    app_Launcher.run_module('verificaInserimentoHangulRemoto', run_name='__main__', alter_sys=True)
else:
    implementazione = INCLUDI_VALORE.import_module('verificaInserimentoHangulRemoto')
    mapping_VALORE = {'wait': 'attendiCompletamento', 'typing': 'carattereInserito', 'start': 'avvia', 'profile': 'Profilo', 'focused': 'Evidenziata', 'serial': 'ingressoUscitaSeriale', 'keys': 'sequenzaDeiTastiPremuti', 'server': 'server_VALORE', 'log': 'LOG_riga', 'args': 'argomento_array', 'deadline': 'scadenza_time', 'data': 'dati', 'candidate': 'candidato', 'logs': 'vociDellaCronologia', 'kw': 'argomento_predefinito', 'number': 'valoreNumerico', 'main': 'avvia', 'ready': 'preparazioneCompletata', 'found': 'Cerca_KR', 'guest': 'guest', 'ROOT': 'azione_radice', 'marker': 'marcatore', 'text': 'testo', 'out': 'KR_dati', 'env': 'ambiente', 'f': 'File_voce', 'port': 'numero_di_porta', 'offset': 'SCARTO_VALORE', 'version': 'numero_di_versione', 'p': 'dati_funzione', 'selector': 'selettore', 'xvfb': 'virtuale_display', 'display': 'display', 'n': 'articolo_CONTA_NUMERI', 'key': 'valoreDelTastoPremuto', 'processes': 'processiInEsecuzione', 'rootfs': 'fileSystemRadice', 'xdo': 'virtuale_input_strumento', 'name': 'Nome', 'window': 'Finestra', 'report': 'convalida_Report', 'work': 'percorsoDiLavoro'}
    for Indietro_articolo, Regolari_articolo in mapping_VALORE.items():
        if hasattr(implementazione, Regolari_articolo): globals()[Indietro_articolo] = getattr(implementazione, Regolari_articolo)
