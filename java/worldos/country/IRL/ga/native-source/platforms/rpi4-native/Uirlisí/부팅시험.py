#!/usr/bin/env python3
"""iarbhír_sonraí raspi4b 부팅, UART ionchur, 재실행, framebuffer 픽셀을 검사한다."""
import hashlib
import json
from pathlib import Path
import selectors
import re
import socket
import subprocess
import tempfile
import time
from Rith_ordú import teilgean_fréamh, Ordú


def Rith_2():
    출력결과 = teilgean_fréamh / 'build/verification'
    출력결과.mkdir(parents=True, exist_ok=True)
    대화기록 = bytearray()
    bailíochtú_tuairisc = {'passed': False, 'machine': 'raspi4b', 'physical_board_tested': False,
              'firmware_boot_tested': False, 'linux_loaded': False}
    with tempfile.TemporaryDirectory(prefix='jkoros-native-') as 작업경로:
        모의제어경로 = Path(작업경로) / 'qmp.sock'
        명령인수 = Ordú() + ['-display', 'none', '-monitor', 'none', '-serial', 'stdio',
                           '-qmp', 'unix:{},server=on,wait=off'.format(모의제어경로),
                           '-vnc', 'unix:{}'.format(Path(작업경로) / 'vnc.sock')]
        bailíochtú_tuairisc['command'] = 명령인수
        Próiseas = subprocess.Popen(명령인수, stdin=subprocess.PIPE, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, bufsize=0)
        roghnóir = selectors.DefaultSelector()
        roghnóir.register(Próiseas.stdout, selectors.EVENT_READ)
        def 표시까지받기(확인표시, OFFSET_VALUE=0, 시간제한=45):
            마감시각 = time.monotonic() + 시간제한
            while 확인표시 not in 대화기록[OFFSET_VALUE:]:
                if time.monotonic() > 마감시각:
                    raise AssertionError('UART timeout: ' + repr(확인표시))
                for 누름값, _ in roghnóir.select(0.2):
                    sonraí_bac = 누름값.fileobj.read(4096)
                    if sonraí_bac:
                        대화기록.extend(sonraí_bac)
                if re.search(rb'(?:^|\n)(?:PANIC:|FAIL |EXCEPTION )', 대화기록):
                    raise AssertionError('kernel failure')
                if Próiseas.poll() is not None:
                    raise AssertionError('QEMU exited: {}'.format(Próiseas.returncode))
        try:
            표시까지받기(b'jkoros-native> ')
            확인표시들 = [b'JAVA AOT PASS', b'C++ POSIX-KOR PASS', b'TASK PASS', b'FRAMEBUFFER PASS',
                       b'ELF64 REJECT PASS', b'EL0 C++ PASS', b'USER PROTECTION PASS', b'EL0 UDP LOOPBACK PASS',
                       '안녕하세요 · 日本語 · العربية · 😀'.encode('utf-8'), b'NATIVE READY']
            for 확인표시 in 확인표시들:
                assert 확인표시 in 대화기록, 확인표시
            # GTK 없는 현재 호스트에서도 VNC로 iarbhír_sonraí GUI를 볼 수 있어야 한다.
            with socket.socket(socket.AF_UNIX) as 화면접속자:
                화면접속자.settimeout(5); 화면접속자.connect(str(Path(작업경로) / 'vnc.sock'))
                def EXACT_VALUE(Méid):
                    tomhas = b''
                    while len(tomhas) < Méid:
                        조각 = 화면접속자.recv(Méid - len(tomhas))
                        if not 조각: raise AssertionError('VNC disconnected')
                        tomhas += 조각
                    return tomhas
                assert EXACT_VALUE(12) == b'RFB 003.008\n'
                화면접속자.sendall(b'RFB 003.008\n')
                assert 1 in EXACT_VALUE(EXACT_VALUE(1)[0]); 화면접속자.sendall(b'\x01')
                assert EXACT_VALUE(4) == b'\x00\x00\x00\x00'; 화면접속자.sendall(b'\x01')
                freastalaí_VALUE = EXACT_VALUE(24)
                assert int.from_bytes(freastalaí_VALUE[:2], 'big') == 640 and int.from_bytes(freastalaí_VALUE[2:4], 'big') == 480
                EXACT_VALUE(int.from_bytes(freastalaí_VALUE[20:24], 'big'))
            # 여러 번 호출해 descriptor 누수, 종료한 task의 재생성도 검증한다.
            for ordú_beart, 확인표시 in [(b'c', b'C++ POSIX-KOR PASS')] * 20 + [(b't', b'TASK PASS')] * 3 + [
                    (b'e', b'ELF DEMO PASS')] * 20 + [(b'n', b'EL0 UDP LOOPBACK PASS')] * 12 + [
                    (b'u', b'USER PROTECTION PASS'),
                    (b'f', 'Tástálacha.txt'.encode('utf-8')), (b'i', b'Java subset + MicroPython; no full OpenJDK/CPython/Swing.')]:
                OFFSET_VALUE = len(대화기록)
                Próiseas.stdin.write(ordú_beart + b'\n')
                Próiseas.stdin.flush()
                표시까지받기(b'jkoros-native> ', OFFSET_VALUE)
                assert 확인표시 in 대화기록[OFFSET_VALUE:], 확인표시
            def blaosc(Líne, 예상결과):
                OFFSET_VALUE = len(대화기록)
                Próiseas.stdin.write(Líne.encode('utf-8') + b'\n'); Próiseas.stdin.flush()
                표시까지받기(b'jkoros-native> ', OFFSET_VALUE)
                응답자료 = bytes(대화기록[OFFSET_VALUE:])
                for Téacs in 예상결과:
                    assert Téacs.encode('utf-8') in 응답자료, (Líne, Téacs, 응답자료)
                return 응답자료
            def iontráil(Líne, leid):
                OFFSET_VALUE = len(대화기록)
                Próiseas.stdin.write(Líne.encode('utf-8') + b'\n'); Próiseas.stdin.flush()
                표시까지받기(leid, OFFSET_VALUE)
                return bytes(대화기록[OFFSET_VALUE:])
            def cuir_in_eagar_VALUE(Ainm, Inneachar_VALUE, Cealaigh_oibríocht=False):
                iontráil('edit ' + Ainm, b'edit> ')
                for Líne in Inneachar_VALUE.splitlines(): iontráil(Líne, b'edit> ')
                if Cealaigh_oibríocht:
                    OFFSET_VALUE = len(대화기록)
                    Próiseas.stdin.write(b'\x03'); Próiseas.stdin.flush()
                    표시까지받기(b'jkoros-native> ', OFFSET_VALUE)
                    assert b'EDIT CANCELLED' in 대화기록[OFFSET_VALUE:]
                else:
                    assert b'SAVED' in iontráil('.', b'jkoros-native> ')
            def uaslódáil_Comhaid(Ainm, sonraí):
                assert len(sonraí) <= 16384
                iontráil('load ' + Ainm, b'hex> ')
                for 순번 in range(0, len(sonraí), 64): iontráil(sonraí[순번:순번+64].hex(), b'hex> ')
                assert b'LOADED' in iontráil('.', b'jkoros-native> ')
            def íoslódáil(Ainm):
                응답자료 = blaosc('hex ' + Ainm, ['HEX BEGIN', 'HEX END'])
                일치 = re.search(rb'HEX BEGIN (\d+)\r?\n(.*?)HEX END', 응답자료, re.S)
                sonraí = bytes.fromhex(''.join(일치.group(2).decode('ascii').split()))
                assert len(sonraí) == int(일치.group(1)); return sonraí
            blaosc('javac -version', ['subset compiler; not OpenJDK', 'exit 0'])
            blaosc('java -version', ['not OpenJDK', 'exit 0'])
            blaosc('javac Hello.java', ['Compiled: Hello.class', 'exit 0'])
            blaosc('java Hello "한글 Argóintí 😀"', ['안녕하세요 · 日本語 · العربية · 😀', 'square=49', '한글 Argóintí 😀', 'exit 0'])
            blaosc('python --version', ['MicroPython 1.24.1', 'exit 0'])
            blaosc('python hello.py', ['squares: [0, 1, 4, 9, 16, 25]', '한글 Comhad', 'exit 0'])
            blaosc('cat python.txt', ['한글 Comhad'])
            # The guest-produced .class must also pass the independent OpenJDK verifier.
            자바클래스 = 출력결과 / 'Hello.class'; 자바클래스.write_bytes(íoslódáil('Hello.class'))
            예상결과 = subprocess.check_output(['java', '-Xverify:all', '-cp', str(출력결과), 'Hello', '한글 Argóintí 😀']).decode('utf-8')
            assert 예상결과.splitlines() == ['안녕하세요 · 日本語 · العربية · 😀', 'square=49', '한글 Argóintí 😀'], 예상결과
            cuir_in_eagar_VALUE('인사.java', 'public class 인사 { public static void main(String[] args) { int VALUE = 7; System.out.println("한글=" + VALUE); } }')
            blaosc('javac 인사.java', ['Compiled: 인사.class', 'exit 0'])
            blaosc('java 인사', ['한글=7', 'exit 0'])
            (출력결과 / '인사.class').write_bytes(íoslódáil('인사.class'))
            assert subprocess.check_output(['java', '-Xverify:all', '-cp', str(출력결과), '인사']).decode().strip() == '한글=7'
            cuir_in_eagar_VALUE('Hello.java', 'broken', Cealaigh_oibríocht=True)
            blaosc('javac Hello.java', ['Compiled:', 'exit 0'])
            cuir_in_eagar_VALUE('Broken.java', 'public class Broken { public static void main(String[] a) { int x = ; } }')
            blaosc('javac Broken.java', ['javac error:', 'exit 1'])
            uaslódáil_Comhaid('Broken.java', b'public class Broken { /*\xc0\xaf*/ }')
            blaosc('javac Broken.java', ['invalid UTF-8', 'exit 1'])
            blaosc('rm Broken.java', [])
            들여온파일 = 출력결과 / 'Imported.java'
            들여온파일.write_text('public class Imported { public static void main(String[] a) { int[] v = new int[3]; v[1] = 81; System.out.println("HOST CLASS 한글 😀"); System.out.println(v[1]); } }', encoding='utf-8')
            subprocess.check_call(['javac', '--release', '8', '-encoding', 'UTF-8', str(들여온파일)])
            uaslódáil_Comhaid('Imported.class', (출력결과 / 'Imported.class').read_bytes())
            blaosc('java Imported', ['HOST CLASS 한글 😀', '81', 'exit 0'])
            blaosc('rm Imported.class', [])
            cuir_in_eagar_VALUE('Loop.java', 'public class Loop { public static void main(String[] a) { while (true) {} } }')
            blaosc('javac Loop.java', ['Compiled:', 'exit 0'])
            응답자료 = blaosc('java Loop', ['exit '])
            assert b'instruction limit' in 응답자료 or b'exit -1004' in 응답자료
            blaosc('rm Loop.java', []); blaosc('rm Loop.class', [])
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
            cuir_in_eagar_VALUE('checks.py', 파이썬검사)
            blaosc('python checks.py', ['PY EXCEPTION OK', 'PY GC UNICODE MPZ CLASS UDP OK', 'exit 0'])
            blaosc('rm checks.py', [])
            cuir_in_eagar_VALUE('helper.py', 'value = 321')
            blaosc("python -c 'import helper; print(helper.value)'", ['321', 'exit 0'])
            blaosc('rm helper.py', [])
            blaosc("python -c 'print(1 // 0)'", ['ZeroDivisionError', 'exit 1'])
            blaosc("python -c 'while True: pass'", ['exit -1004'])
            for 순번 in range(4):
                blaosc('python hello.py', ['한글 Comhad', 'exit 0'])
                blaosc('java Hello', ['square=49', 'exit 0'])
            # Import a normal SDK-built ELF, run it through the same MMU/ABI checks,
            # and reject a malformed file without losing the console.
            uaslódáil_Comhaid('app.elf', (teilgean_fréamh / 'build/user/demo.elf').read_bytes())
            assert íoslódáil('app.elf') == (teilgean_fréamh / 'build/user/demo.elf').read_bytes()
            blaosc('run app.elf', ['EL0 C++', 'exit 0'])
            uaslódáil_Comhaid('app.elf', b'not an ELF')
            blaosc('run app.elf', ['exit -8'])
            blaosc('rm app.elf', [])
            blaosc('run cpp', ['ELF DEMO PASS'])
            # Java framebuffer uses the same EL0 SVC boundary as C++/Python.
            líníocht_cosán = 출력결과 / 'java-framebuffer'; líníocht_cosán.mkdir(exist_ok=True)
            subprocess.check_call(['javac', '--release', '8', '-encoding', 'UTF-8', '-cp', str(teilgean_fréamh / 'dist/jkoros-native-korean.jar'), '-d', str(líníocht_cosán), str(teilgean_fréamh / 'Tástálacha/Java/화면시험.java')])
            uaslódáil_Comhaid('화면시험.class', (líníocht_cosán / '화면시험.class').read_bytes())
            blaosc('java 화면시험', ['scáileán gearrthóg diúltaigh_VALUE', 'JAVA FRAMEBUFFER PASS', 'exit 0'])
            blaosc('rm 화면시험.class', [])
            with socket.socket(socket.AF_UNIX) as cliant:
                cliant.settimeout(10)
                cliant.connect(str(모의제어경로))
                with cliant.makefile('rwb') as sruth_VALUE:
                    인사 = json.loads(sruth_VALUE.readline())
                    def 모의제어접속(Rith, 전달인수=None):
                        Líonra_teachtaireacht = {'execute': Rith}
                        if 전달인수: Líonra_teachtaireacht['arguments'] = 전달인수
                        sruth_VALUE.write((json.dumps(Líonra_teachtaireacht) + '\n').encode())
                        sruth_VALUE.flush()
                        while True:
                            freagair = json.loads(sruth_VALUE.readline())
                            if 'error' in freagair: raise AssertionError(freagair)
                            if 'return' in freagair: return freagair['return']
                    모의제어접속('qmp_capabilities')
                    gearrthóg_scáileáin = 출력결과 / 'framebuffer.ppm'
                    모의제어접속('screendump', {'filename': str(gearrthóg_scáileáin), 'format': 'ppm'})
                    def 예제들(CONAIR, 지점들):
                        with CONAIR.open('rb') as picteilín_comhad:
                            assert picteilín_comhad.readline().strip() == b'P6'
                            assert picteilín_comhad.readline().strip() == b'640 480'
                            assert picteilín_comhad.readline().strip() == b'255'
                            picteilín_sonraí = picteilín_comhad.read()
                        assert len(picteilín_sonraí) == 640 * 480 * 3
                        return [list(picteilín_sonraí[(세로좌표 * 640 + x_chomhordanáid) * 3:(세로좌표 * 640 + x_chomhordanáid) * 3 + 3]) for x_chomhordanáid, 세로좌표 in 지점들]
                    assert 예제들(gearrthóg_scáileáin, [(405, 405)]) == [[86, 52, 18]], 'Java framebuffer SVC did not draw'
                    assert 예제들(gearrthóg_scáileáin, [(475, 315)]) == [[80, 192, 64]], 'EL0 graphics syscall did not draw'
                    def seol(누름값, 확인표시):
                        OFFSET_VALUE = len(대화기록)
                        Próiseas.stdin.write(누름값); Próiseas.stdin.flush()
                        표시까지받기(확인표시, OFFSET_VALUE)
                    seol(b'gui\n', b'GUI READY:')
                    첫화면 = 출력결과 / 'gui-programs.ppm'
                    모의제어접속('screendump', {'filename': str(첫화면), 'format': 'ppm'})
                    모의제어접속('screendump', {'filename': str(출력결과 / 'gui-programs.png'), 'format': 'png'})
                    assert 예제들(첫화면, [(70, 120), (70, 180), (56, 40)]) == [[64, 160, 208], [200, 208, 216], [255, 255, 255]]
                    seol(b'\r', b'GUI ACTION 0 RESULT 0')
                    seol(b'\t', b'GUI FOCUS 1')
                    seol(b'\r', b'GUI ACTION 1 RESULT 0')
                    SECOND_GUI = 출력결과 / 'gui-network.ppm'
                    모의제어접속('screendump', {'filename': str(SECOND_GUI), 'format': 'ppm'})
                    모의제어접속('screendump', {'filename': str(출력결과 / 'gui-network.png'), 'format': 'png'})
                    assert 예제들(SECOND_GUI, [(70, 120), (70, 180)]) == [[200, 208, 216], [64, 160, 208]]
                    seol(b'\t', b'GUI FOCUS 2')
                    seol(b'\r', b'GUI ACTION 2 RESULT 0')
                    seol(b'\t', b'GUI FOCUS 3')
                    seol(b'\r', b'GUI ACTION 3 RESULT 0')
                    모의제어접속('screendump', {'filename': str(출력결과 / 'gui-python.png'), 'format': 'png'})
                    seol(b'q', b'jkoros-native> ')
                    bailíochtú_tuairisc['qemu'] = 인사['QMP']['version']
                    모의제어접속('quit')
            Próiseas.wait(timeout=10)
            # framebuffer 응답뿐 아니라 iarbhír_sonraí scanout 픽셀도 확인한다.
            with gearrthóg_scáileáin.open('rb') as comhad_iontráil:
                assert comhad_iontráil.readline().strip() == b'P6'
                치수 = comhad_iontráil.readline().strip()
                assert 치수 == b'640 480', 치수
                assert comhad_iontráil.readline().strip() == b'255'
                화소들 = comhad_iontráil.read()
            assert len(화소들) == 640 * 480 * 3
            def picteilín(x_chomhordanáid, 세로좌표): return list(화소들[(세로좌표 * 640 + x_chomhordanáid) * 3:(세로좌표 * 640 + x_chomhordanáid) * 3 + 3])
            예제들 = {'background': picteilín(5, 5), 'panel': picteilín(45, 85), 'tile': picteilín(65, 115)}
            assert 예제들 == {'background': [24, 32, 48], 'panel': [226, 232, 239], 'tile': [80, 176, 144]}, 예제들
            bailíochtú_tuairisc.update(passed=True, checks=['Java arithmetic/arrays/UTF-16/64-bit references/EL1',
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
                framebuffer=예제들, kernel_sha256=hashlib.sha256((teilgean_fréamh / 'build/kernel8.img').read_bytes()).hexdigest())
            print('PASS: raspi4b native Java + shell + guest Java tools + MicroPython + ELF64/C++ + UDP loopback + GUI')
        finally:
            if Próiseas.poll() is None:
                Próiseas.terminate()
                try: Próiseas.wait(timeout=5)
                except subprocess.TimeoutExpired:
                    Próiseas.kill(); Próiseas.wait(timeout=5)
            roghnóir.close()
            Próiseas.stdin.close(); Próiseas.stdout.close()
            (출력결과 / 'serial.log').write_bytes(대화기록)
            (출력결과 / 'report.json').write_text(json.dumps(bailíochtú_tuairisc, indent=2) + '\n')


if __name__ == '__main__':
    Rith_2()
