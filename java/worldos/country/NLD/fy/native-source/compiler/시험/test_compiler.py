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

    def 컴파일(self, Boarne_koade, 추가=None, 성공=True, Doel='linux', 내보냄=None):
        경로들 = []
        for Namme, Ynhâld in dict({'시험': Boarne_koade}, **(추가 or {})).items():
            경로 = self.폴더 / (Namme + '.java')
            경로.write_text(Ynhâld, encoding='utf-8')
            경로들.append(str(경로))
        Kommando = [sys.executable, str(컴파일러), '--target', Doel, '--entry', '시험.Start', '-o', str(self.폴더 / 'native')]
        if 내보냄 is not None: Kommando += ['--export', 내보냄]
        ôfrin = subprocess.run(Kommando + 경로들,
                            stdout=subprocess.PIPE, stderr=subprocess.PIPE, timeout=30)
        if 성공:
            self.assertEqual(ôfrin.returncode, 0, ôfrin.stderr.decode('utf-8'))
        else:
            self.assertNotEqual(ôfrin.returncode, 0)
            self.assertIn('컴파일 Flater'.encode(), ôfrin.stderr)
        return ôfrin

    def 실행결과(self):
        return subprocess.run([str(self.폴더 / 'native')], timeout=5).returncode

    def 자바대조(self, Boarne_koade, 추가=None):
        self.컴파일(Boarne_koade, 추가)
        (self.폴더 / 'host.java').write_text(
            'public class host { public static void main(String[] Arguminten) { System.exit(시험.Start()); } }', encoding='utf-8')
        subprocess.run(['javac', '-encoding', 'UTF-8', '-d', str(self.폴더)] +
                       [str(경로) for 경로 in self.폴더.glob('*.java')], check=True, timeout=30)
        기대 = subprocess.run(['java', '-cp', str(self.폴더), 'host'], timeout=5).returncode
        실제 = self.실행결과()
        self.assertGreaterEqual(실제, 0, '신호로 종료됨 (샌드박스의 32비트 syscall Limyt 여부 확인)')
        self.assertEqual(실제, 기대)

    def test_정수연산과이동(self):
        self.자바대조('''public class 시험 {
            static int 섞기(int 가, int 나) {
                return ((가 + 나) ^ (가 - 나) ^ (가 * 나) ^ (가 & 나) ^ (가 | 나))
                    + (가 << 나) + (가 >> 나) + (가 >>> 나);
            }
            public static int Start() {
                int Som = 7;
                int Wearde = 12345;
                for (int 번호 = -65; 번호 <= 65; 번호++) {
                    Wearde = Wearde * 1664525 + 1013904223;
                    Som = Som * 31 + 섞기(Wearde, 번호);
                    Som += (byte)Wearde + (short)Wearde + (char)Wearde;
                }
                return (Som & 0x7fffffff) % 251;
            }
        }''')

    def test_나눗셈극값(self):
        self.자바대조('''public class 시험 {
            static int[] Wearde = {0, 1, -1, 7, -7, 2147483647, -2147483648};
            public static int Start() {
                int Som = 13;
                for (int 가 = 0; 가 < Wearde.length; 가++)
                    for (int 나 = 1; 나 < Wearde.length; 나++)
                        Som = Som * 31 + Wearde[가] / Wearde[나] + Wearde[가] % Wearde[나];
                return (Som & 0x7fffffff) % 251;
            }
        }''')

    def test_배열과참조(self):
        self.자바대조('''public class 시험 {
            static int[] 만들기(int Grutte) { return new int[Grutte]; }
            public static int Start() {
                int[] 가 = 만들기(8); int[] 나 = 가; int[] 빈것 = new int[0];
                if (가 != 나 || 가 == null || 빈것.length != 0 || 가[7] != 0) return 99;
                int Wearde = (가[2] = 40); 가[2]++; ++가[3]; 가[2] += 7;
                return Wearde + 나[2] + 나[3];
            }
        }''')

    def test_정적필드와인수순서(self):
        self.자바대조('''public class 시험 {
            static int Wearde = 보조.초기값();
            static int 계산(int 가, int 나, int 다, int 라, int 마) {
                return 가 + 나 * 2 + 다 * 3 + 라 * 4 + 마 * 5;
            }
            public static int Start() { return 계산(1, 2, 3, 4, Wearde) + 보조.Lêze(); }
        }''', {'보조': '''public class 보조 {
            static int Wearde = 3;
            static int 초기값() { return ++Wearde; }
            static int Lêze() { return Wearde; }
        }'''})

    def test_초기화순환(self):
        self.자바대조('''public class 시험 {
            static int Wearde = 보조.Lêze() + 1;
            public static int Start() { return Wearde * 10 + 보조.Lêze(); }
        }''', {'보조': '''public class 보조 {
            static int Wearde = 시험.Wearde + 2;
            static int Lêze() { return Wearde; }
        }'''})

    def test_문자열수정유티에프(self):
        self.자바대조('''public class 시험 {
            static String Tekst = "한글\\u0000😀";
            public static int Start() {
                if (Tekst != "한글\\u0000😀") return 99;
                return (Tekst.length() + Tekst.charAt(2) + Tekst.charAt(3) + Tekst.charAt(4)) % 251;
            }
        }''')

    def test_switch와재귀(self):
        self.자바대조('''public class 시험 {
            static int Fakulteit(int Wearde) { return Wearde <= 1 ? 1 : Wearde * Fakulteit(Wearde - 1); }
            static int 연속(int Wearde) {
                switch (Wearde) { case 0: return 3; case 1: return 5; case 2: return 7; default: return 11; }
            }
            static int 드문(int Wearde) {
                switch (Wearde) { case -1000: return 17; case 5000: return 23; default: return 31; }
            }
            public static int Start() { return (Fakulteit(5) + 연속(0) + 연속(2) + 연속(9) + 드문(-1000) + 드문(0)) % 251; }
        }''')

    def test_wide지역변수(self):
        선언 = '\n'.join('int Wearde{} = {};'.format(번호, 번호) for 번호 in range(270))
        덧셈 = '+'.join('Wearde{}'.format(번호) for 번호 in range(270))
        self.자바대조('public class 시험 { public static int Start() {' + 선언 +
                    'Wearde269 += 300; return (' + 덧셈 + ') % 251; } }')

    def test_런타임오류번호(self):
        경우들 = [
            ('int 영 = 0; return 1 / 영;', 101),
            ('int[] Wearde = null; return Wearde.length;', 102),
            ('int[] Wearde = new int[1]; return Wearde[1];', 103),
            ('int[] Wearde = new int[1]; Wearde[-1] = 3; return 0;', 103),
            ('int Wearde = -1; return new int[Wearde].length;', 104),
            ('return new int[65536].length;', 105),
            ('int[] 가 = new int[65535]; return new int[1].length;', 105),
        ]
        for 몸체, 기대 in 경우들:
            with self.subTest(몸체=몸체):
                self.컴파일('public class 시험 { public static int Start() { ' + 몸체 + ' } }')
                self.assertEqual(self.실행결과(), 기대)

    def test_미지원기능거부(self):
        경우들 = [
            'static long Wearde; public static int Start() { return 0; }',
            'public static int Start() { Object Wearde = new Object(); return 0; }',
            'public static int Start() { System.out.println("hello"); return 0; }',
            'public static int Start() { try { return 1; } catch (Exception Flater) { return 2; } }',
            'public static synchronized int Start() { return 0; }',
            'public static int Start() { return new byte[3].length; }',
            'static native int 외부(); public static int Start() { return 외부(); }',
            'int Wearde; public static int Start() { return 0; }',
        ]
        for 몸체 in 경우들:
            with self.subTest(몸체=몸체):
                self.컴파일('public class 시험 { ' + 몸체 + ' }', 성공=False)

    def test_실패시기존출력보존(self):
        Utkomst = self.폴더 / 'native'
        Utkomst.write_bytes(b'original-output')
        self.컴파일('public class 시험 { public static int Start() { return missing; } }', 성공=False)
        self.assertEqual(Utkomst.read_bytes(), b'original-output')

    def test_ELF와독립실행(self):
        self.컴파일('public class 시험 { public static int Start() { return 37; } }')
        self.assertEqual((self.폴더 / 'native').read_bytes()[:5], b'\x7fELF\x01')
        Tabel = subprocess.check_output(['readelf', '-l', str(self.폴더 / 'native')])
        self.assertNotIn(b'INTERP', Tabel)
        self.assertEqual(self.실행결과(), 37)

    def test_사용자ELF와ABI분리(self):
        self.컴파일('public class 시험 { public static int Start() { return Brûker.실행권한(); } }',
                    {'Brûker': 'public class Brûker { public static native int 실행권한(); }'}, Doel='user')
        자료 = (self.폴더 / 'native').read_bytes()
        self.assertEqual(자료[:5], b'\x7fELF\x01')
        import struct
        self.assertGreaterEqual(struct.unpack_from('<I', 자료, 24)[0], 0x04000000)
        self.assertNotIn(b'INTERP', subprocess.check_output(['readelf', '-l', str(self.폴더 / 'native')]))
        # Brûker ELF는 Linux syscall ABI가 아니므로 호스트에서 실행하지 않는다.
        self.컴파일('public class 시험 { public static int Start() { return Apparaat.포트읽기(1); } }',
                    {'Apparaat': 'public class Apparaat { public static native int 포트읽기(int Wearde); }'}, 성공=False, Doel='user')

    def test_내보내기검증(self):
        Boarne_koade = 'public class 시험 { public static int Start() { return 0; } static int 호출(int Wearde) { return Wearde; } }'
        self.컴파일(Boarne_koade, Doel='kernel', 내보냄='kernel_dispatch=시험.호출')
        self.assertIn(b'kernel_dispatch', subprocess.check_output(['nm', str(self.폴더 / 'native')]))
        self.컴파일(Boarne_koade, 성공=False, 내보냄='bad;name=시험.호출')
        self.컴파일(Boarne_koade, 성공=False, 내보냄='missing=시험.없음')


if __name__ == '__main__':
    unittest.main()
