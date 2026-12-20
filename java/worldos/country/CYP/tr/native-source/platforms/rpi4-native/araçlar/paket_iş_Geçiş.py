#!/usr/bin/env python3
"""PyPI HTTPS·압축을 맡는 localhost Geçiş_değer. 게스트는 TCP로 받은 소스를 직접 yükle_değer·실행한다."""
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

işlem_kök = Path(__file__).resolve().parents[1]


def ayrıştırmak_istek(istek):
    eşleştiMi = re.fullmatch(r'([A-Za-z0-9][A-Za-z0-9._-]{0,63})(?:==([A-Za-z0-9][A-Za-z0-9._-]{0,23}))?', istek)
    if not eşleştiMi:
        raise ValueError('paket_iş İsim 또는 İsim==버전을 지정하십시오.')
    return re.sub(r'[-_.]+', '-', eşleştiMi[1]).lower(), eşleştiMi[2]


def doğrulamak_yol(İsim, yükleme_yol=True):
    yol = PurePosixPath(İsim)
    if yol.is_absolute() or any(altParçaDeğeri in ('', '.', '..') or altParçaDeğeri.startswith('.') for altParçaDeğeri in İsim.split('/')):
        raise ValueError('허용하지 않는 paket_iş yol: ' + İsim)
    if '\\' in İsim or any(ord(karakter_değer) < 32 or ord(karakter_değer) == 127 for karakter_değer in İsim):
        raise ValueError('잘못된 paket_iş yol Karakterler')
    if yükleme_yol and (len(('/lib/' + İsim).encode()) > 63 or İsim in ('Türkçe.py', 'paket_iş.py')):
        raise ValueError('paket_iş yol sınırDeğeri 또는 varsayılan_değer kitaplık 충돌: ' + İsim)
    return İsim


