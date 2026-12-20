"""Embed boot-installed guest examples; canonical sources live in jkoros/example."""
import hashlib
import json
from pathlib import Path
import sys
sys.path.insert(0, str(Path(__file__).resolve().parents[1] / 'tools'))
from ip_config import read_config, configure_guest_text
from собратьБиблиотекуJava import создатьБиблиотекуJava


def создатьПримеры(корень_путь, репозиторий_путь, ВыполнитьСистемнуюКоманду):
    исходныеДанные=репозиторий_путь/'example';KR_данные=корень_путь/'build/examples';KR_данные.mkdir(parents=True,exist_ok=True)
    Класс_путь=KR_данные/'classes';Класс_путь.mkdir(exist_ok=True)
    создатьБиблиотекуJava(корень_путь,ВыполнитьСистемнуюКоманду)
    ip_settings = read_config(корень_путь)
    def guest_bytes(path):
        data = path.read_bytes()
        return configure_guest_text(data.decode('utf-8'), ip_settings).encode('utf-8') if path.suffix in ('.java','.py','.c','.h','.md') else data
    java_sources = KR_данные/'java-source'; java_sources.mkdir(exist_ok=True)
    выполнитьJava=[]
    for path in sorted((исходныеДанные/'java').glob('*.java')):
        target = java_sources/path.name; target.write_bytes(guest_bytes(path)); выполнитьJava.append(target)
    ВыполнитьСистемнуюКоманду(['javac','--release','8','-encoding','UTF-8','-cp',корень_путь/'build/java-library/classes','-d',Класс_путь]+выполнитьJava)
    последовательностьИнструкций=['public final class ПакетПримеров { public static int установить_ЗНАЧЕН(int Язык) { int обработанноеЗначение;',
          'обработанноеЗначение=ИнтерпретаторКоманд.каталогПримеров("/example"); if(обработанноеЗначение<0)return обработанноеЗначение;']
    пакет_манифест={}
    файл_сведений=guest_bytes(исходныеДанные/'README.md')
    if len(файл_сведений)>16384: raise ValueError('example README exceeds native VFS limit')
    последовательностьИнструкций.append('обработанноеЗначение=ИнтерпретаторКоманд.файлПримера("/example/README.md","%s"); if(обработанноеЗначение<0)return обработанноеЗначение;'%файл_сведений.hex())
    пакет_манифест['/example/README.md']={'bytes':len(файл_сведений),'sha256':hashlib.sha256(файл_сведений).hexdigest()}
    последовательностьИнструкций.append('if(Язык==0){обработанноеЗначение=ИнтерпретаторКоманд.каталогПримеров("/lib"); if(обработанноеЗначение<0)return обработанноеЗначение;')
    for путь in [исходныеДанные/'python/русский.py'] + sorted((корень_путь/'PYTHON_мост/библиотека').glob('*.py')):
        контент_ЗНАЧЕН=guest_bytes(путь);целевое_значение='/lib/'+путь.name
        if len(контент_ЗНАЧЕН)>16384 or len(целевое_значение.encode('utf-8'))>63: raise ValueError('Python library exceeds native VFS limit: '+целевое_значение)
        последовательностьИнструкций.append('обработанноеЗначение=ИнтерпретаторКоманд.файлПримера(%s,"%s"); if(обработанноеЗначение<0)return обработанноеЗначение;'%(json.dumps(целевое_значение,ensure_ascii=True),контент_ЗНАЧЕН.hex()))
        пакет_манифест[целевое_значение]={'bytes':len(контент_ЗНАЧЕН),'sha256':hashlib.sha256(контент_ЗНАЧЕН).hexdigest()}
    последовательностьИнструкций.append('}')
    for Поиск_ИНДЕКС,Язык in enumerate(('java','c','python')):
        список_файлов=[(данные_позиция.name,данные_позиция) for данные_позиция in sorted((исходныеДанные/Язык).iterdir()) if данные_позиция.is_file()]
        if Язык=='java':список_файлов += [(данные_позиция.stem+'.class',Класс_путь/(данные_позиция.stem+'.class')) for данные_позиция in выполнитьJava]
        последовательностьИнструкций += ['if(Язык==%d){'%Поиск_ИНДЕКС,'обработанноеЗначение=ИнтерпретаторКоманд.каталогПримеров("/example/%s"); if(обработанноеЗначение<0)return обработанноеЗначение;'%Язык]
        for Название,путь in список_файлов:
            контент_ЗНАЧЕН=guest_bytes(путь);целевое_значение='/example/'+Язык+'/'+Название
            if len(контент_ЗНАЧЕН)>16384 or len(целевое_значение.encode('utf-8'))>63:raise ValueError('example exceeds native VFS limit: '+целевое_значение)
            последовательностьИнструкций.append('обработанноеЗначение=ИнтерпретаторКоманд.файлПримера(%s,"%s"); if(обработанноеЗначение<0)return обработанноеЗначение;'%(json.dumps(целевое_значение,ensure_ascii=True),контент_ЗНАЧЕН.hex()))
            пакет_манифест[целевое_значение]={'bytes':len(контент_ЗНАЧЕН),'sha256':hashlib.sha256(контент_ЗНАЧЕН).hexdigest()}
        последовательностьИнструкций += ['return 0;}']
    последовательностьИнструкций += ['return -22;}}']
    (корень_путь/'build/ПакетПримеров.java').write_text('\n'.join(последовательностьИнструкций)+'\n')
    (KR_данные/'manifest.json').write_text(json.dumps(пакет_манифест,ensure_ascii=False,indent=2)+'\n')
