"""Deterministic newc initramfs writer; no mount, mknod, or root needed."""
import os
from pathlib import Path
import stat

def 起動書庫を書き出す(収録項目, 出力先):
    アイノード番号 = 1
    with Path(出力先).open('wb') as 出力ストリーム:
        for 項目名, ファイルモード, 内容バイト列, 主デバイス番号, 副デバイス番号 in list(収録項目) + [('TRAILER!!!', 0, b'', 0, 0)]:
            名前のバイト列 = 項目名.encode('utf-8') + b'\0'
            ヘッダー項目列 = [アイノード番号, ファイルモード, 0, 0, 1, 0, len(内容バイト列), 0, 0, 主デバイス番号, 副デバイス番号, len(名前のバイト列), 0]
            出力ストリーム.write(b'070701' + b''.join(('%08x' % 項目値).encode() for 項目値 in ヘッダー項目列))
            出力ストリーム.write(名前のバイト列)
            出力ストリーム.write(b'\0' * (-(110 + len(名前のバイト列)) % 4))
            出力ストリーム.write(内容バイト列)
            出力ストリーム.write(b'\0' * (-len(内容バイト列) % 4))
            アイノード番号 += 1

def ディレクトリの項目を列挙する(起点ディレクトリ):
    起点ディレクトリ = Path(起点ディレクトリ)
    for 項目パス in sorted(起点ディレクトリ.rglob('*')):
        ファイル情報 = 項目パス.lstat()
        ファイルモード = ファイル情報.st_mode
        if 項目パス.is_symlink():
            内容バイト列 = os.readlink(str(項目パス)).encode()
        elif stat.S_ISREG(ファイルモード):
            内容バイト列 = 項目パス.read_bytes()
        elif stat.S_ISDIR(ファイルモード):
            内容バイト列 = b''
        else:
            raise ValueError('Unsupported host filesystem node: ' + str(項目パス))
        yield str(項目パス.relative_to(起点ディレクトリ)), ファイルモード, 内容バイト列, 0, 0
