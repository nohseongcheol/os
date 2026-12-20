"""fiili_veri ELF yürütmek_komut + OpenJDK sonuç 대조. geçiciDeğer sınamalar 자료만 생성한다."""
from pathlib import Path
import subprocess
import sys
import tempfile
import unittest

derleyici = Path(__file__).resolve().parents[1] / 'derleyici.py'


class test_yerel(unittest.TestCase):
    def setUp(self):
        self.geçiciDeğer = tempfile.TemporaryDirectory(prefix='jkoros-compiler-test-')
        self.addCleanup(self.geçiciDeğer.cleanup)
        self.dizin_değer = Path(self.geçiciDeğer.name)

    def derlemek_kaynak(self, kaynakKod, Ekleme_girdi=None, başarı=True, hedef='linux', dışaAktarılanDeğer=None):
        yol_Liste = []
        for İsim, içerik_değer in dict({'sınamalar': kaynakKod}, **(Ekleme_girdi or {})).items():
            yol = self.dizin_değer / (İsim + '.java')
            yol.write_text(içerik_değer, encoding='utf-8')
            yol_Liste.append(str(yol))
        komut = [sys.executable, str(derleyici), '--target', hedef, '--entry', 'sınamalar.çalıştır', '-o', str(self.dizin_değer / 'native')]
        if dışaAktarılanDeğer is not None: komut += ['--export', dışaAktarılanDeğer]
        sonuç = subprocess.run(komut + yol_Liste,
                            stdout=subprocess.PIPE, stderr=subprocess.PIPE, timeout=30)
        if başarı:
            self.assertEqual(sonuç.returncode, 0, sonuç.stderr.decode('utf-8'))
        else:
            self.assertNotEqual(sonuç.returncode, 0)
            self.assertIn('derlemek_kaynak hata'.encode(), sonuç.stderr)
        return sonuç

    def yürütme_KR(self):
        return subprocess.run([str(self.dizin_değer / 'native')], timeout=5).returncode

    def javaKarşılaştır(self, kaynakKod, Ekleme_girdi=None):
        self.derlemek_kaynak(kaynakKod, Ekleme_girdi)
        (self.dizin_değer / 'konak.java').write_text(
            'public class konak { public static void main(String[] bağımsız_değişkenler) { System.exit(sınamalar.çalıştır()); } }', encoding='utf-8')
        subprocess.run(['javac', '-encoding', 'UTF-8', '-d', str(self.dizin_değer)] +
                       [str(yol) for yol in self.dizin_değer.glob('*.java')], check=True, timeout=30)
        beklenti = subprocess.run(['java', '-cp', str(self.dizin_değer), 'konak'], timeout=5).returncode
        fiili_veri = self.yürütme_KR()
        self.assertGreaterEqual(fiili_veri, 0, '신호로 çıkışYapıldıMı (샌드박스의 32비트 syscall sınırDeğeri 여부 doğrulamak)')
        self.assertEqual(fiili_veri, beklenti)

    def test_tamsayı_işlemleri_ve_bit_kaydırma(self):
        self.javaKarşılaştır('''public class sınamalar {
            static int 섞기(int birinciİşlenen, int SANİYE_işlenen) {
                return ((birinciİşlenen + SANİYE_işlenen) ^ (birinciİşlenen - SANİYE_işlenen) ^ (birinciİşlenen * SANİYE_işlenen) ^ (birinciİşlenen & SANİYE_işlenen) ^ (birinciİşlenen | SANİYE_işlenen))
                    + (birinciİşlenen << SANİYE_işlenen) + (birinciİşlenen >> SANİYE_işlenen) + (birinciİşlenen >>> SANİYE_işlenen);
            }
            public static int çalıştır() {
                int SUM_değer = 7;
                int değer = 12345;
                for (int Dizin = -65; Dizin <= 65; Dizin++) {
                    değer = değer * 1664525 + 1013904223;
                    SUM_değer = SUM_değer * 31 + 섞기(değer, Dizin);
                    SUM_değer += (byte)değer + (short)değer + (char)değer;
                }
                return (SUM_değer & 0x7fffffff) % 251;
            }
        }''')

    def test_bölmede_uç_değerler(self):
        self.javaKarşılaştır('''public class sınamalar {
            static int[] değer = {0, 1, -1, 7, -7, 2147483647, -2147483648};
            public static int çalıştır() {
                int SUM_değer = 13;
                for (int birinciİşlenen = 0; birinciİşlenen < değer.length; birinciİşlenen++)
                    for (int SANİYE_işlenen = 1; SANİYE_işlenen < değer.length; SANİYE_işlenen++)
                        SUM_değer = SUM_değer * 31 + değer[birinciİşlenen] / değer[SANİYE_işlenen] + değer[birinciİşlenen] % değer[SANİYE_işlenen];
                return (SUM_değer & 0x7fffffff) % 251;
            }
        }''')

    def test_diziler_ve_başvurular(self):
        self.javaKarşılaştır('''public class sınamalar {
            static int[] açmak_girdi(int Boyut) { return new int[Boyut]; }
            public static int çalıştır() {
                int[] birinciİşlenen = açmak_girdi(8); int[] SANİYE_işlenen = birinciİşlenen; int[] boş_nesne = new int[0];
                if (birinciİşlenen != SANİYE_işlenen || birinciİşlenen == null || boş_nesne.length != 0 || birinciİşlenen[7] != 0) return 99;
                int değer = (birinciİşlenen[2] = 40); birinciİşlenen[2]++; ++birinciİşlenen[3]; birinciİşlenen[2] += 7;
                return değer + SANİYE_işlenen[2] + SANİYE_işlenen[3];
            }
        }''')

    def test_sınıf_alanları_ve_argüman_sırası(self):
        self.javaKarşılaştır('''public class sınamalar {
            static int değer = yardımcıDeğer.başlangıçDeğeri();
            static int hesap(int birinciİşlenen, int SANİYE_işlenen, int üçüncüİşlenen, int dördüncüİşlenen, int beşinciİşlenen) {
                return birinciİşlenen + SANİYE_işlenen * 2 + üçüncüİşlenen * 3 + dördüncüİşlenen * 4 + beşinciİşlenen * 5;
            }
            public static int çalıştır() { return hesap(1, 2, 3, 4, değer) + yardımcıDeğer.Okuma(); }
        }''', {'yardımcıDeğer': '''public class yardımcıDeğer {
            static int değer = 3;
            static int başlangıçDeğeri() { return ++değer; }
            static int Okuma() { return değer; }
        }'''})

    def test_başlatma_Döngü(self):
        self.javaKarşılaştır('''public class sınamalar {
            static int değer = yardımcıDeğer.Okuma() + 1;
            public static int çalıştır() { return değer * 10 + yardımcıDeğer.Okuma(); }
        }''', {'yardımcıDeğer': '''public class yardımcıDeğer {
            static int değer = sınamalar.değer + 2;
            static int Okuma() { return değer; }
        }'''})

    def test_değiştirilmiş_utf8_dizgeleri(self):
        self.javaKarşılaştır('''public class sınamalar {
            static String metin = "한글\\u0000😀";
            public static int çalıştır() {
                if (metin != "한글\\u0000😀") return 99;
                return (metin.length() + metin.charAt(2) + metin.charAt(3) + metin.charAt(4)) % 251;
            }
        }''')

    def test_geçiş_VE_özyineleme(self):
        self.javaKarşılaştır('''public class sınamalar {
            static int çarpınım(int değer) { return değer <= 1 ? 1 : değer * çarpınım(değer - 1); }
            static int 연속(int değer) {
                switch (değer) { case 0: return 3; case 1: return 5; case 2: return 7; default: return 11; }
            }
            static int 드문(int değer) {
                switch (değer) { case -1000: return 17; case 5000: return 23; default: return 31; }
            }
            public static int çalıştır() { return (çarpınım(5) + 연속(0) + 연속(2) + 연속(9) + 드문(-1000) + 드문(0)) % 251; }
        }''')

    def test_wide_ile_yerel_değişkenler(self):
        bildirim = '\n'.join('int değer{} = {};'.format(Dizin, Dizin) for Dizin in range(270))
        toplamaSonucu = '+'.join('değer{}'.format(Dizin) for Dizin in range(270))
        self.javaKarşılaştır('public class sınamalar { public static int çalıştır() {' + bildirim +
                    'değer269 += 300; return (' + toplamaSonucu + ') % 251; } }')

    def test_çalışma_zamanı_hata_numaraları(self):
        durumGirdileri = [
            ('int sıfır_işlenen = 0; return 1 / sıfır_işlenen;', 101),
            ('int[] değer = null; return değer.length;', 102),
            ('int[] değer = new int[1]; return değer[1];', 103),
            ('int[] değer = new int[1]; değer[-1] = 3; return 0;', 103),
            ('int değer = -1; return new int[değer].length;', 104),
            ('return new int[65536].length;', 105),
            ('int[] birinciİşlenen = new int[65535]; return new int[1].length;', 105),
        ]
        for gövde_değer, beklenti in durumGirdileri:
            with self.subTest(gövde_değer=gövde_değer):
                self.derlemek_kaynak('public class sınamalar { public static int çalıştır() { ' + gövde_değer + ' } }')
                self.assertEqual(self.yürütme_KR(), beklenti)

    def test_desteklenmeyen_özelliği_reddet(self):
        durumGirdileri = [
            'static long değer; public static int çalıştır() { return 0; }',
            'public static int çalıştır() { Object değer = new Object(); return 0; }',
            'public static int çalıştır() { System.out.println("hello"); return 0; }',
            'public static int çalıştır() { try { return 1; } catch (Exception hata) { return 2; } }',
            'public static synchronized int çalıştır() { return 0; }',
            'public static int çalıştır() { return new byte[3].length; }',
            'static native int dış_değer(); public static int çalıştır() { return dış_değer(); }',
            'int değer; public static int çalıştır() { return 0; }',
        ]
        for gövde_değer in durumGirdileri:
            with self.subTest(gövde_değer=gövde_değer):
                self.derlemek_kaynak('public class sınamalar { ' + gövde_değer + ' }', başarı=False)

    def test_başarısızlıkta_mevcut_çıktıyı_koru(self):
        metinÇıktısı = self.dizin_değer / 'native'
        metinÇıktısı.write_bytes(b'original-output')
        self.derlemek_kaynak('public class sınamalar { public static int çalıştır() { return missing; } }', başarı=False)
        self.assertEqual(metinÇıktısı.read_bytes(), b'original-output')

    def test_elf_ve_bağımsız_çalıştırma(self):
        self.derlemek_kaynak('public class sınamalar { public static int çalıştır() { return 37; } }')
        self.assertEqual((self.dizin_değer / 'native').read_bytes()[:5], b'\x7fELF\x01')
        arama_tablosu = subprocess.check_output(['readelf', '-l', str(self.dizin_değer / 'native')])
        self.assertNotIn(b'INTERP', arama_tablosu)
        self.assertEqual(self.yürütme_KR(), 37)

    def test_kullanıcı_elf_ve_abi_ayrımı(self):
        self.derlemek_kaynak('public class sınamalar { public static int çalıştır() { return kullanıcı_alanı.yürütme_izin(); } }',
                    {'kullanıcı_alanı': 'public class kullanıcı_alanı { public static native int yürütme_izin(); }'}, hedef='user')
        veri = (self.dizin_değer / 'native').read_bytes()
        self.assertEqual(veri[:5], b'\x7fELF\x01')
        import struct
        self.assertGreaterEqual(struct.unpack_from('<I', veri, 24)[0], 0x04000000)
        self.assertNotIn(b'INTERP', subprocess.check_output(['readelf', '-l', str(self.dizin_değer / 'native')]))
        # kullanıcı_alanı ELF는 Linux syscall ABI가 아니므로 호스트에서 실행하지 않는다.
        self.derlemek_kaynak('public class sınamalar { public static int çalıştır() { return cihaz_değer.포트읽기(1); } }',
                    {'cihaz_değer': 'public class cihaz_değer { public static native int 포트읽기(int değer); }'}, başarı=False, hedef='user')

    def test_dışarı_aktarmak_doğrulama(self):
        kaynakKod = 'public class sınamalar { public static int çalıştır() { return 0; } static int çağrıYap(int değer) { return değer; } }'
        self.derlemek_kaynak(kaynakKod, hedef='kernel', dışaAktarılanDeğer='kernel_dispatch=sınamalar.çağrıYap')
        self.assertIn(b'kernel_dispatch', subprocess.check_output(['nm', str(self.dizin_değer / 'native')]))
        self.derlemek_kaynak(kaynakKod, başarı=False, dışaAktarılanDeğer='bad;name=sınamalar.çağrıYap')
        self.derlemek_kaynak(kaynakKod, başarı=False, dışaAktarılanDeğer='missing=sınamalar.없음')


if __name__ == '__main__':
    unittest.main()
