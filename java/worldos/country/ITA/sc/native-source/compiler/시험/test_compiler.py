"""실제 ELF 실행 + OpenJDK efetu 대조. 임시 시험 자료만 생성한다."""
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
        self.cartella_de_documentos = Path(self.임시.name)

    def 컴파일(self, 원문, 추가=None, successu=True, 대상='linux', 내보냄=None):
        경로들 = []
        for Nùmene, 내용 in dict({'시험': 원문}, **(추가 or {})).items():
            경로 = self.cartella_de_documentos / (Nùmene + '.java')
            경로.write_text(내용, encoding='utf-8')
            경로들.append(str(경로))
        명령 = [sys.executable, str(컴파일러), '--target', 대상, '--entry', '시험.시작', '-o', str(self.cartella_de_documentos / 'native')]
        if 내보냄 is not None: 명령 += ['--export', 내보냄]
        efetu = subprocess.run(명령 + 경로들,
                            stdout=subprocess.PIPE, stderr=subprocess.PIPE, timeout=30)
        if successu:
            self.assertEqual(efetu.returncode, 0, efetu.stderr.decode('utf-8'))
        else:
            self.assertNotEqual(efetu.returncode, 0)
            self.assertIn('컴파일 Faddina'.encode(), efetu.stderr)
        return efetu

    def 실행결과(self):
        return subprocess.run([str(self.cartella_de_documentos / 'native')], timeout=5).returncode

    def 자바대조(self, 원문, 추가=None):
        self.컴파일(원문, 추가)
        (self.cartella_de_documentos / '호스트.java').write_text(
            'public class 호스트 { public static void main(String[] 인수) { System.exit(시험.시작()); } }', encoding='utf-8')
        subprocess.run(['javac', '-encoding', 'UTF-8', '-d', str(self.cartella_de_documentos)] +
                       [str(경로) for 경로 in self.cartella_de_documentos.glob('*.java')], check=True, timeout=30)
        기대 = subprocess.run(['java', '-cp', str(self.cartella_de_documentos), '호스트'], timeout=5).returncode
        실제 = self.실행결과()
        self.assertGreaterEqual(실제, 0, '신호로 종료됨 (샌드박스의 32비트 syscall 제한 여부 확인)')
        self.assertEqual(실제, 기대)

    def test_정수연산과이동(self):
        self.자바대조('''public class 시험 {
            static int 섞기(int 가, int 나) {
                return ((가 + 나) ^ (가 - 나) ^ (가 * 나) ^ (가 & 나) ^ (가 | 나))
                    + (가 << 나) + (가 >> 나) + (가 >>> 나);
            }
            public static int 시작() {
                int 합 = 7;
                int Valore = 12345;
                for (int 번호 = -65; 번호 <= 65; 번호++) {
                    Valore = Valore * 1664525 + 1013904223;
                    합 = 합 * 31 + 섞기(Valore, 번호);
                    합 += (byte)Valore + (short)Valore + (char)Valore;
                }
                return (합 & 0x7fffffff) % 251;
            }
        }''')

    def test_나눗셈극값(self):
        self.자바대조('''public class 시험 {
            static int[] Valore = {0, 1, -1, 7, -7, 2147483647, -2147483648};
            public static int 시작() {
                int 합 = 13;
                for (int 가 = 0; 가 < Valore.length; 가++)
                    for (int 나 = 1; 나 < Valore.length; 나++)
                        합 = 합 * 31 + Valore[가] / Valore[나] + Valore[가] % Valore[나];
                return (합 & 0x7fffffff) % 251;
            }
        }''')

    def test_배열과참조(self):
        self.자바대조('''public class 시험 {
            static int[] 만들기(int Mannària) { return new int[Mannària]; }
            public static int 시작() {
                int[] 가 = 만들기(8); int[] 나 = 가; int[] 빈것 = new int[0];
                if (가 != 나 || 가 == null || 빈것.length != 0 || 가[7] != 0) return 99;
                int Valore = (가[2] = 40); 가[2]++; ++가[3]; 가[2] += 7;
                return Valore + 나[2] + 나[3];
            }
        }''')

    def test_정적필드와인수순서(self):
        self.자바대조('''public class 시험 {
            static int Valore = 보조.초기값();
            static int 계산(int 가, int 나, int 다, int 라, int 마) {
                return 가 + 나 * 2 + 다 * 3 + 라 * 4 + 마 * 5;
            }
            public static int 시작() { return 계산(1, 2, 3, 4, Valore) + 보조.읽기(); }
        }''', {'보조': '''public class 보조 {
            static int Valore = 3;
            static int 초기값() { return ++Valore; }
            static int 읽기() { return Valore; }
        }'''})

    def test_초기화순환(self):
        self.자바대조('''public class 시험 {
            static int Valore = 보조.읽기() + 1;
            public static int 시작() { return Valore * 10 + 보조.읽기(); }
        }''', {'보조': '''public class 보조 {
            static int Valore = 시험.Valore + 2;
            static int 읽기() { return Valore; }
        }'''})

    def test_문자열수정유티에프(self):
        self.자바대조('''public class 시험 {
            static String Testu = "한글\\u0000😀";
            public static int 시작() {
                if (Testu != "한글\\u0000😀") return 99;
                return (Testu.length() + Testu.charAt(2) + Testu.charAt(3) + Testu.charAt(4)) % 251;
            }
        }''')

    def test_switch와재귀(self):
        self.자바대조('''public class 시험 {
            static int 계승(int Valore) { return Valore <= 1 ? 1 : Valore * 계승(Valore - 1); }
            static int 연속(int Valore) {
                switch (Valore) { case 0: return 3; case 1: return 5; case 2: return 7; default: return 11; }
            }
            static int 드문(int Valore) {
                switch (Valore) { case -1000: return 17; case 5000: return 23; default: return 31; }
            }
            public static int 시작() { return (계승(5) + 연속(0) + 연속(2) + 연속(9) + 드문(-1000) + 드문(0)) % 251; }
        }''')

    def test_wide지역변수(self):
        선언 = '\n'.join('int Valore{} = {};'.format(번호, 번호) for 번호 in range(270))
        additzione = '+'.join('Valore{}'.format(번호) for 번호 in range(270))
        self.자바대조('public class 시험 { public static int 시작() {' + 선언 +
                    'Valore269 += 300; return (' + additzione + ') % 251; } }')

    def test_런타임오류번호(self):
        경우들 = [
            ('int 영 = 0; return 1 / 영;', 101),
            ('int[] Valore = null; return Valore.length;', 102),
            ('int[] Valore = new int[1]; return Valore[1];', 103),
            ('int[] Valore = new int[1]; Valore[-1] = 3; return 0;', 103),
            ('int Valore = -1; return new int[Valore].length;', 104),
            ('return new int[65536].length;', 105),
            ('int[] 가 = new int[65535]; return new int[1].length;', 105),
        ]
        for 몸체, 기대 in 경우들:
            with self.subTest(몸체=몸체):
                self.컴파일('public class 시험 { public static int 시작() { ' + 몸체 + ' } }')
                self.assertEqual(self.실행결과(), 기대)

    def test_미지원기능거부(self):
        경우들 = [
            'static long Valore; public static int 시작() { return 0; }',
            'public static int 시작() { Object Valore = new Object(); return 0; }',
            'public static int 시작() { System.out.println("hello"); return 0; }',
            'public static int 시작() { try { return 1; } catch (Exception Faddina) { return 2; } }',
            'public static synchronized int 시작() { return 0; }',
            'public static int 시작() { return new byte[3].length; }',
            'static native int 외부(); public static int 시작() { return 외부(); }',
            'int Valore; public static int 시작() { return 0; }',
        ]
        for 몸체 in 경우들:
            with self.subTest(몸체=몸체):
                self.컴파일('public class 시험 { ' + 몸체 + ' }', successu=False)

    def test_실패시기존출력보존(self):
        출력 = self.cartella_de_documentos / 'native'
        출력.write_bytes(b'original-output')
        self.컴파일('public class 시험 { public static int 시작() { return missing; } }', successu=False)
        self.assertEqual(출력.read_bytes(), b'original-output')

    def test_ELF와독립실행(self):
        self.컴파일('public class 시험 { public static int 시작() { return 37; } }')
        self.assertEqual((self.cartella_de_documentos / 'native').read_bytes()[:5], b'\x7fELF\x01')
        표 = subprocess.check_output(['readelf', '-l', str(self.cartella_de_documentos / 'native')])
        self.assertNotIn(b'INTERP', 표)
        self.assertEqual(self.실행결과(), 37)

    def test_사용자ELF와ABI분리(self):
        self.컴파일('public class 시험 { public static int 시작() { return 사용자.실행권한(); } }',
                    {'사용자': 'public class 사용자 { public static native int 실행권한(); }'}, 대상='user')
        자료 = (self.cartella_de_documentos / 'native').read_bytes()
        self.assertEqual(자료[:5], b'\x7fELF\x01')
        import struct
        self.assertGreaterEqual(struct.unpack_from('<I', 자료, 24)[0], 0x04000000)
        self.assertNotIn(b'INTERP', subprocess.check_output(['readelf', '-l', str(self.cartella_de_documentos / 'native')]))
        # 사용자 ELF는 Linux syscall ABI가 아니므로 호스트에서 실행하지 않는다.
        self.컴파일('public class 시험 { public static int 시작() { return 장치.포트읽기(1); } }',
                    {'장치': 'public class 장치 { public static native int 포트읽기(int Valore); }'}, successu=False, 대상='user')

    def test_내보내기검증(self):
        원문 = 'public class 시험 { public static int 시작() { return 0; } static int 호출(int Valore) { return Valore; } }'
        self.컴파일(원문, 대상='kernel', 내보냄='kernel_dispatch=시험.호출')
        self.assertIn(b'kernel_dispatch', subprocess.check_output(['nm', str(self.cartella_de_documentos / 'native')]))
        self.컴파일(원문, successu=False, 내보냄='bad;name=시험.호출')
        self.컴파일(원문, successu=False, 내보냄='missing=시험.없음')


if __name__ == '__main__':
    unittest.main()
