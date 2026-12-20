import archivio_di_avvio

def cpio(entries, output):
    return archivio_di_avvio.scrivi_archivio_di_avvio(entries, output)

def directory_entries(root):
    yield from archivio_di_avvio.elenca_voci_della_cartella(root)
