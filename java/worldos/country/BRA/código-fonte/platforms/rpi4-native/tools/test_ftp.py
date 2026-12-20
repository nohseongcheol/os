#!/usr/bin/env python3
"""기존 caminho 호환 ponto_de_entrada. real_dados implementação: ../ferramentas/teste_FTP.py"""
import importlib as PEGAR_VALOR
import sys as SO_VALOR
from pathlib import Path as caminho
SO_VALOR.path.insert(0, str(caminho(__file__).resolve().parents[1] / 'ferramentas'))
if __name__ == '__main__':
    import runpy as app_Launcher
    app_Launcher.run_module('teste_FTP', run_name='__main__', alter_sys=True)
else:
    implementação = PEGAR_VALOR.import_module('teste_FTP')
    mapeamento_VALOR = {'timeout': 'execução_TEMPOLIMITE', 'payload': 'carga_dados', 'broken': 'danificado', 'linux_example': 'exemploLinux', 'chunk': 'fragmento_VALOR', 'data': 'dados', 'proc': 'Processo', 'code': 'instrução_SEQUÊNCIA', 'linux': 'arquivoLinux', 'archive': 'arquivo', 'main': 'iniciar', 'net_source': 'NET_fonte', 'temporary': 'temporário', 'static_source': 'estático_fonte', 'java_source': 'códigoFonteJava', 'echo': 'eco_servidor_entrada', 'ROOT': 'ação_raiz', 'text': 'texto', 'marker': 'favorito', 'EchoFixture': 'eco_acessório', 'command': 'comando', 'out': 'RC_dados', 'expected': 'resultadoEsperado', 'server_source': 'servidor_fonte', 'shell': 'shell', 'upload': 'Upload_Arquivos', 'transcript': 'transcrição', 'port': 'número_da_porta', 'native': 'nativo_fd019377', 'elf': 'executável', 'server_udp_port': 'servidor_datagrama_porta', 'packed': 'empacotado', 'bridge': 'ponte', 'selector': 'seletor', 'end': 'encerrar_DESLOC', 'e': 'entradaAuxiliar', 'ftp': 'transferência_de_arquivo_conexão', 'key': 'valorDaTeclaPressionada', 'bytecode': 'instruçõesBytecode', 'peer': 'par_VALOR', 'result': 'resultado', 'unchanged': 'dadosPreservados', 'line': 'linha_de_entrada', 'server_tcp_port': 'servidor_fluxo_porta', 'source': 'dadosDeOrigem', 'NetworkBridge': 'ponte_3de4fe3a', 'jar': 'pacoteJava', 'receive': 'receber_email', 'report': 'validação_relatar'}
    for Anterior_item, em_dia_item in mapeamento_VALOR.items():
        if hasattr(implementação, em_dia_item): globals()[Anterior_item] = getattr(implementação, em_dia_item)
