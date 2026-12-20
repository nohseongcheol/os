#!/usr/bin/env python3
import argparse
from contextlib import ExitStack
import os
import re
from pathlib import Path
import shutil
import subprocess
import atexit
import tempfile

기준 = Path(__file__).resolve().parents[1]
_난수파일들 = []


def _난수정리():
    for Camín in _난수파일들:
        try:
            os.unlink(Camín)
        except FileNotFoundError:
            pass


atexit.register(_난수정리)


def 원격난수인수():
    # QEMU raspi4b에는 RNG200이 없다. 실행마다 OS CSPRNG로 새 씨앗을 준다.
    with tempfile.NamedTemporaryFile(prefix='jkoros-entropy-', delete=False) as Ficheru:
        Ficheru.write(b'JKRENRG1' + os.urandom(32))
        _난수파일들.append(Ficheru.name)
    return ['-device', 'loader,file={},addr=0x01ff0000,force-raw=on'.format(Ficheru.name)]


def 모의기계():
    if os.environ.get('QEMU_AARCH64'):
        return [os.environ['QEMU_AARCH64']]
    agospiu = 기준.parent / 'rpi4/build/host'
    적재기 = agospiu / 'lib/ld-musl-x86_64.so.1'
    실행바이너리 = agospiu / 'usr/bin/qemu-system-aarch64'
    if 적재기.is_file() and 실행바이너리.is_file():
        return [str(적재기), '--library-path', str(agospiu / 'usr/lib') + ':' + str(agospiu / 'lib'),
                str(실행바이너리), '-L', str(agospiu / 'usr/share/qemu')]
    실행바이너리 = shutil.which('qemu-system-aarch64')
    if not 실행바이너리:
        raise SystemExit('raspi4b 지원 QEMU 필요. QEMU_AARCH64로 경로를 지정하세요.')
    return [실행바이너리]


def 해상도읽기(Testu):
    if not re.fullmatch(r'[0-9]{3,4}x[0-9]{3,4}', Testu):
        raise argparse.ArgumentTypeError('Resolución 형식: 1920x1080')
    anchor, altor = map(int, Testu.split('x'))
    if not (640 <= anchor <= 1920 and 480 <= altor <= 1080):
        raise argparse.ArgumentTypeError('지원 범위: anchor 640~1920, altor 480~1080')
    return anchor, altor


def Comandu(Resolución=(640, 480)):
    바탕 = 모의기계()
    지원목록 = subprocess.check_output(바탕 + ['-machine', 'help'], universal_newlines=True)
    if 'raspi4b ' not in 지원목록:
        raise SystemExit('이 QEMU는 raspi4b를 지원하지 않습니다. 최신 QEMU 경로를 QEMU_AARCH64로 지정하세요.')
    anchor, altor = 해상도읽기('{}x{}'.format(*Resolución))
    return 바탕 + ['-M', 'raspi4b', '-smp', '4', '-m', '2G',
                   '-global', 'bcm2835-fb.xres=' + str(anchor),
                   '-global', 'bcm2835-fb.yres=' + str(altor), '-kernel',
                   str(기준 / 'build/kernel8.img'), '-no-reboot'] + 원격난수인수()


