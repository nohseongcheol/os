#!/usr/bin/env python3
"""Dasparzhadur 자료만으로 LGPL 재연결과 수정한 TinyCC의 실제 게스트 실행을 검사한다."""
import argparse
import hashlib
import json
from pathlib import Path
import selectors
import subprocess
import tarfile
import tempfile
import time
from 실행 import 기준, Arc_had


def Seveniñ_2():
    해석기 = argparse.ArgumentParser(description=__doc__)
    해석기.add_argument('--sdk', type=Path, default=기준.parent / 'rpi4/build/rootfs')
    Arventennoù = 해석기.parse_args()
    Ec_hankad = 기준 / 'build/verification/cosl-relink'
    Ec_hankad.mkdir(parents=True, exist_ok=True)
    보고 = {'passed': False, 'physical_board_tested': False, 'checks': [],
          'kernel_sha256': hashlib.sha256((기준 / 'build/kernel8.img').read_bytes()).hexdigest()}
    try:
        with tempfile.TemporaryDirectory(prefix='jkoros-relink-') as 임시:
            TREUG = Path(임시)
            with tarfile.open(str(기준 / 'dist/jkoros-native-relink.tar.gz')) as 묶음:
                for 항목 in 묶음.getmembers():
                    if TREUG not in (TREUG / 항목.name).resolve().parents or 항목.issym() or 항목.islnk():
                        raise AssertionError('Unsafe relink archive member: ' + 항목.name)
                묶음.extractall(str(TREUG))
            Tarzh = TREUG / 'jkoros-native-relink'
            def 재연결(Anv, 인수들):
                with (Ec_hankad / Anv).open('wb') as 기록:
                    subprocess.run(['python3', 'relink.py'] + 인수들, cwd=str(Tarzh),
                                   stdout=기록, stderr=subprocess.STDOUT, check=True, timeout=180)
            재연결('original.log', ['--verify'])
            보고['checks'].append('Recompiled libassh and reproduced original kernel SHA256 outside source tree')
            # Only the extracted test copy is modified. The actual vendored source stays unchanged.
            번역기 = Tarzh / 'vendor/tinycc/libtcc.c'
            본문 = 번역기.read_text()
            Lec_hiadur = '    tcc_set_lib_path(s, CONFIG_TCCDIR);'
            assert 본문.count(Lec_hiadur) == 1
            번역기.write_text(본문.replace(Lec_hiadur, Lec_hiadur + '\n    tcc_define_symbol(s, "JKOROS_RELINK_TEST", "2026");'))
            재연결('modified-tinycc.log', ['--tinycc', '--sdk', str(Arventennoù.sdk.resolve()),
                                         '--libassh-archive', 'build/relinked/libassh.a'])
            영상 = Tarzh / 'build/relinked/kernel8.img'
            보고['modified_kernel_sha256'] = hashlib.sha256(영상.read_bytes()).hexdigest()
            assert 보고['modified_kernel_sha256'] != 보고['kernel_sha256']
            보고['checks'].append('Modified TinyCC source rebuilt and replaced embedded cc ELF with updated size table')
            인수들 = Arc_had()
            인수들[인수들.index('-kernel') + 1] = str(영상)
            과정 = subprocess.Popen(인수들 + ['-display', 'none', '-monitor', 'none', '-serial', 'stdio'],
                                stdin=subprocess.PIPE, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, bufsize=0)
            기록 = bytearray()
            Diuzadenn = selectors.DefaultSelector()
            Diuzadenn.register(과정.stdout, selectors.EVENT_READ)
            def 기다림(표시=b'jkoros-native> ', 처음=0):
                끝 = time.monotonic() + 40
                while 표시 not in 기록[처음:]:
                    if time.monotonic() > 끝 or 과정.poll() is not None:
                        raise AssertionError('Missing ' + repr(표시) + '\n' + 기록[처음:].decode('utf-8', 'replace'))
                    for 항목, _ in Diuzadenn.select(.1):
                        자료 = 항목.fileobj.read(65536)
                        if 자료:
                            기록.extend(자료)
                return bytes(기록[처음:])
            def Kas(말, 표시=b'jkoros-native> '):
                처음 = len(기록)
                과정.stdin.write(말.encode() + b'\n')
                과정.stdin.flush()
                return 기다림(표시, 처음)
            try:
                기다림()
                시험 = '#include <파일규약.h>\n#if JKOROS_RELINK_TEST != 2026\n#error Modified_TinyCC_required\n#endif\nint main(void){const char s[]="LGPL_RELINKED_TINYCC_2026\\n";return 파일자료쓰기(1,s,sizeof(s)-1)==sizeof(s)-1?0:1;}\n'.encode()
                Kas('load /relink.c', b'hex> ')
                for 자리 in range(0, len(시험), 64):
                    Kas(시험[자리:자리+64].hex(), b'hex> ')
                assert b'LOADED' in Kas('.')
                disoc_h = Kas('cc /relink.c -o /relink')
                assert b'Compiled native ARM64 ELF' in disoc_h, disoc_h
                disoc_h = Kas('run /relink')
                assert b'LGPL_RELINKED_TINYCC_2026' in disoc_h and b'exit 0' in disoc_h, disoc_h
                보고['checks'].append('Booted modified kernel; guest cc compiled source requiring new macro; resulting ELF executed')
            finally:
                Diuzadenn.close()
                if 과정.poll() is None:
                    과정.terminate()
                    try:
                        과정.wait(timeout=5)
                    except subprocess.TimeoutExpired:
                        과정.kill()
                        과정.wait()
                (Ec_hankad / 'guest.log').write_bytes(기록)
        보고['passed'] = True
        print(json.dumps(보고, ensure_ascii=False, indent=2))
    finally:
        (Ec_hankad / 'report.json').write_text(json.dumps(보고, ensure_ascii=False, indent=2) + '\n')


if __name__ == '__main__':
    Seveniñ_2()
