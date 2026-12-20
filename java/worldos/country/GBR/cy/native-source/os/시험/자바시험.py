#!/usr/bin/env python3
"""ELF/ISO 게스트 javac->class->java, OpenJDK 교차 Gweithredu_gorchymyn, methiant_VALUE/adnodd_VALUE ffin 시험."""
import argparse
import hashlib
import json
from pathlib import Path
import re
import struct
import subprocess
import sys
import tempfile
import time
from 사용자통신시험 import rhith_peiriant, safle


def Golygu_VALUE(peiriant, Enw, Cynnwys_VALUE, Store_VALUE=True):
    Gweithredu_2 = len(peiriant.LOG_rhes)
    peiriant.직렬.sendall(('edit ' + Enw + '\n').encode())
    peiriant.aros_cyflwr('...> ', Gweithredu_2)
    for llinell in Cynnwys_VALUE.splitlines():
        assert len(llinell) <= 128
        Gweithredu_2 = len(peiriant.LOG_rhes)
        peiriant.직렬.sendall((llinell + '\n').encode())
        peiriant.aros_cyflwr('...> ', Gweithredu_2)
    Gweithredu_2 = len(peiriant.LOG_rhes)
    peiriant.직렬.sendall(b'.save\n' if Store_VALUE else b'.cancel\n')
    mesur = peiriant.aros_cyflwr('jkoros> ', Gweithredu_2)
    assert ('Saved:' if Store_VALUE else 'Cancelled; original preserved') in mesur, mesur


def ffeil_ADDRESS():
    mesur = subprocess.check_output(['nm', '-n', str(safle / 'build/kernel.elf')], universal_newlines=True)
    for llinell in mesur.splitlines():
        if llinell.endswith(' ram_files'):
            return int(llinell.split()[0], 16)
    raise AssertionError('ram_files symbol missing')


def gwestai_ffeil(peiriant, slot_VALUE, Maint, LLWYBR):
    # 시험 VM의 메모리에서 go_iawn_data 생성한 파일을 읽어 독립 OpenJDK로 검증한다.
    ADDRESS = ffeil_ADDRESS() + slot_VALUE * 16384
    peiriant.monitor_VALUE.sendall(('pmemsave 0x{:x} {} "{}"\n'.format(ADDRESS, Maint, LLWYBR)).encode())
    끝 = time.monotonic() + 5
    while time.monotonic() < 끝:
        if LLWYBR.exists() and LLWYBR.stat().st_size == Maint:
            return LLWYBR.read_bytes()
        time.sleep(0.03)
    raise AssertionError('guest file export failed')


