"""الفعلي_بيانات ELF ينفذ_أمر + OpenJDK نتيجة 대조. قيمة_مؤقتة اختبارات 자료만 생성한다."""
from pathlib import Path
import subprocess
import sys
import tempfile
import unittest

محول_برمجي = Path(__file__).resolve().parents[1] / 'محول_برمجي.py'


class يختبر_أصلي(unittest.TestCase):
    def setUp(self):
        self.قيمة_مؤقتة = tempfile.TemporaryDirectory(prefix='jkoros-compiler-test-')
        self.addCleanup(self.قيمة_مؤقتة.cleanup)
        self.دليل_قيمة = Path(self.قيمة_مؤقتة.name)

    def يحول_برمجياً_مصدر(self, مصدر, إلحاق_إدخال=None, نَجَاح=True, الهدف='linux', القيمة_المصدرة=None):
        مسار_قائمة = []
        for اسم, محتوى_قيمة in dict({'اختبارات': مصدر}, **(إلحاق_إدخال or {})).items():
            مسار = self.دليل_قيمة / (اسم + '.java')
            مسار.write_text(محتوى_قيمة, encoding='utf-8')
            مسار_قائمة.append(str(مسار))
        أمر = [sys.executable, str(محول_برمجي), '--target', الهدف, '--entry', 'اختبارات.تشغيل', '-o', str(self.دليل_قيمة / 'native')]
        if القيمة_المصدرة is not None: أمر += ['--export', القيمة_المصدرة]
        نتيجة = subprocess.run(أمر + مسار_قائمة,
                            stdout=subprocess.PIPE, stderr=subprocess.PIPE, timeout=30)
        if نَجَاح:
            self.assertEqual(نتيجة.returncode, 0, نتيجة.stderr.decode('utf-8'))
        else:
            self.assertNotEqual(نتيجة.returncode, 0)
            self.assertIn('يحول_برمجياً_مصدر خطأ'.encode(), نتيجة.stderr)
        return نتيجة

    def نتيجة_التنفيذ(self):
        return subprocess.run([str(self.دليل_قيمة / 'native')], timeout=5).returncode

    def المقارنة_في_جافا(self, مصدر, إلحاق_إدخال=None):
        self.يحول_برمجياً_مصدر(مصدر, إلحاق_إدخال)
        (self.دليل_قيمة / 'مضيف.java').write_text(
            'public class مضيف { public static void main(String[] وسائط) { System.exit(اختبارات.تشغيل()); } }', encoding='utf-8')
        subprocess.run(['javac', '-encoding', 'UTF-8', '-d', str(self.دليل_قيمة)] +
                       [str(مسار) for مسار in self.دليل_قيمة.glob('*.java')], check=True, timeout=30)
        المتوقع = subprocess.run(['java', '-cp', str(self.دليل_قيمة), 'مضيف'], timeout=5).returncode
        الفعلي_بيانات = self.نتيجة_التنفيذ()
        self.assertGreaterEqual(الفعلي_بيانات, 0, '신호로 انتهى_التنفيذ (샌드박스의 32비트 syscall قيمة_الحد 여부 يتحقق)')
        self.assertEqual(الفعلي_بيانات, المتوقع)

    def test_حساب_الأعداد_الصحيحة_والإزاحة(self):
        self.المقارنة_في_جافا('''public class اختبارات {
            static int 섞기(int المعامل_الأول, int المعامل_الثاني) {
                return ((المعامل_الأول + المعامل_الثاني) ^ (المعامل_الأول - المعامل_الثاني) ^ (المعامل_الأول * المعامل_الثاني) ^ (المعامل_الأول & المعامل_الثاني) ^ (المعامل_الأول | المعامل_الثاني))
                    + (المعامل_الأول << المعامل_الثاني) + (المعامل_الأول >> المعامل_الثاني) + (المعامل_الأول >>> المعامل_الثاني);
            }
            public static int تشغيل() {
                int مَجْمُوع = 7;
                int قيمة = 12345;
                for (int فهرس = -65; فهرس <= 65; فهرس++) {
                    قيمة = قيمة * 1664525 + 1013904223;
                    مَجْمُوع = مَجْمُوع * 31 + 섞기(قيمة, فهرس);
                    مَجْمُوع += (byte)قيمة + (short)قيمة + (char)قيمة;
                }
                return (مَجْمُوع & 0x7fffffff) % 251;
            }
        }''')

    def test_القسمة_عند_القيم_الحدية(self):
        self.المقارنة_في_جافا('''public class اختبارات {
            static int[] قيمة = {0, 1, -1, 7, -7, 2147483647, -2147483648};
            public static int تشغيل() {
                int مَجْمُوع = 13;
                for (int المعامل_الأول = 0; المعامل_الأول < قيمة.length; المعامل_الأول++)
                    for (int المعامل_الثاني = 1; المعامل_الثاني < قيمة.length; المعامل_الثاني++)
                        مَجْمُوع = مَجْمُوع * 31 + قيمة[المعامل_الأول] / قيمة[المعامل_الثاني] + قيمة[المعامل_الأول] % قيمة[المعامل_الثاني];
                return (مَجْمُوع & 0x7fffffff) % 251;
            }
        }''')

    def test_المصفوفات_والمراجع(self):
        self.المقارنة_في_جافا('''public class اختبارات {
            static int[] فتح_إدخال(int حجم) { return new int[حجم]; }
            public static int تشغيل() {
                int[] المعامل_الأول = فتح_إدخال(8); int[] المعامل_الثاني = المعامل_الأول; int[] فارغ_عنصر = new int[0];
                if (المعامل_الأول != المعامل_الثاني || المعامل_الأول == null || فارغ_عنصر.length != 0 || المعامل_الأول[7] != 0) return 99;
                int قيمة = (المعامل_الأول[2] = 40); المعامل_الأول[2]++; ++المعامل_الأول[3]; المعامل_الأول[2] += 7;
                return قيمة + المعامل_الثاني[2] + المعامل_الثاني[3];
            }
        }''')

    def test_الحقول_الساكنة_وترتيب_الوسائط(self):
        self.المقارنة_في_جافا('''public class اختبارات {
            static int قيمة = قيمة_مساعدة.القيمة_الابتدائية();
            static int عملية_الحساب(int المعامل_الأول, int المعامل_الثاني, int المعامل_الثالث, int المعامل_الرابع, int المعامل_الخامس) {
                return المعامل_الأول + المعامل_الثاني * 2 + المعامل_الثالث * 3 + المعامل_الرابع * 4 + المعامل_الخامس * 5;
            }
            public static int تشغيل() { return عملية_الحساب(1, 2, 3, 4, قيمة) + قيمة_مساعدة.قراءة(); }
        }''', {'قيمة_مساعدة': '''public class قيمة_مساعدة {
            static int قيمة = 3;
            static int القيمة_الابتدائية() { return ++قيمة; }
            static int قراءة() { return قيمة; }
        }'''})

    def test_دورة_التهيئة(self):
        self.المقارنة_في_جافا('''public class اختبارات {
            static int قيمة = قيمة_مساعدة.قراءة() + 1;
            public static int تشغيل() { return قيمة * 10 + قيمة_مساعدة.قراءة(); }
        }''', {'قيمة_مساعدة': '''public class قيمة_مساعدة {
            static int قيمة = اختبارات.قيمة + 2;
            static int قراءة() { return قيمة; }
        }'''})

    def test_سلاسل_UTF8_المعدل(self):
        self.المقارنة_في_جافا('''public class اختبارات {
            static String نص = "한글\\u0000😀";
            public static int تشغيل() {
                if (نص != "한글\\u0000😀") return 99;
                return (نص.length() + نص.charAt(2) + نص.charAt(3) + نص.charAt(4)) % 251;
            }
        }''')

    def يختبر_تبديل_و_الإعادة(self):
        self.المقارنة_في_جافا('''public class اختبارات {
            static int مضروب(int قيمة) { return قيمة <= 1 ? 1 : قيمة * مضروب(قيمة - 1); }
            static int 연속(int قيمة) {
                switch (قيمة) { case 0: return 3; case 1: return 5; case 2: return 7; default: return 11; }
            }
            static int 드문(int قيمة) {
                switch (قيمة) { case -1000: return 17; case 5000: return 23; default: return 31; }
            }
            public static int تشغيل() { return (مضروب(5) + 연속(0) + 연속(2) + 연속(9) + 드문(-1000) + 드문(0)) % 251; }
        }''')

    def test_المتغيرات_المحلية_بالتعليمة_wide(self):
        إعلان = '\n'.join('int قيمة{} = {};'.format(فهرس, فهرس) for فهرس in range(270))
        جَمْع = '+'.join('قيمة{}'.format(فهرس) for فهرس in range(270))
        self.المقارنة_في_جافا('public class اختبارات { public static int تشغيل() {' + إعلان +
                    'قيمة269 += 300; return (' + جَمْع + ') % 251; } }')

    def test_أرقام_أخطاء_التشغيل(self):
        مدخلات_الحالات = [
            ('int صفر_مُعامل = 0; return 1 / صفر_مُعامل;', 101),
            ('int[] قيمة = null; return قيمة.length;', 102),
            ('int[] قيمة = new int[1]; return قيمة[1];', 103),
            ('int[] قيمة = new int[1]; قيمة[-1] = 3; return 0;', 103),
            ('int قيمة = -1; return new int[قيمة].length;', 104),
            ('return new int[65536].length;', 105),
            ('int[] المعامل_الأول = new int[65535]; return new int[1].length;', 105),
        ]
        for نص_أساسي_قيمة, المتوقع in مدخلات_الحالات:
            with self.subTest(نص_أساسي_قيمة=نص_أساسي_قيمة):
                self.يحول_برمجياً_مصدر('public class اختبارات { public static int تشغيل() { ' + نص_أساسي_قيمة + ' } }')
                self.assertEqual(self.نتيجة_التنفيذ(), المتوقع)

    def test_رفض_الخاصية_غير_المدعومة(self):
        مدخلات_الحالات = [
            'static long قيمة; public static int تشغيل() { return 0; }',
            'public static int تشغيل() { Object قيمة = new Object(); return 0; }',
            'public static int تشغيل() { System.out.println("hello"); return 0; }',
            'public static int تشغيل() { try { return 1; } catch (Exception خطأ) { return 2; } }',
            'public static synchronized int تشغيل() { return 0; }',
            'public static int تشغيل() { return new byte[3].length; }',
            'static native int خارجي_قيمة(); public static int تشغيل() { return خارجي_قيمة(); }',
            'int قيمة; public static int تشغيل() { return 0; }',
        ]
        for نص_أساسي_قيمة in مدخلات_الحالات:
            with self.subTest(نص_أساسي_قيمة=نص_أساسي_قيمة):
                self.يحول_برمجياً_مصدر('public class اختبارات { ' + نص_أساسي_قيمة + ' }', نَجَاح=False)

    def test_إبقاء_الناتج_السابق_عند_الفشل(self):
        مخرجات = self.دليل_قيمة / 'native'
        مخرجات.write_bytes(b'original-output')
        self.يحول_برمجياً_مصدر('public class اختبارات { public static int تشغيل() { return missing; } }', نَجَاح=False)
        self.assertEqual(مخرجات.read_bytes(), b'original-output')

    def test_تشغيل_ELF_والتشغيل_المستقل(self):
        self.يحول_برمجياً_مصدر('public class اختبارات { public static int تشغيل() { return 37; } }')
        self.assertEqual((self.دليل_قيمة / 'native').read_bytes()[:5], b'\x7fELF\x01')
        جدول_البحث = subprocess.check_output(['readelf', '-l', str(self.دليل_قيمة / 'native')])
        self.assertNotIn(b'INTERP', جدول_البحث)
        self.assertEqual(self.نتيجة_التنفيذ(), 37)

    def test_فصل_ELF_المستخدم_وواجهة_ABI(self):
        self.يحول_برمجياً_مصدر('public class اختبارات { public static int تشغيل() { return فضاء_المستخدم.إذن_التنفيذ(); } }',
                    {'فضاء_المستخدم': 'public class فضاء_المستخدم { public static native int إذن_التنفيذ(); }'}, الهدف='user')
        بيانات = (self.دليل_قيمة / 'native').read_bytes()
        self.assertEqual(بيانات[:5], b'\x7fELF\x01')
        import struct
        self.assertGreaterEqual(struct.unpack_from('<I', بيانات, 24)[0], 0x04000000)
        self.assertNotIn(b'INTERP', subprocess.check_output(['readelf', '-l', str(self.دليل_قيمة / 'native')]))
        # فضاء_المستخدم ELF는 Linux syscall ABI가 아니므로 호스트에서 실행하지 않는다.
        self.يحول_برمجياً_مصدر('public class اختبارات { public static int تشغيل() { return جهاز_قيمة.يقرأ_أجهزة_منفذ(1); } }',
                    {'جهاز_قيمة': 'public class جهاز_قيمة { public static native int يقرأ_أجهزة_منفذ(int قيمة); }'}, نَجَاح=False, الهدف='user')

    def يختبر_تصدير_التحقق_من_صحة(self):
        مصدر = 'public class اختبارات { public static int تشغيل() { return 0; } static int استدعاء(int قيمة) { return قيمة; } }'
        self.يحول_برمجياً_مصدر(مصدر, الهدف='kernel', القيمة_المصدرة='kernel_dispatch=اختبارات.استدعاء')
        self.assertIn(b'kernel_dispatch', subprocess.check_output(['nm', str(self.دليل_قيمة / 'native')]))
        self.يحول_برمجياً_مصدر(مصدر, نَجَاح=False, القيمة_المصدرة='bad;name=اختبارات.استدعاء')
        self.يحول_برمجياً_مصدر(مصدر, نَجَاح=False, القيمة_المصدرة='missing=اختبارات.없음')



يختبر_أصلي.test_يختبر_تبديل_و_الإعادة = يختبر_أصلي.يختبر_تبديل_و_الإعادة
يختبر_أصلي.test_يختبر_تصدير_التحقق_من_صحة = يختبر_أصلي.يختبر_تصدير_التحقق_من_صحة

if __name__ == '__main__':
    unittest.main()
