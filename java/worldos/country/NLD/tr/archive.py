import önyükleme_arşivi

def cpio(entries, output):
    return önyükleme_arşivi.önyükleme_arşivini_yaz(entries, output)

def directory_entries(root):
    yield from önyükleme_arşivi.dizin_girdilerini_listele(root)
