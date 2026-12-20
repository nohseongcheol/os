"""свой JVM용 русский class/JAR와 EL0에 넣을 Чтение 전용 class 자료를 만든다."""
from pathlib import Path
import json
import zipfile


def создатьБиблиотекуJava(корень_путь, ВыполнитьСистемнуюКоманду):
    (корень_путь / 'build/user').mkdir(parents=True, exist_ok=True)
    выход = корень_путь / 'build/java-library'
    Класс_путь = выход / 'classes'
    Класс_путь.mkdir(parents=True, exist_ok=True)
    исходныеТексты = sorted((корень_путь / 'ЛокализованнаяJava').rglob('*.java'))
    ВыполнитьСистемнуюКоманду(['javac', '--release', '8', '-encoding', 'UTF-8', '-d', Класс_путь] + исходныеТексты)
    списокЗаписей = []
    for исходныйАдрес in исходныеТексты:
        относительный_путь = исходныйАдрес.relative_to(корень_путь / 'ЛокализованнаяJava').with_suffix('.class')
        полезные_данные_данные = (Класс_путь / относительный_путь).read_bytes()
        Название = str(относительный_путь).replace('/', '.')
        if len(полезные_данные_данные) > 16384 or len(Название.encode('utf-8')) > 511:
            raise ValueError('JVM class/name limit: ' + Название)
        списокЗаписей.append((относительный_путь, Название, полезные_данные_данные))
    Заголовок_ЗНАЧЕН = ['/* Generated class resources; accessed only within the EL0 JVM. */',
              'typedef struct { const char *Название; const unsigned char *данные; unsigned Размер; } 자바자원;']
    for порядковыйИндекс, (_, Название, полезные_данные_данные) in enumerate(списокЗаписей):
        Заголовок_ЗНАЧЕН.append('static const unsigned char 자바클래스자료_%d[] = {%s};' % (порядковыйИндекс, ','.join(str(СЕКУНДЫ_ЗНАЧЕН) for СЕКУНДЫ_ЗНАЧЕН in полезные_данные_данные)))
    Заголовок_ЗНАЧЕН.append('static const 자바자원 списокКлассовJava[] = {')
    for порядковыйИндекс, (_, Название, полезные_данные_данные) in enumerate(списокЗаписей):
        Заголовок_ЗНАЧЕН.append('{%s, 자바클래스자료_%d, %d},' % (json.dumps(Название, ensure_ascii=False), порядковыйИндекс, len(полезные_данные_данные)))
    Заголовок_ЗНАЧЕН.append('};')
    (корень_путь / 'build/user/java-resources.h').write_text('\n'.join(Заголовок_ЗНАЧЕН) + '\n', encoding='utf-8')
    распределение_путь = корень_путь / 'dist'; распределение_путь.mkdir(exist_ok=True)
    with zipfile.ZipFile(str(распределение_путь / 'jkoros-native-korean.jar'), 'w', compression=zipfile.ZIP_DEFLATED) as пакетJava:
        for относительный_путь, _, полезные_данные_данные in списокЗаписей:
            msinfo32_exe = zipfile.ZipInfo(str(относительный_путь), date_time=(1980, 1, 1, 0, 0, 0)); msinfo32_exe.compress_type = zipfile.ZIP_DEFLATED
            пакетJava.writestr(msinfo32_exe, полезные_данные_данные)
    with zipfile.ZipFile(str(распределение_путь / 'jkoros-native-korean-sources.zip'), 'w', compression=zipfile.ZIP_DEFLATED) as Архив:
        for исходныйАдрес in исходныеТексты:
            msinfo32_exe = zipfile.ZipInfo(str(исходныйАдрес.relative_to(корень_путь / 'ЛокализованнаяJava')), date_time=(1980, 1, 1, 0, 0, 0)); msinfo32_exe.compress_type = zipfile.ZIP_DEFLATED
            Архив.writestr(msinfo32_exe, исходныйАдрес.read_bytes())
