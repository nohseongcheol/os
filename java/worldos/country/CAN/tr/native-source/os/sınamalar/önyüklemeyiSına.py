#!/usr/bin/env python3
"""독립 QEMU를 디스크 없이 실행해 ELF/GRUB ISO 및 seriDeğer/PS2 입력을 검증한다."""
import json
from pathlib import Path
import select
import socket
import subprocess
import tempfile
import time

konum = Path(__file__).resolve().parents[1]


def beklemeyeGeç(Denetimler, Açıklama, sınırDeğeri=15):
    sonlanış = time.monotonic() + sınırDeğeri
    while time.monotonic() < sonlanış:
        sonuç = Denetimler()
        if sonuç:
            return sonuç
        time.sleep(0.05)
    raise AssertionError('zaman_değeri 초과: ' + Açıklama)


def sınamalar(Tip_değer):
    with tempfile.TemporaryDirectory(prefix='jkoros-boot-test-') as geçiciDeğer:
        geçiciDeğer = Path(geçiciDeğer)
        seriYol = geçiciDeğer / 'serial.sock'
        izlemek_yol = geçiciDeğer / 'monitor.sock'
        komut = ['qemu-system-i386', '-m', '64M', '-display', 'none', '-no-reboot',
                '-serial', 'unix:' + str(seriYol) + ',server,nowait',
                '-monitor', 'unix:' + str(izlemek_yol) + ',server,nowait']
        komut += ['-kernel', str(konum / 'build/kernel.elf')] if Tip_değer == 'elf' else [
            '-cdrom', str(konum / 'build/kernel.iso'), '-boot', 'd']
        # seriDeğer 클라이언트가 연결되기 전에 출력이 유실되지 않도록 CPU를 일시 정지한다.
        komut += ['-S']
        işlem_değer = subprocess.Popen(komut, stdout=subprocess.PIPE, stderr=subprocess.PIPE)
        seriDeğer = socket.socket(socket.AF_UNIX)
        izlemek_değer = socket.socket(socket.AF_UNIX)
        LOG_KAYIT = bytearray()
        try:
            def Hazırlan_yuva():
                if işlem_değer.poll() is not None:
                    raise AssertionError(işlem_değer.stderr.read().decode('utf-8', 'replace'))
                return seriYol.exists() and izlemek_yol.exists()
            beklemeyeGeç(Hazırlan_yuva, 'QEMU yuva_değer')
            seriDeğer.connect(str(seriYol))
            izlemek_değer.connect(str(izlemek_yol))
            seriDeğer.setblocking(False)
            izlemek_değer.sendall(b'cont\n')

            def bildirimler(dize_değer, çalıştır=0):
                Okuma, _, _ = select.select([seriDeğer], [], [], 0.1)
                if Okuma:
                    veri = seriDeğer.recv(65536)
                    if not veri:
                        raise AssertionError('seriDeğer Bağlan Çıkış_program')
                    LOG_KAYIT.extend(veri)
                if işlem_değer.poll() is not None:
                    raise AssertionError('QEMU 비정상 Çıkış_program: ' + str(işlem_değer.returncode))
                return dize_değer.encode('utf-8') in LOG_KAYIT[çalıştır:]

            def komutlarıSına(artış_değer, beklenti):
                çalıştır = len(LOG_KAYIT)
                seriDeğer.sendall(artış_değer.encode('ascii'))
                beklemeyeGeç(lambda: bildirimler(beklenti, çalıştır), beklenti)
                beklemeyeGeç(lambda: bildirimler('jkoros> ', çalıştır), 'komut sonrakiDurum 프롬프트')

            beklemeyeGeç(lambda: bildirimler('READY'), Tip_değer + ' makine_başlatma')
            assert b'JAVA SELFTEST PASS' in LOG_KAYIT
            assert 'Java 기계어 çekirdek_değer çalıştır'.encode() in LOG_KAYIT
            komutlarıSına('info\r\n', 'embedded subset JVM / polling kernel')
            komutlarıSına('help\n', 'free N | echo TEXT')
            komutlarıSına('mem\n', ' / 8 (각 4096바이트)')
            komutlarıSına('echo natix\bve\n', 'native\r\n')
            for Dizin in range(8):
                komutlarıSına('alloc\n', 'bölüm_değer_366e0bfa Dizin: ' + str(Dizin))
            komutlarıSına('alloc\n', 'bölüm_değer_366e0bfa Dizin: -1')
            komutlarıSına('free 3\n', '반환됨')
            komutlarıSına('free 3\n', '할당되지 않은 bölüm_değer_366e0bfa')
            komutlarıSına('free 99\n', '사용법: free 0..7')
            komutlarıSına('alloc\n', 'bölüm_değer_366e0bfa Dizin: 3')
            komutlarıSına('free 0\n', '반환됨')
            komutlarıSına('test\n', 'JAVA SELFTEST PASS')
            komutlarıSına('unknown\n', '알 sayı 없는 명령입니다')
            komutlarıSına('clear\n', 'jkoros> ')

            # GUI 자판과 동일한 PS/2 장치를 통해 명령을 주입한다.
            çalıştır = len(LOG_KAYIT)
            for tuş_değer in ('i', 'n', 'f', 'o', 'ret'):
                izlemek_değer.sendall(('sendkey ' + tuş_değer + ' 30\n').encode())
                time.sleep(0.09)
            beklemeyeGeç(lambda: bildirimler('embedded subset JVM / polling kernel', çalıştır), 'PS/2 info artış_değer')
            komutlarıSına('echo ' + 'a' * 150 + '\n', 'a' * 123)
            seriDeğer.sendall(b'halt\n')
            beklemeyeGeç(lambda: bildirimler('HALTED'), 'yürütmeyiDurdur komut')
            assert b'PANIC' not in LOG_KAYIT and b'SELFTEST FAIL' not in LOG_KAYIT
            print('PASS: {} makine_başlatma, Java Öz sınamalar, seriDeğer komut, PS/2 artış_değer, ayırmak_Depolama/İade_KR, yürütmeyiDurdur'.format(Tip_değer))
            return LOG_KAYIT.decode('utf-8', 'replace')
        finally:
            seriDeğer.close()
            izlemek_değer.close()
            işlem_değer.terminate()
            try:
                işlem_değer.wait(timeout=3)
            except subprocess.TimeoutExpired:
                işlem_değer.kill()
                işlem_değer.wait()


if __name__ == '__main__':
    sonuç = {Tip_değer: sınamalar(Tip_değer) for Tip_değer in ('elf', 'iso')}
    (konum / 'build/önyüklemeyiSına.json').write_text(json.dumps(sonuç, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')
