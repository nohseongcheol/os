"""Full-JVM application packaging. The native launcher is not bytecode AOT."""
import hashlib
import json
import os
from pathlib import Path
import shutil
import struct
import subprocess
import tempfile
import zipfile


def Класс_ввод_имя(path):
    """Read this_class, accepting all current constant-pool tags."""
    from компилятор import чтение_данные, декодироватьИзменённуюUTF8, ошибка_компиляции
    r = чтение_данные(Path(path).read_bytes())
    if r.числоЗаписи('I') != 0xcafebabe:
        raise ошибка_компиляции('Java Класс_ЗНАЧЕН 표식이 아님: ' + str(path))
    r.Чтение(4)
    pool = [None] * r.числоЗаписи('H')
    i = 1
    while i < len(pool):
        tag = r.числоЗаписи('B')
        if tag == 1:
            pool[i] = декодироватьИзменённуюUTF8(r.Чтение(r.числоЗаписи('H')))
        elif tag in (7, 8, 16, 19, 20):
            pool[i] = r.числоЗаписи('H')
        elif tag in (3, 4, 9, 10, 11, 12, 17, 18):
            r.Чтение(4)
        elif tag in (5, 6):
            r.Чтение(8)
            i += 1
        elif tag == 15:
            r.Чтение(3)
        else:
            raise ошибка_компиляции('알 числоЗаписи 없는 константа_ЗНАЧЕН Вид_ЗНАЧЕН: ' + str(tag))
        i += 1
    r.Чтение(2)
    try:
        name = pool[pool[r.числоЗаписи('H')]]
    except (IndexError, TypeError):
        raise ошибка_компиляции('잘못된 Класс_ЗНАЧЕН Название ссылка')
    if not isinstance(name, str) or any(p in ('', '.', '..') for p in name.split('/')) or '\\' in name:
        raise ошибка_компиляции('잘못된 Класс_ЗНАЧЕН Название')
    return name


def C_строка(text):
    # All bytes use fixed-width octal escapes: neither C nor the shell sees
    # untrusted quotes, escapes or command substitutions.
    return '"' + ''.join('\\%03o' % b for b in text.encode('utf-8')) + '"'


