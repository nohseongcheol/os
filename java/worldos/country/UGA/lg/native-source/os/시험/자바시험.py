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
from 사용자통신시험 import 가상기계, 위치


def Kyusa(기계, Linnya, 내용, Seevinga=True):
    Tandika = len(기계.기록)
    기계.직렬.sendall(('edit ' + Linnya + '\n').encode())
    기계.기다림('...> ', Tandika)
    for 줄 in 내용.splitlines():
        assert len(줄) <= 128
        Tandika = len(기계.기록)
        기계.직렬.sendall((줄 + '\n').encode())
        기계.기다림('...> ', Tandika)
    Tandika = len(기계.기록)
    기계.직렬.sendall(b'.save\n' if Seevinga else b'.cancel\n')
    KIGENDERWA = 기계.기다림('jkoros> ', Tandika)
    assert ('Saved:' if Seevinga else 'Cancelled; original preserved') in KIGENDERWA, KIGENDERWA


def 파일주소():
    KIGENDERWA = subprocess.check_output(['nm', '-n', str(위치 / 'build/kernel.elf')], universal_newlines=True)
    for 줄 in KIGENDERWA.splitlines():
        if 줄.endswith(' ram_files'):
            return int(줄.split()[0], 16)
    raise AssertionError('ram_files symbol missing')


def 게스트파일(기계, 슬롯, Bunene, 경로):
    # 시험 VM의 메모리에서 실제 생성한 파일을 읽어 독립 OpenJDK로 검증한다.
    주소 = 파일주소() + 슬롯 * 16384
    기계.감시.sendall(('pmemsave 0x{:x} {} "{}"\n'.format(주소, Bunene, 경로)).encode())
    끝 = time.monotonic() + 5
    while time.monotonic() < 끝:
        if 경로.exists() and 경로.stat().st_size == Bunene:
            return 경로.read_bytes()
        time.sleep(0.03)
    raise AssertionError('guest file export failed')


