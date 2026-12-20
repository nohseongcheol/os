"""Deterministic newc initramfs writer; no mount, mknod, or root needed."""
import os
from pathlib import Path
import stat

def 寫入開機封存檔(待封存項目, 輸出路徑):
    索引節點編號 = 1
    with Path(輸出路徑).open('wb') as 輸出串流:
        for 項目名稱, 檔案模式, 內容位元組, 主要裝置編號, 次要裝置編號 in list(待封存項目) + [('TRAILER!!!', 0, b'', 0, 0)]:
            名稱位元組串 = 項目名稱.encode('utf-8') + b'\0'
            標頭欄位 = [索引節點編號, 檔案模式, 0, 0, 1, 0, len(內容位元組), 0, 0, 主要裝置編號, 次要裝置編號, len(名稱位元組串), 0]
            輸出串流.write(b'070701' + b''.join(('%08x' % 欄位值).encode() for 欄位值 in 標頭欄位))
            輸出串流.write(名稱位元組串)
            輸出串流.write(b'\0' * (-(110 + len(名稱位元組串)) % 4))
            輸出串流.write(內容位元組)
            輸出串流.write(b'\0' * (-len(內容位元組) % 4))
            索引節點編號 += 1

def 列舉目錄項目(根目錄):
    根目錄 = Path(根目錄)
    for 項目路徑 in sorted(根目錄.rglob('*')):
        檔案狀態 = 項目路徑.lstat()
        檔案模式 = 檔案狀態.st_mode
        if 項目路徑.is_symlink():
            內容位元組 = os.readlink(str(項目路徑)).encode()
        elif stat.S_ISREG(檔案模式):
            內容位元組 = 項目路徑.read_bytes()
        elif stat.S_ISDIR(檔案模式):
            內容位元組 = b''
        else:
            raise ValueError('Unsupported host filesystem node: ' + str(項目路徑))
        yield str(項目路徑.relative_to(根目錄)), 檔案模式, 內容位元組, 0, 0
