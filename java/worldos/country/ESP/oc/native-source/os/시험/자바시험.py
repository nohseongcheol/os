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
from 사용자통신시험 import 가상기계, Posicion


def Modificar(maquina, Nom, Contengut, Sauva=True):
    Executar_2 = len(maquina.기록)
    maquina.직렬.sendall(('edit ' + Nom + '\n').encode())
    maquina.기다림('...> ', Executar_2)
    for Linha in Contengut.splitlines():
        assert len(Linha) <= 128
        Executar_2 = len(maquina.기록)
        maquina.직렬.sendall((Linha + '\n').encode())
        maquina.기다림('...> ', Executar_2)
    Executar_2 = len(maquina.기록)
    maquina.직렬.sendall(b'.save\n' if Sauva else b'.cancel\n')
    resultat = maquina.기다림('jkoros> ', Executar_2)
    assert ('Saved:' if Sauva else 'Cancelled; original preserved') in resultat, resultat


def 파일주소():
    resultat = subprocess.check_output(['nm', '-n', str(Posicion / 'build/kernel.elf')], universal_newlines=True)
    for Linha in resultat.splitlines():
        if Linha.endswith(' ram_files'):
            return int(Linha.split()[0], 16)
    raise AssertionError('ram_files symbol missing')


def 게스트파일(maquina, 슬롯, Talha, CAMIN):
    # 시험 VM의 메모리에서 실제 생성한 파일을 읽어 독립 OpenJDK로 검증한다.
    Adreça = 파일주소() + 슬롯 * 16384
    maquina.감시.sendall(('pmemsave 0x{:x} {} "{}"\n'.format(Adreça, Talha, CAMIN)).encode())
    끝 = time.monotonic() + 5
    while time.monotonic() < 끝:
        if CAMIN.exists() and CAMIN.stat().st_size == Talha:
            return CAMIN.read_bytes()
        time.sleep(0.03)
    raise AssertionError('guest file export failed')


