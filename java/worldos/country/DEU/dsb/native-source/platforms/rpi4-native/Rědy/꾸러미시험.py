#!/usr/bin/env python3
"""PyPI 실물 배포와 부정 Zapódaśe·RAM 되돌림을 자체 커널에서 검사한다."""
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


def 시험휠(mě, 파일들, 규약='Root-Is-Purelib: true\n', 의존성=''):
    자료 = io.BytesIO()
    with zipfile.ZipFile(자료, 'w', zipfile.ZIP_DEFLATED) as 꾸러미:
        꾸러미.writestr(mě + '-1.0.dist-info/WHEEL', 'Wheel-Version: 1.0\n' + 규약)
        꾸러미.writestr(mě + '-1.0.dist-info/METADATA', 'Metadata-Version: 2.1\nName: ' + mě + '\nVersion: 1.0\n' + 의존성)
        for 경로, Wopśimjeśe in 파일들.items():
            꾸러미.writestr(경로, Wopśimjeśe)
    return 자료.getvalue()


def 호스트검사():
    정상 = 시험휠('jkoros-fixture', {'mod.py': 'Gódnota=42\n'})
    assert 압축풀기('jkoros_fixture-1.0-py3-none-any.whl', 정상, 'jkoros-fixture', '1.0') == {'mod.py': 'Gódnota=42\n'.encode()}
    for 자료 in (
            시험휠('jkoros-fixture', {'../escape.py': ''}),
            시험휠('jkoros-fixture', {'/abs.py': ''}),
            시험휠('jkoros-fixture', {'big.py': 'x' * 16385}),
            시험휠('jkoros-fixture', {'mod.so': ''}),
            시험휠('jkoros-fixture', {'mod.py': ''}, 'Root-Is-Purelib: false\n'),
            시험휠('jkoros-fixture', {'mod.py': ''}, 의존성='Requires-Dist: requests\n')):
        try:
            압축풀기('jkoros_fixture-1.0-py3-none-any.whl', 자료, 'jkoros-fixture', '1.0')
        except ValueError:
            pass
        else:
            raise AssertionError('지원하지 않는 wheel을 받아들였습니다.')
    print('PASS: wheel 경로·Wjelikosć_byte·C Rozšyrjenje·의존성 Wótpokazaś')


def 빈접속번호():
    with socket.socket() as Soket:
        Soket.bind(('127.0.0.1', 0))
        return Soket.getsockname()[1]


