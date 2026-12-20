"""Deterministic newc initramfs writer; no mount, mknod, or root needed."""
import os
from pathlib import Path
import stat

def 부팅파일묶음쓰기(묶을항목들, 출력경로):
    아이노드번호 = 1
    with Path(출력경로).open('wb') as 출력흐름:
        for 항목이름, 파일모드, 내용바이트, 주장치번호, 부장치번호 in list(묶을항목들) + [('TRAILER!!!', 0, b'', 0, 0)]:
            이름바이트열 = 항목이름.encode('utf-8') + b'\0'
            머리필드들 = [아이노드번호, 파일모드, 0, 0, 1, 0, len(내용바이트), 0, 0, 주장치번호, 부장치번호, len(이름바이트열), 0]
            출력흐름.write(b'070701' + b''.join(('%08x' % 필드값).encode() for 필드값 in 머리필드들))
            출력흐름.write(이름바이트열)
            출력흐름.write(b'\0' * (-(110 + len(이름바이트열)) % 4))
            출력흐름.write(내용바이트)
            출력흐름.write(b'\0' * (-len(내용바이트) % 4))
            아이노드번호 += 1

def 디렉터리항목읽기(시작디렉터리):
    시작디렉터리 = Path(시작디렉터리)
    for 항목경로 in sorted(시작디렉터리.rglob('*')):
        파일상태 = 항목경로.lstat()
        파일모드 = 파일상태.st_mode
        if 항목경로.is_symlink():
            내용바이트 = os.readlink(str(항목경로)).encode()
        elif stat.S_ISREG(파일모드):
            내용바이트 = 항목경로.read_bytes()
        elif stat.S_ISDIR(파일모드):
            내용바이트 = b''
        else:
            raise ValueError('Unsupported host filesystem node: ' + str(항목경로))
        yield str(항목경로.relative_to(시작디렉터리)), 파일모드, 내용바이트, 0, 0
