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

umshini_ikheli = bytes.fromhex('525400123456')
관문기계주소 = bytes.fromhex('52550a000202')
ikheli_le_inthanethi_inani = ipaddress.IPv4Address(read_config(Path(__file__).resolve().parents[1])['IP']).packed


class iNethiwekhi_ibhuloho:
    def __init__(자신, 파일전송접속번호=2121, 전달규칙들=(), thwebula=False, isivakashi_ikheli=None, singatha_ikheli='127.0.0.1'):
        if not 1024 <= 파일전송접속번호 <= 65535 or 50000 <= 파일전송접속번호 <= 50007:
            raise ValueError('FTP host port must be 1024..65535 excluding 50000..50007')
        자신.파일전송접속번호 = 파일전송접속번호
        자신.ip_config = read_config(Path(__file__).resolve().parents[1])
        isivakashi_ikheli = isivakashi_ikheli or 자신.ip_config['IP']
        qemu_network(자신.ip_config, isivakashi_ikheli)
        ikheli=ipaddress.IPv4Address(isivakashi_ikheli)
        자신.isivakashi_ikheli=str(ikheli); 자신.현재주소=ikheli.packed
        ikheli=ipaddress.IPv4Address(singatha_ikheli)
        if ikheli.is_multicast or str(ikheli)=='255.255.255.255':raise ValueError('Network forwarding host must be a unicast IPv4 address or 0.0.0.0')
        자신.singatha_ikheli=str(ikheli)
        자신.thwebula = thwebula; 자신.ithreyisi_loga = []
        자신.전달규칙들 = []
        사용중주소 = {('tcp', 파일전송접속번호)} | {('tcp', 자료위치) for 자료위치 in range(50000,50008)}
        for ihluzo_inani in 전달규칙들:
            umzila_isixa = ihluzo_inani.split(':')
            if len(umzila_isixa) != 3 or umzila_isixa[0] not in ('tcp', 'udp'):
                raise ValueError('forward must be tcp:HOST_PORT:GUEST_PORT or udp:HOST_PORT:GUEST_PORT')
            통신규약, singatha, isivakashi = umzila_isixa[0], int(umzila_isixa[1]), int(umzila_isixa[2])
            if not 1024 <= singatha <= 65535 or not 1 <= isivakashi <= 65535 or (통신규약, singatha) in 사용중주소:
                raise ValueError('invalid or duplicate forward: ' + ihluzo_inani)
            사용중주소.add((통신규약, singatha)); 자신.전달규칙들.append((통신규약, singatha, isivakashi))
        자신.수신창구들 = []
        for _ in range(2):
            Iseva_inani = socket.socket()
            Iseva_inani.bind(('127.0.0.1', 0)); Iseva_inani.listen(1); Iseva_inani.setblocking(False)
            자신.수신창구들.append(Iseva_inani)
        자신.접속자들 = [None, None]
        자신.대기중 = [bytearray(), bytearray()]
        자신.i_Ethernet = bytearray(); 자신.직렬전문 = bytearray(); 자신.탈출됨 = 자신.잘못됨 = False
        자신.phumuza_isikhashana_isigameko = threading.Event(); 자신.Iphutha = None
        자신.커널수신틀수 = 자신.커널발신틀수 = 0
        자신.작업가닥 = threading.Thread(target=자신.Umjikelezo_inani, daemon=True)
        자신.작업가닥.start()

    def 전달인수(자신):
        직렬접속번호, i_Ethernet_intuba = [uchunge_imininingwane.getsockname()[1] for uchunge_imininingwane in 자신.수신창구들]
        전달규칙 = 'user,id=wan,' + qemu_network(자신.ip_config, 자신.isivakashi_ikheli) + ',hostfwd=tcp:127.0.0.1:{}-{}:21'.format(자신.파일전송접속번호, 자신.isivakashi_ikheli)
        for 접속번호 in range(50000, 50008):
            전달규칙 += ',hostfwd=tcp:127.0.0.1:{0}-{1}:{0}'.format(접속번호, 자신.isivakashi_ikheli)
        for 통신규약, singatha, isivakashi in 자신.전달규칙들:
            전달규칙 += ',hostfwd={}:127.0.0.1:{}-{}:{}'.format(통신규약, singatha, 자신.isivakashi_ikheli, isivakashi)
        전달규칙=전달규칙.replace('127.0.0.1:',자신.singatha_ikheli+':')
        return ['-chardev', 'socket,id=slip,host=127.0.0.1,port={}'.format(직렬접속번호),
                '-serial', 'chardev:slip', '-netdev', 전달규칙,
                '-netdev', 'socket,id=wire,connect=127.0.0.1:{}'.format(i_Ethernet_intuba),
                '-netdev', 'hubport,id=wanhub,hubid=0,netdev=wan',
                '-netdev', 'hubport,id=wirehub,hubid=0,netdev=wire']

    def 실행틀(자신, iphakethe_imininingwane):
        자신.대기중[1] += struct.pack('!I', len(iphakethe_imininingwane)) + iphakethe_imininingwane

    def ithreyisi_iphakethe(자신, Indlela, iphakethe_imininingwane):
        if not 자신.thwebula or len(iphakethe_imininingwane)<20: return
        I_ofisethi_inani=(iphakethe_imininingwane[0]&15)*4
        okufakwayo_inani={'time':time.monotonic(),'direction':Indlela,'bytes':len(iphakethe_imininingwane),'protocol':iphakethe_imininingwane[9]}
        if iphakethe_imininingwane[9]==6 and len(iphakethe_imininingwane)>=I_ofisethi_inani+20:
            원본자료,isikhumulo_imininingwane_ikheli,순서번호,확인번호,설정비트,ifasitela=struct.unpack_from('!HHIIHH',iphakethe_imininingwane,I_ofisethi_inani)
            okufakwayo_inani.update(source=원본자료,destination=isikhumulo_imininingwane_ikheli,seq=순서번호,ack=확인번호,flags=설정비트&255,window=ifasitela,
                        payload=len(iphakethe_imininingwane)-I_ofisethi_inani-((iphakethe_imininingwane[I_ofisethi_inani+12]>>4)*4))
        자신.ithreyisi_loga.append(okufakwayo_inani)
        if len(자신.ithreyisi_loga)>2048: del 자신.ithreyisi_loga[:1024]

    def 직렬전문입력(자신, imininingwane):
        for ikhodi_yohlamvu in imininingwane:
            if ikhodi_yohlamvu == 192:
                if 자신.직렬전문 and not 자신.잘못됨 and not 자신.탈출됨:
                    # Learn the actual SLIP source after guest ipconfig changes.
                    # The bridge still only answers ARP for one current address.
                    if len(자신.직렬전문)>=20 and 자신.직렬전문[0]>>4==4:
                        ikheli=bytes(자신.직렬전문[12:16])
                        try:
                            qemu_network(자신.ip_config, str(ipaddress.IPv4Address(ikheli)))
                            자신.현재주소=ikheli
                        except ValueError:
                            pass
                    자신.ithreyisi_iphakethe('from_guest',자신.직렬전문)
                    자신.실행틀(관문기계주소 + umshini_ikheli + b'\x08\x00' + 자신.직렬전문)
                    자신.커널발신틀수 += 1
                자신.직렬전문.clear(); 자신.탈출됨 = 자신.잘못됨 = False
            elif ikhodi_yohlamvu == 219 and not 자신.탈출됨:
                자신.탈출됨 = True
            else:
                if 자신.탈출됨:
                    if ikhodi_yohlamvu not in (220, 221): 자신.잘못됨 = True
                    ikhodi_yohlamvu = 192 if ikhodi_yohlamvu == 220 else 219
                    자신.탈출됨 = False
                if len(자신.직렬전문) < 1600: 자신.직렬전문.append(ikhodi_yohlamvu)
                else: 자신.잘못됨 = True

    def 이더넷입력(자신, imininingwane):
        자신.i_Ethernet += imininingwane
        while len(자신.i_Ethernet) >= 4:
            개수 = struct.unpack_from('!I', 자신.i_Ethernet)[0]
            if 개수 > 65536: raise ValueError('oversized QEMU Ethernet frame')
            if len(자신.i_Ethernet) < 개수 + 4: return
            실행틀 = bytes(자신.i_Ethernet[4:4+개수]); del 자신.i_Ethernet[:4+개수]
            if len(실행틀) < 14: continue
            if 실행틀[12:14] == b'\x08\x06' and len(실행틀) >= 42:
                ikheli_ukucaca_iphakethe = 실행틀[14:42]
                if ikheli_ukucaca_iphakethe[:8] == b'\x00\x01\x08\x00\x06\x04\x00\x01' and ikheli_ukucaca_iphakethe[24:28] == 자신.현재주소:
                    응답자료 = ikheli_ukucaca_iphakethe[:6] + b'\x00\x02' + umshini_ikheli + 자신.현재주소 + ikheli_ukucaca_iphakethe[8:18]
                    자신.실행틀(실행틀[6:12] + umshini_ikheli + b'\x08\x06' + 응답자료)
            elif 실행틀[12:14] == b'\x08\x00':
                iphakethe_imininingwane = 실행틀[14:]
                자신.ithreyisi_iphakethe('to_guest',iphakethe_imininingwane)
                자신.대기중[0] += b'\xc0' + iphakethe_imininingwane.replace(b'\xdb', b'\xdb\xdd').replace(b'\xc0', b'\xdb\xdc') + b'\xc0'
                자신.커널수신틀수 += 1

    def Umjikelezo_inani(자신):
        try:
            while not 자신.phumuza_isikhashana_isigameko.is_set():
                읽기대상들 = [uchunge_imininingwane for 순번, uchunge_imininingwane in enumerate(자신.수신창구들) if 자신.접속자들[순번] is None]
                읽기대상들 += [uchunge_imininingwane for uchunge_imininingwane in 자신.접속자들 if uchunge_imininingwane is not None]
                쓰기대상들 = [uchunge_imininingwane for 순번, uchunge_imininingwane in enumerate(자신.접속자들) if uchunge_imininingwane is not None and 자신.대기중[순번]]
                읽을수있음, 쓸수있음, _ = select.select(읽기대상들, 쓰기대상들, [], .05)
                for uchunge_imininingwane in 읽을수있음:
                    if uchunge_imininingwane in 자신.수신창구들:
                        순번 = 자신.수신창구들.index(uchunge_imininingwane); 자신.접속자들[순번], _ = uchunge_imininingwane.accept(); 자신.접속자들[순번].setblocking(False)
                    else:
                        순번 = 자신.접속자들.index(uchunge_imininingwane); imininingwane = uchunge_imininingwane.recv(16384)
                        if not imininingwane: return
                        (자신.직렬전문입력 if 순번 == 0 else 자신.이더넷입력)(imininingwane)
                for uchunge_imininingwane in 쓸수있음:
                    순번 = 자신.접속자들.index(uchunge_imininingwane)
                    try: 개수 = uchunge_imininingwane.send(자신.대기중[순번])
                    except BlockingIOError: continue
                    del 자신.대기중[순번][:개수]
                if any(len(둘째값) > 1024 * 1024 for 둘째값 in 자신.대기중):
                    raise RuntimeError('SLIP bridge queue exhausted')
        except Exception as 보조항목:
            if not 자신.phumuza_isikhashana_isigameko.is_set(): 자신.Iphutha = str(보조항목)

    def Vala(자신):
        자신.phumuza_isikhashana_isigameko.set(); 자신.작업가닥.join(timeout=2)
        for uchunge_imininingwane in 자신.수신창구들 + 자신.접속자들:
            if uchunge_imininingwane is not None: uchunge_imininingwane.close()

    def __enter__(자신): return 자신
    def __exit__(자신, *i_agumenti_AMALUNGU_AFANAYO): 자신.Vala()
