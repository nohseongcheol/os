import kho_tệp_khởi_động

def cpio(entries, output):
    return kho_tệp_khởi_động.ghi_kho_tệp_khởi_động(entries, output)

def directory_entries(root):
    yield from kho_tệp_khởi_động.liệt_kê_mục_thư_mục(root)
