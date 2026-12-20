"""실제 ELF 실행 + OpenJDK ôfrin 대조. 임시 시험 자료만 생성한다."""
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
        self.폴더 = Path(self.임시.name)

    def 컴파일(self, 원문, 추가=None, Sucès=True, Obietîf='linux', 내보냄=None):
        경로들 = []
        for Nom, 내용 in dict({'시험': 원문}, **(추가 or {})).items():
            Percors = self.폴더 / (Nom + '.java')
            Percors.write_text(내용, encoding='utf-8')
            경로들.append(str(Percors))
        Comant = [sys.executable, str(컴파일러), '--target', Obietîf, '--entry', '시험.Eseguis', '-o', str(self.폴더 / 'native')]
        if 내보냄 is not None: Comant += ['--export', 내보냄]
        ôfrin = subprocess.run(Comant + 경로들,
                            stdout=subprocess.PIPE, stderr=subprocess.PIPE, timeout=30)
        if Sucès:
            self.assertEqual(ôfrin.returncode, 0, ôfrin.stderr.decode('utf-8'))
        else:
            self.assertNotEqual(ôfrin.returncode, 0)
            self.assertIn('컴파일 Erôr'.encode(), ôfrin.stderr)
        return ôfrin

    def 실행결과(self):
        return subprocess.run([str(self.폴더 / 'native')], timeout=5).returncode

    def 자바대조(self, 원문, 추가=None):
        self.컴파일(원문, 추가)
        (self.폴더 / '호스트.java').write_text(
            'public class 호스트 { public static void main(String[] Argoments) { System.exit(시험.Eseguis()); } }', encoding='utf-8')
        subprocess.run(['javac', '-encoding', 'UTF-8', '-d', str(self.폴더)] +
                       [str(Percors) for Percors in self.폴더.glob('*.java')], check=True, timeout=30)
        기대 = subprocess.run(['java', '-cp', str(self.폴더), '호스트'], timeout=5).returncode
        실제 = self.실행결과()
        self.assertGreaterEqual(실제, 0, '신호로 종료됨 (샌드박스의 32비트 syscall 제한 여부 확인)')
        self.assertEqual(실제, 기대)

    def test_정수연산과이동(self):
        self.자바대조('''public class 시험 {
            static int 섞기(int 가, int 나) {
                return ((가 + 나) ^ (가 - 나) ^ (가 * 나) ^ (가 & 나) ^ (가 | 나))
                    + (가 << 나) + (가 >> 나) + (가 >>> 나);
            }
            public static int Eseguis() {
                int 합 = 7;
                int Valôr = 12345;
                for (int 번호 = -65; 번호 <= 65; 번호++) {
                    Valôr = Valôr * 1664525 + 1013904223;
                    합 = 합 * 31 + 섞기(Valôr, 번호);
                    합 += (byte)Valôr + (short)Valôr + (char)Valôr;
                }
                return (합 & 0x7fffffff) % 251;
            }
        }''')

    def test_나눗셈극값(self):
        self.자바대조('''public class 시험 {
            static int[] Valôr = {0, 1, -1, 7, -7, 2147483647, -2147483648};
            public static int Eseguis() {
                int 합 = 13;
                for (int 가 = 0; 가 < Valôr.length; 가++)
                    for (int 나 = 1; 나 < Valôr.length; 나++)
                        합 = 합 * 31 + Valôr[가] / Valôr[나] + Valôr[가] % Valôr[나];
                return (합 & 0x7fffffff) % 251;
            }
        }''')

    def test_배열과참조(self):
        self.자바대조('''public class 시험 {
            static int[] 만들기(int Dimension) { return new int[Dimension]; }
            public static int Eseguis() {
                int[] 가 = 만들기(8); int[] 나 = 가; int[] 빈것 = new int[0];
                if (가 != 나 || 가 == null || 빈것.length != 0 || 가[7] != 0) return 99;
                int Valôr = (가[2] = 40); 가[2]++; ++가[3]; 가[2] += 7;
                return Valôr + 나[2] + 나[3];
            }
        }''')

    def test_정적필드와인수순서(self):
        self.자바대조('''public class 시험 {
            static int Valôr = 보조.초기값();
            static int 계산(int 가, int 나, int 다, int 라, int 마) {
                return 가 + 나 * 2 + 다 * 3 + 라 * 4 + 마 * 5;
            }
            public static int Eseguis() { return 계산(1, 2, 3, 4, Valôr) + 보조.Lei(); }
        }''', {'보조': '''public class 보조 {
            static int Valôr = 3;
            static int 초기값() { return ++Valôr; }
            static int Lei() { return Valôr; }
        }'''})

    def test_초기화순환(self):
        self.자바대조('''public class 시험 {
            static int Valôr = 보조.Lei() + 1;
            public static int Eseguis() { return Valôr * 10 + 보조.Lei(); }
        }''', {'보조': '''public class 보조 {
            static int Valôr = 시험.Valôr + 2;
            static int Lei() { return Valôr; }
        }'''})

    def test_문자열수정유티에프(self):
        self.자바대조('''public class 시험 {
            static String Test = "한글\\u0000😀";
            public static int Eseguis() {
                if (Test != "한글\\u0000😀") return 99;
                return (Test.length() + Test.charAt(2) + Test.charAt(3) + Test.charAt(4)) % 251;
            }
        }''')

    def test_switch와재귀(self):
        self.자바대조('''public class 시험 {
            static int 계승(int Valôr) { return Valôr <= 1 ? 1 : Valôr * 계승(Valôr - 1); }
            static int 연속(int Valôr) {
                switch (Valôr) { case 0: return 3; case 1: return 5; case 2: return 7; default: return 11; }
            }
            static int 드문(int Valôr) {
                switch (Valôr) { case -1000: return 17; case 5000: return 23; default: return 31; }
            }
            public static int Eseguis() { return (계승(5) + 연속(0) + 연속(2) + 연속(9) + 드문(-1000) + 드문(0)) % 251; }
        }''')

    def test_wide지역변수(self):
        Declarazion = '\n'.join('int Valôr{} = {};'.format(번호, 번호) for 번호 in range(270))
        덧셈 = '+'.join('Valôr{}'.format(번호) for 번호 in range(270))
        self.자바대조('public class 시험 { public static int Eseguis() {' + Declarazion +
                    'Valôr269 += 300; return (' + 덧셈 + ') % 251; } }')

    def test_런타임오류번호(self):
        경우들 = [
            ('int 영 = 0; return 1 / 영;', 101),
            ('int[] Valôr = null; return Valôr.length;', 102),
            ('int[] Valôr = new int[1]; return Valôr[1];', 103),
            ('int[] Valôr = new int[1]; Valôr[-1] = 3; return 0;', 103),
            ('int Valôr = -1; return new int[Valôr].length;', 104),
            ('return new int[65536].length;', 105),
            ('int[] 가 = new int[65535]; return new int[1].length;', 105),
        ]
        for 몸체, 기대 in 경우들:
            with self.subTest(몸체=몸체):
                self.컴파일('public class 시험 { public static int Eseguis() { ' + 몸체 + ' } }')
                self.assertEqual(self.실행결과(), 기대)

    def test_미지원기능거부(self):
        경우들 = [
            'static long Valôr; public static int Eseguis() { return 0; }',
            'public static int Eseguis() { Object Valôr = new Object(); return 0; }',
            'public static int Eseguis() { System.out.println("hello"); return 0; }',
            'public static int Eseguis() { try { return 1; } catch (Exception Erôr) { return 2; } }',
            'public static synchronized int Eseguis() { return 0; }',
            'public static int Eseguis() { return new byte[3].length; }',
            'static native int 외부(); public static int Eseguis() { return 외부(); }',
            'int Valôr; public static int Eseguis() { return 0; }',
        ]
        for 몸체 in 경우들:
            with self.subTest(몸체=몸체):
                self.컴파일('public class 시험 { ' + 몸체 + ' }', Sucès=False)

    def test_실패시기존출력보존(self):
        Jessude = self.폴더 / 'native'
        Jessude.write_bytes(b'original-output')
        self.컴파일('public class 시험 { public static int Eseguis() { return missing; } }', Sucès=False)
        self.assertEqual(Jessude.read_bytes(), b'original-output')

    def test_ELF와독립실행(self):
        self.컴파일('public class 시험 { public static int Eseguis() { return 37; } }')
        self.assertEqual((self.폴더 / 'native').read_bytes()[:5], b'\x7fELF\x01')
        Tabele = subprocess.check_output(['readelf', '-l', str(self.폴더 / 'native')])
        self.assertNotIn(b'INTERP', Tabele)
        self.assertEqual(self.실행결과(), 37)

    def test_사용자ELF와ABI분리(self):
        self.컴파일('public class 시험 { public static int Eseguis() { return 사용자.실행권한(); } }',
                    {'사용자': 'public class 사용자 { public static native int 실행권한(); }'}, Obietîf='user')
        자료 = (self.폴더 / 'native').read_bytes()
        self.assertEqual(자료[:5], b'\x7fELF\x01')
        import struct
        self.assertGreaterEqual(struct.unpack_from('<I', 자료, 24)[0], 0x04000000)
        self.assertNotIn(b'INTERP', subprocess.check_output(['readelf', '-l', str(self.폴더 / 'native')]))
        # 사용자 ELF는 Linux syscall ABI가 아니므로 호스트에서 실행하지 않는다.
        self.컴파일('public class 시험 { public static int Eseguis() { return Dispositîf.포트읽기(1); } }',
                    {'Dispositîf': 'public class Dispositîf { public static native int 포트읽기(int Valôr); }'}, Sucès=False, Obietîf='user')

    def test_내보내기검증(self):
        원문 = 'public class 시험 { public static int Eseguis() { return 0; } static int 호출(int Valôr) { return Valôr; } }'
        self.컴파일(원문, Obietîf='kernel', 내보냄='kernel_dispatch=시험.호출')
        self.assertIn(b'kernel_dispatch', subprocess.check_output(['nm', str(self.폴더 / 'native')]))
        self.컴파일(원문, Sucès=False, 내보냄='bad;name=시험.호출')
        self.컴파일(원문, Sucès=False, 내보냄='missing=시험.없음')


if __name__ == '__main__':
    unittest.main()
