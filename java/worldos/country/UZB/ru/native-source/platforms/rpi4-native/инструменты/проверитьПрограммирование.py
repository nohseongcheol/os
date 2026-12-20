#!/usr/bin/env python3
import hashlib,json,subprocess,tarfile
from pathlib import Path
from ВыполнитьСистемнуюКоманду import задача_корень

def запустить():
    KR_данные=задача_корень/'build/verification/coding';KR_данные.mkdir(parents=True,exist_ok=True)
    проверка_Отчет={'passed':False,'linux_loaded':False,'kernel_sha256':hashlib.sha256((задача_корень/'build/kernel8.img').read_bytes()).hexdigest(),'checks':[]}
    try:
        subprocess.check_call(['python3',str(задача_корень/'инструменты/экспортировать_пакет_SDK.py')])
        with tarfile.open(str(задача_корень/'dist/jkoros-native-aarch64-sdk.tar.gz')) as сжатыйПакет:сжатыйПакет.extractall(str(KR_данные))
        комплект_SDK=KR_данные/'jkoros-native-sdk'
        списокСимволов=subprocess.check_output(['aarch64-linux-gnu-nm','--defined-only',str(комплект_SDK/'lib/libposix-kor-user.a')]).decode()
        for Название in ('Create_участник','BIND_АДРЕС','написать_датаграмма_данные','получить_датаграмма_данные','открыть_файл','чтение_файл_данные','запись_файл_данные'):
            assert ' T '+Название+'\n' in списокСимволов, Название
        (KR_данные/'korean-function-symbols.txt').write_text(списокСимволов)
        проверка_Отчет['checks'].append('real-korean-c-function-symbols')
        def ВыполнитьСистемнуюКоманду(Название,путь,аргумент_МАССИВ,ожидаемыйРезультат):
            данные_позиция=subprocess.run(['python3',str(задача_корень/'инструменты/Выполнить_файл.py'),str(путь)]+аргумент_МАССИВ,stdout=subprocess.PIPE,stderr=subprocess.STDOUT,timeout=120)
            (KR_данные/(Название+'.log')).write_bytes(данные_позиция.stdout);assert данные_позиция.returncode==0,данные_позиция.stdout.decode('utf-8','replace')
            assert ожидаемыйРезультат.encode() in данные_позиция.stdout,данные_позиция.stdout;проверка_Отчет['checks'].append(Название)
        for значениеСуффикса in ('c','cpp'):
            исполняемый_файл=KR_данные/('приветствие_ae353e94-'+значениеСуффикса+'.elf')
            subprocess.check_call(['python3',str(комплект_SDK/'compile.py'),str(комплект_SDK/'examples'/('приветствие_ae353e94.'+значениеСуффикса)),'-o',str(исполняемый_файл)])
            ВыполнитьСистемнуюКоманду('korean-'+значениеСуффикса,исполняемый_файл,[],'posix-kor вызватьПодпрограмму')
        исполняемый_файл=KR_данные/'поток_ЗНАЧЕН.elf'
        subprocess.check_call(['python3',str(комплект_SDK/'compile.py'),str(комплект_SDK/'examples/поток_ЗНАЧЕН.c'),'-o',str(исполняемый_файл)])
        ВыполнитьСистемнуюКоманду('c-stream-queues',исполняемый_файл,[],'C posix-kor 연결형 коммуникация PASS')
        ВыполнитьСистемнуюКоманду('korean-python',задача_корень/'Примеры/ПрограммированиеНаХангыле/приветствие_ae353e94.py',['--include',str(задача_корень/'Примеры/ПрограммированиеНаХангыле/русский.py')],'안녕하세요 누리')
        ВыполнитьСистемнуюКоманду('guest-korean-javac',задача_корень/'Примеры/ПрограммированиеНаХангыле/приветствие_ae353e94.java',[],'안녕하세요 · итог_ЗНАЧЕН=42')
        проверка_Отчет['passed']=True;print('PASS: Korean C/C++ identifiers and posix-kor SDK; Korean Python module; guest javac')
    finally:(KR_данные/'report.json').write_text(json.dumps(проверка_Отчет,ensure_ascii=False,indent=2)+'\n')
if __name__=='__main__':запустить()
