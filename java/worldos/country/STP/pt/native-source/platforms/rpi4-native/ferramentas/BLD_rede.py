from pathlib import Path
import tempfile
import sys
sys.path.insert(0, str(Path(__file__).resolve().parents[1] / 'tools'))
from ip_config import write_header


def Criar_rede(raiz_caminho, C_compilador, arquivo_ferramenta, Configuração_BITS, Executar_comando):
    dadosDeOrigem = raiz_caminho / 'vendor/lwip/src'
    número_da_porta = raiz_caminho / 'rede_pilha'
    saída = raiz_caminho / 'build/network'
    saída.mkdir(exist_ok=True)
    write_header(raiz_caminho, saída / 'ip_config.h')
    lista_de_arquivos = sorted((dadosDeOrigem / 'core').glob('*.c')) + sorted((dadosDeOrigem / 'core/ipv4').glob('*.c'))
    lista_de_arquivos += [dadosDeOrigem / 'netif/ethernet.c']
    lista_de_arquivos += sorted(número_da_porta.glob('*.c'))
    destino_Arquivos = []
    for caminho in lista_de_arquivos:
        arquivo_de_destino = saída / (caminho.stem + '.o')
        Executar_comando([C_compilador] + Configuração_BITS + ['-include', saída / 'ip_config.h', '-std=c11', '-I', número_da_porta, '-I', dadosDeOrigem / 'include',
             '-I', raiz_caminho.parents[1] / 'posix-kor/arm64-native/declarações', '-c', caminho, '-o', arquivo_de_destino])
        destino_Arquivos.append(arquivo_de_destino)
    biblioteca = saída / 'libnetwork.a'
    # ar rcs retains members removed or renamed in the source tree. Build a
    # fresh archive so old English/Korean object names cannot coexist.
    with tempfile.TemporaryDirectory(prefix='archive-', dir=str(saída)) as caminhoTemporário:
        novaBiblioteca=Path(caminhoTemporário)/'libnetwork.a'
        Executar_comando([arquivo_ferramenta, 'rcs', novaBiblioteca] + destino_Arquivos)
        novaBiblioteca.replace(biblioteca)
    return biblioteca
