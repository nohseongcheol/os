"""faktisk_data ELF Utfør_kommando + OpenJDK forretningsmål 대조. 임시 시험 자료만 생성한다."""
from pathlib import Path
import subprocess
import sys
import tempfile
import unittest

kompilator = Path(__file__).resolve().parents[1] / 'kompilator.py'


class 네이티브시험(unittest.TestCase):
    def setUp(self):
        self.임시 = tempfile.TemporaryDirectory(prefix='jkoros-compiler-test-')
        self.addCleanup(self.임시.cleanup)
        self.katalog_VALUE = Path(self.임시.name)

    def byggje_kjelde(self, KJELDE, 추가=None, suksess=True, mål='linux', 내보냄=None):
        bane_Liste = []
        for Namn, Innhald_VALUE in dict({'시험': KJELDE}, **(추가 or {})).items():
            STIGE = self.katalog_VALUE / (Namn + '.java')
            STIGE.write_text(Innhald_VALUE, encoding='utf-8')
            bane_Liste.append(str(STIGE))
        Kommando = [sys.executable, str(kompilator), '--target', mål, '--entry', '시험.Køyr_2', '-o', str(self.katalog_VALUE / 'native')]
        if 내보냄 is not None: Kommando += ['--export', 내보냄]
        forretningsmål = subprocess.run(Kommando + bane_Liste,
                            stdout=subprocess.PIPE, stderr=subprocess.PIPE, timeout=30)
        if suksess:
            self.assertEqual(forretningsmål.returncode, 0, forretningsmål.stderr.decode('utf-8'))
        else:
            self.assertNotEqual(forretningsmål.returncode, 0)
            self.assertIn('byggje_kjelde FEIL'.encode(), forretningsmål.stderr)
        return forretningsmål

    def 실행결과(self):
        return subprocess.run([str(self.katalog_VALUE / 'native')], timeout=5).returncode

    def 자바대조(self, KJELDE, 추가=None):
        self.byggje_kjelde(KJELDE, 추가)
        (self.katalog_VALUE / 'vert.java').write_text(
            'public class vert { public static void main(String[] Argument) { System.exit(시험.Køyr_2()); } }', encoding='utf-8')
        subprocess.run(['javac', '-encoding', 'UTF-8', '-d', str(self.katalog_VALUE)] +
                       [str(STIGE) for STIGE in self.katalog_VALUE.glob('*.java')], check=True, timeout=30)
        기대 = subprocess.run(['java', '-cp', str(self.katalog_VALUE), 'vert'], timeout=5).returncode
        faktisk_data = self.실행결과()
        self.assertGreaterEqual(faktisk_data, 0, '신호로 종료됨 (샌드박스의 32비트 syscall Avgrensing 여부 stadfeste)')
        self.assertEqual(faktisk_data, 기대)

    def test_정수연산과이동(self):
        self.자바대조('''public class 시험 {
            static int 섞기(int 가, int 나) {
                return ((가 + 나) ^ (가 - 나) ^ (가 * 나) ^ (가 & 나) ^ (가 | 나))
                    + (가 << 나) + (가 >> 나) + (가 >>> 나);
            }
            public static int Køyr_2() {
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
            public static int Køyr_2() {
                int SUM_VALUE = 13;
                for (int 가 = 0; 가 < VALUE.length; 가++)
                    for (int 나 = 1; 나 < VALUE.length; 나++)
                        SUM_VALUE = SUM_VALUE * 31 + VALUE[가] / VALUE[나] + VALUE[가] % VALUE[나];
                return (SUM_VALUE & 0x7fffffff) % 251;
            }
        }''')

    def test_배열과참조(self):
        self.자바대조('''public class 시험 {
            static int[] Opprett_oppføring(int Storleik) { return new int[Storleik]; }
            public static int Køyr_2() {
                int[] 가 = Opprett_oppføring(8); int[] 나 = 가; int[] tom_objekt = new int[0];
                if (가 != 나 || 가 == null || tom_objekt.length != 0 || 가[7] != 0) return 99;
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
            public static int Køyr_2() { return 계산(1, 2, 3, 4, VALUE) + 보조.Les(); }
        }''', {'보조': '''public class 보조 {
            static int VALUE = 3;
            static int 초기값() { return ++VALUE; }
            static int Les() { return VALUE; }
        }'''})

    def test_초기화순환(self):
        self.자바대조('''public class 시험 {
            static int VALUE = 보조.Les() + 1;
            public static int Køyr_2() { return VALUE * 10 + 보조.Les(); }
        }''', {'보조': '''public class 보조 {
            static int VALUE = 시험.VALUE + 2;
            static int Les() { return VALUE; }
        }'''})

    def test_문자열수정유티에프(self):
        self.자바대조('''public class 시험 {
            static String Tekst = "한글\\u0000😀";
            public static int Køyr_2() {
                if (Tekst != "한글\\u0000😀") return 99;
                return (Tekst.length() + Tekst.charAt(2) + Tekst.charAt(3) + Tekst.charAt(4)) % 251;
            }
        }''')

    def test_switch와재귀(self):
        self.자바대조('''public class 시험 {
            static int fakultet(int VALUE) { return VALUE <= 1 ? 1 : VALUE * fakultet(VALUE - 1); }
            static int 연속(int VALUE) {
                switch (VALUE) { case 0: return 3; case 1: return 5; case 2: return 7; default: return 11; }
            }
            static int 드문(int VALUE) {
                switch (VALUE) { case -1000: return 17; case 5000: return 23; default: return 31; }
            }
            public static int Køyr_2() { return (fakultet(5) + 연속(0) + 연속(2) + 연속(9) + 드문(-1000) + 드문(0)) % 251; }
        }''')

    def test_wide지역변수(self):
        erklæring = '\n'.join('int VALUE{} = {};'.format(INDEX, INDEX) for INDEX in range(270))
        addisjon = '+'.join('VALUE{}'.format(INDEX) for INDEX in range(270))
        self.자바대조('public class 시험 { public static int Køyr_2() {' + erklæring +
                    'VALUE269 += 300; return (' + addisjon + ') % 251; } }')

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
        for brødtekst_VALUE, 기대 in 경우들:
            with self.subTest(brødtekst_VALUE=brødtekst_VALUE):
                self.byggje_kjelde('public class 시험 { public static int Køyr_2() { ' + brødtekst_VALUE + ' } }')
                self.assertEqual(self.실행결과(), 기대)

    def test_미지원기능거부(self):
        경우들 = [
            'static long VALUE; public static int Køyr_2() { return 0; }',
            'public static int Køyr_2() { Object VALUE = new Object(); return 0; }',
            'public static int Køyr_2() { System.out.println("hello"); return 0; }',
            'public static int Køyr_2() { try { return 1; } catch (Exception FEIL) { return 2; } }',
            'public static synchronized int Køyr_2() { return 0; }',
            'public static int Køyr_2() { return new byte[3].length; }',
            'static native int ekstern_VALUE(); public static int Køyr_2() { return ekstern_VALUE(); }',
            'int VALUE; public static int Køyr_2() { return 0; }',
        ]
        for brødtekst_VALUE in 경우들:
            with self.subTest(brødtekst_VALUE=brødtekst_VALUE):
                self.byggje_kjelde('public class 시험 { ' + brødtekst_VALUE + ' }', suksess=False)

    def test_실패시기존출력보존(self):
        Utdata = self.katalog_VALUE / 'native'
        Utdata.write_bytes(b'original-output')
        self.byggje_kjelde('public class 시험 { public static int Køyr_2() { return missing; } }', suksess=False)
        self.assertEqual(Utdata.read_bytes(), b'original-output')

    def test_ELF와독립실행(self):
        self.byggje_kjelde('public class 시험 { public static int Køyr_2() { return 37; } }')
        self.assertEqual((self.katalog_VALUE / 'native').read_bytes()[:5], b'\x7fELF\x01')
        LOOKUP_tabell = subprocess.check_output(['readelf', '-l', str(self.katalog_VALUE / 'native')])
        self.assertNotIn(b'INTERP', LOOKUP_tabell)
        self.assertEqual(self.실행결과(), 37)

    def test_사용자ELF와ABI분리(self):
        self.byggje_kjelde('public class 시험 { public static int Køyr_2() { return brukar.실행권한(); } }',
                    {'brukar': 'public class brukar { public static native int 실행권한(); }'}, mål='user')
        data = (self.katalog_VALUE / 'native').read_bytes()
        self.assertEqual(data[:5], b'\x7fELF\x01')
        import struct
        self.assertGreaterEqual(struct.unpack_from('<I', data, 24)[0], 0x04000000)
        self.assertNotIn(b'INTERP', subprocess.check_output(['readelf', '-l', str(self.katalog_VALUE / 'native')]))
        # brukar ELF는 Linux syscall ABI가 아니므로 호스트에서 실행하지 않는다.
        self.byggje_kjelde('public class 시험 { public static int Køyr_2() { return mobil_VALUE.포트읽기(1); } }',
                    {'mobil_VALUE': 'public class mobil_VALUE { public static native int 포트읽기(int VALUE); }'}, suksess=False, mål='user')

    def test_내보내기검증(self):
        KJELDE = 'public class 시험 { public static int Køyr_2() { return 0; } static int 호출(int VALUE) { return VALUE; } }'
        self.byggje_kjelde(KJELDE, mål='kernel', 내보냄='kernel_dispatch=시험.호출')
        self.assertIn(b'kernel_dispatch', subprocess.check_output(['nm', str(self.katalog_VALUE / 'native')]))
        self.byggje_kjelde(KJELDE, suksess=False, 내보냄='bad;name=시험.호출')
        self.byggje_kjelde(KJELDE, suksess=False, 내보냄='missing=시험.없음')


if __name__ == '__main__':
    unittest.main()
