#!/usr/bin/env python3
"""ELF/ISO 게스트 javac->class->java, OpenJDK 교차 실행, 실패/자원 경계 시험."""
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
from 사용자통신시험 import 가상기계, støða


def 편집(maskina, Navn, 내용, Goym=True):
    Koyr = len(maskina.기록)
    maskina.직렬.sendall(('edit ' + Navn + '\n').encode())
    maskina.기다림('...> ', Koyr)
    for 줄 in 내용.splitlines():
        assert len(줄) <= 128
        Koyr = len(maskina.기록)
        maskina.직렬.sendall((줄 + '\n').encode())
        maskina.기다림('...> ', Koyr)
    Koyr = len(maskina.기록)
    maskina.직렬.sendall(b'.save\n' if Goym else b'.cancel\n')
    úrslit = maskina.기다림('jkoros> ', Koyr)
    assert ('Saved:' if Goym else 'Cancelled; original preserved') in úrslit, úrslit


def 파일주소():
    úrslit = subprocess.check_output(['nm', '-n', str(støða / 'build/kernel.elf')], universal_newlines=True)
    for 줄 in úrslit.splitlines():
        if 줄.endswith(' ram_files'):
            return int(줄.split()[0], 16)
    raise AssertionError('ram_files symbol missing')


def 게스트파일(maskina, 슬롯, Stødd, 경로):
    # 시험 VM의 메모리에서 실제 생성한 파일을 읽어 독립 OpenJDK로 검증한다.
    주소 = 파일주소() + 슬롯 * 16384
    maskina.감시.sendall(('pmemsave 0x{:x} {} "{}"\n'.format(주소, Stødd, 경로)).encode())
    끝 = time.monotonic() + 5
    while time.monotonic() < 끝:
        if 경로.exists() and 경로.stat().st_size == Stødd:
            return 경로.read_bytes()
        time.sleep(0.03)
    raise AssertionError('guest file export failed')


