import archive_de_démarrage

def cpio(entries, output):
    return archive_de_démarrage.écrire_archive_de_démarrage(entries, output)

def directory_entries(root):
    yield from archive_de_démarrage.énumérer_entrées_du_répertoire(root)
