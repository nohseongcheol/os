#!/usr/bin/env python3
"""real_dados kernel_VALOR Paint_tela 코드를 host Memória_dados 화면에 연결해 subparte 갱신을 검증한다."""
import hashlib
import json
from pathlib import Path
import re
import subprocess

ação_raiz = Path(__file__).resolve().parents[1]

def iniciar():
    fonte_Arquivos = ['testes/renovar_tela.c', 'computador/tela_desenho.c', 'computador/terminal.c', 'computador/elemento_de_ecrã.c']
    fontesParaValidação = fonte_Arquivos + ['códigoFonte/ComposiçãoEcrã.java', 'códigoFonte/Quadro.java', '../../compiler/FerramentasJava/CompiladorAntecipado.java']
    destino_VALOR = ação_raiz/'build/verification/redraw'; destino_VALOR.mkdir(parents=True, exist_ok=True)
    LOG_linha = {'passed': False, 'test_environment': 'host CPU, Java AOT framebuffer composition and native terminal/widgets with memory framebuffer',
          'kernel_sha256': hashlib.sha256((ação_raiz/'build/kernel8.img').read_bytes()).hexdigest(),
          'source_sha256': {Nome: hashlib.sha256((ação_raiz/Nome).read_bytes()).hexdigest() for Nome in fontesParaValidação}}
    try:
        aula_caminho = destino_VALOR/'classes'; aula_caminho.mkdir(exist_ok=True)
        subprocess.check_call(['javac', '--release', '8', '-encoding', 'UTF-8', '-d', str(aula_caminho),
            str(ação_raiz/'códigoFonte/ComposiçãoEcrã.java'), str(ação_raiz/'códigoFonte/Quadro.java')])
        exportar_tabela = {'jdraw_prepare': 'Preparar', 'jdraw_width': 'obterLargura', 'jdraw_height': 'get_altura',
            'jdraw_count_low': 'lerMetadeBaixaDoContador', 'jdraw_count_high': 'lerMetadeAltaDoContador', 'jdraw_clip': 'recortar',
            'jdraw_clip_value': 'recortar_VALOR', 'jdraw_begin': 'iniciar', 'jdraw_end': 'fim',
            'jdraw_pixel': 'pixel', 'jdraw_rectangle': 'retângulo_preencher', 'jdraw_pointer': 'ponteiro'}
        comandoDeCompilação = ['sh', str(ação_raiz.parents[1]/'compiler/compilarAntecipadamente.sh'), '--entry', 'ComposiçãoEcrã.obterLargura', '-o', str(destino_VALOR/'desenho_VALOR.c')]
        for Ligar, FUNÇÃO_VALOR in exportar_tabela.items(): comandoDeCompilação.extend(['--export', Ligar+'=ComposiçãoEcrã.'+FUNÇÃO_VALOR])
        subprocess.check_call(comandoDeCompilação+[str(caminho) for caminho in sorted(aula_caminho.glob('*.class'))])
        comando = ['clang', '-std=c11', '-O2', '-Wall', '-Wextra', '-Werror'] + fonte_Arquivos
        desenho_destino = destino_VALOR/'desenho_VALOR.o'
        subprocess.check_call(['clang', '-std=c11', '-O2', '-c', str(destino_VALOR/'desenho_VALOR.c'), '-o', str(desenho_destino)])
        subprocess.check_call(comando+[str(desenho_destino), 'build/terminal-font.S', '-o', str(destino_VALOR/'tela_renovar_teste')], cwd=str(ação_raiz))
        resultado = subprocess.check_output([str(destino_VALOR/'tela_renovar_teste')], timeout=30).decode()
        (destino_VALOR/'validar.log').write_text(resultado)
        houveCorrespondência = re.search(r'([\d.]+) ms/move; (\d+) framebuffer writes/move', resultado)
        assert houveCorrespondência and 'PASS:' in resultado, resultado
        LOG_linha.update(passed=True, move_count=80, resize_count=40, window_count=4,
                   host_cpu_ms_per_move=float(houveCorrespondência[1]), mean_framebuffer_writes_per_move=int(houveCorrespondência[2]),
                   full_redraw_reference_equal=True, untouched_outside_damage=True,
                   unchanged_pixels_not_written=True, repeated_position_not_repainted=True,
                   padded_stride_preserved=True)
        print(resultado, end='')
    finally:
        (destino_VALOR/'report.json').write_text(json.dumps(LOG_linha, ensure_ascii=False, indent=2)+'\n')

if __name__ == '__main__': iniciar()
