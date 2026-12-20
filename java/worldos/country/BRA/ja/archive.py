import 起動ファイル書庫

def cpio(entries, output):
    return 起動ファイル書庫.起動書庫を書き出す(entries, output)

def directory_entries(root):
    yield from 起動ファイル書庫.ディレクトリの項目を列挙する(root)
