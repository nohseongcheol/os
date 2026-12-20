#!/usr/bin/env python3
"""werkelijk_gegevens raspi4b machineopstart, UART invoer_WAARDE, 재실행, framebuffer 픽셀을 검사한다."""
import hashlib
import json
from pathlib import Path
import selectors
import re
import socket
import subprocess
import tempfile
import time
from Uitvoeren_opdracht import Taken_wortel, opdracht


def starten():
    uitvoer = Taken_wortel / 'build/verification'
    uitvoer.mkdir(parents=True, exist_ok=True)
    transcriptie = bytearray()
    validatie_Rapport = {'passed': False, 'machine': 'raspi4b', 'physical_board_tested': False,
              'firmware_boot_tested': False, 'linux_loaded': False}
    with tempfile.TemporaryDirectory(prefix='jkoros-native-') as werkpad:
        padNaarQMP = Path(werkpad) / 'qmp.sock'
        opdrachtargumenten = opdracht() + ['-display', 'none', '-monitor', 'none', '-serial', 'stdio',
                           '-qmp', 'unix:{},server=on,wait=off'.format(padNaarQMP),
                           '-vnc', 'unix:{}'.format(Path(werkpad) / 'vnc.sock')]
        validatie_Rapport['command'] = opdrachtargumenten
        Proces = subprocess.Popen(opdrachtargumenten, stdin=subprocess.PIPE, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, bufsize=0)
        selector = selectors.DefaultSelector()
        selector.register(Proces.stdout, selectors.EVENT_READ)
        def ontvangTot(markering, VERSCHUIVING_WAARDE=0, uitvoerbewerking_TIMEOUT=45):
            deadline_TIJD = time.monotonic() + uitvoerbewerking_TIMEOUT
            while markering not in transcriptie[VERSCHUIVING_WAARDE:]:
                if time.monotonic() > deadline_TIJD:
                    raise AssertionError('UART timeout: ' + repr(markering))
                for ingedrukteWaarde, _ in selector.select(0.2):
                    gegevensblok = ingedrukteWaarde.fileobj.read(4096)
                    if gegevensblok:
                        transcriptie.extend(gegevensblok)
                if re.search(rb'(?:^|\n)(?:PANIC:|FAIL |EXCEPTION )', transcriptie):
                    raise AssertionError('kernel failure')
                if Proces.poll() is not None:
                    raise AssertionError('QEMU exited: {}'.format(Proces.returncode))
        try:
            ontvangTot(b'jkoros-native> ')
            markeringen = [b'JAVA AOT PASS', b'C++ POSIX-KOR PASS', b'TASK PASS', b'FRAMEBUFFER PASS',
                       b'ELF64 REJECT PASS', b'EL0 C++ PASS', b'USER PROTECTION PASS', b'EL0 UDP LOOPBACK PASS',
                       '안녕하세요 · 日本語 · العربية · 😀'.encode('utf-8'), b'NATIVE READY']
            for markering in markeringen:
                assert markering in transcriptie, markering
            # GTK 없는 actueel_item 호스트에서도 VNC로 werkelijk_gegevens GUI를 볼 nummer 있어야 한다.
            with socket.socket(socket.AF_UNIX) as scherm_client:
                scherm_client.settimeout(5); scherm_client.connect(str(Path(werkpad) / 'vnc.sock'))
                def GELIJK_WAARDE(Grootte):
                    resultaat = b''
                    while len(resultaat) < Grootte:
                        fragmentwaarde = scherm_client.recv(Grootte - len(resultaat))
                        if not fragmentwaarde: raise AssertionError('VNC disconnected')
                        resultaat += fragmentwaarde
                    return resultaat
                assert GELIJK_WAARDE(12) == b'RFB 003.008\n'
                scherm_client.sendall(b'RFB 003.008\n')
                assert 1 in GELIJK_WAARDE(GELIJK_WAARDE(1)[0]); scherm_client.sendall(b'\x01')
                assert GELIJK_WAARDE(4) == b'\x00\x00\x00\x00'; scherm_client.sendall(b'\x01')
                server_WAARDE = GELIJK_WAARDE(24)
                assert int.from_bytes(server_WAARDE[:2], 'big') == 640 and int.from_bytes(server_WAARDE[2:4], 'big') == 480
                GELIJK_WAARDE(int.from_bytes(server_WAARDE[20:24], 'big'))
            # 여러 번 호출해 descriptor 누수, 종료한 task의 재생성도 검증한다.
            for opdracht_byte, markering in [(b'c', b'C++ POSIX-KOR PASS')] * 20 + [(b't', b'TASK PASS')] * 3 + [
                    (b'e', b'ELF DEMO PASS')] * 20 + [(b'n', b'EL0 UDP LOOPBACK PASS')] * 12 + [
                    (b'u', b'USER PROTECTION PASS'),
                    (b'f', 'tests.txt'.encode('utf-8')), (b'i', b'Java subset + MicroPython; no full OpenJDK/CPython/Swing.')]:
                VERSCHUIVING_WAARDE = len(transcriptie)
                Proces.stdin.write(opdracht_byte + b'\n')
                Proces.stdin.flush()
                ontvangTot(b'jkoros-native> ', VERSCHUIVING_WAARDE)
                assert markering in transcriptie[VERSCHUIVING_WAARDE:], markering
            def Shell(invoerregel, verwacht):
                VERSCHUIVING_WAARDE = len(transcriptie)
                Proces.stdin.write(invoerregel.encode('utf-8') + b'\n'); Proces.stdin.flush()
                ontvangTot(b'jkoros-native> ', VERSCHUIVING_WAARDE)
                reactie_1262b476 = bytes(transcriptie[VERSCHUIVING_WAARDE:])
                for tekst in verwacht:
                    assert tekst.encode('utf-8') in reactie_1262b476, (invoerregel, tekst, reactie_1262b476)
                return reactie_1262b476
            def invoeren(invoerregel, prompt):
                VERSCHUIVING_WAARDE = len(transcriptie)
                Proces.stdin.write(invoerregel.encode('utf-8') + b'\n'); Proces.stdin.flush()
                ontvangTot(prompt, VERSCHUIVING_WAARDE)
                return bytes(transcriptie[VERSCHUIVING_WAARDE:])
            def Bewerk_WAARDE(Naam, Inhoud_WAARDE, Annuleren_operatie=False):
                invoeren('edit ' + Naam, b'edit> ')
                for invoerregel in Inhoud_WAARDE.splitlines(): invoeren(invoerregel, b'edit> ')
                if Annuleren_operatie:
                    VERSCHUIVING_WAARDE = len(transcriptie)
                    Proces.stdin.write(b'\x03'); Proces.stdin.flush()
                    ontvangTot(b'jkoros-native> ', VERSCHUIVING_WAARDE)
                    assert b'EDIT CANCELLED' in transcriptie[VERSCHUIVING_WAARDE:]
                else:
                    assert b'SAVED' in invoeren('.', b'jkoros-native> ')
            def Upload_Files(Naam, gegevens):
                assert len(gegevens) <= 16384
                invoeren('load ' + Naam, b'hex> ')
                for rangindex in range(0, len(gegevens), 64): invoeren(gegevens[rangindex:rangindex+64].hex(), b'hex> ')
                assert b'LOADED' in invoeren('.', b'jkoros-native> ')
            def download(Naam):
                reactie_1262b476 = Shell('hex ' + Naam, ['HEX BEGIN', 'HEX END'])
                isGelijk = re.search(rb'HEX BEGIN (\d+)\r?\n(.*?)HEX END', reactie_1262b476, re.S)
                gegevens = bytes.fromhex(''.join(isGelijk.group(2).decode('ascii').split()))
                assert len(gegevens) == int(isGelijk.group(1)); return gegevens
            Shell('javac -version', ['subset compiler; not OpenJDK', 'exit 0'])
            Shell('java -version', ['not OpenJDK', 'exit 0'])
            Shell('javac Hello.java', ['Compiled: Hello.class', 'exit 0'])
            Shell('java Hello "한글 argumenten 😀"', ['안녕하세요 · 日本語 · العربية · 😀', 'square=49', '한글 argumenten 😀', 'exit 0'])
            Shell('python --version', ['MicroPython 1.24.1', 'exit 0'])
            Shell('python hello.py', ['squares: [0, 1, 4, 9, 16, 25]', '한글 bestand', 'exit 0'])
            Shell('cat python.txt', ['한글 bestand'])
            # The guest-produced .class must also pass the independent OpenJDK verifier.
            JavaKlasse = uitvoer / 'Hello.class'; JavaKlasse.write_bytes(download('Hello.class'))
            verwacht = subprocess.check_output(['java', '-Xverify:all', '-cp', str(uitvoer), 'Hello', '한글 argumenten 😀']).decode('utf-8')
            assert verwacht.splitlines() == ['안녕하세요 · 日本語 · العربية · 😀', 'square=49', '한글 argumenten 😀'], verwacht
            Bewerk_WAARDE('Begroeting.java', 'public class Begroeting { public static void main(String[] args) { int WAARDE = 7; System.out.println("한글=" + WAARDE); } }')
            Shell('javac Begroeting.java', ['Compiled: Begroeting.class', 'exit 0'])
            Shell('java Begroeting', ['한글=7', 'exit 0'])
            (uitvoer / 'Begroeting.class').write_bytes(download('Begroeting.class'))
            assert subprocess.check_output(['java', '-Xverify:all', '-cp', str(uitvoer), 'Begroeting']).decode().strip() == '한글=7'
            Bewerk_WAARDE('Hello.java', 'broken', Annuleren_operatie=True)
            Shell('javac Hello.java', ['Compiled:', 'exit 0'])
            Bewerk_WAARDE('Broken.java', 'public class Broken { public static void main(String[] a) { int x = ; } }')
            Shell('javac Broken.java', ['javac error:', 'exit 1'])
            Upload_Files('Broken.java', b'public class Broken { /*\xc0\xaf*/ }')
            Shell('javac Broken.java', ['invalid UTF-8', 'exit 1'])
            Shell('rm Broken.java', [])
            geïmporteerd = uitvoer / 'Imported.java'
            geïmporteerd.write_text('public class Imported { public static void main(String[] a) { int[] v = new int[3]; v[1] = 81; System.out.println("HOST CLASS 한글 😀"); System.out.println(v[1]); } }', encoding='utf-8')
            subprocess.check_call(['javac', '--release', '8', '-encoding', 'UTF-8', str(geïmporteerd)])
            Upload_Files('Imported.class', (uitvoer / 'Imported.class').read_bytes())
            Shell('java Imported', ['HOST CLASS 한글 😀', '81', 'exit 0'])
            Shell('rm Imported.class', [])
            Bewerk_WAARDE('Loop.java', 'public class Loop { public static void main(String[] a) { while (true) {} } }')
            Shell('javac Loop.java', ['Compiled:', 'exit 0'])
            reactie_1262b476 = Shell('java Loop', ['exit '])
            assert b'instruction limit' in reactie_1262b476 or b'exit -1004' in reactie_1262b476
            Shell('rm Loop.java', []); Shell('rm Loop.class', [])
            # CPython-independent Python runtime: Unicode, big integers, closures/classes,
            # GC roots, file imports, exceptions and UDP queues are exercised in the guest.
            PythonControles = """import gc, jkoros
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
            Bewerk_WAARDE('checks.py', PythonControles)
            Shell('python checks.py', ['PY EXCEPTION OK', 'PY GC UNICODE MPZ CLASS UDP OK', 'exit 0'])
            Shell('rm checks.py', [])
            Bewerk_WAARDE('helper.py', 'value = 321')
            Shell("python -c 'import helper; print(helper.value)'", ['321', 'exit 0'])
            Shell('rm helper.py', [])
            Shell("python -c 'print(1 // 0)'", ['ZeroDivisionError', 'exit 1'])
            Shell("python -c 'while True: pass'", ['exit -1004'])
            for rangindex in range(4):
                Shell('python hello.py', ['한글 bestand', 'exit 0'])
                Shell('java Hello', ['square=49', 'exit 0'])
            # Import a normal SDK-built ELF, run it through the same MMU/ABI checks,
            # and reject a malformed file without losing the console.
            Upload_Files('app.elf', (Taken_wortel / 'build/user/demo.elf').read_bytes())
            assert download('app.elf') == (Taken_wortel / 'build/user/demo.elf').read_bytes()
            Shell('run app.elf', ['EL0 C++', 'exit 0'])
            Upload_Files('app.elf', b'not an ELF')
            Shell('run app.elf', ['exit -8'])
            Shell('rm app.elf', [])
            Shell('run cpp', ['ELF DEMO PASS'])
            # Java framebuffer uses the same EL0 SVC boundary as C++/Python.
            tekening_pad = uitvoer / 'java-framebuffer'; tekening_pad.mkdir(exist_ok=True)
            subprocess.check_call(['javac', '--release', '8', '-encoding', 'UTF-8', '-cp', str(Taken_wortel / 'dist/jkoros-native-korean.jar'), '-d', str(tekening_pad), str(Taken_wortel / 'tests/Javataal/test_scherm.java')])
            Upload_Files('test_scherm.class', (tekening_pad / 'test_scherm.class').read_bytes())
            Shell('java test_scherm', ['scherm clip weigeren_WAARDE', 'JAVA FRAMEBUFFER PASS', 'exit 0'])
            Shell('rm test_scherm.class', [])
            with socket.socket(socket.AF_UNIX) as client:
                client.settimeout(10)
                client.connect(str(padNaarQMP))
                with client.makefile('rwb') as Stream_WAARDE:
                    Begroeting = json.loads(Stream_WAARDE.readline())
                    def nagebootsteBesturingsverbinding(Uitvoeren, doorgestuurdArgument=None):
                        net_e_mail = {'execute': Uitvoeren}
                        if doorgestuurdArgument: net_e_mail['arguments'] = doorgestuurdArgument
                        Stream_WAARDE.write((json.dumps(net_e_mail) + '\n').encode())
                        Stream_WAARDE.flush()
                        while True:
                            reactie = json.loads(Stream_WAARDE.readline())
                            if 'error' in reactie: raise AssertionError(reactie)
                            if 'return' in reactie: return reactie['return']
                    nagebootsteBesturingsverbinding('qmp_capabilities')
                    schermopname = uitvoer / 'framebuffer.ppm'
                    nagebootsteBesturingsverbinding('screendump', {'filename': str(schermopname), 'format': 'ppm'})
                    def voorbeeldvermeldingen(pad, trajectpunten):
                        with pad.open('rb') as pixel_Bestand:
                            assert pixel_Bestand.readline().strip() == b'P6'
                            assert pixel_Bestand.readline().strip() == b'640 480'
                            assert pixel_Bestand.readline().strip() == b'255'
                            pixel_gegevens = pixel_Bestand.read()
                        assert len(pixel_gegevens) == 640 * 480 * 3
                        return [list(pixel_gegevens[(Y_coördinaat * 640 + x_coördinaat) * 3:(Y_coördinaat * 640 + x_coördinaat) * 3 + 3]) for x_coördinaat, Y_coördinaat in trajectpunten]
                    assert voorbeeldvermeldingen(schermopname, [(405, 405)]) == [[86, 52, 18]], 'Java framebuffer SVC did not draw'
                    assert voorbeeldvermeldingen(schermopname, [(475, 315)]) == [[80, 192, 64]], 'EL0 graphics syscall did not draw'
                    def e_mailen(ingedrukteWaarde, markering):
                        VERSCHUIVING_WAARDE = len(transcriptie)
                        Proces.stdin.write(ingedrukteWaarde); Proces.stdin.flush()
                        ontvangTot(markering, VERSCHUIVING_WAARDE)
                    e_mailen(b'gui\n', b'GUI READY:')
                    eersteGrafischeOmgeving = uitvoer / 'gui-programs.ppm'
                    nagebootsteBesturingsverbinding('screendump', {'filename': str(eersteGrafischeOmgeving), 'format': 'ppm'})
                    nagebootsteBesturingsverbinding('screendump', {'filename': str(uitvoer / 'gui-programs.png'), 'format': 'png'})
                    assert voorbeeldvermeldingen(eersteGrafischeOmgeving, [(70, 120), (70, 180), (56, 40)]) == [[64, 160, 208], [200, 208, 216], [255, 255, 255]]
                    e_mailen(b'\r', b'GUI ACTION 0 RESULT 0')
                    e_mailen(b'\t', b'GUI FOCUS 1')
                    e_mailen(b'\r', b'GUI ACTION 1 RESULT 0')
                    SECONDE_GUI = uitvoer / 'gui-network.ppm'
                    nagebootsteBesturingsverbinding('screendump', {'filename': str(SECONDE_GUI), 'format': 'ppm'})
                    nagebootsteBesturingsverbinding('screendump', {'filename': str(uitvoer / 'gui-network.png'), 'format': 'png'})
                    assert voorbeeldvermeldingen(SECONDE_GUI, [(70, 120), (70, 180)]) == [[200, 208, 216], [64, 160, 208]]
                    e_mailen(b'\t', b'GUI FOCUS 2')
                    e_mailen(b'\r', b'GUI ACTION 2 RESULT 0')
                    e_mailen(b'\t', b'GUI FOCUS 3')
                    e_mailen(b'\r', b'GUI ACTION 3 RESULT 0')
                    nagebootsteBesturingsverbinding('screendump', {'filename': str(uitvoer / 'gui-python.png'), 'format': 'png'})
                    e_mailen(b'q', b'jkoros-native> ')
                    validatie_Rapport['qemu'] = Begroeting['QMP']['version']
                    nagebootsteBesturingsverbinding('quit')
            Proces.wait(timeout=10)
            # framebuffer 응답뿐 아니라 werkelijk_gegevens scanout 픽셀도 확인한다.
            with schermopname.open('rb') as Bestand_invoer:
                assert Bestand_invoer.readline().strip() == b'P6'
                afmetingenwaarde = Bestand_invoer.readline().strip()
                assert afmetingenwaarde == b'640 480', afmetingenwaarde
                assert Bestand_invoer.readline().strip() == b'255'
                pixellijst = Bestand_invoer.read()
            assert len(pixellijst) == 640 * 480 * 3
            def pixel(x_coördinaat, Y_coördinaat): return list(pixellijst[(Y_coördinaat * 640 + x_coördinaat) * 3:(Y_coördinaat * 640 + x_coördinaat) * 3 + 3])
            voorbeeldvermeldingen = {'background': pixel(5, 5), 'panel': pixel(45, 85), 'tile': pixel(65, 115)}
            assert voorbeeldvermeldingen == {'background': [24, 32, 48], 'panel': [226, 232, 239], 'tile': [80, 176, 144]}, voorbeeldvermeldingen
            validatie_Rapport.update(passed=True, checks=['Java arithmetic/arrays/UTF-16/64-bit references/EL1',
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
                framebuffer=voorbeeldvermeldingen, kernel_sha256=hashlib.sha256((Taken_wortel / 'build/kernel8.img').read_bytes()).hexdigest())
            print('PASS: raspi4b native Java + shell + guest Java tools + MicroPython + ELF64/C++ + UDP loopback + GUI')
        finally:
            if Proces.poll() is None:
                Proces.terminate()
                try: Proces.wait(timeout=5)
                except subprocess.TimeoutExpired:
                    Proces.kill(); Proces.wait(timeout=5)
            selector.close()
            Proces.stdin.close(); Proces.stdout.close()
            (uitvoer / 'serial.log').write_bytes(transcriptie)
            (uitvoer / 'report.json').write_text(json.dumps(validatie_Rapport, indent=2) + '\n')


if __name__ == '__main__':
    starten()