def 실행시험(종류):
    maskina = 가상기계(støða / ('build/kernel.elf' if 종류 == 'elf' else 'build/kernel.iso'), 종류, 망=False)
    úrslit = {}
    try:
        maskina.Stýriboð('javac -version', ['subset compiler; not OpenJDK', 'Exit: 0'])
        maskina.Stýriboð('java -version', ['class 45..52 subset; not OpenJDK', 'Exit: 0'])
        maskina.Stýriboð('javac Hello.java', ['Compiled: Hello.class', 'Exit: 0'])
        maskina.Stýriboð('java Hello', ['Hello from jkoros JVM!', '\r\n55\r\n', 'Exit: 0'])
        maskina.Stýriboð('java Missing', ['cannot read class: -2', 'Exit: 1'])
        maskina.Stýriboð('javac Missing.java', ['cannot read source: -2', 'Exit: 1'])
        maskina.Stýriboð('javac Hello.class', ['expected FILE.java', 'Exit: 2'])
        내용 = '''public class Calc {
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
        편집(maskina, 'Calc.java', 내용)
        maskina.Stýriboð('javac Calc.java', ['Compiled: Calc.class', 'Exit: 0'])
        기대 = ['720', '21', '0', 'true', 'false', 'true', '-2147483648', 'guest', '5', '2',
                'sum=21', '12xfalse', 'logic=true', 'b', 'letter=b', '20']
        출력 = maskina.Stýriboð('java Calc 6 guest', ['\r\n' + '\r\n'.join(기대) + '\r\n', 'Exit: 0'])
        úrslit['guest_output'] = 출력
        목록 = maskina.Stýriboð('ls', ['Calc.class'])
        Stødd = int(re.search(r'Calc\.class\s+(\d+) bytes', 목록).group(1))
        with tempfile.TemporaryDirectory(prefix='jkoros-java-cross-') as skjalalummi:
            경로 = Path(skjalalummi) / 'Calc.class'
            dáta = 게스트파일(maskina, 3, Stødd, 경로)
            실제 = subprocess.check_output(['java', '-Xverify:all', '-cp', skjalalummi, 'Calc', '6', 'guest'], universal_newlines=True)
            assert 실제.splitlines() == 기대, 실제
            úrslit['class_sha256'] = hashlib.sha256(dáta).hexdigest()
            úrslit['openjdk_output'] = 실제
        # 실패한 편집/컴파일은 기존 class를 보존한다.
        편집(maskina, 'Calc.java', 'not Java at all', Goym=False)
        maskina.Stýriboð('javac Calc.java', ['Compiled:', 'Exit: 0'])
        for 잘못 in [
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
            편집(maskina, 'Calc.java', 잘못)
            maskina.Stýriboð('javac Calc.java', ['javac error:', 'Exit: 1'])
            maskina.Stýriboð('java Calc 6 guest', ['\r\n720\r\n', 'Exit: 0'])
        # 반복 실행은 사용자 힙/프레임을 매번 초기화한다.
        for tal in range(12):
            maskina.Stýriboð('java Hello', ['\r\n55\r\n', 'Exit: 0'])
        maskina.Stýriboð('java Calc nope guest', ['NumberFormatException', 'Exit: 1'])
        maskina.Stýriboð('java Calc 6', ['ArrayIndexOutOfBoundsException', 'Exit: 1'])
        편집(maskina, 'Calc.java', '''public class Calc {
 public static void main(String[] args) { while (true) { } }
}''')
        maskina.Stýriboð('javac Calc.java', ['Compiled:', 'Exit: 0'])
        maskina.Stýriboð('java Calc', ['instruction limit', 'Exit: 1'])
        maskina.Stýriboð('run hello after-java', ['USER MODE ring 3', 'after-java', 'Exit: 0'])
        편집(maskina, 'Bad.class', 'garbage')
        maskina.Stýriboð('java Bad', ['JVM error:', 'Exit: 1'])
        maskina.Stýriboð('rm Bad.class', ['Removed'])
        maskina.Stýriboð('java Bad', ['cannot read class: -2'])
        # 편집 입력의 넘친 부분을 잘라서 저장하지 않는다.
        Koyr = len(maskina.기록)
        maskina.직렬.sendall(b'edit Hello.java\n')
        maskina.기다림('...> ', Koyr)
        Koyr = len(maskina.기록)
        maskina.직렬.sendall(b'x' * 129 + b'\n')
        maskina.기다림('...> ', Koyr)
        maskina.Stýriboð('.save', ['Too much input; original preserved'])
        maskina.Stýriboð('javac Hello.java', ['Compiled:', 'Exit: 0'])
        편집(maskina, 'Full.java', 'public class Full { public static void main(String[] args) {} }')
        for tal in range(3):
            편집(maskina, 'f' + str(tal), 'occupied')
        maskina.Stýriboð('javac Full.java', ['cannot save class: -28', 'Exit: 1'])
        maskina.Stýriboð('java Hello', ['\r\n55\r\n', 'Exit: 0'])
        assert 'PANIC' not in maskina.기록.decode('utf-8', 'replace')
        úrslit['serial'] = maskina.기록.decode('utf-8', 'replace')
        print('PASS: {} guest compile/run, OpenJDK class verification, errors, repeat, limits'.format(종류))
        return úrslit
    finally:
        maskina.Lat_aftur()


def 주코드(dáta):
    """손상 시험용 main Code의 실제 Fíla 오프셋/길이만 읽는다."""
    위치값 = 8
    def 짧():
        nonlocal 위치값
        Virði = struct.unpack_from('>H', dáta, 위치값)[0]
        위치값 += 2
        return Virði
    def 정():
        nonlocal 위치값
        Virði = struct.unpack_from('>I', dáta, 위치값)[0]
        위치값 += 4
        return Virði
    문자들 = {}
    for tal in range(1, 짧()):
        종류 = dáta[위치값]
        위치값 += 1
        if 종류 == 1:
            longd = 짧()
            문자들[tal] = dáta[위치값:위치값 + longd]
            위치값 += longd
        elif 종류 in (7, 8): 위치값 += 2
        elif 종류 in (3, 9, 10, 12): 위치값 += 4
        else: raise AssertionError(종류)
    위치값 += 6
    개수 = 짧()
    위치값 += 개수 * 2
    assert 짧() == 0
    for tal in range(짧()):
        짧()
        Navn = 짧()
        짧()
        for tal in range(짧()):
            속성 = 짧()
            Stødd = 정()
            if 문자들[Navn] == b'main' and 문자들[속성] == b'Code':
                return 위치값 + 8, struct.unpack_from('>I', dáta, 위치값 + 4)[0]
            위치값 += Stødd
    raise AssertionError('main Code missing')


def 적재시험():
    with tempfile.TemporaryDirectory(prefix='jkoros-java-import-') as 임시:
        skjalalummi = Path(임시)
        (skjalalummi / 'build').mkdir()
        원문 = skjalalummi / 'Imported.java'
        원문.write_text('''public class Imported {
 public static void main(String[] args) {
  int[] values = new int[3];
  values[0] = 9; values[1] = -4; values[2] = 7;
  System.out.println("from OpenJDK: " + (values[0] + values[1] + values[2]));
  System.out.println(args[0].charAt(1));
  System.out.println("한글");
 }
}''')
        subprocess.run(['javac', '--release', '8', '-encoding', 'UTF-8', str(원문)], check=True)
        원본 = (skjalalummi / 'Imported.class').read_bytes()
        코드, longd = 주코드(원본)
        변형 = {}
        dáta = bytearray(원본); dáta[0] = 0; 변형['BadMagic'] = dáta
        dáta = bytearray(원본); dáta[7] = 61; 변형['BadVer'] = dáta
        dáta = bytearray(원본); dáta[8:10] = b'\xff\xff'; 변형['BadPool'] = dáta
        dáta = bytearray(원본); dáta[코드:코드 + longd] = bytes(longd)
        dáta[코드:코드 + 3] = b'\xa7\x00\x01'; dáta[코드 + longd - 1] = 177; 변형['BadJump'] = dáta
        dáta = bytearray(원본); dáta[코드:코드 + longd] = bytes(longd)
        dáta[코드] = 87; dáta[코드 + longd - 1] = 177; 변형['BadStack'] = dáta
        # Navn 검사를 통과시켜 실제 실행 중의 스택 오류까지 검사한다.
        변형['BadStack'] = 변형['BadStack'].replace(b'Imported', b'BadStack')
        항목 = ['Imported.class=' + str(skjalalummi / 'Imported.class'), 'Imported.java=' + str(원문)]
        for Navn, dáta in 변형.items():
            경로 = skjalalummi / (Navn + '.class'); 경로.write_bytes(dáta)
            항목.append(Navn + '.class=' + str(경로))
        묶음 = skjalalummi / 'build/java-files.bin'
        subprocess.run([sys.executable, str(støða / 'Tól/자바파일묶기.py'), '-o', str(묶음)] + 항목, check=True)
        subprocess.run(['as', '--32', '-o', str(skjalalummi / 'user.o'), str(støða / '부팅/사용자.s')], cwd=str(skjalalummi), check=True)
        커널 = skjalalummi / 'kernel.elf'
        subprocess.run(['ld', '-m', 'elf_i386', '-T', str(støða / '부팅/배치.ld'), '-o', str(커널),
                        str(støða / 'build/boot.o'), str(støða / 'build/java.o'), str(skjalalummi / 'user.o'), str(støða / 'build/apps.o')], check=True)
        maskina = 가상기계(커널, 망=False)
        try:
            maskina.Stýriboð('java Imported guest', ['from OpenJDK: 12', '\r\nu\r\n', '한글', 'Exit: 0'])
            maskina.Stýriboð('cat Imported.java', ['int[] values = new int[3]'])
            for Navn, 문구 in [('BadMagic', 'not a class file'), ('BadVer', 'supported class versions'),
                                 ('BadPool', 'constant pool limit'), ('BadJump', 'invalid branch target'), ('BadStack', 'operand stack underflow')]:
                maskina.Stýriboð('java ' + Navn, [문구, 'Exit: 1'])
                maskina.Stýriboð('java Imported again', ['from OpenJDK: 12', 'Exit: 0'])
            print('PASS: OpenJDK -> guest class loading, int arrays, UTF-8, malformed classes')
            return maskina.기록.decode('utf-8', 'replace')
        finally:
            maskina.Lat_aftur()


if __name__ == '__main__':
    해석 = argparse.ArgumentParser()
    해석.add_argument('--boot', choices=('elf', 'iso', 'both'), default='both')
    인수 = 해석.parse_args()
    úrslit = {종류: 실행시험(종류) for 종류 in (('elf', 'iso') if 인수.boot == 'both' else (인수.boot,))}
    úrslit['import'] = 적재시험()
    (støða / 'build/자바시험.json').write_text(json.dumps(úrslit, ensure_ascii=False, indent=2) + '\n')
