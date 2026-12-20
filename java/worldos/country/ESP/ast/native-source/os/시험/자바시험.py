#!/usr/bin/env python3
"""ELF/ISO 게스트 javac->class->java, OpenJDK 교차 실행, fallu/자원 경계 시험."""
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
from 사용자통신시험 import 가상기계, Posición


def Editar(máquina, Nome, Conteníu, 저장=True):
    Executar_2 = len(máquina.기록)
    máquina.직렬.sendall(('edit ' + Nome + '\n').encode())
    máquina.기다림('...> ', Executar_2)
    for Llinia in Conteníu.splitlines():
        assert len(Llinia) <= 128
        Executar_2 = len(máquina.기록)
        máquina.직렬.sendall((Llinia + '\n').encode())
        máquina.기다림('...> ', Executar_2)
    Executar_2 = len(máquina.기록)
    máquina.직렬.sendall(b'.save\n' if 저장 else b'.cancel\n')
    resultáu = máquina.기다림('jkoros> ', Executar_2)
    assert ('Saved:' if 저장 else 'Cancelled; original preserved') in resultáu, resultáu


def 파일주소():
    resultáu = subprocess.check_output(['nm', '-n', str(Posición / 'build/kernel.elf')], universal_newlines=True)
    for Llinia in resultáu.splitlines():
        if Llinia.endswith(' ram_files'):
            return int(Llinia.split()[0], 16)
    raise AssertionError('ram_files symbol missing')


def 게스트파일(máquina, 슬롯, Tamañu, Camín):
    # 시험 VM의 메모리에서 실제 생성한 파일을 읽어 독립 OpenJDK로 검증한다.
    Señes = 파일주소() + 슬롯 * 16384
    máquina.감시.sendall(('pmemsave 0x{:x} {} "{}"\n'.format(Señes, Tamañu, Camín)).encode())
    끝 = time.monotonic() + 5
    while time.monotonic() < 끝:
        if Camín.exists() and Camín.stat().st_size == Tamañu:
            return Camín.read_bytes()
        time.sleep(0.03)
    raise AssertionError('guest file export failed')


