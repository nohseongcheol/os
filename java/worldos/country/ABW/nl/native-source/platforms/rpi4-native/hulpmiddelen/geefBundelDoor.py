#!/usr/bin/env python3
"""PyPI HTTPS·압축을 맡는 localhost doorgiftewaarde. 게스트는 TCP로 받은 소스를 직접 installeren_WAARDE·실행한다."""
import argparse
import email.parser
import hashlib
import io
import json
from pathlib import Path, PurePosixPath
import re
import socketserver
import struct
import tarfile
import threading
import urllib.request
import zipfile

Taken_wortel = Path(__file__).resolve().parents[1]


def parseren_aanvraag(aanvraag):
    komtOvereenMetPatroon = re.fullmatch(r'([A-Za-z0-9][A-Za-z0-9._-]{0,63})(?:==([A-Za-z0-9][A-Za-z0-9._-]{0,23}))?', aanvraag)
    if not komtOvereenMetPatroon:
        raise ValueError('bundel Naam 또는 Naam==버전을 지정하십시오.')
    return re.sub(r'[-_.]+', '-', komtOvereenMetPatroon[1]).lower(), komtOvereenMetPatroon[2]


def valideren_pad(Naam, installatie_pad=True):
    pad = PurePosixPath(Naam)
    if pad.is_absolute() or any(deelwaarde in ('', '.', '..') or deelwaarde.startswith('.') for deelwaarde in Naam.split('/')):
        raise ValueError('허용하지 않는 bundel pad: ' + Naam)
    if '\\' in Naam or any(ord(teken_WAARDE) < 32 or ord(teken_WAARDE) == 127 for teken_WAARDE in Naam):
        raise ValueError('잘못된 bundel pad Tekens')
    if installatie_pad and (len(('/lib/' + Naam).encode()) > 63 or Naam in ('Nederlands.py', 'bundel.py')):
        raise ValueError('bundel pad limietwaarde 또는 standaardwaarde bibliotheek 충돌: ' + Naam)
    return Naam


