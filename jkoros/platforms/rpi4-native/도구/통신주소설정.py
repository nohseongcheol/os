"""인터넷 주소 설정을 읽고 검증하여 빌드·예제·가상망에 반영한다."""
import argparse as 인수해석
import ipaddress as 인터넷주소
import json as 자료표기
import os as 운영환경
from pathlib import Path as 경로
import re as 문자식

기본값 = {'IP': '192.168.0.100', 'NETMASK': '255.255.255.0',
            'GATEWAY': '192.168.0.1', 'DNS': '1.1.1.1'}


def 설정경로(시작경로):
    지정경로 = 운영환경.environ.get('IP_CONFIG')
    if 지정경로:
        설정파일 = 경로(지정경로).expanduser().resolve()
        if not 설정파일.is_file():
            raise ValueError('IP_CONFIG file does not exist: ' + str(설정파일))
        return 설정파일
    시작경로 = 경로(시작경로).resolve()
    # A country/language may override the shared WorldOS configuration.
    for 상위폴더 in (시작경로,) + tuple(시작경로.parents):
        if (상위폴더 / 'ip.conf').is_file() and ((상위폴더 / 'native.json').is_file() or
                (상위폴더 / 'native/generate.py').is_file()):
            return 상위폴더 / 'ip.conf'
    for 상위폴더 in (시작경로,) + tuple(시작경로.parents):
        if (상위폴더 / 'ip.conf').is_file():
            return 상위폴더 / 'ip.conf'
    return None


def 설정읽기(시작경로, 설정파일=None):
    설정파일 = 경로(설정파일) if 설정파일 is not None else 설정경로(시작경로)
    설정값 = dict(기본값)
    읽은항목 = set()
    if 설정파일 is not None:
        for 줄번호, 줄글 in enumerate(설정파일.read_text(encoding='utf-8').splitlines(), 1):
            줄글 = 줄글.split('#', 1)[0].strip()
            if not 줄글:
                continue
            항목, 구분, 값 = 줄글.partition('=')
            항목, 값 = 항목.strip(), 값.strip()
            if not 구분 or 항목 not in 설정값 or 항목 in 읽은항목:
                raise ValueError('{}:{}: unknown/duplicate key or invalid KEY=IPv4'.format(설정파일, 줄번호))
            설정값[항목] = str(인터넷주소.IPv4Address(값))
            읽은항목.add(항목)
    망접속 = 인터넷주소.IPv4Interface(설정값['IP'] + '/' + 설정값['NETMASK'])
    if str(망접속.netmask) != 설정값['NETMASK']:
        raise ValueError('NETMASK must be a contiguous IPv4 netmask')
    장치주소, 주소범위 = 망접속.ip, 망접속.network
    if 장치주소.is_multicast or 장치주소.is_loopback or 장치주소.is_unspecified or 장치주소 in (주소범위.network_address, 주소범위.broadcast_address) or int(장치주소) >> 24 >= 240:
        raise ValueError('IP must be a usable unicast host address')
    관문주소 = 인터넷주소.IPv4Address(설정값['GATEWAY'])
    if int(관문주소) and (관문주소 not in 주소범위 or 관문주소 == 장치주소 or 관문주소 in (주소범위.network_address, 주소범위.broadcast_address) or 관문주소.is_multicast):
        raise ValueError('GATEWAY must be another host in the subnet, or 0.0.0.0')
    이름서버주소 = 인터넷주소.IPv4Address(설정값['DNS'])
    if 이름서버주소.is_multicast or 이름서버주소.is_unspecified or 이름서버주소.is_loopback or int(이름서버주소) >> 28 >= 14:
        raise ValueError('DNS must be a unicast IPv4 address')
    설정값.update({'network':str(주소범위),'prefix':주소범위.prefixlen,
                  'path':str(설정파일) if 설정파일 is not None else None})
    return 설정값


