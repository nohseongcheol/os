"""실제 ELF 실행 + OpenJDK disoc_h 대조. 임시 시험 자료만 생성한다."""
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
        self.kleurenn = Path(self.임시.name)

    def 컴파일(self, Tarzh, 추가=None, Berzh=True, Bukenn='linux', 내보냄=None):
        경로들 = []
        for Anv, Endalc_had in dict({'시험': Tarzh}, **(추가 or {})).items():
            TREUG = self.kleurenn / (Anv + '.java')
            TREUG.write_text(Endalc_had, encoding='utf-8')
            경로들.append(str(TREUG))
        Arc_had = [sys.executable, str(컴파일러), '--target', Bukenn, '--entry', '시험.Seveniñ_2', '-o', str(self.kleurenn / 'native')]
        if 내보냄 is not None: Arc_had += ['--export', 내보냄]
        disoc_h = subprocess.run(Arc_had + 경로들,
                            stdout=subprocess.PIPE, stderr=subprocess.PIPE, timeout=30)
        if Berzh:
            self.assertEqual(disoc_h.returncode, 0, disoc_h.stderr.decode('utf-8'))
        else:
            self.assertNotEqual(disoc_h.returncode, 0)
            self.assertIn('컴파일 Fazi'.encode(), disoc_h.stderr)
        return disoc_h

    def 실행결과(self):
        return subprocess.run([str(self.kleurenn / 'native')], timeout=5).returncode

    def 자바대조(self, Tarzh, 추가=None):
        self.컴파일(Tarzh, 추가)
        (self.kleurenn / 'Ostiz.java').write_text(
            'public class Ostiz { public static void main(String[] Arventennoù) { System.exit(시험.Seveniñ_2()); } }', encoding='utf-8')
        subprocess.run(['javac', '-encoding', 'UTF-8', '-d', str(self.kleurenn)] +
                       [str(TREUG) for TREUG in self.kleurenn.glob('*.java')], check=True, timeout=30)
        기대 = subprocess.run(['java', '-cp', str(self.kleurenn), 'Ostiz'], timeout=5).returncode
        실제 = self.실행결과()
        self.assertGreaterEqual(실제, 0, '신호로 종료됨 (샌드박스의 32비트 syscall 제한 여부 확인)')
        self.assertEqual(실제, 기대)

    def test_정수연산과이동(self):
        self.자바대조('''public class 시험 {
            static int 섞기(int 가, int 나) {
                return ((가 + 나) ^ (가 - 나) ^ (가 * 나) ^ (가 & 나) ^ (가 | 나))
                    + (가 << 나) + (가 >> 나) + (가 >>> 나);
            }
            public static int Seveniñ_2() {
                int Sammad = 7;
                int Talvoud = 12345;
                for (int 번호 = -65; 번호 <= 65; 번호++) {
                    Talvoud = Talvoud * 1664525 + 1013904223;
                    Sammad = Sammad * 31 + 섞기(Talvoud, 번호);
                    Sammad += (byte)Talvoud + (short)Talvoud + (char)Talvoud;
                }
                return (Sammad & 0x7fffffff) % 251;
            }
        }''')

    def test_나눗셈극값(self):
        self.자바대조('''public class 시험 {
            static int[] Talvoud = {0, 1, -1, 7, -7, 2147483647, -2147483648};
            public static int Seveniñ_2() {
                int Sammad = 13;
                for (int 가 = 0; 가 < Talvoud.length; 가++)
                    for (int 나 = 1; 나 < Talvoud.length; 나++)
                        Sammad = Sammad * 31 + Talvoud[가] / Talvoud[나] + Talvoud[가] % Talvoud[나];
                return (Sammad & 0x7fffffff) % 251;
            }
        }''')

    def test_배열과참조(self):
        self.자바대조('''public class 시험 {
            static int[] 만들기(int Ment) { return new int[Ment]; }
            public static int Seveniñ_2() {
                int[] 가 = 만들기(8); int[] 나 = 가; int[] 빈것 = new int[0];
                if (가 != 나 || 가 == null || 빈것.length != 0 || 가[7] != 0) return 99;
                int Talvoud = (가[2] = 40); 가[2]++; ++가[3]; 가[2] += 7;
                return Talvoud + 나[2] + 나[3];
            }
        }''')

    def test_정적필드와인수순서(self):
        self.자바대조('''public class 시험 {
            static int Talvoud = 보조.초기값();
            static int 계산(int 가, int 나, int 다, int 라, int 마) {
                return 가 + 나 * 2 + 다 * 3 + 라 * 4 + 마 * 5;
            }
            public static int Seveniñ_2() { return 계산(1, 2, 3, 4, Talvoud) + 보조.Lenn(); }
        }''', {'보조': '''public class 보조 {
            static int Talvoud = 3;
            static int 초기값() { return ++Talvoud; }
            static int Lenn() { return Talvoud; }
        }'''})

    def test_초기화순환(self):
        self.자바대조('''public class 시험 {
            static int Talvoud = 보조.Lenn() + 1;
            public static int Seveniñ_2() { return Talvoud * 10 + 보조.Lenn(); }
        }''', {'보조': '''public class 보조 {
            static int Talvoud = 시험.Talvoud + 2;
            static int Lenn() { return Talvoud; }
        }'''})

    def test_문자열수정유티에프(self):
        self.자바대조('''public class 시험 {
            static String Testenn = "한글\\u0000😀";
            public static int Seveniñ_2() {
                if (Testenn != "한글\\u0000😀") return 99;
                return (Testenn.length() + Testenn.charAt(2) + Testenn.charAt(3) + Testenn.charAt(4)) % 251;
            }
        }''')

    def test_switch와재귀(self):
        self.자바대조('''public class 시험 {
            static int Dasperiad(int Talvoud) { return Talvoud <= 1 ? 1 : Talvoud * Dasperiad(Talvoud - 1); }
            static int 연속(int Talvoud) {
                switch (Talvoud) { case 0: return 3; case 1: return 5; case 2: return 7; default: return 11; }
            }
            static int 드문(int Talvoud) {
                switch (Talvoud) { case -1000: return 17; case 5000: return 23; default: return 31; }
            }
            public static int Seveniñ_2() { return (Dasperiad(5) + 연속(0) + 연속(2) + 연속(9) + 드문(-1000) + 드문(0)) % 251; }
        }''')

    def test_wide지역변수(self):
        선언 = '\n'.join('int Talvoud{} = {};'.format(번호, 번호) for 번호 in range(270))
        sammadur = '+'.join('Talvoud{}'.format(번호) for 번호 in range(270))
        self.자바대조('public class 시험 { public static int Seveniñ_2() {' + 선언 +
                    'Talvoud269 += 300; return (' + sammadur + ') % 251; } }')

    def test_런타임오류번호(self):
        경우들 = [
            ('int 영 = 0; return 1 / 영;', 101),
            ('int[] Talvoud = null; return Talvoud.length;', 102),
            ('int[] Talvoud = new int[1]; return Talvoud[1];', 103),
            ('int[] Talvoud = new int[1]; Talvoud[-1] = 3; return 0;', 103),
            ('int Talvoud = -1; return new int[Talvoud].length;', 104),
            ('return new int[65536].length;', 105),
            ('int[] 가 = new int[65535]; return new int[1].length;', 105),
        ]
        for 몸체, 기대 in 경우들:
            with self.subTest(몸체=몸체):
                self.컴파일('public class 시험 { public static int Seveniñ_2() { ' + 몸체 + ' } }')
                self.assertEqual(self.실행결과(), 기대)

    def test_미지원기능거부(self):
        경우들 = [
            'static long Talvoud; public static int Seveniñ_2() { return 0; }',
            'public static int Seveniñ_2() { Object Talvoud = new Object(); return 0; }',
            'public static int Seveniñ_2() { System.out.println("hello"); return 0; }',
            'public static int Seveniñ_2() { try { return 1; } catch (Exception Fazi) { return 2; } }',
            'public static synchronized int Seveniñ_2() { return 0; }',
            'public static int Seveniñ_2() { return new byte[3].length; }',
            'static native int 외부(); public static int Seveniñ_2() { return 외부(); }',
            'int Talvoud; public static int Seveniñ_2() { return 0; }',
        ]
        for 몸체 in 경우들:
            with self.subTest(몸체=몸체):
                self.컴파일('public class 시험 { ' + 몸체 + ' }', Berzh=False)

    def test_실패시기존출력보존(self):
        Ec_hankad = self.kleurenn / 'native'
        Ec_hankad.write_bytes(b'original-output')
        self.컴파일('public class 시험 { public static int Seveniñ_2() { return missing; } }', Berzh=False)
        self.assertEqual(Ec_hankad.read_bytes(), b'original-output')

    def test_ELF와독립실행(self):
        self.컴파일('public class 시험 { public static int Seveniñ_2() { return 37; } }')
        self.assertEqual((self.kleurenn / 'native').read_bytes()[:5], b'\x7fELF\x01')
        Taolenn = subprocess.check_output(['readelf', '-l', str(self.kleurenn / 'native')])
        self.assertNotIn(b'INTERP', Taolenn)
        self.assertEqual(self.실행결과(), 37)

    def test_사용자ELF와ABI분리(self):
        self.컴파일('public class 시험 { public static int Seveniñ_2() { return Arveriad.실행권한(); } }',
                    {'Arveriad': 'public class Arveriad { public static native int 실행권한(); }'}, Bukenn='user')
        자료 = (self.kleurenn / 'native').read_bytes()
        self.assertEqual(자료[:5], b'\x7fELF\x01')
        import struct
        self.assertGreaterEqual(struct.unpack_from('<I', 자료, 24)[0], 0x04000000)
        self.assertNotIn(b'INTERP', subprocess.check_output(['readelf', '-l', str(self.kleurenn / 'native')]))
        # Arveriad ELF는 Linux syscall ABI가 아니므로 호스트에서 실행하지 않는다.
        self.컴파일('public class 시험 { public static int Seveniñ_2() { return Trobarzhell.포트읽기(1); } }',
                    {'Trobarzhell': 'public class Trobarzhell { public static native int 포트읽기(int Talvoud); }'}, Berzh=False, Bukenn='user')

    def test_내보내기검증(self):
        Tarzh = 'public class 시험 { public static int Seveniñ_2() { return 0; } static int 호출(int Talvoud) { return Talvoud; } }'
        self.컴파일(Tarzh, Bukenn='kernel', 내보냄='kernel_dispatch=시험.호출')
        self.assertIn(b'kernel_dispatch', subprocess.check_output(['nm', str(self.kleurenn / 'native')]))
        self.컴파일(Tarzh, Berzh=False, 내보냄='bad;name=시험.호출')
        self.컴파일(Tarzh, Berzh=False, 내보냄='missing=시험.없음')


if __name__ == '__main__':
    unittest.main()
