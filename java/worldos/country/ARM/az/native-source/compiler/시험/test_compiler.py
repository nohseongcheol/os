"""faktiki_verilənlər ELF icra_etmək_əmr + OpenJDK ölçü 대조. 임시 시험 자료만 생성한다."""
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
        self.kataloq_VALUE = Path(self.임시.name)

    def qurmaq_mənbə(self, QAYNAQ, 추가=None, uğur=True, hədəf='linux', 내보냄=None):
        yol_Siyahı = []
        for Ad, Məzmun_VALUE in dict({'시험': QAYNAQ}, **(추가 or {})).items():
            Cığır = self.kataloq_VALUE / (Ad + '.java')
            Cığır.write_text(Məzmun_VALUE, encoding='utf-8')
            yol_Siyahı.append(str(Cığır))
        Əmr = [sys.executable, str(컴파일러), '--target', hədəf, '--entry', '시험.İcra_Et', '-o', str(self.kataloq_VALUE / 'native')]
        if 내보냄 is not None: Əmr += ['--export', 내보냄]
        ölçü = subprocess.run(Əmr + yol_Siyahı,
                            stdout=subprocess.PIPE, stderr=subprocess.PIPE, timeout=30)
        if uğur:
            self.assertEqual(ölçü.returncode, 0, ölçü.stderr.decode('utf-8'))
        else:
            self.assertNotEqual(ölçü.returncode, 0)
            self.assertIn('qurmaq_mənbə XƏTA'.encode(), ölçü.stderr)
        return ölçü

    def 실행결과(self):
        return subprocess.run([str(self.kataloq_VALUE / 'native')], timeout=5).returncode

    def 자바대조(self, QAYNAQ, 추가=None):
        self.qurmaq_mənbə(QAYNAQ, 추가)
        (self.kataloq_VALUE / 'host.java').write_text(
            'public class host { public static void main(String[] 인수) { System.exit(시험.İcra_Et()); } }', encoding='utf-8')
        subprocess.run(['javac', '-encoding', 'UTF-8', '-d', str(self.kataloq_VALUE)] +
                       [str(Cığır) for Cığır in self.kataloq_VALUE.glob('*.java')], check=True, timeout=30)
        기대 = subprocess.run(['java', '-cp', str(self.kataloq_VALUE), 'host'], timeout=5).returncode
        faktiki_verilənlər = self.실행결과()
        self.assertGreaterEqual(faktiki_verilənlər, 0, '신호로 종료됨 (샌드박스의 32비트 syscall 제한 여부 yoxlamaq)')
        self.assertEqual(faktiki_verilənlər, 기대)

    def test_정수연산과이동(self):
        self.자바대조('''public class 시험 {
            static int 섞기(int 가, int 나) {
                return ((가 + 나) ^ (가 - 나) ^ (가 * 나) ^ (가 & 나) ^ (가 | 나))
                    + (가 << 나) + (가 >> 나) + (가 >>> 나);
            }
            public static int İcra_Et() {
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
            public static int İcra_Et() {
                int SUM_VALUE = 13;
                for (int 가 = 0; 가 < VALUE.length; 가++)
                    for (int 나 = 1; 나 < VALUE.length; 나++)
                        SUM_VALUE = SUM_VALUE * 31 + VALUE[가] / VALUE[나] + VALUE[가] % VALUE[나];
                return (SUM_VALUE & 0x7fffffff) % 251;
            }
        }''')

    def test_배열과참조(self):
        self.자바대조('''public class 시험 {
            static int[] yarat_daxiletmə(int Böyüklük) { return new int[Böyüklük]; }
            public static int İcra_Et() {
                int[] 가 = yarat_daxiletmə(8); int[] 나 = 가; int[] boş_obyekt = new int[0];
                if (가 != 나 || 가 == null || boş_obyekt.length != 0 || 가[7] != 0) return 99;
                int VALUE = (가[2] = 40); 가[2]++; ++가[3]; 가[2] += 7;
                return VALUE + 나[2] + 나[3];
            }
        }''')

    def test_정적필드와인수순서(self):
        self.자바대조('''public class 시험 {
            static int VALUE = 보조.초기값();
            static int haqq_hesab(int 가, int 나, int 다, int 라, int 마) {
                return 가 + 나 * 2 + 다 * 3 + 라 * 4 + 마 * 5;
            }
            public static int İcra_Et() { return haqq_hesab(1, 2, 3, 4, VALUE) + 보조.Oxuma(); }
        }''', {'보조': '''public class 보조 {
            static int VALUE = 3;
            static int 초기값() { return ++VALUE; }
            static int Oxuma() { return VALUE; }
        }'''})

    def test_초기화순환(self):
        self.자바대조('''public class 시험 {
            static int VALUE = 보조.Oxuma() + 1;
            public static int İcra_Et() { return VALUE * 10 + 보조.Oxuma(); }
        }''', {'보조': '''public class 보조 {
            static int VALUE = 시험.VALUE + 2;
            static int Oxuma() { return VALUE; }
        }'''})

    def test_문자열수정유티에프(self):
        self.자바대조('''public class 시험 {
            static String Mətn = "한글\\u0000😀";
            public static int İcra_Et() {
                if (Mətn != "한글\\u0000😀") return 99;
                return (Mətn.length() + Mətn.charAt(2) + Mətn.charAt(3) + Mətn.charAt(4)) % 251;
            }
        }''')

    def test_switch와재귀(self):
        self.자바대조('''public class 시험 {
            static int faktorial(int VALUE) { return VALUE <= 1 ? 1 : VALUE * faktorial(VALUE - 1); }
            static int 연속(int VALUE) {
                switch (VALUE) { case 0: return 3; case 1: return 5; case 2: return 7; default: return 11; }
            }
            static int 드문(int VALUE) {
                switch (VALUE) { case -1000: return 17; case 5000: return 23; default: return 31; }
            }
            public static int İcra_Et() { return (faktorial(5) + 연속(0) + 연속(2) + 연속(9) + 드문(-1000) + 드문(0)) % 251; }
        }''')

    def test_wide지역변수(self):
        bəyannamə = '\n'.join('int VALUE{} = {};'.format(INDEX, INDEX) for INDEX in range(270))
        덧셈 = '+'.join('VALUE{}'.format(INDEX) for INDEX in range(270))
        self.자바대조('public class 시험 { public static int İcra_Et() {' + bəyannamə +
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
                self.qurmaq_mənbə('public class 시험 { public static int İcra_Et() { ' + 몸체 + ' } }')
                self.assertEqual(self.실행결과(), 기대)

    def test_미지원기능거부(self):
        경우들 = [
            'static long VALUE; public static int İcra_Et() { return 0; }',
            'public static int İcra_Et() { Object VALUE = new Object(); return 0; }',
            'public static int İcra_Et() { System.out.println("hello"); return 0; }',
            'public static int İcra_Et() { try { return 1; } catch (Exception XƏTA) { return 2; } }',
            'public static synchronized int İcra_Et() { return 0; }',
            'public static int İcra_Et() { return new byte[3].length; }',
            'static native int 외부(); public static int İcra_Et() { return 외부(); }',
            'int VALUE; public static int İcra_Et() { return 0; }',
        ]
        for 몸체 in 경우들:
            with self.subTest(몸체=몸체):
                self.qurmaq_mənbə('public class 시험 { ' + 몸체 + ' }', uğur=False)

    def test_실패시기존출력보존(self):
        çıxış = self.kataloq_VALUE / 'native'
        çıxış.write_bytes(b'original-output')
        self.qurmaq_mənbə('public class 시험 { public static int İcra_Et() { return missing; } }', uğur=False)
        self.assertEqual(çıxış.read_bytes(), b'original-output')

    def test_ELF와독립실행(self):
        self.qurmaq_mənbə('public class 시험 { public static int İcra_Et() { return 37; } }')
        self.assertEqual((self.kataloq_VALUE / 'native').read_bytes()[:5], b'\x7fELF\x01')
        LOOKUP_cədvəl = subprocess.check_output(['readelf', '-l', str(self.kataloq_VALUE / 'native')])
        self.assertNotIn(b'INTERP', LOOKUP_cədvəl)
        self.assertEqual(self.실행결과(), 37)

    def test_사용자ELF와ABI분리(self):
        self.qurmaq_mənbə('public class 시험 { public static int İcra_Et() { return istifadəçi.실행권한(); } }',
                    {'istifadəçi': 'public class istifadəçi { public static native int 실행권한(); }'}, hədəf='user')
        verilənlər = (self.kataloq_VALUE / 'native').read_bytes()
        self.assertEqual(verilənlər[:5], b'\x7fELF\x01')
        import struct
        self.assertGreaterEqual(struct.unpack_from('<I', verilənlər, 24)[0], 0x04000000)
        self.assertNotIn(b'INTERP', subprocess.check_output(['readelf', '-l', str(self.kataloq_VALUE / 'native')]))
        # istifadəçi ELF는 Linux syscall ABI가 아니므로 호스트에서 실행하지 않는다.
        self.qurmaq_mənbə('public class 시험 { public static int İcra_Et() { return cihaz_VALUE.포트읽기(1); } }',
                    {'cihaz_VALUE': 'public class cihaz_VALUE { public static native int 포트읽기(int VALUE); }'}, uğur=False, hədəf='user')

    def test_내보내기검증(self):
        QAYNAQ = 'public class 시험 { public static int İcra_Et() { return 0; } static int 호출(int VALUE) { return VALUE; } }'
        self.qurmaq_mənbə(QAYNAQ, hədəf='kernel', 내보냄='kernel_dispatch=시험.호출')
        self.assertIn(b'kernel_dispatch', subprocess.check_output(['nm', str(self.kataloq_VALUE / 'native')]))
        self.qurmaq_mənbə(QAYNAQ, uğur=False, 내보냄='bad;name=시험.호출')
        self.qurmaq_mənbə(QAYNAQ, uğur=False, 내보냄='missing=시험.없음')


if __name__ == '__main__':
    unittest.main()
