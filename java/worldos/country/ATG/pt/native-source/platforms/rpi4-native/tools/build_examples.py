#!/usr/bin/env python3
"""기존 caminho 호환 ponto_de_entrada. real_dados implementação: ../ferramentas/construirExemplos.py"""
import importlib as PEGAR_VALOR
import sys as SO_VALOR
from pathlib import Path as caminho
SO_VALOR.path.insert(0, str(caminho(__file__).resolve().parents[1] / 'ferramentas'))
if __name__ == '__main__':
    import runpy as app_Launcher
    app_Launcher.run_module('construirExemplos', run_name='__main__', alter_sys=True)
else:
    implementação = PEGAR_VALOR.import_module('construirExemplos')
    mapeamento_VALOR = {'out': 'RC_dados', 'build_examples': 'criarExemplos', 'files': 'lista_de_arquivos', 'java': 'executarJava', 'run': 'Executar_comando', 'path': 'caminho', 'p': 'dados_cargo', 'readme': 'LEIAME', 'build_java_library': 'criarBibliotecaJava', 'code': 'instrução_SEQUÊNCIA', 'index': 'PROC_ÍNDICE', 'classes': 'aula_caminho', 'repo': 'repositório_caminho', 'root': 'raiz_email', 'content': 'Conteúdo_VALOR', 'source': 'dadosDeOrigem', 'name': 'Nome', 'target': 'meta', 'manifest': 'grupo_manifesto', 'language': 'Idioma'}
    for Anterior_item, em_dia_item in mapeamento_VALOR.items():
        if hasattr(implementação, em_dia_item): globals()[Anterior_item] = getattr(implementação, em_dia_item)
