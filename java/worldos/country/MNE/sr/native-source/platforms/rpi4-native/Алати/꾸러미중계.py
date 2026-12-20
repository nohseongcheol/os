#!/usr/bin/env python3
"""PyPI HTTPS·압축을 맡는 localhost 중계. 게스트는 TCP로 받은 소스를 직접 Инсталирај·실행한다."""
import argparse
import email.parser
import hashlib
import io
import json
from pathlib import Path, PurePosixPath
import re
import socketserver
import struct
import tarfile
import threading
import urllib.request
import zipfile

기준 = Path(__file__).resolve().parents[1]


def 요청해석(요청):
    맞음 = re.fullmatch(r'([A-Za-z0-9][A-Za-z0-9._-]{0,63})(?:==([A-Za-z0-9][A-Za-z0-9._-]{0,23}))?', 요청)
    if not 맞음:
        raise ValueError('꾸러미 Назив 또는 Назив==버전을 지정하십시오.')
    return re.sub(r'[-_.]+', '-', 맞음[1]).lower(), 맞음[2]


def 경로확인(Назив, 설치경로=True):
    ПУТАЊА = PurePosixPath(Назив)
    if ПУТАЊА.is_absolute() or any(부분 in ('', '.', '..') or 부분.startswith('.') for 부분 in Назив.split('/')):
        raise ValueError('허용하지 않는 꾸러미 ПУТАЊА: ' + Назив)
    if '\\' in Назив or any(ord(Знак) < 32 or ord(Знак) == 127 for Знак in Назив):
        raise ValueError('잘못된 꾸러미 ПУТАЊА 문자')
    if 설치경로 and (len(('/lib/' + Назив).encode()) > 63 or Назив in ('한국어.py', '꾸러미.py')):
        raise ValueError('꾸러미 ПУТАЊА 제한 또는 Подразумевано Библиотека 충돌: ' + Назив)
    return Назив


def 압축풀기(파일이름, податак, Назив, 판):
    파일들 = {}
    명세들 = []
    def 추가(ПУТАЊА, Садржај):
        경로확인(ПУТАЊА)
        if ПУТАЊА in 파일들:
            raise ValueError('중복 꾸러미 ПУТАЊА: ' + ПУТАЊА)
        if len(Садржај) > 16384:
            raise ValueError('파일당 16 KiB 제한 초과: ' + ПУТАЊА)
        Садржај.decode('utf-8')
        파일들[ПУТАЊА] = Садржај
        if len(파일들) > 16 or sum(map(len, 파일들.values())) > 65536:
            raise ValueError('꾸러미는 소스 16개·합계 64 KiB 이하여야 합니다.')
    if 파일이름.endswith('.whl'):
        with zipfile.ZipFile(io.BytesIO(податак)) as 꾸러미:
            항목들 = 꾸러미.infolist()
            if len(항목들) > 256 or sum(항목.file_size for 항목 in 항목들) > 1048576:
                raise ValueError('Архива 해제 Величина 제한 초과')
            규약들 = [항목 for 항목 in 항목들 if 항목.filename.endswith('.dist-info/WHEEL')]
            if len(규약들) != 1:
                raise ValueError('wheel 규약 명세가 필요합니다.')
            규약 = email.parser.Parser().parsestr(꾸러미.read(규약들[0]).decode())
            if 규약.get('Root-Is-Purelib', '').lower() != 'true' or not 파일이름.endswith('-none-any.whl'):
                raise ValueError('C Проширење·플랫폼 전용 wheel은 지원하지 않습니다.')
            for 항목 in 항목들:
                ПУТАЊА = 항목.filename.rstrip('/')
                경로확인(ПУТАЊА, False)
                if (항목.external_attr >> 16) & 0o170000 == 0o120000:
                    raise ValueError('심볼릭 링크는 설치할 број 없습니다.')
                if 항목.filename.endswith('/'):
                    continue
                if '.dist-info/' in ПУТАЊА:
                    if ПУТАЊА.endswith('/METADATA'):
                        명세들.append(꾸러미.read(항목).decode())
                    continue
                if not ПУТАЊА.endswith('.py') or '.data/' in ПУТАЊА:
                    raise ValueError('현재는 .py 소스만 지원합니다: ' + ПУТАЊА)
                추가(ПУТАЊА, 꾸러미.read(항목))
    elif 파일이름.endswith('.tar.gz') and Назив.startswith('micropython-'):
        # 구형 micropython-lib의 upip 배포형: setup.py 실행 없이 .py와 PKG-INFO만 읽는다.
        with tarfile.open(fileobj=io.BytesIO(податак), mode='r|gz') as 꾸러미:
            뿌리들 = set()
            항목수 = 0
            전체크기 = 0
            for 항목 in 꾸러미:
                항목수 += 1
                전체크기 += 항목.size
                if 항목수 > 256 or 전체크기 > 1048576:
                    raise ValueError('Архива 해제 Величина 제한 초과')
                경로확인(항목.name, False)
                부분들 = 항목.name.split('/')
                뿌리들.add(부분들[0])
                if 항목.isdir():
                    continue
                if not 항목.isfile() or len(부분들) < 2:
                    raise ValueError('잘못된 MicroPython 소스 배포형')
                ПУТАЊА = '/'.join(부분들[1:])
                Садржај = 꾸러미.extractfile(항목).read()
                if ПУТАЊА.endswith('PKG-INFO'):
                    명세들.append(Садржај.decode())
                elif ПУТАЊА.endswith('.py') and ПУТАЊА not in ('setup.py',):
                    추가(ПУТАЊА, Садржај)
                elif '.egg-info/' not in ПУТАЊА and not ПУТАЊА.upper().startswith(('LICENSE', 'COPYING', 'README')):
                    raise ValueError('일반 sdist 빌드는 지원하지 않습니다: ' + ПУТАЊА)
            if len(뿌리들) != 1:
                raise ValueError('MicroPython 소스의 뿌리 폴더가 하나여야 합니다.')
    else:
        raise ValueError('순수 Python wheel 또는 micropython-* 소스 배포형이 필요합니다.')
    if not 파일들 or len(명세들) != 1:
        raise ValueError('소스와 배포 메타데이터가 필요합니다.')
    명세 = email.parser.Parser().parsestr(명세들[0])
    if 요청해석(명세.get('Name', ''))[0] != Назив or 명세.get('Version') != 판:
        raise ValueError('배포 메타데이터의 Назив·버전 불일치')
    if 명세.get_all('Requires-Dist') or 명세.get_all('Requires'):
        raise ValueError('자동 의존성 해결은 아직 지원하지 않습니다. 의존성 없는 호환 꾸러미를 사용하십시오.')
    return 파일들


