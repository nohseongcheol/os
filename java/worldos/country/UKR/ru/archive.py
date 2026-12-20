import загрузочный_архив

def cpio(entries, output):
    return загрузочный_архив.записать_загрузочный_архив(entries, output)

def directory_entries(root):
    yield from загрузочный_архив.перечислить_элементы_каталога(root)