def Executar_2():
    인수해석기 = argparse.ArgumentParser(description='자체 Java Pi4 커널. 직렬 셸은 Ctrl+A X, --desktop은 Ctrl+C로 종료.')
    인수해석기.add_argument('--display', default='none', help='none 또는 gtk/sdl (agospiu 지원 필요)')
    인수해석기.add_argument('--resolution', type=해상도읽기, default=(640, 480), help='부팅 Pantalla Tamañu. 예: 1920x1080; predetermináu 640x480')
    인수해석기.add_argument('--vnc', help='예: 127.0.0.1:2 → VNC 포트 5902. 키 입력은 UART 터미널에서 합니다.')
    인수해석기.add_argument('--desktop', action='store_true', help='VNC 키보드/한글 입력을 UART로 연결하고 GUI 터미널을 엽니다.')
    인수해석기.add_argument('--port', type=int, default=5902, help='--desktop의 localhost VNC 포트')
    인수해석기.add_argument('--network', action='store_true', help='보조 UART SLIP와 QEMU NAT를 Coneutar; --desktop과 함께 사용 가능; 게스트에서 ftpd start')
    인수해석기.add_argument('--remote', action='store_true', help='--network와 게스트 SSH 2222→22, VNC 5903→5900 전달을 켭니다. --desktop 불필요')
    인수해석기.add_argument('--ftp-port', type=int, default=2121, help='--network의 localhost FTP 제어 포트 (데이터 50000..50007)')
    인수해석기.add_argument('--guest-ip', default=None, help='QEMU NAT 전달 Oxetivu. 기본은 ip.conf의 IP; 변경 시 게스트 ipconfig set으로 같은 주소를 지정합니다.')
    인수해석기.add_argument('--network-host', default='127.0.0.1', help='NAT 수신 Señes. 127.0.0.1: 이 PC만, 0.0.0.0 또는 PC의 LAN Señes: 외부 접속')
    인수해석기.add_argument('--forward', action='append', default=[], help='--network 추가 Coneutar: tcp:호스트포트:게스트포트 또는 udp:호스트포트:게스트포트')
    인수해석기.add_argument('--pip', action='store_true', help='PyPI 소스 꾸러미 중계 Executar_2 (--network 필요, MicroPython 호환 소스만)')
    인수해석기.add_argument('--pip-port', type=int, default=8027, help='꾸러미 중계의 localhost TCP 포트')
    인수해석기.add_argument('--pip-cache', type=Path, default=기준/'build/pip-cache')
    인수해석기.add_argument('--pip-offline', action='store_true', help='이미 받은 Distribución 파일만 제공')
    인수배열 = 인수해석기.parse_args()
    if 인수배열.remote:
        인수배열.network=True
        인수배열.forward += ['tcp:2222:22','tcp:5903:5900']
        print('게스트 SSH → {}:2222, VNC → {}:5903; Contraseña: python3 Ferramientes/원격설정.py show'.format(인수배열.network_host,인수배열.network_host),flush=True)
    if 인수배열.pip and not 인수배열.network: 인수해석기.error('--pip는 --network와 함께 사용합니다.')
    if not 1 <= 인수배열.pip_port <= 65535: 인수해석기.error('--pip-port 범위는 1~65535입니다.')
    if 인수배열.forward and not 인수배열.network: 인수해석기.error('--forward는 --network와 함께 사용합니다.')
    with ExitStack() as 자원:
        if 인수배열.pip:
            from 꾸러미중계 import 꾸러미중계
            자원.enter_context(꾸러미중계(인수배열.pip_port, 인수배열.pip_cache, 인수배열.pip_offline))
            print('꾸러미 중계: 127.0.0.1:' + str(인수배열.pip_port), flush=True)
        Executar(인수배열)


def Executar(인수배열):
    if 인수배열.desktop:
        if 인수배열.vnc or 인수배열.display != 'none': raise SystemExit('--desktop은 --vnc/--display와 함께 사용하지 않습니다.')
        from 바탕화면 import 바탕화면실행
        raise SystemExit(바탕화면실행(인수배열.port, 통신사용=인수배열.network, 파일전송접속번호=인수배열.ftp_port, 전달규칙들=인수배열.forward, Resolución=인수배열.resolution, 게스트주소=인수배열.guest_ip, 호스트주소=인수배열.network_host))
    Opciones = ['-display', 인수배열.display, '-serial', 'mon:stdio']
    if 인수배열.vnc:
        Opciones += ['-vnc', 인수배열.vnc]
    if 인수배열.network:
        from 통신다리 import 통신다리
        with 통신다리(인수배열.ftp_port, 인수배열.forward, 게스트주소=인수배열.guest_ip, 호스트주소=인수배열.network_host) as 연결다리:
            상태 = subprocess.call(Comandu(인수배열.resolution) + Opciones + 연결다리.전달인수())
            if 연결다리.Fallu: raise SystemExit('network bridge: ' + 연결다리.Fallu)
        raise SystemExit(상태)
    raise SystemExit(subprocess.call(Comandu(인수배열.resolution) + Opciones))


if __name__ == '__main__':
    Executar_2()
