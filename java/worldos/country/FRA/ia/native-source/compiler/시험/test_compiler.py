"""실제 ELF 실행 + OpenJDK resultato 대조. 임시 시험 자료만 생성한다."""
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
        self.Directorio = Path(self.임시.name)

    def 컴파일(self, Fonte, 추가=None, successo=True, 대상='linux', 내보냄=None):
        경로들 = []
        for Nomine, 내용 in dict({'시험': Fonte}, **(추가 or {})).items():
            Percurso = self.Directorio / (Nomine + '.java')
            Percurso.write_text(내용, encoding='utf-8')
            경로들.append(str(Percurso))
        Commando = [sys.executable, str(컴파일러), '--target', 대상, '--entry', '시험.Exeque', '-o', str(self.Directorio / 'native')]
        if 내보냄 is not None: Commando += ['--export', 내보냄]
        resultato = subprocess.run(Commando + 경로들,
                            stdout=subprocess.PIPE, stderr=subprocess.PIPE, timeout=30)
        if successo:
            self.assertEqual(resultato.returncode, 0, resultato.stderr.decode('utf-8'))
        else:
            self.assertNotEqual(resultato.returncode, 0)
            self.assertIn('컴파일 오류'.encode(), resultato.stderr)
        return resultato

    def 실행결과(self):
        return subprocess.run([str(self.Directorio / 'native')], timeout=5).returncode

    def 자바대조(self, Fonte, 추가=None):
        self.컴파일(Fonte, 추가)
        (self.Directorio / '호스트.java').write_text(
            'public class 호스트 { public static void main(String[] Argumentos) { System.exit(시험.Exeque()); } }', encoding='utf-8')
        subprocess.run(['javac', '-encoding', 'UTF-8', '-d', str(self.Directorio)] +
                       [str(Percurso) for Percurso in self.Directorio.glob('*.java')], check=True, timeout=30)
        기대 = subprocess.run(['java', '-cp', str(self.Directorio), '호스트'], timeout=5).returncode
        실제 = self.실행결과()
        self.assertGreaterEqual(실제, 0, '신호로 종료됨 (샌드박스의 32비트 syscall 제한 여부 확인)')
        self.assertEqual(실제, 기대)

    def test_정수연산과이동(self):
        self.자바대조('''public class 시험 {
            static int 섞기(int 가, int 나) {
                return ((가 + 나) ^ (가 - 나) ^ (가 * 나) ^ (가 & 나) ^ (가 | 나))
                    + (가 << 나) + (가 >> 나) + (가 >>> 나);
            }
            public static int Exeque() {
                int 합 = 7;
                int Valor = 12345;
                for (int 번호 = -65; 번호 <= 65; 번호++) {
                    Valor = Valor * 1664525 + 1013904223;
                    합 = 합 * 31 + 섞기(Valor, 번호);
                    합 += (byte)Valor + (short)Valor + (char)Valor;
                }
                return (합 & 0x7fffffff) % 251;
            }
        }''')

    def test_나눗셈극값(self):
        self.자바대조('''public class 시험 {
            static int[] Valor = {0, 1, -1, 7, -7, 2147483647, -2147483648};
            public static int Exeque() {
                int 합 = 13;
                for (int 가 = 0; 가 < Valor.length; 가++)
                    for (int 나 = 1; 나 < Valor.length; 나++)
                        합 = 합 * 31 + Valor[가] / Valor[나] + Valor[가] % Valor[나];
                return (합 & 0x7fffffff) % 251;
            }
        }''')

    def test_배열과참조(self):
        self.자바대조('''public class 시험 {
            static int[] 만들기(int Grandor) { return new int[Grandor]; }
            public static int Exeque() {
                int[] 가 = 만들기(8); int[] 나 = 가; int[] 빈것 = new int[0];
                if (가 != 나 || 가 == null || 빈것.length != 0 || 가[7] != 0) return 99;
                int Valor = (가[2] = 40); 가[2]++; ++가[3]; 가[2] += 7;
                return Valor + 나[2] + 나[3];
            }
        }''')

    def test_정적필드와인수순서(self):
        self.자바대조('''public class 시험 {
            static int Valor = 보조.초기값();
            static int 계산(int 가, int 나, int 다, int 라, int 마) {
                return 가 + 나 * 2 + 다 * 3 + 라 * 4 + 마 * 5;
            }
            public static int Exeque() { return 계산(1, 2, 3, 4, Valor) + 보조.Lege(); }
        }''', {'보조': '''public class 보조 {
            static int Valor = 3;
            static int 초기값() { return ++Valor; }
            static int Lege() { return Valor; }
        }'''})

    def test_초기화순환(self):
        self.자바대조('''public class 시험 {
            static int Valor = 보조.Lege() + 1;
            public static int Exeque() { return Valor * 10 + 보조.Lege(); }
        }''', {'보조': '''public class 보조 {
            static int Valor = 시험.Valor + 2;
            static int Lege() { return Valor; }
        }'''})

    def test_문자열수정유티에프(self):
        self.자바대조('''public class 시험 {
            static String texto = "한글\\u0000😀";
            public static int Exeque() {
                if (texto != "한글\\u0000😀") return 99;
                return (texto.length() + texto.charAt(2) + texto.charAt(3) + texto.charAt(4)) % 251;
            }
        }''')

    def test_switch와재귀(self):
        self.자바대조('''public class 시험 {
            static int 계승(int Valor) { return Valor <= 1 ? 1 : Valor * 계승(Valor - 1); }
            static int 연속(int Valor) {
                switch (Valor) { case 0: return 3; case 1: return 5; case 2: return 7; default: return 11; }
            }
            static int 드문(int Valor) {
                switch (Valor) { case -1000: return 17; case 5000: return 23; default: return 31; }
            }
            public static int Exeque() { return (계승(5) + 연속(0) + 연속(2) + 연속(9) + 드문(-1000) + 드문(0)) % 251; }
        }''')

    def test_wide지역변수(self):
        선언 = '\n'.join('int Valor{} = {};'.format(번호, 번호) for 번호 in range(270))
        덧셈 = '+'.join('Valor{}'.format(번호) for 번호 in range(270))
        self.자바대조('public class 시험 { public static int Exeque() {' + 선언 +
                    'Valor269 += 300; return (' + 덧셈 + ') % 251; } }')

    def test_런타임오류번호(self):
        경우들 = [
            ('int 영 = 0; return 1 / 영;', 101),
            ('int[] Valor = null; return Valor.length;', 102),
            ('int[] Valor = new int[1]; return Valor[1];', 103),
            ('int[] Valor = new int[1]; Valor[-1] = 3; return 0;', 103),
            ('int Valor = -1; return new int[Valor].length;', 104),
            ('return new int[65536].length;', 105),
            ('int[] 가 = new int[65535]; return new int[1].length;', 105),
        ]
        for 몸체, 기대 in 경우들:
            with self.subTest(몸체=몸체):
                self.컴파일('public class 시험 { public static int Exeque() { ' + 몸체 + ' } }')
                self.assertEqual(self.실행결과(), 기대)

    def test_미지원기능거부(self):
        경우들 = [
            'static long Valor; public static int Exeque() { return 0; }',
            'public static int Exeque() { Object Valor = new Object(); return 0; }',
            'public static int Exeque() { System.out.println("hello"); return 0; }',
            'public static int Exeque() { try { return 1; } catch (Exception 오류) { return 2; } }',
            'public static synchronized int Exeque() { return 0; }',
            'public static int Exeque() { return new byte[3].length; }',
            'static native int 외부(); public static int Exeque() { return 외부(); }',
            'int Valor; public static int Exeque() { return 0; }',
        ]
        for 몸체 in 경우들:
            with self.subTest(몸체=몸체):
                self.컴파일('public class 시험 { ' + 몸체 + ' }', successo=False)

    def test_실패시기존출력보존(self):
        Exito = self.Directorio / 'native'
        Exito.write_bytes(b'original-output')
        self.컴파일('public class 시험 { public static int Exeque() { return missing; } }', successo=False)
        self.assertEqual(Exito.read_bytes(), b'original-output')

    def test_ELF와독립실행(self):
        self.컴파일('public class 시험 { public static int Exeque() { return 37; } }')
        self.assertEqual((self.Directorio / 'native').read_bytes()[:5], b'\x7fELF\x01')
        표 = subprocess.check_output(['readelf', '-l', str(self.Directorio / 'native')])
        self.assertNotIn(b'INTERP', 표)
        self.assertEqual(self.실행결과(), 37)

    def test_사용자ELF와ABI분리(self):
        self.컴파일('public class 시험 { public static int Exeque() { return 사용자.실행권한(); } }',
                    {'사용자': 'public class 사용자 { public static native int 실행권한(); }'}, 대상='user')
        자료 = (self.Directorio / 'native').read_bytes()
        self.assertEqual(자료[:5], b'\x7fELF\x01')
        import struct
        self.assertGreaterEqual(struct.unpack_from('<I', 자료, 24)[0], 0x04000000)
        self.assertNotIn(b'INTERP', subprocess.check_output(['readelf', '-l', str(self.Directorio / 'native')]))
        # 사용자 ELF는 Linux syscall ABI가 아니므로 호스트에서 실행하지 않는다.
        self.컴파일('public class 시험 { public static int Exeque() { return 장치.포트읽기(1); } }',
                    {'장치': 'public class 장치 { public static native int 포트읽기(int Valor); }'}, successo=False, 대상='user')

    def test_내보내기검증(self):
        Fonte = 'public class 시험 { public static int Exeque() { return 0; } static int 호출(int Valor) { return Valor; } }'
        self.컴파일(Fonte, 대상='kernel', 내보냄='kernel_dispatch=시험.호출')
        self.assertIn(b'kernel_dispatch', subprocess.check_output(['nm', str(self.Directorio / 'native')]))
        self.컴파일(Fonte, successo=False, 내보냄='bad;name=시험.호출')
        self.컴파일(Fonte, successo=False, 내보냄='missing=시험.없음')


if __name__ == '__main__':
    unittest.main()