def sıkıştırılmışı_açmak(Dosya_girdi_ad, veri, İsim, sürüm_değer):
    dosyaGirdileri = {}
    belirtimler = []
    def Ekleme_girdi(yol, içerik_değer):
        doğrulamak_yol(yol)
        if yol in dosyaGirdileri:
            raise ValueError('중복 paket_iş yol: ' + yol)
        if len(içerik_değer) > 16384:
            raise ValueError('파일당 16 KiB sınırDeğeri 초과: ' + yol)
        içerik_değer.decode('utf-8')
        dosyaGirdileri[yol] = içerik_değer
        if len(dosyaGirdileri) > 16 or sum(map(len, dosyaGirdileri.values())) > 65536:
            raise ValueError('꾸러미는 kaynak_ağaç 16개·toplam_değer 64 KiB 이하여야 합니다.')
    if Dosya_girdi_ad.endswith('.whl'):
        with zipfile.ZipFile(io.BytesIO(veri)) as paket_iş:
            girdiListesi = paket_iş.infolist()
            if len(girdiListesi) > 256 or sum(girdi_değer.file_size for girdi_değer in girdiListesi) > 1048576:
                raise ValueError('Arşiv_değer sürüm_Depolama Boyut sınırDeğeri 초과')
            iş_Liste = [girdi_değer for girdi_değer in girdiListesi if girdi_değer.filename.endswith('.dist-info/WHEEL')]
            if len(iş_Liste) != 1:
                raise ValueError('wheel sözleşme_değeri 명세가 필요합니다.')
            sözleşme_değeri = email.parser.Parser().parsestr(paket_iş.read(iş_Liste[0]).decode())
            if sözleşme_değeri.get('Root-Is-Purelib', '').lower() != 'true' or not Dosya_girdi_ad.endswith('-none-any.whl'):
                raise ValueError('C uzantı_değer·플랫폼 전용 wheel은 지원하지 않습니다.')
            for girdi_değer in girdiListesi:
                yol = girdi_değer.filename.rstrip('/')
                doğrulamak_yol(yol, False)
                if (girdi_değer.external_attr >> 16) & 0o170000 == 0o120000:
                    raise ValueError('심볼릭 링크는 설치할 sayı 없습니다.')
                if girdi_değer.filename.endswith('/'):
                    continue
                if '.dist-info/' in yol:
                    if yol.endswith('/METADATA'):
                        belirtimler.append(paket_iş.read(girdi_değer).decode())
                    continue
                if not yol.endswith('.py') or '.data/' in yol:
                    raise ValueError('현재는 .py 소스만 지원합니다: ' + yol)
                Ekleme_girdi(yol, paket_iş.read(girdi_değer))
    elif Dosya_girdi_ad.endswith('.tar.gz') and İsim.startswith('micropython-'):
        # 구형 micropython-lib의 upip 배포형: setup.py yürütmek_komut 없이 .py와 PKG-INFO만 읽는다.
        with tarfile.open(fileobj=io.BytesIO(veri), mode='r|gz') as paket_iş:
            kökListesi = set()
            girdi_BAĞ_DEĞ_SAY = 0
            toplam_boyutlandırmak = 0
            for girdi_değer in paket_iş:
                girdi_BAĞ_DEĞ_SAY += 1
                toplam_boyutlandırmak += girdi_değer.size
                if girdi_BAĞ_DEĞ_SAY > 256 or toplam_boyutlandırmak > 1048576:
                    raise ValueError('Arşiv_değer sürüm_Depolama Boyut sınırDeğeri 초과')
                doğrulamak_yol(girdi_değer.name, False)
                parçalar = girdi_değer.name.split('/')
                kökListesi.add(parçalar[0])
                if girdi_değer.isdir():
                    continue
                if not girdi_değer.isfile() or len(parçalar) < 2:
                    raise ValueError('잘못된 MicroPython kaynak_ağaç 배포형')
                yol = '/'.join(parçalar[1:])
                içerik_değer = paket_iş.extractfile(girdi_değer).read()
                if yol.endswith('PKG-INFO'):
                    belirtimler.append(içerik_değer.decode())
                elif yol.endswith('.py') and yol not in ('setup.py',):
                    Ekleme_girdi(yol, içerik_değer)
                elif '.egg-info/' not in yol and not yol.upper().startswith(('LICENSE', 'COPYING', 'README')):
                    raise ValueError('일반 sdist 빌드는 지원하지 않습니다: ' + yol)
            if len(kökListesi) != 1:
                raise ValueError('MicroPython 소스의 kök_değer 폴더가 하나여야 합니다.')
    else:
        raise ValueError('순수 Python wheel 또는 micropython-* kaynak_ağaç 배포형이 필요합니다.')
    if not dosyaGirdileri or len(belirtimler) != 1:
        raise ValueError('소스와 dağıtım_değer 메타데이터가 필요합니다.')
    belirtim = email.parser.Parser().parsestr(belirtimler[0])
    if ayrıştırmak_istek(belirtim.get('Name', ''))[0] != İsim or belirtim.get('Version') != sürüm_değer:
        raise ValueError('dağıtım_değer 메타데이터의 İsim·버전 불일치')
    if belirtim.get_all('Requires-Dist') or belirtim.get_all('Requires'):
        raise ValueError('자동 bağımlılıklar 해결은 아직 지원하지 않습니다. bağımlılıklar 없는 호환 꾸러미를 사용하십시오.')
    return dosyaGirdileri


def webVerisiniOku(ADRES, kapasiteSınırı):
    if not ADRES.startswith(('https://pypi.org/', 'https://files.pythonhosted.org/')):
        raise ValueError('PyPI HTTPS dağıtım_değer 주소만 허용합니다.')
    with urllib.request.urlopen(ADRES, timeout=30) as yanıt:
        if not yanıt.geturl().startswith(('https://pypi.org/', 'https://files.pythonhosted.org/')):
            raise ValueError('예상하지 않은 dağıtım_değer ADRES taşımak_değer_83b651b8')
        veri = yanıt.read(kapasiteSınırı + 1)
    if len(veri) > kapasiteSınırı:
        raise ValueError('dağıtım_değer dosya Boyut sınırDeğeri 초과')
    return veri


