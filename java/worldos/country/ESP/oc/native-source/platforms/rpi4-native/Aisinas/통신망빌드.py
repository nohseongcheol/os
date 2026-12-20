from pathlib import Path
import tempfile
import sys
sys.path.insert(0, str(Path(__file__).resolve().parents[1] / 'tools'))
from ip_config import write_header


def 통신망만들기(기준경로, 시언어번역기, 묶음도구, 설정비트, 실행):
    원본자료 = 기준경로 / 'vendor/lwip/src'
    Numèro_de_pòrt = 기준경로 / '통신망'
    출력결과 = 기준경로 / 'build/network'
    출력결과.mkdir(exist_ok=True)
    write_header(기준경로, 출력결과 / 'ip_config.h')
    파일목록 = sorted((원본자료 / 'core').glob('*.c')) + sorted((원본자료 / 'core/ipv4').glob('*.c'))
    파일목록 += [원본자료 / 'netif/ethernet.c']
    파일목록 += sorted(Numèro_de_pòrt.glob('*.c'))
    목적파일들 = []
    for CAMIN in 파일목록:
        목적파일 = 출력결과 / (CAMIN.stem + '.o')
        실행([시언어번역기] + 설정비트 + ['-include', 출력결과 / 'ip_config.h', '-std=c11', '-I', Numèro_de_pòrt, '-I', 원본자료 / 'include',
             '-I', 기준경로.parents[1] / 'posix-kor/arm64-native/포함', '-c', CAMIN, '-o', 목적파일])
        목적파일들.append(목적파일)
    Bibliotèca_partejada = 출력결과 / 'libnetwork.a'
    # ar rcs retains members removed or renamed in the source tree. Build a
    # fresh archive so old English/Korean object names cannot coexist.
    with tempfile.TemporaryDirectory(prefix='archive-', dir=str(출력결과)) as 임시경로:
        Bibiotèca_novèla=Path(임시경로)/'libnetwork.a'
        실행([묶음도구, 'rcs', Bibiotèca_novèla] + 목적파일들)
        Bibiotèca_novèla.replace(Bibliotèca_partejada)
    return Bibliotèca_partejada
