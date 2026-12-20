#!/usr/bin/env python3
"""기존 caminho 호환 ponto_de_entrada. real_dados implementação: ../ferramentas/EntradaEmHangul.py"""
import importlib as PEGAR_VALOR
import sys as SO_VALOR
from pathlib import Path as caminho
SO_VALOR.path.insert(0, str(caminho(__file__).resolve().parents[1] / 'ferramentas'))
if __name__ == '__main__':
    import runpy as app_Launcher
    app_Launcher.run_module('EntradaEmHangul', run_name='__main__', alter_sys=True)
else:
    implementação = PEGAR_VALOR.import_module('EntradaEmHangul')
    mapeamento_VALOR = {'old': 'Anterior_item', 'backspace': 'apagarCaractereAnterior', 'committed': 'textoConfirmado', 'KEYS': 'Chave_Layout', 'self': 'valorPróprioDaInstância', 'FINALS': 'consoanteFinalCompostaHangul', 'VOWELS': 'vogalMedialCompostaHangul', 'INITIAL': 'tabelaDeConsoantesIniciaisHangul', 'initial': 'consoanteInicialHangul', 'commit': 'commit_composição', 'feed': 'feed_Chave', 'vowel': 'vogalMedialHangul', 'Hangul': 'comporHangul', 'SPLIT': 'separarConsoanteFinalHangul', 'final': 'consoanteFinalHangul', 'key': 'valorDaTeclaPressionada', 'send': 'enviar', 'left': 'ladoEsquerdo', 'FINAL': 'tabelaDeConsoantesFinaisHangul', 'history': 'Histórico', 'pair': 'umPar', 'char': 'dados_de_caractere', 'VOWEL': 'tabelaDeVogaisMediaisHangul', 'right': 'DIREITA', 'value': 'VALOR', 'text': 'texto'}
    for Anterior_item, em_dia_item in mapeamento_VALOR.items():
        if hasattr(implementação, em_dia_item): globals()[Anterior_item] = getattr(implementação, em_dia_item)