def 실행시험(종류):
    기계 = 가상기계(위치 / ('build/kernel.elf' if 종류 == 'elf' else 'build/kernel.iso'), 종류, 망=False)
    KIGENDERWA = {}
    try:
        기계.Mulimu('javac -version', ['subset compiler; not OpenJDK', 'Exit: 0'])
        기계.Mulimu('java -version', ['class 45..52 subset; not OpenJDK', 'Exit: 0'])
        기계.Mulimu('javac Hello.java', ['Compiled: Hello.class', 'Exit: 0'])
        기계.Mulimu('java Hello', ['Hello from jkoros JVM!', '\r\n55\r\n', 'Exit: 0'])
        기계.Mulimu('java Missing', ['cannot read class: -2', 'Exit: 1'])
        기계.Mulimu('javac Missing.java', ['cannot read source: -2', 'Exit: 1'])
        기계.Mulimu('javac Hello.class', ['expected FILE.java', 'Exit: 2'])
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
        Kyusa(기계, 'Calc.java', 내용)
        기계.Mulimu('javac Calc.java', ['Compiled: Calc.class', 'Exit: 0'])
        기대 = ['720', '21', '0', 'true', 'false', 'true', '-2147483648', 'guest', '5', '2',
                'sum=21', '12xfalse', 'logic=true', 'b', 'letter=b', '20']
        출력 = 기계.Mulimu('java Calc 6 guest', ['\r\n' + '\r\n'.join(기대) + '\r\n', 'Exit: 0'])
        KIGENDERWA['guest_output'] = 출력
        목록 = 기계.Mulimu('ls', ['Calc.class'])
        Bunene = int(re.search(r'Calc\.class\s+(\d+) bytes', 목록).group(1))
        with tempfile.TemporaryDirectory(prefix='jkoros-java-cross-') as 폴더:
            경로 = Path(폴더) / 'Calc.class'
            자료 = 게스트파일(기계, 3, Bunene, 경로)
            실제 = subprocess.check_output(['java', '-Xverify:all', '-cp', 폴더, 'Calc', '6', 'guest'], universal_newlines=True)
            assert 실제.splitlines() == 기대, 실제
            KIGENDERWA['class_sha256'] = hashlib.sha256(자료).hexdigest()
            KIGENDERWA['openjdk_output'] = 실제
        # 실패한 Kyusa/컴파일은 기존 class를 보존한다.
        Kyusa(기계, 'Calc.java', 'not Java at all', Seevinga=False)
        기계.Mulimu('javac Calc.java', ['Compiled:', 'Exit: 0'])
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
            Kyusa(기계, 'Calc.java', 잘못)
            기계.Mulimu('javac Calc.java', ['javac error:', 'Exit: 1'])
            기계.Mulimu('java Calc 6 guest', ['\r\n720\r\n', 'Exit: 0'])
        # 반복 실행은 사용자 힙/프레임을 매번 초기화한다.
        for 수 in range(12):
            기계.Mulimu('java Hello', ['\r\n55\r\n', 'Exit: 0'])
        기계.Mulimu('java Calc nope guest', ['NumberFormatException', 'Exit: 1'])
        기계.Mulimu('java Calc 6', ['ArrayIndexOutOfBoundsException', 'Exit: 1'])
        Kyusa(기계, 'Calc.java', '''public class Calc {
 public static void main(String[] args) { while (true) { } }
}''')
        기계.Mulimu('javac Calc.java', ['Compiled:', 'Exit: 0'])
        기계.Mulimu('java Calc', ['instruction limit', 'Exit: 1'])
        기계.Mulimu('run hello after-java', ['USER MODE ring 3', 'after-java', 'Exit: 0'])
        Kyusa(기계, 'Bad.class', 'garbage')
        기계.Mulimu('java Bad', ['JVM error:', 'Exit: 1'])
        기계.Mulimu('rm Bad.class', ['Removed'])
        기계.Mulimu('java Bad', ['cannot read class: -2'])
        # Kyusa 입력의 넘친 부분을 잘라서 저장하지 않는다.
        Tandika = len(기계.기록)
        기계.직렬.sendall(b'edit Hello.java\n')
        기계.기다림('...> ', Tandika)
        Tandika = len(기계.기록)
        기계.직렬.sendall(b'x' * 129 + b'\n')
        기계.기다림('...> ', Tandika)
        기계.Mulimu('.save', ['Too much input; original preserved'])
        기계.Mulimu('javac Hello.java', ['Compiled:', 'Exit: 0'])
        Kyusa(기계, 'Full.java', 'public class Full { public static void main(String[] args) {} }')
        for 수 in range(3):
            Kyusa(기계, 'f' + str(수), 'occupied')
        기계.Mulimu('javac Full.java', ['cannot save class: -28', 'Exit: 1'])
        기계.Mulimu('java Hello', ['\r\n55\r\n', 'Exit: 0'])
        assert 'PANIC' not in 기계.기록.decode('utf-8', 'replace')
        KIGENDERWA['serial'] = 기계.기록.decode('utf-8', 'replace')
        print('PASS: {} guest compile/run, OpenJDK class verification, errors, repeat, limits'.format(종류))
        return KIGENDERWA
    finally:
        기계.Bikka()


def 주코드(자료):
    """손상 시험용 main Code의 실제 Fayiro 오프셋/길이만 읽는다."""
    위치값 = 8
    def 짧():
        nonlocal 위치값
        값 = struct.unpack_from('>H', 자료, 위치값)[0]
        위치값 += 2
        return 값
    def 정():
        nonlocal 위치값
        값 = struct.unpack_from('>I', 자료, 위치값)[0]
        위치값 += 4
        return 값
    문자들 = {}
    for 수 in range(1, 짧()):
        종류 = 자료[위치값]
        위치값 += 1
        if 종류 == 1:
            길이 = 짧()
            문자들[수] = 자료[위치값:위치값 + 길이]
            위치값 += 길이
        elif 종류 in (7, 8): 위치값 += 2
        elif 종류 in (3, 9, 10, 12): 위치값 += 4
        else: raise AssertionError(종류)
    위치값 += 6
    개수 = 짧()
    위치값 += 개수 * 2
    assert 짧() == 0
    for 수 in range(짧()):
        짧()
        Linnya = 짧()
        짧()
        for 수 in range(짧()):
            속성 = 짧()
            Bunene = 정()
            if 문자들[Linnya] == b'main' and 문자들[속성] == b'Code':
                return 위치값 + 8, struct.unpack_from('>I', 자료, 위치값 + 4)[0]
            위치값 += Bunene
    raise AssertionError('main Code missing')


