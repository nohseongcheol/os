from pathlib import Path
import tempfile
import sys
sys.path.insert(0, str(Path(__file__).resolve().parents[1] / 'tools'))
from ip_config import write_header


def үүсгэх_Сүлжээ(기준경로, 시언어번역기, Архив_хэрэгсэл, 설정비트, Гүйцэтгэх_команд):
    원본자료 = 기준경로 / 'vendor/lwip/src'
    Портын_дугаар = 기준경로 / 'Сүлжээ_давхцал'
    출력결과 = 기준경로 / 'build/network'
    출력결과.mkdir(exist_ok=True)
    write_header(기준경로, 출력결과 / 'ip_config.h')
    файл_Жагсаалт = sorted((원본자료 / 'core').glob('*.c')) + sorted((원본자료 / 'core/ipv4').glob('*.c'))
    файл_Жагсаалт += [원본자료 / 'netif/ethernet.c']
    файл_Жагсаалт += sorted(Портын_дугаар.glob('*.c'))
    товлосон_газар_Файлууд = []
    for ЗАМ in файл_Жагсаалт:
        товлосон_файл = 출력결과 / (ЗАМ.stem + '.o')
        Гүйцэтгэх_команд([시언어번역기] + 설정비트 + ['-include', 출력결과 / 'ip_config.h', '-std=c11', '-I', Портын_дугаар, '-I', 원본자료 / 'include',
             '-I', 기준경로.parents[1] / 'posix-kor/arm64-native/포함', '-c', ЗАМ, '-o', товлосон_файл])
        товлосон_газар_Файлууд.append(товлосон_файл)
    сан = 출력결과 / 'libnetwork.a'
    # ar rcs retains members removed or renamed in the source tree. Build a
    # fresh archive so old English/Korean object names cannot coexist.
    with tempfile.TemporaryDirectory(prefix='archive-', dir=str(출력결과)) as 임시경로:
        Шинэ_сан=Path(임시경로)/'libnetwork.a'
        Гүйцэтгэх_команд([Архив_хэрэгсэл, 'rcs', Шинэ_сан] + товлосон_газар_Файлууд)
        Шинэ_сан.replace(сан)
    return сан
