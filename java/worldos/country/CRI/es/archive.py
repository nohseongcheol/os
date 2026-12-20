import archivo_de_arranque

def cpio(entries, output):
    return archivo_de_arranque.escribir_archivo_de_arranque(entries, output)

def directory_entries(root):
    yield from archivo_de_arranque.enumerar_entradas_del_directorio(root)