def decomprimeren(Bestand_invoer_naam, gegevens, Naam, versie_WAARDE):
    bestandsvermeldingen = {}
    specificaties = []
    def toevoegen_invoer(pad, Inhoud_WAARDE):
        valideren_pad(pad)
        if pad in bestandsvermeldingen:
            raise ValueError('중복 bundel pad: ' + pad)
        if len(Inhoud_WAARDE) > 16384:
            raise ValueError('파일당 16 KiB limietwaarde 초과: ' + pad)
        Inhoud_WAARDE.decode('utf-8')
        bestandsvermeldingen[pad] = Inhoud_WAARDE
        if len(bestandsvermeldingen) > 16 or sum(map(len, bestandsvermeldingen.values())) > 65536:
            raise ValueError('꾸러미는 bron_structuur 16개·totaal_WAARDE 64 KiB 이하여야 합니다.')
    if Bestand_invoer_naam.endswith('.whl'):
        with zipfile.ZipFile(io.BytesIO(gegevens)) as bundel:
            vermeldingenlijst = bundel.infolist()
            if len(vermeldingenlijst) > 256 or sum(invoer_WAARDE_962f286b.file_size for invoer_WAARDE_962f286b in vermeldingenlijst) > 1048576:
                raise ValueError('Archief_WAARDE versie_Opslag Grootte limietwaarde 초과')
            taak_Lijst = [invoer_WAARDE_962f286b for invoer_WAARDE_962f286b in vermeldingenlijst if invoer_WAARDE_962f286b.filename.endswith('.dist-info/WHEEL')]
            if len(taak_Lijst) != 1:
                raise ValueError('wheel contractwaarde 명세가 필요합니다.')
            contractwaarde = email.parser.Parser().parsestr(bundel.read(taak_Lijst[0]).decode())
            if contractwaarde.get('Root-Is-Purelib', '').lower() != 'true' or not Bestand_invoer_naam.endswith('-none-any.whl'):
                raise ValueError('C extensie_WAARDE·플랫폼 전용 wheel은 지원하지 않습니다.')
            for invoer_WAARDE_962f286b in vermeldingenlijst:
                pad = invoer_WAARDE_962f286b.filename.rstrip('/')
                valideren_pad(pad, False)
                if (invoer_WAARDE_962f286b.external_attr >> 16) & 0o170000 == 0o120000:
                    raise ValueError('심볼릭 링크는 설치할 nummer 없습니다.')
                if invoer_WAARDE_962f286b.filename.endswith('/'):
                    continue
                if '.dist-info/' in pad:
                    if pad.endswith('/METADATA'):
                        specificaties.append(bundel.read(invoer_WAARDE_962f286b).decode())
                    continue
                if not pad.endswith('.py') or '.data/' in pad:
                    raise ValueError('현재는 .py 소스만 지원합니다: ' + pad)
                toevoegen_invoer(pad, bundel.read(invoer_WAARDE_962f286b))
    elif Bestand_invoer_naam.endswith('.tar.gz') and Naam.startswith('micropython-'):
        # 구형 micropython-lib의 upip 배포형: setup.py Uitvoeren_opdracht 없이 .py와 PKG-INFO만 읽는다.
        with tarfile.open(fileobj=io.BytesIO(gegevens), mode='r|gz') as bundel:
            wortellijst = set()
            invoer_AANTAL_8f7753a1 = 0
            totaal_formaat_wijzigen = 0
            for invoer_WAARDE_962f286b in bundel:
                invoer_AANTAL_8f7753a1 += 1
                totaal_formaat_wijzigen += invoer_WAARDE_962f286b.size
                if invoer_AANTAL_8f7753a1 > 256 or totaal_formaat_wijzigen > 1048576:
                    raise ValueError('Archief_WAARDE versie_Opslag Grootte limietwaarde 초과')
                valideren_pad(invoer_WAARDE_962f286b.name, False)
                onderdelen = invoer_WAARDE_962f286b.name.split('/')
                wortellijst.add(onderdelen[0])
                if invoer_WAARDE_962f286b.isdir():
                    continue
                if not invoer_WAARDE_962f286b.isfile() or len(onderdelen) < 2:
                    raise ValueError('잘못된 MicroPython bron_structuur 배포형')
                pad = '/'.join(onderdelen[1:])
                Inhoud_WAARDE = bundel.extractfile(invoer_WAARDE_962f286b).read()
                if pad.endswith('PKG-INFO'):
                    specificaties.append(Inhoud_WAARDE.decode())
                elif pad.endswith('.py') and pad not in ('setup.py',):
                    toevoegen_invoer(pad, Inhoud_WAARDE)
                elif '.egg-info/' not in pad and not pad.upper().startswith(('LICENSE', 'COPYING', 'README')):
                    raise ValueError('일반 sdist 빌드는 지원하지 않습니다: ' + pad)
            if len(wortellijst) != 1:
                raise ValueError('MicroPython 소스의 wortel_WAARDE 폴더가 하나여야 합니다.')
    else:
        raise ValueError('순수 Python wheel 또는 micropython-* bron_structuur 배포형이 필요합니다.')
    if not bestandsvermeldingen or len(specificaties) != 1:
        raise ValueError('소스와 distributie_WAARDE 메타데이터가 필요합니다.')
    specificatie = email.parser.Parser().parsestr(specificaties[0])
    if parseren_aanvraag(specificatie.get('Name', ''))[0] != Naam or specificatie.get('Version') != versie_WAARDE:
        raise ValueError('distributie_WAARDE 메타데이터의 Naam·버전 불일치')
    if specificatie.get_all('Requires-Dist') or specificatie.get_all('Requires'):
        raise ValueError('자동 afhankelijkheden 해결은 아직 지원하지 않습니다. afhankelijkheden 없는 호환 꾸러미를 사용하십시오.')
    return bestandsvermeldingen


def leesWebgegevens(ADRES, capaciteitslimiet):
    if not ADRES.startswith(('https://pypi.org/', 'https://files.pythonhosted.org/')):
        raise ValueError('PyPI HTTPS distributie_WAARDE 주소만 허용합니다.')
    with urllib.request.urlopen(ADRES, timeout=30) as reactie:
        if not reactie.geturl().startswith(('https://pypi.org/', 'https://files.pythonhosted.org/')):
            raise ValueError('예상하지 않은 distributie_WAARDE ADRES verplaatsen_WAARDE_83b651b8')
        gegevens = reactie.read(capaciteitslimiet + 1)
    if len(gegevens) > capaciteitslimiet:
        raise ValueError('distributie_WAARDE bestand Grootte limietwaarde 초과')
    return gegevens