def 가상망설정(통신설정, 가상주소=None):
    """NAT and the guest must agree on the subnet, gateway and forwarding IP."""
    주소범위 = 인터넷주소.IPv4Network(통신설정['network'])
    # libslirp reserves subnet-relative host/DNS addresses; keep them distinct.
    관문주소 = 인터넷주소.IPv4Address(통신설정['GATEWAY'])
    if not int(관문주소):
        관문주소 = 주소범위.network_address + 2
    이름서버주소 = 주소범위.network_address + 3
    장치주소 = 인터넷주소.IPv4Address(가상주소 or 통신설정['IP'])
    if 주소범위.prefixlen > 29 or 관문주소 in (주소범위.network_address, 주소범위.broadcast_address, 이름서버주소) or 장치주소 not in 주소범위 or 장치주소 in (주소범위.network_address, 주소범위.broadcast_address, 관문주소, 이름서버주소):
        raise ValueError('QEMU NAT requires /29 or wider and distinct guest, gateway and DNS host addresses')
    return 'net={},host={},dns={}'.format(주소범위, 관문주소, 이름서버주소)


def 머리쓰기(시작경로, 목적경로):
    통신설정 = 설정읽기(시작경로)
    원문줄 = ['/* Generated from ip.conf; do not edit. */']
    for 항목 in ('IP', 'NETMASK', 'GATEWAY', 'DNS'):
        원문줄.append('#define IP_CONFIG_{} 0x{:08x}u'.format(항목, int(인터넷주소.IPv4Address(통신설정[항목]))))
    경로(목적경로).write_text('\n'.join(원문줄) + '\n', encoding='utf-8')
    return 통신설정


def 자바설정(원본경로, 목적경로, 통신설정):
    원문 = 경로(원본경로).read_text(encoding='utf-8')
    for 항목 in ('IP', 'NETMASK', 'GATEWAY'):
        찾을꼴 = r'0x[0-9a-fA-F]+(?=; /\* ip.conf:' + 항목 + r' \*/)'
        원문, 바뀐수 = 문자식.subn(찾을꼴, '0x{:08x}'.format(int(인터넷주소.IPv4Address(통신설정[항목]))), 원문)
        if 바뀐수 != 1:
            raise ValueError('Missing Java ip.conf marker: ' + 항목)
    원문 = 문자식.sub(r'NET RTL8139 [^"\\]+ UDP', 'NET RTL8139 {}/{} gateway {} UDP'.format(통신설정['IP'], 통신설정['prefix'], 통신설정['GATEWAY']), 원문)
    저장경로 = 경로(목적경로)
    저장경로.parent.mkdir(parents=True, exist_ok=True)
    if not 저장경로.is_file() or 저장경로.read_text(encoding='utf-8') != 원문:
        저장경로.write_text(원문, encoding='utf-8')


def 예제주소반영(원문, 통신설정):
    """Keep bundled QEMU host examples/package helpers on the selected gateway."""
    return 원문.replace('10.0.2.2', 통신설정['GATEWAY']).replace(
        '0x0a000202', '0x{:08x}'.format(int(인터넷주소.IPv4Address(통신설정['GATEWAY']))))


def 시작():
    해석기 = 인수해석.ArgumentParser(description=__doc__)
    해석기.add_argument('--root', dest='기준경로', type=경로, default=경로(__file__).resolve().parents[3])
    해석기.add_argument('--java', dest='자바원문', nargs=2, metavar=('SOURCE', 'DESTINATION'))
    해석기.add_argument('--qemu', dest='가상망', action='store_true')
    인수 = 해석기.parse_args()
    통신설정 = 설정읽기(인수.기준경로)
    if 인수.자바원문:
        자바설정(*인수.자바원문, 통신설정=통신설정)
    elif 인수.가상망:
        print(가상망설정(통신설정))
    else:
        print(자료표기.dumps(통신설정, sort_keys=True))


if __name__ == '__main__':
    시작()
