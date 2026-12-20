"""실제 ELF 실행 + OpenJDK resultat 대조. 임시 시험 자료만 생성한다."""
from pathlib import Path
import subprocess
import sys
import tempfile
import unittest

Compilador = Path(__file__).resolve().parents[1] / 'Compilador.py'


class 네이티브시험(unittest.TestCase):
    def setUp(self):
        self.임시 = tempfile.TemporaryDirectory(prefix='jkoros-compiler-test-')
        self.addCleanup(self.임시.cleanup)
        self.폴더 = Path(self.임시.name)

    def 컴파일(self, Sorga, 추가=None, Succès=True, Cibla='linux', 내보냄=None):
        경로들 = []
        for Nom, Contengut in dict({'시험': Sorga}, **(추가 or {})).items():
            CAMIN = self.폴더 / (Nom + '.java')
            CAMIN.write_text(Contengut, encoding='utf-8')
            경로들.append(str(CAMIN))
        Comanda = [sys.executable, str(Compilador), '--target', Cibla, '--entry', '시험.Executar_2', '-o', str(self.폴더 / 'native')]
        if 내보냄 is not None: Comanda += ['--export', 내보냄]
        resultat = subprocess.run(Comanda + 경로들,
                            stdout=subprocess.PIPE, stderr=subprocess.PIPE, timeout=30)
        if Succès:
            self.assertEqual(resultat.returncode, 0, resultat.stderr.decode('utf-8'))
        else:
            self.assertNotEqual(resultat.returncode, 0)
            self.assertIn('컴파일 ERROR'.encode(), resultat.stderr)
        return resultat

    def 실행결과(self):
        return subprocess.run([str(self.폴더 / 'native')], timeout=5).returncode

    def 자바대조(self, Sorga, 추가=None):
        self.컴파일(Sorga, 추가)
        (self.폴더 / 'òste.java').write_text(
            'public class òste { public static void main(String[] 인수) { System.exit(시험.Executar_2()); } }', encoding='utf-8')
        subprocess.run(['javac', '-encoding', 'UTF-8', '-d', str(self.폴더)] +
                       [str(CAMIN) for CAMIN in self.폴더.glob('*.java')], check=True, timeout=30)
        기대 = subprocess.run(['java', '-cp', str(self.폴더), 'òste'], timeout=5).returncode
        실제 = self.실행결과()
        self.assertGreaterEqual(실제, 0, '신호로 종료됨 (샌드박스의 32비트 syscall Limit 여부 확인)')
        self.assertEqual(실제, 기대)

    def test_정수연산과이동(self):
        self.자바대조('''public class 시험 {
            static int 섞기(int 가, int 나) {
                return ((가 + 나) ^ (가 - 나) ^ (가 * 나) ^ (가 & 나) ^ (가 | 나))
                    + (가 << 나) + (가 >> 나) + (가 >>> 나);
            }
            public static int Executar_2() {
                int Soma = 7;
                int Valor = 12345;
                for (int 번호 = -65; 번호 <= 65; 번호++) {
                    Valor = Valor * 1664525 + 1013904223;
                    Soma = Soma * 31 + 섞기(Valor, 번호);
                    Soma += (byte)Valor + (short)Valor + (char)Valor;
                }
                return (Soma & 0x7fffffff) % 251;
            }
        }''')

    def test_나눗셈극값(self):
        self.자바대조('''public class 시험 {
            static int[] Valor = {0, 1, -1, 7, -7, 2147483647, -2147483648};
            public static int Executar_2() {
                int Soma = 13;
                for (int 가 = 0; 가 < Valor.length; 가++)
                    for (int 나 = 1; 나 < Valor.length; 나++)
                        Soma = Soma * 31 + Valor[가] / Valor[나] + Valor[가] % Valor[나];
                return (Soma & 0x7fffffff) % 251;
            }
        }''')

    def test_배열과참조(self):
        self.자바대조('''public class 시험 {
            static int[] 만들기(int Talha) { return new int[Talha]; }
            public static int Executar_2() {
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
            public static int Executar_2() { return 계산(1, 2, 3, 4, Valor) + 보조.Lectura(); }
        }''', {'보조': '''public class 보조 {
            static int Valor = 3;
            static int 초기값() { return ++Valor; }
            static int Lectura() { return Valor; }
        }'''})

    def test_초기화순환(self):
        self.자바대조('''public class 시험 {
            static int Valor = 보조.Lectura() + 1;
            public static int Executar_2() { return Valor * 10 + 보조.Lectura(); }
        }''', {'보조': '''public class 보조 {
            static int Valor = 시험.Valor + 2;
            static int Lectura() { return Valor; }
        }'''})

    def test_문자열수정유티에프(self):
        self.자바대조('''public class 시험 {
            static String Tèxte = "한글\\u0000😀";
            public static int Executar_2() {
                if (Tèxte != "한글\\u0000😀") return 99;
                return (Tèxte.length() + Tèxte.charAt(2) + Tèxte.charAt(3) + Tèxte.charAt(4)) % 251;
            }
        }''')

    def test_switch와재귀(self):
        self.자바대조('''public class 시험 {
            static int Factoriala(int Valor) { return Valor <= 1 ? 1 : Valor * Factoriala(Valor - 1); }
            static int 연속(int Valor) {
                switch (Valor) { case 0: return 3; case 1: return 5; case 2: return 7; default: return 11; }
            }
            static int 드문(int Valor) {
                switch (Valor) { case -1000: return 17; case 5000: return 23; default: return 31; }
            }
            public static int Executar_2() { return (Factoriala(5) + 연속(0) + 연속(2) + 연속(9) + 드문(-1000) + 드문(0)) % 251; }
        }''')

    def test_wide지역변수(self):
        Declaracion = '\n'.join('int Valor{} = {};'.format(번호, 번호) for 번호 in range(270))
        addicion = '+'.join('Valor{}'.format(번호) for 번호 in range(270))
        self.자바대조('public class 시험 { public static int Executar_2() {' + Declaracion +
                    'Valor269 += 300; return (' + addicion + ') % 251; } }')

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
                self.컴파일('public class 시험 { public static int Executar_2() { ' + 몸체 + ' } }')
                self.assertEqual(self.실행결과(), 기대)

    def test_미지원기능거부(self):
        경우들 = [
            'static long Valor; public static int Executar_2() { return 0; }',
            'public static int Executar_2() { Object Valor = new Object(); return 0; }',
            'public static int Executar_2() { System.out.println("hello"); return 0; }',
            'public static int Executar_2() { try { return 1; } catch (Exception ERROR) { return 2; } }',
            'public static synchronized int Executar_2() { return 0; }',
            'public static int Executar_2() { return new byte[3].length; }',
            'static native int 외부(); public static int Executar_2() { return 외부(); }',
            'int Valor; public static int Executar_2() { return 0; }',
        ]
        for 몸체 in 경우들:
            with self.subTest(몸체=몸체):
                self.컴파일('public class 시험 { ' + 몸체 + ' }', Succès=False)

    def test_실패시기존출력보존(self):
        Sortida = self.폴더 / 'native'
        Sortida.write_bytes(b'original-output')
        self.컴파일('public class 시험 { public static int Executar_2() { return missing; } }', Succès=False)
        self.assertEqual(Sortida.read_bytes(), b'original-output')

    def test_ELF와독립실행(self):
        self.컴파일('public class 시험 { public static int Executar_2() { return 37; } }')
        self.assertEqual((self.폴더 / 'native').read_bytes()[:5], b'\x7fELF\x01')
        Tablèu = subprocess.check_output(['readelf', '-l', str(self.폴더 / 'native')])
        self.assertNotIn(b'INTERP', Tablèu)
        self.assertEqual(self.실행결과(), 37)

    def test_사용자ELF와ABI분리(self):
        self.컴파일('public class 시험 { public static int Executar_2() { return Utilizaire.실행권한(); } }',
                    {'Utilizaire': 'public class Utilizaire { public static native int 실행권한(); }'}, Cibla='user')
        자료 = (self.폴더 / 'native').read_bytes()
        self.assertEqual(자료[:5], b'\x7fELF\x01')
        import struct
        self.assertGreaterEqual(struct.unpack_from('<I', 자료, 24)[0], 0x04000000)
        self.assertNotIn(b'INTERP', subprocess.check_output(['readelf', '-l', str(self.폴더 / 'native')]))
        # Utilizaire ELF는 Linux syscall ABI가 아니므로 호스트에서 실행하지 않는다.
        self.컴파일('public class 시험 { public static int Executar_2() { return Aparelh.포트읽기(1); } }',
                    {'Aparelh': 'public class Aparelh { public static native int 포트읽기(int Valor); }'}, Succès=False, Cibla='user')

    def test_내보내기검증(self):
        Sorga = 'public class 시험 { public static int Executar_2() { return 0; } static int 호출(int Valor) { return Valor; } }'
        self.컴파일(Sorga, Cibla='kernel', 내보냄='kernel_dispatch=시험.호출')
        self.assertIn(b'kernel_dispatch', subprocess.check_output(['nm', str(self.폴더 / 'native')]))
        self.컴파일(Sorga, Succès=False, 내보냄='bad;name=시험.호출')
        self.컴파일(Sorga, Succès=False, 내보냄='missing=시험.없음')


if __name__ == '__main__':
    unittest.main()
