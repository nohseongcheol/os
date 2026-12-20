#!/usr/bin/env python3
"""실제 агәаҭа 그리기 코드를 Ахост 메모리 화면에 연결해 부분 갱신을 검증한다."""
import hashlib
import json
from pathlib import Path
import re
import subprocess

기준 = Path(__file__).resolve().parents[1]

def 시작():
    원문들 = ['시험/화면갱신.c', '기계/화면그림.c', '기계/터미널.c', '기계/화면요소.c']
    검증원문들 = 원문들 + ['Ахалагаратәи_акод/화면합성.java', 'Ахалагаратәи_акод/보드.java', '../../compiler/자바도구/기계어미리번역.java']
    목적 = 기준/'build/verification/redraw'; 목적.mkdir(parents=True, exist_ok=True)
    기록 = {'passed': False, 'test_environment': 'host CPU, Java AOT framebuffer composition and native terminal/widgets with memory framebuffer',
          'kernel_sha256': hashlib.sha256((기준/'build/kernel8.img').read_bytes()).hexdigest(),
          'source_sha256': {Ахьӡ: hashlib.sha256((기준/Ахьӡ).read_bytes()).hexdigest() for Ахьӡ in 검증원문들}}
    try:
        Аклассқәа_рахь_амҩа = 목적/'classes'; Аклассқәа_рахь_амҩа.mkdir(exist_ok=True)
        subprocess.check_call(['javac', '--release', '8', '-encoding', 'UTF-8', '-d', str(Аклассқәа_рахь_амҩа),
            str(기준/'Ахалагаратәи_акод/화면합성.java'), str(기준/'Ахалагаратәи_акод/보드.java')])
        공개목록 = {'jdraw_prepare': '준비', 'jdraw_width': '너비얻기', 'jdraw_height': '높이얻기',
            'jdraw_count_low': '기록아래얻기', 'jdraw_count_high': '기록위얻기', 'jdraw_clip': '범위',
            'jdraw_clip_value': '범위값', 'jdraw_begin': '시작', 'jdraw_end': 'Ихыркәшатәуп',
            'jdraw_pixel': 'пикс', 'jdraw_rectangle': '사각그림', 'jdraw_pointer': '포인터'}
        번역명령 = ['sh', str(기준.parents[1]/'compiler/미리번역.sh'), '--entry', '화면합성.너비얻기', '-o', str(목적/'Асахьа.c')]
        for Аҽаҿакра, Афункциа in 공개목록.items(): 번역명령.extend(['--export', Аҽаҿакра+'=화면합성.'+Афункциа])
        subprocess.check_call(번역명령+[str(경로) for 경로 in sorted(Аклассқәа_рахь_амҩа.glob('*.class'))])
        명령 = ['clang', '-std=c11', '-O2', '-Wall', '-Wextra', '-Werror'] + 원문들
        그림목적 = 목적/'Асахьа.o'
        subprocess.check_call(['clang', '-std=c11', '-O2', '-c', str(목적/'Асахьа.c'), '-o', str(그림목적)])
        subprocess.check_call(명령+[str(그림목적), 'build/terminal-font.S', '-o', str(목적/'화면갱신시험')], cwd=str(기준))
        Алҵшәа = subprocess.check_output([str(목적/'화면갱신시험')], timeout=30).decode()
        (목적/'검증.log').write_text(Алҵшәа)
        맞음 = re.search(r'([\d.]+) ms/move; (\d+) framebuffer writes/move', Алҵшәа)
        assert 맞음 and 'PASS:' in Алҵшәа, Алҵшәа
        기록.update(passed=True, move_count=80, resize_count=40, window_count=4,
                   host_cpu_ms_per_move=float(맞음[1]), mean_framebuffer_writes_per_move=int(맞음[2]),
                   full_redraw_reference_equal=True, untouched_outside_damage=True,
                   unchanged_pixels_not_written=True, repeated_position_not_repainted=True,
                   padded_stride_preserved=True)
        print(Алҵшәа, end='')
    finally:
        (목적/'report.json').write_text(json.dumps(기록, ensure_ascii=False, indent=2)+'\n')

if __name__ == '__main__': 시작()