def transfer_bundel(Naam, versie_WAARDE, bestandsvermeldingen, oorsprong_WAARDE):
    specificatie = {'name': Naam, 'version': versie_WAARDE, 'source': oorsprong_WAARDE, 'files': [
        {'path': pad, 'size': len(gegevens), 'sha256': hashlib.sha256(gegevens).hexdigest()}
        for pad, gegevens in sorted(bestandsvermeldingen.items())]}
    kop_WAARDE = json.dumps(specificatie, ensure_ascii=False).encode()
    if len(kop_WAARDE) > 8192:
        raise ValueError('bundel specificatie Grootte 초과')
    return b'JKP1' + struct.pack('>I', len(kop_WAARDE)) + kop_WAARDE + b''.join(bestandsvermeldingen[invoer_WAARDE_962f286b['path']] for invoer_WAARDE_962f286b in specificatie['files'])


class bundel_opslagplaats:
    def __init__(eigenWaarde, pad, informatie_Offline=False):
        eigenWaarde.pad = Path(pad)
        eigenWaarde.pad.mkdir(parents=True, exist_ok=True)
        eigenWaarde.informatie_Offline = informatie_Offline

    def Bereid_voor(eigenWaarde, aanvraag):
        Naam, versie_WAARDE = parseren_aanvraag(aanvraag)
        sleutelgegevens = Naam + ('==' + versie_WAARDE if versie_WAARDE else '')
        LOG_pad = eigenWaarde.pad / (sleutelgegevens + '.json')
        distributie_pad = eigenWaarde.pad / (sleutelgegevens + '.archive')
        if LOG_pad.is_file() and distributie_pad.is_file():
            LOG_RECORD = json.loads(LOG_pad.read_text())
            gegevens = distributie_pad.read_bytes()
            if hashlib.sha256(gegevens).hexdigest() != LOG_RECORD['sha256']:
                raise ValueError('저장된 distributie_WAARDE 파일의 SHA-256 불일치')
        else:
            if eigenWaarde.informatie_Offline:
                raise ValueError('informatie_Offline 저장소에 없는 bundel: ' + aanvraag)
            ADRES = 'https://pypi.org/pypi/' + Naam + ('/' + versie_WAARDE if versie_WAARDE else '') + '/json'
            msinfo32_exe = json.loads(leesWebgegevens(ADRES, 4194304).decode())
            if msinfo32_exe['info'].get('requires_dist'):
                raise ValueError('자동 afhankelijkheden 해결은 아직 지원하지 않습니다.')
            sollicitant = [invoer_WAARDE_962f286b for invoer_WAARDE_962f286b in msinfo32_exe['urls'] if not invoer_WAARDE_962f286b.get('yanked') and invoer_WAARDE_962f286b['filename'].endswith('-none-any.whl')]
            if not sollicitant and Naam.startswith('micropython-'):
                sollicitant = [invoer_WAARDE_962f286b for invoer_WAARDE_962f286b in msinfo32_exe['urls'] if not invoer_WAARDE_962f286b.get('yanked') and invoer_WAARDE_962f286b['filename'].endswith('.tar.gz')]
            if not sollicitant:
                raise ValueError('지원되는 순수 Python distributie_WAARDE 파일이 없습니다.')
            selectie_WAARDE = sollicitant[0]
            gegevens = leesWebgegevens(selectie_WAARDE['url'], 4194304)
            if hashlib.sha256(gegevens).hexdigest() != selectie_WAARDE['digests']['sha256']:
                raise ValueError('PyPI distributie_WAARDE bestand SHA-256 불일치')
            LOG_RECORD = {'name': Naam, 'version': msinfo32_exe['info']['version'], 'filename': selectie_WAARDE['filename'],
                    'url': selectie_WAARDE['url'], 'sha256': selectie_WAARDE['digests']['sha256']}
            # 검사가 끝나기 전에는 저장하지 않는다.
            decomprimeren(LOG_RECORD['filename'], gegevens, Naam, LOG_RECORD['version'])
            distributie_pad.write_bytes(gegevens)
            LOG_pad.write_text(json.dumps(LOG_RECORD, ensure_ascii=False, indent=2) + '\n')
        if LOG_RECORD['name'] != Naam or versie_WAARDE and LOG_RECORD['version'] != versie_WAARDE:
            raise ValueError('opslagplaats_wortel Naam·버전 불일치')
        bestandsvermeldingen = decomprimeren(LOG_RECORD['filename'], gegevens, Naam, LOG_RECORD['version'])
        return transfer_bundel(Naam, LOG_RECORD['version'], bestandsvermeldingen, LOG_RECORD['url'])


