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
from 실행 import 기준, Komando
from 되돌림시험서버 import 되돌림시험서버
from 실행파일시험 import 리눅스예제


def Ruli():
    결과자료 = 기준 / 'build/verification/ftp'; 결과자료.mkdir(parents=True, exist_ok=True)
    검증기록 = {'passed': False, 'linux_loaded': False, 'checks': [],
              'kernel_sha256': hashlib.sha256((기준 / 'build/kernel8.img').read_bytes()).hexdigest()}
    대화기록 = bytearray()
    자바원문 = 결과자료 / '꾸러미시험.java'
    자바원문.write_text('public class 꾸러미시험 { public static void main(String[] Argumentoj) throws Exception { 한국어.자체.Eligo.줄쓰기("JAR 실행: " + Argumentoj[0]); 한국어.자체.Dosiero.Skribo("jar.txt", "자체 커널 Dosiero"); 한국어.자체.Eligo.줄쓰기(한국어.자체.Dosiero.Lego("jar.txt")); } }', encoding='utf-8')
    subprocess.check_call(['javac', '--release', '8', '-encoding', 'UTF-8', '-cp', str(기준/'build/java-library/classes'), '-d', str(결과자료), str(자바원문)])
    압축꾸러미 = io.BytesIO()
    with zipfile.ZipFile(압축꾸러미, 'w', zipfile.ZIP_DEFLATED) as 자바꾸러미:
        자바꾸러미.writestr('META-INF/MANIFEST.MF', 'Manifest-Version: 1.0\r\nMain-Class: 꾸러미시험\r\n\r\n')
        자바꾸러미.write(str(결과자료/'꾸러미시험.class'), '꾸러미시험.class')
    with socket.socket() as 임시자원:
        임시자원.bind(('127.0.0.1', 0)); Porda_numero = 임시자원.getsockname()[1]
    with socket.socket() as 임시자원:
        임시자원.bind(('127.0.0.1', 0)); 서버연결접속번호 = 임시자원.getsockname()[1]
    with socket.socket(socket.AF_INET, socket.SOCK_DGRAM) as 임시자원:
        임시자원.bind(('127.0.0.1', 0)); 서버전문접속번호 = 임시자원.getsockname()[1]
    with 통신다리(Porda_numero, ['tcp:{}:9300'.format(서버연결접속번호), 'udp:{}:9301'.format(서버전문접속번호)], 포착여부=True) as 연결다리:
        Procezo = subprocess.Popen(Komando() + ['-display', 'none', '-monitor', 'none', '-serial', 'stdio'] + 연결다리.전달인수(),
                                stdin=subprocess.PIPE, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, bufsize=0)
        준비선택기 = selectors.DefaultSelector(); 준비선택기.register(Procezo.stdout, selectors.EVENT_READ)
        def 수신하기(확인표시=b'jkoros-native> ', 시간제한=60):
            datumo = bytearray(); 끝위치 = time.monotonic() + 시간제한
            while 확인표시 not in datumo:
                if time.monotonic() > 끝위치 or Procezo.poll() is not None:
                    raise AssertionError('UART timeout/exit: ' + datumo.decode('utf-8', 'replace'))
                for 누름값, _ in 준비선택기.select(.1):
                    조각 = 누름값.fileobj.read(4096)
                    if 조각: datumo.extend(조각); 대화기록.extend(조각)
                if b'PANIC:' in datumo or b'FAIL ' in datumo: raise AssertionError(datumo)
            return datumo.decode('utf-8', 'replace').replace('\r\n', '\n')
        def 셸(Linio):
            Procezo.stdin.write(Linio.encode() + b'\n'); Procezo.stdin.flush(); return 수신하기()
        try:
            수신하기(); assert 'FTP listening' in 셸('ftpd start')
            파일전송접속 = ftplib.FTP(); 파일전송접속.encoding = 'utf-8'; 파일전송접속.connect('127.0.0.1', Porda_numero, timeout=20); 파일전송접속.login()
            내용자료 = bytes(range(256)) * 32
            파일전송접속.storbinary('STOR binary.dat', io.BytesIO(내용자료))
            rezulto = bytearray(); 파일전송접속.retrbinary('RETR binary.dat', rezulto.extend)
            assert rezulto == 내용자료; assert 파일전송접속.size('binary.dat') == len(내용자료)
            검증기록['checks'].append('real TCP PASV binary STOR/RETR and SIZE, 8192 bytes including SLIP escapes')
            파일전송접속.storbinary('STOR 한글.txt', io.BytesIO('안녕하세요 😀\n'.encode()))
            assert '안녕하세요 😀' in 셸('cat 한글.txt')
            assert '한글.txt' in 파일전송접속.nlst()
            assert dict(파일전송접속.mlsd())['한글.txt']['size'] == str(len('안녕하세요 😀\n'.encode()))
            검증기록['checks'].append('UTF-8 filename and content visible in guest shell')
            try: 파일전송접속.storbinary('STOR binary.dat', io.BytesIO(b'x' * 16385))
            except ftplib.error_perm as 보조항목: assert str(보조항목).startswith('552'), str(보조항목)
            else: raise AssertionError('oversized upload accepted')
            rezulto = bytearray(); 파일전송접속.retrbinary('RETR binary.dat', rezulto.extend); assert rezulto == 내용자료
            검증기록['checks'].append('oversized replacement rejected; previous file preserved')
            with 파일전송접속.transfercmd('STOR pending.txt') as 올리기:
                # A control command must not change the active upload's destination.
                assert 파일전송접속.size('binary.dat') == len(내용자료)
                올리기.sendall(b'UPLOAD TARGET PRESERVED')
            assert 파일전송접속.voidresp().startswith('226')
            rezulto = bytearray(); 파일전송접속.retrbinary('RETR pending.txt', rezulto.extend)
            assert rezulto == b'UPLOAD TARGET PRESERVED'
            rezulto = bytearray(); 파일전송접속.retrbinary('RETR binary.dat', rezulto.extend)
            assert rezulto == 내용자료
            파일전송접속.delete('pending.txt')
            검증기록['checks'].append('interleaved SIZE cannot change the active STOR destination')
            파일전송접속.storbinary('STOR 인사.jar', io.BytesIO(압축꾸러미.getvalue()))
            Teksto = 셸('java -jar 인사.jar 누리')
            assert 'JAR 실행: 누리' in Teksto and '자체 커널 Dosiero' in Teksto and 'exit 0' in Teksto, Teksto
            Teksto = 셸('./인사.jar 세상')
            assert 'JAR 실행: 세상' in Teksto and 'exit 0' in Teksto, Teksto
            검증기록['checks'].append('DEFLATE JAR upload, Main-Class, Korean API/file I/O, arguments, java -jar and direct shell execution')
            원본자료 = '#include <파일규약.h>\nstruct datumo { int nombro; double 비율; };\nint Sumo(int n) { return n ? n + Sumo(n-1) : 0; }\nint main(void) { struct datumo Valoro = {Sumo(10), 1.25}; if (Valoro.nombro != 55 || Valoro.비율 * 2 != 2.5) return 3; const char 인사[] = "CC NATIVE PASS\\n"; int dokumentaro = Malfermi_dosieron("cc.txt", 읽고쓰기 | 없으면만들기 | 내용비우기, 0600); if (dokumentaro < 0) return 1; 파일자료쓰기(dokumentaro, 인사, sizeof(인사)-1); 파일닫기(dokumentaro); 파일자료쓰기(1, 인사, sizeof(인사)-1); return 0; }\n'
            파일전송접속.storbinary('STOR 한글.c', io.BytesIO(원본자료.encode()))
            Teksto = 셸('cc 한글.c -o 한글.elf'); assert 'Compiled native ARM64 ELF:' in Teksto and 'exit 0' in Teksto, Teksto
            Teksto = 셸('run 한글.elf'); assert 'CC NATIVE PASS' in Teksto and 'exit 0' in Teksto, Teksto
            assert 'CC NATIVE PASS' in 셸('cat cc.txt')
            실행파일 = bytearray(); 파일전송접속.retrbinary('RETR 한글.elf', 실행파일.extend)
            assert 실행파일[:4] == b'\x7fELF' and 실행파일[18:20] == b'\xb7\x00'
            파일전송접속.storbinary('STOR Kopii.elf', io.BytesIO(실행파일)); Teksto = 셸('run Kopii.elf'); assert 'CC NATIVE PASS' in Teksto and 'exit 0' in Teksto, Teksto
            파일전송접속.storbinary('STOR 실행', io.BytesIO(실행파일)); Teksto=셸('./실행');assert 'CC NATIVE PASS' in Teksto and 'exit 0' in Teksto,Teksto
            파일전송접속.storbinary('STOR Nomo.txt', io.BytesIO(실행파일)); Teksto=셸('./Nomo.txt');assert 'CC NATIVE PASS' in Teksto and 'exit 0' in Teksto,Teksto
            셸('rm 실행 Nomo.txt')
            검증기록['checks'].append('guest TinyCC compiles UTF-8 C with recursion/struct/double and Korean POSIX; ELF64 download, re-upload and EL0 execution')
            셸('rm binary.dat 한글.txt 한글.c 한글.elf Kopii.elf cc.txt jar.txt')
            리눅스파일,예상결과=리눅스예제(결과자료/'linux-reference')
            파일전송접속.storbinary('STOR 리눅스인사',io.BytesIO(리눅스파일.read_bytes()))
            Teksto=셸('./리눅스인사');assert 'exit -8' in Teksto,Teksto
            Teksto=셸('run --linux 리눅스인사 한글인수');assert 예상결과+'exit 0' in Teksto,Teksto
            assert 'LINUX ELF FILE IO' in 셸('cat linux.txt')
            파일전송접속.delete('리눅스인사');파일전송접속.delete('linux.txt')
            파일전송접속.storbinary('STOR Falsa.elf',io.BytesIO(b'plain text'))
            assert '실행할 nombro 없습니다:' in 셸('./Falsa.elf');파일전송접속.delete('Falsa.elf')
            검증기록['checks'].append('ELF header detection independent of suffix, extensionless and .txt native binaries; same extensionless Linux ARM64 ELF uploaded and run through explicit Linux ABI')
            with 되돌림시험서버() as 되돌림서버항목:
                통신원문 = 결과자료/'바깥통신.java'
                통신원문.write_text('''import java.net.*; import java.io.*;
public class 바깥통신 { public static void main(String[] args) throws Exception {
 Socket Konekti = 한국어.자체.연결통신.Konekti("10.0.2.2", Integer.parseInt(args[0]));
 Konekti.getOutputStream().write("TCP 한글\\n".getBytes("UTF-8"));
 byte[] FONTO = "TCP 한글\\n".getBytes("UTF-8");
 for (int i=0;i<FONTO.length;i++) if (Konekti.getInputStream().read() != (FONTO[i]&255)) throw new RuntimeException("TCP mismatch");
 Konekti.close();
 DatagramSocket 종단 = 한국어.자체.interkomunikiĝo.Malfermu(0); 한국어.자체.interkomunikiĝo.대기시간(종단, 500);
 한국어.자체.interkomunikiĝo.Sendi(종단, "10.0.2.2", Integer.parseInt(args[1]), "UDP 한글");
 if (!한국어.자체.interkomunikiĝo.받기(종단).equals("UDP 한글")) throw new RuntimeException("UDP mismatch");
 종단.close(); System.out.println(InetAddress.getByName("10.0.2.2").getHostAddress()); System.out.println("EXTERNAL TCP UDP PASS");
} }''', encoding='utf-8')
                subprocess.check_call(['javac','--release','8','-encoding','UTF-8','-cp',str(기준/'build/java-library/classes'),'-d',str(결과자료),str(통신원문)])
                파일전송접속.storbinary('STOR 바깥통신.class', io.BytesIO((결과자료/'바깥통신.class').read_bytes()))
                Teksto = 셸('java 바깥통신 {} {}'.format(되돌림서버항목.연결접속번호, 되돌림서버항목.전문접속번호))
                assert 'EXTERNAL TCP UDP PASS' in Teksto and '10.0.2.2' in Teksto and 'exit 0' in Teksto, Teksto
                assert 되돌림서버항목.수신됨 == {'tcp':'TCP 한글\n'.encode(), 'udp':'UDP 한글'.encode()}, 되돌림서버항목.수신됨
                assert not 되돌림서버항목.오류들, 되돌림서버항목.오류들
            검증기록['checks'].append('guest Java/Korean Socket and DatagramSocket send real IPv4 TCP/UDP to independent host peers')
            파일전송접속.delete('바깥통신.class')
            서버원문=결과자료/'서버시험.java'
            서버원문.write_text('''import java.net.*; public class 서버시험 {
 public static void main(String[] args) throws Exception {
  ServerSocket Servilo = new ServerSocket(9300); DatagramSocket 종단 = new DatagramSocket(9301);
  System.out.println("SERVER READY"); Socket 손님 = Servilo.accept();
  손님.getOutputStream().write(손님.getInputStream().read()+1); 손님.close(); Servilo.close();
  byte[] enhavo = new byte[8]; DatagramPacket 전문 = new DatagramPacket(enhavo, enhavo.length); 종단.receive(전문);
  종단.send(전문); 종단.close(); System.out.println("INBOUND TCP UDP PASS");
 }
}''',encoding='utf-8')
            subprocess.check_call(['javac','--release','8','-encoding','UTF-8','-d',str(결과자료),str(서버원문)])
            파일전송접속.storbinary('STOR 서버시험.class',io.BytesIO((결과자료/'서버시험.class').read_bytes()))
            Procezo.stdin.write('java 서버시험\n'.encode());Procezo.stdin.flush();수신하기(b'SERVER READY\r\n')
            with socket.create_connection(('127.0.0.1',서버연결접속번호),timeout=5) as 상대:
                상대.sendall(b'A');assert 상대.recv(1)==b'B'
            with socket.socket(socket.AF_INET,socket.SOCK_DGRAM) as 상대:
                상대.settimeout(5);상대.sendto(b'UDP-IN',('127.0.0.1',서버전문접속번호));assert 상대.recvfrom(512)[0]==b'UDP-IN'
            Teksto=수신하기();assert 'INBOUND TCP UDP PASS' in Teksto and 'exit 0' in Teksto,Teksto
            검증기록['checks'].append('host initiates TCP/UDP to guest ServerSocket/DatagramSocket through explicit port forwards')
            파일전송접속.delete('서버시험.class')
            명령열 = 'public class 빛 { public static void main(String[] Argumentoj) throws Exception { int Sumo = 0; int nombro = 1; while (nombro <= 10) { Sumo = Sumo + nombro; nombro = nombro + 1; } 한국어.자체.Eligo.수쓰기(Sumo); 한국어.자체.Dosiero.Skribo("aot.txt", "한글 AOT Dosiero 😀"); 한국어.자체.Eligo.줄쓰기(한국어.자체.Dosiero.Lego("aot.txt")); } }'
            파일전송접속.storbinary('STOR 빛.java', io.BytesIO(명령열.encode()))
            Teksto = 셸('javac 빛.java'); assert 'exit 0' in Teksto and 'Compiled:' in Teksto, Teksto
            Teksto = 셸('jaot 빛.class -o 빛.elf'); assert 'AOT compiled native ARM64 ELF:' in Teksto and 'exit 0' in Teksto, Teksto
            Teksto = 셸('run 빛.elf'); assert '\n55\n' in Teksto and '한글 AOT Dosiero 😀' in Teksto and 'exit 0' in Teksto, Teksto
            자체실행파일 = bytearray(); 파일전송접속.retrbinary('RETR 빛.elf', 자체실행파일.extend)
            Teksto = 셸('jaot 인사.jar -o 빛.elf'); assert 'exit 1' in Teksto and 'unsupported' in Teksto, Teksto
            보존자료 = bytearray(); 파일전송접속.retrbinary('RETR 빛.elf', 보존자료.extend); assert 자체실행파일 == 보존자료
            바이트코드 = bytearray(); 파일전송접속.retrbinary('RETR 빛.class', 바이트코드.extend)
            묶인자료 = io.BytesIO()
            with zipfile.ZipFile(묶인자료, 'w', zipfile.ZIP_DEFLATED) as 자바꾸러미:
                자바꾸러미.writestr('META-INF/MANIFEST.MF', 'Manifest-Version: 1.0\r\nMain-Class: 빛\r\n\r\n')
                자바꾸러미.writestr('빛.class', 바이트코드)
            파일전송접속.storbinary('STOR 빛.jar', io.BytesIO(묶인자료.getvalue()))
            Teksto = 셸('jaot 빛.jar -o 빛.elf'); assert 'AOT compiled native ARM64 ELF:' in Teksto and 'exit 0' in Teksto, Teksto
            Teksto = 셸('run 빛.elf'); assert '\n55\n' in Teksto and '한글 AOT Dosiero 😀' in Teksto and 'exit 0' in Teksto, Teksto
            검증기록['checks'].append('guest javac -> guest jaot -> native ARM64 ELF executes arithmetic and Korean file/print intrinsics')
            검증기록['checks'].append('guest JAR -> native AOT ELF; unsupported bytecode rejected without overwriting previous ELF; MUTF-8 emoji')
            정적원문=결과자료/'정적시험.java'
            정적원문.write_text('''public class 정적시험 {
 static int 기준 = 3;
 static int Sumo(int n) { return n == 0 ? 0 : n + Sumo(n-1); }
 public static void main(String[] Argumentoj) {
  int[] Valoro = new int[] {기준, Sumo(10)};
  System.out.println(Valoro[0] + Valoro[1]); System.out.println(Argumentoj[0]);
 }
}''',encoding='utf-8')
            subprocess.check_call(['javac','--release','8','-encoding','UTF-8','-d',str(결과자료),str(정적원문)])
            파일전송접속.storbinary('STOR 정적시험.class',io.BytesIO((결과자료/'정적시험.class').read_bytes()))
            Teksto=셸('jaot 정적시험.class -o 정적시험.elf');assert 'exit 0' in Teksto,Teksto
            Teksto=셸('run 정적시험.elf 한글인수');assert '\n58\n한글인수\nexit 0' in Teksto,Teksto
            파일전송접속.delete('정적시험.class');파일전송접속.delete('정적시험.elf')
            검증기록['checks'].append('native AOT static initialization, recursion, arrays and Unicode arguments')
            손상자료=bytearray(압축꾸러미.getvalue());손상자료[14]^=1
            파일전송접속.storbinary('STOR 인사.jar',io.BytesIO(손상자료))
            Teksto=셸('java -jar 인사.jar');assert 'Main-Class\nexit 1' in Teksto,Teksto
            검증기록['checks'].append('tampered ZIP metadata rejected by guest JAR loader')
            파일전송접속.quit(); assert 'FTP stopped' in 셸('ftpd stop')
            assert not 연결다리.eraro, 연결다리.eraro
            검증기록.update(passed=True, frames_to_guest=연결다리.커널수신틀수, frames_from_guest=연결다리.커널발신틀수)
            print('PASS native ARM64 TCP/FTP upload, download, Unicode, failed overwrite preservation')
        finally:
            for 누름값,_ in 준비선택기.select(0):
                조각=누름값.fileobj.read(65536)
                if 조각: 대화기록.extend(조각)
            연결다리.멈춤사건.set()
            Procezo.terminate()
            try: Procezo.wait(timeout=5)
            except subprocess.TimeoutExpired: Procezo.kill(); Procezo.wait()
            준비선택기.close(); Procezo.stdin.close(); Procezo.stdout.close()
            검증기록['bridge_error'] = 연결다리.eraro
            검증기록['frames_to_guest'] = 연결다리.커널수신틀수; 검증기록['frames_from_guest'] = 연결다리.커널발신틀수
            (결과자료/'packets.json').write_text(json.dumps(연결다리.추적기록,indent=2)+'\n')
            (결과자료 / 'serial.log').write_bytes(대화기록)
            (결과자료 / 'report.json').write_text(json.dumps(검증기록, ensure_ascii=False, indent=2) + '\n')


if __name__ == '__main__': Ruli()
