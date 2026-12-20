"""Deterministic newc initramfs writer; no mount, mknod, or root needed."""
import os
from pathlib import Path
import stat

def 寫出開機檔案集(要收錄嘅項目, 輸出路徑):
    索引節點編號 = 1
    with Path(輸出路徑).open('wb') as 輸出串流:
        for 項目名, 檔案模式, 內容位元組, 主要裝置編號, 次要裝置編號 in list(要收錄嘅項目) + [('TRAILER!!!', 0, b'', 0, 0)]:
            檔名位元組 = 項目名.encode('utf-8') + b'\0'
            標頭欄位 = [索引節點編號, 檔案模式, 0, 0, 1, 0, len(內容位元組), 0, 0, 主要裝置編號, 次要裝置編號, len(檔名位元組), 0]
            輸出串流.write(b'070701' + b''.join(('%08x' % 欄位值).encode() for 欄位值 in 標頭欄位))
            輸出串流.write(檔名位元組)
            輸出串流.write(b'\0' * (-(110 + len(檔名位元組)) % 4))
            輸出串流.write(內容位元組)
            輸出串流.write(b'\0' * (-len(內容位元組) % 4))
            索引節點編號 += 1

def 列出目錄項目(起始目錄):
    起始目錄 = Path(起始目錄)
    for 項目路徑 in sorted(起始目錄.rglob('*')):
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
        yield str(項目路徑.relative_to(起始目錄)), 檔案模式, 內容位元組, 0, 0