def 웹읽기(Адреса, 한도):
    if not Адреса.startswith(('https://pypi.org/', 'https://files.pythonhosted.org/')):
        raise ValueError('PyPI HTTPS 배포 주소만 허용합니다.')
    with urllib.request.urlopen(Адреса, timeout=30) as 응답:
        if not 응답.geturl().startswith(('https://pypi.org/', 'https://files.pythonhosted.org/')):
            raise ValueError('예상하지 않은 배포 Адреса Премести')
        податак = 응답.read(한도 + 1)
    if len(податак) > 한도:
        raise ValueError('배포 Датотека Величина 제한 초과')
    return податак


def 전송묶음(Назив, 판, 파일들, 출처):
    명세 = {'name': Назив, 'version': 판, 'source': 출처, 'files': [
        {'path': ПУТАЊА, 'size': len(податак), 'sha256': hashlib.sha256(податак).hexdigest()}
        for ПУТАЊА, податак in sorted(파일들.items())]}
    머리 = json.dumps(명세, ensure_ascii=False).encode()
    if len(머리) > 8192:
        raise ValueError('꾸러미 명세 Величина 초과')
    return b'JKP1' + struct.pack('>I', len(머리)) + 머리 + b''.join(파일들[항목['path']] for 항목 in 명세['files'])


