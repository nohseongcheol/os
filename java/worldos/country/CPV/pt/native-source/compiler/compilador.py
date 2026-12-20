#!/usr/bin/env python3
"""제한형 Java의 검증된 javac 바이트코드를 x86 ELF32 네이티브 코드로 변환한다."""
import argparse
import hashlib
import json
import re
from pathlib import Path
import struct
import subprocess
import sys
import tempfile


class erro_de_compilação(Exception):
    pass


class leitura_dados:
    def __init__(valorPróprioDaInstância, dados):
        valorPróprioDaInstância.dados = dados
        valorPróprioDaInstância.posição = 0

    def Leitura(valorPróprioDaInstância, duração_VALOR):
        if duração_VALOR < 0 or valorPróprioDaInstância.posição + duração_VALOR > len(valorPróprioDaInstância.dados):
            raise erro_de_compilação('잘린 aula_VALOR 또는 comando dados')
        resultado = valorPróprioDaInstância.dados[valorPróprioDaInstância.posição:valorPróprioDaInstância.posição + duração_VALOR]
        valorPróprioDaInstância.posição += duração_VALOR
        return resultado

    def número(valorPróprioDaInstância, formato_VALOR):
        return struct.unpack('>' + formato_VALOR, valorPróprioDaInstância.Leitura(struct.calcsize('>' + formato_VALOR)))[0]


def descodificarUTF8Modificado(dados):
    # CONSTANT_Utf8은 NUL 및 UTF-16 대리쌍을 사용하는 modified UTF-8이다.
    cadeia_VALOR = dados.replace(b'\xc0\x80', b'\x00').decode('utf-8', 'surrogatepass')
    return cadeia_VALOR.encode('utf-16-le', 'surrogatepass').decode('utf-16-le', 'surrogatepass')


class aula_VALOR:
    def __init__(valorPróprioDaInstância, caminho):
        valorPróprioDaInstância.caminho = caminho
        Leitor_VALOR = leitura_dados(caminho.read_bytes())
        if Leitor_VALOR.número('I') != 0xcafebabe:
            raise erro_de_compilação('Java aula_VALOR 표식이 아님')
        Leitor_VALOR.Leitura(4)
        item_CONT_NÚM = Leitor_VALOR.número('H')
        valorPróprioDaInstância.constante_VALOR = [None] * item_CONT_NÚM
        ÍNDICE = 1
        while ÍNDICE < item_CONT_NÚM:
            Tipo_VALOR = Leitor_VALOR.número('B')
            if Tipo_VALOR == 1:
                VALOR = descodificarUTF8Modificado(Leitor_VALOR.Leitura(Leitor_VALOR.número('H')))
            elif Tipo_VALOR == 3:
                VALOR = Leitor_VALOR.número('i')
            elif Tipo_VALOR == 4:
                VALOR = Leitor_VALOR.Leitura(4)
            elif Tipo_VALOR in (5, 6):
                VALOR = Leitor_VALOR.Leitura(8)
            elif Tipo_VALOR in (7, 8, 16):
                VALOR = Leitor_VALOR.número('H')
            elif Tipo_VALOR in (9, 10, 11, 12, 18):
                VALOR = (Leitor_VALOR.número('H'), Leitor_VALOR.número('H'))
            elif Tipo_VALOR == 15:
                VALOR = (Leitor_VALOR.número('B'), Leitor_VALOR.número('H'))
            else:
                raise erro_de_compilação('지원하지 않는 constante_VALOR Tipo_VALOR: {}'.format(Tipo_VALOR))
            valorPróprioDaInstância.constante_VALOR[ÍNDICE] = (Tipo_VALOR, VALOR)
            ÍNDICE += 2 if Tipo_VALOR in (5, 6) else 1
        valorPróprioDaInstância.acesso_entrada = Leitor_VALOR.número('H')
        valorPróprioDaInstância.Nome = valorPróprioDaInstância.nome_da_classe(Leitor_VALOR.número('H'))
        pai_VALOR = Leitor_VALOR.número('H')
        if valorPróprioDaInstância.nome_da_classe(pai_VALOR) != 'java/lang/Object' or Leitor_VALOR.número('H') != 0:
            raise erro_de_compilação(valorPróprioDaInstância.Nome + ': 상속 및 인터페이스는 아직 지원하지 않음')
        valorPróprioDaInstância.valor_do_campo = valorPróprioDaInstância.lerMembros(Leitor_VALOR)
        valorPróprioDaInstância.FUNÇÃO_VALOR = valorPróprioDaInstância.lerMembros(Leitor_VALOR)
        valorPróprioDaInstância.leitura_características(Leitor_VALOR)

    def Caracteres(valorPróprioDaInstância, ÍNDICE):
        if valorPróprioDaInstância.constante_VALOR[ÍNDICE][0] != 1:
            raise erro_de_compilação('cadeia_VALOR constante_VALOR formato_VALOR erro')
        return valorPróprioDaInstância.constante_VALOR[ÍNDICE][1]

    def nome_da_classe(valorPróprioDaInstância, ÍNDICE):
        return valorPróprioDaInstância.Caracteres(valorPróprioDaInstância.constante_VALOR[ÍNDICE][1])

    def Referência(valorPróprioDaInstância, ÍNDICE):
        proprietário_VALOR, nome_formato = valorPróprioDaInstância.constante_VALOR[ÍNDICE][1]
        Nome, formato_VALOR = valorPróprioDaInstância.constante_VALOR[nome_formato][1]
        return valorPróprioDaInstância.nome_da_classe(proprietário_VALOR), valorPróprioDaInstância.Caracteres(Nome), valorPróprioDaInstância.Caracteres(formato_VALOR)

    def leitura_características(valorPróprioDaInstância, Leitor_VALOR):
        resultado = {}
        for _ in range(Leitor_VALOR.número('H')):
            Nome = valorPróprioDaInstância.Caracteres(Leitor_VALOR.número('H'))
            resultado[Nome] = Leitor_VALOR.Leitura(Leitor_VALOR.número('I'))
        return resultado

    def lerMembros(valorPróprioDaInstância, Leitor_VALOR):
        resultado = []
        for _ in range(Leitor_VALOR.número('H')):
            acesso_entrada = Leitor_VALOR.número('H')
            Nome = valorPróprioDaInstância.Caracteres(Leitor_VALOR.número('H'))
            formato_VALOR = valorPróprioDaInstância.Caracteres(Leitor_VALOR.número('H'))
            resultado.append((acesso_entrada, Nome, formato_VALOR, valorPróprioDaInstância.leitura_características(Leitor_VALOR)))
        return resultado