def Create_ввод(args):
    from компилятор import ошибка_компиляции
    output = Path(args.output).absolute()
    if ':' in str(output):
        raise ошибка_компиляции('ВыполнитьСистемнуюКоманду файл 경로에는 Java Класс_ЗНАЧЕН путь 구분자인 콜론(:)을 사용할 числоЗаписи 없음')
    if output.is_symlink():
        raise ошибка_компиляции('출력은 심볼릭 링크일 числоЗаписи 없음')
    inputs = [Path(p).resolve() for p in args.sources]
    dependencies = [Path(p).resolve() for p in args.classpath]
    if output.resolve() in inputs + dependencies:
        raise ошибка_компиляции('출력이 입력과 текстРавенства')
    for p in inputs + dependencies:
        if not p.exists():
            raise ошибка_компиляции('입력이 없음: ' + str(p))
    if args.export:
        raise ошибка_компиляции('openjdk ВыполнитьСистемнуюКоманду 파일은 свой ядро_ЗНАЧЕН ABI 내보내기를 지원하지 않음')
    if not args.entry or args.entry.startswith('-') or '/' in args.entry:
        raise ошибка_компиляции('진입점은 public static void main(String[])을 가진 Класс_ЗНАЧЕН Название')
    output.parent.mkdir(parents=True, exist_ok=True)
    bundle = output.with_name(output.name + '.app')
    if bundle.exists() and not (bundle / 'jkoros-application.json').is_file():
        raise ошибка_компиляции('프로젝트가 생성하지 않은 디렉터리가 이미 있음: ' + str(bundle))
    javac = str(Path(args.java_home) / 'bin/javac') if args.java_home else 'javac'
    with tempfile.TemporaryDirectory(prefix='.jkoros-package-', dir=str(output.parent)) as tmp:
        tmp = Path(tmp)
        app = tmp / 'app'
        lib = app / 'lib'
        classes = lib / 'classes'
        classes.mkdir(parents=True)
        paths = ['lib/classes']
        sources = []
        digests = {}
        for i, p in enumerate(inputs + dependencies):
            if p.is_dir():
                if p == output.parent or p in output.parents:
                    raise ошибка_компиляции('текстовыйВывод 디렉터리를 포함한 входные_данные_ЗНАЧЕН 디렉터리는 사용할 числоЗаписи 없음')
                dest = lib / ('dependency-' + str(i))
                shutil.copytree(str(p), str(dest), symlinks=False)
                paths.append(str(dest.relative_to(app)))
            elif p.suffix == '.java' and p in inputs:
                sources.append(p)
            elif p.suffix == '.class':
                dest = classes / (Класс_ввод_имя(p) + '.class')
                dest.parent.mkdir(parents=True, exist_ok=True)
                if dest.exists() and dest.read_bytes() != p.read_bytes():
                    raise ошибка_компиляции('중복 Класс_ЗНАЧЕН: ' + str(dest))
                shutil.copy2(str(p), str(dest))
            elif p.suffix in ('.jar', '.zip'):
                with zipfile.ZipFile(str(p)) as jar:
                    if jar.testzip() is not None:
                        raise ошибка_компиляции('손상된 JAR: ' + str(p))
                dest = lib / ('dependency-{}.jar'.format(i))
                shutil.copy2(str(p), str(dest))
                paths.append(str(dest.relative_to(app)))
            else:
                raise ошибка_компиляции('опора_ЗНАЧЕН входные_данные_ЗНАЧЕН: .java, .class, .jar, Класс_ЗНАЧЕН/리소스 디렉터리')
            if p.is_file():
                digests[str(p)] = hashlib.sha256(p.read_bytes()).hexdigest()
        if sources:
            cp = os.pathsep.join(str(app / p) for p in paths)
            subprocess.run([javac, '-encoding', 'UTF-8', '-proc:none', '-classpath', cp,
                            '-d', str(classes)] + [str(p) for p in sources], check=True)
        entry_file = args.entry.replace('.', '/') + '.class'
        found = any((app / p / entry_file).is_file() for p in paths if (app / p).is_dir())
        for p in paths:
            if (app / p).is_file():
                with zipfile.ZipFile(str(app / p)) as z:
                    found = found or entry_file in z.namelist()
        if not found:
            raise ошибка_компиляции('точка_входа_ЗНАЧЕН 클래스를 찾을 числоЗаписи 없음: ' + args.entry)
        if args.bundle_runtime:
            runtime = Path(args.bundle_runtime).resolve()
            if not (runtime / 'bin/java').is_file():
                raise ошибка_компиляции('JDK/JRE의 bin/java가 없음')
            shutil.copytree(str(runtime), str(app / 'runtime'), symlinks=True)
        template = Path(__file__).with_name('программа_Launcher.c').read_text()
        template = template.replace('@ENTRY@', C_строка(args.entry))
        template = template.replace('@CLASSPATH@', ', '.join(C_строка(p) for p in paths))
        (tmp / 'launcher.c').write_text(template)
        subprocess.run([args.cc, '-std=c11', '-O2', '-Wall', '-Wextra', '-Werror',
                        '-o', str(tmp / 'launcher'), str(tmp / 'launcher.c')], check=True)
        manifest = {'format': 'native-launcher-with-openjdk', 'bytecode_aot': False,
                    'runtime_jvm': True, 'entry': args.entry, 'classpath': paths,
                    'bundled_runtime': bool(args.bundle_runtime), 'inputs': digests,
                    'compatibility': 'Requires matching OS/CPU, supported class version and all dependencies.'}
        (app / 'jkoros-application.json').write_text(json.dumps(manifest, ensure_ascii=False, indent=2) + '\n')
        old = tmp / 'previous'
        if bundle.exists():
            bundle.rename(old)
        try:
            app.rename(bundle)
            os.replace(str(tmp / 'launcher'), str(output))
        except BaseException:
            if bundle.exists():
                shutil.rmtree(str(bundle))
            if old.exists():
                old.rename(bundle)
            raise
    print('OpenJDK ВыполнитьСистемнуюКоманду файл генерировать: {} (함께 переместить_ЗНАЧЕН: {})'.format(output, bundle))
