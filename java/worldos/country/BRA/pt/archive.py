import arquivo_de_arranque

def cpio(entries, output):
    return arquivo_de_arranque.escrever_arquivo_de_arranque(entries, output)

def directory_entries(root):
    yield from arquivo_de_arranque.enumerar_entradas_do_diretório(root)
