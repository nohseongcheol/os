#!/usr/bin/env python3
"""PyPI 실물 배포와 부정 Enankañ·RAM 되돌림을 자체 커널에서 검사한다."""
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


def 시험휠(Anv, 파일들, 규약='Root-Is-Purelib: true\n', 의존성=''):
    자료 = io.BytesIO()
    with zipfile.ZipFile(자료, 'w', zipfile.ZIP_DEFLATED) as 꾸러미:
        꾸러미.writestr(Anv + '-1.0.dist-info/WHEEL', 'Wheel-Version: 1.0\n' + 규약)
        꾸러미.writestr(Anv + '-1.0.dist-info/METADATA', 'Metadata-Version: 2.1\nName: ' + Anv + '\nVersion: 1.0\n' + 의존성)
        for TREUG, Endalc_had in 파일들.items():
            꾸러미.writestr(TREUG, Endalc_had)
    return 자료.getvalue()


def 호스트검사():
    정상 = 시험휠('jkoros-fixture', {'mod.py': 'Talvoud=42\n'})
    assert 압축풀기('jkoros_fixture-1.0-py3-none-any.whl', 정상, 'jkoros-fixture', '1.0') == {'mod.py': 'Talvoud=42\n'.encode()}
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
    print('PASS: wheel TREUG·Ment·C Askouezh·의존성 Nac_hañ')


def 빈접속번호():
    with socket.socket() as Kiez:
        Kiez.bind(('127.0.0.1', 0))
        return Kiez.getsockname()[1]


