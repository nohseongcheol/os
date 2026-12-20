"""독립된 nativo ABI ELF64와 로더 rejeitar_VALOR testes 자료를 만든다."""
import struct
import tempfile
from pathlib import Path
from BLD_PYTHON import Criar_PYTHON
from construirBibliotecaJava import criarBibliotecaJava
from BLD_C_compilador import Criar_C_compilador


def Criar_usuário_ESPAÇO(raiz_caminho, repositório_caminho, C_compilador, compiladorDeCpp, vinculador_ferramenta, arquivo_ferramenta, Configuração_BITS, Executar_comando):
    Configuração_BITS = [Configurações_VALOR for Configurações_VALOR in Configuração_BITS if Configurações_VALOR != '-mgeneral-regs-only']
    BLD_caminho = raiz_caminho / 'build'
    saída = BLD_caminho / 'user'
    saída.mkdir(exist_ok=True)
    dadosDeOrigem = raiz_caminho / 'espaço_do_utilizador'
    caminhoDoCódigoPOSIX = repositório_caminho / 'posix-kor/arm64-native'
    incluir_caminho = ['-I', dadosDeOrigem, '-I', caminhoDoCódigoPOSIX / 'declarações', '-I', saída]
    for compilador_ferramenta, regiãoAdicional, caminho, Nome in [
            (C_compilador, [], dadosDeOrigem / 'iniciar.S', 'start.o'),
            (C_compilador, ['-std=c11'], dadosDeOrigem / 'Executar_comando.c', 'runtime.o'),
            (C_compilador, ['-std=c11'], caminhoDoCódigoPOSIX / 'usuário_ponte.c', 'posix.o'),
            (compiladorDeCpp, ['-std=c++11', '-fno-exceptions', '-fno-rtti'], dadosDeOrigem / 'ExemploFicheiro.cpp', 'demo.o'),
            (compiladorDeCpp, ['-std=c++11', '-fno-exceptions', '-fno-rtti'], dadosDeOrigem / 'ExemploDeComunicação.cpp', 'network.o'),
            (C_compilador, ['-std=c11'], dadosDeOrigem / 'Proteção_teste.c', 'fault.o'),
            (C_compilador, ['-std=c11'], dadosDeOrigem / 'Editor.c', 'vi.o')]:
        Executar_comando([compilador_ferramenta] + Configuração_BITS + regiãoAdicional + incluir_caminho + ['-Wall', '-Wextra', '-Werror', '-c', caminho, '-o', saída / Nome])
    Executar_comando([arquivo_ferramenta, 'rcs', BLD_caminho / 'libposix-kor-user.a', saída / 'posix.o'])
    for Nome in ('demo', 'fault', 'network', 'vi'):
        Executar_comando([vinculador_ferramenta, '-T', dadosDeOrigem / 'disposição_de_ligação.ld', '-z', 'max-page-size=4096', '-o', saída / (Nome + '.elf'),
             saída / 'start.o', saída / 'runtime.o', saída / (Nome + '.o'), BLD_caminho / 'libposix-kor-user.a'])
    criarBibliotecaJava(raiz_caminho, Executar_comando)
    # 기존 nativo Java compilador/JVM을 별도의 EL0 ELF로 재사용한다.
    with tempfile.TemporaryDirectory(prefix='java-tools-', dir=str(BLD_caminho)) as caminhoDeTrabalho:
        aula_caminho = Path(caminhoDeTrabalho)
        Executar_comando(['javac', '--release', '8', '-encoding', 'UTF-8', '-proc:none',
             '-classpath', aula_caminho, '-sourcepath', aula_caminho, '-d', aula_caminho] +
            [dados_cargo for dados_cargo in sorted((repositório_caminho / 'os/espaço_do_utilizador/Java').glob('*.java')) if dados_cargo.name != 'MáquinaVirtualJava.java'] + sorted((dadosDeOrigem / 'Java').glob('*.java')))
        Executar_comando(['sh', repositório_caminho / 'compiler/compilarAntecipadamente.sh', '--entry', 'ferramenta_entrada.iniciar',
             '--profile', 'user', '--heap-words', '1048576', '-o', saída / 'java-tools.c'] + sorted(aula_caminho.glob('*.class')))
    caminhoDoCódigoDaUzlib = raiz_caminho / 'vendor/uzlib'
    for caminho, Nome in [(saída / 'java-tools.c', 'java-tools.o'), (dadosDeOrigem / 'PonteJava.c', 'java-link.o'),
                       (dadosDeOrigem / 'grupo.c', 'jar.o')] + [(caminhoDoCódigoDaUzlib / (Nome + '.c'), Nome + '.o') for Nome in ('tinflate', 'crc32', 'adler32')]:
        Executar_comando([C_compilador] + Configuração_BITS + ['-std=c11', '-DUZLIB_CONF_PARANOID_CHECKS=1', '-I', caminhoDoCódigoDaUzlib] + incluir_caminho + ['-c', caminho, '-o', saída / Nome])
    Executar_comando([vinculador_ferramenta, '-T', dadosDeOrigem / 'disposição_de_ligação.ld', '-z', 'max-page-size=4096', '-o', saída / 'java-tools.elf'] +
        [saída / Nome for Nome in ('start.o', 'runtime.o', 'java-tools.o', 'java-link.o', 'jar.o', 'tinflate.o', 'crc32.o', 'adler32.o')])
    Criar_PYTHON(raiz_caminho, C_compilador, vinculador_ferramenta)
    Criar_C_compilador(raiz_caminho, repositório_caminho, C_compilador, vinculador_ferramenta, Configuração_BITS, Executar_comando)
    válido = (saída / 'demo.elf').read_bytes()
    app_Cabeçalho_DESLOC = struct.unpack_from('<Q', válido, 32)[0]
    Cabeçalho_Lista = [app_Cabeçalho_DESLOC + item_CONT_NÚM * 56 for item_CONT_NÚM in range(struct.unpack_from('<H', válido, 56)[0])]
    carregamentos = [dados_cargo for dados_cargo in Cabeçalho_Lista if struct.unpack_from('<I', válido, dados_cargo)[0] == 1]
    texto, dados = carregamentos[:2]
    comando_email = struct.unpack_from('<Q', válido, texto + 16)[0]
    dados_email = struct.unpack_from('<Q', válido, dados + 16)[0]
    Ligar_ABI = válido.index(b'JKOROS\0')
    caso_de_teste = [('empty', b''), ('short', válido[:63])]
    modificações = [('magic', 0, 'B', 0), ('elf32', 4, 'B', 1), ('endian', 5, 'B', 2),
               ('machine', 18, 'H', 62), ('shared', 16, 'H', 3),
               ('phoff-overflow', 32, 'Q', 2**64 - 8), ('phnum', 56, 'H', 17), ('phsize', 54, 'H', 57),
               ('unaligned-entry', 24, 'Q', comando_email + 1), ('data-entry', 24, 'Q', dados_email),
               ('outside-file', texto + 32, 'Q', len(válido) + 1), ('short-memory', texto + 40, 'Q', 1),
               ('kernel-address', texto + 16, 'Q', 0x80000), ('memory-overflow', texto + 40, 'Q', 2**64 - 1),
               ('writable-code', texto + 4, 'I', 7), ('missing-abi', Ligar_ABI, 'B', ord('X')),
               ('wrong-abi', Ligar_ABI + 8, 'I', 2), ('dynamic', texto, 'I', 2),
               ('unaligned-load', texto + 16, 'Q', comando_email + 8),
               ('overlap', dados + 16, 'Q', comando_email)]
    for Nome, DESLOC_VALOR, formato_932e03c8, VALOR in modificações:
        houveAlteração = bytearray(válido); struct.pack_into('<' + formato_932e03c8, houveAlteração, DESLOC_VALOR, VALOR)
        caso_de_teste.append((Nome, bytes(houveAlteração)))
    blocosBinários = [(Nome.replace('-', '_'), saída / (Nome + '.elf')) for Nome in ('demo', 'fault', 'network', 'java-tools', 'python', 'vi', 'cc')]
    for PROC_ÍNDICE, (Nome, carga_dados) in enumerate(caso_de_teste):
        caminho = saída / ('invalid-{}.elf'.format(Nome)); caminho.write_bytes(carga_dados)
        blocosBinários.append(('invalid_{}'.format(PROC_ÍNDICE), caminho))
    assembly, Cabeçalho_VALOR = ['.section .rodata.user,"a"'], []
    listaDeTamanhos = {}
    for Nome, caminho in blocosBinários:
        símbolo_VALOR = 'user_blob_' + Nome
        listaDeTamanhos[Nome] = caminho.stat().st_size
        # 생성한 par_VALOR 경로만 넣어 프로젝트 경로의 공백/Citação 영향을 피한다.
        assembly += ['.balign 16', '.global ' + símbolo_VALOR, símbolo_VALOR + ':', '.incbin "{}"'.format(caminho.relative_to(raiz_caminho))]
        Cabeçalho_VALOR.append('extern const unsigned char {}[];'.format(símbolo_VALOR))
    assembly.append('.section .note.GNU-stack,"",%progbits')
    Cabeçalho_VALOR += ['static const app entradasExecutáveis[] = {', '{user_blob_demo, %d, 0},' % listaDeTamanhos['demo']]
    Cabeçalho_VALOR += ['{user_blob_fault, %d, %d},' % (listaDeTamanhos['fault'], valorEncaminhado) for valorEncaminhado in range(8)]
    Cabeçalho_VALOR += ['{user_blob_network, %d, 0},' % listaDeTamanhos['network']]
    Cabeçalho_VALOR += ['{user_blob_java_tools, %d, %d},' % (listaDeTamanhos['java_tools'], método_MODO) for método_MODO in (0, 1)]
    Cabeçalho_VALOR += ['{user_blob_python, %d, 0},' % listaDeTamanhos['python'], '{user_blob_vi, %d, 0},' % listaDeTamanhos['vi']]
    Cabeçalho_VALOR += ['{user_blob_java_tools, %d, 2},' % listaDeTamanhos['java_tools']]
    Cabeçalho_VALOR += ['{user_blob_cc, %d, 0},' % listaDeTamanhos['cc']]
    Cabeçalho_VALOR += ['{user_blob_cc, %d, 1},' % listaDeTamanhos['cc']]
    Cabeçalho_VALOR += ['};', 'static const app executáveisInválidos[] = {']
    Cabeçalho_VALOR += ['{user_blob_invalid_%d, %d, 0},' % (índiceOrdinal, len(carga_dados)) for índiceOrdinal, (_, carga_dados) in enumerate(caso_de_teste)]
    Cabeçalho_VALOR += ['};']
    (BLD_caminho / 'programs.S').write_text('\n'.join(assembly) + '\n')
    (BLD_caminho / 'programs.h').write_text('\n'.join(Cabeçalho_VALOR) + '\n')
    (saída / 'invalid-cases.txt').write_text('\n'.join(Nome for Nome, _ in caso_de_teste) + '\n')
    Executar_comando([C_compilador] + Configuração_BITS + ['-c', BLD_caminho / 'programs.S', '-o', BLD_caminho / 'programs.o'])
