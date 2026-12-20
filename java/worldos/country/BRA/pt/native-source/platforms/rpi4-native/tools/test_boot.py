#!/usr/bin/env python3
"""기존 caminho 호환 ponto_de_entrada. real_dados implementação: ../ferramentas/testarArranque.py"""
import importlib as PEGAR_VALOR
import sys as SO_VALOR
from pathlib import Path as caminho
SO_VALOR.path.insert(0, str(caminho(__file__).resolve().parents[1] / 'ferramentas'))
if __name__ == '__main__':
    import runpy as app_Launcher
    app_Launcher.run_module('testarArranque', run_name='__main__', alter_sys=True)
else:
    implementação = PEGAR_VALOR.import_module('testarArranque')
    mapeamento_VALOR = {'timeout': 'execução_TEMPOLIMITE', 'response': 'réplica', 'msg': 'rede_email', 'exact': 'EXATO_VALOR', 'markers': 'marcadores', 'i': 'índiceOrdinal', 'match': 'éIgual', 'execute': 'Executar', 'cancel': 'Close_cirurgia', 'cmd_byte': 'comando_byte', 'reply': 'resposta', 'points': 'pontosDoTraçado', 'server': 'servidor_VALOR', 'data': 'dados', 'prompt': 'aviso_1dd14da4', 'enter': 'inserir', 'imported': 'foiImportado', 'send': 'enviar', 'main': 'iniciar', 'ROOT': 'ação_raiz', 'text': 'texto', 'first_gui': 'interfaceGráficaInicial', 'pixel': 'pixel', 'java_class': 'classeJava', 'upload': 'Upload_Arquivos', 'pixels_file': 'pixel_Arquivo', 'pixels_data': 'pixel_dados', 'edit': 'Editar_VALOR', 'receive_until': 'receberAté', 'selector': 'seletor', 'size': 'Tamanho', 'qmp_path': 'caminhoQMP', 'key': 'valorDaTeclaPressionada', 'second_gui': 'SEGUNDO_GUI', 'y': 'Y_coordenada', 'result': 'resultado', 'samples': 'entradasDeExemplo', 'client': 'cliente', 'line': 'linha_de_entrada', 'report': 'validação_relatar', 'work': 'caminhoDeTrabalho', 'x': 'coordenada_X', 'python_checks': 'verificaçõesPython', 'download': 'baixar', 'greeting': 'saudação_ae353e94', 'dims': 'dimensões', 'chunk': 'fragmento_VALOR', 'deadline': 'data_limite_time', 'proc': 'Processo', 'content': 'Conteúdo_VALOR', 'block': 'bloco_de_dados', 'marker': 'favorito', 'command': 'comando', 'expected': 'resultadoEsperado', 'shell': 'shell', 'drawing': 'desenho_caminho', 'f': 'Arquivo_entrada', 'transcript': 'transcrição', 'offset': 'DESLOC_VALOR', 'path': 'caminho', 'screenshot': 'captura_de_tela', 'arguments': 'argumentoEncaminhado', 'pixels': 'listaDePixels', 'viewer': 'tela_cliente', 'output': 'saída', 'stream': 'fluxo_VALOR', 'cmd': 'argumentosDoComando', 'name': 'Nome', 'qmp': 'conexãoDeControloSimulada'}
    for Anterior_item, em_dia_item in mapeamento_VALOR.items():
        if hasattr(implementação, em_dia_item): globals()[Anterior_item] = getattr(implementação, em_dia_item)
