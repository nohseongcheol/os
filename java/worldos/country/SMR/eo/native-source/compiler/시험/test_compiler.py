"""실제 ELF 실행 + OpenJDK rezulto 대조. 임시 시험 자료만 생성한다."""
from pathlib import Path
import subprocess
import sys
import tempfile
import unittest

tradukilo = Path(__file__).resolve().parents[1] / 'tradukilo.py'


class 네이티브시험(unittest.TestCase):
    def setUp(self):
        self.임시 = tempfile.TemporaryDirectory(prefix='jkoros-compiler-test-')
        self.addCleanup(self.임시.cleanup)
        self.dosierujo = Path(self.임시.name)

    def 컴파일(self, FONTO, 추가=None, sukceso=True, Celo='linux', 내보냄=None):
        경로들 = []
        for Nomo, enhavo in dict({'시험': FONTO}, **(추가 or {})).items():
            Vojo = self.dosierujo / (Nomo + '.java')
            Vojo.write_text(enhavo, encoding='utf-8')
            경로들.append(str(Vojo))
        Komando = [sys.executable, str(tradukilo), '--target', Celo, '--entry', '시험.Ruli', '-o', str(self.dosierujo / 'native')]
        if 내보냄 is not None: Komando += ['--export', 내보냄]
        rezulto = subprocess.run(Komando + 경로들,
                            stdout=subprocess.PIPE, stderr=subprocess.PIPE, timeout=30)
        if sukceso:
            self.assertEqual(rezulto.returncode, 0, rezulto.stderr.decode('utf-8'))
        else:
            self.assertNotEqual(rezulto.returncode, 0)
            self.assertIn('컴파일 eraro'.encode(), rezulto.stderr)
        return rezulto

    def 실행결과(self):
        return subprocess.run([str(self.dosierujo / 'native')], timeout=5).returncode

    def 자바대조(self, FONTO, 추가=None):
        self.컴파일(FONTO, 추가)
        (self.dosierujo / 'servilo.java').write_text(
            'public class servilo { public static void main(String[] Argumentoj) { System.exit(시험.Ruli()); } }', encoding='utf-8')
        subprocess.run(['javac', '-encoding', 'UTF-8', '-d', str(self.dosierujo)] +
                       [str(Vojo) for Vojo in self.dosierujo.glob('*.java')], check=True, timeout=30)
        기대 = subprocess.run(['java', '-cp', str(self.dosierujo), 'servilo'], timeout=5).returncode
        실제 = self.실행결과()
        self.assertGreaterEqual(실제, 0, '신호로 종료됨 (샌드박스의 32비트 syscall Limo 여부 확인)')
        self.assertEqual(실제, 기대)

    def test_정수연산과이동(self):
        self.자바대조('''public class 시험 {
            static int 섞기(int 가, int 나) {
                return ((가 + 나) ^ (가 - 나) ^ (가 * 나) ^ (가 & 나) ^ (가 | 나))
                    + (가 << 나) + (가 >> 나) + (가 >>> 나);
            }
            public static int Ruli() {
                int Sumo = 7;
                int Valoro = 12345;
                for (int indekso = -65; indekso <= 65; indekso++) {
                    Valoro = Valoro * 1664525 + 1013904223;
                    Sumo = Sumo * 31 + 섞기(Valoro, indekso);
                    Sumo += (byte)Valoro + (short)Valoro + (char)Valoro;
                }
                return (Sumo & 0x7fffffff) % 251;
            }
        }''')

    def test_나눗셈극값(self):
        self.자바대조('''public class 시험 {
            static int[] Valoro = {0, 1, -1, 7, -7, 2147483647, -2147483648};
            public static int Ruli() {
                int Sumo = 13;
                for (int 가 = 0; 가 < Valoro.length; 가++)
                    for (int 나 = 1; 나 < Valoro.length; 나++)
                        Sumo = Sumo * 31 + Valoro[가] / Valoro[나] + Valoro[가] % Valoro[나];
                return (Sumo & 0x7fffffff) % 251;
            }
        }''')

    def test_배열과참조(self):
        self.자바대조('''public class 시험 {
            static int[] 만들기(int Amplekso) { return new int[Amplekso]; }
            public static int Ruli() {
                int[] 가 = 만들기(8); int[] 나 = 가; int[] 빈것 = new int[0];
                if (가 != 나 || 가 == null || 빈것.length != 0 || 가[7] != 0) return 99;
                int Valoro = (가[2] = 40); 가[2]++; ++가[3]; 가[2] += 7;
                return Valoro + 나[2] + 나[3];
            }
        }''')

    def test_정적필드와인수순서(self):
        self.자바대조('''public class 시험 {
            static int Valoro = 보조.초기값();
            static int kalkulado(int 가, int 나, int 다, int 라, int 마) {
                return 가 + 나 * 2 + 다 * 3 + 라 * 4 + 마 * 5;
            }
            public static int Ruli() { return kalkulado(1, 2, 3, 4, Valoro) + 보조.Lego(); }
        }''', {'보조': '''public class 보조 {
            static int Valoro = 3;
            static int 초기값() { return ++Valoro; }
            static int Lego() { return Valoro; }
        }'''})

    def test_초기화순환(self):
        self.자바대조('''public class 시험 {
            static int Valoro = 보조.Lego() + 1;
            public static int Ruli() { return Valoro * 10 + 보조.Lego(); }
        }''', {'보조': '''public class 보조 {
            static int Valoro = 시험.Valoro + 2;
            static int Lego() { return Valoro; }
        }'''})

    def test_문자열수정유티에프(self):
        self.자바대조('''public class 시험 {
            static String Teksto = "한글\\u0000😀";
            public static int Ruli() {
                if (Teksto != "한글\\u0000😀") return 99;
                return (Teksto.length() + Teksto.charAt(2) + Teksto.charAt(3) + Teksto.charAt(4)) % 251;
            }
        }''')

    def test_switch와재귀(self):
        self.자바대조('''public class 시험 {
            static int Faktorialo(int Valoro) { return Valoro <= 1 ? 1 : Valoro * Faktorialo(Valoro - 1); }
            static int 연속(int Valoro) {
                switch (Valoro) { case 0: return 3; case 1: return 5; case 2: return 7; default: return 11; }
            }
            static int 드문(int Valoro) {
                switch (Valoro) { case -1000: return 17; case 5000: return 23; default: return 31; }
            }
            public static int Ruli() { return (Faktorialo(5) + 연속(0) + 연속(2) + 연속(9) + 드문(-1000) + 드문(0)) % 251; }
        }''')

    def test_wide지역변수(self):
        Deklaro = '\n'.join('int Valoro{} = {};'.format(indekso, indekso) for indekso in range(270))
        adicio = '+'.join('Valoro{}'.format(indekso) for indekso in range(270))
        self.자바대조('public class 시험 { public static int Ruli() {' + Deklaro +
                    'Valoro269 += 300; return (' + adicio + ') % 251; } }')

    def test_런타임오류번호(self):
        경우들 = [
            ('int 영 = 0; return 1 / 영;', 101),
            ('int[] Valoro = null; return Valoro.length;', 102),
            ('int[] Valoro = new int[1]; return Valoro[1];', 103),
            ('int[] Valoro = new int[1]; Valoro[-1] = 3; return 0;', 103),
            ('int Valoro = -1; return new int[Valoro].length;', 104),
            ('return new int[65536].length;', 105),
            ('int[] 가 = new int[65535]; return new int[1].length;', 105),
        ]
        for 몸체, 기대 in 경우들:
            with self.subTest(몸체=몸체):
                self.컴파일('public class 시험 { public static int Ruli() { ' + 몸체 + ' } }')
                self.assertEqual(self.실행결과(), 기대)

    def test_미지원기능거부(self):
        경우들 = [
            'static long Valoro; public static int Ruli() { return 0; }',
            'public static int Ruli() { Object Valoro = new Object(); return 0; }',
            'public static int Ruli() { System.out.println("hello"); return 0; }',
            'public static int Ruli() { try { return 1; } catch (Exception eraro) { return 2; } }',
            'public static synchronized int Ruli() { return 0; }',
            'public static int Ruli() { return new byte[3].length; }',
            'static native int 외부(); public static int Ruli() { return 외부(); }',
            'int Valoro; public static int Ruli() { return 0; }',
        ]
        for 몸체 in 경우들:
            with self.subTest(몸체=몸체):
                self.컴파일('public class 시험 { ' + 몸체 + ' }', sukceso=False)

    def test_실패시기존출력보존(self):
        Eligo = self.dosierujo / 'native'
        Eligo.write_bytes(b'original-output')
        self.컴파일('public class 시험 { public static int Ruli() { return missing; } }', sukceso=False)
        self.assertEqual(Eligo.read_bytes(), b'original-output')

    def test_ELF와독립실행(self):
        self.컴파일('public class 시험 { public static int Ruli() { return 37; } }')
        self.assertEqual((self.dosierujo / 'native').read_bytes()[:5], b'\x7fELF\x01')
        Tabelo = subprocess.check_output(['readelf', '-l', str(self.dosierujo / 'native')])
        self.assertNotIn(b'INTERP', Tabelo)
        self.assertEqual(self.실행결과(), 37)

    def test_사용자ELF와ABI분리(self):
        self.컴파일('public class 시험 { public static int Ruli() { return Uzanto.실행권한(); } }',
                    {'Uzanto': 'public class Uzanto { public static native int 실행권한(); }'}, Celo='user')
        datumo = (self.dosierujo / 'native').read_bytes()
        self.assertEqual(datumo[:5], b'\x7fELF\x01')
        import struct
        self.assertGreaterEqual(struct.unpack_from('<I', datumo, 24)[0], 0x04000000)
        self.assertNotIn(b'INTERP', subprocess.check_output(['readelf', '-l', str(self.dosierujo / 'native')]))
        # Uzanto ELF는 Linux syscall ABI가 아니므로 호스트에서 실행하지 않는다.
        self.컴파일('public class 시험 { public static int Ruli() { return aparato.포트읽기(1); } }',
                    {'aparato': 'public class aparato { public static native int 포트읽기(int Valoro); }'}, sukceso=False, Celo='user')

    def test_내보내기검증(self):
        FONTO = 'public class 시험 { public static int Ruli() { return 0; } static int 호출(int Valoro) { return Valoro; } }'
        self.컴파일(FONTO, Celo='kernel', 내보냄='kernel_dispatch=시험.호출')
        self.assertIn(b'kernel_dispatch', subprocess.check_output(['nm', str(self.dosierujo / 'native')]))
        self.컴파일(FONTO, sukceso=False, 내보냄='bad;name=시험.호출')
        self.컴파일(FONTO, sukceso=False, 내보냄='missing=시험.없음')


if __name__ == '__main__':
    unittest.main()
