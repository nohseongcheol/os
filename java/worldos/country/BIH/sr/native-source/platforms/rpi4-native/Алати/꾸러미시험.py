#!/usr/bin/env python3
"""PyPI 실물 배포와 부정 Унос·RAM 되돌림을 자체 커널에서 검사한다."""
import argparse
import hashlib
import io
import json
from pathlib import Path
import re
import selectors
import shutil
import socket
import subprocess
import time
import zipfile
from 꾸러미중계 import 꾸러미저장소, 압축풀기
from 실행 import 기준


def 시험휠(Назив, 파일들, 규약='Root-Is-Purelib: true\n', 의존성=''):
    податак = io.BytesIO()
    with zipfile.ZipFile(податак, 'w', zipfile.ZIP_DEFLATED) as 꾸러미:
        꾸러미.writestr(Назив + '-1.0.dist-info/WHEEL', 'Wheel-Version: 1.0\n' + 규약)
        꾸러미.writestr(Назив + '-1.0.dist-info/METADATA', 'Metadata-Version: 2.1\nName: ' + Назив + '\nVersion: 1.0\n' + 의존성)
        for ПУТАЊА, Садржај in 파일들.items():
            꾸러미.writestr(ПУТАЊА, Садржај)
    return податак.getvalue()


def 호스트검사():
    정상 = 시험휠('jkoros-fixture', {'mod.py': 'Вредност=42\n'})
    assert 압축풀기('jkoros_fixture-1.0-py3-none-any.whl', 정상, 'jkoros-fixture', '1.0') == {'mod.py': 'Вредност=42\n'.encode()}
    for податак in (
            시험휠('jkoros-fixture', {'../escape.py': ''}),
            시험휠('jkoros-fixture', {'/abs.py': ''}),
            시험휠('jkoros-fixture', {'big.py': 'x' * 16385}),
            시험휠('jkoros-fixture', {'mod.so': ''}),
            시험휠('jkoros-fixture', {'mod.py': ''}, 'Root-Is-Purelib: false\n'),
            시험휠('jkoros-fixture', {'mod.py': ''}, 의존성='Requires-Dist: requests\n')):
        try:
            압축풀기('jkoros_fixture-1.0-py3-none-any.whl', податак, 'jkoros-fixture', '1.0')
        except ValueError:
            pass
        else:
            raise AssertionError('지원하지 않는 wheel을 받아들였습니다.')
    print('PASS: wheel ПУТАЊА·Величина·C Проширење·의존성 거부')


def 빈접속번호():
    with socket.socket() as 소켓:
        소켓.bind(('127.0.0.1', 0))
        return 소켓.getsockname()[1]


