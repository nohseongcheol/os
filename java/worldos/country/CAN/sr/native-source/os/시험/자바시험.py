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
from 사용자통신시험 import 가상기계, Положај


def Уреди(기계, Назив, Садржај, 저장=True):
    Покрени = len(기계.기록)
    기계.직렬.sendall(('edit ' + Назив + '\n').encode())
    기계.기다림('...> ', Покрени)
    for Ред in Садржај.splitlines():
        assert len(Ред) <= 128
        Покрени = len(기계.기록)
        기계.직렬.sendall((Ред + '\n').encode())
        기계.기다림('...> ', Покрени)
    Покрени = len(기계.기록)
    기계.직렬.sendall(b'.save\n' if 저장 else b'.cancel\n')
    ИСХОД = 기계.기다림('jkoros> ', Покрени)
    assert ('Saved:' if 저장 else 'Cancelled; original preserved') in ИСХОД, ИСХОД


def 파일주소():
    ИСХОД = subprocess.check_output(['nm', '-n', str(Положај / 'build/kernel.elf')], universal_newlines=True)
    for Ред in ИСХОД.splitlines():
        if Ред.endswith(' ram_files'):
            return int(Ред.split()[0], 16)
    raise AssertionError('ram_files symbol missing')


def 게스트파일(기계, 슬롯, Величина, ПУТАЊА):
    # 시험 VM의 메모리에서 실제 생성한 파일을 읽어 독립 OpenJDK로 검증한다.
    Адреса = 파일주소() + 슬롯 * 16384
    기계.감시.sendall(('pmemsave 0x{:x} {} "{}"\n'.format(Адреса, Величина, ПУТАЊА)).encode())
    끝 = time.monotonic() + 5
    while time.monotonic() < 끝:
        if ПУТАЊА.exists() and ПУТАЊА.stat().st_size == Величина:
            return ПУТАЊА.read_bytes()
        time.sleep(0.03)
    raise AssertionError('guest file export failed')


