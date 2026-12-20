import 부팅파일묶음

def cpio(entries, output):
    return 부팅파일묶음.부팅파일묶음쓰기(entries, output)

def directory_entries(root):
    yield from 부팅파일묶음.디렉터리항목읽기(root)
