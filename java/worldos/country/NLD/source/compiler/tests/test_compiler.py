"""werkelijk_gegevens ELF Uitvoeren_opdracht + OpenJDK resultaat 대조. tijdelijkeWaarde tests 자료만 생성한다."""
from pathlib import Path
import subprocess
import sys
import tempfile
import unittest

compiler = Path(__file__).resolve().parents[1] / 'compiler.py'


class test_systeemeigen(unittest.TestCase):
    def setUp(self):
        self.tijdelijkeWaarde = tempfile.TemporaryDirectory(prefix='jkoros-compiler-test-')
        self.addCleanup(self.tijdelijkeWaarde.cleanup)
        self.map_WAARDE = Path(self.tijdelijkeWaarde.name)

    def compileren_bron(self, broncode, toevoegen_invoer=None, succes=True, doel='linux', geëxporteerdeWaarde=None):
        pad_Lijst = []
        for Naam, Inhoud_WAARDE in dict({'tests': broncode}, **(toevoegen_invoer or {})).items():
            pad = self.map_WAARDE / (Naam + '.java')
            pad.write_text(Inhoud_WAARDE, encoding='utf-8')
            pad_Lijst.append(str(pad))
        opdracht = [sys.executable, str(compiler), '--target', doel, '--entry', 'tests.starten', '-o', str(self.map_WAARDE / 'native')]
        if geëxporteerdeWaarde is not None: opdracht += ['--export', geëxporteerdeWaarde]
        resultaat = subprocess.run(opdracht + pad_Lijst,
                            stdout=subprocess.PIPE, stderr=subprocess.PIPE, timeout=30)
        if succes:
            self.assertEqual(resultaat.returncode, 0, resultaat.stderr.decode('utf-8'))
        else:
            self.assertNotEqual(resultaat.returncode, 0)
            self.assertIn('compileren_bron fout'.encode(), resultaat.stderr)
        return resultaat

    def uitvoerbewerking_HR(self):
        return subprocess.run([str(self.map_WAARDE / 'native')], timeout=5).returncode

    def JavaVergelijking(self, broncode, toevoegen_invoer=None):
        self.compileren_bron(broncode, toevoegen_invoer)
        (self.map_WAARDE / 'host.java').write_text(
            'public class host { public static void main(String[] argumenten) { System.exit(tests.starten()); } }', encoding='utf-8')
        subprocess.run(['javac', '-encoding', 'UTF-8', '-d', str(self.map_WAARDE)] +
                       [str(pad) for pad in self.map_WAARDE.glob('*.java')], check=True, timeout=30)
        verwachting = subprocess.run(['java', '-cp', str(self.map_WAARDE), 'host'], timeout=5).returncode
        werkelijk_gegevens = self.uitvoerbewerking_HR()
        self.assertGreaterEqual(werkelijk_gegevens, 0, '신호로 isAfgesloten (샌드박스의 32비트 syscall limietwaarde 여부 bevestigen)')
        self.assertEqual(werkelijk_gegevens, verwachting)

    def test_gehele_bewerkingen_en_bitverschuivingen(self):
        self.JavaVergelijking('''public class tests {
            static int 섞기(int eersteOperand, int SECONDE_operand) {
                return ((eersteOperand + SECONDE_operand) ^ (eersteOperand - SECONDE_operand) ^ (eersteOperand * SECONDE_operand) ^ (eersteOperand & SECONDE_operand) ^ (eersteOperand | SECONDE_operand))
                    + (eersteOperand << SECONDE_operand) + (eersteOperand >> SECONDE_operand) + (eersteOperand >>> SECONDE_operand);
            }
            public static int starten() {
                int SOM_WAARDE = 7;
                int WAARDE = 12345;
                for (int INDEX = -65; INDEX <= 65; INDEX++) {
                    WAARDE = WAARDE * 1664525 + 1013904223;
                    SOM_WAARDE = SOM_WAARDE * 31 + 섞기(WAARDE, INDEX);
                    SOM_WAARDE += (byte)WAARDE + (short)WAARDE + (char)WAARDE;
                }
                return (SOM_WAARDE & 0x7fffffff) % 251;
            }
        }''')

    def test_deling_op_bereikgrenzen(self):
        self.JavaVergelijking('''public class tests {
            static int[] WAARDE = {0, 1, -1, 7, -7, 2147483647, -2147483648};
            public static int starten() {
                int SOM_WAARDE = 13;
                for (int eersteOperand = 0; eersteOperand < WAARDE.length; eersteOperand++)
                    for (int SECONDE_operand = 1; SECONDE_operand < WAARDE.length; SECONDE_operand++)
                        SOM_WAARDE = SOM_WAARDE * 31 + WAARDE[eersteOperand] / WAARDE[SECONDE_operand] + WAARDE[eersteOperand] % WAARDE[SECONDE_operand];
                return (SOM_WAARDE & 0x7fffffff) % 251;
            }
        }''')

    def test_arrays_en_verwijzingen(self):
        self.JavaVergelijking('''public class tests {
            static int[] maken_invoer(int Grootte) { return new int[Grootte]; }
            public static int starten() {
                int[] eersteOperand = maken_invoer(8); int[] SECONDE_operand = eersteOperand; int[] leeg_object = new int[0];
                if (eersteOperand != SECONDE_operand || eersteOperand == null || leeg_object.length != 0 || eersteOperand[7] != 0) return 99;
                int WAARDE = (eersteOperand[2] = 40); eersteOperand[2]++; ++eersteOperand[3]; eersteOperand[2] += 7;
                return WAARDE + SECONDE_operand[2] + SECONDE_operand[3];
            }
        }''')

    def test_statische_velden_en_argumentvolgorde(self):
        self.JavaVergelijking('''public class tests {
            static int WAARDE = hulpwaarde.beginwaarde();
            static int berekening(int eersteOperand, int SECONDE_operand, int derdeOperand, int vierdeOperand, int vijfdeOperand) {
                return eersteOperand + SECONDE_operand * 2 + derdeOperand * 3 + vierdeOperand * 4 + vijfdeOperand * 5;
            }
            public static int starten() { return berekening(1, 2, 3, 4, WAARDE) + hulpwaarde.Lezen(); }
        }''', {'hulpwaarde': '''public class hulpwaarde {
            static int WAARDE = 3;
            static int beginwaarde() { return ++WAARDE; }
            static int Lezen() { return WAARDE; }
        }'''})

    def test_initialisatie_cyclus(self):
        self.JavaVergelijking('''public class tests {
            static int WAARDE = hulpwaarde.Lezen() + 1;
            public static int starten() { return WAARDE * 10 + hulpwaarde.Lezen(); }
        }''', {'hulpwaarde': '''public class hulpwaarde {
            static int WAARDE = tests.WAARDE + 2;
            static int Lezen() { return WAARDE; }
        }'''})

    def test_tekenreeksen_in_gewijzigd_utf8(self):
        self.JavaVergelijking('''public class tests {
            static String tekst = "한글\\u0000😀";
            public static int starten() {
                if (tekst != "한글\\u0000😀") return 99;
                return (tekst.length() + tekst.charAt(2) + tekst.charAt(3) + tekst.charAt(4)) % 251;
            }
        }''')

    def test_switch_EN_recursie(self):
        self.JavaVergelijking('''public class tests {
            static int faculteit(int WAARDE) { return WAARDE <= 1 ? 1 : WAARDE * faculteit(WAARDE - 1); }
            static int 연속(int WAARDE) {
                switch (WAARDE) { case 0: return 3; case 1: return 5; case 2: return 7; default: return 11; }
            }
            static int 드문(int WAARDE) {
                switch (WAARDE) { case -1000: return 17; case 5000: return 23; default: return 31; }
            }
            public static int starten() { return (faculteit(5) + 연속(0) + 연속(2) + 연속(9) + 드문(-1000) + 드문(0)) % 251; }
        }''')

    def test_lokale_variabelen_met_wide(self):
        aangifte = '\n'.join('int WAARDE{} = {};'.format(INDEX, INDEX) for INDEX in range(270))
        optellen = '+'.join('WAARDE{}'.format(INDEX) for INDEX in range(270))
        self.JavaVergelijking('public class tests { public static int starten() {' + aangifte +
                    'WAARDE269 += 300; return (' + optellen + ') % 251; } }')

    def test_foutnummers_bij_uitvoering(self):
        gevallenlijst = [
            ('int nul_operand = 0; return 1 / nul_operand;', 101),
            ('int[] WAARDE = null; return WAARDE.length;', 102),
            ('int[] WAARDE = new int[1]; return WAARDE[1];', 103),
            ('int[] WAARDE = new int[1]; WAARDE[-1] = 3; return 0;', 103),
            ('int WAARDE = -1; return new int[WAARDE].length;', 104),
            ('return new int[65536].length;', 105),
            ('int[] eersteOperand = new int[65535]; return new int[1].length;', 105),
        ]
        for hoofdtekst_WAARDE, verwachting in gevallenlijst:
            with self.subTest(hoofdtekst_WAARDE=hoofdtekst_WAARDE):
                self.compileren_bron('public class tests { public static int starten() { ' + hoofdtekst_WAARDE + ' } }')
                self.assertEqual(self.uitvoerbewerking_HR(), verwachting)

    def test_weigert_niet_ondersteunde_functie(self):
        gevallenlijst = [
            'static long WAARDE; public static int starten() { return 0; }',
            'public static int starten() { Object WAARDE = new Object(); return 0; }',
            'public static int starten() { System.out.println("hello"); return 0; }',
            'public static int starten() { try { return 1; } catch (Exception fout) { return 2; } }',
            'public static synchronized int starten() { return 0; }',
            'public static int starten() { return new byte[3].length; }',
            'static native int extern_WAARDE(); public static int starten() { return extern_WAARDE(); }',
            'int WAARDE; public static int starten() { return 0; }',
        ]
        for hoofdtekst_WAARDE in gevallenlijst:
            with self.subTest(hoofdtekst_WAARDE=hoofdtekst_WAARDE):
                self.compileren_bron('public class tests { ' + hoofdtekst_WAARDE + ' }', succes=False)

    def test_behoudt_bestaande_uitvoer_bij_fout(self):
        tekstuitvoer = self.map_WAARDE / 'native'
        tekstuitvoer.write_bytes(b'original-output')
        self.compileren_bron('public class tests { public static int starten() { return missing; } }', succes=False)
        self.assertEqual(tekstuitvoer.read_bytes(), b'original-output')

    def test_elf_en_zelfstandige_uitvoering(self):
        self.compileren_bron('public class tests { public static int starten() { return 37; } }')
        self.assertEqual((self.map_WAARDE / 'native').read_bytes()[:5], b'\x7fELF\x01')
        opzoektabel = subprocess.check_output(['readelf', '-l', str(self.map_WAARDE / 'native')])
        self.assertNotIn(b'INTERP', opzoektabel)
        self.assertEqual(self.uitvoerbewerking_HR(), 37)

    def test_scheidt_gebruikerself_en_abi(self):
        self.compileren_bron('public class tests { public static int starten() { return gebruikersruimte.uitvoerbewerking_machtiging(); } }',
                    {'gebruikersruimte': 'public class gebruikersruimte { public static native int uitvoerbewerking_machtiging(); }'}, doel='user')
        gegevens = (self.map_WAARDE / 'native').read_bytes()
        self.assertEqual(gegevens[:5], b'\x7fELF\x01')
        import struct
        self.assertGreaterEqual(struct.unpack_from('<I', gegevens, 24)[0], 0x04000000)
        self.assertNotIn(b'INTERP', subprocess.check_output(['readelf', '-l', str(self.map_WAARDE / 'native')]))
        # gebruikersruimte ELF는 Linux syscall ABI가 아니므로 호스트에서 실행하지 않는다.
        self.compileren_bron('public class tests { public static int starten() { return mobiel_WAARDE.포트읽기(1); } }',
                    {'mobiel_WAARDE': 'public class mobiel_WAARDE { public static native int 포트읽기(int WAARDE); }'}, succes=False, doel='user')

    def test_exporteren_validatie(self):
        broncode = 'public class tests { public static int starten() { return 0; } static int roepAan(int WAARDE) { return WAARDE; } }'
        self.compileren_bron(broncode, doel='kernel', geëxporteerdeWaarde='kernel_dispatch=tests.roepAan')
        self.assertIn(b'kernel_dispatch', subprocess.check_output(['nm', str(self.map_WAARDE / 'native')]))
        self.compileren_bron(broncode, succes=False, geëxporteerdeWaarde='bad;name=tests.roepAan')
        self.compileren_bron(broncode, succes=False, geëxporteerdeWaarde='missing=tests.없음')


if __name__ == '__main__':
    unittest.main()
