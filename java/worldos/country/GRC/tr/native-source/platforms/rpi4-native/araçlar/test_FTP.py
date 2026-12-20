#!/usr/bin/env python3
"""Real host TCP client -> SLIP -> bare-metal lwIP -> FTP -> Java VFS."""
import ftplib
import hashlib
import io
import json
import selectors
import socket
import subprocess
import time
import zipfile
from köprü_3de4fe3a import köprü_3de4fe3a
from yürütmek_komut import işlem_kök, komut
from yankı_düzen import yankı_düzen
from elfiSına import linuxÖrneği


def çalıştır():
    KR_veri = işlem_kök / 'build/verification/ftp'; KR_veri.mkdir(parents=True, exist_ok=True)
    doğrulama_Rapor = {'passed': False, 'linux_loaded': False, 'checks': [],
              'kernel_sha256': hashlib.sha256((işlem_kök / 'build/kernel8.img').read_bytes()).hexdigest()}
    döküm = bytearray()
    javaKaynağı = KR_veri / 'test_paket_iş.java'
    javaKaynağı.write_text('public class test_paket_iş { public static void main(String[] bağımsız_değişkenler) throws Exception { Türkçe.Öz.metinÇıktısı.yazma_hat("JAR yürütmek_komut: " + bağımsız_değişkenler[0]); Türkçe.Öz.dosya.Yazma("jar.txt", "Öz çekirdek_değer dosya"); Türkçe.Öz.metinÇıktısı.yazma_hat(Türkçe.Öz.dosya.Okuma("jar.txt")); } }', encoding='utf-8')
    subprocess.check_call(['javac', '--release', '8', '-encoding', 'UTF-8', '-cp', str(işlem_kök/'build/java-library/classes'), '-d', str(KR_veri), str(javaKaynağı)])
    Arşiv = io.BytesIO()
    with zipfile.ZipFile(Arşiv, 'w', zipfile.ZIP_DEFLATED) as javaPaketi:
        javaPaketi.writestr('META-INF/MANIFEST.MF', 'Manifest-Version: 1.0\r\nMain-Class: test_paket_iş\r\n\r\n')
        javaPaketi.write(str(KR_veri/'test_paket_iş.class'), 'test_paket_iş.class')
    with socket.socket() as geçici:
        geçici.bind(('127.0.0.1', 0)); bağlantı_noktası_numarası = geçici.getsockname()[1]
    with socket.socket() as geçici:
        geçici.bind(('127.0.0.1', 0)); sunucu_akış_taşımak = geçici.getsockname()[1]
    with socket.socket(socket.AF_INET, socket.SOCK_DGRAM) as geçici:
        geçici.bind(('127.0.0.1', 0)); sunucu_veri_birimi_taşımak = geçici.getsockname()[1]
    with köprü_3de4fe3a(bağlantı_noktası_numarası, ['tcp:{}:9300'.format(sunucu_akış_taşımak), 'udp:{}:9301'.format(sunucu_veri_birimi_taşımak)], çekmek=True) as köprü:
        Süreç = subprocess.Popen(komut() + ['-display', 'none', '-monitor', 'none', '-serial', 'stdio'] + köprü.iletilenArgüman(),
                                stdin=subprocess.PIPE, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, bufsize=0)
        seçici = selectors.DefaultSelector(); seçici.register(Süreç.stdout, selectors.EVENT_READ)
        def almak_belge(işaret=b'jkoros-native> ', yürütme_ZAMANAŞIMI=60):
            veri = bytearray(); Bitiş_Ofset = time.monotonic() + yürütme_ZAMANAŞIMI
            while işaret not in veri:
                if time.monotonic() > Bitiş_Ofset or Süreç.poll() is not None:
                    raise AssertionError('UART timeout/exit: ' + veri.decode('utf-8', 'replace'))
                for basılanDeğer, _ in seçici.select(.1):
                    parça_değer = basılanDeğer.fileobj.read(4096)
                    if parça_değer: veri.extend(parça_değer); döküm.extend(parça_değer)
                if b'PANIC:' in veri or b'FAIL ' in veri: raise AssertionError(veri)
            return veri.decode('utf-8', 'replace').replace('\r\n', '\n')
        def kabuk(girdi_satırı):
            Süreç.stdin.write(girdi_satırı.encode() + b'\n'); Süreç.stdin.flush(); return almak_belge()
        try:
            almak_belge(); assert 'FTP listening' in kabuk('ftpd start')
            dosya_aktarımı_cxn = ftplib.FTP(); dosya_aktarımı_cxn.encoding = 'utf-8'; dosya_aktarımı_cxn.connect('127.0.0.1', bağlantı_noktası_numarası, timeout=20); dosya_aktarımı_cxn.login()
            yük_veri = bytes(range(256)) * 32
            dosya_aktarımı_cxn.storbinary('STOR binary.dat', io.BytesIO(yük_veri))
            sonuç = bytearray(); dosya_aktarımı_cxn.retrbinary('RETR binary.dat', sonuç.extend)
            assert sonuç == yük_veri; assert dosya_aktarımı_cxn.size('binary.dat') == len(yük_veri)
            doğrulama_Rapor['checks'].append('real TCP PASV binary STOR/RETR and SIZE, 8192 bytes including SLIP escapes')
            dosya_aktarımı_cxn.storbinary('STOR 한글.txt', io.BytesIO('안녕하세요 😀\n'.encode()))
            assert '안녕하세요 😀' in kabuk('cat 한글.txt')
            assert '한글.txt' in dosya_aktarımı_cxn.nlst()
            assert dict(dosya_aktarımı_cxn.mlsd())['한글.txt']['size'] == str(len('안녕하세요 😀\n'.encode()))
            doğrulama_Rapor['checks'].append('UTF-8 filename and content visible in guest shell')
            try: dosya_aktarımı_cxn.storbinary('STOR binary.dat', io.BytesIO(b'x' * 16385))
            except ftplib.error_perm as yardımcıGirdi: assert str(yardımcıGirdi).startswith('552'), str(yardımcıGirdi)
            else: raise AssertionError('oversized upload accepted')
            sonuç = bytearray(); dosya_aktarımı_cxn.retrbinary('RETR binary.dat', sonuç.extend); assert sonuç == yük_veri
            doğrulama_Rapor['checks'].append('oversized replacement rejected; previous file preserved')
            with dosya_aktarımı_cxn.transfercmd('STOR pending.txt') as yükle_Dosyalar:
                # A control command must not change the active upload's destination.
                assert dosya_aktarımı_cxn.size('binary.dat') == len(yük_veri)
                yükle_Dosyalar.sendall(b'UPLOAD TARGET PRESERVED')
            assert dosya_aktarımı_cxn.voidresp().startswith('226')
            sonuç = bytearray(); dosya_aktarımı_cxn.retrbinary('RETR pending.txt', sonuç.extend)
            assert sonuç == b'UPLOAD TARGET PRESERVED'
            sonuç = bytearray(); dosya_aktarımı_cxn.retrbinary('RETR binary.dat', sonuç.extend)
            assert sonuç == yük_veri
            dosya_aktarımı_cxn.delete('pending.txt')
            doğrulama_Rapor['checks'].append('interleaved SIZE cannot change the active STOR destination')
            dosya_aktarımı_cxn.storbinary('STOR Selamlama.jar', io.BytesIO(Arşiv.getvalue()))
            metin = kabuk('java -jar Selamlama.jar 누리')
            assert 'JAR yürütmek_komut: 누리' in metin and 'Öz çekirdek_değer dosya' in metin and 'exit 0' in metin, metin
            metin = kabuk('./Selamlama.jar 세상')
            assert 'JAR yürütmek_komut: 세상' in metin and 'exit 0' in metin, metin
            doğrulama_Rapor['checks'].append('DEFLATE JAR upload, Main-Class, Korean API/file I/O, arguments, java -jar and direct shell execution')
            özgünVeri = '#include <Dosya_ABI.h>\nstruct veri { int sayı; double 비율; };\nint SUM_değer(int n) { return n ? n + SUM_değer(n-1) : 0; }\nint main(void) { struct veri değer = {SUM_değer(10), 1.25}; if (değer.sayı != 55 || değer.비율 * 2 != 2.5) return 3; const char Selamlama[] = "CC NATIVE PASS\\n"; int Belgeler = açık_Dosya("cc.txt", R_W | YoksaOluştur | kesmek_içindekiler, 0600); if (Belgeler < 0) return 1; yazma_Dosya_veri(Belgeler, Selamlama, sizeof(Selamlama)-1); Kapat_Dosya(Belgeler); yazma_Dosya_veri(1, Selamlama, sizeof(Selamlama)-1); return 0; }\n'
            dosya_aktarımı_cxn.storbinary('STOR hangılMetni.c', io.BytesIO(özgünVeri.encode()))
            metin = kabuk('cc hangılMetni.c -o hangılMetni.elf'); assert 'Compiled native ARM64 ELF:' in metin and 'exit 0' in metin, metin
            metin = kabuk('run hangılMetni.elf'); assert 'CC NATIVE PASS' in metin and 'exit 0' in metin, metin
            assert 'CC NATIVE PASS' in kabuk('cat cc.txt')
            çalıştırılabilir = bytearray(); dosya_aktarımı_cxn.retrbinary('RETR hangılMetni.elf', çalıştırılabilir.extend)
            assert çalıştırılabilir[:4] == b'\x7fELF' and çalıştırılabilir[18:20] == b'\xb7\x00'
            dosya_aktarımı_cxn.storbinary('STOR örnek_değer.elf', io.BytesIO(çalıştırılabilir)); metin = kabuk('run örnek_değer.elf'); assert 'CC NATIVE PASS' in metin and 'exit 0' in metin, metin
            dosya_aktarımı_cxn.storbinary('STOR yürütmek_komut', io.BytesIO(çalıştırılabilir)); metin=kabuk('./yürütmek_komut');assert 'CC NATIVE PASS' in metin and 'exit 0' in metin,metin
            dosya_aktarımı_cxn.storbinary('STOR İsim.txt', io.BytesIO(çalıştırılabilir)); metin=kabuk('./İsim.txt');assert 'CC NATIVE PASS' in metin and 'exit 0' in metin,metin
            kabuk('rm yürütmek_komut İsim.txt')
            doğrulama_Rapor['checks'].append('guest TinyCC compiles UTF-8 C with recursion/struct/double and Korean POSIX; ELF64 download, re-upload and EL0 execution')
            kabuk('rm binary.dat hangılMetni.txt hangılMetni.c hangılMetni.elf örnek_değer.elf cc.txt jar.txt')
            linuxDosyası,beklenen=linuxÖrneği(KR_veri/'linux-reference')
            dosya_aktarımı_cxn.storbinary('STOR 리눅스인사',io.BytesIO(linuxDosyası.read_bytes()))
            metin=kabuk('./리눅스인사');assert 'exit -8' in metin,metin
            metin=kabuk('run --linux 리눅스인사 한글인수');assert beklenen+'exit 0' in metin,metin
            assert 'LINUX ELF FILE IO' in kabuk('cat linux.txt')
            dosya_aktarımı_cxn.delete('리눅스인사');dosya_aktarımı_cxn.delete('linux.txt')
            dosya_aktarımı_cxn.storbinary('STOR YANLIŞ_değer.elf',io.BytesIO(b'plain text'))
            assert '실행할 sayı 없습니다:' in kabuk('./YANLIŞ_değer.elf');dosya_aktarımı_cxn.delete('YANLIŞ_değer.elf')
            doğrulama_Rapor['checks'].append('ELF header detection independent of suffix, extensionless and .txt native binaries; same extensionless Linux ARM64 ELF uploaded and run through explicit Linux ABI')
            with yankı_düzen() as yankı_sunucu_girdi:
                NET_kaynak = KR_veri/'dış_iletişim.java'
                NET_kaynak.write_text('''import java.net.*; import java.io.*;
public class dış_iletişim { public static void main(String[] args) throws Exception {
 Socket Bağlan = Türkçe.Öz.cxn_taşıma.Bağlan("10.0.2.2", Integer.parseInt(args[0]));
 Bağlan.getOutputStream().write("TCP 한글\\n".getBytes("UTF-8"));
 byte[] kaynakKod = "TCP 한글\\n".getBytes("UTF-8");
 for (int i=0;i<kaynakKod.length;i++) if (Bağlan.getInputStream().read() != (kaynakKod[i]&255)) throw new RuntimeException("TCP mismatch");
 Bağlan.close();
 DatagramSocket uç_nokta = Türkçe.Öz.iletişim.Aç(0); Türkçe.Öz.iletişim.ZAMANAŞIMI(uç_nokta, 500);
 Türkçe.Öz.iletişim.göndermek(uç_nokta, "10.0.2.2", Integer.parseInt(args[1]), "UDP 한글");
 if (!Türkçe.Öz.iletişim.almak(uç_nokta).equals("UDP 한글")) throw new RuntimeException("UDP mismatch");
 uç_nokta.close(); System.out.println(InetAddress.getByName("10.0.2.2").getHostAddress()); System.out.println("EXTERNAL TCP UDP PASS");
} }''', encoding='utf-8')
                subprocess.check_call(['javac','--release','8','-encoding','UTF-8','-cp',str(işlem_kök/'build/java-library/classes'),'-d',str(KR_veri),str(NET_kaynak)])
                dosya_aktarımı_cxn.storbinary('STOR dış_iletişim.class', io.BytesIO((KR_veri/'dış_iletişim.class').read_bytes()))
                metin = kabuk('java dış_iletişim {} {}'.format(yankı_sunucu_girdi.TCP_bağlantı_noktası, yankı_sunucu_girdi.UDP_taşımak))
                assert 'EXTERNAL TCP UDP PASS' in metin and '10.0.2.2' in metin and 'exit 0' in metin, metin
                assert yankı_sunucu_girdi.alındıMı == {'tcp':'TCP 한글\n'.encode(), 'udp':'UDP 한글'.encode()}, yankı_sunucu_girdi.alındıMı
                assert not yankı_sunucu_girdi.hatalar, yankı_sunucu_girdi.hatalar
            doğrulama_Rapor['checks'].append('guest Java/Korean Socket and DatagramSocket send real IPv4 TCP/UDP to independent host peers')
            dosya_aktarımı_cxn.delete('dış_iletişim.class')
            sunucu_kaynak=KR_veri/'sunucu_test.java'
            sunucu_kaynak.write_text('''import java.net.*; public class sunucu_test {
 public static void main(String[] args) throws Exception {
  ServerSocket sunucu_değer = new ServerSocket(9300); DatagramSocket uç_nokta = new DatagramSocket(9301);
  System.out.println("SERVER READY"); Socket konuk_değer = sunucu_değer.accept();
  konuk_değer.getOutputStream().write(konuk_değer.getInputStream().read()+1); konuk_değer.close(); sunucu_değer.close();
  byte[] içerik_değer = new byte[8]; DatagramPacket veri_birimi = new DatagramPacket(içerik_değer, içerik_değer.length); uç_nokta.receive(veri_birimi);
  uç_nokta.send(veri_birimi); uç_nokta.close(); System.out.println("INBOUND TCP UDP PASS");
 }
}''',encoding='utf-8')
            subprocess.check_call(['javac','--release','8','-encoding','UTF-8','-d',str(KR_veri),str(sunucu_kaynak)])
            dosya_aktarımı_cxn.storbinary('STOR sunucu_test.class',io.BytesIO((KR_veri/'sunucu_test.class').read_bytes()))
            Süreç.stdin.write('java sunucu_test\n'.encode());Süreç.stdin.flush();almak_belge(b'SERVER READY\r\n')
            with socket.create_connection(('127.0.0.1',sunucu_akış_taşımak),timeout=5) as eş_değer:
                eş_değer.sendall(b'A');assert eş_değer.recv(1)==b'B'
            with socket.socket(socket.AF_INET,socket.SOCK_DGRAM) as eş_değer:
                eş_değer.settimeout(5);eş_değer.sendto(b'UDP-IN',('127.0.0.1',sunucu_veri_birimi_taşımak));assert eş_değer.recvfrom(512)[0]==b'UDP-IN'
            metin=almak_belge();assert 'INBOUND TCP UDP PASS' in metin and 'exit 0' in metin,metin
            doğrulama_Rapor['checks'].append('host initiates TCP/UDP to guest ServerSocket/DatagramSocket through explicit port forwards')
            dosya_aktarımı_cxn.delete('sunucu_test.class')
            komutDizisi = 'public class Renk { public static void main(String[] bağımsız_değişkenler) throws Exception { int SUM_değer = 0; int sayı = 1; while (sayı <= 10) { SUM_değer = SUM_değer + sayı; sayı = sayı + 1; } Türkçe.Öz.metinÇıktısı.sayıYaz(SUM_değer); Türkçe.Öz.dosya.Yazma("aot.txt", "한글 AOT dosya 😀"); Türkçe.Öz.metinÇıktısı.yazma_hat(Türkçe.Öz.dosya.Okuma("aot.txt")); } }'
            dosya_aktarımı_cxn.storbinary('STOR Renk.java', io.BytesIO(komutDizisi.encode()))
            metin = kabuk('javac Renk.java'); assert 'exit 0' in metin and 'Compiled:' in metin, metin
            metin = kabuk('jaot Renk.class -o Renk.elf'); assert 'AOT compiled native ARM64 ELF:' in metin and 'exit 0' in metin, metin
            metin = kabuk('run Renk.elf'); assert '\n55\n' in metin and '한글 AOT dosya 😀' in metin and 'exit 0' in metin, metin
            yerel_fd019377 = bytearray(); dosya_aktarımı_cxn.retrbinary('RETR Renk.elf', yerel_fd019377.extend)
            metin = kabuk('jaot Selamlama.jar -o Renk.elf'); assert 'exit 1' in metin and 'unsupported' in metin, metin
            korunanVeri = bytearray(); dosya_aktarımı_cxn.retrbinary('RETR Renk.elf', korunanVeri.extend); assert yerel_fd019377 == korunanVeri
            baytKodu = bytearray(); dosya_aktarımı_cxn.retrbinary('RETR Renk.class', baytKodu.extend)
            paketlenmiş = io.BytesIO()
            with zipfile.ZipFile(paketlenmiş, 'w', zipfile.ZIP_DEFLATED) as javaPaketi:
                javaPaketi.writestr('META-INF/MANIFEST.MF', 'Manifest-Version: 1.0\r\nMain-Class: Renk\r\n\r\n')
                javaPaketi.writestr('Renk.class', baytKodu)
            dosya_aktarımı_cxn.storbinary('STOR Renk.jar', io.BytesIO(paketlenmiş.getvalue()))
            metin = kabuk('jaot Renk.jar -o Renk.elf'); assert 'AOT compiled native ARM64 ELF:' in metin and 'exit 0' in metin, metin
            metin = kabuk('run Renk.elf'); assert '\n55\n' in metin and '한글 AOT dosya 😀' in metin and 'exit 0' in metin, metin
            doğrulama_Rapor['checks'].append('guest javac -> guest jaot -> native ARM64 ELF executes arithmetic and Korean file/print intrinsics')
            doğrulama_Rapor['checks'].append('guest JAR -> native AOT ELF; unsupported bytecode rejected without overwriting previous ELF; MUTF-8 emoji')
            statik_kaynak=KR_veri/'statik_test.java'
            statik_kaynak.write_text('''public class statik_test {
 static int işlem_kök = 3;
 static int SUM_değer(int n) { return n == 0 ? 0 : n + SUM_değer(n-1); }
 public static void main(String[] bağımsız_değişkenler) {
  int[] değer = new int[] {işlem_kök, SUM_değer(10)};
  System.out.println(değer[0] + değer[1]); System.out.println(bağımsız_değişkenler[0]);
 }
}''',encoding='utf-8')
            subprocess.check_call(['javac','--release','8','-encoding','UTF-8','-d',str(KR_veri),str(statik_kaynak)])
            dosya_aktarımı_cxn.storbinary('STOR statik_test.class',io.BytesIO((KR_veri/'statik_test.class').read_bytes()))
            metin=kabuk('jaot statik_test.class -o statik_test.elf');assert 'exit 0' in metin,metin
            metin=kabuk('run statik_test.elf 한글인수');assert '\n58\n한글인수\nexit 0' in metin,metin
            dosya_aktarımı_cxn.delete('statik_test.class');dosya_aktarımı_cxn.delete('statik_test.elf')
            doğrulama_Rapor['checks'].append('native AOT static initialization, recursion, arrays and Unicode arguments')
            bozuk=bytearray(Arşiv.getvalue());bozuk[14]^=1
            dosya_aktarımı_cxn.storbinary('STOR Selamlama.jar',io.BytesIO(bozuk))
            metin=kabuk('java -jar Selamlama.jar');assert 'Main-Class\nexit 1' in metin,metin
            doğrulama_Rapor['checks'].append('tampered ZIP metadata rejected by guest JAR loader')
            dosya_aktarımı_cxn.quit(); assert 'FTP stopped' in kabuk('ftpd stop')
            assert not köprü.hata, köprü.hata
            doğrulama_Rapor.update(passed=True, frames_to_guest=köprü.konuğaGidenÇerçeveler, frames_from_guest=köprü.konuktanGelenÇerçeveler)
            print('PASS native ARM64 TCP/FTP upload, download, Unicode, failed overwrite preservation')
        finally:
            for basılanDeğer,_ in seçici.select(0):
                parça_değer=basılanDeğer.fileobj.read(65536)
                if parça_değer: döküm.extend(parça_değer)
            köprü.Duraklat_olay.set()
            Süreç.terminate()
            try: Süreç.wait(timeout=5)
            except subprocess.TimeoutExpired: Süreç.kill(); Süreç.wait()
            seçici.close(); Süreç.stdin.close(); Süreç.stdout.close()
            doğrulama_Rapor['bridge_error'] = köprü.hata
            doğrulama_Rapor['frames_to_guest'] = köprü.konuğaGidenÇerçeveler; doğrulama_Rapor['frames_from_guest'] = köprü.konuktanGelenÇerçeveler
            (KR_veri/'packets.json').write_text(json.dumps(köprü.izleme_günlüğü,indent=2)+'\n')
            (KR_veri / 'serial.log').write_bytes(döküm)
            (KR_veri / 'report.json').write_text(json.dumps(doğrulama_Rapor, ensure_ascii=False, indent=2) + '\n')


if __name__ == '__main__': çalıştır()
