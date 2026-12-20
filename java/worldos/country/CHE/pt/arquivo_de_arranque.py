"""Deterministic newc initramfs writer; no mount, mknod, or root needed."""
import os
from pathlib import Path
import stat

def escrever_arquivo_de_arranque(entradas, caminho_de_saída):
    número_do_inode = 1
    with Path(caminho_de_saída).open('wb') as fluxo_de_saída:
        for nome_da_entrada, modo_do_arquivo, bytes_do_conteúdo, número_principal, número_secundário in list(entradas) + [('TRAILER!!!', 0, b'', 0, 0)]:
            nome_em_bytes = nome_da_entrada.encode('utf-8') + b'\0'
            campos_do_cabeçalho = [número_do_inode, modo_do_arquivo, 0, 0, 1, 0, len(bytes_do_conteúdo), 0, 0, número_principal, número_secundário, len(nome_em_bytes), 0]
            fluxo_de_saída.write(b'070701' + b''.join(('%08x' % valor_do_campo).encode() for valor_do_campo in campos_do_cabeçalho))
            fluxo_de_saída.write(nome_em_bytes)
            fluxo_de_saída.write(b'\0' * (-(110 + len(nome_em_bytes)) % 4))
            fluxo_de_saída.write(bytes_do_conteúdo)
            fluxo_de_saída.write(b'\0' * (-len(bytes_do_conteúdo) % 4))
            número_do_inode += 1

def enumerar_entradas_do_diretório(diretório_raiz):
    diretório_raiz = Path(diretório_raiz)
    for caminho_da_entrada in sorted(diretório_raiz.rglob('*')):
        estado_do_arquivo = caminho_da_entrada.lstat()
        modo_do_arquivo = estado_do_arquivo.st_mode
        if caminho_da_entrada.is_symlink():
            bytes_do_conteúdo = os.readlink(str(caminho_da_entrada)).encode()
        elif stat.S_ISREG(modo_do_arquivo):
            bytes_do_conteúdo = caminho_da_entrada.read_bytes()
        elif stat.S_ISDIR(modo_do_arquivo):
            bytes_do_conteúdo = b''
        else:
            raise ValueError('Unsupported host filesystem node: ' + str(caminho_da_entrada))
        yield str(caminho_da_entrada.relative_to(diretório_raiz)), modo_do_arquivo, bytes_do_conteúdo, 0, 0