def 실행시험(종류):
    peiriant = rhith_peiriant(safle / ('build/kernel.elf' if 종류 == 'elf' else 'build/kernel.iso'), 종류, Rhwydwaith_VALUE=False)
    mesur = {}
    try:
        peiriant.Gorchymyn('javac -version', ['subset compiler; not OpenJDK', 'Exit: 0'])
        peiriant.Gorchymyn('java -version', ['class 45..52 subset; not OpenJDK', 'Exit: 0'])
        peiriant.Gorchymyn('javac Hello.java', ['Compiled: Hello.class', 'Exit: 0'])
        peiriant.Gorchymyn('java Hello', ['Hello from jkoros JVM!', '\r\n55\r\n', 'Exit: 0'])
        peiriant.Gorchymyn('java Missing', ['cannot read class: -2', 'Exit: 1'])
        peiriant.Gorchymyn('javac Missing.java', ['cannot read source: -2', 'Exit: 1'])
        peiriant.Gorchymyn('javac Hello.class', ['expected FILE.java', 'Exit: 2'])
        Cynnwys_VALUE = '''public class Calc {
 public static int fact(int n) {
  if (n <= 1) { return 1; } else { return n * fact(n - 1); }
 }
 public static boolean check(int n) { return n == 7; }
 public static void main(String[] args) {
  int n = Integer.parseInt(args[0]);
  System.out.println(fact(n));
  int sum = 0;
  for (int i = 1; i <= n; i++) { sum = sum + i; }
  while (n > 0) { n--; }
  System.out.println(sum);
  System.out.println(n);
  System.out.println(check(7) && false || true);
  System.out.println(false && 1 / 0 == 0);
  System.out.println(true || 1 / 0 == 0);
  System.out.println(-2147483648 / -1);
  System.out.println(args[1]);
  System.out.println(args[1].length());
  System.out.println(args.length);
  String label = "sum=";
  label += sum;
  System.out.println(label);
  System.out.println(12 + "x" + false);
  System.out.println("logic=" + (true && check(7)));
  char letter = 'a';
  letter++;
  System.out.println(letter);
  System.out.println("letter=" + letter);
  int extra = 7;
  extra *= 3;
  extra -= 1;
  System.out.println(extra);
 }
}'''
        Golygu_VALUE(peiriant, 'Calc.java', Cynnwys_VALUE)
        peiriant.Gorchymyn('javac Calc.java', ['Compiled: Calc.class', 'Exit: 0'])
        기대 = ['720', '21', '0', 'true', 'false', 'true', '-2147483648', 'guest', '5', '2',
                'sum=21', '12xfalse', 'logic=true', 'b', 'letter=b', '20']
        Allbwn = peiriant.Gorchymyn('java Calc 6 guest', ['\r\n' + '\r\n'.join(기대) + '\r\n', 'Exit: 0'])
        mesur['guest_output'] = Allbwn
        cofnod_Rhestr = peiriant.Gorchymyn('ls', ['Calc.class'])
        Maint = int(re.search(r'Calc\.class\s+(\d+) bytes', cofnod_Rhestr).group(1))
        with tempfile.TemporaryDirectory(prefix='jkoros-java-cross-') as cyfeiriadur_VALUE:
            LLWYBR = Path(cyfeiriadur_VALUE) / 'Calc.class'
            data = gwestai_ffeil(peiriant, 3, Maint, LLWYBR)
            go_iawn_data = subprocess.check_output(['java', '-Xverify:all', '-cp', cyfeiriadur_VALUE, 'Calc', '6', 'guest'], universal_newlines=True)
            assert go_iawn_data.splitlines() == 기대, go_iawn_data
            mesur['class_sha256'] = hashlib.sha256(data).hexdigest()
            mesur['openjdk_output'] = go_iawn_data
        # 실패한 Golygu_VALUE/컴파일은 기존 class를 보존한다.
        Golygu_VALUE(peiriant, 'Calc.java', 'not Java at all', Store_VALUE=False)
        peiriant.Gorchymyn('javac Calc.java', ['Compiled:', 'Exit: 0'])
        for annilys_mesur in [
            'public class Calc { public static void main(String[] args) { int x = ; } }',
            'public class Calc { public static void main(String[] args) { int x = true; } }',
            'public class Calc { public static void main(String[] args) { int x = 2147483648; } }',
            'public class Calc { public static int f() { int x = 1; } }',
            'public class Calc { public static void main(String[] args) { Object x = new Object(); } }',
            'public class Other { public static void main(String[] args) {} }',
            'public class Calc { public static void main(String[] args) { int while = 3; } }',
            'public class Calc { public static void main(String[] args) { if (true) int x = 3; } }',
            'public class Calc { public static void main(String[] args) { int x = 010; } }',
        ]:
            Golygu_VALUE(peiriant, 'Calc.java', annilys_mesur)
            peiriant.Gorchymyn('javac Calc.java', ['javac error:', 'Exit: 1'])
            peiriant.Gorchymyn('java Calc 6 guest', ['\r\n720\r\n', 'Exit: 0'])
        # iteriad_VALUE 실행은 defnyddiwr 힙/프레임을 매번 초기화한다.
        for 수 in range(12):
            peiriant.Gorchymyn('java Hello', ['\r\n55\r\n', 'Exit: 0'])
        peiriant.Gorchymyn('java Calc nope guest', ['NumberFormatException', 'Exit: 1'])
        peiriant.Gorchymyn('java Calc 6', ['ArrayIndexOutOfBoundsException', 'Exit: 1'])
        Golygu_VALUE(peiriant, 'Calc.java', '''public class Calc {
 public static void main(String[] args) { while (true) { } }
}''')
        peiriant.Gorchymyn('javac Calc.java', ['Compiled:', 'Exit: 0'])
        peiriant.Gorchymyn('java Calc', ['instruction limit', 'Exit: 1'])
        peiriant.Gorchymyn('run hello after-java', ['USER MODE ring 3', 'after-java', 'Exit: 0'])
        Golygu_VALUE(peiriant, 'Bad.class', 'garbage')
        peiriant.Gorchymyn('java Bad', ['JVM error:', 'Exit: 1'])
        peiriant.Gorchymyn('rm Bad.class', ['Removed'])
        peiriant.Gorchymyn('java Bad', ['cannot read class: -2'])
        # Golygu_VALUE 입력의 넘친 부분을 잘라서 저장하지 않는다.
        Gweithredu_2 = len(peiriant.LOG_rhes)
        peiriant.직렬.sendall(b'edit Hello.java\n')
        peiriant.aros_cyflwr('...> ', Gweithredu_2)
        Gweithredu_2 = len(peiriant.LOG_rhes)
        peiriant.직렬.sendall(b'x' * 129 + b'\n')
        peiriant.aros_cyflwr('...> ', Gweithredu_2)
        peiriant.Gorchymyn('.save', ['Too much input; original preserved'])
        peiriant.Gorchymyn('javac Hello.java', ['Compiled:', 'Exit: 0'])
        Golygu_VALUE(peiriant, 'Full.java', 'public class Full { public static void main(String[] args) {} }')
        for 수 in range(3):
            Golygu_VALUE(peiriant, 'f' + str(수), 'occupied')
        peiriant.Gorchymyn('javac Full.java', ['cannot save class: -28', 'Exit: 1'])
        peiriant.Gorchymyn('java Hello', ['\r\n55\r\n', 'Exit: 0'])
        assert 'PANIC' not in peiriant.LOG_rhes.decode('utf-8', 'replace')
        mesur['serial'] = peiriant.LOG_rhes.decode('utf-8', 'replace')
        print('PASS: {} guest compile/run, OpenJDK class verification, errors, repeat, limits'.format(종류))
        return mesur
    finally:
        peiriant.Cau()


