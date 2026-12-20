import 启动文件归档

def cpio(entries, output):
    return 启动文件归档.写入启动归档(entries, output)

def directory_entries(root):
    yield from 启动文件归档.枚举目录项(root)
