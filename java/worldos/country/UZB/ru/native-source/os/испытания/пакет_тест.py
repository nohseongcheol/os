#!/usr/bin/env python3
from pathlib import Path
import subprocess
import tempfile

позиция = Path(__file__).resolve().parents[1]
with tempfile.TemporaryDirectory(prefix='jkoros-packet-test-') as временноеЗначение:
    Каталог_ЗНАЧЕН = Path(временноеЗначение)
    граница_ЗНАЧЕН = Каталог_ЗНАЧЕН / '시험장치.java'
    граница_ЗНАЧЕН.write_text('''
class устройство_ЗНАЧЕН { static int метка_времени_ЗНАЧЕН; static int миллисекунда() { return метка_времени_ЗНАЧЕН++; } static void ненадолгоУступитьПроцессор() {} }
class SMS_Терминал { static void Запись(String ЗНАЧЕН) {} static void записатьЧисло(int ЗНАЧЕН) {} }
class драйвер_сетевого_устройства {
    static int базовыйАдресВводаВывода = 1, переданноеКоличество, получить_СЧЁТ;
    static int[] устройство_АДРЕС = {0x52,0x54,0,0x12,0x34,0x56}, Что_нового_ЗНАЧЕН;
    static int получить(int[] данные) { return 0; }
    static int написать(int[] данные, int длина_ЗНАЧЕН) { Что_нового_ЗНАЧЕН = данные.clone(); return длина_ЗНАЧЕН; }
}''', encoding='utf-8')
    subprocess.run(['javac', '-encoding', 'UTF-8', '-d', str(Каталог_ЗНАЧЕН), str(граница_ЗНАЧЕН),
                    str(позиция / 'исходныйКод/сеть_стек.java'), str(позиция / 'испытания/пакет_тест.java')], check=True)
    subprocess.run(['java', '-cp', str(Каталог_ЗНАЧЕН), 'пакет_тест'], check=True, timeout=10)