def 주코드(data):
    """손상 시험용 main Code의 go_iawn_data Ffeil 오프셋/길이만 읽는다."""
    safle_VALUE = 8
    def 짧():
        nonlocal safle_VALUE
        VALUE = struct.unpack_from('>H', data, safle_VALUE)[0]
        safle_VALUE += 2
        return VALUE
    def 정():
        nonlocal safle_VALUE
        VALUE = struct.unpack_from('>I', data, safle_VALUE)[0]
        safle_VALUE += 4
        return VALUE
    문자들 = {}
    for 수 in range(1, 짧()):
        종류 = data[safle_VALUE]
        safle_VALUE += 1
        if 종류 == 1:
            hyd_VALUE = 짧()
            문자들[수] = data[safle_VALUE:safle_VALUE + hyd_VALUE]
            safle_VALUE += hyd_VALUE
        elif 종류 in (7, 8): safle_VALUE += 2
        elif 종류 in (3, 9, 10, 12): safle_VALUE += 4
        else: raise AssertionError(종류)
    safle_VALUE += 6
    eitem_COUNT = 짧()
    safle_VALUE += eitem_COUNT * 2
    assert 짧() == 0
    for 수 in range(짧()):
        짧()
        Enw = 짧()
        짧()
        for 수 in range(짧()):
            priodoledd_VALUE = 짧()
            Maint = 정()
            if 문자들[Enw] == b'main' and 문자들[priodoledd_VALUE] == b'Code':
                return safle_VALUE + 8, struct.unpack_from('>I', data, safle_VALUE + 4)[0]
            safle_VALUE += Maint
    raise AssertionError('main Code missing')