def Покрени():
    해석기 = argparse.ArgumentParser(description=__doc__)
    해석기.add_argument('--host-only', action='store_true')
    Аргументи = 해석기.parse_args()
    호스트검사()
    if Аргументи.host_only:
        return
    결과경로 = 기준/'build/verification/pip'
    결과경로.mkdir(parents=True, exist_ok=True)
    저장경로 = 결과경로/'cache'
    저장경로.mkdir(exist_ok=True)
    # 실제 PyPI 배포 Датотека. 시험용 wheel과 분리하고 PyPI SHA256도 기록한다.
    꾸러미저장소(기준/'build/pip-cache').준비('micropython-bisect==3.3.3')
    for 꼬리 in ('.archive', '.json'):
        shutil.copyfile(str(기준/'build/pip-cache'/('micropython-bisect==3.3.3'+꼬리)), str(저장경로/('micropython-bisect==3.3.3'+꼬리)))
    실물기록 = json.loads((저장경로/'micropython-bisect==3.3.3.json').read_text())
    assert 실물기록['sha256'] == 'b8d09d0bb4b2add706078dfa3f306e22fad1f4b5340b87d13f2c852507d720c8'
    for Назив, 파일들 in (
            ('jkoros-fixture', {'검증꾸러미/__init__.py': 'from .계산 import црни_знак_плус\n', '검증꾸러미/계산.py': 'def црни_знак_плус(가,나):\n return 가+나\n'}),
            ('jkoros-space', {'space%d.py' % број: 'Вредност=1\n' for број in range(4)}),
            ('jkoros-syntax', {'bad.py': 'def broken(:\n'})):
        податак = 시험휠(Назив, 파일들)
        (저장경로/(Назив+'==1.0.archive')).write_bytes(податак)
        (저장경로/(Назив+'==1.0.json')).write_text(json.dumps({'name': Назив, 'version': '1.0',
            'filename': Назив.replace('-', '_')+'-1.0-py3-none-any.whl', 'url': 'test-fixture-only', 'sha256': hashlib.sha256(податак).hexdigest()}))
    검증 = {'passed': False, 'kernel_sha256': hashlib.sha256((기준/'build/kernel8.img').read_bytes()).hexdigest(),
            'external_package': 실물기록, 'checks': []}
    접속번호 = 빈접속번호()
    Процес = subprocess.Popen(['python3', str(기준/'Алати/실행.py'), '--network', '--pip', '--pip-offline',
                '--pip-port', str(접속번호), '--pip-cache', str(저장경로), '--ftp-port', str(빈접속번호())],
                stdin=subprocess.PIPE, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, bufsize=0)
    선택기 = selectors.DefaultSelector()
    선택기.register(Процес.stdout, selectors.EVENT_READ)
    대화기록 = bytearray()
    def 기다리기(표시=b'jkoros-native> '):
        Садржај = bytearray()
        끝 = time.monotonic()+120
        while 표시 not in Садржај:
            if time.monotonic() > 끝 or Процес.poll() is not None:
                raise AssertionError('게스트 응답 없음: '+Садржај.decode('utf-8','replace'))
            for 항목, _ in 선택기.select(.1):
                조각 = 항목.fileobj.read(4096)
                Садржај.extend(조각)
                대화기록.extend(조각)
        return Садржај.decode('utf-8', 'replace').replace('\r\n','\n')
    def 셸(Наредба, 표시=b'jkoros-native> '):
        Процес.stdin.write(Наредба.encode()+b'\n')
        Процес.stdin.flush()
        return 기다리기(표시)
    def 실행(Наредба, 예상, 상태=0):
        Садржај = 셸(Наредба)
        assert 예상 in Садржај and '\nexit '+str(상태)+'\n' in Садржај, Садржај
        검증['checks'].append(Наредба)
        return Садржај
    def 올리기(Назив, податак):
        셸('load '+Назив, b'hex> ')
        for 자리 in range(0, len(податак), 64):
            셸(податак[자리:자리+64].hex(), b'hex> ')
        assert 'LOADED' in 셸('.')
    try:
        기다리기()
        실행('pip --help', 'MicroPython 소스 설치기')
        올리기('오류시험.py', (기준/'시험/Пајтон/한국어오류시험.py').read_bytes())
        실행('python 오류시험.py', '한국어 Датотека 예외 확인')
        실행('pip install micropython-bisect==3.3.3 --port '+str(접속번호), 'Инсталирај 완료: micropython-bisect 3.3.3')
        실행('python -c \'from bisect import insort as 순서대로넣기; Вредност=[1,5]; 순서대로넣기(Вредност,3); print(Вредност)\'', '[1, 3, 5]')
        실행('python -m pip list', 'micropython-bisect 3.3.3')
        실행('pip install micropython-bisect==3.3.3 --port '+str(접속번호), '이미 설치됨:')
        실행('pip install jkoros-fixture==1.0 --port '+str(접속번호), 'Инсталирај 완료: jkoros-fixture')
        실행('python -c \'from 검증꾸러미 import црни_знак_плус; print(црни_знак_плус(20,22))\'', '\n42\n')
        실행('pip install jkoros-syntax==1.0 --port '+str(접속번호), '꾸러미 ГРЕШКА:', 1)
        실행('python -c \'import jkoros; assert jkoros.path_kind("/lib/bad.py")==0; print("구문 ГРЕШКА 보존")\'', '구문 ГРЕШКА 보존')
        올리기('공간시험.py', (기준/'시험/Пајтон/꾸러미공간시험.py').read_bytes())
        실행('python 공간시험.py '+str(접속번호), '꾸러미 공간 부족 되돌림 확인')
        실행('pip uninstall jkoros-fixture', '제거 완료: jkoros-fixture')
        실행('pip uninstall micropython-bisect', '제거 완료: micropython-bisect')
        실행('python -c \'import jkoros; assert jkoros.path_kind("/lib/bisect.py")==0; print("제거 확인")\'', '제거 확인')
        검증['passed'] = True
        print('PASS: PyPI 실물 Инсталирај·import·실행, 한국어 예외, 패키지 директоријум, 실패 되돌림, pip list/uninstall')
    finally:
        try:
            # mon:stdio의 종료 키로 QEMU를 끝내면 실행기의 중계 문맥도 정리된다.
            Процес.stdin.write(b'\x01x')
            Процес.stdin.flush()
            Процес.wait(timeout=8)
        except (subprocess.TimeoutExpired, BrokenPipeError):
            Процес.terminate()
            try:
                Процес.wait(timeout=8)
            except subprocess.TimeoutExpired:
                Процес.kill()
                Процес.wait()
        if Процес.poll() is None:
            Процес.kill()
            Процес.wait()
        선택기.close()
        Процес.stdin.close()
        Процес.stdout.close()
        (결과경로/'serial.log').write_bytes(대화기록)
        (결과경로/'report.json').write_text(json.dumps(검증, ensure_ascii=False, indent=2)+'\n')


if __name__ == '__main__':
    Покрени()
