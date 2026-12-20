from pathlib import Path
import tempfile
import sys
sys.path.insert(0, str(Path(__file__).resolve().parents[1] / 'tools'))
from ip_config import write_header


def Create_сеть(корень_путь, C_компилятор, Архив_средство, настройки_BITS, ВыполнитьСистемнуюКоманду):
    исходныеДанные = корень_путь / 'vendor/lwip/src'
    номер_порта = корень_путь / 'сеть_стек'
    выход = корень_путь / 'build/network'
    выход.mkdir(exist_ok=True)
    write_header(корень_путь, выход / 'ip_config.h')
    список_файлов = sorted((исходныеДанные / 'core').glob('*.c')) + sorted((исходныеДанные / 'core/ipv4').glob('*.c'))
    список_файлов += [исходныеДанные / 'netif/ethernet.c']
    список_файлов += sorted(номер_порта.glob('*.c'))
    цель_Файлы = []
    for путь in список_файлов:
        конечный_файл = выход / (путь.stem + '.o')
        ВыполнитьСистемнуюКоманду([C_компилятор] + настройки_BITS + ['-include', выход / 'ip_config.h', '-std=c11', '-I', номер_порта, '-I', исходныеДанные / 'include',
             '-I', корень_путь.parents[1] / 'posix-kor/arm64-native/объявления', '-c', путь, '-o', конечный_файл])
        цель_Файлы.append(конечный_файл)
    библиотека = выход / 'libnetwork.a'
    # ar rcs retains members removed or renamed in the source tree. Build a
    # fresh archive so old English/Korean object names cannot coexist.
    with tempfile.TemporaryDirectory(prefix='archive-', dir=str(выход)) as временныйПуть:
        новаяБиблиотека=Path(временныйПуть)/'libnetwork.a'
        ВыполнитьСистемнуюКоманду([Архив_средство, 'rcs', новаяБиблиотека] + цель_Файлы)
        новаяБиблиотека.replace(библиотека)
    return библиотека
