"""real_dados ELF Executar_comando + OpenJDK resultado 대조. valorTemporário testes 자료만 생성한다."""
from pathlib import Path
import subprocess
import sys
import tempfile
import unittest

compilador = Path(__file__).resolve().parents[1] / 'compilador.py'


class teste_nativo(unittest.TestCase):
    def setUp(self):
        self.valorTemporário = tempfile.TemporaryDirectory(prefix='jkoros-compiler-test-')
        self.addCleanup(self.valorTemporário.cleanup)
        self.Diretório_VALOR = Path(self.valorTemporário.name)

    def compilar_fonte(self, códigoFonte, Acrescentar_entrada=None, valorDeSucesso=True, meta='linux', valorExportado=None):
        caminho_Lista = []
        for Nome, Conteúdo_VALOR in dict({'testes': códigoFonte}, **(Acrescentar_entrada or {})).items():
            caminho = self.Diretório_VALOR / (Nome + '.java')
            caminho.write_text(Conteúdo_VALOR, encoding='utf-8')
            caminho_Lista.append(str(caminho))
        comando = [sys.executable, str(compilador), '--target', meta, '--entry', 'testes.iniciar', '-o', str(self.Diretório_VALOR / 'native')]
        if valorExportado is not None: comando += ['--export', valorExportado]
        resultado = subprocess.run(comando + caminho_Lista,
                            stdout=subprocess.PIPE, stderr=subprocess.PIPE, timeout=30)
        if valorDeSucesso:
            self.assertEqual(resultado.returncode, 0, resultado.stderr.decode('utf-8'))
        else:
            self.assertNotEqual(resultado.returncode, 0)
            self.assertIn('compilar_fonte erro'.encode(), resultado.stderr)
        return resultado

    def execução_RC(self):
        return subprocess.run([str(self.Diretório_VALOR / 'native')], timeout=5).returncode

    def comparaçãoJava(self, códigoFonte, Acrescentar_entrada=None):
        self.compilar_fonte(códigoFonte, Acrescentar_entrada)
        (self.Diretório_VALOR / 'host.java').write_text(
            'public class host { public static void main(String[] argumentos) { System.exit(testes.iniciar()); } }', encoding='utf-8')
        subprocess.run(['javac', '-encoding', 'UTF-8', '-d', str(self.Diretório_VALOR)] +
                       [str(caminho) for caminho in self.Diretório_VALOR.glob('*.java')], check=True, timeout=30)
        expectativa = subprocess.run(['java', '-cp', str(self.Diretório_VALOR), 'host'], timeout=5).returncode
        real_dados = self.execução_RC()
        self.assertGreaterEqual(real_dados, 0, '신호로 jáTerminou (샌드박스의 32비트 syscall valorLimite 여부 verificar)')
        self.assertEqual(real_dados, expectativa)

    def test_aritmética_inteira_e_deslocamentos(self):
        self.comparaçãoJava('''public class testes {
            static int 섞기(int primeiroOperando, int SEGUNDO_operando) {
                return ((primeiroOperando + SEGUNDO_operando) ^ (primeiroOperando - SEGUNDO_operando) ^ (primeiroOperando * SEGUNDO_operando) ^ (primeiroOperando & SEGUNDO_operando) ^ (primeiroOperando | SEGUNDO_operando))
                    + (primeiroOperando << SEGUNDO_operando) + (primeiroOperando >> SEGUNDO_operando) + (primeiroOperando >>> SEGUNDO_operando);
            }
            public static int iniciar() {
                int SUM_VALOR = 7;
                int VALOR = 12345;
                for (int ÍNDICE = -65; ÍNDICE <= 65; ÍNDICE++) {
                    VALOR = VALOR * 1664525 + 1013904223;
                    SUM_VALOR = SUM_VALOR * 31 + 섞기(VALOR, ÍNDICE);
                    SUM_VALOR += (byte)VALOR + (short)VALOR + (char)VALOR;
                }
                return (SUM_VALOR & 0x7fffffff) % 251;
            }
        }''')

    def test_extremidades_da_divisão(self):
        self.comparaçãoJava('''public class testes {
            static int[] VALOR = {0, 1, -1, 7, -7, 2147483647, -2147483648};
            public static int iniciar() {
                int SUM_VALOR = 13;
                for (int primeiroOperando = 0; primeiroOperando < VALOR.length; primeiroOperando++)
                    for (int SEGUNDO_operando = 1; SEGUNDO_operando < VALOR.length; SEGUNDO_operando++)
                        SUM_VALOR = SUM_VALOR * 31 + VALOR[primeiroOperando] / VALOR[SEGUNDO_operando] + VALOR[primeiroOperando] % VALOR[SEGUNDO_operando];
                return (SUM_VALOR & 0x7fffffff) % 251;
            }
        }''')

    def test_vetores_e_referências(self):
        self.comparaçãoJava('''public class testes {
            static int[] Criar_entrada(int Tamanho) { return new int[Tamanho]; }
            public static int iniciar() {
                int[] primeiroOperando = Criar_entrada(8); int[] SEGUNDO_operando = primeiroOperando; int[] vazio_objeto = new int[0];
                if (primeiroOperando != SEGUNDO_operando || primeiroOperando == null || vazio_objeto.length != 0 || primeiroOperando[7] != 0) return 99;
                int VALOR = (primeiroOperando[2] = 40); primeiroOperando[2]++; ++primeiroOperando[3]; primeiroOperando[2] += 7;
                return VALOR + SEGUNDO_operando[2] + SEGUNDO_operando[3];
            }
        }''')

    def test_campos_estáticos_e_ordem_dos_argumentos(self):
        self.comparaçãoJava('''public class testes {
            static int VALOR = valorAuxiliar.valorInicial();
            static int Cálculo(int primeiroOperando, int SEGUNDO_operando, int terceiroOperando, int quartoOperando, int quintoOperando) {
                return primeiroOperando + SEGUNDO_operando * 2 + terceiroOperando * 3 + quartoOperando * 4 + quintoOperando * 5;
            }
            public static int iniciar() { return Cálculo(1, 2, 3, 4, VALOR) + valorAuxiliar.Leitura(); }
        }''', {'valorAuxiliar': '''public class valorAuxiliar {
            static int VALOR = 3;
            static int valorInicial() { return ++VALOR; }
            static int Leitura() { return VALOR; }
        }'''})

    def teste_inicialização_Ciclo(self):
        self.comparaçãoJava('''public class testes {
            static int VALOR = valorAuxiliar.Leitura() + 1;
            public static int iniciar() { return VALOR * 10 + valorAuxiliar.Leitura(); }
        }''', {'valorAuxiliar': '''public class valorAuxiliar {
            static int VALOR = testes.VALOR + 2;
            static int Leitura() { return VALOR; }
        }'''})

    def test_cadeias_em_UTF8_modificado(self):
        self.comparaçãoJava('''public class testes {
            static String texto = "한글\\u0000😀";
            public static int iniciar() {
                if (texto != "한글\\u0000😀") return 99;
                return (texto.length() + texto.charAt(2) + texto.charAt(3) + texto.charAt(4)) % 251;
            }
        }''')

    def teste_mudar_E_recursão(self):
        self.comparaçãoJava('''public class testes {
            static int fatorial(int VALOR) { return VALOR <= 1 ? 1 : VALOR * fatorial(VALOR - 1); }
            static int 연속(int VALOR) {
                switch (VALOR) { case 0: return 3; case 1: return 5; case 2: return 7; default: return 11; }
            }
            static int 드문(int VALOR) {
                switch (VALOR) { case -1000: return 17; case 5000: return 23; default: return 31; }
            }
            public static int iniciar() { return (fatorial(5) + 연속(0) + 연속(2) + 연속(9) + 드문(-1000) + 드문(0)) % 251; }
        }''')

    def test_variáveis_locais_com_wide(self):
        declaração = '\n'.join('int VALOR{} = {};'.format(ÍNDICE, ÍNDICE) for ÍNDICE in range(270))
        resultadoDaAdição = '+'.join('VALOR{}'.format(ÍNDICE) for ÍNDICE in range(270))
        self.comparaçãoJava('public class testes { public static int iniciar() {' + declaração +
                    'VALOR269 += 300; return (' + resultadoDaAdição + ') % 251; } }')

    def test_números_de_erro_em_execução(self):
        entradasDosCasos = [
            ('int zero_operando = 0; return 1 / zero_operando;', 101),
            ('int[] VALOR = null; return VALOR.length;', 102),
            ('int[] VALOR = new int[1]; return VALOR[1];', 103),
            ('int[] VALOR = new int[1]; VALOR[-1] = 3; return 0;', 103),
            ('int VALOR = -1; return new int[VALOR].length;', 104),
            ('return new int[65536].length;', 105),
            ('int[] primeiroOperando = new int[65535]; return new int[1].length;', 105),
        ]
        for corpo_VALOR, expectativa in entradasDosCasos:
            with self.subTest(corpo_VALOR=corpo_VALOR):
                self.compilar_fonte('public class testes { public static int iniciar() { ' + corpo_VALOR + ' } }')
                self.assertEqual(self.execução_RC(), expectativa)

    def test_rejeita_funcionalidade_sem_suporte(self):
        entradasDosCasos = [
            'static long VALOR; public static int iniciar() { return 0; }',
            'public static int iniciar() { Object VALOR = new Object(); return 0; }',
            'public static int iniciar() { System.out.println("hello"); return 0; }',
            'public static int iniciar() { try { return 1; } catch (Exception erro) { return 2; } }',
            'public static synchronized int iniciar() { return 0; }',
            'public static int iniciar() { return new byte[3].length; }',
            'static native int externo_VALOR(); public static int iniciar() { return externo_VALOR(); }',
            'int VALOR; public static int iniciar() { return 0; }',
        ]
        for corpo_VALOR in entradasDosCasos:
            with self.subTest(corpo_VALOR=corpo_VALOR):
                self.compilar_fonte('public class testes { ' + corpo_VALOR + ' }', valorDeSucesso=False)

    def test_preserva_saída_anterior_em_caso_de_falha(self):
        saídaTexto = self.Diretório_VALOR / 'native'
        saídaTexto.write_bytes(b'original-output')
        self.compilar_fonte('public class testes { public static int iniciar() { return missing; } }', valorDeSucesso=False)
        self.assertEqual(saídaTexto.read_bytes(), b'original-output')

    def test_execução_ELF_e_autônoma(self):
        self.compilar_fonte('public class testes { public static int iniciar() { return 37; } }')
        self.assertEqual((self.Diretório_VALOR / 'native').read_bytes()[:5], b'\x7fELF\x01')
        tabela_de_pesquisa = subprocess.check_output(['readelf', '-l', str(self.Diretório_VALOR / 'native')])
        self.assertNotIn(b'INTERP', tabela_de_pesquisa)
        self.assertEqual(self.execução_RC(), 37)

    def test_separa_ELF_do_usuário_e_ABI(self):
        self.compilar_fonte('public class testes { public static int iniciar() { return espaço_do_utilizador.execução_Permissão(); } }',
                    {'espaço_do_utilizador': 'public class espaço_do_utilizador { public static native int execução_Permissão(); }'}, meta='user')
        dados = (self.Diretório_VALOR / 'native').read_bytes()
        self.assertEqual(dados[:5], b'\x7fELF\x01')
        import struct
        self.assertGreaterEqual(struct.unpack_from('<I', dados, 24)[0], 0x04000000)
        self.assertNotIn(b'INTERP', subprocess.check_output(['readelf', '-l', str(self.Diretório_VALOR / 'native')]))
        # espaço_do_utilizador ELF는 Linux syscall ABI가 아니므로 호스트에서 실행하지 않는다.
        self.compilar_fonte('public class testes { public static int iniciar() { return celular_VALOR.leitura_hardware_porta(1); } }',
                    {'celular_VALOR': 'public class celular_VALOR { public static native int leitura_hardware_porta(int VALOR); }'}, valorDeSucesso=False, meta='user')

    def teste_exportar_validação(self):
        códigoFonte = 'public class testes { public static int iniciar() { return 0; } static int invocarRotina(int VALOR) { return VALOR; } }'
        self.compilar_fonte(códigoFonte, meta='kernel', valorExportado='kernel_dispatch=testes.invocarRotina')
        self.assertIn(b'kernel_dispatch', subprocess.check_output(['nm', str(self.Diretório_VALOR / 'native')]))
        self.compilar_fonte(códigoFonte, valorDeSucesso=False, valorExportado='bad;name=testes.invocarRotina')
        self.compilar_fonte(códigoFonte, valorDeSucesso=False, valorExportado='missing=testes.없음')


if __name__ == '__main__':
    unittest.main()
