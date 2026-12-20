#!/usr/bin/env python3
"""Anterior_item Python 경로를 Java 미리 번역기에 연결한다. mover_fonte 구현은 FerramentasJava/에 있다."""
from pathlib import Path
import subprocess
import sys
import tempfile
from compilador import erro_de_compilação

ação_raiz = Path(__file__).resolve().parent

class computador_CÓDIGO_compilador:
    def __init__(valorPróprioDaInstância, classesDeEntrada, execução_alvo='kernel', heap_Contagem_de_Palavras=262144):
        valorPróprioDaInstância.caminho_Lista = [dados.caminho for dados in classesDeEntrada]
        valorPróprioDaInstância.execução_alvo = execução_alvo
        valorPróprioDaInstância.heap_Contagem_de_Palavras = heap_Contagem_de_Palavras

    def gerar(valorPróprioDaInstância, ponto_de_entrada, entradasExportadas, notaçãoUniversalDeCaracteres=False):
        with tempfile.TemporaryDirectory(prefix='java-aot-') as Tarefas:
            RC_caminho = Path(Tarefas)/'generated.c'
            comando = ['sh', str(ação_raiz/'compilarAntecipadamente.sh'), '--entry', ponto_de_entrada,
                    '--profile', valorPróprioDaInstância.execução_alvo, '--heap-words', str(valorPróprioDaInstância.heap_Contagem_de_Palavras), '-o', str(RC_caminho)]
            if notaçãoUniversalDeCaracteres: comando.append('--ucn')
            for ceder_VALOR in entradasExportadas: comando.extend(['--export', ceder_VALOR])
            comando.extend(str(caminho) for caminho in valorPróprioDaInstância.caminho_Lista)
            resultado = subprocess.run(comando, stdout=subprocess.PIPE, stderr=subprocess.PIPE)
            if resultado.returncode: raise erro_de_compilação(resultado.stderr.decode('utf-8', 'replace'))
            return RC_caminho.read_text()

def iniciar():
    raise SystemExit(subprocess.call(['sh', str(ação_raiz/'compilarAntecipadamente.sh')] + sys.argv[1:]))

if __name__ == '__main__': iniciar()
