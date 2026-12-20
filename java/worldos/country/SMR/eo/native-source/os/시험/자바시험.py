#!/usr/bin/env python3
"""ELF/ISO 게스트 javac->class->java, OpenJDK 교차 실행, malsukceso/자원 경계 시험."""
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
from 사용자통신시험 import 가상기계, pozicio


def Redakti(maŝino, Nomo, enhavo, 저장=True):
    Ruli = len(maŝino.기록)
    maŝino.직렬.sendall(('edit ' + Nomo + '\n').encode())
    maŝino.기다림('...> ', Ruli)
    for Linio in enhavo.splitlines():
        assert len(Linio) <= 128
        Ruli = len(maŝino.기록)
        maŝino.직렬.sendall((Linio + '\n').encode())
        maŝino.기다림('...> ', Ruli)
    Ruli = len(maŝino.기록)
    maŝino.직렬.sendall(b'.save\n' if 저장 else b'.cancel\n')
    rezulto = maŝino.기다림('jkoros> ', Ruli)
    assert ('Saved:' if 저장 else 'Cancelled; original preserved') in rezulto, rezulto


def 파일주소():
    rezulto = subprocess.check_output(['nm', '-n', str(pozicio / 'build/kernel.elf')], universal_newlines=True)
    for Linio in rezulto.splitlines():
        if Linio.endswith(' ram_files'):
            return int(Linio.split()[0], 16)
    raise AssertionError('ram_files symbol missing')


def 게스트파일(maŝino, 슬롯, Amplekso, Vojo):
    # 시험 VM의 메모리에서 실제 생성한 파일을 읽어 독립 OpenJDK로 검증한다.
    adreso = 파일주소() + 슬롯 * 16384
    maŝino.감시.sendall(('pmemsave 0x{:x} {} "{}"\n'.format(adreso, Amplekso, Vojo)).encode())
    끝 = time.monotonic() + 5
    while time.monotonic() < 끝:
        if Vojo.exists() and Vojo.stat().st_size == Amplekso:
            return Vojo.read_bytes()
        time.sleep(0.03)
    raise AssertionError('guest file export failed')


