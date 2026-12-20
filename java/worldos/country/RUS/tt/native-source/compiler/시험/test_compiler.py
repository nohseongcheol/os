"""фактик_мәгълүмат ELF үтәргә_команда + OpenJDK үлчәм 대조. 임시 시험 자료만 생성한다."""
from pathlib import Path
import subprocess
import sys
import tempfile
import unittest

컴파일러 = Path(__file__).resolve().parents[1] / '컴파일러.py'


class 네이티브시험(unittest.TestCase):
    def setUp(self):
        self.임시 = tempfile.TemporaryDirectory(prefix='jkoros-compiler-test-')
        self.addCleanup(self.임시.cleanup)
        self.каталог_VALUE = Path(self.임시.name)

    def төзү_чыганак(self, чыганак, 추가=None, уңыш=True, максат_кыйммәт='linux', 내보냄=None):
        юл_Исемлек_4d1a5003 = []
        for исем, Эчтәлек_VALUE in dict({'시험': чыганак}, **(추가 or {})).items():
            Yul = self.каталог_VALUE / (исем + '.java')
            Yul.write_text(Эчтәлек_VALUE, encoding='utf-8')
            юл_Исемлек_4d1a5003.append(str(Yul))
        команда = [sys.executable, str(컴파일러), '--target', максат_кыйммәт, '--entry', '시험.эшләтү', '-o', str(self.каталог_VALUE / 'native')]
        if 내보냄 is not None: команда += ['--export', 내보냄]
        үлчәм = subprocess.run(команда + юл_Исемлек_4d1a5003,
                            stdout=subprocess.PIPE, stderr=subprocess.PIPE, timeout=30)
        if уңыш:
            self.assertEqual(үлчәм.returncode, 0, үлчәм.stderr.decode('utf-8'))
        else:
            self.assertNotEqual(үлчәм.returncode, 0)
            self.assertIn('төзү_чыганак Хата'.encode(), үлчәм.stderr)
        return үлчәм

    def 실행결과(self):
        return subprocess.run([str(self.каталог_VALUE / 'native')], timeout=5).returncode

    def 자바대조(self, чыганак, 추가=None):
        self.төзү_чыганак(чыганак, 추가)
        (self.каталог_VALUE / 'хост.java').write_text(
            'public class хост { public static void main(String[] 인수) { System.exit(시험.эшләтү()); } }', encoding='utf-8')
        subprocess.run(['javac', '-encoding', 'UTF-8', '-d', str(self.каталог_VALUE)] +
                       [str(Yul) for Yul in self.каталог_VALUE.glob('*.java')], check=True, timeout=30)
        기대 = subprocess.run(['java', '-cp', str(self.каталог_VALUE), 'хост'], timeout=5).returncode
        фактик_мәгълүмат = self.실행결과()
        self.assertGreaterEqual(фактик_мәгълүмат, 0, '신호로 종료됨 (샌드박스의 32비트 syscall 제한 여부 раслау)')
        self.assertEqual(фактик_мәгълүмат, 기대)

    def test_정수연산과이동(self):
        self.자바대조('''public class 시험 {
            static int 섞기(int 가, int 나) {
                return ((가 + 나) ^ (가 - 나) ^ (가 * 나) ^ (가 & 나) ^ (가 | 나))
                    + (가 << 나) + (가 >> 나) + (가 >>> 나);
            }
            public static int эшләтү() {
                int SUM_VALUE = 7;
                int VALUE = 12345;
                for (int INDEX = -65; INDEX <= 65; INDEX++) {
                    VALUE = VALUE * 1664525 + 1013904223;
                    SUM_VALUE = SUM_VALUE * 31 + 섞기(VALUE, INDEX);
                    SUM_VALUE += (byte)VALUE + (short)VALUE + (char)VALUE;
                }
                return (SUM_VALUE & 0x7fffffff) % 251;
            }
        }''')

    def test_나눗셈극값(self):
        self.자바대조('''public class 시험 {
            static int[] VALUE = {0, 1, -1, 7, -7, 2147483647, -2147483648};
            public static int эшләтү() {
                int SUM_VALUE = 13;
                for (int 가 = 0; 가 < VALUE.length; 가++)
                    for (int 나 = 1; 나 < VALUE.length; 나++)
                        SUM_VALUE = SUM_VALUE * 31 + VALUE[가] / VALUE[나] + VALUE[가] % VALUE[나];
                return (SUM_VALUE & 0x7fffffff) % 251;
            }
        }''')

    def test_배열과참조(self):
        self.자바대조('''public class 시험 {
            static int[] Төзү_кертү(int үлчәмен_үзгәртү) { return new int[үлчәмен_үзгәртү]; }
            public static int эшләтү() {
                int[] 가 = Төзү_кертү(8); int[] 나 = 가; int[] Буш_объект = new int[0];
                if (가 != 나 || 가 == null || Буш_объект.length != 0 || 가[7] != 0) return 99;
                int VALUE = (가[2] = 40); 가[2]++; ++가[3]; 가[2] += 7;
                return VALUE + 나[2] + 나[3];
            }
        }''')

    def test_정적필드와인수순서(self):
        self.자바대조('''public class 시험 {
            static int VALUE = 보조.초기값();
            static int 계산(int 가, int 나, int 다, int 라, int 마) {
                return 가 + 나 * 2 + 다 * 3 + 라 * 4 + 마 * 5;
            }
            public static int эшләтү() { return 계산(1, 2, 3, 4, VALUE) + 보조.읽기(); }
        }''', {'보조': '''public class 보조 {
            static int VALUE = 3;
            static int 초기값() { return ++VALUE; }
            static int 읽기() { return VALUE; }
        }'''})

    def test_초기화순환(self):
        self.자바대조('''public class 시험 {
            static int VALUE = 보조.읽기() + 1;
            public static int эшләтү() { return VALUE * 10 + 보조.읽기(); }
        }''', {'보조': '''public class 보조 {
            static int VALUE = 시험.VALUE + 2;
            static int 읽기() { return VALUE; }
        }'''})

    def test_문자열수정유티에프(self):
        self.자바대조('''public class 시험 {
            static String Mäten = "한글\\u0000😀";
            public static int эшләтү() {
                if (Mäten != "한글\\u0000😀") return 99;
                return (Mäten.length() + Mäten.charAt(2) + Mäten.charAt(3) + Mäten.charAt(4)) % 251;
            }
        }''')

    def test_switch와재귀(self):
        self.자바대조('''public class 시험 {
            static int Факториал(int VALUE) { return VALUE <= 1 ? 1 : VALUE * Факториал(VALUE - 1); }
            static int 연속(int VALUE) {
                switch (VALUE) { case 0: return 3; case 1: return 5; case 2: return 7; default: return 11; }
            }
            static int 드문(int VALUE) {
                switch (VALUE) { case -1000: return 17; case 5000: return 23; default: return 31; }
            }
            public static int эшләтү() { return (Факториал(5) + 연속(0) + 연속(2) + 연속(9) + 드문(-1000) + 드문(0)) % 251; }
        }''')

    def test_wide지역변수(self):
        선언 = '\n'.join('int VALUE{} = {};'.format(INDEX, INDEX) for INDEX in range(270))
        덧셈 = '+'.join('VALUE{}'.format(INDEX) for INDEX in range(270))
        self.자바대조('public class 시험 { public static int эшләтү() {' + 선언 +
                    'VALUE269 += 300; return (' + 덧셈 + ') % 251; } }')

    def test_런타임오류번호(self):
        경우들 = [
            ('int 영 = 0; return 1 / 영;', 101),
            ('int[] VALUE = null; return VALUE.length;', 102),
            ('int[] VALUE = new int[1]; return VALUE[1];', 103),
            ('int[] VALUE = new int[1]; VALUE[-1] = 3; return 0;', 103),
            ('int VALUE = -1; return new int[VALUE].length;', 104),
            ('return new int[65536].length;', 105),
            ('int[] 가 = new int[65535]; return new int[1].length;', 105),
        ]
        for 몸체, 기대 in 경우들:
            with self.subTest(몸체=몸체):
                self.төзү_чыганак('public class 시험 { public static int эшләтү() { ' + 몸체 + ' } }')
                self.assertEqual(self.실행결과(), 기대)

    def test_미지원기능거부(self):
        경우들 = [
            'static long VALUE; public static int эшләтү() { return 0; }',
            'public static int эшләтү() { Object VALUE = new Object(); return 0; }',
            'public static int эшләтү() { System.out.println("hello"); return 0; }',
            'public static int эшләтү() { try { return 1; } catch (Exception Хата) { return 2; } }',
            'public static synchronized int эшләтү() { return 0; }',
            'public static int эшләтү() { return new byte[3].length; }',
            'static native int 외부(); public static int эшләтү() { return 외부(); }',
            'int VALUE; public static int эшләтү() { return 0; }',
        ]
        for 몸체 in 경우들:
            with self.subTest(몸체=몸체):
                self.төзү_чыганак('public class 시험 { ' + 몸체 + ' }', уңыш=False)

    def test_실패시기존출력보존(self):
        출력 = self.каталог_VALUE / 'native'
        출력.write_bytes(b'original-output')
        self.төзү_чыганак('public class 시험 { public static int эшләтү() { return missing; } }', уңыш=False)
        self.assertEqual(출력.read_bytes(), b'original-output')

    def test_ELF와독립실행(self):
        self.төзү_чыганак('public class 시험 { public static int эшләтү() { return 37; } }')
        self.assertEqual((self.каталог_VALUE / 'native').read_bytes()[:5], b'\x7fELF\x01')
        Эзләү_таблица = subprocess.check_output(['readelf', '-l', str(self.каталог_VALUE / 'native')])
        self.assertNotIn(b'INTERP', Эзләү_таблица)
        self.assertEqual(self.실행결과(), 37)

    def test_사용자ELF와ABI분리(self):
        self.төзү_чыганак('public class 시험 { public static int эшләтү() { return кулланучы.실행권한(); } }',
                    {'кулланучы': 'public class кулланучы { public static native int 실행권한(); }'}, максат_кыйммәт='user')
        мәгълүмат = (self.каталог_VALUE / 'native').read_bytes()
        self.assertEqual(мәгълүмат[:5], b'\x7fELF\x01')
        import struct
        self.assertGreaterEqual(struct.unpack_from('<I', мәгълүмат, 24)[0], 0x04000000)
        self.assertNotIn(b'INTERP', subprocess.check_output(['readelf', '-l', str(self.каталог_VALUE / 'native')]))
        # кулланучы ELF는 Linux syscall ABI가 아니므로 호스트에서 실행하지 않는다.
        self.төзү_чыганак('public class 시험 { public static int эшләтү() { return мобиль_VALUE.포트읽기(1); } }',
                    {'мобиль_VALUE': 'public class мобиль_VALUE { public static native int 포트읽기(int VALUE); }'}, уңыш=False, максат_кыйммәт='user')

    def test_내보내기검증(self):
        чыганак = 'public class 시험 { public static int эшләтү() { return 0; } static int 호출(int VALUE) { return VALUE; } }'
        self.төзү_чыганак(чыганак, максат_кыйммәт='kernel', 내보냄='kernel_dispatch=시험.호출')
        self.assertIn(b'kernel_dispatch', subprocess.check_output(['nm', str(self.каталог_VALUE / 'native')]))
        self.төзү_чыганак(чыганак, уңыш=False, 내보냄='bad;name=시험.호출')
        self.төзү_чыганак(чыганак, уңыш=False, 내보냄='missing=시험.없음')


if __name__ == '__main__':
    unittest.main()
