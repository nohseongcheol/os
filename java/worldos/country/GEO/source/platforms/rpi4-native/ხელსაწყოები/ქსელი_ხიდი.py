"""Layer-2/SLIP bridge. TCP, UDP and FTP are processed by the guest, not Python.

QEMU's user network supplies NAT/host forwarding. raspi4b has no emulated GENET,
so a second UART carries IPv4 packets to the guest's lwIP stack.
"""
import select
import socket
import struct
import threading
import time
import ipaddress
import sys
from pathlib import Path
sys.path.insert(0, str(Path(__file__).resolve().parents[1] / 'tools'))
from ip_config import read_config, qemu_network

კომპიუტერი_მისამართი = bytes.fromhex('525400123456')
관문기계주소 = bytes.fromhex('52550a000202')
ინტერნეტის_მისამართი_მნიშვნელობა = ipaddress.IPv4Address(read_config(Path(__file__).resolve().parents[1])['IP']).packed


class ქსელი_ხიდი:
    def __init__(자신, 파일전송접속번호=2121, 전달규칙들=(), გადაღება=False, სტუმარი_მისამართი=None, მასპინძელი_მისამართი='127.0.0.1'):
        if not 1024 <= 파일전송접속번호 <= 65535 or 50000 <= 파일전송접속번호 <= 50007:
            raise ValueError('FTP host port must be 1024..65535 excluding 50000..50007')
        자신.파일전송접속번호 = 파일전송접속번호
        자신.ip_config = read_config(Path(__file__).resolve().parents[1])
        სტუმარი_მისამართი = სტუმარი_მისამართი or 자신.ip_config['IP']
        qemu_network(자신.ip_config, სტუმარი_მისამართი)
        მისამართი=ipaddress.IPv4Address(სტუმარი_მისამართი)
        자신.სტუმარი_მისამართი=str(მისამართი); 자신.현재주소=მისამართი.packed
        მისამართი=ipaddress.IPv4Address(მასპინძელი_მისამართი)
        if მისამართი.is_multicast or str(მისამართი)=='255.255.255.255':raise ValueError('Network forwarding host must be a unicast IPv4 address or 0.0.0.0')
        자신.მასპინძელი_მისამართი=str(მისამართი)
        자신.გადაღება = გადაღება; 자신.추적기록 = []
        자신.전달규칙들 = []
        사용중주소 = {('tcp', 파일전송접속번호)} | {('tcp', მონაცემები_პოზიცია) for მონაცემები_პოზიცია in range(50000,50008)}
        for წესი_მნიშვნელობა in 전달규칙들:
            მდებარეობა_კომპონენტი = წესი_მნიშვნელობა.split(':')
            if len(მდებარეობა_კომპონენტი) != 3 or მდებარეობა_კომპონენტი[0] not in ('tcp', 'udp'):
                raise ValueError('forward must be tcp:HOST_PORT:GUEST_PORT or udp:HOST_PORT:GUEST_PORT')
            통신규약, მასპინძელი, სტუმარი = მდებარეობა_კომპონენტი[0], int(მდებარეობა_კომპონენტი[1]), int(მდებარეობა_კომპონენტი[2])
            if not 1024 <= მასპინძელი <= 65535 or not 1 <= სტუმარი <= 65535 or (통신규약, მასპინძელი) in 사용중주소:
                raise ValueError('invalid or duplicate forward: ' + წესი_მნიშვნელობა)
            사용중주소.add((통신규약, მასპინძელი)); 자신.전달규칙들.append((통신규약, მასპინძელი, სტუმარი))
        자신.수신창구들 = []
        for _ in range(2):
            სერვერი_მნიშვნელობა = socket.socket()
            სერვერი_მნიშვნელობა.bind(('127.0.0.1', 0)); სერვერი_მნიშვნელობა.listen(1); სერვერი_მნიშვნელობა.setblocking(False)
            자신.수신창구들.append(სერვერი_მნიშვნელობა)
        자신.접속자들 = [None, None]
        자신.대기중 = [bytearray(), bytearray()]
        자신.ეთერნეთი = bytearray(); 자신.직렬전문 = bytearray(); 자신.탈출됨 = 자신.잘못됨 = False
        자신.პაუზა_მოვლენა = threading.Event(); 자신.შეცდომა = None
        자신.커널수신틀수 = 자신.커널발신틀수 = 0
        자신.작업가닥 = threading.Thread(target=자신.ციკლი_მნიშვნელობა, daemon=True)
        자신.작업가닥.start()

    def 전달인수(자신):
        직렬접속번호, ეთერნეტის_პორტი = [სტრიქონი_მონაცემები.getsockname()[1] for სტრიქონი_მონაცემები in 자신.수신창구들]
        전달규칙 = 'user,id=wan,' + qemu_network(자신.ip_config, 자신.სტუმარი_მისამართი) + ',hostfwd=tcp:127.0.0.1:{}-{}:21'.format(자신.파일전송접속번호, 자신.სტუმარი_მისამართი)
        for პორტის_ნომერი in range(50000, 50008):
            전달규칙 += ',hostfwd=tcp:127.0.0.1:{0}-{1}:{0}'.format(პორტის_ნომერი, 자신.სტუმარი_მისამართი)
        for 통신규약, მასპინძელი, სტუმარი in 자신.전달규칙들:
            전달규칙 += ',hostfwd={}:127.0.0.1:{}-{}:{}'.format(통신규약, მასპინძელი, 자신.სტუმარი_მისამართი, სტუმარი)
        전달규칙=전달규칙.replace('127.0.0.1:',자신.მასპინძელი_მისამართი+':')
        return ['-chardev', 'socket,id=slip,host=127.0.0.1,port={}'.format(직렬접속번호),
                '-serial', 'chardev:slip', '-netdev', 전달규칙,
                '-netdev', 'socket,id=wire,connect=127.0.0.1:{}'.format(ეთერნეტის_პორტი),
                '-netdev', 'hubport,id=wanhub,hubid=0,netdev=wan',
                '-netdev', 'hubport,id=wirehub,hubid=0,netdev=wire']

    def 실행틀(자신, 꾸러미자료):
        자신.대기중[1] += struct.pack('!I', len(꾸러미자료)) + 꾸러미자료

    def 전문추적(자신, მიმართულება, 꾸러미자료):
        if not 자신.გადაღება or len(꾸러미자료)<20: return
        ოფსეტი_მნიშვნელობა=(꾸러미자료[0]&15)*4
        შენატანი_მნიშვნელობა={'time':time.monotonic(),'direction':მიმართულება,'bytes':len(꾸러미자료),'protocol':꾸러미자료[9]}
        if 꾸러미자료[9]==6 and len(꾸러미자료)>=ოფსეტი_მნიშვნელობა+20:
            원본자료,მიმართულება_მონაცემები_მისამართი,순서번호,확인번호,설정비트,ფანჯარა=struct.unpack_from('!HHIIHH',꾸러미자료,ოფსეტი_მნიშვნელობა)
            შენატანი_მნიშვნელობა.update(source=원본자료,destination=მიმართულება_მონაცემები_მისამართი,seq=순서번호,ack=확인번호,flags=설정비트&255,window=ფანჯარა,
                        payload=len(꾸러미자료)-ოფსეტი_მნიშვნელობა-((꾸러미자료[ოფსეტი_მნიშვნელობა+12]>>4)*4))
        자신.추적기록.append(შენატანი_მნიშვნელობა)
        if len(자신.추적기록)>2048: del 자신.추적기록[:1024]

    def 직렬전문입력(자신, მონაცემები):
        for სიმბოლოს_კოდი in მონაცემები:
            if სიმბოლოს_კოდი == 192:
                if 자신.직렬전문 and not 자신.잘못됨 and not 자신.탈출됨:
                    # Learn the actual SLIP source after guest ipconfig changes.
                    # The bridge still only answers ARP for one current address.
                    if len(자신.직렬전문)>=20 and 자신.직렬전문[0]>>4==4:
                        მისამართი=bytes(자신.직렬전문[12:16])
                        try:
                            qemu_network(자신.ip_config, str(ipaddress.IPv4Address(მისამართი)))
                            자신.현재주소=მისამართი
                        except ValueError:
                            pass
                    자신.전문추적('from_guest',자신.직렬전문)
                    자신.실행틀(관문기계주소 + კომპიუტერი_მისამართი + b'\x08\x00' + 자신.직렬전문)
                    자신.커널발신틀수 += 1
                자신.직렬전문.clear(); 자신.탈출됨 = 자신.잘못됨 = False
            elif სიმბოლოს_კოდი == 219 and not 자신.탈출됨:
                자신.탈출됨 = True
            else:
                if 자신.탈출됨:
                    if სიმბოლოს_კოდი not in (220, 221): 자신.잘못됨 = True
                    სიმბოლოს_კოდი = 192 if სიმბოლოს_კოდი == 220 else 219
                    자신.탈출됨 = False
                if len(자신.직렬전문) < 1600: 자신.직렬전문.append(სიმბოლოს_კოდი)
                else: 자신.잘못됨 = True

    def 이더넷입력(자신, მონაცემები):
        자신.ეთერნეთი += მონაცემები
        while len(자신.ეთერნეთი) >= 4:
            개수 = struct.unpack_from('!I', 자신.ეთერნეთი)[0]
            if 개수 > 65536: raise ValueError('oversized QEMU Ethernet frame')
            if len(자신.ეთერნეთი) < 개수 + 4: return
            실행틀 = bytes(자신.ეთერნეთი[4:4+개수]); del 자신.ეთერნეთი[:4+개수]
            if len(실행틀) < 14: continue
            if 실행틀[12:14] == b'\x08\x06' and len(실행틀) >= 42:
                주소찾기전문 = 실행틀[14:42]
                if 주소찾기전문[:8] == b'\x00\x01\x08\x00\x06\x04\x00\x01' and 주소찾기전문[24:28] == 자신.현재주소:
                    პასუხი_1262b476 = 주소찾기전문[:6] + b'\x00\x02' + კომპიუტერი_მისამართი + 자신.현재주소 + 주소찾기전문[8:18]
                    자신.실행틀(실행틀[6:12] + კომპიუტერი_მისამართი + b'\x08\x06' + პასუხი_1262b476)
            elif 실행틀[12:14] == b'\x08\x00':
                꾸러미자료 = 실행틀[14:]
                자신.전문추적('to_guest',꾸러미자료)
                자신.대기중[0] += b'\xc0' + 꾸러미자료.replace(b'\xdb', b'\xdb\xdd').replace(b'\xc0', b'\xdb\xdc') + b'\xc0'
                자신.커널수신틀수 += 1

    def ციკლი_მნიშვნელობა(자신):
        try:
            while not 자신.პაუზა_მოვლენა.is_set():
                읽기대상들 = [სტრიქონი_მონაცემები for 순번, სტრიქონი_მონაცემები in enumerate(자신.수신창구들) if 자신.접속자들[순번] is None]
                읽기대상들 += [სტრიქონი_მონაცემები for სტრიქონი_მონაცემები in 자신.접속자들 if სტრიქონი_მონაცემები is not None]
                쓰기대상들 = [სტრიქონი_მონაცემები for 순번, სტრიქონი_მონაცემები in enumerate(자신.접속자들) if სტრიქონი_მონაცემები is not None and 자신.대기중[순번]]
                읽을수있음, 쓸수있음, _ = select.select(읽기대상들, 쓰기대상들, [], .05)
                for სტრიქონი_მონაცემები in 읽을수있음:
                    if სტრიქონი_მონაცემები in 자신.수신창구들:
                        순번 = 자신.수신창구들.index(სტრიქონი_მონაცემები); 자신.접속자들[순번], _ = სტრიქონი_მონაცემები.accept(); 자신.접속자들[순번].setblocking(False)
                    else:
                        순번 = 자신.접속자들.index(სტრიქონი_მონაცემები); მონაცემები = სტრიქონი_მონაცემები.recv(16384)
                        if not მონაცემები: return
                        (자신.직렬전문입력 if 순번 == 0 else 자신.이더넷입력)(მონაცემები)
                for სტრიქონი_მონაცემები in 쓸수있음:
                    순번 = 자신.접속자들.index(სტრიქონი_მონაცემები)
                    try: 개수 = სტრიქონი_მონაცემები.send(자신.대기중[순번])
                    except BlockingIOError: continue
                    del 자신.대기중[순번][:개수]
                if any(len(둘째값) > 1024 * 1024 for 둘째값 in 자신.대기중):
                    raise RuntimeError('SLIP bridge queue exhausted')
        except Exception as 보조항목:
            if not 자신.პაუზა_მოვლენა.is_set(): 자신.შეცდომა = str(보조항목)

    def დახურვა(자신):
        자신.პაუზა_მოვლენა.set(); 자신.작업가닥.join(timeout=2)
        for სტრიქონი_მონაცემები in 자신.수신창구들 + 자신.접속자들:
            if სტრიქონი_მონაცემები is not None: სტრიქონი_მონაცემები.close()

    def __enter__(자신): return 자신
    def __exit__(자신, *არგუმენტი_მასივი): 자신.დახურვა()