def devir_paket_iş(İsim, sürüm_değer, dosyaGirdileri, origin_değer):
    belirtim = {'name': İsim, 'version': sürüm_değer, 'source': origin_değer, 'files': [
        {'path': yol, 'size': len(veri), 'sha256': hashlib.sha256(veri).hexdigest()}
        for yol, veri in sorted(dosyaGirdileri.items())]}
    başDeğeri = json.dumps(belirtim, ensure_ascii=False).encode()
    if len(başDeğeri) > 8192:
        raise ValueError('paket_iş belirtim Boyut 초과')
    return b'JKP1' + struct.pack('>I', len(başDeğeri)) + başDeğeri + b''.join(dosyaGirdileri[girdi_değer['path']] for girdi_değer in belirtim['files'])


class paket_iş_depo:
    def __init__(özDeğer, yol, bilgi_teknolojisi_Çevrimdışı=False):
        özDeğer.yol = Path(yol)
        özDeğer.yol.mkdir(parents=True, exist_ok=True)
        özDeğer.bilgi_teknolojisi_Çevrimdışı = bilgi_teknolojisi_Çevrimdışı

    def Hazırlan(özDeğer, istek):
        İsim, sürüm_değer = ayrıştırmak_istek(istek)
        tuş_malzeme = İsim + ('==' + sürüm_değer if sürüm_değer else '')
        LOG_yol = özDeğer.yol / (tuş_malzeme + '.json')
        dağıtım_yol = özDeğer.yol / (tuş_malzeme + '.archive')
        if LOG_yol.is_file() and dağıtım_yol.is_file():
            LOG_KAYIT = json.loads(LOG_yol.read_text())
            veri = dağıtım_yol.read_bytes()
            if hashlib.sha256(veri).hexdigest() != LOG_KAYIT['sha256']:
                raise ValueError('저장된 dağıtım_değer 파일의 SHA-256 불일치')
        else:
            if özDeğer.bilgi_teknolojisi_Çevrimdışı:
                raise ValueError('bilgi_teknolojisi_Çevrimdışı 저장소에 없는 paket_iş: ' + istek)
            ADRES = 'https://pypi.org/pypi/' + İsim + ('/' + sürüm_değer if sürüm_değer else '') + '/json'
            msinfo32_exe = json.loads(webVerisiniOku(ADRES, 4194304).decode())
            if msinfo32_exe['info'].get('requires_dist'):
                raise ValueError('자동 bağımlılıklar 해결은 아직 지원하지 않습니다.')
            aday = [girdi_değer for girdi_değer in msinfo32_exe['urls'] if not girdi_değer.get('yanked') and girdi_değer['filename'].endswith('-none-any.whl')]
            if not aday and İsim.startswith('micropython-'):
                aday = [girdi_değer for girdi_değer in msinfo32_exe['urls'] if not girdi_değer.get('yanked') and girdi_değer['filename'].endswith('.tar.gz')]
            if not aday:
                raise ValueError('지원되는 순수 Python dağıtım_değer 파일이 없습니다.')
            seçim_değer = aday[0]
            veri = webVerisiniOku(seçim_değer['url'], 4194304)
            if hashlib.sha256(veri).hexdigest() != seçim_değer['digests']['sha256']:
                raise ValueError('PyPI dağıtım_değer dosya SHA-256 불일치')
            LOG_KAYIT = {'name': İsim, 'version': msinfo32_exe['info']['version'], 'filename': seçim_değer['filename'],
                    'url': seçim_değer['url'], 'sha256': seçim_değer['digests']['sha256']}
            # 검사가 끝나기 전에는 저장하지 않는다.
            sıkıştırılmışı_açmak(LOG_KAYIT['filename'], veri, İsim, LOG_KAYIT['version'])
            dağıtım_yol.write_bytes(veri)
            LOG_yol.write_text(json.dumps(LOG_KAYIT, ensure_ascii=False, indent=2) + '\n')
        if LOG_KAYIT['name'] != İsim or sürüm_değer and LOG_KAYIT['version'] != sürüm_değer:
            raise ValueError('depo_kök İsim·버전 불일치')
        dosyaGirdileri = sıkıştırılmışı_açmak(LOG_KAYIT['filename'], veri, İsim, LOG_KAYIT['version'])
        return devir_paket_iş(İsim, LOG_KAYIT['version'], dosyaGirdileri, LOG_KAYIT['url'])


