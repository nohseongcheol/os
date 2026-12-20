import завантажувальний_архів

def cpio(entries, output):
    return завантажувальний_архів.записати_завантажувальний_архів(entries, output)

def directory_entries(root):
    yield from завантажувальний_архів.перелічити_елементи_каталогу(root)