class 꾸러미저장소:
    def __init__(자신, ПУТАЊА, 오프라인=False):
        자신.ПУТАЊА = Path(ПУТАЊА)
        자신.ПУТАЊА.mkdir(parents=True, exist_ok=True)
        자신.오프라인 = 오프라인

    def 준비(자신, 요청):
        Назив, 판 = 요청해석(요청)
        열쇠 = Назив + ('==' + 판 if 판 else '')
        기록경로 = 자신.ПУТАЊА / (열쇠 + '.json')
        배포경로 = 자신.ПУТАЊА / (열쇠 + '.archive')
        if 기록경로.is_file() and 배포경로.is_file():
            기록 = json.loads(기록경로.read_text())
            податак = 배포경로.read_bytes()
            if hashlib.sha256(податак).hexdigest() != 기록['sha256']:
                raise ValueError('저장된 배포 파일의 SHA-256 불일치')
        else:
            if 자신.오프라인:
                raise ValueError('오프라인 저장소에 없는 꾸러미: ' + 요청)
            Адреса = 'https://pypi.org/pypi/' + Назив + ('/' + 판 if 판 else '') + '/json'
            информација = json.loads(웹읽기(Адреса, 4194304).decode())
            if информација['info'].get('requires_dist'):
                raise ValueError('자동 의존성 해결은 아직 지원하지 않습니다.')
            후보 = [항목 for 항목 in информација['urls'] if not 항목.get('yanked') and 항목['filename'].endswith('-none-any.whl')]
            if not 후보 and Назив.startswith('micropython-'):
                후보 = [항목 for 항목 in информација['urls'] if not 항목.get('yanked') and 항목['filename'].endswith('.tar.gz')]
            if not 후보:
                raise ValueError('지원되는 순수 Python 배포 파일이 없습니다.')
            Избор = 후보[0]
            податак = 웹읽기(Избор['url'], 4194304)
            if hashlib.sha256(податак).hexdigest() != Избор['digests']['sha256']:
                raise ValueError('PyPI 배포 Датотека SHA-256 불일치')
            기록 = {'name': Назив, 'version': информација['info']['version'], 'filename': Избор['filename'],
                    'url': Избор['url'], 'sha256': Избор['digests']['sha256']}
            # 검사가 끝나기 전에는 저장하지 않는다.
            압축풀기(기록['filename'], податак, Назив, 기록['version'])
            배포경로.write_bytes(податак)
            기록경로.write_text(json.dumps(기록, ensure_ascii=False, indent=2) + '\n')
        if 기록['name'] != Назив or 판 and 기록['version'] != 판:
            raise ValueError('저장소 Назив·버전 불일치')
        파일들 = 압축풀기(기록['filename'], податак, Назив, 기록['version'])
        return 전송묶음(Назив, 기록['version'], 파일들, 기록['url'])


class 꾸러미요청(socketserver.BaseRequestHandler):
    def handle(자신):
        자신.request.settimeout(10)
        try:
            요청 = bytearray()
            while b'\n' not in 요청 and len(요청) < 100:
                조각 = 자신.request.recv(100 - len(요청))
                if not 조각:
                    return
                요청.extend(조각)
            if not 요청.endswith(b'\n') or 요청.count(b'\n') != 1:
                raise ValueError('잘못된 꾸러미 요청')
            응답 = 자신.server.저장소.준비(요청[:-1].decode('ascii'))
        except Exception as ГРЕШКА:
            머리 = json.dumps({'error': str(ГРЕШКА)[:500]}, ensure_ascii=False).encode()
            응답 = b'JKP1' + struct.pack('>I', len(머리)) + 머리
        try:
            자신.request.sendall(응답)
        except OSError:
            pass


class 꾸러미중계:
    def __init__(자신, 접속번호=8027, ПУТАЊА=None, 오프라인=False):
        자신.Сервер = socketserver.TCPServer(('127.0.0.1', 접속번호), 꾸러미요청, bind_and_activate=False)
        자신.Сервер.allow_reuse_address = True
        자신.Сервер.server_bind()
        자신.Сервер.server_activate()
        자신.Сервер.저장소 = 꾸러미저장소(ПУТАЊА or 기준/'build/pip-cache', 오프라인)
        자신.접속번호 = 자신.Сервер.server_address[1]
        자신.가닥 = threading.Thread(target=자신.Сервер.serve_forever, kwargs={'poll_interval': .1}, daemon=True)

    def __enter__(자신):
        자신.가닥.start()
        return 자신

    def __exit__(자신, *Аргументи):
        자신.Сервер.shutdown()
        자신.Сервер.server_close()
        자신.가닥.join(timeout=2)


def Покрени():
    해석기 = argparse.ArgumentParser(description=__doc__)
    해석기.add_argument('--port', type=int, default=8027)
    해석기.add_argument('--cache', type=Path, default=기준/'build/pip-cache')
    해석기.add_argument('--offline', action='store_true')
    해석기.add_argument('--fetch', help='실행 없이 호환 배포 파일을 내려받아 검사·저장')
    Аргументи = 해석기.parse_args()
    if Аргументи.fetch:
        податак = 꾸러미저장소(Аргументи.cache, Аргументи.offline).준비(Аргументи.fetch)
        print('꾸러미 준비 완료:', Аргументи.fetch, len(податак), 'бајт')
        return
    with 꾸러미중계(Аргументи.port, Аргументи.cache, Аргументи.offline) as 중계:
        print('꾸러미 중계: 127.0.0.1:' + str(중계.접속번호), flush=True)
        try:
            중계.가닥.join()
        except KeyboardInterrupt:
            pass


if __name__ == '__main__':
    Покрени()