def 시작():
    해석기 = argparse.ArgumentParser(description=__doc__)
    해석기.add_argument('--host-only', action='store_true')
    인수 = 해석기.parse_args()
    호스트검사()
    if 인수.host_only:
        return
    결과경로 = 기준/'build/verification/pip'
    결과경로.mkdir(parents=True, exist_ok=True)
    저장경로 = 결과경로/'cache'
    저장경로.mkdir(exist_ok=True)
    # 실제 PyPI Rozdźělenje Dataja. 시험용 wheel과 분리하고 PyPI SHA256도 기록한다.
    꾸러미저장소(기준/'build/pip-cache').준비('micropython-bisect==3.3.3')
    for 꼬리 in ('.archive', '.json'):
        shutil.copyfile(str(기준/'build/pip-cache'/('micropython-bisect==3.3.3'+꼬리)), str(저장경로/('micropython-bisect==3.3.3'+꼬리)))
    실물기록 = json.loads((저장경로/'micropython-bisect==3.3.3.json').read_text())
    assert 실물기록['sha256'] == 'b8d09d0bb4b2add706078dfa3f306e22fad1f4b5340b87d13f2c852507d720c8'
    for mě, 파일들 in (
            ('jkoros-fixture', {'검증꾸러미/__init__.py': 'from .계산 import znamuško_plus\n', '검증꾸러미/계산.py': 'def znamuško_plus(가,나):\n return 가+나\n'}),
            ('jkoros-space', {'space%d.py' % numer: 'Gódnota=1\n' for numer in range(4)}),
            ('jkoros-syntax', {'bad.py': 'def broken(:\n'})):
        자료 = 시험휠(mě, 파일들)
        (저장경로/(mě+'==1.0.archive')).write_bytes(자료)
        (저장경로/(mě+'==1.0.json')).write_text(json.dumps({'name': mě, 'version': '1.0',
            'filename': mě.replace('-', '_')+'-1.0-py3-none-any.whl', 'url': 'test-fixture-only', 'sha256': hashlib.sha256(자료).hexdigest()}))
    검증 = {'passed': False, 'kernel_sha256': hashlib.sha256((기준/'build/kernel8.img').read_bytes()).hexdigest(),
            'external_package': 실물기록, 'checks': []}
    Portowy_numer = 빈접속번호()
    실행과정 = subprocess.Popen(['python3', str(기준/'Rědy/실행.py'), '--network', '--pip', '--pip-offline',
                '--pip-port', str(Portowy_numer), '--pip-cache', str(저장경로), '--ftp-port', str(빈접속번호())],
                stdin=subprocess.PIPE, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, bufsize=0)
    선택기 = selectors.DefaultSelector()
    선택기.register(실행과정.stdout, selectors.EVENT_READ)
    대화기록 = bytearray()
    def 기다리기(표시=b'jkoros-native> '):
        Wopśimjeśe = bytearray()
        끝 = time.monotonic()+120
        while 표시 not in Wopśimjeśe:
            if time.monotonic() > 끝 or 실행과정.poll() is not None:
                raise AssertionError('게스트 응답 없음: '+Wopśimjeśe.decode('utf-8','replace'))
            for 항목, _ in 선택기.select(.1):
                조각 = 항목.fileobj.read(4096)
                Wopśimjeśe.extend(조각)
                대화기록.extend(조각)
        return Wopśimjeśe.decode('utf-8', 'replace').replace('\r\n','\n')
    def 셸(명령, 표시=b'jkoros-native> '):
        실행과정.stdin.write(명령.encode()+b'\n')
        실행과정.stdin.flush()
        return 기다리기(표시)
    def 실행(명령, 예상, 상태=0):
        Wopśimjeśe = 셸(명령)
        assert 예상 in Wopśimjeśe and '\nexit '+str(상태)+'\n' in Wopśimjeśe, Wopśimjeśe
        검증['checks'].append(명령)
        return Wopśimjeśe
    def 올리기(mě, 자료):
        셸('load '+mě, b'hex> ')
        for 자리 in range(0, len(자료), 64):
            셸(자료[자리:자리+64].hex(), b'hex> ')
        assert 'LOADED' in 셸('.')
    try:
        기다리기()
        실행('pip --help', 'MicroPython 소스 설치기')
        올리기('오류시험.py', (기준/'시험/Python/한국어오류시험.py').read_bytes())
        실행('python 오류시험.py', '한국어 Dataja 예외 확인')
        실행('pip install micropython-bisect==3.3.3 --port '+str(Portowy_numer), 'Instalěrowaś 완료: micropython-bisect 3.3.3')
        실행('python -c \'from bisect import insort as 순서대로넣기; Gódnota=[1,5]; 순서대로넣기(Gódnota,3); print(Gódnota)\'', '[1, 3, 5]')
        실행('python -m pip list', 'micropython-bisect 3.3.3')
        실행('pip install micropython-bisect==3.3.3 --port '+str(Portowy_numer), '이미 설치됨:')
        실행('pip install jkoros-fixture==1.0 --port '+str(Portowy_numer), 'Instalěrowaś 완료: jkoros-fixture')
        실행('python -c \'from 검증꾸러미 import znamuško_plus; print(znamuško_plus(20,22))\'', '\n42\n')
        실행('pip install jkoros-syntax==1.0 --port '+str(Portowy_numer), '꾸러미 Zmólka:', 1)
        실행('python -c \'import jkoros; assert jkoros.path_kind("/lib/bad.py")==0; print("구문 Zmólka 보존")\'', '구문 Zmólka 보존')
        올리기('공간시험.py', (기준/'시험/Python/꾸러미공간시험.py').read_bytes())
        실행('python 공간시험.py '+str(Portowy_numer), '꾸러미 공간 부족 되돌림 확인')
        실행('pip uninstall jkoros-fixture', '제거 완료: jkoros-fixture')
        실행('pip uninstall micropython-bisect', '제거 완료: micropython-bisect')
        실행('python -c \'import jkoros; assert jkoros.path_kind("/lib/bisect.py")==0; print("제거 확인")\'', '제거 확인')
        검증['passed'] = True
        print('PASS: PyPI 실물 Instalěrowaś·import·실행, 한국어 예외, 패키지 zarědnik, 실패 되돌림, pip list/uninstall')
    finally:
        try:
            # mon:stdio의 종료 키로 QEMU를 끝내면 실행기의 중계 문맥도 정리된다.
            실행과정.stdin.write(b'\x01x')
            실행과정.stdin.flush()
            실행과정.wait(timeout=8)
        except (subprocess.TimeoutExpired, BrokenPipeError):
            실행과정.terminate()
            try:
                실행과정.wait(timeout=8)
            except subprocess.TimeoutExpired:
                실행과정.kill()
                실행과정.wait()
        if 실행과정.poll() is None:
            실행과정.kill()
            실행과정.wait()
        선택기.close()
        실행과정.stdin.close()
        실행과정.stdout.close()
        (결과경로/'serial.log').write_bytes(대화기록)
        (결과경로/'report.json').write_text(json.dumps(검증, ensure_ascii=False, indent=2)+'\n')


if __name__ == '__main__':
    시작()
