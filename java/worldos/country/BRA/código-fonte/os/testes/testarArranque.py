#!/usr/bin/env python3
"""독립 QEMU를 디스크 없이 실행해 ELF/GRUB ISO 및 valorDaPortaSérie/PS2 입력을 검증한다."""
import json
from pathlib import Path
import select
import socket
import subprocess
import tempfile
import time

posição = Path(__file__).resolve().parents[1]


def aguardarConclusão(Verificações, descrição, valorLimite=15):
    extremidadeFinal = time.monotonic() + valorLimite
    while time.monotonic() < extremidadeFinal:
        resultado = Verificações()
        if resultado:
            return resultado
        time.sleep(0.05)
    raise AssertionError('valor_temporal 초과: ' + descrição)


def testes(Tipo_VALOR):
    with tempfile.TemporaryDirectory(prefix='jkoros-boot-test-') as valorTemporário:
        valorTemporário = Path(valorTemporário)
        caminhoDaPortaSérie = valorTemporário / 'serial.sock'
        monitor_caminho = valorTemporário / 'monitor.sock'
        comando = ['qemu-system-i386', '-m', '64M', '-display', 'none', '-no-reboot',
                '-serial', 'unix:' + str(caminhoDaPortaSérie) + ',server,nowait',
                '-monitor', 'unix:' + str(monitor_caminho) + ',server,nowait']
        comando += ['-kernel', str(posição / 'build/kernel.elf')] if Tipo_VALOR == 'elf' else [
            '-cdrom', str(posição / 'build/kernel.iso'), '-boot', 'd']
        # valorDaPortaSérie 클라이언트가 연결되기 전에 출력이 유실되지 않도록 CPU를 일시 정지한다.
        comando += ['-S']
        Processo_VALOR = subprocess.Popen(comando, stdout=subprocess.PIPE, stderr=subprocess.PIPE)
        valorDaPortaSérie = socket.socket(socket.AF_UNIX)
        monitor_VALOR = socket.socket(socket.AF_UNIX)
        LOG_linha = bytearray()
        try:
            def Preparar_soquete():
                if Processo_VALOR.poll() is not None:
                    raise AssertionError(Processo_VALOR.stderr.read().decode('utf-8', 'replace'))
                return caminhoDaPortaSérie.exists() and monitor_caminho.exists()
            aguardarConclusão(Preparar_soquete, 'QEMU soquete_VALOR')
            valorDaPortaSérie.connect(str(caminhoDaPortaSérie))
            monitor_VALOR.connect(str(monitor_caminho))
            valorDaPortaSérie.setblocking(False)
            monitor_VALOR.sendall(b'cont\n')

            def declarações(cadeia_VALOR, iniciar=0):
                Leitura, _, _ = select.select([valorDaPortaSérie], [], [], 0.1)
                if Leitura:
                    dados = valorDaPortaSérie.recv(65536)
                    if not dados:
                        raise AssertionError('valorDaPortaSérie Ligar sair_app')
                    LOG_linha.extend(dados)
                if Processo_VALOR.poll() is not None:
                    raise AssertionError('QEMU 비정상 sair_app: ' + str(Processo_VALOR.returncode))
                return cadeia_VALOR.encode('utf-8') in LOG_linha[iniciar:]

            def testarComandos(entrada_VALOR, expectativa):
                iniciar = len(LOG_linha)
                valorDaPortaSérie.sendall(entrada_VALOR.encode('ascii'))
                aguardarConclusão(lambda: declarações(expectativa, iniciar), expectativa)
                aguardarConclusão(lambda: declarações('jkoros> ', iniciar), 'comando estadoPosterior 프롬프트')

            aguardarConclusão(lambda: declarações('READY'), Tipo_VALOR + ' arranque_da_máquina')
            assert b'JAVA SELFTEST PASS' in LOG_linha
            assert 'Java 기계어 kernel_VALOR iniciar'.encode() in LOG_linha
            testarComandos('info\r\n', 'embedded subset JVM / polling kernel')
            testarComandos('help\n', 'free N | echo TEXT')
            testarComandos('mem\n', ' / 8 (각 4096바이트)')
            testarComandos('echo natix\bve\n', 'native\r\n')
            for ÍNDICE in range(8):
                testarComandos('alloc\n', 'seção_VALOR ÍNDICE: ' + str(ÍNDICE))
            testarComandos('alloc\n', 'seção_VALOR ÍNDICE: -1')
            testarComandos('free 3\n', '반환됨')
            testarComandos('free 3\n', '할당되지 않은 seção_VALOR')
            testarComandos('free 99\n', '사용법: free 0..7')
            testarComandos('alloc\n', 'seção_VALOR ÍNDICE: 3')
            testarComandos('free 0\n', '반환됨')
            testarComandos('test\n', 'JAVA SELFTEST PASS')
            testarComandos('unknown\n', '알 número 없는 명령입니다')
            testarComandos('clear\n', 'jkoros> ')

            # GUI 자판과 동일한 PS/2 장치를 통해 명령을 주입한다.
            iniciar = len(LOG_linha)
            for Chave_VALOR in ('i', 'n', 'f', 'o', 'ret'):
                monitor_VALOR.sendall(('sendkey ' + Chave_VALOR + ' 30\n').encode())
                time.sleep(0.09)
            aguardarConclusão(lambda: declarações('embedded subset JVM / polling kernel', iniciar), 'PS/2 info entrada_VALOR')
            testarComandos('echo ' + 'a' * 150 + '\n', 'a' * 123)
            valorDaPortaSérie.sendall(b'halt\n')
            aguardarConclusão(lambda: declarações('HALTED'), 'pararExecução comando')
            assert b'PANIC' not in LOG_linha and b'SELFTEST FAIL' not in LOG_linha
            print('PASS: {} arranque_da_máquina, Java nativo testes, valorDaPortaSérie comando, PS/2 entrada_VALOR, alocar_Armazenamento/devolver_RC, pararExecução'.format(Tipo_VALOR))
            return LOG_linha.decode('utf-8', 'replace')
        finally:
            valorDaPortaSérie.close()
            monitor_VALOR.close()
            Processo_VALOR.terminate()
            try:
                Processo_VALOR.wait(timeout=3)
            except subprocess.TimeoutExpired:
                Processo_VALOR.kill()
                Processo_VALOR.wait()


if __name__ == '__main__':
    resultado = {Tipo_VALOR: testes(Tipo_VALOR) for Tipo_VALOR in ('elf', 'iso')}
    (posição / 'build/testarArranque.json').write_text(json.dumps(resultado, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')
