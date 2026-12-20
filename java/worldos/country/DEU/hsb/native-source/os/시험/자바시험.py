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
from 사용자통신시험 import 가상기계, Pozicija


def Wobdźěłać(기계, Mjeno, Wobsah, Składować=True):
    시작 = len(기계.기록)
    기계.직렬.sendall(('edit ' + Mjeno + '\n').encode())
    기계.기다림('...> ', 시작)
    for 줄 in Wobsah.splitlines():
        assert len(줄) <= 128
        시작 = len(기계.기록)
        기계.직렬.sendall((줄 + '\n').encode())
        기계.기다림('...> ', 시작)
    시작 = len(기계.기록)
    기계.직렬.sendall(b'.save\n' if Składować else b'.cancel\n')
    Wuslědk = 기계.기다림('jkoros> ', 시작)
    assert ('Saved:' if Składować else 'Cancelled; original preserved') in Wuslědk, Wuslědk


def 파일주소():
    Wuslědk = subprocess.check_output(['nm', '-n', str(Pozicija / 'build/kernel.elf')], universal_newlines=True)
    for 줄 in Wuslědk.splitlines():
        if 줄.endswith(' ram_files'):
            return int(줄.split()[0], 16)
    raise AssertionError('ram_files symbol missing')


def 게스트파일(기계, 슬롯, wulkosć_byte, 경로):
    # 시험 VM의 메모리에서 실제 생성한 파일을 읽어 독립 OpenJDK로 검증한다.
    Adresa = 파일주소() + 슬롯 * 16384
    기계.감시.sendall(('pmemsave 0x{:x} {} "{}"\n'.format(Adresa, wulkosć_byte, 경로)).encode())
    끝 = time.monotonic() + 5
    while time.monotonic() < 끝:
        if 경로.exists() and 경로.stat().st_size == wulkosć_byte:
            return 경로.read_bytes()
        time.sleep(0.03)
    raise AssertionError('guest file export failed')