def analisarTipos(cadeia_VALOR):
    resultado = []
    posição = 0
    while posição < len(cadeia_VALOR):
        for formato_VALOR in ('Ljava/lang/String;', '[I', 'I', 'Z', 'B', 'C', 'S', 'V'):
            if cadeia_VALOR.startswith(formato_VALOR, posição):
                resultado.append(formato_VALOR)
                posição += len(formato_VALOR)
                break
        else:
            raise erro_de_compilação('지원하지 않는 tipo_de_dados: ' + cadeia_VALOR)
    return resultado


def método_descritor(valorDaDescrição):
    argumentos, devolver_RC = valorDaDescrição[1:].split(')')
    argumentos = analisarTipos(argumentos)
    tipo_de_retorno = analisarTipos(devolver_RC)
    if 'V' in argumentos or len(tipo_de_retorno) != 1:
        raise erro_de_compilação('FUNÇÃO_VALOR valorDaDescrição formato_VALOR erro: ' + valorDaDescrição)
    return argumentos, devolver_RC


def símbolo(Tipo_VALOR, *subparte):
    códigoFonte = '\x00'.join(subparte).encode('utf-8')
    return 'j_{}_{}'.format(Tipo_VALOR, hashlib.sha256(códigoFonte).hexdigest()[:24])


