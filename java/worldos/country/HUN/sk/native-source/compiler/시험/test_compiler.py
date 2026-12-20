"""skutočný_údaje ELF Vykonať_príkaz + OpenJDK KR 대조. 임시 시험 자료만 생성한다."""
from pathlib import Path
import subprocess
import sys
import tempfile
import unittest

kompilátor = Path(__file__).resolve().parents[1] / 'kompilátor.py'


class 네이티브시험(unittest.TestCase):
    def setUp(self):
        self.임시 = tempfile.TemporaryDirectory(prefix='jkoros-compiler-test-')
        self.addCleanup(self.임시.cleanup)
        self.Adresár_VALUE = Path(self.임시.name)

    def kompilovať_zdroj(self, ZDROJ, Pripojiť_položka=None, úspech=True, cieľová_hodnota='linux', 내보냄=None):
        cesta_Zoznam = []
        for Názov, obsah_VALUE in dict({'시험': ZDROJ}, **(Pripojiť_položka or {})).items():
            Cesta = self.Adresár_VALUE / (Názov + '.java')
            Cesta.write_text(obsah_VALUE, encoding='utf-8')
            cesta_Zoznam.append(str(Cesta))
        Príkaz = [sys.executable, str(kompilátor), '--target', cieľová_hodnota, '--entry', '시험.Spustiť_2', '-o', str(self.Adresár_VALUE / 'native')]
        if 내보냄 is not None: Príkaz += ['--export', 내보냄]
        KR = subprocess.run(Príkaz + cesta_Zoznam,
                            stdout=subprocess.PIPE, stderr=subprocess.PIPE, timeout=30)
        if úspech:
            self.assertEqual(KR.returncode, 0, KR.stderr.decode('utf-8'))
        else:
            self.assertNotEqual(KR.returncode, 0)
            self.assertIn('kompilovať_zdroj chyba'.encode(), KR.stderr)
        return KR

    def 실행결과(self):
        return subprocess.run([str(self.Adresár_VALUE / 'native')], timeout=5).returncode

    def 자바대조(self, ZDROJ, Pripojiť_položka=None):
        self.kompilovať_zdroj(ZDROJ, Pripojiť_položka)
        (self.Adresár_VALUE / 'hostiteľ.java').write_text(
            'public class hostiteľ { public static void main(String[] Argumenty) { System.exit(시험.Spustiť_2()); } }', encoding='utf-8')
        subprocess.run(['javac', '-encoding', 'UTF-8', '-d', str(self.Adresár_VALUE)] +
                       [str(Cesta) for Cesta in self.Adresár_VALUE.glob('*.java')], check=True, timeout=30)
        기대 = subprocess.run(['java', '-cp', str(self.Adresár_VALUE), 'hostiteľ'], timeout=5).returncode
        skutočný_údaje = self.실행결과()
        self.assertGreaterEqual(skutočný_údaje, 0, '신호로 종료됨 (샌드박스의 32비트 syscall Ohraničenie 여부 overiť)')
        self.assertEqual(skutočný_údaje, 기대)

    def test_정수연산과이동(self):
        self.자바대조('''public class 시험 {
            static int 섞기(int 가, int SECOND_operand) {
                return ((가 + SECOND_operand) ^ (가 - SECOND_operand) ^ (가 * SECOND_operand) ^ (가 & SECOND_operand) ^ (가 | SECOND_operand))
                    + (가 << SECOND_operand) + (가 >> SECOND_operand) + (가 >>> SECOND_operand);
            }
            public static int Spustiť_2() {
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
            public static int Spustiť_2() {
                int SUM_VALUE = 13;
                for (int 가 = 0; 가 < VALUE.length; 가++)
                    for (int SECOND_operand = 1; SECOND_operand < VALUE.length; SECOND_operand++)
                        SUM_VALUE = SUM_VALUE * 31 + VALUE[가] / VALUE[SECOND_operand] + VALUE[가] % VALUE[SECOND_operand];
                return (SUM_VALUE & 0x7fffffff) % 251;
            }
        }''')

    def test_배열과참조(self):
        self.자바대조('''public class 시험 {
            static int[] Create_položka(int Veľkosť) { return new int[Veľkosť]; }
            public static int Spustiť_2() {
                int[] 가 = Create_položka(8); int[] SECOND_operand = 가; int[] prázdny_objekt = new int[0];
                if (가 != SECOND_operand || 가 == null || prázdny_objekt.length != 0 || 가[7] != 0) return 99;
                int VALUE = (가[2] = 40); 가[2]++; ++가[3]; 가[2] += 7;
                return VALUE + SECOND_operand[2] + SECOND_operand[3];
            }
        }''')

    def test_정적필드와인수순서(self):
        self.자바대조('''public class 시험 {
            static int VALUE = 보조.초기값();
            static int kalkulácia(int 가, int SECOND_operand, int 다, int 라, int 마) {
                return 가 + SECOND_operand * 2 + 다 * 3 + 라 * 4 + 마 * 5;
            }
            public static int Spustiť_2() { return kalkulácia(1, 2, 3, 4, VALUE) + 보조.Čítanie(); }
        }''', {'보조': '''public class 보조 {
            static int VALUE = 3;
            static int 초기값() { return ++VALUE; }
            static int Čítanie() { return VALUE; }
        }'''})

    def test_inicializácia_Cyklus(self):
        self.자바대조('''public class 시험 {
            static int VALUE = 보조.Čítanie() + 1;
            public static int Spustiť_2() { return VALUE * 10 + 보조.Čítanie(); }
        }''', {'보조': '''public class 보조 {
            static int VALUE = 시험.VALUE + 2;
            static int Čítanie() { return VALUE; }
        }'''})

    def test_문자열수정유티에프(self):
        self.자바대조('''public class 시험 {
            static String Spracovanie_textu = "한글\\u0000😀";
            public static int Spustiť_2() {
                if (Spracovanie_textu != "한글\\u0000😀") return 99;
                return (Spracovanie_textu.length() + Spracovanie_textu.charAt(2) + Spracovanie_textu.charAt(3) + Spracovanie_textu.charAt(4)) % 251;
            }
        }''')

    def test_SWITCH_AND_rekurzia(self):
        self.자바대조('''public class 시험 {
            static int faktoriál(int VALUE) { return VALUE <= 1 ? 1 : VALUE * faktoriál(VALUE - 1); }
            static int 연속(int VALUE) {
                switch (VALUE) { case 0: return 3; case 1: return 5; case 2: return 7; default: return 11; }
            }
            static int 드문(int VALUE) {
                switch (VALUE) { case -1000: return 17; case 5000: return 23; default: return 31; }
            }
            public static int Spustiť_2() { return (faktoriál(5) + 연속(0) + 연속(2) + 연속(9) + 드문(-1000) + 드문(0)) % 251; }
        }''')

    def test_wide지역변수(self):
        deklarácia = '\n'.join('int VALUE{} = {};'.format(INDEX, INDEX) for INDEX in range(270))
        sčítanie = '+'.join('VALUE{}'.format(INDEX) for INDEX in range(270))
        self.자바대조('public class 시험 { public static int Spustiť_2() {' + deklarácia +
                    'VALUE269 += 300; return (' + sčítanie + ') % 251; } }')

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
        for telo_správy_VALUE, 기대 in 경우들:
            with self.subTest(telo_správy_VALUE=telo_správy_VALUE):
                self.kompilovať_zdroj('public class 시험 { public static int Spustiť_2() { ' + telo_správy_VALUE + ' } }')
                self.assertEqual(self.실행결과(), 기대)

    def test_미지원기능거부(self):
        경우들 = [
            'static long VALUE; public static int Spustiť_2() { return 0; }',
            'public static int Spustiť_2() { Object VALUE = new Object(); return 0; }',
            'public static int Spustiť_2() { System.out.println("hello"); return 0; }',
            'public static int Spustiť_2() { try { return 1; } catch (Exception chyba) { return 2; } }',
            'public static synchronized int Spustiť_2() { return 0; }',
            'public static int Spustiť_2() { return new byte[3].length; }',
            'static native int externý_VALUE(); public static int Spustiť_2() { return externý_VALUE(); }',
            'int VALUE; public static int Spustiť_2() { return 0; }',
        ]
        for telo_správy_VALUE in 경우들:
            with self.subTest(telo_správy_VALUE=telo_správy_VALUE):
                self.kompilovať_zdroj('public class 시험 { ' + telo_správy_VALUE + ' }', úspech=False)

    def test_실패시기존출력보존(self):
        Výstup = self.Adresár_VALUE / 'native'
        Výstup.write_bytes(b'original-output')
        self.kompilovať_zdroj('public class 시험 { public static int Spustiť_2() { return missing; } }', úspech=False)
        self.assertEqual(Výstup.read_bytes(), b'original-output')

    def test_ELF와독립실행(self):
        self.kompilovať_zdroj('public class 시험 { public static int Spustiť_2() { return 37; } }')
        self.assertEqual((self.Adresár_VALUE / 'native').read_bytes()[:5], b'\x7fELF\x01')
        vyhľadávacia_tabuľka = subprocess.check_output(['readelf', '-l', str(self.Adresár_VALUE / 'native')])
        self.assertNotIn(b'INTERP', vyhľadávacia_tabuľka)
        self.assertEqual(self.실행결과(), 37)

    def test_사용자ELF와ABI분리(self):
        self.kompilovať_zdroj('public class 시험 { public static int Spustiť_2() { return používateľ.실행권한(); } }',
                    {'používateľ': 'public class používateľ { public static native int 실행권한(); }'}, cieľová_hodnota='user')
        údaje = (self.Adresár_VALUE / 'native').read_bytes()
        self.assertEqual(údaje[:5], b'\x7fELF\x01')
        import struct
        self.assertGreaterEqual(struct.unpack_from('<I', údaje, 24)[0], 0x04000000)
        self.assertNotIn(b'INTERP', subprocess.check_output(['readelf', '-l', str(self.Adresár_VALUE / 'native')]))
        # používateľ ELF는 Linux syscall ABI가 아니므로 호스트에서 실행하지 않는다.
        self.kompilovať_zdroj('public class 시험 { public static int Spustiť_2() { return telefón_VALUE.포트읽기(1); } }',
                    {'telefón_VALUE': 'public class telefón_VALUE { public static native int 포트읽기(int VALUE); }'}, úspech=False, cieľová_hodnota='user')

    def test_exportovať_overenie(self):
        ZDROJ = 'public class 시험 { public static int Spustiť_2() { return 0; } static int 호출(int VALUE) { return VALUE; } }'
        self.kompilovať_zdroj(ZDROJ, cieľová_hodnota='kernel', 내보냄='kernel_dispatch=시험.호출')
        self.assertIn(b'kernel_dispatch', subprocess.check_output(['nm', str(self.Adresár_VALUE / 'native')]))
        self.kompilovať_zdroj(ZDROJ, úspech=False, 내보냄='bad;name=시험.호출')
        self.kompilovať_zdroj(ZDROJ, úspech=False, 내보냄='missing=시험.없음')


if __name__ == '__main__':
    unittest.main()
