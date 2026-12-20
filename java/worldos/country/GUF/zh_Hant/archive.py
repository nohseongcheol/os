import 開機檔案封存

def cpio(entries, output):
    return 開機檔案封存.寫入開機封存檔(entries, output)

def directory_entries(root):
    yield from 開機檔案封存.列舉目錄項目(root)
