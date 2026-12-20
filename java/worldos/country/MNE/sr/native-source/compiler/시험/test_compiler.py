"""실제 ELF 실행 + OpenJDK ИСХОД 대조. 임시 시험 자료만 생성한다."""
from pathlib import Path
import subprocess
import sys
import tempfile
import unittest

Компајлер = Path(__file__).resolve().parents[1] / 'Компајлер.py'


class 네이티브시험(unittest.TestCase):
    def setUp(self):
        self.임시 = tempfile.TemporaryDirectory(prefix='jkoros-compiler-test-')
        self.addCleanup(self.임시.cleanup)
        self.директоријум = Path(self.임시.name)

    def 컴파일(self, ИЗВОР, 추가=None, Успех=True, Мета='linux', 내보냄=None):
        경로들 = []
        for Назив, Садржај in dict({'시험': ИЗВОР}, **(추가 or {})).items():
            ПУТАЊА = self.директоријум / (Назив + '.java')
            ПУТАЊА.write_text(Садржај, encoding='utf-8')
            경로들.append(str(ПУТАЊА))
        Наредба = [sys.executable, str(Компајлер), '--target', Мета, '--entry', '시험.Покрени', '-o', str(self.директоријум / 'native')]
        if 내보냄 is not None: Наредба += ['--export', 내보냄]
        ИСХОД = subprocess.run(Наредба + 경로들,
                            stdout=subprocess.PIPE, stderr=subprocess.PIPE, timeout=30)
        if Успех:
            self.assertEqual(ИСХОД.returncode, 0, ИСХОД.stderr.decode('utf-8'))
        else:
            self.assertNotEqual(ИСХОД.returncode, 0)
            self.assertIn('컴파일 ГРЕШКА'.encode(), ИСХОД.stderr)
        return ИСХОД

    def 실행결과(self):
        return subprocess.run([str(self.директоријум / 'native')], timeout=5).returncode

    def 자바대조(self, ИЗВОР, 추가=None):
        self.컴파일(ИЗВОР, 추가)
        (self.директоријум / '호스트.java').write_text(
            'public class 호스트 { public static void main(String[] Аргументи) { System.exit(시험.Покрени()); } }', encoding='utf-8')
        subprocess.run(['javac', '-encoding', 'UTF-8', '-d', str(self.директоријум)] +
                       [str(ПУТАЊА) for ПУТАЊА in self.директоријум.glob('*.java')], check=True, timeout=30)
        기대 = subprocess.run(['java', '-cp', str(self.директоријум), '호스트'], timeout=5).returncode
        실제 = self.실행결과()
        self.assertGreaterEqual(실제, 0, '신호로 종료됨 (샌드박스의 32비트 syscall 제한 여부 확인)')
        self.assertEqual(실제, 기대)

    def test_정수연산과이동(self):
        self.자바대조('''public class 시험 {
            static int 섞기(int 가, int 나) {
                return ((가 + 나) ^ (가 - 나) ^ (가 * 나) ^ (가 & 나) ^ (가 | 나))
                    + (가 << 나) + (가 >> 나) + (가 >>> 나);
            }
            public static int Покрени() {
                int Збир = 7;
                int Вредност = 12345;
                for (int 번호 = -65; 번호 <= 65; 번호++) {
                    Вредност = Вредност * 1664525 + 1013904223;
                    Збир = Збир * 31 + 섞기(Вредност, 번호);
                    Збир += (byte)Вредност + (short)Вредност + (char)Вредност;
                }
                return (Збир & 0x7fffffff) % 251;
            }
        }''')

    def test_나눗셈극값(self):
        self.자바대조('''public class 시험 {
            static int[] Вредност = {0, 1, -1, 7, -7, 2147483647, -2147483648};
            public static int Покрени() {
                int Збир = 13;
                for (int 가 = 0; 가 < Вредност.length; 가++)
                    for (int 나 = 1; 나 < Вредност.length; 나++)
                        Збир = Збир * 31 + Вредност[가] / Вредност[나] + Вредност[가] % Вредност[나];
                return (Збир & 0x7fffffff) % 251;
            }
        }''')

    def test_배열과참조(self):
        self.자바대조('''public class 시험 {
            static int[] 만들기(int Величина) { return new int[Величина]; }
            public static int Покрени() {
                int[] 가 = 만들기(8); int[] 나 = 가; int[] 빈것 = new int[0];
                if (가 != 나 || 가 == null || 빈것.length != 0 || 가[7] != 0) return 99;
                int Вредност = (가[2] = 40); 가[2]++; ++가[3]; 가[2] += 7;
                return Вредност + 나[2] + 나[3];
            }
        }''')

    def test_정적필드와인수순서(self):
        self.자바대조('''public class 시험 {
            static int Вредност = 보조.초기값();
            static int 계산(int 가, int 나, int 다, int 라, int 마) {
                return 가 + 나 * 2 + 다 * 3 + 라 * 4 + 마 * 5;
            }
            public static int Покрени() { return 계산(1, 2, 3, 4, Вредност) + 보조.Чита(); }
        }''', {'보조': '''public class 보조 {
            static int Вредност = 3;
            static int 초기값() { return ++Вредност; }
            static int Чита() { return Вредност; }
        }'''})

    def test_초기화순환(self):
        self.자바대조('''public class 시험 {
            static int Вредност = 보조.Чита() + 1;
            public static int Покрени() { return Вредност * 10 + 보조.Чита(); }
        }''', {'보조': '''public class 보조 {
            static int Вредност = 시험.Вредност + 2;
            static int Чита() { return Вредност; }
        }'''})

    def test_문자열수정유티에프(self):
        self.자바대조('''public class 시험 {
            static String Текст = "한글\\u0000😀";
            public static int Покрени() {
                if (Текст != "한글\\u0000😀") return 99;
                return (Текст.length() + Текст.charAt(2) + Текст.charAt(3) + Текст.charAt(4)) % 251;
            }
        }''')

    def test_switch와재귀(self):
        self.자바대조('''public class 시험 {
            static int 계승(int Вредност) { return Вредност <= 1 ? 1 : Вредност * 계승(Вредност - 1); }
            static int 연속(int Вредност) {
                switch (Вредност) { case 0: return 3; case 1: return 5; case 2: return 7; default: return 11; }
            }
            static int 드문(int Вредност) {
                switch (Вредност) { case -1000: return 17; case 5000: return 23; default: return 31; }
            }
            public static int Покрени() { return (계승(5) + 연속(0) + 연속(2) + 연속(9) + 드문(-1000) + 드문(0)) % 251; }
        }''')

    def test_wide지역변수(self):
        Проглас = '\n'.join('int Вредност{} = {};'.format(번호, 번호) for 번호 in range(270))
        덧셈 = '+'.join('Вредност{}'.format(번호) for 번호 in range(270))
        self.자바대조('public class 시험 { public static int Покрени() {' + Проглас +
                    'Вредност269 += 300; return (' + 덧셈 + ') % 251; } }')

    def test_런타임오류번호(self):
        경우들 = [
            ('int 영 = 0; return 1 / 영;', 101),
            ('int[] Вредност = null; return Вредност.length;', 102),
            ('int[] Вредност = new int[1]; return Вредност[1];', 103),
            ('int[] Вредност = new int[1]; Вредност[-1] = 3; return 0;', 103),
            ('int Вредност = -1; return new int[Вредност].length;', 104),
            ('return new int[65536].length;', 105),
            ('int[] 가 = new int[65535]; return new int[1].length;', 105),
        ]
        for 몸체, 기대 in 경우들:
            with self.subTest(몸체=몸체):
                self.컴파일('public class 시험 { public static int Покрени() { ' + 몸체 + ' } }')
                self.assertEqual(self.실행결과(), 기대)

    def test_미지원기능거부(self):
        경우들 = [
            'static long Вредност; public static int Покрени() { return 0; }',
            'public static int Покрени() { Object Вредност = new Object(); return 0; }',
            'public static int Покрени() { System.out.println("hello"); return 0; }',
            'public static int Покрени() { try { return 1; } catch (Exception ГРЕШКА) { return 2; } }',
            'public static synchronized int Покрени() { return 0; }',
            'public static int Покрени() { return new byte[3].length; }',
            'static native int 외부(); public static int Покрени() { return 외부(); }',
            'int Вредност; public static int Покрени() { return 0; }',
        ]
        for 몸체 in 경우들:
            with self.subTest(몸체=몸체):
                self.컴파일('public class 시험 { ' + 몸체 + ' }', Успех=False)

    def test_실패시기존출력보존(self):
        Излаз = self.директоријум / 'native'
        Излаз.write_bytes(b'original-output')
        self.컴파일('public class 시험 { public static int Покрени() { return missing; } }', Успех=False)
        self.assertEqual(Излаз.read_bytes(), b'original-output')

    def test_ELF와독립실행(self):
        self.컴파일('public class 시험 { public static int Покрени() { return 37; } }')
        self.assertEqual((self.директоријум / 'native').read_bytes()[:5], b'\x7fELF\x01')
        Табела = subprocess.check_output(['readelf', '-l', str(self.директоријум / 'native')])
        self.assertNotIn(b'INTERP', Табела)
        self.assertEqual(self.실행결과(), 37)

    def test_사용자ELF와ABI분리(self):
        self.컴파일('public class 시험 { public static int Покрени() { return Корисник.실행권한(); } }',
                    {'Корисник': 'public class Корисник { public static native int 실행권한(); }'}, Мета='user')
        податак = (self.директоријум / 'native').read_bytes()
        self.assertEqual(податак[:5], b'\x7fELF\x01')
        import struct
        self.assertGreaterEqual(struct.unpack_from('<I', податак, 24)[0], 0x04000000)
        self.assertNotIn(b'INTERP', subprocess.check_output(['readelf', '-l', str(self.директоријум / 'native')]))
        # Корисник ELF는 Linux syscall ABI가 아니므로 호스트에서 실행하지 않는다.
        self.컴파일('public class 시험 { public static int Покрени() { return Уређај.포트읽기(1); } }',
                    {'Уређај': 'public class Уређај { public static native int 포트읽기(int Вредност); }'}, Успех=False, Мета='user')

    def test_내보내기검증(self):
        ИЗВОР = 'public class 시험 { public static int Покрени() { return 0; } static int 호출(int Вредност) { return Вредност; } }'
        self.컴파일(ИЗВОР, Мета='kernel', 내보냄='kernel_dispatch=시험.호출')
        self.assertIn(b'kernel_dispatch', subprocess.check_output(['nm', str(self.директоријум / 'native')]))
        self.컴파일(ИЗВОР, Успех=False, 내보냄='bad;name=시험.호출')
        self.컴파일(ИЗВОР, Успех=False, 내보냄='missing=시험.없음')


if __name__ == '__main__':
    unittest.main()
