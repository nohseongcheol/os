"""Build TinyCC as a native EL0 program; no Linux runtime or host compiler service."""
import json
from pathlib import Path


def Create_C_компилятор(корень_путь, репозиторий_путь, C_компилятор, компоновщик_средство, настройки_BITS, ВыполнитьСистемнуюКоманду):
    KR_данные = корень_путь / 'build/ccompiler'; KR_данные.mkdir(exist_ok=True)
    исходныеДанные = корень_путь / 'C_компилятор'
    вышестоящий = корень_путь / 'vendor/tinycc'
    # Only declarations and arithmetic builtins are used from the prepared SDK.
    # No musl libc, startup file, dynamic loader, or Linux syscall code is linked.
    комплект_SDK = корень_путь / 'vendor/sdk'
    if not (комплект_SDK/'usr/include/stdio.h').exists():
        raise SystemExit('C compiler build needs ARM64 SDK headers: make rpi-prepare')
    встроенныеОперации = sorted((комплект_SDK/'usr/lib/gcc/aarch64-alpine-linux-musl').glob('*/libgcc.a'))
    if not встроенныеОперации: raise SystemExit('ARM64 libgcc arithmetic builtins missing in prepared SDK')
    настройки_BITS = [Настройки_ЗНАЧЕН for Настройки_ЗНАЧЕН in настройки_BITS if Настройки_ЗНАЧЕН != '-mgeneral-regs-only']
    включаемыеЗаголовки = ['-I', исходныеДанные, '-I', вышестоящий, '-I', корень_путь/'пространство_пользователя', '-I', KR_данные, '-isystem', комплект_SDK/'usr/include']
    ВыполнитьСистемнуюКоманду([C_компилятор]+настройки_BITS+['-ffunction-sections','-fdata-sections']+включаемыеЗаголовки+['-c',исходныеДанные/'запуск_опора.c','-o',KR_данные/'crt.o'])
    ВыполнитьСистемнуюКоманду([C_компилятор]+настройки_BITS+['-I',репозиторий_путь/'posix-kor/arm64-native/объявления']+включаемыеЗаголовки+['-c',исходныеДанные/'AOT_среда_CLR.c','-o',KR_данные/'aot-runtime.o'])
    ресурсыПриложения = [('/sdk/include/'+данные_позиция.name,данные_позиция) for данные_позиция in sorted((репозиторий_путь/'posix-kor/arm64-native/объявления').glob('*.h'))]
    ресурсыПриложения += [('/sdk/include/'+данные_позиция.name,данные_позиция) for данные_позиция in sorted((вышестоящий/'include').glob('*.h'))]
    ресурсыПриложения += [('/sdk/include/'+данные_позиция.name,данные_позиция) for данные_позиция in sorted((исходныеДанные/'ЗаголовкиДляРазработки').glob('*.h'))]
    ресурсыПриложения += [('/sdk/lib/start.o',корень_путь/'build/user/start.o'),('/sdk/lib/crt.o',KR_данные/'crt.o'),('/sdk/lib/aot-runtime.o',KR_данные/'aot-runtime.o'),('/sdk/lib/libposix-kor-user.a',корень_путь/'build/libposix-kor-user.a')]
    Заголовок_ЗНАЧЕН=['typedef struct { const char *Название; const unsigned char *данные; unsigned Размер; } компилятор_ресурс;']
    for порядковыйИндекс,(_,путь) in enumerate(ресурсыПриложения):
        Заголовок_ЗНАЧЕН.append('static const unsigned char 탑재자원_%d[] = {%s};'%(порядковыйИндекс,','.join(str(временныеДанные) for временныеДанные in путь.read_bytes())))
    Заголовок_ЗНАЧЕН.append('static const компилятор_ресурс компилятор_Ресурсы[] = {')
    for порядковыйИндекс,(Название,путь) in enumerate(ресурсыПриложения): Заголовок_ЗНАЧЕН.append('{%s, 탑재자원_%d, %d},'%(json.dumps(Название,ensure_ascii=False),порядковыйИндекс,путь.stat().st_size))
    Заголовок_ЗНАЧЕН.append('};');(KR_данные/'resources.h').write_text('\n'.join(Заголовок_ЗНАЧЕН)+'\n',encoding='utf-8')
    цель_Файлы=[]
    for Название in ('компилятор_средство.c','ПоддержкаВыполнения.c','запустить.c','скомпилироватьЗаранее.c','Возврат_мост.S'):
        конечный_файл=KR_данные/(Path(Название).stem+'.o');цель_Файлы.append(конечный_файл)
        ВыполнитьСистемнуюКоманду([C_компилятор]+настройки_BITS+['-ffunction-sections','-fdata-sections']+включаемыеЗаголовки+['-c',исходныеДанные/Название,'-o',конечный_файл])
    исполняемый_файл=корень_путь/'build/user/cc.elf'
    ВыполнитьСистемнуюКоманду([компоновщик_средство,'--gc-sections','-T',корень_путь/'пространство_пользователя/схема_компоновки.ld','-z','max-page-size=4096','-o',исполняемый_файл,
         корень_путь/'build/user/start.o',корень_путь/'build/user/runtime.o']+цель_Файлы+
         [корень_путь/'build/user'/Название for Название in ('jar.o','tinflate.o','crc32.o','adler32.o')]+[встроенныеОперации[-1]])