def 실행시험(종류):
    maŝino = 가상기계(pozicio / ('build/kernel.elf' if 종류 == 'elf' else 'build/kernel.iso'), 종류, reto=False)
    rezulto = {}
    try:
        maŝino.Komando('javac -version', ['subset compiler; not OpenJDK', 'Exit: 0'])
        maŝino.Komando('java -version', ['class 45..52 subset; not OpenJDK', 'Exit: 0'])
        maŝino.Komando('javac Hello.java', ['Compiled: Hello.class', 'Exit: 0'])
        maŝino.Komando('java Hello', ['Hello from jkoros JVM!', '\r\n55\r\n', 'Exit: 0'])
        maŝino.Komando('java Missing', ['cannot read class: -2', 'Exit: 1'])
        maŝino.Komando('javac Missing.java', ['cannot read source: -2', 'Exit: 1'])
        maŝino.Komando('javac Hello.class', ['expected FILE.java', 'Exit: 2'])
        enhavo = '''public class Calc {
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
        Redakti(maŝino, 'Calc.java', enhavo)
        maŝino.Komando('javac Calc.java', ['Compiled: Calc.class', 'Exit: 0'])
        기대 = ['720', '21', '0', 'true', 'false', 'true', '-2147483648', 'guest', '5', '2',
                'sum=21', '12xfalse', 'logic=true', 'b', 'letter=b', '20']
        Eligo = maŝino.Komando('java Calc 6 guest', ['\r\n' + '\r\n'.join(기대) + '\r\n', 'Exit: 0'])
        rezulto['guest_output'] = Eligo
        listo = maŝino.Komando('ls', ['Calc.class'])
        Amplekso = int(re.search(r'Calc\.class\s+(\d+) bytes', listo).group(1))
        with tempfile.TemporaryDirectory(prefix='jkoros-java-cross-') as dosierujo:
            Vojo = Path(dosierujo) / 'Calc.class'
            datumo = 게스트파일(maŝino, 3, Amplekso, Vojo)
            실제 = subprocess.check_output(['java', '-Xverify:all', '-cp', dosierujo, 'Calc', '6', 'guest'], universal_newlines=True)
            assert 실제.splitlines() == 기대, 실제
            rezulto['class_sha256'] = hashlib.sha256(datumo).hexdigest()
            rezulto['openjdk_output'] = 실제
        # 실패한 Redakti/컴파일은 기존 class를 보존한다.
        Redakti(maŝino, 'Calc.java', 'not Java at all', 저장=False)
        maŝino.Komando('javac Calc.java', ['Compiled:', 'Exit: 0'])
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
            Redakti(maŝino, 'Calc.java', 잘못)
            maŝino.Komando('javac Calc.java', ['javac error:', 'Exit: 1'])
            maŝino.Komando('java Calc 6 guest', ['\r\n720\r\n', 'Exit: 0'])
        # 반복 실행은 Uzanto 힙/프레임을 매번 초기화한다.
        for nombro in range(12):
            maŝino.Komando('java Hello', ['\r\n55\r\n', 'Exit: 0'])
        maŝino.Komando('java Calc nope guest', ['NumberFormatException', 'Exit: 1'])
        maŝino.Komando('java Calc 6', ['ArrayIndexOutOfBoundsException', 'Exit: 1'])
        Redakti(maŝino, 'Calc.java', '''public class Calc {
 public static void main(String[] args) { while (true) { } }
}''')
        maŝino.Komando('javac Calc.java', ['Compiled:', 'Exit: 0'])
        maŝino.Komando('java Calc', ['instruction limit', 'Exit: 1'])
        maŝino.Komando('run hello after-java', ['USER MODE ring 3', 'after-java', 'Exit: 0'])
        Redakti(maŝino, 'Bad.class', 'garbage')
        maŝino.Komando('java Bad', ['JVM error:', 'Exit: 1'])
        maŝino.Komando('rm Bad.class', ['Removed'])
        maŝino.Komando('java Bad', ['cannot read class: -2'])
        # Redakti 입력의 넘친 부분을 잘라서 저장하지 않는다.
        Ruli = len(maŝino.기록)
        maŝino.직렬.sendall(b'edit Hello.java\n')
        maŝino.기다림('...> ', Ruli)
        Ruli = len(maŝino.기록)
        maŝino.직렬.sendall(b'x' * 129 + b'\n')
        maŝino.기다림('...> ', Ruli)
        maŝino.Komando('.save', ['Too much input; original preserved'])
        maŝino.Komando('javac Hello.java', ['Compiled:', 'Exit: 0'])
        Redakti(maŝino, 'Full.java', 'public class Full { public static void main(String[] args) {} }')
        for nombro in range(3):
            Redakti(maŝino, 'f' + str(nombro), 'occupied')
        maŝino.Komando('javac Full.java', ['cannot save class: -28', 'Exit: 1'])
        maŝino.Komando('java Hello', ['\r\n55\r\n', 'Exit: 0'])
        assert 'PANIC' not in maŝino.기록.decode('utf-8', 'replace')
        rezulto['serial'] = maŝino.기록.decode('utf-8', 'replace')
        print('PASS: {} guest compile/run, OpenJDK class verification, errors, repeat, limits'.format(종류))
        return rezulto
    finally:
        maŝino.Fermu()


def 주코드(datumo):
    """손상 시험용 main Code의 실제 Dosiero 오프셋/길이만 읽는다."""
    위치값 = 8
    def 짧():
        nonlocal 위치값
        Valoro = struct.unpack_from('>H', datumo, 위치값)[0]
        위치값 += 2
        return Valoro
    def 정():
        nonlocal 위치값
        Valoro = struct.unpack_from('>I', datumo, 위치값)[0]
        위치값 += 4
        return Valoro
    문자들 = {}
    for nombro in range(1, 짧()):
        종류 = datumo[위치값]
        위치값 += 1
        if 종류 == 1:
            longo = 짧()
            문자들[nombro] = datumo[위치값:위치값 + longo]
            위치값 += longo
        elif 종류 in (7, 8): 위치값 += 2
        elif 종류 in (3, 9, 10, 12): 위치값 += 4
        else: raise AssertionError(종류)
    위치값 += 6
    개수 = 짧()
    위치값 += 개수 * 2
    assert 짧() == 0
    for nombro in range(짧()):
        짧()
        Nomo = 짧()
        짧()
        for nombro in range(짧()):
            Atributo = 짧()
            Amplekso = 정()
            if 문자들[Nomo] == b'main' and 문자들[Atributo] == b'Code':
                return 위치값 + 8, struct.unpack_from('>I', datumo, 위치값 + 4)[0]
            위치값 += Amplekso
    raise AssertionError('main Code missing')


def 적재시험():
    with tempfile.TemporaryDirectory(prefix='jkoros-java-import-') as 임시:
        dosierujo = Path(임시)
        (dosierujo / 'build').mkdir()
        FONTO = dosierujo / 'Imported.java'
        FONTO.write_text('''public class Imported {
 public static void main(String[] args) {
  int[] values = new int[3];
  values[0] = 9; values[1] = -4; values[2] = 7;
  System.out.println("from OpenJDK: " + (values[0] + values[1] + values[2]));
  System.out.println(args[0].charAt(1));
  System.out.println("한글");
 }
}''')
        subprocess.run(['javac', '--release', '8', '-encoding', 'UTF-8', str(FONTO)], check=True)
        원본 = (dosierujo / 'Imported.class').read_bytes()
        kodo, longo = 주코드(원본)
        변형 = {}
        datumo = bytearray(원본); datumo[0] = 0; 변형['BadMagic'] = datumo
        datumo = bytearray(원본); datumo[7] = 61; 변형['BadVer'] = datumo
        datumo = bytearray(원본); datumo[8:10] = b'\xff\xff'; 변형['BadPool'] = datumo
        datumo = bytearray(원본); datumo[kodo:kodo + longo] = bytes(longo)
        datumo[kodo:kodo + 3] = b'\xa7\x00\x01'; datumo[kodo + longo - 1] = 177; 변형['BadJump'] = datumo
        datumo = bytearray(원본); datumo[kodo:kodo + longo] = bytes(longo)
        datumo[kodo] = 87; datumo[kodo + longo - 1] = 177; 변형['BadStack'] = datumo
        # Nomo 검사를 통과시켜 실제 실행 중의 스택 오류까지 검사한다.
        변형['BadStack'] = 변형['BadStack'].replace(b'Imported', b'BadStack')
        항목 = ['Imported.class=' + str(dosierujo / 'Imported.class'), 'Imported.java=' + str(FONTO)]
        for Nomo, datumo in 변형.items():
            Vojo = dosierujo / (Nomo + '.class'); Vojo.write_bytes(datumo)
            항목.append(Nomo + '.class=' + str(Vojo))
        묶음 = dosierujo / 'build/java-files.bin'
        subprocess.run([sys.executable, str(pozicio / 'Iloj/자바파일묶기.py'), '-o', str(묶음)] + 항목, check=True)
        subprocess.run(['as', '--32', '-o', str(dosierujo / 'user.o'), str(pozicio / '부팅/Uzanto.s')], cwd=str(dosierujo), check=True)
        커널 = dosierujo / 'kernel.elf'
        subprocess.run(['ld', '-m', 'elf_i386', '-T', str(pozicio / '부팅/배치.ld'), '-o', str(커널),
                        str(pozicio / 'build/boot.o'), str(pozicio / 'build/java.o'), str(dosierujo / 'user.o'), str(pozicio / 'build/apps.o')], check=True)
        maŝino = 가상기계(커널, reto=False)
        try:
            maŝino.Komando('java Imported guest', ['from OpenJDK: 12', '\r\nu\r\n', '한글', 'Exit: 0'])
            maŝino.Komando('cat Imported.java', ['int[] values = new int[3]'])
            for Nomo, 문구 in [('BadMagic', 'not a class file'), ('BadVer', 'supported class versions'),
                                 ('BadPool', 'constant pool limit'), ('BadJump', 'invalid branch target'), ('BadStack', 'operand stack underflow')]:
                maŝino.Komando('java ' + Nomo, [문구, 'Exit: 1'])
                maŝino.Komando('java Imported again', ['from OpenJDK: 12', 'Exit: 0'])
            print('PASS: OpenJDK -> guest class loading, int arrays, UTF-8, malformed classes')
            return maŝino.기록.decode('utf-8', 'replace')
        finally:
            maŝino.Fermu()


if __name__ == '__main__':
    해석 = argparse.ArgumentParser()
    해석.add_argument('--boot', choices=('elf', 'iso', 'both'), default='both')
    Argumentoj = 해석.parse_args()
    rezulto = {종류: 실행시험(종류) for 종류 in (('elf', 'iso') if Argumentoj.boot == 'both' else (Argumentoj.boot,))}
    rezulto['import'] = 적재시험()
    (pozicio / 'build/자바시험.json').write_text(json.dumps(rezulto, ensure_ascii=False, indent=2) + '\n')
