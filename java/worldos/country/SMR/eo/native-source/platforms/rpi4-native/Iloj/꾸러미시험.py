#!/usr/bin/env python3
"""PyPI 실물 배포와 부정 Enigo·RAM 되돌림을 자체 커널에서 검사한다."""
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


def 시험휠(Nomo, 파일들, 규약='Root-Is-Purelib: true\n', 의존성=''):
    datumo = io.BytesIO()
    with zipfile.ZipFile(datumo, 'w', zipfile.ZIP_DEFLATED) as 꾸러미:
        꾸러미.writestr(Nomo + '-1.0.dist-info/WHEEL', 'Wheel-Version: 1.0\n' + 규약)
        꾸러미.writestr(Nomo + '-1.0.dist-info/METADATA', 'Metadata-Version: 2.1\nName: ' + Nomo + '\nVersion: 1.0\n' + 의존성)
        for Vojo, enhavo in 파일들.items():
            꾸러미.writestr(Vojo, enhavo)
    return datumo.getvalue()


def 호스트검사():
    정상 = 시험휠('jkoros-fixture', {'mod.py': 'Valoro=42\n'})
    assert 압축풀기('jkoros_fixture-1.0-py3-none-any.whl', 정상, 'jkoros-fixture', '1.0') == {'mod.py': 'Valoro=42\n'.encode()}
    for datumo in (
            시험휠('jkoros-fixture', {'../escape.py': ''}),
            시험휠('jkoros-fixture', {'/abs.py': ''}),
            시험휠('jkoros-fixture', {'big.py': 'x' * 16385}),
            시험휠('jkoros-fixture', {'mod.so': ''}),
            시험휠('jkoros-fixture', {'mod.py': ''}, 'Root-Is-Purelib: false\n'),
            시험휠('jkoros-fixture', {'mod.py': ''}, 의존성='Requires-Dist: requests\n')):
        try:
            압축풀기('jkoros_fixture-1.0-py3-none-any.whl', datumo, 'jkoros-fixture', '1.0')
        except ValueError:
            pass
        else:
            raise AssertionError('지원하지 않는 wheel을 받아들였습니다.')
    print('PASS: wheel Vojo·Amplekso·C Sufikso·의존성 Malakcepti')


def 빈접속번호():
    with socket.socket() as Konekt_interfaco:
        Konekt_interfaco.bind(('127.0.0.1', 0))
        return Konekt_interfaco.getsockname()[1]


