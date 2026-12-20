#!/usr/bin/env python3
"""기존 caminho 호환 ponto_de_entrada. real_dados implementação: ../ferramentas/testarEntradaHangulRemota.py"""
import importlib as PEGAR_VALOR
import sys as SO_VALOR
from pathlib import Path as caminho
SO_VALOR.path.insert(0, str(caminho(__file__).resolve().parents[1] / 'ferramentas'))
if __name__ == '__main__':
    import runpy as app_Launcher
    app_Launcher.run_module('testarEntradaHangulRemota', run_name='__main__', alter_sys=True)
else:
    implementação = PEGAR_VALOR.import_module('testarEntradaHangulRemota')
    mapeamento_VALOR = {'wait': 'aguardarConclusão', 'typing': 'caractereIntroduzido', 'start': 'iniciar', 'profile': 'Perfil', 'focused': 'Destaques', 'serial': 'entradaSaídaSérie', 'keys': 'sequênciaDeTeclasPressionadas', 'server': 'servidor_VALOR', 'log': 'LOG_linha', 'args': 'argumento_MATRIZ', 'deadline': 'data_limite_time', 'data': 'dados', 'candidate': 'candidato', 'logs': 'registrosDoHistórico', 'kw': 'argumento_nomeado', 'number': 'valorNumérico', 'main': 'iniciar', 'ready': 'preparaçãoConcluída', 'found': 'busca_RC', 'guest': 'convidado', 'ROOT': 'ação_raiz', 'marker': 'favorito', 'text': 'texto', 'out': 'RC_dados', 'env': 'ambiente', 'f': 'Arquivo_entrada', 'port': 'número_da_porta', 'offset': 'DESLOC_VALOR', 'version': 'número_de_versão', 'p': 'dados_cargo', 'selector': 'seletor', 'xvfb': 'virtual_visor', 'display': 'visor', 'n': 'item_CONT_NÚM', 'key': 'valorDaTeclaPressionada', 'processes': 'processosEmExecução', 'rootfs': 'sistemaDeArquivosRaiz', 'xdo': 'virtual_entrada_ferramenta', 'name': 'Nome', 'window': 'Janela', 'report': 'validação_relatar', 'work': 'caminhoDeTrabalho'}
    for Anterior_item, em_dia_item in mapeamento_VALOR.items():
        if hasattr(implementação, em_dia_item): globals()[Anterior_item] = getattr(implementação, em_dia_item)