def 실행시험(clas):
    máquina = 가상기계(Posición / ('build/kernel.elf' if clas == 'elf' else 'build/kernel.iso'), clas, 망=False)
    resultáu = {}
    try:
        máquina.Comandu('javac -version', ['subset compiler; not OpenJDK', 'Exit: 0'])
        máquina.Comandu('java -version', ['class 45..52 subset; not OpenJDK', 'Exit: 0'])
        máquina.Comandu('javac Hello.java', ['Compiled: Hello.class', 'Exit: 0'])
        máquina.Comandu('java Hello', ['Hello from jkoros JVM!', '\r\n55\r\n', 'Exit: 0'])
        máquina.Comandu('java Missing', ['cannot read class: -2', 'Exit: 1'])
        máquina.Comandu('javac Missing.java', ['cannot read source: -2', 'Exit: 1'])
        máquina.Comandu('javac Hello.class', ['expected FILE.java', 'Exit: 2'])
        Conteníu = '''public class Calc {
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
        Editar(máquina, 'Calc.java', Conteníu)
        máquina.Comandu('javac Calc.java', ['Compiled: Calc.class', 'Exit: 0'])
        기대 = ['720', '21', '0', 'true', 'false', 'true', '-2147483648', 'guest', '5', '2',
                'sum=21', '12xfalse', 'logic=true', 'b', 'letter=b', '20']
        Salida = máquina.Comandu('java Calc 6 guest', ['\r\n' + '\r\n'.join(기대) + '\r\n', 'Exit: 0'])
        resultáu['guest_output'] = Salida
        llista = máquina.Comandu('ls', ['Calc.class'])
        Tamañu = int(re.search(r'Calc\.class\s+(\d+) bytes', llista).group(1))
        with tempfile.TemporaryDirectory(prefix='jkoros-java-cross-') as 폴더:
            Camín = Path(폴더) / 'Calc.class'
            자료 = 게스트파일(máquina, 3, Tamañu, Camín)
            실제 = subprocess.check_output(['java', '-Xverify:all', '-cp', 폴더, 'Calc', '6', 'guest'], universal_newlines=True)
            assert 실제.splitlines() == 기대, 실제
            resultáu['class_sha256'] = hashlib.sha256(자료).hexdigest()
            resultáu['openjdk_output'] = 실제
        # 실패한 Editar/컴파일은 기존 class를 보존한다.
        Editar(máquina, 'Calc.java', 'not Java at all', 저장=False)
        máquina.Comandu('javac Calc.java', ['Compiled:', 'Exit: 0'])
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
            Editar(máquina, 'Calc.java', 잘못)
            máquina.Comandu('javac Calc.java', ['javac error:', 'Exit: 1'])
            máquina.Comandu('java Calc 6 guest', ['\r\n720\r\n', 'Exit: 0'])
        # 반복 실행은 Usuariu 힙/프레임을 매번 초기화한다.
        for 수 in range(12):
            máquina.Comandu('java Hello', ['\r\n55\r\n', 'Exit: 0'])
        máquina.Comandu('java Calc nope guest', ['NumberFormatException', 'Exit: 1'])
        máquina.Comandu('java Calc 6', ['ArrayIndexOutOfBoundsException', 'Exit: 1'])
        Editar(máquina, 'Calc.java', '''public class Calc {
 public static void main(String[] args) { while (true) { } }
}''')
        máquina.Comandu('javac Calc.java', ['Compiled:', 'Exit: 0'])
        máquina.Comandu('java Calc', ['instruction limit', 'Exit: 1'])
        máquina.Comandu('run hello after-java', ['USER MODE ring 3', 'after-java', 'Exit: 0'])
        Editar(máquina, 'Bad.class', 'garbage')
        máquina.Comandu('java Bad', ['JVM error:', 'Exit: 1'])
        máquina.Comandu('rm Bad.class', ['Removed'])
        máquina.Comandu('java Bad', ['cannot read class: -2'])
        # Editar 입력의 넘친 부분을 잘라서 저장하지 않는다.
        Executar_2 = len(máquina.기록)
        máquina.직렬.sendall(b'edit Hello.java\n')
        máquina.기다림('...> ', Executar_2)
        Executar_2 = len(máquina.기록)
        máquina.직렬.sendall(b'x' * 129 + b'\n')
        máquina.기다림('...> ', Executar_2)
        máquina.Comandu('.save', ['Too much input; original preserved'])
        máquina.Comandu('javac Hello.java', ['Compiled:', 'Exit: 0'])
        Editar(máquina, 'Full.java', 'public class Full { public static void main(String[] args) {} }')
        for 수 in range(3):
            Editar(máquina, 'f' + str(수), 'occupied')
        máquina.Comandu('javac Full.java', ['cannot save class: -28', 'Exit: 1'])
        máquina.Comandu('java Hello', ['\r\n55\r\n', 'Exit: 0'])
        assert 'PANIC' not in máquina.기록.decode('utf-8', 'replace')
        resultáu['serial'] = máquina.기록.decode('utf-8', 'replace')
        print('PASS: {} guest compile/run, OpenJDK class verification, errors, repeat, limits'.format(clas))
        return resultáu
    finally:
        máquina.Zarrar()


def 주코드(자료):
    """손상 시험용 main Code의 실제 Ficheru 오프셋/길이만 읽는다."""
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
        clas = 자료[위치값]
        위치값 += 1
        if clas == 1:
            llonxitú = 짧()
            문자들[수] = 자료[위치값:위치값 + llonxitú]
            위치값 += llonxitú
        elif clas in (7, 8): 위치값 += 2
        elif clas in (3, 9, 10, 12): 위치값 += 4
        else: raise AssertionError(clas)
    위치값 += 6
    개수 = 짧()
    위치값 += 개수 * 2
    assert 짧() == 0
    for 수 in range(짧()):
        짧()
        Nome = 짧()
        짧()
        for 수 in range(짧()):
            Atributu = 짧()
            Tamañu = 정()
            if 문자들[Nome] == b'main' and 문자들[Atributu] == b'Code':
                return 위치값 + 8, struct.unpack_from('>I', 자료, 위치값 + 4)[0]
            위치값 += Tamañu
    raise AssertionError('main Code missing')


def 적재시험():
    with tempfile.TemporaryDirectory(prefix='jkoros-java-import-') as 임시:
        폴더 = Path(임시)
        (폴더 / 'build').mkdir()
        FONTE = 폴더 / 'Imported.java'
        FONTE.write_text('''public class Imported {
 public static void main(String[] args) {
  int[] values = new int[3];
  values[0] = 9; values[1] = -4; values[2] = 7;
  System.out.println("from OpenJDK: " + (values[0] + values[1] + values[2]));
  System.out.println(args[0].charAt(1));
  System.out.println("한글");
 }
}''')
        subprocess.run(['javac', '--release', '8', '-encoding', 'UTF-8', str(FONTE)], check=True)
        원본 = (폴더 / 'Imported.class').read_bytes()
        códigu, llonxitú = 주코드(원본)
        변형 = {}
        자료 = bytearray(원본); 자료[0] = 0; 변형['BadMagic'] = 자료
        자료 = bytearray(원본); 자료[7] = 61; 변형['BadVer'] = 자료
        자료 = bytearray(원본); 자료[8:10] = b'\xff\xff'; 변형['BadPool'] = 자료
        자료 = bytearray(원본); 자료[códigu:códigu + llonxitú] = bytes(llonxitú)
        자료[códigu:códigu + 3] = b'\xa7\x00\x01'; 자료[códigu + llonxitú - 1] = 177; 변형['BadJump'] = 자료
        자료 = bytearray(원본); 자료[códigu:códigu + llonxitú] = bytes(llonxitú)
        자료[códigu] = 87; 자료[códigu + llonxitú - 1] = 177; 변형['BadStack'] = 자료
        # Nome 검사를 통과시켜 실제 실행 중의 스택 오류까지 검사한다.
        변형['BadStack'] = 변형['BadStack'].replace(b'Imported', b'BadStack')
        항목 = ['Imported.class=' + str(폴더 / 'Imported.class'), 'Imported.java=' + str(FONTE)]
        for Nome, 자료 in 변형.items():
            Camín = 폴더 / (Nome + '.class'); Camín.write_bytes(자료)
            항목.append(Nome + '.class=' + str(Camín))
        묶음 = 폴더 / 'build/java-files.bin'
        subprocess.run([sys.executable, str(Posición / 'Ferramientes/자바파일묶기.py'), '-o', str(묶음)] + 항목, check=True)
        subprocess.run(['as', '--32', '-o', str(폴더 / 'user.o'), str(Posición / '부팅/Usuariu.s')], cwd=str(폴더), check=True)
        커널 = 폴더 / 'kernel.elf'
        subprocess.run(['ld', '-m', 'elf_i386', '-T', str(Posición / '부팅/배치.ld'), '-o', str(커널),
                        str(Posición / 'build/boot.o'), str(Posición / 'build/java.o'), str(폴더 / 'user.o'), str(Posición / 'build/apps.o')], check=True)
        máquina = 가상기계(커널, 망=False)
        try:
            máquina.Comandu('java Imported guest', ['from OpenJDK: 12', '\r\nu\r\n', '한글', 'Exit: 0'])
            máquina.Comandu('cat Imported.java', ['int[] values = new int[3]'])
            for Nome, 문구 in [('BadMagic', 'not a class file'), ('BadVer', 'supported class versions'),
                                 ('BadPool', 'constant pool limit'), ('BadJump', 'invalid branch target'), ('BadStack', 'operand stack underflow')]:
                máquina.Comandu('java ' + Nome, [문구, 'Exit: 1'])
                máquina.Comandu('java Imported again', ['from OpenJDK: 12', 'Exit: 0'])
            print('PASS: OpenJDK -> guest class loading, int arrays, UTF-8, malformed classes')
            return máquina.기록.decode('utf-8', 'replace')
        finally:
            máquina.Zarrar()


if __name__ == '__main__':
    해석 = argparse.ArgumentParser()
    해석.add_argument('--boot', choices=('elf', 'iso', 'both'), default='both')
    Argumentu = 해석.parse_args()
    resultáu = {clas: 실행시험(clas) for clas in (('elf', 'iso') if Argumentu.boot == 'both' else (Argumentu.boot,))}
    resultáu['import'] = 적재시험()
    (Posición / 'build/자바시험.json').write_text(json.dumps(resultáu, ensure_ascii=False, indent=2) + '\n')
