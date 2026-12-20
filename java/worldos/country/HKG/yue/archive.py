import 開機檔案集

def cpio(entries, output):
    return 開機檔案集.寫出開機檔案集(entries, output)

def directory_entries(root):
    yield from 開機檔案集.列出目錄項目(root)
