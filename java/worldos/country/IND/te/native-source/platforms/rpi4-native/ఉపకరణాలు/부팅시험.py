#!/usr/bin/env python3
"""వాస్తవ_డేటా raspi4b 부팅, UART ఎగుబడి, 재실행, framebuffer 픽셀을 검사한다."""
import hashlib
import json
from pathlib import Path
import selectors
import re
import socket
import subprocess
import tempfile
import time
from అమలు_చేయి_ఆదేశం import ప్రొజెక్ట్_మూలం, ఆదేశము


def నడుపుము():
    출력결과 = ప్రొజెక్ట్_మూలం / 'build/verification'
    출력결과.mkdir(parents=True, exist_ok=True)
    대화기록 = bytearray()
    నిర్ధారణ_నివేదిక = {'passed': False, 'machine': 'raspi4b', 'physical_board_tested': False,
              'firmware_boot_tested': False, 'linux_loaded': False}
    with tempfile.TemporaryDirectory(prefix='jkoros-native-') as 작업경로:
        모의제어경로 = Path(작업경로) / 'qmp.sock'
        명령인수 = ఆదేశము() + ['-display', 'none', '-monitor', 'none', '-serial', 'stdio',
                           '-qmp', 'unix:{},server=on,wait=off'.format(모의제어경로),
                           '-vnc', 'unix:{}'.format(Path(작업경로) / 'vnc.sock')]
        నిర్ధారణ_నివేదిక['command'] = 명령인수
        క్రమణం = subprocess.Popen(명령인수, stdin=subprocess.PIPE, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, bufsize=0)
        సెలక్టర్ = selectors.DefaultSelector()
        సెలక్టర్.register(క్రమణం.stdout, selectors.EVENT_READ)
        def 표시까지받기(확인표시, ఆఫ్_సెట్_మూల్యం=0, 시간제한=45):
            마감시각 = time.monotonic() + 시간제한
            while 확인표시 not in 대화기록[ఆఫ్_సెట్_మూల్యం:]:
                if time.monotonic() > 마감시각:
                    raise AssertionError('UART timeout: ' + repr(확인표시))
                for 누름값, _ in సెలక్టర్.select(0.2):
                    డేటా_నిరోధించు = 누름값.fileobj.read(4096)
                    if డేటా_నిరోధించు:
                        대화기록.extend(డేటా_నిరోధించు)
                if re.search(rb'(?:^|\n)(?:PANIC:|FAIL |EXCEPTION )', 대화기록):
                    raise AssertionError('kernel failure')
                if క్రమణం.poll() is not None:
                    raise AssertionError('QEMU exited: {}'.format(క్రమణం.returncode))
        try:
            표시까지받기(b'jkoros-native> ')
            확인표시들 = [b'JAVA AOT PASS', b'C++ POSIX-KOR PASS', b'TASK PASS', b'FRAMEBUFFER PASS',
                       b'ELF64 REJECT PASS', b'EL0 C++ PASS', b'USER PROTECTION PASS', b'EL0 UDP LOOPBACK PASS',
                       '안녕하세요 · 日本語 · العربية · 😀'.encode('utf-8'), b'NATIVE READY']
            for 확인표시 in 확인표시들:
                assert 확인표시 in 대화기록, 확인표시
            # GTK 없는 현재 호스트에서도 VNC로 వాస్తవ_డేటా GUI를 볼 수 있어야 한다.
            with socket.socket(socket.AF_UNIX) as 화면접속자:
                화면접속자.settimeout(5); 화면접속자.connect(str(Path(작업경로) / 'vnc.sock'))
                def 정확한값(పరిమాణం):
                    ప్రమాణం = b''
                    while len(ప్రమాణం) < పరిమాణం:
                        조각 = 화면접속자.recv(పరిమాణం - len(ప్రమాణం))
                        if not 조각: raise AssertionError('VNC disconnected')
                        ప్రమాణం += 조각
                    return ప్రమాణం
                assert 정확한값(12) == b'RFB 003.008\n'
                화면접속자.sendall(b'RFB 003.008\n')
                assert 1 in 정확한값(정확한값(1)[0]); 화면접속자.sendall(b'\x01')
                assert 정확한값(4) == b'\x00\x00\x00\x00'; 화면접속자.sendall(b'\x01')
                సర్వర్_మూల్యం = 정확한값(24)
                assert int.from_bytes(సర్వర్_మూల్యం[:2], 'big') == 640 and int.from_bytes(సర్వర్_మూల్యం[2:4], 'big') == 480
                정확한값(int.from_bytes(సర్వర్_మూల్యం[20:24], 'big'))
            # 여러 번 호출해 descriptor 누수, 종료한 task의 재생성도 검증한다.
            for ఆదేశం_బైట్, 확인표시 in [(b'c', b'C++ POSIX-KOR PASS')] * 20 + [(b't', b'TASK PASS')] * 3 + [
                    (b'e', b'ELF DEMO PASS')] * 20 + [(b'n', b'EL0 UDP LOOPBACK PASS')] * 12 + [
                    (b'u', b'USER PROTECTION PASS'),
                    (b'f', '시험.txt'.encode('utf-8')), (b'i', b'Java subset + MicroPython; no full OpenJDK/CPython/Swing.')]:
                ఆఫ్_సెట్_మూల్యం = len(대화기록)
                క్రమణం.stdin.write(ఆదేశం_బైట్ + b'\n')
                క్రమణం.stdin.flush()
                표시까지받기(b'jkoros-native> ', ఆఫ్_సెట్_మూల్యం)
                assert 확인표시 in 대화기록[ఆఫ్_సెట్_మూల్యం:], 확인표시
            def షెల్(పంక్తి, 예상결과):
                ఆఫ్_సెట్_మూల్యం = len(대화기록)
                క్రమణం.stdin.write(పంక్తి.encode('utf-8') + b'\n'); క్రమణం.stdin.flush()
                표시까지받기(b'jkoros-native> ', ఆఫ్_సెట్_మూల్యం)
                응답자료 = bytes(대화기록[ఆఫ్_సెట్_మూల్యం:])
                for పాఠ్యము in 예상결과:
                    assert పాఠ్యము.encode('utf-8') in 응답자료, (పంక్తి, పాఠ్యము, 응답자료)
                return 응답자료
            def ప్రవేశపెట్టు(పంక్తి, ప్రాంప్ట్):
                ఆఫ్_సెట్_మూల్యం = len(대화기록)
                క్రమణం.stdin.write(పంక్తి.encode('utf-8') + b'\n'); క్రమణం.stdin.flush()
                표시까지받기(ప్రాంప్ట్, ఆఫ్_సెట్_మూల్యం)
                return bytes(대화기록[ఆఫ్_సెట్_మూల్యం:])
            def సంకలనంచేయు_మూల్యం(పేరు, విషయం_మూల్యం, రద్దు_ఆపరేషన్=False):
                ప్రవేశపెట్టు('edit ' + పేరు, b'edit> ')
                for పంక్తి in విషయం_మూల్యం.splitlines(): ప్రవేశపెట్టు(పంక్తి, b'edit> ')
                if రద్దు_ఆపరేషన్:
                    ఆఫ్_సెట్_మూల్యం = len(대화기록)
                    క్రమణం.stdin.write(b'\x03'); క్రమణం.stdin.flush()
                    표시까지받기(b'jkoros-native> ', ఆఫ్_సెట్_మూల్యం)
                    assert b'EDIT CANCELLED' in 대화기록[ఆఫ్_సెట్_మూల్యం:]
                else:
                    assert b'SAVED' in ప్రవేశపెట్టు('.', b'jkoros-native> ')
            def అప్_లోడ్_ఫైల్_లు(పేరు, డేటా):
                assert len(డేటా) <= 16384
                ప్రవేశపెట్టు('load ' + పేరు, b'hex> ')
                for 순번 in range(0, len(డేటా), 64): ప్రవేశపెట్టు(డేటా[순번:순번+64].hex(), b'hex> ')
                assert b'LOADED' in ప్రవేశపెట్టు('.', b'jkoros-native> ')
            def దిగుమతి(పేరు):
                응답자료 = షెల్('hex ' + పేరు, ['HEX BEGIN', 'HEX END'])
                일치 = re.search(rb'HEX BEGIN (\d+)\r?\n(.*?)HEX END', 응답자료, re.S)
                డేటా = bytes.fromhex(''.join(일치.group(2).decode('ascii').split()))
                assert len(డేటా) == int(일치.group(1)); return డేటా
            షెల్('javac -version', ['subset compiler; not OpenJDK', 'exit 0'])
            షెల్('java -version', ['not OpenJDK', 'exit 0'])
            షెల్('javac Hello.java', ['Compiled: Hello.class', 'exit 0'])
            షెల్('java Hello "한글 వాదనలు 😀"', ['안녕하세요 · 日本語 · العربية · 😀', 'square=49', '한글 వాదనలు 😀', 'exit 0'])
            షెల్('python --version', ['MicroPython 1.24.1', 'exit 0'])
            షెల్('python hello.py', ['squares: [0, 1, 4, 9, 16, 25]', '한글 దస్త్రం', 'exit 0'])
            షెల్('cat python.txt', ['한글 దస్త్రం'])
            # The guest-produced .class must also pass the independent OpenJDK verifier.
            자바클래스 = 출력결과 / 'Hello.class'; 자바클래스.write_bytes(దిగుమతి('Hello.class'))
            예상결과 = subprocess.check_output(['java', '-Xverify:all', '-cp', str(출력결과), 'Hello', '한글 వాదనలు 😀']).decode('utf-8')
            assert 예상결과.splitlines() == ['안녕하세요 · 日本語 · العربية · 😀', 'square=49', '한글 వాదనలు 😀'], 예상결과
            సంకలనంచేయు_మూల్యం('인사.java', 'public class 인사 { public static void main(String[] args) { int మూల్యం = 7; System.out.println("한글=" + మూల్యం); } }')
            షెల్('javac 인사.java', ['Compiled: 인사.class', 'exit 0'])
            షెల్('java 인사', ['한글=7', 'exit 0'])
            (출력결과 / '인사.class').write_bytes(దిగుమతి('인사.class'))
            assert subprocess.check_output(['java', '-Xverify:all', '-cp', str(출력결과), '인사']).decode().strip() == '한글=7'
            సంకలనంచేయు_మూల్యం('Hello.java', 'broken', రద్దు_ఆపరేషన్=True)
            షెల్('javac Hello.java', ['Compiled:', 'exit 0'])
            సంకలనంచేయు_మూల్యం('Broken.java', 'public class Broken { public static void main(String[] a) { int x = ; } }')
            షెల్('javac Broken.java', ['javac error:', 'exit 1'])
            అప్_లోడ్_ఫైల్_లు('Broken.java', b'public class Broken { /*\xc0\xaf*/ }')
            షెల్('javac Broken.java', ['invalid UTF-8', 'exit 1'])
            షెల్('rm Broken.java', [])
            들여온파일 = 출력결과 / 'Imported.java'
            들여온파일.write_text('public class Imported { public static void main(String[] a) { int[] v = new int[3]; v[1] = 81; System.out.println("HOST CLASS 한글 😀"); System.out.println(v[1]); } }', encoding='utf-8')
            subprocess.check_call(['javac', '--release', '8', '-encoding', 'UTF-8', str(들여온파일)])
            అప్_లోడ్_ఫైల్_లు('Imported.class', (출력결과 / 'Imported.class').read_bytes())
            షెల్('java Imported', ['HOST CLASS 한글 😀', '81', 'exit 0'])
            షెల్('rm Imported.class', [])
            సంకలనంచేయు_మూల్యం('Loop.java', 'public class Loop { public static void main(String[] a) { while (true) {} } }')
            షెల్('javac Loop.java', ['Compiled:', 'exit 0'])
            응답자료 = షెల్('java Loop', ['exit '])
            assert b'instruction limit' in 응답자료 or b'exit -1004' in 응답자료
            షెల్('rm Loop.java', []); షెల్('rm Loop.class', [])
            # CPython-independent Python runtime: Unicode, big integers, closures/classes,
            # GC roots, file imports, exceptions and UDP queues are exercised in the guest.
            파이썬검사 = """import gc, jkoros
assert len('한글😀') == 3
assert 2**100 == 1267650600228229401496703205376
class Counter:
    def __init__(self, n): self.n = n
    def value(self): return self.n + 1
keep = Counter(41)
for i in range(300):
    garbage = [str(j) for j in range(80)]
    gc.collect()
assert keep.value() == 42
try:
    1 // 0
except ZeroDivisionError:
    print('PY EXCEPTION OK')
a = jkoros.udp_open(9401)
b = jkoros.udp_open(9402)
assert jkoros.udp_send(a, 9402, b'udp-python') == 10
assert jkoros.udp_recv(b) == (b'udp-python', 9401)
try:
    jkoros.udp_recv(b)
except OSError as e:
    assert e.args[0] == 11
jkoros.udp_close(a)
jkoros.udp_close(b)
print('PY GC UNICODE MPZ CLASS UDP OK')
"""
            సంకలనంచేయు_మూల్యం('checks.py', 파이썬검사)
            షెల్('python checks.py', ['PY EXCEPTION OK', 'PY GC UNICODE MPZ CLASS UDP OK', 'exit 0'])
            షెల్('rm checks.py', [])
            సంకలనంచేయు_మూల్యం('helper.py', 'value = 321')
            షెల్("python -c 'import helper; print(helper.value)'", ['321', 'exit 0'])
            షెల్('rm helper.py', [])
            షెల్("python -c 'print(1 // 0)'", ['ZeroDivisionError', 'exit 1'])
            షెల్("python -c 'while True: pass'", ['exit -1004'])
            for 순번 in range(4):
                షెల్('python hello.py', ['한글 దస్త్రం', 'exit 0'])
                షెల్('java Hello', ['square=49', 'exit 0'])
            # Import a normal SDK-built ELF, run it through the same MMU/ABI checks,
            # and reject a malformed file without losing the console.
            అప్_లోడ్_ఫైల్_లు('app.elf', (ప్రొజెక్ట్_మూలం / 'build/user/demo.elf').read_bytes())
            assert దిగుమతి('app.elf') == (ప్రొజెక్ట్_మూలం / 'build/user/demo.elf').read_bytes()
            షెల్('run app.elf', ['EL0 C++', 'exit 0'])
            అప్_లోడ్_ఫైల్_లు('app.elf', b'not an ELF')
            షెల్('run app.elf', ['exit -8'])
            షెల్('rm app.elf', [])
            షెల్('run cpp', ['ELF DEMO PASS'])
            # Java framebuffer uses the same EL0 SVC boundary as C++/Python.
            రేఖాచిత్రణ_పథం = 출력결과 / 'java-framebuffer'; రేఖాచిత్రణ_పథం.mkdir(exist_ok=True)
            subprocess.check_call(['javac', '--release', '8', '-encoding', 'UTF-8', '-cp', str(ప్రొజెక్ట్_మూలం / 'dist/jkoros-native-korean.jar'), '-d', str(రేఖాచిత్రణ_పథం), str(ప్రొజెక్ట్_మూలం / '시험/జావా/화면시험.java')])
            అప్_లోడ్_ఫైల్_లు('화면시험.class', (రేఖాచిత్రణ_పథం / '화면시험.class').read_bytes())
            షెల్('java 화면시험', ['తెర క్లిప్ తిరస్కరించు_మూల్యం', 'JAVA FRAMEBUFFER PASS', 'exit 0'])
            షెల్('rm 화면시험.class', [])
            with socket.socket(socket.AF_UNIX) as క్లయింట్:
                క్లయింట్.settimeout(10)
                క్లయింట్.connect(str(모의제어경로))
                with క్లయింట్.makefile('rwb') as ధార_మూల్యం:
                    인사 = json.loads(ధార_మూల్యం.readline())
                    def 모의제어접속(అమలుపరుచు, 전달인수=None):
                        నెట్_వర్క్_సందేశం = {'execute': అమలుపరుచు}
                        if 전달인수: నెట్_వర్క్_సందేశం['arguments'] = 전달인수
                        ధార_మూల్యం.write((json.dumps(నెట్_వర్క్_సందేశం) + '\n').encode())
                        ధార_మూల్యం.flush()
                        while True:
                            ప్రత్యుత్తరం_ఇవ్వు = json.loads(ధార_మూల్యం.readline())
                            if 'error' in ప్రత్యుత్తరం_ఇవ్వు: raise AssertionError(ప్రత్యుత్తరం_ఇవ్వు)
                            if 'return' in ప్రత్యుత్తరం_ఇవ్వు: return ప్రత్యుత్తరం_ఇవ్వు['return']
                    모의제어접속('qmp_capabilities')
                    స్క్రీన్_షాట్ = 출력결과 / 'framebuffer.ppm'
                    모의제어접속('screendump', {'filename': str(స్క్రీన్_షాట్), 'format': 'ppm'})
                    def 예제들(పాత్, 지점들):
                        with పాత్.open('rb') as పెల్_ఫైలు:
                            assert పెల్_ఫైలు.readline().strip() == b'P6'
                            assert పెల్_ఫైలు.readline().strip() == b'640 480'
                            assert పెల్_ఫైలు.readline().strip() == b'255'
                            పెల్_డేటా = పెల్_ఫైలు.read()
                        assert len(పెల్_డేటా) == 640 * 480 * 3
                        return [list(పెల్_డేటా[(Y_బటన్_సమన్వయపరుచు * 640 + x_నిర్దేశాంకం) * 3:(Y_బటన్_సమన్వయపరుచు * 640 + x_నిర్దేశాంకం) * 3 + 3]) for x_నిర్దేశాంకం, Y_బటన్_సమన్వయపరుచు in 지점들]
                    assert 예제들(స్క్రీన్_షాట్, [(405, 405)]) == [[86, 52, 18]], 'Java framebuffer SVC did not draw'
                    assert 예제들(స్క్రీన్_షాట్, [(475, 315)]) == [[80, 192, 64]], 'EL0 graphics syscall did not draw'
                    def పంపు(누름값, 확인표시):
                        ఆఫ్_సెట్_మూల్యం = len(대화기록)
                        క్రమణం.stdin.write(누름값); క్రమణం.stdin.flush()
                        표시까지받기(확인표시, ఆఫ్_సెట్_మూల్యం)
                    పంపు(b'gui\n', b'GUI READY:')
                    첫화면 = 출력결과 / 'gui-programs.ppm'
                    모의제어접속('screendump', {'filename': str(첫화면), 'format': 'ppm'})
                    모의제어접속('screendump', {'filename': str(출력결과 / 'gui-programs.png'), 'format': 'png'})
                    assert 예제들(첫화면, [(70, 120), (70, 180), (56, 40)]) == [[64, 160, 208], [200, 208, 216], [255, 255, 255]]
                    పంపు(b'\r', b'GUI ACTION 0 RESULT 0')
                    పంపు(b'\t', b'GUI FOCUS 1')
                    పంపు(b'\r', b'GUI ACTION 1 RESULT 0')
                    둘째화면 = 출력결과 / 'gui-network.ppm'
                    모의제어접속('screendump', {'filename': str(둘째화면), 'format': 'ppm'})
                    모의제어접속('screendump', {'filename': str(출력결과 / 'gui-network.png'), 'format': 'png'})
                    assert 예제들(둘째화면, [(70, 120), (70, 180)]) == [[200, 208, 216], [64, 160, 208]]
                    పంపు(b'\t', b'GUI FOCUS 2')
                    పంపు(b'\r', b'GUI ACTION 2 RESULT 0')
                    పంపు(b'\t', b'GUI FOCUS 3')
                    పంపు(b'\r', b'GUI ACTION 3 RESULT 0')
                    모의제어접속('screendump', {'filename': str(출력결과 / 'gui-python.png'), 'format': 'png'})
                    పంపు(b'q', b'jkoros-native> ')
                    నిర్ధారణ_నివేదిక['qemu'] = 인사['QMP']['version']
                    모의제어접속('quit')
            క్రమణం.wait(timeout=10)
            # framebuffer 응답뿐 아니라 వాస్తవ_డేటా scanout 픽셀도 확인한다.
            with స్క్రీన్_షాట్.open('rb') as ఫైలు_ప్రవేశం:
                assert ఫైలు_ప్రవేశం.readline().strip() == b'P6'
                치수 = ఫైలు_ప్రవేశం.readline().strip()
                assert 치수 == b'640 480', 치수
                assert ఫైలు_ప్రవేశం.readline().strip() == b'255'
                화소들 = ఫైలు_ప్రవేశం.read()
            assert len(화소들) == 640 * 480 * 3
            def పెల్(x_నిర్దేశాంకం, Y_బటన్_సమన్వయపరుచు): return list(화소들[(Y_బటన్_సమన్వయపరుచు * 640 + x_నిర్దేశాంకం) * 3:(Y_బటన్_సమన్వయపరుచు * 640 + x_నిర్దేశాంకం) * 3 + 3])
            예제들 = {'background': పెల్(5, 5), 'panel': పెల్(45, 85), 'tile': పెల్(65, 115)}
            assert 예제들 == {'background': [24, 32, 48], 'panel': [226, 232, 239], 'tile': [80, 176, 144]}, 예제들
            నిర్ధారణ_నివేదిక.update(passed=True, checks=['Java arithmetic/arrays/UTF-16/64-bit references/EL1',
                'UTF-8 Korean/Japanese/Arabic/emoji UART', 'C++ direct RAM file API (21 runs)',
                'cooperative independent stacks (4 runs)', 'line shell/UTF-8/quotes/edit/cancel/hex upload/download',
                'guest Java compiler/JVM and OpenJDK two-way class verification',
                'Korean Java framebuffer library bounds and actual scanout pixels',
                'Korean Java identifiers, UTF-8 validation, malformed source and bounded execution',
                'MicroPython GC/classes/Unicode/MPZ/imports/exceptions/files/UDP and timeout recovery',
                'load and run custom ELF with malformed image rejection', 'RGB32 framebuffer pixels',
                'ELF64 rejection fixtures: 22', 'EL0 C++ constructors/RAII/FP/files/heap/pointer validation',
                'kernel/text/MMIO/guard/NX/privileged instruction protection', 'timer terminates EL0 infinite loop',
                'repeated EL0 program exit closes leaked descriptors', 'UDP loopback payload/peer/reply/truncation/queue/zero datagram/errors/cleanup',
                'GUI focus/keyboard activation/C++/UDP/Java/MicroPython launch/exit and framebuffer pixels'],
                vnc='RFB 3.8 / 640x480 / UART input',
                framebuffer=예제들, kernel_sha256=hashlib.sha256((ప్రొజెక్ట్_మూలం / 'build/kernel8.img').read_bytes()).hexdigest())
            print('PASS: raspi4b native Java + shell + guest Java tools + MicroPython + ELF64/C++ + UDP loopback + GUI')
        finally:
            if క్రమణం.poll() is None:
                క్రమణం.terminate()
                try: క్రమణం.wait(timeout=5)
                except subprocess.TimeoutExpired:
                    క్రమణం.kill(); క్రమణం.wait(timeout=5)
            సెలక్టర్.close()
            క్రమణం.stdin.close(); క్రమణం.stdout.close()
            (출력결과 / 'serial.log').write_bytes(대화기록)
            (출력결과 / 'report.json').write_text(json.dumps(నిర్ధారణ_నివేదిక, indent=2) + '\n')


if __name__ == '__main__':
    నడుపుము()
