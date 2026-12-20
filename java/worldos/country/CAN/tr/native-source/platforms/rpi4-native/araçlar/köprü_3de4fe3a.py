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

mutlak_adres = bytes.fromhex('525400123456')
ağ_geçidi_donanım_ADRES = bytes.fromhex('52550a000202')
İnternet_adresi_değer = ipaddress.IPv4Address(read_config(Path(__file__).resolve().parents[1])['IP']).packed


class köprü_3de4fe3a:
    def __init__(özDeğer, dosya_aktarımı_bağlantı_noktası_numarası=2121, iletimKuralları=(), çekmek=False, konuk_ADRES=None, konak_ADRES='127.0.0.1'):
        if not 1024 <= dosya_aktarımı_bağlantı_noktası_numarası <= 65535 or 50000 <= dosya_aktarımı_bağlantı_noktası_numarası <= 50007:
            raise ValueError('FTP host port must be 1024..65535 excluding 50000..50007')
        özDeğer.dosya_aktarımı_bağlantı_noktası_numarası = dosya_aktarımı_bağlantı_noktası_numarası
        özDeğer.ip_config = read_config(Path(__file__).resolve().parents[1])
        konuk_ADRES = konuk_ADRES or özDeğer.ip_config['IP']
        qemu_network(özDeğer.ip_config, konuk_ADRES)
        ADRES=ipaddress.IPv4Address(konuk_ADRES)
        özDeğer.konuk_ADRES=str(ADRES); özDeğer.geçerli_ADRES=ADRES.packed
        ADRES=ipaddress.IPv4Address(konak_ADRES)
        if ADRES.is_multicast or str(ADRES)=='255.255.255.255':raise ValueError('Network forwarding host must be a unicast IPv4 address or 0.0.0.0')
        özDeğer.konak_ADRES=str(ADRES)
        özDeğer.çekmek = çekmek; özDeğer.izleme_günlüğü = []
        özDeğer.iletimKuralları = []
        dolu = {('tcp', dosya_aktarımı_bağlantı_noktası_numarası)} | {('tcp', veri_konum) for veri_konum in range(50000,50008)}
        for kural_değer in iletimKuralları:
            yol_bileşen = kural_değer.split(':')
            if len(yol_bileşen) != 3 or yol_bileşen[0] not in ('tcp', 'udp'):
                raise ValueError('forward must be tcp:HOST_PORT:GUEST_PORT or udp:HOST_PORT:GUEST_PORT')
            ağ_ABI, konak, konuk = yol_bileşen[0], int(yol_bileşen[1]), int(yol_bileşen[2])
            if not 1024 <= konak <= 65535 or not 1 <= konuk <= 65535 or (ağ_ABI, konak) in dolu:
                raise ValueError('invalid or duplicate forward: ' + kural_değer)
            dolu.add((ağ_ABI, konak)); özDeğer.iletimKuralları.append((ağ_ABI, konak, konuk))
        özDeğer.alımPortları = []
        for _ in range(2):
            sunucu_değer = socket.socket()
            sunucu_değer.bind(('127.0.0.1', 0)); sunucu_değer.listen(1); sunucu_değer.setblocking(False)
            özDeğer.alımPortları.append(sunucu_değer)
        özDeğer.istemciler = [None, None]
        özDeğer.bilgi_teknolojisi_Beklemede = [bytearray(), bytearray()]
        özDeğer.Ethernet = bytearray(); özDeğer.seriDatagram = bytearray(); özDeğer.kaçışlı = özDeğer.bilgi_teknolojisi_geçersiz = False
        özDeğer.Duraklat_olay = threading.Event(); özDeğer.hata = None
        özDeğer.konuğaGidenÇerçeveler = özDeğer.konuktanGelenÇerçeveler = 0
        özDeğer.arkaPlanGörevi = threading.Thread(target=özDeğer.Döngü_değer, daemon=True)
        özDeğer.arkaPlanGörevi.start()

    def iletilenArgüman(özDeğer):
        seriPortNumarası, Ethernet_bağlantı_noktası = [dize_veri.getsockname()[1] for dize_veri in özDeğer.alımPortları]
        iletimKuralı = 'user,id=wan,' + qemu_network(özDeğer.ip_config, özDeğer.konuk_ADRES) + ',hostfwd=tcp:127.0.0.1:{}-{}:21'.format(özDeğer.dosya_aktarımı_bağlantı_noktası_numarası, özDeğer.konuk_ADRES)
        for bağlantı_noktası_numarası in range(50000, 50008):
            iletimKuralı += ',hostfwd=tcp:127.0.0.1:{0}-{1}:{0}'.format(bağlantı_noktası_numarası, özDeğer.konuk_ADRES)
        for ağ_ABI, konak, konuk in özDeğer.iletimKuralları:
            iletimKuralı += ',hostfwd={}:127.0.0.1:{}-{}:{}'.format(ağ_ABI, konak, özDeğer.konuk_ADRES, konuk)
        iletimKuralı=iletimKuralı.replace('127.0.0.1:',özDeğer.konak_ADRES+':')
        return ['-chardev', 'socket,id=slip,host=127.0.0.1,port={}'.format(seriPortNumarası),
                '-serial', 'chardev:slip', '-netdev', iletimKuralı,
                '-netdev', 'socket,id=wire,connect=127.0.0.1:{}'.format(Ethernet_bağlantı_noktası),
                '-netdev', 'hubport,id=wanhub,hubid=0,netdev=wan',
                '-netdev', 'hubport,id=wirehub,hubid=0,netdev=wire']

    def yürütme_kare(özDeğer, paket_veri):
        özDeğer.bilgi_teknolojisi_Beklemede[1] += struct.pack('!I', len(paket_veri)) + paket_veri

    def iz_paket(özDeğer, Yön, paket_veri):
        if not özDeğer.çekmek or len(paket_veri)<20: return
        Ofset_değer=(paket_veri[0]&15)*4
        girdi_değer={'time':time.monotonic(),'direction':Yön,'bytes':len(paket_veri),'protocol':paket_veri[9]}
        if paket_veri[9]==6 and len(paket_veri)>=Ofset_değer+20:
            özgünVeri,hedef_veri_ADRES,sıraNumarası,onayNumarası,Yapılandırma_BITS,Pencere=struct.unpack_from('!HHIIHH',paket_veri,Ofset_değer)
            girdi_değer.update(source=özgünVeri,destination=hedef_veri_ADRES,seq=sıraNumarası,ack=onayNumarası,flags=Yapılandırma_BITS&255,window=Pencere,
                        payload=len(paket_veri)-Ofset_değer-((paket_veri[Ofset_değer+12]>>4)*4))
        özDeğer.izleme_günlüğü.append(girdi_değer)
        if len(özDeğer.izleme_günlüğü)>2048: del özDeğer.izleme_günlüğü[:1024]

    def Seri_Hat_İnternet_Protokolü_artış(özDeğer, veri):
        for kod_noktası in veri:
            if kod_noktası == 192:
                if özDeğer.seriDatagram and not özDeğer.bilgi_teknolojisi_geçersiz and not özDeğer.kaçışlı:
                    # Learn the actual SLIP source after guest ipconfig changes.
                    # The bridge still only answers ARP for one current address.
                    if len(özDeğer.seriDatagram)>=20 and özDeğer.seriDatagram[0]>>4==4:
                        ADRES=bytes(özDeğer.seriDatagram[12:16])
                        try:
                            qemu_network(özDeğer.ip_config, str(ipaddress.IPv4Address(ADRES)))
                            özDeğer.geçerli_ADRES=ADRES
                        except ValueError:
                            pass
                    özDeğer.iz_paket('from_guest',özDeğer.seriDatagram)
                    özDeğer.yürütme_kare(ağ_geçidi_donanım_ADRES + mutlak_adres + b'\x08\x00' + özDeğer.seriDatagram)
                    özDeğer.konuktanGelenÇerçeveler += 1
                özDeğer.seriDatagram.clear(); özDeğer.kaçışlı = özDeğer.bilgi_teknolojisi_geçersiz = False
            elif kod_noktası == 219 and not özDeğer.kaçışlı:
                özDeğer.kaçışlı = True
            else:
                if özDeğer.kaçışlı:
                    if kod_noktası not in (220, 221): özDeğer.bilgi_teknolojisi_geçersiz = True
                    kod_noktası = 192 if kod_noktası == 220 else 219
                    özDeğer.kaçışlı = False
                if len(özDeğer.seriDatagram) < 1600: özDeğer.seriDatagram.append(kod_noktası)
                else: özDeğer.bilgi_teknolojisi_geçersiz = True

    def Ethernet_artış(özDeğer, veri):
        özDeğer.Ethernet += veri
        while len(özDeğer.Ethernet) >= 4:
            öğe_BAĞ_DEĞ_SAY = struct.unpack_from('!I', özDeğer.Ethernet)[0]
            if öğe_BAĞ_DEĞ_SAY > 65536: raise ValueError('oversized QEMU Ethernet frame')
            if len(özDeğer.Ethernet) < öğe_BAĞ_DEĞ_SAY + 4: return
            yürütme_kare = bytes(özDeğer.Ethernet[4:4+öğe_BAĞ_DEĞ_SAY]); del özDeğer.Ethernet[:4+öğe_BAĞ_DEĞ_SAY]
            if len(yürütme_kare) < 14: continue
            if yürütme_kare[12:14] == b'\x08\x06' and len(yürütme_kare) >= 42:
                ADRES_çözme_paket = yürütme_kare[14:42]
                if ADRES_çözme_paket[:8] == b'\x00\x01\x08\x00\x06\x04\x00\x01' and ADRES_çözme_paket[24:28] == özDeğer.geçerli_ADRES:
                    cevap = ADRES_çözme_paket[:6] + b'\x00\x02' + mutlak_adres + özDeğer.geçerli_ADRES + ADRES_çözme_paket[8:18]
                    özDeğer.yürütme_kare(yürütme_kare[6:12] + mutlak_adres + b'\x08\x06' + cevap)
            elif yürütme_kare[12:14] == b'\x08\x00':
                paket_veri = yürütme_kare[14:]
                özDeğer.iz_paket('to_guest',paket_veri)
                özDeğer.bilgi_teknolojisi_Beklemede[0] += b'\xc0' + paket_veri.replace(b'\xdb', b'\xdb\xdd').replace(b'\xc0', b'\xdb\xdc') + b'\xc0'
                özDeğer.konuğaGidenÇerçeveler += 1

    def Döngü_değer(özDeğer):
        try:
            while not özDeğer.Duraklat_olay.is_set():
                okuyucular = [dize_veri for sıraDizini, dize_veri in enumerate(özDeğer.alımPortları) if özDeğer.istemciler[sıraDizini] is None]
                okuyucular += [dize_veri for dize_veri in özDeğer.istemciler if dize_veri is not None]
                yazıcılar = [dize_veri for sıraDizini, dize_veri in enumerate(özDeğer.istemciler) if dize_veri is not None and özDeğer.bilgi_teknolojisi_Beklemede[sıraDizini]]
                okuyabilirMi, yazılabilir, _ = select.select(okuyucular, yazıcılar, [], .05)
                for dize_veri in okuyabilirMi:
                    if dize_veri in özDeğer.alımPortları:
                        sıraDizini = özDeğer.alımPortları.index(dize_veri); özDeğer.istemciler[sıraDizini], _ = dize_veri.accept(); özDeğer.istemciler[sıraDizini].setblocking(False)
                    else:
                        sıraDizini = özDeğer.istemciler.index(dize_veri); veri = dize_veri.recv(16384)
                        if not veri: return
                        (özDeğer.Seri_Hat_İnternet_Protokolü_artış if sıraDizini == 0 else özDeğer.Ethernet_artış)(veri)
                for dize_veri in yazılabilir:
                    sıraDizini = özDeğer.istemciler.index(dize_veri)
                    try: öğe_BAĞ_DEĞ_SAY = dize_veri.send(özDeğer.bilgi_teknolojisi_Beklemede[sıraDizini])
                    except BlockingIOError: continue
                    del özDeğer.bilgi_teknolojisi_Beklemede[sıraDizini][:öğe_BAĞ_DEĞ_SAY]
                if any(len(SANİYE_değer) > 1024 * 1024 for SANİYE_değer in özDeğer.bilgi_teknolojisi_Beklemede):
                    raise RuntimeError('SLIP bridge queue exhausted')
        except Exception as yardımcıGirdi:
            if not özDeğer.Duraklat_olay.is_set(): özDeğer.hata = str(yardımcıGirdi)

    def Kapat(özDeğer):
        özDeğer.Duraklat_olay.set(); özDeğer.arkaPlanGörevi.join(timeout=2)
        for dize_veri in özDeğer.alımPortları + özDeğer.istemciler:
            if dize_veri is not None: dize_veri.close()

    def __enter__(özDeğer): return özDeğer
    def __exit__(özDeğer, *bağımsız_değişken_DİZİ): özDeğer.Kapat()