# CPU 경계는 이 클래스와 정확한 FUNÇÃO_VALOR 서술에 대해서만 허용한다.
def Executar_comando(argumentos=None):
    analisador_48ee4b1b = argparse.ArgumentParser(description='nativo Java AOT, OpenJDK 앱 포장 또는 공식 OpenJDK fonte_árvore construir')
    analisador_48ee4b1b.add_argument('--target', choices=['linux', 'kernel', 'user', 'openjdk', 'openjdk-build'], default='linux')
    analisador_48ee4b1b.add_argument('--classpath', action='append', default=[], help='openjdk 대상의 Acrescentar_entrada JAR/aula_VALOR 디렉터리')
    analisador_48ee4b1b.add_argument('--java-home', help='openjdk 앱의 construir JDK 또는 openjdk-build의 부트 JDK caminho')
    analisador_48ee4b1b.add_argument('--bundle-runtime', help='Executar_comando 파일과 함께 제공할 같은 CPU/OS용 JDK/JRE 디렉터리')
    analisador_48ee4b1b.add_argument('--cc', default='cc', help='OpenJDK app_Launcher/fonte_árvore 빌드의 C compilador')
    analisador_48ee4b1b.add_argument('--cxx', help='openjdk-build의 C++ compilador')
    analisador_48ee4b1b.add_argument('--jobs', type=int, default=2, help='openjdk-build의 construir Tarefas número')
    analisador_48ee4b1b.add_argument('--openjdk-target', help='공식 OpenJDK 교차 construir meta (예: aarch64-linux-gnu)')
    analisador_48ee4b1b.add_argument('--sysroot', help='교차 construir 대상의 libc/헤더/biblioteca 루트')
    analisador_48ee4b1b.add_argument('--configure-arg', action='append', default=[], help='공식 configure에 전달할 옵션; --configure-arg=--옵션 formato_VALOR')
    analisador_48ee4b1b.add_argument('--export', action='append', default=[], help='외부기호=aula_VALOR.FUNÇÃO_VALOR (nativo operando_pilha ABI)')
    analisador_48ee4b1b.add_argument('--entry', help='예: Cálculo.iniciar (openjdk-build 이외 대상에서 éObrigatório)')
    analisador_48ee4b1b.add_argument('-o', '--output', required=True, help='Executar_comando ELF/.o saídaTexto; openjdk-build는 전용 construir 디렉터리')
    analisador_48ee4b1b.add_argument('sources', nargs='+')
    parâmetro_argumento = analisador_48ee4b1b.parse_args(argumentos)
    if parâmetro_argumento.target == 'openjdk-build':
        if len(parâmetro_argumento.sources) != 1 or not parâmetro_argumento.java_home or parâmetro_argumento.entry or parâmetro_argumento.export or parâmetro_argumento.classpath or parâmetro_argumento.bundle_runtime:
            raise erro_de_compilação('openjdk-build: OpenJDK fonte_árvore 디렉터리 하나와 --java-home 부트 JDK, -o construir 디렉터리를 지정하세요')
        from openjdk_build import build, BuildError
        try:
            build(parâmetro_argumento.sources[0], parâmetro_argumento.output, parâmetro_argumento.java_home, parâmetro_argumento.jobs, parâmetro_argumento.openjdk_target,
                  parâmetro_argumento.sysroot, None if parâmetro_argumento.cc == 'cc' else parâmetro_argumento.cc, parâmetro_argumento.cxx, parâmetro_argumento.configure_arg)
        except BuildError as erro:
            raise erro_de_compilação(str(erro))
        return
    if not parâmetro_argumento.entry:
        analisador_48ee4b1b.error('--entry is required for this target')
    if parâmetro_argumento.cxx or parâmetro_argumento.openjdk_target or parâmetro_argumento.sysroot or parâmetro_argumento.configure_arg or parâmetro_argumento.jobs != 2:
        raise erro_de_compilação('cxx/jobs/openjdk-target/sysroot/configure-arg 옵션은 openjdk-build meta 전용')
    if parâmetro_argumento.target == 'openjdk':
        sys.modules.setdefault('compilador', sys.modules[__name__])
        from executável import Criar_entrada
        Criar_entrada(parâmetro_argumento)
        return
    if parâmetro_argumento.classpath or parâmetro_argumento.java_home or parâmetro_argumento.bundle_runtime or parâmetro_argumento.cc != 'cc':
        raise erro_de_compilação('classpath/java-home/bundle-runtime/cc 옵션은 openjdk meta 전용')
    comandoJava = ['sh', str(Path(__file__).resolve().parent/'compilarAntecipadamente.sh'),
                '--target', parâmetro_argumento.target, '--entry', parâmetro_argumento.entry, '-o', parâmetro_argumento.output]
    for ceder_VALOR in parâmetro_argumento.export: comandoJava.extend(['--export', ceder_VALOR])
    subprocess.run(comandoJava+parâmetro_argumento.sources, check=True)
    return


if __name__ == '__main__':
    try:
        Executar_comando()
    except (erro_de_compilação, OSError, ValueError, subprocess.CalledProcessError) as erro:
        print('compilar_fonte erro: ' + str(erro), file=sys.stderr)
        sys.exit(1)
