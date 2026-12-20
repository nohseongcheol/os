import arsip_berkas_boot

def cpio(entries, output):
    return arsip_berkas_boot.tulis_arsip_boot(entries, output)

def directory_entries(root):
    yield from arsip_berkas_boot.daftarkan_entri_direktori(root)