def 적재시험():
    with tempfile.TemporaryDirectory(prefix='jkoros-java-import-') as 임시:
        cyfeiriadur_VALUE = Path(임시)
        (cyfeiriadur_VALUE / 'build').mkdir()
        FFYNHONNELL = cyfeiriadur_VALUE / 'Imported.java'
        FFYNHONNELL.write_text('''public class Imported {
 public static void main(String[] args) {
  int[] values = new int[3];
  values[0] = 9; values[1] = -4; values[2] = 7;
  System.out.println("from OpenJDK: " + (values[0] + values[1] + values[2]));
  System.out.println(args[0].charAt(1));
  System.out.println("한글");
 }
}''')
        subprocess.run(['javac', '--release', '8', '-encoding', 'UTF-8', str(FFYNHONNELL)], check=True)
        원본 = (cyfeiriadur_VALUE / 'Imported.class').read_bytes()
        cod_VALUE, hyd_VALUE = 주코드(원본)
        변형 = {}
        data = bytearray(원본); data[0] = 0; 변형['BadMagic'] = data
        data = bytearray(원본); data[7] = 61; 변형['BadVer'] = data
        data = bytearray(원본); data[8:10] = b'\xff\xff'; 변형['BadPool'] = data
        data = bytearray(원본); data[cod_VALUE:cod_VALUE + hyd_VALUE] = bytes(hyd_VALUE)
        data[cod_VALUE:cod_VALUE + 3] = b'\xa7\x00\x01'; data[cod_VALUE + hyd_VALUE - 1] = 177; 변형['BadJump'] = data
        data = bytearray(원본); data[cod_VALUE:cod_VALUE + hyd_VALUE] = bytes(hyd_VALUE)
        data[cod_VALUE] = 87; data[cod_VALUE + hyd_VALUE - 1] = 177; 변형['BadStack'] = data
        # Enw 검사를 통과시켜 go_iawn_data Gweithredu_gorchymyn 중의 스택 오류까지 검사한다.
        변형['BadStack'] = 변형['BadStack'].replace(b'Imported', b'BadStack')
        cofnod_VALUE = ['Imported.class=' + str(cyfeiriadur_VALUE / 'Imported.class'), 'Imported.java=' + str(FFYNHONNELL)]
        for Enw, data in 변형.items():
            LLWYBR = cyfeiriadur_VALUE / (Enw + '.class'); LLWYBR.write_bytes(data)
            cofnod_VALUE.append(Enw + '.class=' + str(LLWYBR))
        Grŵp_VALUE = cyfeiriadur_VALUE / 'build/java-files.bin'
        subprocess.run([sys.executable, str(safle / 'Offer/자바파일묶기.py'), '-o', str(Grŵp_VALUE)] + cofnod_VALUE, check=True)
        subprocess.run(['as', '--32', '-o', str(cyfeiriadur_VALUE / 'user.o'), str(safle / '부팅/defnyddiwr.s')], cwd=str(cyfeiriadur_VALUE), check=True)
        cnewyllyn_VALUE = cyfeiriadur_VALUE / 'kernel.elf'
        subprocess.run(['ld', '-m', 'elf_i386', '-T', str(safle / '부팅/Dolen_Llywio.ld'), '-o', str(cnewyllyn_VALUE),
                        str(safle / 'build/boot.o'), str(safle / 'build/java.o'), str(cyfeiriadur_VALUE / 'user.o'), str(safle / 'build/apps.o')], check=True)
        peiriant = rhith_peiriant(cnewyllyn_VALUE, Rhwydwaith_VALUE=False)
        try:
            peiriant.Gorchymyn('java Imported guest', ['from OpenJDK: 12', '\r\nu\r\n', '한글', 'Exit: 0'])
            peiriant.Gorchymyn('cat Imported.java', ['int[] values = new int[3]'])
            for Enw, 문구 in [('BadMagic', 'not a class file'), ('BadVer', 'supported class versions'),
                                 ('BadPool', 'constant pool limit'), ('BadJump', 'invalid branch target'), ('BadStack', 'operand stack underflow')]:
                peiriant.Gorchymyn('java ' + Enw, [문구, 'Exit: 1'])
                peiriant.Gorchymyn('java Imported again', ['from OpenJDK: 12', 'Exit: 0'])
            print('PASS: OpenJDK -> guest class loading, int arrays, UTF-8, malformed classes')
            return peiriant.LOG_rhes.decode('utf-8', 'replace')
        finally:
            peiriant.Cau()


if __name__ == '__main__':
    dosrannu_VALUE = argparse.ArgumentParser()
    dosrannu_VALUE.add_argument('--boot', choices=('elf', 'iso', 'both'), default='both')
    인수 = dosrannu_VALUE.parse_args()
    mesur = {종류: 실행시험(종류) for 종류 in (('elf', 'iso') if 인수.boot == 'both' else (인수.boot,))}
    mesur['import'] = 적재시험()
    (safle / 'build/자바시험.json').write_text(json.dumps(mesur, ensure_ascii=False, indent=2) + '\n')