def Ruli():
    해석기 = argparse.ArgumentParser(description=__doc__)
    해석기.add_argument('--host-only', action='store_true')
    Argumentoj = 해석기.parse_args()
    호스트검사()
    if Argumentoj.host_only:
        return
    결과경로 = 기준/'build/verification/pip'
    결과경로.mkdir(parents=True, exist_ok=True)
    저장경로 = 결과경로/'cache'
    저장경로.mkdir(exist_ok=True)
    # 실제 PyPI Distribuo Dosiero. 시험용 wheel과 분리하고 PyPI SHA256도 기록한다.
    꾸러미저장소(기준/'build/pip-cache').준비('micropython-bisect==3.3.3')
    for 꼬리 in ('.archive', '.json'):
        shutil.copyfile(str(기준/'build/pip-cache'/('micropython-bisect==3.3.3'+꼬리)), str(저장경로/('micropython-bisect==3.3.3'+꼬리)))
    실물기록 = json.loads((저장경로/'micropython-bisect==3.3.3.json').read_text())
    assert 실물기록['sha256'] == 'b8d09d0bb4b2add706078dfa3f306e22fad1f4b5340b87d13f2c852507d720c8'
    for Nomo, 파일들 in (
            ('jkoros-fixture', {'검증꾸러미/__init__.py': 'from .kalkulado import 더하기\n', '검증꾸러미/kalkulado.py': 'def 더하기(가,나):\n return 가+나\n'}),
            ('jkoros-space', {'space%d.py' % nombro: 'Valoro=1\n' for nombro in range(4)}),
            ('jkoros-syntax', {'bad.py': 'def broken(:\n'})):
        datumo = 시험휠(Nomo, 파일들)
        (저장경로/(Nomo+'==1.0.archive')).write_bytes(datumo)
        (저장경로/(Nomo+'==1.0.json')).write_text(json.dumps({'name': Nomo, 'version': '1.0',
            'filename': Nomo.replace('-', '_')+'-1.0-py3-none-any.whl', 'url': 'test-fixture-only', 'sha256': hashlib.sha256(datumo).hexdigest()}))
    검증 = {'passed': False, 'kernel_sha256': hashlib.sha256((기준/'build/kernel8.img').read_bytes()).hexdigest(),
            'external_package': 실물기록, 'checks': []}
    Porda_numero = 빈접속번호()
    Procezo = subprocess.Popen(['python3', str(기준/'Iloj/실행.py'), '--network', '--pip', '--pip-offline',
                '--pip-port', str(Porda_numero), '--pip-cache', str(저장경로), '--ftp-port', str(빈접속번호())],
                stdin=subprocess.PIPE, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, bufsize=0)
    선택기 = selectors.DefaultSelector()
    선택기.register(Procezo.stdout, selectors.EVENT_READ)
    대화기록 = bytearray()
    def 기다리기(표시=b'jkoros-native> '):
        enhavo = bytearray()
        끝 = time.monotonic()+120
        while 표시 not in enhavo:
            if time.monotonic() > 끝 or Procezo.poll() is not None:
                raise AssertionError('게스트 응답 없음: '+enhavo.decode('utf-8','replace'))
            for 항목, _ in 선택기.select(.1):
                조각 = 항목.fileobj.read(4096)
                enhavo.extend(조각)
                대화기록.extend(조각)
        return enhavo.decode('utf-8', 'replace').replace('\r\n','\n')
    def 셸(Komando, 표시=b'jkoros-native> '):
        Procezo.stdin.write(Komando.encode()+b'\n')
        Procezo.stdin.flush()
        return 기다리기(표시)
    def 실행(Komando, 예상, Stato=0):
        enhavo = 셸(Komando)
        assert 예상 in enhavo and '\nexit '+str(Stato)+'\n' in enhavo, enhavo
        검증['checks'].append(Komando)
        return enhavo
    def 올리기(Nomo, datumo):
        셸('load '+Nomo, b'hex> ')
        for 자리 in range(0, len(datumo), 64):
            셸(datumo[자리:자리+64].hex(), b'hex> ')
        assert 'LOADED' in 셸('.')
    try:
        기다리기()
        실행('pip --help', 'MicroPython 소스 설치기')
        올리기('오류시험.py', (기준/'시험/Python/한국어오류시험.py').read_bytes())
        실행('python 오류시험.py', '한국어 Dosiero 예외 확인')
        실행('pip install micropython-bisect==3.3.3 --port '+str(Porda_numero), 'Instali 완료: micropython-bisect 3.3.3')
        실행('python -c \'from bisect import insort as 순서대로넣기; Valoro=[1,5]; 순서대로넣기(Valoro,3); print(Valoro)\'', '[1, 3, 5]')
        실행('python -m pip list', 'micropython-bisect 3.3.3')
        실행('pip install micropython-bisect==3.3.3 --port '+str(Porda_numero), '이미 설치됨:')
        실행('pip install jkoros-fixture==1.0 --port '+str(Porda_numero), 'Instali 완료: jkoros-fixture')
        실행('python -c \'from 검증꾸러미 import 더하기; print(더하기(20,22))\'', '\n42\n')
        실행('pip install jkoros-syntax==1.0 --port '+str(Porda_numero), '꾸러미 eraro:', 1)
        실행('python -c \'import jkoros; assert jkoros.path_kind("/lib/bad.py")==0; print("구문 eraro 보존")\'', '구문 eraro 보존')
        올리기('공간시험.py', (기준/'시험/Python/꾸러미공간시험.py').read_bytes())
        실행('python 공간시험.py '+str(Porda_numero), '꾸러미 공간 부족 되돌림 확인')
        실행('pip uninstall jkoros-fixture', '제거 완료: jkoros-fixture')
        실행('pip uninstall micropython-bisect', '제거 완료: micropython-bisect')
        실행('python -c \'import jkoros; assert jkoros.path_kind("/lib/bisect.py")==0; print("제거 확인")\'', '제거 확인')
        검증['passed'] = True
        print('PASS: PyPI 실물 Instali·import·실행, 한국어 예외, 패키지 dosierujo, malsukceso 되돌림, pip list/uninstall')
    finally:
        try:
            # mon:stdio의 종료 키로 QEMU를 끝내면 실행기의 중계 문맥도 정리된다.
            Procezo.stdin.write(b'\x01x')
            Procezo.stdin.flush()
            Procezo.wait(timeout=8)
        except (subprocess.TimeoutExpired, BrokenPipeError):
            Procezo.terminate()
            try:
                Procezo.wait(timeout=8)
            except subprocess.TimeoutExpired:
                Procezo.kill()
                Procezo.wait()
        if Procezo.poll() is None:
            Procezo.kill()
            Procezo.wait()
        선택기.close()
        Procezo.stdin.close()
        Procezo.stdout.close()
        (결과경로/'serial.log').write_bytes(대화기록)
        (결과경로/'report.json').write_text(json.dumps(검증, ensure_ascii=False, indent=2)+'\n')


if __name__ == '__main__':
    Ruli()