def 실행시험(종류):
    기계 = 가상기계(Pozicija / ('build/kernel.elf' if 종류 == 'elf' else 'build/kernel.iso'), 종류, 망=False)
    Wuslědk = {}
    try:
        기계.명령('javac -version', ['subset compiler; not OpenJDK', 'Exit: 0'])
        기계.명령('java -version', ['class 45..52 subset; not OpenJDK', 'Exit: 0'])
        기계.명령('javac Hello.java', ['Compiled: Hello.class', 'Exit: 0'])
        기계.명령('java Hello', ['Hello from jkoros JVM!', '\r\n55\r\n', 'Exit: 0'])
        기계.명령('java Missing', ['cannot read class: -2', 'Exit: 1'])
        기계.명령('javac Missing.java', ['cannot read source: -2', 'Exit: 1'])
        기계.명령('javac Hello.class', ['expected FILE.java', 'Exit: 2'])
        Wobsah = '''public class Calc {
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
        Wobdźěłać(기계, 'Calc.java', Wobsah)
        기계.명령('javac Calc.java', ['Compiled: Calc.class', 'Exit: 0'])
        기대 = ['720', '21', '0', 'true', 'false', 'true', '-2147483648', 'guest', '5', '2',
                'sum=21', '12xfalse', 'logic=true', 'b', 'letter=b', '20']
        Wudaće = 기계.명령('java Calc 6 guest', ['\r\n' + '\r\n'.join(기대) + '\r\n', 'Exit: 0'])
        Wuslědk['guest_output'] = Wudaće
        Lisćina = 기계.명령('ls', ['Calc.class'])
        wulkosć_byte = int(re.search(r'Calc\.class\s+(\d+) bytes', Lisćina).group(1))
        with tempfile.TemporaryDirectory(prefix='jkoros-java-cross-') as rjadowak:
            경로 = Path(rjadowak) / 'Calc.class'
            자료 = 게스트파일(기계, 3, wulkosć_byte, 경로)
            실제 = subprocess.check_output(['java', '-Xverify:all', '-cp', rjadowak, 'Calc', '6', 'guest'], universal_newlines=True)
            assert 실제.splitlines() == 기대, 실제
            Wuslědk['class_sha256'] = hashlib.sha256(자료).hexdigest()
            Wuslědk['openjdk_output'] = 실제
        # 실패한 Wobdźěłać/컴파일은 기존 class를 보존한다.
        Wobdźěłać(기계, 'Calc.java', 'not Java at all', Składować=False)
        기계.명령('javac Calc.java', ['Compiled:', 'Exit: 0'])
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
            Wobdźěłać(기계, 'Calc.java', 잘못)
            기계.명령('javac Calc.java', ['javac error:', 'Exit: 1'])
            기계.명령('java Calc 6 guest', ['\r\n720\r\n', 'Exit: 0'])
        # 반복 실행은 Wužiwar 힙/프레임을 매번 초기화한다.
        for čisło in range(12):
            기계.명령('java Hello', ['\r\n55\r\n', 'Exit: 0'])
        기계.명령('java Calc nope guest', ['NumberFormatException', 'Exit: 1'])
        기계.명령('java Calc 6', ['ArrayIndexOutOfBoundsException', 'Exit: 1'])
        Wobdźěłać(기계, 'Calc.java', '''public class Calc {
 public static void main(String[] args) { while (true) { } }
}''')
        기계.명령('javac Calc.java', ['Compiled:', 'Exit: 0'])
        기계.명령('java Calc', ['instruction limit', 'Exit: 1'])
        기계.명령('run hello after-java', ['USER MODE ring 3', 'after-java', 'Exit: 0'])
        Wobdźěłać(기계, 'Bad.class', 'garbage')
        기계.명령('java Bad', ['JVM error:', 'Exit: 1'])
        기계.명령('rm Bad.class', ['Removed'])
        기계.명령('java Bad', ['cannot read class: -2'])
        # Wobdźěłać 입력의 넘친 부분을 잘라서 저장하지 않는다.
        시작 = len(기계.기록)
        기계.직렬.sendall(b'edit Hello.java\n')
        기계.기다림('...> ', 시작)
        시작 = len(기계.기록)
        기계.직렬.sendall(b'x' * 129 + b'\n')
        기계.기다림('...> ', 시작)
        기계.명령('.save', ['Too much input; original preserved'])
        기계.명령('javac Hello.java', ['Compiled:', 'Exit: 0'])
        Wobdźěłać(기계, 'Full.java', 'public class Full { public static void main(String[] args) {} }')
        for čisło in range(3):
            Wobdźěłać(기계, 'f' + str(čisło), 'occupied')
        기계.명령('javac Full.java', ['cannot save class: -28', 'Exit: 1'])
        기계.명령('java Hello', ['\r\n55\r\n', 'Exit: 0'])
        assert 'PANIC' not in 기계.기록.decode('utf-8', 'replace')
        Wuslědk['serial'] = 기계.기록.decode('utf-8', 'replace')
        print('PASS: {} guest compile/run, OpenJDK class verification, errors, repeat, limits'.format(종류))
        return Wuslědk
    finally:
        기계.Začinić()


def 주코드(자료):
    """손상 시험용 main Code의 실제 Dataja 오프셋/길이만 읽는다."""
    위치값 = 8
    def 짧():
        nonlocal 위치값
        Hódnota = struct.unpack_from('>H', 자료, 위치값)[0]
        위치값 += 2
        return Hódnota
    def 정():
        nonlocal 위치값
        Hódnota = struct.unpack_from('>I', 자료, 위치값)[0]
        위치값 += 4
        return Hódnota
    문자들 = {}
    for čisło in range(1, 짧()):
        종류 = 자료[위치값]
        위치값 += 1
        if 종류 == 1:
            dołhota = 짧()
            문자들[čisło] = 자료[위치값:위치값 + dołhota]
            위치값 += dołhota
        elif 종류 in (7, 8): 위치값 += 2
        elif 종류 in (3, 9, 10, 12): 위치값 += 4
        else: raise AssertionError(종류)
    위치값 += 6
    개수 = 짧()
    위치값 += 개수 * 2
    assert 짧() == 0
    for čisło in range(짧()):
        짧()
        Mjeno = 짧()
        짧()
        for čisło in range(짧()):
            Atribut = 짧()
            wulkosć_byte = 정()
            if 문자들[Mjeno] == b'main' and 문자들[Atribut] == b'Code':
                return 위치값 + 8, struct.unpack_from('>I', 자료, 위치값 + 4)[0]
            위치값 += wulkosć_byte
    raise AssertionError('main Code missing')


def 적재시험():
    with tempfile.TemporaryDirectory(prefix='jkoros-java-import-') as 임시:
        rjadowak = Path(임시)
        (rjadowak / 'build').mkdir()
        Žórłowy_kod = rjadowak / 'Imported.java'
        Žórłowy_kod.write_text('''public class Imported {
 public static void main(String[] args) {
  int[] values = new int[3];
  values[0] = 9; values[1] = -4; values[2] = 7;
  System.out.println("from OpenJDK: " + (values[0] + values[1] + values[2]));
  System.out.println(args[0].charAt(1));
  System.out.println("한글");
 }
}''')
        subprocess.run(['javac', '--release', '8', '-encoding', 'UTF-8', str(Žórłowy_kod)], check=True)
        원본 = (rjadowak / 'Imported.class').read_bytes()
        코드, dołhota = 주코드(원본)
        변형 = {}
        자료 = bytearray(원본); 자료[0] = 0; 변형['BadMagic'] = 자료
        자료 = bytearray(원본); 자료[7] = 61; 변형['BadVer'] = 자료
        자료 = bytearray(원본); 자료[8:10] = b'\xff\xff'; 변형['BadPool'] = 자료
        자료 = bytearray(원본); 자료[코드:코드 + dołhota] = bytes(dołhota)
        자료[코드:코드 + 3] = b'\xa7\x00\x01'; 자료[코드 + dołhota - 1] = 177; 변형['BadJump'] = 자료
        자료 = bytearray(원본); 자료[코드:코드 + dołhota] = bytes(dołhota)
        자료[코드] = 87; 자료[코드 + dołhota - 1] = 177; 변형['BadStack'] = 자료
        # Mjeno 검사를 통과시켜 실제 실행 중의 스택 오류까지 검사한다.
        변형['BadStack'] = 변형['BadStack'].replace(b'Imported', b'BadStack')
        항목 = ['Imported.class=' + str(rjadowak / 'Imported.class'), 'Imported.java=' + str(Žórłowy_kod)]
        for Mjeno, 자료 in 변형.items():
            경로 = rjadowak / (Mjeno + '.class'); 경로.write_bytes(자료)
            항목.append(Mjeno + '.class=' + str(경로))
        묶음 = rjadowak / 'build/java-files.bin'
        subprocess.run([sys.executable, str(Pozicija / 'Nastroje/자바파일묶기.py'), '-o', str(묶음)] + 항목, check=True)
        subprocess.run(['as', '--32', '-o', str(rjadowak / 'user.o'), str(Pozicija / '부팅/Wužiwar.s')], cwd=str(rjadowak), check=True)
        커널 = rjadowak / 'kernel.elf'
        subprocess.run(['ld', '-m', 'elf_i386', '-T', str(Pozicija / '부팅/배치.ld'), '-o', str(커널),
                        str(Pozicija / 'build/boot.o'), str(Pozicija / 'build/java.o'), str(rjadowak / 'user.o'), str(Pozicija / 'build/apps.o')], check=True)
        기계 = 가상기계(커널, 망=False)
        try:
            기계.명령('java Imported guest', ['from OpenJDK: 12', '\r\nu\r\n', '한글', 'Exit: 0'])
            기계.명령('cat Imported.java', ['int[] values = new int[3]'])
            for Mjeno, 문구 in [('BadMagic', 'not a class file'), ('BadVer', 'supported class versions'),
                                 ('BadPool', 'constant pool limit'), ('BadJump', 'invalid branch target'), ('BadStack', 'operand stack underflow')]:
                기계.명령('java ' + Mjeno, [문구, 'Exit: 1'])
                기계.명령('java Imported again', ['from OpenJDK: 12', 'Exit: 0'])
            print('PASS: OpenJDK -> guest class loading, int arrays, UTF-8, malformed classes')
            return 기계.기록.decode('utf-8', 'replace')
        finally:
            기계.Začinić()


if __name__ == '__main__':
    해석 = argparse.ArgumentParser()
    해석.add_argument('--boot', choices=('elf', 'iso', 'both'), default='both')
    인수 = 해석.parse_args()
    Wuslědk = {종류: 실행시험(종류) for 종류 in (('elf', 'iso') if 인수.boot == 'both' else (인수.boot,))}
    Wuslědk['import'] = 적재시험()
    (Pozicija / 'build/자바시험.json').write_text(json.dumps(Wuslědk, ensure_ascii=False, indent=2) + '\n')
