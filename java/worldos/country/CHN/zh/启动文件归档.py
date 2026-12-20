"""Deterministic newc initramfs writer; no mount, mknod, or root needed."""
import os
from pathlib import Path
import stat

def 写入启动归档(待归档条目, 输出路径):
    索引节点号 = 1
    with Path(输出路径).open('wb') as 输出流:
        for 条目名, 文件模式, 内容字节, 主设备号, 次设备号 in list(待归档条目) + [('TRAILER!!!', 0, b'', 0, 0)]:
            名称字节串 = 条目名.encode('utf-8') + b'\0'
            头部字段 = [索引节点号, 文件模式, 0, 0, 1, 0, len(内容字节), 0, 0, 主设备号, 次设备号, len(名称字节串), 0]
            输出流.write(b'070701' + b''.join(('%08x' % 字段值).encode() for 字段值 in 头部字段))
            输出流.write(名称字节串)
            输出流.write(b'\0' * (-(110 + len(名称字节串)) % 4))
            输出流.write(内容字节)
            输出流.write(b'\0' * (-len(内容字节) % 4))
            索引节点号 += 1

def 枚举目录项(根目录):
    根目录 = Path(根目录)
    for 条目路径 in sorted(根目录.rglob('*')):
        文件状态 = 条目路径.lstat()
        文件模式 = 文件状态.st_mode
        if 条目路径.is_symlink():
            内容字节 = os.readlink(str(条目路径)).encode()
        elif stat.S_ISREG(文件模式):
            内容字节 = 条目路径.read_bytes()
        elif stat.S_ISDIR(文件模式):
            内容字节 = b''
        else:
            raise ValueError('Unsupported host filesystem node: ' + str(条目路径))
        yield str(条目路径.relative_to(根目录)), 文件模式, 内容字节, 0, 0
