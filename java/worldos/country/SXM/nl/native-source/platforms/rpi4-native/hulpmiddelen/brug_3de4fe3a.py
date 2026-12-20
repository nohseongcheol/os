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

absoluut_adres = bytes.fromhex('525400123456')
gateway_hardware_ADRES = bytes.fromhex('52550a000202')
internetadres_WAARDE = ipaddress.IPv4Address(read_config(Path(__file__).resolve().parents[1])['IP']).packed


class brug_3de4fe3a:
    def __init__(eigenWaarde, bestandsoverdracht_poortnummer=2121, doorstuurregels=(), Capture=False, gast_ADRES=None, host_ADRES='127.0.0.1'):
        if not 1024 <= bestandsoverdracht_poortnummer <= 65535 or 50000 <= bestandsoverdracht_poortnummer <= 50007:
            raise ValueError('FTP host port must be 1024..65535 excluding 50000..50007')
        eigenWaarde.bestandsoverdracht_poortnummer = bestandsoverdracht_poortnummer
        eigenWaarde.ip_config = read_config(Path(__file__).resolve().parents[1])
        gast_ADRES = gast_ADRES or eigenWaarde.ip_config['IP']
        qemu_network(eigenWaarde.ip_config, gast_ADRES)
        ADRES=ipaddress.IPv4Address(gast_ADRES)
        eigenWaarde.gast_ADRES=str(ADRES); eigenWaarde.actueel_ADRES=ADRES.packed
        ADRES=ipaddress.IPv4Address(host_ADRES)
        if ADRES.is_multicast or str(ADRES)=='255.255.255.255':raise ValueError('Network forwarding host must be a unicast IPv4 address or 0.0.0.0')
        eigenWaarde.host_ADRES=str(ADRES)
        eigenWaarde.Capture = Capture; eigenWaarde.traceerlogboek = []
        eigenWaarde.doorstuurregels = []
        bezet = {('tcp', bestandsoverdracht_poortnummer)} | {('tcp', gegevens_functie) for gegevens_functie in range(50000,50008)}
        for regel_WAARDE in doorstuurregels:
            pad_onderdeel = regel_WAARDE.split(':')
            if len(pad_onderdeel) != 3 or pad_onderdeel[0] not in ('tcp', 'udp'):
                raise ValueError('forward must be tcp:HOST_PORT:GUEST_PORT or udp:HOST_PORT:GUEST_PORT')
            NetwerkABI, host, gast = pad_onderdeel[0], int(pad_onderdeel[1]), int(pad_onderdeel[2])
            if not 1024 <= host <= 65535 or not 1 <= gast <= 65535 or (NetwerkABI, host) in bezet:
                raise ValueError('invalid or duplicate forward: ' + regel_WAARDE)
            bezet.add((NetwerkABI, host)); eigenWaarde.doorstuurregels.append((NetwerkABI, host, gast))
        eigenWaarde.ontvangstpoorten = []
        for _ in range(2):
            server_WAARDE = socket.socket()
            server_WAARDE.bind(('127.0.0.1', 0)); server_WAARDE.listen(1); server_WAARDE.setblocking(False)
            eigenWaarde.ontvangstpoorten.append(server_WAARDE)
        eigenWaarde.cliënten = [None, None]
        eigenWaarde.informatie_In_behandeling = [bytearray(), bytearray()]
        eigenWaarde.Ethernet = bytearray(); eigenWaarde.serieelDatagram = bytearray(); eigenWaarde.geëscapet = eigenWaarde.informatie_nietig = False
        eigenWaarde.Onderbreken_gebeurtenis = threading.Event(); eigenWaarde.fout = None
        eigenWaarde.framesNaarGast = eigenWaarde.framesVanGast = 0
        eigenWaarde.achtergrondwerker = threading.Thread(target=eigenWaarde.cyclus_WAARDE, daemon=True)
        eigenWaarde.achtergrondwerker.start()

    def doorgestuurdArgument(eigenWaarde):
        COM_poort_nummer, ethernet_poort = [tekenreeks_gegevens.getsockname()[1] for tekenreeks_gegevens in eigenWaarde.ontvangstpoorten]
        doorstuurregel = 'user,id=wan,' + qemu_network(eigenWaarde.ip_config, eigenWaarde.gast_ADRES) + ',hostfwd=tcp:127.0.0.1:{}-{}:21'.format(eigenWaarde.bestandsoverdracht_poortnummer, eigenWaarde.gast_ADRES)
        for poortnummer in range(50000, 50008):
            doorstuurregel += ',hostfwd=tcp:127.0.0.1:{0}-{1}:{0}'.format(poortnummer, eigenWaarde.gast_ADRES)
        for NetwerkABI, host, gast in eigenWaarde.doorstuurregels:
            doorstuurregel += ',hostfwd={}:127.0.0.1:{}-{}:{}'.format(NetwerkABI, host, eigenWaarde.gast_ADRES, gast)
        doorstuurregel=doorstuurregel.replace('127.0.0.1:',eigenWaarde.host_ADRES+':')
        return ['-chardev', 'socket,id=slip,host=127.0.0.1,port={}'.format(COM_poort_nummer),
                '-serial', 'chardev:slip', '-netdev', doorstuurregel,
                '-netdev', 'socket,id=wire,connect=127.0.0.1:{}'.format(ethernet_poort),
                '-netdev', 'hubport,id=wanhub,hubid=0,netdev=wan',
                '-netdev', 'hubport,id=wirehub,hubid=0,netdev=wire']

    def uitvoerbewerking_frame(eigenWaarde, pakket_gegevens):
        eigenWaarde.informatie_In_behandeling[1] += struct.pack('!I', len(pakket_gegevens)) + pakket_gegevens

    def spoor_pakket(eigenWaarde, Richting, pakket_gegevens):
        if not eigenWaarde.Capture or len(pakket_gegevens)<20: return
        VERSCHUIVING_WAARDE=(pakket_gegevens[0]&15)*4
        invoer_WAARDE_962f286b={'time':time.monotonic(),'direction':Richting,'bytes':len(pakket_gegevens),'protocol':pakket_gegevens[9]}
        if pakket_gegevens[9]==6 and len(pakket_gegevens)>=VERSCHUIVING_WAARDE+20:
            oorspronkelijkeGegevens,doel_gegevens_ADRES,order_nummer,bevestigingsnummer,configuratie_BITS,Venster=struct.unpack_from('!HHIIHH',pakket_gegevens,VERSCHUIVING_WAARDE)
            invoer_WAARDE_962f286b.update(source=oorspronkelijkeGegevens,destination=doel_gegevens_ADRES,seq=order_nummer,ack=bevestigingsnummer,flags=configuratie_BITS&255,window=Venster,
                        payload=len(pakket_gegevens)-VERSCHUIVING_WAARDE-((pakket_gegevens[VERSCHUIVING_WAARDE+12]>>4)*4))
        eigenWaarde.traceerlogboek.append(invoer_WAARDE_962f286b)
        if len(eigenWaarde.traceerlogboek)>2048: del eigenWaarde.traceerlogboek[:1024]

    def Serial_Line_Internet_Protocol_invoer(eigenWaarde, gegevens):
        for codepoint in gegevens:
            if codepoint == 192:
                if eigenWaarde.serieelDatagram and not eigenWaarde.informatie_nietig and not eigenWaarde.geëscapet:
                    # Learn the actual SLIP source after guest ipconfig changes.
                    # The bridge still only answers ARP for one current address.
                    if len(eigenWaarde.serieelDatagram)>=20 and eigenWaarde.serieelDatagram[0]>>4==4:
                        ADRES=bytes(eigenWaarde.serieelDatagram[12:16])
                        try:
                            qemu_network(eigenWaarde.ip_config, str(ipaddress.IPv4Address(ADRES)))
                            eigenWaarde.actueel_ADRES=ADRES
                        except ValueError:
                            pass
                    eigenWaarde.spoor_pakket('from_guest',eigenWaarde.serieelDatagram)
                    eigenWaarde.uitvoerbewerking_frame(gateway_hardware_ADRES + absoluut_adres + b'\x08\x00' + eigenWaarde.serieelDatagram)
                    eigenWaarde.framesVanGast += 1
                eigenWaarde.serieelDatagram.clear(); eigenWaarde.geëscapet = eigenWaarde.informatie_nietig = False
            elif codepoint == 219 and not eigenWaarde.geëscapet:
                eigenWaarde.geëscapet = True
            else:
                if eigenWaarde.geëscapet:
                    if codepoint not in (220, 221): eigenWaarde.informatie_nietig = True
                    codepoint = 192 if codepoint == 220 else 219
                    eigenWaarde.geëscapet = False
                if len(eigenWaarde.serieelDatagram) < 1600: eigenWaarde.serieelDatagram.append(codepoint)
                else: eigenWaarde.informatie_nietig = True

    def Ethernet_invoer(eigenWaarde, gegevens):
        eigenWaarde.Ethernet += gegevens
        while len(eigenWaarde.Ethernet) >= 4:
            item_AANTAL = struct.unpack_from('!I', eigenWaarde.Ethernet)[0]
            if item_AANTAL > 65536: raise ValueError('oversized QEMU Ethernet frame')
            if len(eigenWaarde.Ethernet) < item_AANTAL + 4: return
            uitvoerbewerking_frame = bytes(eigenWaarde.Ethernet[4:4+item_AANTAL]); del eigenWaarde.Ethernet[:4+item_AANTAL]
            if len(uitvoerbewerking_frame) < 14: continue
            if uitvoerbewerking_frame[12:14] == b'\x08\x06' and len(uitvoerbewerking_frame) >= 42:
                ADRES_resolutie_pakket = uitvoerbewerking_frame[14:42]
                if ADRES_resolutie_pakket[:8] == b'\x00\x01\x08\x00\x06\x04\x00\x01' and ADRES_resolutie_pakket[24:28] == eigenWaarde.actueel_ADRES:
                    reactie_1262b476 = ADRES_resolutie_pakket[:6] + b'\x00\x02' + absoluut_adres + eigenWaarde.actueel_ADRES + ADRES_resolutie_pakket[8:18]
                    eigenWaarde.uitvoerbewerking_frame(uitvoerbewerking_frame[6:12] + absoluut_adres + b'\x08\x06' + reactie_1262b476)
            elif uitvoerbewerking_frame[12:14] == b'\x08\x00':
                pakket_gegevens = uitvoerbewerking_frame[14:]
                eigenWaarde.spoor_pakket('to_guest',pakket_gegevens)
                eigenWaarde.informatie_In_behandeling[0] += b'\xc0' + pakket_gegevens.replace(b'\xdb', b'\xdb\xdd').replace(b'\xc0', b'\xdb\xdc') + b'\xc0'
                eigenWaarde.framesNaarGast += 1

    def cyclus_WAARDE(eigenWaarde):
        try:
            while not eigenWaarde.Onderbreken_gebeurtenis.is_set():
                lezers = [tekenreeks_gegevens for rangindex, tekenreeks_gegevens in enumerate(eigenWaarde.ontvangstpoorten) if eigenWaarde.cliënten[rangindex] is None]
                lezers += [tekenreeks_gegevens for tekenreeks_gegevens in eigenWaarde.cliënten if tekenreeks_gegevens is not None]
                schrijvers = [tekenreeks_gegevens for rangindex, tekenreeks_gegevens in enumerate(eigenWaarde.cliënten) if tekenreeks_gegevens is not None and eigenWaarde.informatie_In_behandeling[rangindex]]
                magLezen, schrijfbaar, _ = select.select(lezers, schrijvers, [], .05)
                for tekenreeks_gegevens in magLezen:
                    if tekenreeks_gegevens in eigenWaarde.ontvangstpoorten:
                        rangindex = eigenWaarde.ontvangstpoorten.index(tekenreeks_gegevens); eigenWaarde.cliënten[rangindex], _ = tekenreeks_gegevens.accept(); eigenWaarde.cliënten[rangindex].setblocking(False)
                    else:
                        rangindex = eigenWaarde.cliënten.index(tekenreeks_gegevens); gegevens = tekenreeks_gegevens.recv(16384)
                        if not gegevens: return
                        (eigenWaarde.Serial_Line_Internet_Protocol_invoer if rangindex == 0 else eigenWaarde.Ethernet_invoer)(gegevens)
                for tekenreeks_gegevens in schrijfbaar:
                    rangindex = eigenWaarde.cliënten.index(tekenreeks_gegevens)
                    try: item_AANTAL = tekenreeks_gegevens.send(eigenWaarde.informatie_In_behandeling[rangindex])
                    except BlockingIOError: continue
                    del eigenWaarde.informatie_In_behandeling[rangindex][:item_AANTAL]
                if any(len(SECONDE_WAARDE) > 1024 * 1024 for SECONDE_WAARDE in eigenWaarde.informatie_In_behandeling):
                    raise RuntimeError('SLIP bridge queue exhausted')
        except Exception as hulpvermelding:
            if not eigenWaarde.Onderbreken_gebeurtenis.is_set(): eigenWaarde.fout = str(hulpvermelding)

    def Sluiten(eigenWaarde):
        eigenWaarde.Onderbreken_gebeurtenis.set(); eigenWaarde.achtergrondwerker.join(timeout=2)
        for tekenreeks_gegevens in eigenWaarde.ontvangstpoorten + eigenWaarde.cliënten:
            if tekenreeks_gegevens is not None: tekenreeks_gegevens.close()

    def __enter__(eigenWaarde): return eigenWaarde
    def __exit__(eigenWaarde, *argument_MATRIX): eigenWaarde.Sluiten()