def Seveniñ_2():
    해석기 = argparse.ArgumentParser(description=__doc__)
    해석기.add_argument('--host-only', action='store_true')
    Arventennoù = 해석기.parse_args()
    호스트검사()
    if Arventennoù.host_only:
        return
    결과경로 = 기준/'build/verification/pip'
    결과경로.mkdir(parents=True, exist_ok=True)
    저장경로 = 결과경로/'cache'
    저장경로.mkdir(exist_ok=True)
    # 실제 PyPI Dasparzhadur Restr. 시험용 wheel과 분리하고 PyPI SHA256도 기록한다.
    꾸러미저장소(기준/'build/pip-cache').준비('micropython-bisect==3.3.3')
    for 꼬리 in ('.archive', '.json'):
        shutil.copyfile(str(기준/'build/pip-cache'/('micropython-bisect==3.3.3'+꼬리)), str(저장경로/('micropython-bisect==3.3.3'+꼬리)))
    실물기록 = json.loads((저장경로/'micropython-bisect==3.3.3.json').read_text())
    assert 실물기록['sha256'] == 'b8d09d0bb4b2add706078dfa3f306e22fad1f4b5340b87d13f2c852507d720c8'
    for Anv, 파일들 in (
            ('jkoros-fixture', {'검증꾸러미/__init__.py': 'from .계산 import mui\n', '검증꾸러미/계산.py': 'def mui(가,나):\n return 가+나\n'}),
            ('jkoros-space', {'space%d.py' % niver: 'Talvoud=1\n' for niver in range(4)}),
            ('jkoros-syntax', {'bad.py': 'def broken(:\n'})):
        자료 = 시험휠(Anv, 파일들)
        (저장경로/(Anv+'==1.0.archive')).write_bytes(자료)
        (저장경로/(Anv+'==1.0.json')).write_text(json.dumps({'name': Anv, 'version': '1.0',
            'filename': Anv.replace('-', '_')+'-1.0-py3-none-any.whl', 'url': 'test-fixture-only', 'sha256': hashlib.sha256(자료).hexdigest()}))
    검증 = {'passed': False, 'kernel_sha256': hashlib.sha256((기준/'build/kernel8.img').read_bytes()).hexdigest(),
            'external_package': 실물기록, 'checks': []}
    Niverenn_borzh = 빈접속번호()
    실행과정 = subprocess.Popen(['python3', str(기준/'Ostilhoù/실행.py'), '--network', '--pip', '--pip-offline',
                '--pip-port', str(Niverenn_borzh), '--pip-cache', str(저장경로), '--ftp-port', str(빈접속번호())],
                stdin=subprocess.PIPE, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, bufsize=0)
    선택기 = selectors.DefaultSelector()
    선택기.register(실행과정.stdout, selectors.EVENT_READ)
    대화기록 = bytearray()
    def 기다리기(표시=b'jkoros-native> '):
        Endalc_had = bytearray()
        끝 = time.monotonic()+120
        while 표시 not in Endalc_had:
            if time.monotonic() > 끝 or 실행과정.poll() is not None:
                raise AssertionError('게스트 응답 없음: '+Endalc_had.decode('utf-8','replace'))
            for 항목, _ in 선택기.select(.1):
                조각 = 항목.fileobj.read(4096)
                Endalc_had.extend(조각)
                대화기록.extend(조각)
        return Endalc_had.decode('utf-8', 'replace').replace('\r\n','\n')
    def 셸(Arc_had, 표시=b'jkoros-native> '):
        실행과정.stdin.write(Arc_had.encode()+b'\n')
        실행과정.stdin.flush()
        return 기다리기(표시)
    def 실행(Arc_had, 예상, Stad=0):
        Endalc_had = 셸(Arc_had)
        assert 예상 in Endalc_had and '\nexit '+str(Stad)+'\n' in Endalc_had, Endalc_had
        검증['checks'].append(Arc_had)
        return Endalc_had
    def 올리기(Anv, 자료):
        셸('load '+Anv, b'hex> ')
        for 자리 in range(0, len(자료), 64):
            셸(자료[자리:자리+64].hex(), b'hex> ')
        assert 'LOADED' in 셸('.')
    try:
        기다리기()
        실행('pip --help', 'MicroPython 소스 설치기')
        올리기('오류시험.py', (기준/'시험/Python/한국어오류시험.py').read_bytes())
        실행('python 오류시험.py', '한국어 Restr 예외 확인')
        실행('pip install micropython-bisect==3.3.3 --port '+str(Niverenn_borzh), 'Staliañ 완료: micropython-bisect 3.3.3')
        실행('python -c \'from bisect import insort as 순서대로넣기; Talvoud=[1,5]; 순서대로넣기(Talvoud,3); print(Talvoud)\'', '[1, 3, 5]')
        실행('python -m pip list', 'micropython-bisect 3.3.3')
        실행('pip install micropython-bisect==3.3.3 --port '+str(Niverenn_borzh), '이미 설치됨:')
        실행('pip install jkoros-fixture==1.0 --port '+str(Niverenn_borzh), 'Staliañ 완료: jkoros-fixture')
        실행('python -c \'from 검증꾸러미 import mui; print(mui(20,22))\'', '\n42\n')
        실행('pip install jkoros-syntax==1.0 --port '+str(Niverenn_borzh), '꾸러미 Fazi:', 1)
        실행('python -c \'import jkoros; assert jkoros.path_kind("/lib/bad.py")==0; print("구문 Fazi 보존")\'', '구문 Fazi 보존')
        올리기('공간시험.py', (기준/'시험/Python/꾸러미공간시험.py').read_bytes())
        실행('python 공간시험.py '+str(Niverenn_borzh), '꾸러미 공간 부족 되돌림 확인')
        실행('pip uninstall jkoros-fixture', '제거 완료: jkoros-fixture')
        실행('pip uninstall micropython-bisect', '제거 완료: micropython-bisect')
        실행('python -c \'import jkoros; assert jkoros.path_kind("/lib/bisect.py")==0; print("제거 확인")\'', '제거 확인')
        검증['passed'] = True
        print('PASS: PyPI 실물 Staliañ·import·실행, 한국어 예외, 패키지 kleurenn, 실패 되돌림, pip list/uninstall')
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
    Seveniñ_2()
