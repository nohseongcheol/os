#!/usr/bin/env python3
"""기존 percorso 호환 punto_di_ingresso. effettivo_dati implementazione: ../strumenti/PC_Vista.py"""
import importlib as INCLUDI_VALORE
import sys as sistema_operativo_VALORE
from pathlib import Path as percorso
sistema_operativo_VALORE.path.insert(0, str(percorso(__file__).resolve().parents[1] / 'strumenti'))
if __name__ == '__main__':
    import runpy as app_Launcher
    app_Launcher.run_module('PC_Vista', run_name='__main__', alter_sys=True)
else:
    implementazione = INCLUDI_VALORE.import_module('PC_Vista')
    mapping_VALORE = {'count': 'voce_CONTA_NUMERI', 'special': 'tastoSpeciale', 'error': 'errore', 'exact': 'IDENTICO_VALORE', 'network': 'rete', 'closed': 'reparto_IT_chiusa', 'length': 'durata_VALORE', 'opened': 'aperturaEseguita', 'ftp_port': 'trasferimento_di_file_numero_di_porta', 'server': 'server_VALORE', 'resources': 'Risorse', 'data': 'dati', 'shift': 'tasto_MAIUSC', 'send': 'inviare', 'run_desktop': 'eseguire_PC', 'protocol': 'rete_ABI', 'forwards': 'regoleDiInoltro', 'host': 'host', 'text': 'testo', 'korean': 'linguaCoreana', 'port': 'numero_di_porta', 'signum': 'segnale_numero', 'version': 'numero_di_versione', 'parser': 'parser', 'bridge': 'bridge', 'kind': 'Valore_categoria', 'tail': 'parteFinale', 'size': 'Dimensione', 'previous_buttons': 'pulsantiPrecedenti', 'key': 'valoreDelTastoPremuto', 'y': 'Y_coordinata', 'prefix': 'interlinea_parte', 'client': 'client', 'char': 'dati_di_tipo_carattere', 'work': 'percorsoDiLavoro', 'Keyboard': 'tastiera', 'x': 'coordinata_x', 'down': 'tastoInPressione', 'net': 'bridge_voce', 'self': 'valoreProprioDellIstanza', 'mode_changed': 'cambioDiModalità', 'serial': 'ingressoUscitaSeriale', 'args': 'argomento_array', 'Hangul': 'componiHangul', 'chunk': 'blocco_VALORE_652d4b53', 'proc': 'Processi', 'Desktop': 'CONNETTI_PC', 'buttons': 'elencoDeiPulsanti', 'thread': 'esecutoreAsincrono', 'pressed': 'èPremuto', 'previous': 'Indietro', 'toggle': 'SWITCH_MODA', 'command': 'comando', 'sock': 'socket_VALORE', 'frame': 'esecuzione_frame', 'ctrl': 'CTRL', 'path': 'percorso', 'cp': 'codifica_dei_caratteri', 'terminate': 'terminare', 'security': 'Sicurezza', 'vnc_port': 'portaVNC', 'body': 'corpo_del_testo', 'index': 'CERCA_INDICE', 'exited': 'esecuzioneTerminata', 'keysym': 'tasto_simbolo', 'output': 'output', 'keyboard': 'tastiera_voce', 'interrupted': 'interruzioneRicevuta', 'listener': 'porta_di_ricezione', 'reader': 'Lettore', 'NetworkBridge': 'bridge_3de4fe3a', 'gui': 'disegno_schermata', 'worker': 'elaborazione_task'}
    for Indietro_articolo, Regolari_articolo in mapping_VALORE.items():
        if hasattr(implementazione, Regolari_articolo): globals()[Indietro_articolo] = getattr(implementazione, Regolari_articolo)