def 실행시험(종류):
    maquina = 가상기계(Posicion / ('build/kernel.elf' if 종류 == 'elf' else 'build/kernel.iso'), 종류, 망=False)
    resultat = {}
    try:
        maquina.Comanda('javac -version', ['subset compiler; not OpenJDK', 'Exit: 0'])
        maquina.Comanda('java -version', ['class 45..52 subset; not OpenJDK', 'Exit: 0'])
        maquina.Comanda('javac Hello.java', ['Compiled: Hello.class', 'Exit: 0'])
        maquina.Comanda('java Hello', ['Hello from jkoros JVM!', '\r\n55\r\n', 'Exit: 0'])
        maquina.Comanda('java Missing', ['cannot read class: -2', 'Exit: 1'])
        maquina.Comanda('javac Missing.java', ['cannot read source: -2', 'Exit: 1'])
        maquina.Comanda('javac Hello.class', ['expected FILE.java', 'Exit: 2'])
        Contengut = '''public class Calc {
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
        Modificar(maquina, 'Calc.java', Contengut)
        maquina.Comanda('javac Calc.java', ['Compiled: Calc.class', 'Exit: 0'])
        기대 = ['720', '21', '0', 'true', 'false', 'true', '-2147483648', 'guest', '5', '2',
                'sum=21', '12xfalse', 'logic=true', 'b', 'letter=b', '20']
        Sortida = maquina.Comanda('java Calc 6 guest', ['\r\n' + '\r\n'.join(기대) + '\r\n', 'Exit: 0'])
        resultat['guest_output'] = Sortida
        Lista = maquina.Comanda('ls', ['Calc.class'])
        Talha = int(re.search(r'Calc\.class\s+(\d+) bytes', Lista).group(1))
        with tempfile.TemporaryDirectory(prefix='jkoros-java-cross-') as 폴더:
            CAMIN = Path(폴더) / 'Calc.class'
            자료 = 게스트파일(maquina, 3, Talha, CAMIN)
            실제 = subprocess.check_output(['java', '-Xverify:all', '-cp', 폴더, 'Calc', '6', 'guest'], universal_newlines=True)
            assert 실제.splitlines() == 기대, 실제
            resultat['class_sha256'] = hashlib.sha256(자료).hexdigest()
            resultat['openjdk_output'] = 실제
        # 실패한 Modificar/컴파일은 기존 class를 보존한다.
        Modificar(maquina, 'Calc.java', 'not Java at all', Sauva=False)
        maquina.Comanda('javac Calc.java', ['Compiled:', 'Exit: 0'])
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
            Modificar(maquina, 'Calc.java', 잘못)
            maquina.Comanda('javac Calc.java', ['javac error:', 'Exit: 1'])
            maquina.Comanda('java Calc 6 guest', ['\r\n720\r\n', 'Exit: 0'])
        # 반복 실행은 Utilizaire 힙/프레임을 매번 초기화한다.
        for 수 in range(12):
            maquina.Comanda('java Hello', ['\r\n55\r\n', 'Exit: 0'])
        maquina.Comanda('java Calc nope guest', ['NumberFormatException', 'Exit: 1'])
        maquina.Comanda('java Calc 6', ['ArrayIndexOutOfBoundsException', 'Exit: 1'])
        Modificar(maquina, 'Calc.java', '''public class Calc {
 public static void main(String[] args) { while (true) { } }
}''')
        maquina.Comanda('javac Calc.java', ['Compiled:', 'Exit: 0'])
        maquina.Comanda('java Calc', ['instruction limit', 'Exit: 1'])
        maquina.Comanda('run hello after-java', ['USER MODE ring 3', 'after-java', 'Exit: 0'])
        Modificar(maquina, 'Bad.class', 'garbage')
        maquina.Comanda('java Bad', ['JVM error:', 'Exit: 1'])
        maquina.Comanda('rm Bad.class', ['Removed'])
        maquina.Comanda('java Bad', ['cannot read class: -2'])
        # Modificar 입력의 넘친 부분을 잘라서 저장하지 않는다.
        Executar_2 = len(maquina.기록)
        maquina.직렬.sendall(b'edit Hello.java\n')
        maquina.기다림('...> ', Executar_2)
        Executar_2 = len(maquina.기록)
        maquina.직렬.sendall(b'x' * 129 + b'\n')
        maquina.기다림('...> ', Executar_2)
        maquina.Comanda('.save', ['Too much input; original preserved'])
        maquina.Comanda('javac Hello.java', ['Compiled:', 'Exit: 0'])
        Modificar(maquina, 'Full.java', 'public class Full { public static void main(String[] args) {} }')
        for 수 in range(3):
            Modificar(maquina, 'f' + str(수), 'occupied')
        maquina.Comanda('javac Full.java', ['cannot save class: -28', 'Exit: 1'])
        maquina.Comanda('java Hello', ['\r\n55\r\n', 'Exit: 0'])
        assert 'PANIC' not in maquina.기록.decode('utf-8', 'replace')
        resultat['serial'] = maquina.기록.decode('utf-8', 'replace')
        print('PASS: {} guest compile/run, OpenJDK class verification, errors, repeat, limits'.format(종류))
        return resultat
    finally:
        maquina.Tampar()


def 주코드(자료):
    """손상 시험용 main Code의 실제 Fichièr 오프셋/길이만 읽는다."""
    위치값 = 8
    def 짧():
        nonlocal 위치값
        Valor = struct.unpack_from('>H', 자료, 위치값)[0]
        위치값 += 2
        return Valor
    def 정():
        nonlocal 위치값
        Valor = struct.unpack_from('>I', 자료, 위치값)[0]
        위치값 += 4
        return Valor
    문자들 = {}
    for 수 in range(1, 짧()):
        종류 = 자료[위치값]
        위치값 += 1
        if 종류 == 1:
            longor = 짧()
            문자들[수] = 자료[위치값:위치값 + longor]
            위치값 += longor
        elif 종류 in (7, 8): 위치값 += 2
        elif 종류 in (3, 9, 10, 12): 위치값 += 4
        else: raise AssertionError(종류)
    위치값 += 6
    개수 = 짧()
    위치값 += 개수 * 2
    assert 짧() == 0
    for 수 in range(짧()):
        짧()
        Nom = 짧()
        짧()
        for 수 in range(짧()):
            Atribut = 짧()
            Talha = 정()
            if 문자들[Nom] == b'main' and 문자들[Atribut] == b'Code':
                return 위치값 + 8, struct.unpack_from('>I', 자료, 위치값 + 4)[0]
            위치값 += Talha
    raise AssertionError('main Code missing')


def 적재시험():
    with tempfile.TemporaryDirectory(prefix='jkoros-java-import-') as 임시:
        폴더 = Path(임시)
        (폴더 / 'build').mkdir()
        Sorga = 폴더 / 'Imported.java'
        Sorga.write_text('''public class Imported {
 public static void main(String[] args) {
  int[] values = new int[3];
  values[0] = 9; values[1] = -4; values[2] = 7;
  System.out.println("from OpenJDK: " + (values[0] + values[1] + values[2]));
  System.out.println(args[0].charAt(1));
  System.out.println("한글");
 }
}''')
        subprocess.run(['javac', '--release', '8', '-encoding', 'UTF-8', str(Sorga)], check=True)
        원본 = (폴더 / 'Imported.class').read_bytes()
        còdi, longor = 주코드(원본)
        변형 = {}
        자료 = bytearray(원본); 자료[0] = 0; 변형['BadMagic'] = 자료
        자료 = bytearray(원본); 자료[7] = 61; 변형['BadVer'] = 자료
        자료 = bytearray(원본); 자료[8:10] = b'\xff\xff'; 변형['BadPool'] = 자료
        자료 = bytearray(원본); 자료[còdi:còdi + longor] = bytes(longor)
        자료[còdi:còdi + 3] = b'\xa7\x00\x01'; 자료[còdi + longor - 1] = 177; 변형['BadJump'] = 자료
        자료 = bytearray(원본); 자료[còdi:còdi + longor] = bytes(longor)
        자료[còdi] = 87; 자료[còdi + longor - 1] = 177; 변형['BadStack'] = 자료
        # Nom 검사를 통과시켜 실제 실행 중의 스택 오류까지 검사한다.
        변형['BadStack'] = 변형['BadStack'].replace(b'Imported', b'BadStack')
        항목 = ['Imported.class=' + str(폴더 / 'Imported.class'), 'Imported.java=' + str(Sorga)]
        for Nom, 자료 in 변형.items():
            CAMIN = 폴더 / (Nom + '.class'); CAMIN.write_bytes(자료)
            항목.append(Nom + '.class=' + str(CAMIN))
        묶음 = 폴더 / 'build/java-files.bin'
        subprocess.run([sys.executable, str(Posicion / 'Aisinas/자바파일묶기.py'), '-o', str(묶음)] + 항목, check=True)
        subprocess.run(['as', '--32', '-o', str(폴더 / 'user.o'), str(Posicion / '부팅/Utilizaire.s')], cwd=str(폴더), check=True)
        커널 = 폴더 / 'kernel.elf'
        subprocess.run(['ld', '-m', 'elf_i386', '-T', str(Posicion / '부팅/배치.ld'), '-o', str(커널),
                        str(Posicion / 'build/boot.o'), str(Posicion / 'build/java.o'), str(폴더 / 'user.o'), str(Posicion / 'build/apps.o')], check=True)
        maquina = 가상기계(커널, 망=False)
        try:
            maquina.Comanda('java Imported guest', ['from OpenJDK: 12', '\r\nu\r\n', '한글', 'Exit: 0'])
            maquina.Comanda('cat Imported.java', ['int[] values = new int[3]'])
            for Nom, 문구 in [('BadMagic', 'not a class file'), ('BadVer', 'supported class versions'),
                                 ('BadPool', 'constant pool limit'), ('BadJump', 'invalid branch target'), ('BadStack', 'operand stack underflow')]:
                maquina.Comanda('java ' + Nom, [문구, 'Exit: 1'])
                maquina.Comanda('java Imported again', ['from OpenJDK: 12', 'Exit: 0'])
            print('PASS: OpenJDK -> guest class loading, int arrays, UTF-8, malformed classes')
            return maquina.기록.decode('utf-8', 'replace')
        finally:
            maquina.Tampar()


if __name__ == '__main__':
    해석 = argparse.ArgumentParser()
    해석.add_argument('--boot', choices=('elf', 'iso', 'both'), default='both')
    인수 = 해석.parse_args()
    resultat = {종류: 실행시험(종류) for 종류 in (('elf', 'iso') if 인수.boot == 'both' else (인수.boot,))}
    resultat['import'] = 적재시험()
    (Posicion / 'build/자바시험.json').write_text(json.dumps(resultat, ensure_ascii=False, indent=2) + '\n')
