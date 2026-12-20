#!/usr/bin/env python3
"""QEMU의 실제 CPU 권한, Java 세션 표시와 VM 경계의 TCP/UDP를 점검한다."""
import ftplib
import hashlib
import io
import json
from pathlib import Path
import re
import selectors
import socket
import subprocess
import tempfile
import time

from 실행 import 기준, Наредба
from 통신다리 import 통신다리
from 되돌림시험서버 import 되돌림시험서버


def Покрени():
    Излаз = 기준 / 'build/verification/execution-network-review'
    Излаз.mkdir(parents=True, exist_ok=True)
    보고 = {'passed': False, 'linux_loaded': False, 'checks': [],
          'kernel_sha256': hashlib.sha256((기준 / 'build/kernel8.img').read_bytes()).hexdigest(),
          'network_scope': 'QEMU guest <-> independent host TCP/UDP peers; not a public Internet or remote LAN test'}
    원문들 = {
        '권한점검': '''public class 권한점검 {
 public static void main(String[] Аргументи) {
  System.out.println("EL0_PROBE_READY");
  int број = 0; while (true) { број++; }
 }
}''',
        '통신점검': '''import java.net.*;
public class 통신점검 {
 public static void main(String[] Аргументи) throws Exception {
  Socket Повежи_се = new Socket("10.0.2.2", Integer.parseInt(Аргументи[0]));
  Повежи_се.setSoTimeout(3000);
  byte[] Текст = "TCP 한글\\n".getBytes("UTF-8");
  Повежи_се.getOutputStream().write(Текст);
  for (int 자리 = 0; 자리 < Текст.length; 자리++)
   if (Повежи_се.getInputStream().read() != (Текст[자리] & 255)) throw new RuntimeException("TCP mismatch");
  Повежи_се.close();
  DatagramSocket 종단 = new DatagramSocket(); 종단.setSoTimeout(3000);
  Текст = "UDP 한글".getBytes("UTF-8");
  종단.send(new DatagramPacket(Текст, Текст.length, InetAddress.getByName("10.0.2.2"), Integer.parseInt(Аргументи[1])));
  byte[] 응답 = new byte[64]; DatagramPacket 전문 = new DatagramPacket(응답, 응답.length);
  종단.receive(전문);
  if (전문.getLength() != Текст.length) throw new RuntimeException("UDP length");
  for (int 자리 = 0; 자리 < Текст.length; 자리++)
   if (응답[자리] != Текст[자리]) throw new RuntimeException("UDP mismatch");
  종단.close(); System.out.println("OUTBOUND_TCP_UDP_PASS");
 }
}''',
        '수신점검': '''import java.net.*;
public class 수신점검 {
 public static void main(String[] Аргументи) throws Exception {
  ServerSocket Сервер = new ServerSocket(9300); Сервер.setSoTimeout(5000);
  DatagramSocket 종단 = new DatagramSocket(9301); 종단.setSoTimeout(5000);
  System.out.println("INBOUND_READY");
  Socket Повежи_се = Сервер.accept(); Повежи_се.setSoTimeout(5000);
  Повежи_се.getOutputStream().write(Повежи_се.getInputStream().read() + 1);
  Повежи_се.close(); Сервер.close();
  byte[] податак = new byte[64]; DatagramPacket 전문 = new DatagramPacket(податак, податак.length);
  종단.receive(전문); 종단.send(전문); 종단.close();
  System.out.println("INBOUND_TCP_UDP_PASS");
 }
}''',
    }
    for Назив, ИЗВОР in 원문들.items():
        (Излаз / (Назив + '.java')).write_text(ИЗВОР, encoding='utf-8')
    subprocess.check_call(['javac', '--release', '8', '-encoding', 'UTF-8', '-d', str(Излаз)] +
                          [str(Излаз / (Назив + '.java')) for Назив in 원문들])
    기록 = bytearray()
    def 빈접속번호(유형=socket.SOCK_STREAM):
        with socket.socket(socket.AF_INET, 유형) as 탐색:
            탐색.bind(('127.0.0.4', 0))
            return 탐색.getsockname()[1]
    파일접속번호, 연결접속번호, 전문접속번호 = 빈접속번호(), 빈접속번호(), 빈접속번호(socket.SOCK_DGRAM)
    과정 = None
    try:
        with tempfile.TemporaryDirectory(prefix='jkoros-layer-') as 임시, 통신다리(
                파일접속번호, ['tcp:{}:9300'.format(연결접속번호), 'udp:{}:9301'.format(전문접속번호)],
                포착여부=True, 호스트주소='127.0.0.4') as 다리:
            제어경로 = Path(임시) / 'qmp.sock'
            과정 = subprocess.Popen(Наредба() + ['-display', 'none', '-monitor', 'none', '-serial', 'stdio',
                        '-qmp', 'unix:{},server=on,wait=off'.format(제어경로)] + 다리.전달인수(),
                        stdin=subprocess.PIPE, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, bufsize=0)
            고르기 = selectors.DefaultSelector()
            고르기.register(과정.stdout, selectors.EVENT_READ)
            def 받기(표시=b'jkoros-native> ', 처음=0, 제한=60):
                끝 = time.monotonic() + 제한
                while 표시 not in 기록[처음:]:
                    if time.monotonic() > 끝 or 과정.poll() is not None:
                        raise AssertionError('Missing ' + repr(표시) + '\n' + 기록[처음:].decode('utf-8', 'replace'))
                    for 키, _ in 고르기.select(.05):
                        조각 = 키.fileobj.read(65536)
                        if 조각:
                            기록.extend(조각)
                return 기록[처음:].decode('utf-8', 'replace').replace('\r\n', '\n')
            def Пошаљи(податак):
                과정.stdin.write(податак)
                과정.stdin.flush()
            def 셸(Текст):
                print(Текст, flush=True)
                처음 = len(기록)
                Пошаљи((Текст + '\n').encode())
                return 받기(처음=처음)
            받기()
            with socket.socket(socket.AF_UNIX) as 제어:
                제어.settimeout(10)
                제어.connect(str(제어경로))
                흐름 = 제어.makefile('rwb')
                json.loads(흐름.readline())
                def 요청(명령어, Аргументи=None):
                    податак = {'execute': 명령어}
                    if Аргументи is not None:
                        податак['arguments'] = Аргументи
                    흐름.write((json.dumps(податак) + '\n').encode())
                    흐름.flush()
                    while True:
                        응답 = json.loads(흐름.readline())
                        if 'error' in 응답:
                            raise AssertionError(응답)
                        if 'return' in 응답:
                            return 응답['return']
                요청('qmp_capabilities')
                def 권한읽기():
                    요청('stop')
                    try:
                        return 요청('human-monitor-command', {'command-line': 'info registers'})
                    finally:
                        요청('cont')
                보고['shell_cpu'] = 권한읽기()
                assert 'EL1h' in 보고['shell_cpu'], 보고['shell_cpu']
                보고['initial_ps'] = 셸('ps')
                assert 'kernel/shell' in 보고['initial_ps']
                보고['ipconfig'] = 셸('ipconfig')
                assert 'inet 10.0.2.15' in 보고['ipconfig']
                보고['gateway_ping'] = 셸('ping -c 2 10.0.2.2')
                assert '2 transmitted, 2 received' in 보고['gateway_ping']
                assert 'FTP listening' in 셸('ftpd start')
                with ftplib.FTP() as 전송:
                    전송.encoding = 'utf-8'
                    전송.connect('127.0.0.4', 파일접속번호, timeout=20)
                    전송.login()
                    for Назив in 원문들:
                        전송.storbinary('STOR ' + Назив + '.class', io.BytesIO((Излаз / (Назив + '.class')).read_bytes()))
                처음 = len(기록)
                Пошаљи('java 권한점검\n'.encode())
                받기(b'EL0_PROBE_READY\r\n', 처음)
                # The output syscall may still be finishing: inspect until CPU 0 is in EL0.
                for _ in range(30):
                    보고['java_cpu'] = 권한읽기()
                    if 'EL0t' in 보고['java_cpu']:
                        break
                    time.sleep(.01)
                assert 'EL0t' in 보고['java_cpu'], 보고['java_cpu']
                받기(처음=처음)
                보고['after_exit_ps'] = 셸('ps')
                assert not re.search(r'\n\d+ \d+ .*java ', 보고['after_exit_ps'])
                보고['checks'].append('QMP CPU 0: shell EL1h; Java bytecode VM EL0t; terminated Java omitted from ps')
                with 되돌림시험서버() as 상대:
                    Текст = 셸('java 통신점검 {} {}'.format(상대.연결접속번호, 상대.전문접속번호))
                    assert 'OUTBOUND_TCP_UDP_PASS' in Текст and 'exit 0' in Текст, Текст
                    assert 상대.수신됨 == {'tcp': 'TCP 한글\n'.encode(), 'udp': 'UDP 한글'.encode()}, 상대.수신됨
                    assert not 상대.오류들, 상대.오류들
                    보고['outbound_peers'] = {종류: податак.decode() for 종류, податак in 상대.수신됨.items()}
                처음 = len(기록)
                Пошаљи('java 수신점검\n'.encode())
                받기(b'INBOUND_READY\r\n', 처음)
                with socket.create_connection(('127.0.0.4', 연결접속번호), timeout=5) as 상대:
                    상대.sendall(b'A')
                    assert 상대.recv(1) == b'B'
                with socket.socket(socket.AF_INET, socket.SOCK_DGRAM) as 상대:
                    상대.settimeout(5)
                    상대.sendto(b'UDP-IN', ('127.0.0.4', 전문접속번호))
                    assert 상대.recvfrom(64)[0] == b'UDP-IN'
                Текст = 받기(처음=처음)
                assert 'INBOUND_TCP_UDP_PASS' in Текст and 'exit 0' in Текст, Текст
                보고['checks'].append('Independent host peers: outbound TCP/UDP payloads, inbound TCP/UDP forwarding, FTP class upload')
                assert 'TERMINAL READY' in 셸('terminal')
                셸('cd /example/java')
                # This GUI source exceeds the guest compiler subset; use the class
                # compiled by the normal image build and installed alongside it.
                처음 = len(기록)
                Пошаљи('java 창예제\n'.encode())
                받기('GUI Примери 준비: 창예제\r\n'.encode(), 처음)
                처음 = len(기록)
                Пошаљи(bytes([30, 2, 1, 0, 0, 0, 0]))
                받기(처음=처음)
                보고['suspended_java_ps'] = 셸('ps')
                assert re.search(r'\n\d+ 0 SUSPENDED \d+ \d+ \d+ java 창예제', 보고['suspended_java_ps']), 보고['suspended_java_ps']
                보고['top'] = 셸('top -n 1')
                assert 'java 창예제' in 보고['top'] and 'kernel/shell' in 보고['top']
                보고['checks'].append('Bundled Java GUI parked on terminal switch; separate Java PID visible in ps and top')
                보고['network_trace'] = 다리.추적기록
                assert not 다리.ГРЕШКА, 다리.ГРЕШКА
                Пошаљи(b'poweroff\n')
                assert 과정.wait(timeout=15) == 0
                보고['passed'] = True
            고르기.close()
    except Exception as ГРЕШКА:
        보고['error'] = str(ГРЕШКА)
        raise
    finally:
        if 과정 is not None and 과정.poll() is None:
            과정.terminate()
            try:
                과정.wait(timeout=10)
            except subprocess.TimeoutExpired:
                과정.kill()
                과정.wait()
        (Излаз / 'serial.log').write_bytes(기록)
        (Излаз / 'report.json').write_text(json.dumps(보고, ensure_ascii=False, indent=2) + '\n')
    print(json.dumps({키: 보고[키] for 키 in ('passed', 'checks', 'network_scope')}, ensure_ascii=False, indent=2))


if __name__ == '__main__':
    Покрени()