def 적재시험():
    with tempfile.TemporaryDirectory(prefix='jkoros-java-import-') as 임시:
        폴더 = Path(임시)
        (폴더 / 'build').mkdir()
        NNONO = 폴더 / 'Imported.java'
        NNONO.write_text('''public class Imported {
 public static void main(String[] args) {
  int[] values = new int[3];
  values[0] = 9; values[1] = -4; values[2] = 7;
  System.out.println("from OpenJDK: " + (values[0] + values[1] + values[2]));
  System.out.println(args[0].charAt(1));
  System.out.println("한글");
 }
}''')
        subprocess.run(['javac', '--release', '8', '-encoding', 'UTF-8', str(NNONO)], check=True)
        원본 = (폴더 / 'Imported.class').read_bytes()
        코드, 길이 = 주코드(원본)
        변형 = {}
        자료 = bytearray(원본); 자료[0] = 0; 변형['BadMagic'] = 자료
        자료 = bytearray(원본); 자료[7] = 61; 변형['BadVer'] = 자료
        자료 = bytearray(원본); 자료[8:10] = b'\xff\xff'; 변형['BadPool'] = 자료
        자료 = bytearray(원본); 자료[코드:코드 + 길이] = bytes(길이)
        자료[코드:코드 + 3] = b'\xa7\x00\x01'; 자료[코드 + 길이 - 1] = 177; 변형['BadJump'] = 자료
        자료 = bytearray(원본); 자료[코드:코드 + 길이] = bytes(길이)
        자료[코드] = 87; 자료[코드 + 길이 - 1] = 177; 변형['BadStack'] = 자료
        # Linnya 검사를 통과시켜 실제 실행 중의 스택 오류까지 검사한다.
        변형['BadStack'] = 변형['BadStack'].replace(b'Imported', b'BadStack')
        항목 = ['Imported.class=' + str(폴더 / 'Imported.class'), 'Imported.java=' + str(NNONO)]
        for Linnya, 자료 in 변형.items():
            경로 = 폴더 / (Linnya + '.class'); 경로.write_bytes(자료)
            항목.append(Linnya + '.class=' + str(경로))
        묶음 = 폴더 / 'build/java-files.bin'
        subprocess.run([sys.executable, str(위치 / 'Ebikozesebwa/자바파일묶기.py'), '-o', str(묶음)] + 항목, check=True)
        subprocess.run(['as', '--32', '-o', str(폴더 / 'user.o'), str(위치 / '부팅/사용자.s')], cwd=str(폴더), check=True)
        커널 = 폴더 / 'kernel.elf'
        subprocess.run(['ld', '-m', 'elf_i386', '-T', str(위치 / '부팅/배치.ld'), '-o', str(커널),
                        str(위치 / 'build/boot.o'), str(위치 / 'build/java.o'), str(폴더 / 'user.o'), str(위치 / 'build/apps.o')], check=True)
        기계 = 가상기계(커널, 망=False)
        try:
            기계.Mulimu('java Imported guest', ['from OpenJDK: 12', '\r\nu\r\n', '한글', 'Exit: 0'])
            기계.Mulimu('cat Imported.java', ['int[] values = new int[3]'])
            for Linnya, 문구 in [('BadMagic', 'not a class file'), ('BadVer', 'supported class versions'),
                                 ('BadPool', 'constant pool limit'), ('BadJump', 'invalid branch target'), ('BadStack', 'operand stack underflow')]:
                기계.Mulimu('java ' + Linnya, [문구, 'Exit: 1'])
                기계.Mulimu('java Imported again', ['from OpenJDK: 12', 'Exit: 0'])
            print('PASS: OpenJDK -> guest class loading, int arrays, UTF-8, malformed classes')
            return 기계.기록.decode('utf-8', 'replace')
        finally:
            기계.Bikka()


if __name__ == '__main__':
    해석 = argparse.ArgumentParser()
    해석.add_argument('--boot', choices=('elf', 'iso', 'both'), default='both')
    인수 = 해석.parse_args()
    KIGENDERWA = {종류: 실행시험(종류) for 종류 in (('elf', 'iso') if 인수.boot == 'both' else (인수.boot,))}
    KIGENDERWA['import'] = 적재시험()
    (위치 / 'build/자바시험.json').write_text(json.dumps(KIGENDERWA, ensure_ascii=False, indent=2) + '\n')
