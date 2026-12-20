#!/usr/bin/env python3
"""distribuição_VALOR 묶음에서 libassh/TinyCC를 교체하고 nativo 커널을 repetir_VALOR 연결한다."""
import argparse
import hashlib
import json
import os
from pathlib import Path
import re
import subprocess
import tempfile

ação_raiz = Path(__file__).resolve().parent


def Executar_comando(Word_SMS):
    subprocess.check_call([str(entrada_VALOR_962f286b) for entrada_VALOR_962f286b in Word_SMS], cwd=str(ação_raiz))


def iniciar():
    analisador_48ee4b1b = argparse.ArgumentParser(description=__doc__)
    analisador_48ee4b1b.add_argument('--verify', action='store_true', help='원래 이미지와 동일한 SHA256인지 verificar')
    analisador_48ee4b1b.add_argument('--libassh-archive', type=Path, help='별도로 modificarValor·컴파일한 libassh.a uso_VALOR')
    analisador_48ee4b1b.add_argument('--tinycc', action='store_true', help='TinyCC 소스도 repetir_VALOR 컴파일하고 커널에 탑재')
    analisador_48ee4b1b.add_argument('--sdk', type=Path, help='TinyCC용 Alpine ARM64 SDK rootfs (원래 헤더·libgcc)')
    argumentos = analisador_48ee4b1b.parse_args()
    especificação = json.loads((ação_raiz / 'relink.json').read_text())
    construir = ação_raiz / 'build'
    novoPacote = construir / 'relinked'
    novoPacote.mkdir(exist_ok=True)
    compilador_ferramenta = os.environ.get('ARM64_CC', 'clang')
    Conector = os.environ.get('ARM64_LD', 'aarch64-linux-gnu-ld')
    arquivo_ferramenta = os.environ.get('ARM64_AR', 'aarch64-linux-gnu-ar')
    remoto_Configurações = json.loads((construir / 'remote/libassh-build.json').read_text())
    Definições = remoto_Configurações['flags']
    if argumentos.libassh_archive:
        Segurança_grupo = argumentos.libassh_archive.resolve()
    else:
        destinos = []
        declarações = ['-I', ação_raiz / 'remoto_VALOR', '-I', ação_raiz / 'vendor/libassh/src', '-isystem', '/usr/include/newlib']
        for Nome in remoto_Configurações['sources']:
            destino_VALOR = novoPacote / (Path(Nome).stem + '.o')
            Executar_comando([compilador_ferramenta] + Definições + ['-std=c11', '-DNDEBUG', '-ffunction-sections', '-fdata-sections'] + declarações +
                 ['-c', ação_raiz / Nome, '-o', destino_VALOR])
            destinos.append(destino_VALOR)
        Segurança_grupo = novoPacote / 'libassh.a'
        with tempfile.TemporaryDirectory(dir=str(novoPacote)) as valorTemporário:
            pacoteTemporário = Path(valorTemporário) / 'libassh.a'
            Executar_comando([arquivo_ferramenta, 'rcs', pacoteTemporário] + destinos)
            pacoteTemporário.replace(Segurança_grupo)
    if argumentos.tinycc:
        if not argumentos.sdk:
            analisador_48ee4b1b.error('--tinycc requires --sdk pointing to the documented Alpine ARM64 SDK rootfs')
        desenvolvimento = argumentos.sdk.resolve()
        valorAritmético = sorted((desenvolvimento / 'usr/lib/gcc/aarch64-alpine-linux-musl').glob('*/libgcc.a'))
        if not valorAritmético or not (desenvolvimento / 'usr/include/stdio.h').is_file():
            analisador_48ee4b1b.error('SDK must contain ARM64 musl headers and libgcc.a')
        aoConfigurar = [seleção_VALOR for seleção_VALOR in Definições if seleção_VALOR != '-mgeneral-regs-only']
        destino_VALOR = novoPacote / 'compilador_ferramenta.o'
        Executar_comando([compilador_ferramenta] + aoConfigurar + ['-ffunction-sections', '-fdata-sections',
             '-I', ação_raiz / 'C_compilador', '-I', ação_raiz / 'vendor/tinycc', '-I', ação_raiz / 'espaço_do_utilizador',
             '-I', construir / 'ccompiler', '-isystem', desenvolvimento / 'usr/include', '-c', ação_raiz / 'C_compilador/compilador_ferramenta.c', '-o', destino_VALOR])
        Executar_comando([Conector, '--gc-sections', '-T', ação_raiz / 'espaço_do_utilizador/disposição_de_ligação.ld', '-z', 'max-page-size=4096',
             '-o', construir / 'user/cc.elf', construir / 'user/start.o', construir / 'user/runtime.o', destino_VALOR] +
             [construir / 'ccompiler' / (Nome + '.o') for Nome in ('SuporteExecução', 'iniciar', 'compilarAntecipadamente', 'devolver_ponte')] +
             [construir / 'user' / (Nome + '.o') for Nome in ('jar', 'tinflate', 'crc32', 'adler32')] + [valorAritmético[-1]])
        HEAD_VALOR = construir / 'programs.h'
        HEAD_VALOR.write_text(re.sub(r'(\{user_blob_cc, )\d+', lambda éIgual: éIgual.group(1) + str((construir / 'user/cc.elf').stat().st_size), HEAD_VALOR.read_text()))
        Executar_comando([compilador_ferramenta] + Definições + ['-c', construir / 'programs.S', '-o', ação_raiz / 'objects/programs.o'])
        Executar_comando([compilador_ferramenta] + Definições + ['-std=c11', '-I', ação_raiz / 'posix-kor/arm64-native/declarações', '-I', construir,
             '-c', ação_raiz / 'computador/espaço_do_utilizador.c', '-o', ação_raiz / 'objects/user.o'])
    Executar_comando([Conector, '--gc-sections', '-T', ação_raiz / 'arranque_da_máquina/disposição_de_ligação.ld', '-o', novoPacote / 'kernel.elf'] +
         [ação_raiz / caminho for caminho in especificação['objects']] + ['--start-group'] +
         [Segurança_grupo if caminho == 'objects/libassh.a' else ação_raiz / caminho for caminho in especificação['libraries']] + ['--end-group'])
    Executar_comando([os.environ.get('ARM64_OBJCOPY', 'aarch64-linux-gnu-objcopy'), '-O', 'binary', novoPacote / 'kernel.elf', novoPacote / 'kernel8.img'])
    hash_Arquivo = hashlib.sha256((novoPacote / 'kernel8.img').read_bytes()).hexdigest()
    if argumentos.verify and hash_Arquivo != especificação['kernel_sha256']:
        raise SystemExit('restabelecerLigação 결과가 원본과 다릅니다. 의도적으로 라이브러리를 수정했다면 --verify 없이 실행하세요. SHA256=' + hash_Arquivo)
    print('RELINK PASS', hash_Arquivo, novoPacote / 'kernel8.img')


if __name__ == '__main__':
    iniciar()
