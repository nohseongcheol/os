"""фактический_данные ELF ВыполнитьСистемнуюКоманду + OpenJDK результат 대조. временноеЗначение испытания 자료만 생성한다."""
from pathlib import Path
import subprocess
import sys
import tempfile
import unittest

компилятор = Path(__file__).resolve().parents[1] / 'компилятор.py'


class тест_собственный(unittest.TestCase):
    def setUp(self):
        self.временноеЗначение = tempfile.TemporaryDirectory(prefix='jkoros-compiler-test-')
        self.addCleanup(self.временноеЗначение.cleanup)
        self.Каталог_ЗНАЧЕН = Path(self.временноеЗначение.name)

    def компилировать_источник(self, исходныйКод, добавить_ввод=None, успех=True, целевое_значение='linux', экспортируемоеЗначение=None):
        путь_Список = []
        for Название, контент_ЗНАЧЕН in dict({'испытания': исходныйКод}, **(добавить_ввод or {})).items():
            путь = self.Каталог_ЗНАЧЕН / (Название + '.java')
            путь.write_text(контент_ЗНАЧЕН, encoding='utf-8')
            путь_Список.append(str(путь))
        команда = [sys.executable, str(компилятор), '--target', целевое_значение, '--entry', 'испытания.запустить', '-o', str(self.Каталог_ЗНАЧЕН / 'native')]
        if экспортируемоеЗначение is not None: команда += ['--export', экспортируемоеЗначение]
        результат = subprocess.run(команда + путь_Список,
                            stdout=subprocess.PIPE, stderr=subprocess.PIPE, timeout=30)
        if успех:
            self.assertEqual(результат.returncode, 0, результат.stderr.decode('utf-8'))
        else:
            self.assertNotEqual(результат.returncode, 0)
            self.assertIn('компилировать_источник ошибка'.encode(), результат.stderr)
        return результат

    def выполнение_KR(self):
        return subprocess.run([str(self.Каталог_ЗНАЧЕН / 'native')], timeout=5).returncode

    def сравнениеВJava(self, исходныйКод, добавить_ввод=None):
        self.компилировать_источник(исходныйКод, добавить_ввод)
        (self.Каталог_ЗНАЧЕН / 'узел.java').write_text(
            'public class узел { public static void main(String[] аргументы) { System.exit(испытания.запустить()); } }', encoding='utf-8')
        subprocess.run(['javac', '-encoding', 'UTF-8', '-d', str(self.Каталог_ЗНАЧЕН)] +
                       [str(путь) for путь in self.Каталог_ЗНАЧЕН.glob('*.java')], check=True, timeout=30)
        ожидание = subprocess.run(['java', '-cp', str(self.Каталог_ЗНАЧЕН), 'узел'], timeout=5).returncode
        фактический_данные = self.выполнение_KR()
        self.assertGreaterEqual(фактический_данные, 0, '신호로 ужеЗавершился (샌드박스의 32비트 syscall предельноеЗначение 여부 проверять)')
        self.assertEqual(фактический_данные, ожидание)

    def test_целочисленные_операции_и_сдвиги(self):
        self.сравнениеВJava('''public class испытания {
            static int 섞기(int первыйОперанд, int СЕКУНДЫ_операнд) {
                return ((первыйОперанд + СЕКУНДЫ_операнд) ^ (первыйОперанд - СЕКУНДЫ_операнд) ^ (первыйОперанд * СЕКУНДЫ_операнд) ^ (первыйОперанд & СЕКУНДЫ_операнд) ^ (первыйОперанд | СЕКУНДЫ_операнд))
                    + (первыйОперанд << СЕКУНДЫ_операнд) + (первыйОперанд >> СЕКУНДЫ_операнд) + (первыйОперанд >>> СЕКУНДЫ_операнд);
            }
            public static int запустить() {
                int SUM_ЗНАЧЕН = 7;
                int ЗНАЧЕН = 12345;
                for (int ИНДЕКС = -65; ИНДЕКС <= 65; ИНДЕКС++) {
                    ЗНАЧЕН = ЗНАЧЕН * 1664525 + 1013904223;
                    SUM_ЗНАЧЕН = SUM_ЗНАЧЕН * 31 + 섞기(ЗНАЧЕН, ИНДЕКС);
                    SUM_ЗНАЧЕН += (byte)ЗНАЧЕН + (short)ЗНАЧЕН + (char)ЗНАЧЕН;
                }
                return (SUM_ЗНАЧЕН & 0x7fffffff) % 251;
            }
        }''')

    def test_деление_на_границах_диапазона(self):
        self.сравнениеВJava('''public class испытания {
            static int[] ЗНАЧЕН = {0, 1, -1, 7, -7, 2147483647, -2147483648};
            public static int запустить() {
                int SUM_ЗНАЧЕН = 13;
                for (int первыйОперанд = 0; первыйОперанд < ЗНАЧЕН.length; первыйОперанд++)
                    for (int СЕКУНДЫ_операнд = 1; СЕКУНДЫ_операнд < ЗНАЧЕН.length; СЕКУНДЫ_операнд++)
                        SUM_ЗНАЧЕН = SUM_ЗНАЧЕН * 31 + ЗНАЧЕН[первыйОперанд] / ЗНАЧЕН[СЕКУНДЫ_операнд] + ЗНАЧЕН[первыйОперанд] % ЗНАЧЕН[СЕКУНДЫ_операнд];
                return (SUM_ЗНАЧЕН & 0x7fffffff) % 251;
            }
        }''')

    def test_массивы_и_ссылки(self):
        self.сравнениеВJava('''public class испытания {
            static int[] Create_ввод(int Размер) { return new int[Размер]; }
            public static int запустить() {
                int[] первыйОперанд = Create_ввод(8); int[] СЕКУНДЫ_операнд = первыйОперанд; int[] пустой_объект = new int[0];
                if (первыйОперанд != СЕКУНДЫ_операнд || первыйОперанд == null || пустой_объект.length != 0 || первыйОперанд[7] != 0) return 99;
                int ЗНАЧЕН = (первыйОперанд[2] = 40); первыйОперанд[2]++; ++первыйОперанд[3]; первыйОперанд[2] += 7;
                return ЗНАЧЕН + СЕКУНДЫ_операнд[2] + СЕКУНДЫ_операнд[3];
            }
        }''')

    def test_статические_поля_и_порядок_аргументов(self):
        self.сравнениеВJava('''public class испытания {
            static int ЗНАЧЕН = вспомогательноеЗначение.начальноеЗначение();
            static int Вычисление(int первыйОперанд, int СЕКУНДЫ_операнд, int третийОперанд, int четвёртыйОперанд, int пятыйОперанд) {
                return первыйОперанд + СЕКУНДЫ_операнд * 2 + третийОперанд * 3 + четвёртыйОперанд * 4 + пятыйОперанд * 5;
            }
            public static int запустить() { return Вычисление(1, 2, 3, 4, ЗНАЧЕН) + вспомогательноеЗначение.Чтение(); }
        }''', {'вспомогательноеЗначение': '''public class вспомогательноеЗначение {
            static int ЗНАЧЕН = 3;
            static int начальноеЗначение() { return ++ЗНАЧЕН; }
            static int Чтение() { return ЗНАЧЕН; }
        }'''})

    def тест_инициализация_цикл(self):
        self.сравнениеВJava('''public class испытания {
            static int ЗНАЧЕН = вспомогательноеЗначение.Чтение() + 1;
            public static int запустить() { return ЗНАЧЕН * 10 + вспомогательноеЗначение.Чтение(); }
        }''', {'вспомогательноеЗначение': '''public class вспомогательноеЗначение {
            static int ЗНАЧЕН = испытания.ЗНАЧЕН + 2;
            static int Чтение() { return ЗНАЧЕН; }
        }'''})

    def test_строки_в_изменённой_UTF8(self):
        self.сравнениеВJava('''public class испытания {
            static String текст = "한글\\u0000😀";
            public static int запустить() {
                if (текст != "한글\\u0000😀") return 99;
                return (текст.length() + текст.charAt(2) + текст.charAt(3) + текст.charAt(4)) % 251;
            }
        }''')

    def тест_перейти_И_рекурсия(self):
        self.сравнениеВJava('''public class испытания {
            static int факториал(int ЗНАЧЕН) { return ЗНАЧЕН <= 1 ? 1 : ЗНАЧЕН * факториал(ЗНАЧЕН - 1); }
            static int 연속(int ЗНАЧЕН) {
                switch (ЗНАЧЕН) { case 0: return 3; case 1: return 5; case 2: return 7; default: return 11; }
            }
            static int 드문(int ЗНАЧЕН) {
                switch (ЗНАЧЕН) { case -1000: return 17; case 5000: return 23; default: return 31; }
            }
            public static int запустить() { return (факториал(5) + 연속(0) + 연속(2) + 연속(9) + 드문(-1000) + 드문(0)) % 251; }
        }''')

    def test_локальные_переменные_с_wide(self):
        декларация = '\n'.join('int ЗНАЧЕН{} = {};'.format(ИНДЕКС, ИНДЕКС) for ИНДЕКС in range(270))
        сложение = '+'.join('ЗНАЧЕН{}'.format(ИНДЕКС) for ИНДЕКС in range(270))
        self.сравнениеВJava('public class испытания { public static int запустить() {' + декларация +
                    'ЗНАЧЕН269 += 300; return (' + сложение + ') % 251; } }')

    def test_номера_ошибок_исполнения(self):
        записиВариантов = [
            ('int нуль_операнд = 0; return 1 / нуль_операнд;', 101),
            ('int[] ЗНАЧЕН = null; return ЗНАЧЕН.length;', 102),
            ('int[] ЗНАЧЕН = new int[1]; return ЗНАЧЕН[1];', 103),
            ('int[] ЗНАЧЕН = new int[1]; ЗНАЧЕН[-1] = 3; return 0;', 103),
            ('int ЗНАЧЕН = -1; return new int[ЗНАЧЕН].length;', 104),
            ('return new int[65536].length;', 105),
            ('int[] первыйОперанд = new int[65535]; return new int[1].length;', 105),
        ]
        for текст_сообщения_ЗНАЧЕН, ожидание in записиВариантов:
            with self.subTest(текст_сообщения_ЗНАЧЕН=текст_сообщения_ЗНАЧЕН):
                self.компилировать_источник('public class испытания { public static int запустить() { ' + текст_сообщения_ЗНАЧЕН + ' } }')
                self.assertEqual(self.выполнение_KR(), ожидание)

    def test_отказ_для_неподдерживаемой_возможности(self):
        записиВариантов = [
            'static long ЗНАЧЕН; public static int запустить() { return 0; }',
            'public static int запустить() { Object ЗНАЧЕН = new Object(); return 0; }',
            'public static int запустить() { System.out.println("hello"); return 0; }',
            'public static int запустить() { try { return 1; } catch (Exception ошибка) { return 2; } }',
            'public static synchronized int запустить() { return 0; }',
            'public static int запустить() { return new byte[3].length; }',
            'static native int внешний_ЗНАЧЕН(); public static int запустить() { return внешний_ЗНАЧЕН(); }',
            'int ЗНАЧЕН; public static int запустить() { return 0; }',
        ]
        for текст_сообщения_ЗНАЧЕН in записиВариантов:
            with self.subTest(текст_сообщения_ЗНАЧЕН=текст_сообщения_ЗНАЧЕН):
                self.компилировать_источник('public class испытания { ' + текст_сообщения_ЗНАЧЕН + ' }', успех=False)

    def test_сохранение_прежнего_результата_при_ошибке(self):
        текстовыйВывод = self.Каталог_ЗНАЧЕН / 'native'
        текстовыйВывод.write_bytes(b'original-output')
        self.компилировать_источник('public class испытания { public static int запустить() { return missing; } }', успех=False)
        self.assertEqual(текстовыйВывод.read_bytes(), b'original-output')

    def test_выполнение_ELF_и_автономный_запуск(self):
        self.компилировать_источник('public class испытания { public static int запустить() { return 37; } }')
        self.assertEqual((self.Каталог_ЗНАЧЕН / 'native').read_bytes()[:5], b'\x7fELF\x01')
        таблица_подстановки = subprocess.check_output(['readelf', '-l', str(self.Каталог_ЗНАЧЕН / 'native')])
        self.assertNotIn(b'INTERP', таблица_подстановки)
        self.assertEqual(self.выполнение_KR(), 37)

    def test_разделение_пользовательского_ELF_и_ABI(self):
        self.компилировать_источник('public class испытания { public static int запустить() { return пространство_пользователя.выполнение_Полномочие(); } }',
                    {'пространство_пользователя': 'public class пространство_пользователя { public static native int выполнение_Полномочие(); }'}, целевое_значение='user')
        данные = (self.Каталог_ЗНАЧЕН / 'native').read_bytes()
        self.assertEqual(данные[:5], b'\x7fELF\x01')
        import struct
        self.assertGreaterEqual(struct.unpack_from('<I', данные, 24)[0], 0x04000000)
        self.assertNotIn(b'INTERP', subprocess.check_output(['readelf', '-l', str(self.Каталог_ЗНАЧЕН / 'native')]))
        # пространство_пользователя ELF는 Linux syscall ABI가 아니므로 호스트에서 실행하지 않는다.
        self.компилировать_источник('public class испытания { public static int запустить() { return устройство_ЗНАЧЕН.чтение_аппаратный_порт(1); } }',
                    {'устройство_ЗНАЧЕН': 'public class устройство_ЗНАЧЕН { public static native int чтение_аппаратный_порт(int ЗНАЧЕН); }'}, успех=False, целевое_значение='user')

    def тест_экспортировать_проверка(self):
        исходныйКод = 'public class испытания { public static int запустить() { return 0; } static int вызватьПодпрограмму(int ЗНАЧЕН) { return ЗНАЧЕН; } }'
        self.компилировать_источник(исходныйКод, целевое_значение='kernel', экспортируемоеЗначение='kernel_dispatch=испытания.вызватьПодпрограмму')
        self.assertIn(b'kernel_dispatch', subprocess.check_output(['nm', str(self.Каталог_ЗНАЧЕН / 'native')]))
        self.компилировать_источник(исходныйКод, успех=False, экспортируемоеЗначение='bad;name=испытания.вызватьПодпрограмму')
        self.компилировать_источник(исходныйКод, успех=False, экспортируемоеЗначение='missing=испытания.없음')



тест_собственный.test_тест_инициализация_цикл = тест_собственный.тест_инициализация_цикл
тест_собственный.test_тест_перейти_И_рекурсия = тест_собственный.тест_перейти_И_рекурсия
тест_собственный.test_тест_экспортировать_проверка = тест_собственный.тест_экспортировать_проверка

if __name__ == '__main__':
    unittest.main()
