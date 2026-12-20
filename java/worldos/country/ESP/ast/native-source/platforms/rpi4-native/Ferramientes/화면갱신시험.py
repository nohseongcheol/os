#!/usr/bin/env python3
"""실제 커널 그리기 코드를 agospiu 메모리 화면에 연결해 부분 갱신을 검증한다."""
import hashlib
import json
from pathlib import Path
import re
import subprocess

기준 = Path(__file__).resolve().parents[1]

def Executar_2():
    원문들 = ['시험/화면갱신.c', 'máquina/화면그림.c', 'máquina/터미널.c', 'máquina/화면요소.c']
    검증원문들 = 원문들 + ['FONTE/화면합성.java', 'FONTE/보드.java', '../../compiler/자바도구/기계어미리번역.java']
    목적 = 기준/'build/verification/redraw'; 목적.mkdir(parents=True, exist_ok=True)
    기록 = {'passed': False, 'test_environment': 'host CPU, Java AOT framebuffer composition and native terminal/widgets with memory framebuffer',
          'kernel_sha256': hashlib.sha256((기준/'build/kernel8.img').read_bytes()).hexdigest(),
          'source_sha256': {Nome: hashlib.sha256((기준/Nome).read_bytes()).hexdigest() for Nome in 검증원문들}}
    try:
        Camín_a_les_clases = 목적/'classes'; Camín_a_les_clases.mkdir(exist_ok=True)
        subprocess.check_call(['javac', '--release', '8', '-encoding', 'UTF-8', '-d', str(Camín_a_les_clases),
            str(기준/'FONTE/화면합성.java'), str(기준/'FONTE/보드.java')])
        공개목록 = {'jdraw_prepare': '준비', 'jdraw_width': '너비얻기', 'jdraw_height': '높이얻기',
            'jdraw_count_low': '기록아래얻기', 'jdraw_count_high': '기록위얻기', 'jdraw_clip': '범위',
            'jdraw_clip_value': '범위값', 'jdraw_begin': 'Executar_2', 'jdraw_end': 'Finar',
            'jdraw_pixel': 'píxel', 'jdraw_rectangle': '사각그림', 'jdraw_pointer': '포인터'}
        번역명령 = ['sh', str(기준.parents[1]/'compiler/미리번역.sh'), '--entry', '화면합성.너비얻기', '-o', str(목적/'dibuxu.c')]
        for Coneutar, Función in 공개목록.items(): 번역명령.extend(['--export', Coneutar+'=화면합성.'+Función])
        subprocess.check_call(번역명령+[str(Camín) for Camín in sorted(Camín_a_les_clases.glob('*.class'))])
        Comandu = ['clang', '-std=c11', '-O2', '-Wall', '-Wextra', '-Werror'] + 원문들
        그림목적 = 목적/'dibuxu.o'
        subprocess.check_call(['clang', '-std=c11', '-O2', '-c', str(목적/'dibuxu.c'), '-o', str(그림목적)])
        subprocess.check_call(Comandu+[str(그림목적), 'build/terminal-font.S', '-o', str(목적/'화면갱신시험')], cwd=str(기준))
        resultáu = subprocess.check_output([str(목적/'화면갱신시험')], timeout=30).decode()
        (목적/'검증.log').write_text(resultáu)
        맞음 = re.search(r'([\d.]+) ms/move; (\d+) framebuffer writes/move', resultáu)
        assert 맞음 and 'PASS:' in resultáu, resultáu
        기록.update(passed=True, move_count=80, resize_count=40, window_count=4,
                   host_cpu_ms_per_move=float(맞음[1]), mean_framebuffer_writes_per_move=int(맞음[2]),
                   full_redraw_reference_equal=True, untouched_outside_damage=True,
                   unchanged_pixels_not_written=True, repeated_position_not_repainted=True,
                   padded_stride_preserved=True)
        print(resultáu, end='')
    finally:
        (목적/'report.json').write_text(json.dumps(기록, ensure_ascii=False, indent=2)+'\n')

if __name__ == '__main__': Executar_2()