class paket_iş_istek(socketserver.BaseRequestHandler):
    def handle(özDeğer):
        özDeğer.request.settimeout(10)
        try:
            istek = bytearray()
            while b'\n' not in istek and len(istek) < 100:
                parça_değer = özDeğer.request.recv(100 - len(istek))
                if not parça_değer:
                    return
                istek.extend(parça_değer)
            if not istek.endswith(b'\n') or istek.count(b'\n') != 1:
                raise ValueError('잘못된 paket_iş istek')
            yanıt = özDeğer.server.depo_kök.Hazırlan(istek[:-1].decode('ascii'))
        except Exception as hata:
            başDeğeri = json.dumps({'error': str(hata)[:500]}, ensure_ascii=False).encode()
            yanıt = b'JKP1' + struct.pack('>I', len(başDeğeri)) + başDeğeri
        try:
            özDeğer.request.sendall(yanıt)
        except OSError:
            pass


class paket_iş_Geçiş:
    def __init__(özDeğer, bağlantı_noktası_numarası=8027, yol=None, bilgi_teknolojisi_Çevrimdışı=False):
        özDeğer.sunucu_değer = socketserver.TCPServer(('127.0.0.1', bağlantı_noktası_numarası), paket_iş_istek, bind_and_activate=False)
        özDeğer.sunucu_değer.allow_reuse_address = True
        özDeğer.sunucu_değer.server_bind()
        özDeğer.sunucu_değer.server_activate()
        özDeğer.sunucu_değer.depo_kök = paket_iş_depo(yol or işlem_kök/'build/pip-cache', bilgi_teknolojisi_Çevrimdışı)
        özDeğer.bağlantı_noktası_numarası = özDeğer.sunucu_değer.server_address[1]
        özDeğer.yazışma_değer = threading.Thread(target=özDeğer.sunucu_değer.serve_forever, kwargs={'poll_interval': .1}, daemon=True)

    def __enter__(özDeğer):
        özDeğer.yazışma_değer.start()
        return özDeğer

    def __exit__(özDeğer, *bağımsız_değişkenler):
        özDeğer.sunucu_değer.shutdown()
        özDeğer.sunucu_değer.server_close()
        özDeğer.yazışma_değer.join(timeout=2)


def çalıştır():
    ayrıştırıcı_48ee4b1b = argparse.ArgumentParser(description=__doc__)
    ayrıştırıcı_48ee4b1b.add_argument('--port', type=int, default=8027)
    ayrıştırıcı_48ee4b1b.add_argument('--cache', type=Path, default=işlem_kök/'build/pip-cache')
    ayrıştırıcı_48ee4b1b.add_argument('--offline', action='store_true')
    ayrıştırıcı_48ee4b1b.add_argument('--fetch', help='yürütmek_komut 없이 호환 dağıtım_değer 파일을 내려받아 Denetimler·depo_değer')
    bağımsız_değişkenler = ayrıştırıcı_48ee4b1b.parse_args()
    if bağımsız_değişkenler.fetch:
        veri = paket_iş_depo(bağımsız_değişkenler.cache, bağımsız_değişkenler.offline).Hazırlan(bağımsız_değişkenler.fetch)
        print('paket_iş Hazırlan tamamMı:', bağımsız_değişkenler.fetch, len(veri), 'bayt_değer')
        return
    with paket_iş_Geçiş(bağımsız_değişkenler.port, bağımsız_değişkenler.cache, bağımsız_değişkenler.offline) as Geçiş_değer:
        print('paket_iş Geçiş_değer: 127.0.0.1:' + str(Geçiş_değer.bağlantı_noktası_numarası), flush=True)
        try:
            Geçiş_değer.yazışma_değer.join()
        except KeyboardInterrupt:
            pass


if __name__ == '__main__':
    çalıştır()
