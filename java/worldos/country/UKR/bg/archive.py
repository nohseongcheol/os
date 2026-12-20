import архив_за_зареждане

def cpio(entries, output):
    return архив_за_зареждане.запиши_архива_за_зареждане(entries, output)

def directory_entries(root):
    yield from архив_за_зареждане.изброй_записите_в_директорията(root)