class bundel_aanvraag(socketserver.BaseRequestHandler):
    def handle(eigenWaarde):
        eigenWaarde.request.settimeout(10)
        try:
            aanvraag = bytearray()
            while b'\n' not in aanvraag and len(aanvraag) < 100:
                fragmentwaarde = eigenWaarde.request.recv(100 - len(aanvraag))
                if not fragmentwaarde:
                    return
                aanvraag.extend(fragmentwaarde)
            if not aanvraag.endswith(b'\n') or aanvraag.count(b'\n') != 1:
                raise ValueError('잘못된 bundel aanvraag')
            reactie = eigenWaarde.server.opslagplaats_wortel.Bereid_voor(aanvraag[:-1].decode('ascii'))
        except Exception as fout:
            kop_WAARDE = json.dumps({'error': str(fout)[:500]}, ensure_ascii=False).encode()
            reactie = b'JKP1' + struct.pack('>I', len(kop_WAARDE)) + kop_WAARDE
        try:
            eigenWaarde.request.sendall(reactie)
        except OSError:
            pass


class geefBundelDoor:
    def __init__(eigenWaarde, poortnummer=8027, pad=None, informatie_Offline=False):
        eigenWaarde.server_WAARDE = socketserver.TCPServer(('127.0.0.1', poortnummer), bundel_aanvraag, bind_and_activate=False)
        eigenWaarde.server_WAARDE.allow_reuse_address = True
        eigenWaarde.server_WAARDE.server_bind()
        eigenWaarde.server_WAARDE.server_activate()
        eigenWaarde.server_WAARDE.opslagplaats_wortel = bundel_opslagplaats(pad or Taken_wortel/'build/pip-cache', informatie_Offline)
        eigenWaarde.poortnummer = eigenWaarde.server_WAARDE.server_address[1]
        eigenWaarde.thread_WAARDE = threading.Thread(target=eigenWaarde.server_WAARDE.serve_forever, kwargs={'poll_interval': .1}, daemon=True)

    def __enter__(eigenWaarde):
        eigenWaarde.thread_WAARDE.start()
        return eigenWaarde

    def __exit__(eigenWaarde, *argumenten):
        eigenWaarde.server_WAARDE.shutdown()
        eigenWaarde.server_WAARDE.server_close()
        eigenWaarde.thread_WAARDE.join(timeout=2)


def starten():
    parser_48ee4b1b = argparse.ArgumentParser(description=__doc__)
    parser_48ee4b1b.add_argument('--port', type=int, default=8027)
    parser_48ee4b1b.add_argument('--cache', type=Path, default=Taken_wortel/'build/pip-cache')
    parser_48ee4b1b.add_argument('--offline', action='store_true')
    parser_48ee4b1b.add_argument('--fetch', help='Uitvoeren_opdracht 없이 호환 distributie_WAARDE 파일을 내려받아 Controles·Store_WAARDE')
    argumenten = parser_48ee4b1b.parse_args()
    if argumenten.fetch:
        gegevens = bundel_opslagplaats(argumenten.cache, argumenten.offline).Bereid_voor(argumenten.fetch)
        print('bundel Bereid_voor isVoltooid:', argumenten.fetch, len(gegevens), 'byte_WAARDE')
        return
    with geefBundelDoor(argumenten.port, argumenten.cache, argumenten.offline) as doorgiftewaarde:
        print('bundel doorgiftewaarde: 127.0.0.1:' + str(doorgiftewaarde.poortnummer), flush=True)
        try:
            doorgiftewaarde.thread_WAARDE.join()
        except KeyboardInterrupt:
            pass


if __name__ == '__main__':
    starten()
