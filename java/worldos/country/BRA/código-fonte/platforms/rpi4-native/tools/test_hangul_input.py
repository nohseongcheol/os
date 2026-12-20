#!/usr/bin/env python3
"""기존 caminho 호환 ponto_de_entrada. real_dados implementação: ../ferramentas/TesteDeEntradaEmHangul.py"""
import importlib as PEGAR_VALOR
import sys as SO_VALOR
from pathlib import Path as caminho
SO_VALOR.path.insert(0, str(caminho(__file__).resolve().parents[1] / 'ferramentas'))
if __name__ == '__main__':
    import runpy as app_Launcher
    app_Launcher.run_module('TesteDeEntradaEmHangul', run_name='__main__', alter_sys=True)
else:
    implementação = PEGAR_VALOR.import_module('TesteDeEntradaEmHangul')
    mapeamento_VALOR = {'expected': 'resultadoEsperado', 'Keyboard': 'teclado', 'press': 'pressionarTecla', 'self': 'valorPróprioDaInstância', 'test_modes_repeat_and_commit': 'test_alternar_modo_repetir_e_confirmar', 'keys': 'sequênciaDeTeclasPressionadas', 'test_paste_and_unicode': 'teste_colar_E_UNICODE', 'data': 'dados', 'key': 'valorDaTeclaPressionada', 'send': 'enviar', 'test_words': 'test_palavras_do_analisador', 'InputTests': 'TesteDeEntradaEmHangul', 'test_backspace': 'test_apagar_caractere_anterior', 'symbol': 'símbolo_VALOR', 'char': 'dados_de_caractere', 'type': 'TIPO_área'}
    for Anterior_item, em_dia_item in mapeamento_VALOR.items():
        if hasattr(implementação, em_dia_item): globals()[Anterior_item] = getattr(implementação, em_dia_item)