def 실행시험(종류):
    기계 = 가상기계(Положај / ('build/kernel.elf' if 종류 == 'elf' else 'build/kernel.iso'), 종류, рачунарска_мрежа=False)
    ИСХОД = {}
    try:
        기계.Наредба('javac -version', ['subset compiler; not OpenJDK', 'Exit: 0'])
        기계.Наредба('java -version', ['class 45..52 subset; not OpenJDK', 'Exit: 0'])
        기계.Наредба('javac Hello.java', ['Compiled: Hello.class', 'Exit: 0'])
        기계.Наредба('java Hello', ['Hello from jkoros JVM!', '\r\n55\r\n', 'Exit: 0'])
        기계.Наредба('java Missing', ['cannot read class: -2', 'Exit: 1'])
        기계.Наредба('javac Missing.java', ['cannot read source: -2', 'Exit: 1'])
        기계.Наредба('javac Hello.class', ['expected FILE.java', 'Exit: 2'])
        Садржај = '''public class Calc {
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
        Уреди(기계, 'Calc.java', Садржај)
        기계.Наредба('javac Calc.java', ['Compiled: Calc.class', 'Exit: 0'])
        기대 = ['720', '21', '0', 'true', 'false', 'true', '-2147483648', 'guest', '5', '2',
                'sum=21', '12xfalse', 'logic=true', 'b', 'letter=b', '20']
        Излаз = 기계.Наредба('java Calc 6 guest', ['\r\n' + '\r\n'.join(기대) + '\r\n', 'Exit: 0'])
        ИСХОД['guest_output'] = Излаз
        목록 = 기계.Наредба('ls', ['Calc.class'])
        Величина = int(re.search(r'Calc\.class\s+(\d+) bytes', 목록).group(1))
        with tempfile.TemporaryDirectory(prefix='jkoros-java-cross-') as директоријум:
            ПУТАЊА = Path(директоријум) / 'Calc.class'
            податак = 게스트파일(기계, 3, Величина, ПУТАЊА)
            실제 = subprocess.check_output(['java', '-Xverify:all', '-cp', директоријум, 'Calc', '6', 'guest'], universal_newlines=True)
            assert 실제.splitlines() == 기대, 실제
            ИСХОД['class_sha256'] = hashlib.sha256(податак).hexdigest()
            ИСХОД['openjdk_output'] = 실제
        # 실패한 Уреди/컴파일은 기존 class를 보존한다.
        Уреди(기계, 'Calc.java', 'not Java at all', 저장=False)
        기계.Наредба('javac Calc.java', ['Compiled:', 'Exit: 0'])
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
            Уреди(기계, 'Calc.java', 잘못)
            기계.Наредба('javac Calc.java', ['javac error:', 'Exit: 1'])
            기계.Наредба('java Calc 6 guest', ['\r\n720\r\n', 'Exit: 0'])
        # 반복 실행은 Корисник 힙/프레임을 매번 초기화한다.
        for број in range(12):
            기계.Наредба('java Hello', ['\r\n55\r\n', 'Exit: 0'])
        기계.Наредба('java Calc nope guest', ['NumberFormatException', 'Exit: 1'])
        기계.Наредба('java Calc 6', ['ArrayIndexOutOfBoundsException', 'Exit: 1'])
        Уреди(기계, 'Calc.java', '''public class Calc {
 public static void main(String[] args) { while (true) { } }
}''')
        기계.Наредба('javac Calc.java', ['Compiled:', 'Exit: 0'])
        기계.Наредба('java Calc', ['instruction limit', 'Exit: 1'])
        기계.Наредба('run hello after-java', ['USER MODE ring 3', 'after-java', 'Exit: 0'])
        Уреди(기계, 'Bad.class', 'garbage')
        기계.Наредба('java Bad', ['JVM error:', 'Exit: 1'])
        기계.Наредба('rm Bad.class', ['Removed'])
        기계.Наредба('java Bad', ['cannot read class: -2'])
        # Уреди 입력의 넘친 부분을 잘라서 저장하지 않는다.
        Покрени = len(기계.기록)
        기계.직렬.sendall(b'edit Hello.java\n')
        기계.기다림('...> ', Покрени)
        Покрени = len(기계.기록)
        기계.직렬.sendall(b'x' * 129 + b'\n')
        기계.기다림('...> ', Покрени)
        기계.Наредба('.save', ['Too much input; original preserved'])
        기계.Наредба('javac Hello.java', ['Compiled:', 'Exit: 0'])
        Уреди(기계, 'Full.java', 'public class Full { public static void main(String[] args) {} }')
        for број in range(3):
            Уреди(기계, 'f' + str(број), 'occupied')
        기계.Наредба('javac Full.java', ['cannot save class: -28', 'Exit: 1'])
        기계.Наредба('java Hello', ['\r\n55\r\n', 'Exit: 0'])
        assert 'PANIC' not in 기계.기록.decode('utf-8', 'replace')
        ИСХОД['serial'] = 기계.기록.decode('utf-8', 'replace')
        print('PASS: {} guest compile/run, OpenJDK class verification, errors, repeat, limits'.format(종류))
        return ИСХОД
    finally:
        기계.Затворен()


def 주코드(податак):
    """손상 시험용 main Code의 실제 Датотека 오프셋/길이만 읽는다."""
    위치값 = 8
    def 짧():
        nonlocal 위치값
        Вредност = struct.unpack_from('>H', податак, 위치값)[0]
        위치값 += 2
        return Вредност
    def 정():
        nonlocal 위치값
        Вредност = struct.unpack_from('>I', податак, 위치값)[0]
        위치값 += 4
        return Вредност
    문자들 = {}
    for број in range(1, 짧()):
        종류 = податак[위치값]
        위치값 += 1
        if 종류 == 1:
            дужина = 짧()
            문자들[број] = податак[위치값:위치값 + дужина]
            위치값 += дужина
        elif 종류 in (7, 8): 위치값 += 2
        elif 종류 in (3, 9, 10, 12): 위치값 += 4
        else: raise AssertionError(종류)
    위치값 += 6
    개수 = 짧()
    위치값 += 개수 * 2
    assert 짧() == 0
    for број in range(짧()):
        짧()
        Назив = 짧()
        짧()
        for број in range(짧()):
            Атрибут = 짧()
            Величина = 정()
            if 문자들[Назив] == b'main' and 문자들[Атрибут] == b'Code':
                return 위치값 + 8, struct.unpack_from('>I', податак, 위치값 + 4)[0]
            위치값 += Величина
    raise AssertionError('main Code missing')


def 적재시험():
    with tempfile.TemporaryDirectory(prefix='jkoros-java-import-') as 임시:
        директоријум = Path(임시)
        (директоријум / 'build').mkdir()
        ИЗВОР = директоријум / 'Imported.java'
        ИЗВОР.write_text('''public class Imported {
 public static void main(String[] args) {
  int[] values = new int[3];
  values[0] = 9; values[1] = -4; values[2] = 7;
  System.out.println("from OpenJDK: " + (values[0] + values[1] + values[2]));
  System.out.println(args[0].charAt(1));
  System.out.println("한글");
 }
}''')
        subprocess.run(['javac', '--release', '8', '-encoding', 'UTF-8', str(ИЗВОР)], check=True)
        원본 = (директоријум / 'Imported.class').read_bytes()
        코드, дужина = 주코드(원본)
        변형 = {}
        податак = bytearray(원본); податак[0] = 0; 변형['BadMagic'] = податак
        податак = bytearray(원본); податак[7] = 61; 변형['BadVer'] = податак
        податак = bytearray(원본); податак[8:10] = b'\xff\xff'; 변형['BadPool'] = податак
        податак = bytearray(원본); податак[코드:코드 + дужина] = bytes(дужина)
        податак[코드:코드 + 3] = b'\xa7\x00\x01'; податак[코드 + дужина - 1] = 177; 변형['BadJump'] = податак
        податак = bytearray(원본); податак[코드:코드 + дужина] = bytes(дужина)
        податак[코드] = 87; податак[코드 + дужина - 1] = 177; 변형['BadStack'] = податак
        # Назив 검사를 통과시켜 실제 실행 중의 스택 오류까지 검사한다.
        변형['BadStack'] = 변형['BadStack'].replace(b'Imported', b'BadStack')
        항목 = ['Imported.class=' + str(директоријум / 'Imported.class'), 'Imported.java=' + str(ИЗВОР)]
        for Назив, податак in 변형.items():
            ПУТАЊА = директоријум / (Назив + '.class'); ПУТАЊА.write_bytes(податак)
            항목.append(Назив + '.class=' + str(ПУТАЊА))
        묶음 = директоријум / 'build/java-files.bin'
        subprocess.run([sys.executable, str(Положај / 'Алати/자바파일묶기.py'), '-o', str(묶음)] + 항목, check=True)
        subprocess.run(['as', '--32', '-o', str(директоријум / 'user.o'), str(Положај / '부팅/Корисник.s')], cwd=str(директоријум), check=True)
        커널 = директоријум / 'kernel.elf'
        subprocess.run(['ld', '-m', 'elf_i386', '-T', str(Положај / '부팅/배치.ld'), '-o', str(커널),
                        str(Положај / 'build/boot.o'), str(Положај / 'build/java.o'), str(директоријум / 'user.o'), str(Положај / 'build/apps.o')], check=True)
        기계 = 가상기계(커널, рачунарска_мрежа=False)
        try:
            기계.Наредба('java Imported guest', ['from OpenJDK: 12', '\r\nu\r\n', '한글', 'Exit: 0'])
            기계.Наредба('cat Imported.java', ['int[] values = new int[3]'])
            for Назив, 문구 in [('BadMagic', 'not a class file'), ('BadVer', 'supported class versions'),
                                 ('BadPool', 'constant pool limit'), ('BadJump', 'invalid branch target'), ('BadStack', 'operand stack underflow')]:
                기계.Наредба('java ' + Назив, [문구, 'Exit: 1'])
                기계.Наредба('java Imported again', ['from OpenJDK: 12', 'Exit: 0'])
            print('PASS: OpenJDK -> guest class loading, int arrays, UTF-8, malformed classes')
            return 기계.기록.decode('utf-8', 'replace')
        finally:
            기계.Затворен()


if __name__ == '__main__':
    해석 = argparse.ArgumentParser()
    해석.add_argument('--boot', choices=('elf', 'iso', 'both'), default='both')
    Аргументи = 해석.parse_args()
    ИСХОД = {종류: 실행시험(종류) for 종류 in (('elf', 'iso') if Аргументи.boot == 'both' else (Аргументи.boot,))}
    ИСХОД['import'] = 적재시험()
    (Положај / 'build/자바시험.json').write_text(json.dumps(ИСХОД, ensure_ascii=False, indent=2) + '\n')
