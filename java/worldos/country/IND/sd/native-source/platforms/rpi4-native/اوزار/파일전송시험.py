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
from 통신다리 import 통신다리
from تعميل_ڪرڻ_حڪم import 기준, حڪم
from 되돌림시험서버 import 되돌림시험서버
from 실행파일시험 import 리눅스예제


def هلائڻ():
    결과자료 = 기준 / 'build/verification/ftp'; 결과자료.mkdir(parents=True, exist_ok=True)
    ڪارگر_رپورٽ = {'passed': False, 'linux_loaded': False, 'checks': [],
              'kernel_sha256': hashlib.sha256((기준 / 'build/kernel8.img').read_bytes()).hexdigest()}
    대화기록 = bytearray()
    자바원문 = 결과자료 / '꾸러미시험.java'
    자바원문.write_text('public class 꾸러미시험 { public static void main(String[] 인수) throws Exception { 한국어.자체.آئوٽ_پٽ.لکو_لڪير("JAR تعميل_ڪرڻ_حڪم: " + 인수[0]); 한국어.자체.فائل.لکو("jar.txt", "자체 ڪرنل_قدر فائل"); 한국어.자체.آئوٽ_پٽ.لکو_لڪير(한국어.자체.فائل.읽기("jar.txt")); } }', encoding='utf-8')
    subprocess.check_call(['javac', '--release', '8', '-encoding', 'UTF-8', '-cp', str(기준/'build/java-library/classes'), '-d', str(결과자료), str(자바원문)])
    محفوظ = io.BytesIO()
    with zipfile.ZipFile(محفوظ, 'w', zipfile.ZIP_DEFLATED) as 자바꾸러미:
        자바꾸러미.writestr('META-INF/MANIFEST.MF', 'Manifest-Version: 1.0\r\nMain-Class: 꾸러미시험\r\n\r\n')
        자바꾸러미.write(str(결과자료/'꾸러미시험.class'), '꾸러미시험.class')
    with socket.socket() as 임시자원:
        임시자원.bind(('127.0.0.1', 0)); 접속번호 = 임시자원.getsockname()[1]
    with socket.socket() as 임시자원:
        임시자원.bind(('127.0.0.1', 0)); سرور_اسٽريم_پورٽ = 임시자원.getsockname()[1]
    with socket.socket(socket.AF_INET, socket.SOCK_DGRAM) as 임시자원:
        임시자원.bind(('127.0.0.1', 0)); 서버전문접속번호 = 임시자원.getsockname()[1]
    with 통신다리(접속번호, ['tcp:{}:9300'.format(سرور_اسٽريم_پورٽ), 'udp:{}:9301'.format(서버전문접속번호)], ڪيپچر=True) as 연결다리:
        عمل_a7054519 = subprocess.Popen(حڪم() + ['-display', 'none', '-monitor', 'none', '-serial', 'stdio'] + 연결다리.전달인수(),
                                stdin=subprocess.PIPE, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, bufsize=0)
        چونڊيندڙ = selectors.DefaultSelector(); چونڊيندڙ.register(عمل_a7054519.stdout, selectors.EVENT_READ)
        def 수신하기(확인표시=b'jkoros-native> ', 시간제한=60):
            ڪوائف = bytearray(); ختم_ڪريو_آف_سيٽ = time.monotonic() + 시간제한
            while 확인표시 not in ڪوائف:
                if time.monotonic() > ختم_ڪريو_آف_سيٽ or عمل_a7054519.poll() is not None:
                    raise AssertionError('UART timeout/exit: ' + ڪوائف.decode('utf-8', 'replace'))
                for 누름값, _ in چونڊيندڙ.select(.1):
                    조각 = 누름값.fileobj.read(4096)
                    if 조각: ڪوائف.extend(조각); 대화기록.extend(조각)
                if b'PANIC:' in ڪوائف or b'FAIL ' in ڪوائف: raise AssertionError(ڪوائف)
            return ڪوائف.decode('utf-8', 'replace').replace('\r\n', '\n')
        def شيل(لڪير):
            عمل_a7054519.stdin.write(لڪير.encode() + b'\n'); عمل_a7054519.stdin.flush(); return 수신하기()
        try:
            수신하기(); assert 'FTP listening' in شيل('ftpd start')
            فائل_منتقلي_ڪنيڪشن = ftplib.FTP(); فائل_منتقلي_ڪنيڪشن.encoding = 'utf-8'; فائل_منتقلي_ڪنيڪشن.connect('127.0.0.1', 접속번호, timeout=20); فائل_منتقلي_ڪنيڪشن.login()
            بنيادي_بار_ڪوائف = bytes(range(256)) * 32
            فائل_منتقلي_ڪنيڪشن.storbinary('STOR binary.dat', io.BytesIO(بنيادي_بار_ڪوائف))
            نتيجو = bytearray(); فائل_منتقلي_ڪنيڪشن.retrbinary('RETR binary.dat', نتيجو.extend)
            assert نتيجو == بنيادي_بار_ڪوائف; assert فائل_منتقلي_ڪنيڪشن.size('binary.dat') == len(بنيادي_بار_ڪوائف)
            ڪارگر_رپورٽ['checks'].append('real TCP PASV binary STOR/RETR and SIZE, 8192 bytes including SLIP escapes')
            فائل_منتقلي_ڪنيڪشن.storbinary('STOR 한글.txt', io.BytesIO('안녕하세요 😀\n'.encode()))
            assert '안녕하세요 😀' in شيل('cat 한글.txt')
            assert '한글.txt' in فائل_منتقلي_ڪنيڪشن.nlst()
            assert dict(فائل_منتقلي_ڪنيڪشن.mlsd())['한글.txt']['size'] == str(len('안녕하세요 😀\n'.encode()))
            ڪارگر_رپورٽ['checks'].append('UTF-8 filename and content visible in guest shell')
            try: فائل_منتقلي_ڪنيڪشن.storbinary('STOR binary.dat', io.BytesIO(b'x' * 16385))
            except ftplib.error_perm as 보조항목: assert str(보조항목).startswith('552'), str(보조항목)
            else: raise AssertionError('oversized upload accepted')
            نتيجو = bytearray(); فائل_منتقلي_ڪنيڪشن.retrbinary('RETR binary.dat', نتيجو.extend); assert نتيجو == بنيادي_بار_ڪوائف
            ڪارگر_رپورٽ['checks'].append('oversized replacement rejected; previous file preserved')
            with فائل_منتقلي_ڪنيڪشن.transfercmd('STOR pending.txt') as اپ_لوڊ_ڪريو_فائلون:
                # A control command must not change the active upload's destination.
                assert فائل_منتقلي_ڪنيڪشن.size('binary.dat') == len(بنيادي_بار_ڪوائف)
                اپ_لوڊ_ڪريو_فائلون.sendall(b'UPLOAD TARGET PRESERVED')
            assert فائل_منتقلي_ڪنيڪشن.voidresp().startswith('226')
            نتيجو = bytearray(); فائل_منتقلي_ڪنيڪشن.retrbinary('RETR pending.txt', نتيجو.extend)
            assert نتيجو == b'UPLOAD TARGET PRESERVED'
            نتيجو = bytearray(); فائل_منتقلي_ڪنيڪشن.retrbinary('RETR binary.dat', نتيجو.extend)
            assert نتيجو == بنيادي_بار_ڪوائف
            فائل_منتقلي_ڪنيڪشن.delete('pending.txt')
            ڪارگر_رپورٽ['checks'].append('interleaved SIZE cannot change the active STOR destination')
            فائل_منتقلي_ڪنيڪشن.storbinary('STOR 인사.jar', io.BytesIO(محفوظ.getvalue()))
            متن = شيل('java -jar 인사.jar 누리')
            assert 'JAR تعميل_ڪرڻ_حڪم: 누리' in متن and '자체 ڪرنل_قدر فائل' in متن and 'exit 0' in متن, متن
            متن = شيل('./인사.jar 세상')
            assert 'JAR تعميل_ڪرڻ_حڪم: 세상' in متن and 'exit 0' in متن, متن
            ڪارگر_رپورٽ['checks'].append('DEFLATE JAR upload, Main-Class, Korean API/file I/O, arguments, java -jar and direct shell execution')
            원본자료 = '#include <파일규약.h>\nstruct ڪوائف { int عَدَدُ; double 비율; };\nint جوڙ(int n) { return n ? n + جوڙ(n-1) : 0; }\nint main(void) { struct ڪوائف قدر = {جوڙ(10), 1.25}; if (قدر.عَدَدُ != 55 || قدر.비율 * 2 != 2.5) return 3; const char 인사[] = "CC NATIVE PASS\\n"; int 문서 = ٺاھيو_فائل("cc.txt", پڙهڻ_لکڻ | 없으면만들기 | 내용비우기, 0600); if (문서 < 0) return 1; لکو_فائل_ڪوائف(문서, 인사, sizeof(인사)-1); بند_ڪرڻ_فائل(문서); لکو_فائل_ڪوائف(1, 인사, sizeof(인사)-1); return 0; }\n'
            فائل_منتقلي_ڪنيڪشن.storbinary('STOR 한글.c', io.BytesIO(원본자료.encode()))
            متن = شيل('cc 한글.c -o 한글.elf'); assert 'Compiled native ARM64 ELF:' in متن and 'exit 0' in متن, متن
            متن = شيل('run 한글.elf'); assert 'CC NATIVE PASS' in متن and 'exit 0' in متن, متن
            assert 'CC NATIVE PASS' in شيل('cat cc.txt')
            실행파일 = bytearray(); فائل_منتقلي_ڪنيڪشن.retrbinary('RETR 한글.elf', 실행파일.extend)
            assert 실행파일[:4] == b'\x7fELF' and 실행파일[18:20] == b'\xb7\x00'
            فائل_منتقلي_ڪنيڪشن.storbinary('STOR نقل_قدر.elf', io.BytesIO(실행파일)); متن = شيل('run نقل_قدر.elf'); assert 'CC NATIVE PASS' in متن and 'exit 0' in متن, متن
            فائل_منتقلي_ڪنيڪشن.storbinary('STOR تعميل_ڪرڻ_حڪم', io.BytesIO(실행파일)); متن=شيل('./تعميل_ڪرڻ_حڪم');assert 'CC NATIVE PASS' in متن and 'exit 0' in متن,متن
            فائل_منتقلي_ڪنيڪشن.storbinary('STOR نالو.txt', io.BytesIO(실행파일)); متن=شيل('./نالو.txt');assert 'CC NATIVE PASS' in متن and 'exit 0' in متن,متن
            شيل('rm تعميل_ڪرڻ_حڪم نالو.txt')
            ڪارگر_رپورٽ['checks'].append('guest TinyCC compiles UTF-8 C with recursion/struct/double and Korean POSIX; ELF64 download, re-upload and EL0 execution')
            شيل('rm binary.dat 한글.txt 한글.c 한글.elf نقل_قدر.elf cc.txt jar.txt')
            리눅스파일,예상결과=리눅스예제(결과자료/'linux-reference')
            فائل_منتقلي_ڪنيڪشن.storbinary('STOR 리눅스인사',io.BytesIO(리눅스파일.read_bytes()))
            متن=شيل('./리눅스인사');assert 'exit -8' in متن,متن
            متن=شيل('run --linux 리눅스인사 한글인수');assert 예상결과+'exit 0' in متن,متن
            assert 'LINUX ELF FILE IO' in شيل('cat linux.txt')
            فائل_منتقلي_ڪنيڪشن.delete('리눅스인사');فائل_منتقلي_ڪنيڪشن.delete('linux.txt')
            فائل_منتقلي_ڪنيڪشن.storbinary('STOR غلط.elf',io.BytesIO(b'plain text'))
            assert '실행할 عَدَدُ 없습니다:' in شيل('./غلط.elf');فائل_منتقلي_ڪنيڪشن.delete('غلط.elf')
            ڪارگر_رپورٽ['checks'].append('ELF header detection independent of suffix, extensionless and .txt native binaries; same extensionless Linux ARM64 ELF uploaded and run through explicit Linux ABI')
            with 되돌림시험서버() as 되돌림서버항목:
                통신원문 = 결과자료/'바깥통신.java'
                통신원문.write_text('''import java.net.*; import java.io.*;
public class 바깥통신 { public static void main(String[] args) throws Exception {
 Socket ڪنيڪٽ = 한국어.자체.연결통신.ڪنيڪٽ("10.0.2.2", Integer.parseInt(args[0]));
 ڪنيڪٽ.getOutputStream().write("TCP 한글\\n".getBytes("UTF-8"));
 byte[] ماخذ = "TCP 한글\\n".getBytes("UTF-8");
 for (int i=0;i<ماخذ.length;i++) if (ڪنيڪٽ.getInputStream().read() != (ماخذ[i]&255)) throw new RuntimeException("TCP mismatch");
 ڪنيڪٽ.close();
 DatagramSocket 종단 = 한국어.자체.سنچار.ٺاھيو(0); 한국어.자체.سنچار.대기시간(종단, 500);
 한국어.자체.سنچار.اي_ميل(종단, "10.0.2.2", Integer.parseInt(args[1]), "UDP 한글");
 if (!한국어.자체.سنچار.받기(종단).equals("UDP 한글")) throw new RuntimeException("UDP mismatch");
 종단.close(); System.out.println(InetAddress.getByName("10.0.2.2").getHostAddress()); System.out.println("EXTERNAL TCP UDP PASS");
} }''', encoding='utf-8')
                subprocess.check_call(['javac','--release','8','-encoding','UTF-8','-cp',str(기준/'build/java-library/classes'),'-d',str(결과자료),str(통신원문)])
                فائل_منتقلي_ڪنيڪشن.storbinary('STOR 바깥통신.class', io.BytesIO((결과자료/'바깥통신.class').read_bytes()))
                متن = شيل('java 바깥통신 {} {}'.format(되돌림서버항목.ٽرانسمشن_ڪنٽرول_پروٽوڪول_پورٽ, 되돌림서버항목.전문접속번호))
                assert 'EXTERNAL TCP UDP PASS' in متن and '10.0.2.2' in متن and 'exit 0' in متن, متن
                assert 되돌림서버항목.수신됨 == {'tcp':'TCP 한글\n'.encode(), 'udp':'UDP 한글'.encode()}, 되돌림서버항목.수신됨
                assert not 되돌림서버항목.오류들, 되돌림서버항목.오류들
            ڪارگر_رپورٽ['checks'].append('guest Java/Korean Socket and DatagramSocket send real IPv4 TCP/UDP to independent host peers')
            فائل_منتقلي_ڪنيڪشن.delete('바깥통신.class')
            سرور_ماخذ=결과자료/'서버시험.java'
            سرور_ماخذ.write_text('''import java.net.*; public class 서버시험 {
 public static void main(String[] args) throws Exception {
  ServerSocket سرور_قدر = new ServerSocket(9300); DatagramSocket 종단 = new DatagramSocket(9301);
  System.out.println("SERVER READY"); Socket 손님 = سرور_قدر.accept();
  손님.getOutputStream().write(손님.getInputStream().read()+1); 손님.close(); سرور_قدر.close();
  byte[] مواد_قدر = new byte[8]; DatagramPacket 전문 = new DatagramPacket(مواد_قدر, مواد_قدر.length); 종단.receive(전문);
  종단.send(전문); 종단.close(); System.out.println("INBOUND TCP UDP PASS");
 }
}''',encoding='utf-8')
            subprocess.check_call(['javac','--release','8','-encoding','UTF-8','-d',str(결과자료),str(سرور_ماخذ)])
            فائل_منتقلي_ڪنيڪشن.storbinary('STOR 서버시험.class',io.BytesIO((결과자료/'서버시험.class').read_bytes()))
            عمل_a7054519.stdin.write('java 서버시험\n'.encode());عمل_a7054519.stdin.flush();수신하기(b'SERVER READY\r\n')
            with socket.create_connection(('127.0.0.1',سرور_اسٽريم_پورٽ),timeout=5) as همعصر_قدر:
                همعصر_قدر.sendall(b'A');assert همعصر_قدر.recv(1)==b'B'
            with socket.socket(socket.AF_INET,socket.SOCK_DGRAM) as همعصر_قدر:
                همعصر_قدر.settimeout(5);همعصر_قدر.sendto(b'UDP-IN',('127.0.0.1',서버전문접속번호));assert همعصر_قدر.recvfrom(512)[0]==b'UDP-IN'
            متن=수신하기();assert 'INBOUND TCP UDP PASS' in متن and 'exit 0' in متن,متن
            ڪارگر_رپورٽ['checks'].append('host initiates TCP/UDP to guest ServerSocket/DatagramSocket through explicit port forwards')
            فائل_منتقلي_ڪنيڪشن.delete('서버시험.class')
            هدايت_ترتيب = 'public class 빛 { public static void main(String[] 인수) throws Exception { int جوڙ = 0; int عَدَدُ = 1; while (عَدَدُ <= 10) { جوڙ = جوڙ + عَدَدُ; عَدَدُ = عَدَدُ + 1; } 한국어.자체.آئوٽ_پٽ.수쓰기(جوڙ); 한국어.자체.فائل.لکو("aot.txt", "한글 AOT فائل 😀"); 한국어.자체.آئوٽ_پٽ.لکو_لڪير(한국어.자체.فائل.읽기("aot.txt")); } }'
            فائل_منتقلي_ڪنيڪشن.storbinary('STOR 빛.java', io.BytesIO(هدايت_ترتيب.encode()))
            متن = شيل('javac 빛.java'); assert 'exit 0' in متن and 'Compiled:' in متن, متن
            متن = شيل('jaot 빛.class -o 빛.elf'); assert 'AOT compiled native ARM64 ELF:' in متن and 'exit 0' in متن, متن
            متن = شيل('run 빛.elf'); assert '\n55\n' in متن and '한글 AOT فائل 😀' in متن and 'exit 0' in متن, متن
            자체실행파일 = bytearray(); فائل_منتقلي_ڪنيڪشن.retrbinary('RETR 빛.elf', 자체실행파일.extend)
            متن = شيل('jaot 인사.jar -o 빛.elf'); assert 'exit 1' in متن and 'unsupported' in متن, متن
            보존자료 = bytearray(); فائل_منتقلي_ڪنيڪشن.retrbinary('RETR 빛.elf', 보존자료.extend); assert 자체실행파일 == 보존자료
            바이트코드 = bytearray(); فائل_منتقلي_ڪنيڪشن.retrbinary('RETR 빛.class', 바이트코드.extend)
            묶인자료 = io.BytesIO()
            with zipfile.ZipFile(묶인자료, 'w', zipfile.ZIP_DEFLATED) as 자바꾸러미:
                자바꾸러미.writestr('META-INF/MANIFEST.MF', 'Manifest-Version: 1.0\r\nMain-Class: 빛\r\n\r\n')
                자바꾸러미.writestr('빛.class', 바이트코드)
            فائل_منتقلي_ڪنيڪشن.storbinary('STOR 빛.jar', io.BytesIO(묶인자료.getvalue()))
            متن = شيل('jaot 빛.jar -o 빛.elf'); assert 'AOT compiled native ARM64 ELF:' in متن and 'exit 0' in متن, متن
            متن = شيل('run 빛.elf'); assert '\n55\n' in متن and '한글 AOT فائل 😀' in متن and 'exit 0' in متن, متن
            ڪارگر_رپورٽ['checks'].append('guest javac -> guest jaot -> native ARM64 ELF executes arithmetic and Korean file/print intrinsics')
            ڪارگر_رپورٽ['checks'].append('guest JAR -> native AOT ELF; unsupported bytecode rejected without overwriting previous ELF; MUTF-8 emoji')
            ساقط_ماخذ=결과자료/'정적시험.java'
            ساقط_ماخذ.write_text('''public class 정적시험 {
 static int 기준 = 3;
 static int جوڙ(int n) { return n == 0 ? 0 : n + جوڙ(n-1); }
 public static void main(String[] 인수) {
  int[] قدر = new int[] {기준, جوڙ(10)};
  System.out.println(قدر[0] + قدر[1]); System.out.println(인수[0]);
 }
}''',encoding='utf-8')
            subprocess.check_call(['javac','--release','8','-encoding','UTF-8','-d',str(결과자료),str(ساقط_ماخذ)])
            فائل_منتقلي_ڪنيڪشن.storbinary('STOR 정적시험.class',io.BytesIO((결과자료/'정적시험.class').read_bytes()))
            متن=شيل('jaot 정적시험.class -o 정적시험.elf');assert 'exit 0' in متن,متن
            متن=شيل('run 정적시험.elf 한글인수');assert '\n58\n한글인수\nexit 0' in متن,متن
            فائل_منتقلي_ڪنيڪشن.delete('정적시험.class');فائل_منتقلي_ڪنيڪشن.delete('정적시험.elf')
            ڪارگر_رپورٽ['checks'].append('native AOT static initialization, recursion, arrays and Unicode arguments')
            손상자료=bytearray(محفوظ.getvalue());손상자료[14]^=1
            فائل_منتقلي_ڪنيڪشن.storbinary('STOR 인사.jar',io.BytesIO(손상자료))
            متن=شيل('java -jar 인사.jar');assert 'Main-Class\nexit 1' in متن,متن
            ڪارگر_رپورٽ['checks'].append('tampered ZIP metadata rejected by guest JAR loader')
            فائل_منتقلي_ڪنيڪشن.quit(); assert 'FTP stopped' in شيل('ftpd stop')
            assert not 연결다리.نقص, 연결다리.نقص
            ڪارگر_رپورٽ.update(passed=True, frames_to_guest=연결다리.커널수신틀수, frames_from_guest=연결다리.커널발신틀수)
            print('PASS native ARM64 TCP/FTP upload, download, Unicode, failed overwrite preservation')
        finally:
            for 누름값,_ in چونڊيندڙ.select(0):
                조각=누름값.fileobj.read(65536)
                if 조각: 대화기록.extend(조각)
            연결다리.توقف_ڪريو_واقعو.set()
            عمل_a7054519.terminate()
            try: عمل_a7054519.wait(timeout=5)
            except subprocess.TimeoutExpired: عمل_a7054519.kill(); عمل_a7054519.wait()
            چونڊيندڙ.close(); عمل_a7054519.stdin.close(); عمل_a7054519.stdout.close()
            ڪارگر_رپورٽ['bridge_error'] = 연결다리.نقص
            ڪارگر_رپورٽ['frames_to_guest'] = 연결다리.커널수신틀수; ڪارگر_رپورٽ['frames_from_guest'] = 연결다리.커널발신틀수
            (결과자료/'packets.json').write_text(json.dumps(연결다리.추적기록,indent=2)+'\n')
            (결과자료 / 'serial.log').write_bytes(대화기록)
            (결과자료 / 'report.json').write_text(json.dumps(ڪارگر_رپورٽ, ensure_ascii=False, indent=2) + '\n')


if __name__ == '__main__': هلائڻ()
