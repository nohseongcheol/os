#!/usr/bin/env python3
"""제한형 Java의 검증된 javac 바이트코드를 x86 ELF32 네이티브 코드로 변환한다."""
import argparse
import hashlib
import json
import re
from pathlib import Path
import struct
import subprocess
import sys
import tempfile


class خطأ_الترجمة(Exception):
    pass


class يقرأ_بيانات:
    def __init__(قيمة_الكائن_ذاته, بيانات):
        قيمة_الكائن_ذاته.بيانات = بيانات
        قيمة_الكائن_ذاته.موضع = 0

    def قراءة(قيمة_الكائن_ذاته, الطُّول):
        if الطُّول < 0 or قيمة_الكائن_ذاته.موضع + الطُّول > len(قيمة_الكائن_ذاته.بيانات):
            raise خطأ_الترجمة('잘린 فئة_قيمة_55654bf1 또는 أمر بيانات')
        نتيجة = قيمة_الكائن_ذاته.بيانات[قيمة_الكائن_ذاته.موضع:قيمة_الكائن_ذاته.موضع + الطُّول]
        قيمة_الكائن_ذاته.موضع += الطُّول
        return نتيجة

    def رقم(قيمة_الكائن_ذاته, ينسق_قيمة):
        return struct.unpack('>' + ينسق_قيمة, قيمة_الكائن_ذاته.قراءة(struct.calcsize('>' + ينسق_قيمة)))[0]


def فك_ترميز_UTF8_المعدل(بيانات):
    # CONSTANT_Utf8은 NUL 및 UTF-16 대리쌍을 사용하는 modified UTF-8이다.
    سلسلة_قيمة = بيانات.replace(b'\xc0\x80', b'\x00').decode('utf-8', 'surrogatepass')
    return سلسلة_قيمة.encode('utf-16-le', 'surrogatepass').decode('utf-16-le', 'surrogatepass')


class فئة_قيمة_55654bf1:
    def __init__(قيمة_الكائن_ذاته, مسار):
        قيمة_الكائن_ذاته.مسار = مسار
        قارئ_قيمة = يقرأ_بيانات(مسار.read_bytes())
        if قارئ_قيمة.رقم('I') != 0xcafebabe:
            raise خطأ_الترجمة('Java فئة_قيمة_55654bf1 표식이 아님')
        قارئ_قيمة.قراءة(4)
        عدد_العناصر = قارئ_قيمة.رقم('H')
        قيمة_الكائن_ذاته.ثابت_قيمة = [None] * عدد_العناصر
        فهرس = 1
        while فهرس < عدد_العناصر:
            قيمة_النوع = قارئ_قيمة.رقم('B')
            if قيمة_النوع == 1:
                قيمة = فك_ترميز_UTF8_المعدل(قارئ_قيمة.قراءة(قارئ_قيمة.رقم('H')))
            elif قيمة_النوع == 3:
                قيمة = قارئ_قيمة.رقم('i')
            elif قيمة_النوع == 4:
                قيمة = قارئ_قيمة.قراءة(4)
            elif قيمة_النوع in (5, 6):
                قيمة = قارئ_قيمة.قراءة(8)
            elif قيمة_النوع in (7, 8, 16):
                قيمة = قارئ_قيمة.رقم('H')
            elif قيمة_النوع in (9, 10, 11, 12, 18):
                قيمة = (قارئ_قيمة.رقم('H'), قارئ_قيمة.رقم('H'))
            elif قيمة_النوع == 15:
                قيمة = (قارئ_قيمة.رقم('B'), قارئ_قيمة.رقم('H'))
            else:
                raise خطأ_الترجمة('지원하지 않는 ثابت_قيمة قيمة_النوع: {}'.format(قيمة_النوع))
            قيمة_الكائن_ذاته.ثابت_قيمة[فهرس] = (قيمة_النوع, قيمة)
            فهرس += 2 if قيمة_النوع in (5, 6) else 1
        قيمة_الكائن_ذاته.يصل_إدخال = قارئ_قيمة.رقم('H')
        قيمة_الكائن_ذاته.اسم = قيمة_الكائن_ذاته.اسم_الفئة(قارئ_قيمة.رقم('H'))
        أصل_قيمة = قارئ_قيمة.رقم('H')
        if قيمة_الكائن_ذاته.اسم_الفئة(أصل_قيمة) != 'java/lang/Object' or قارئ_قيمة.رقم('H') != 0:
            raise خطأ_الترجمة(قيمة_الكائن_ذاته.اسم + ': 상속 및 인터페이스는 아직 지원하지 않음')
        قيمة_الكائن_ذاته.قيمة_الحقل = قيمة_الكائن_ذاته.قراءة_الأعضاء(قارئ_قيمة)
        قيمة_الكائن_ذاته.دالة_قيمة = قيمة_الكائن_ذاته.قراءة_الأعضاء(قارئ_قيمة)
        قيمة_الكائن_ذاته.يقرأ_السمات(قارئ_قيمة)

    def المحارف(قيمة_الكائن_ذاته, فهرس):
        if قيمة_الكائن_ذاته.ثابت_قيمة[فهرس][0] != 1:
            raise خطأ_الترجمة('سلسلة_قيمة ثابت_قيمة ينسق_قيمة خطأ')
        return قيمة_الكائن_ذاته.ثابت_قيمة[فهرس][1]

    def اسم_الفئة(قيمة_الكائن_ذاته, فهرس):
        return قيمة_الكائن_ذاته.المحارف(قيمة_الكائن_ذاته.ثابت_قيمة[فهرس][1])

    def مرجع(قيمة_الكائن_ذاته, فهرس):
        مالك_قيمة, اسم_ينسق = قيمة_الكائن_ذاته.ثابت_قيمة[فهرس][1]
        اسم, ينسق_قيمة = قيمة_الكائن_ذاته.ثابت_قيمة[اسم_ينسق][1]
        return قيمة_الكائن_ذاته.اسم_الفئة(مالك_قيمة), قيمة_الكائن_ذاته.المحارف(اسم), قيمة_الكائن_ذاته.المحارف(ينسق_قيمة)

    def يقرأ_السمات(قيمة_الكائن_ذاته, قارئ_قيمة):
        نتيجة = {}
        for _ in range(قارئ_قيمة.رقم('H')):
            اسم = قيمة_الكائن_ذاته.المحارف(قارئ_قيمة.رقم('H'))
            نتيجة[اسم] = قارئ_قيمة.قراءة(قارئ_قيمة.رقم('I'))
        return نتيجة

    def قراءة_الأعضاء(قيمة_الكائن_ذاته, قارئ_قيمة):
        نتيجة = []
        for _ in range(قارئ_قيمة.رقم('H')):
            يصل_إدخال = قارئ_قيمة.رقم('H')
            اسم = قيمة_الكائن_ذاته.المحارف(قارئ_قيمة.رقم('H'))
            ينسق_قيمة = قيمة_الكائن_ذاته.المحارف(قارئ_قيمة.رقم('H'))
            نتيجة.append((يصل_إدخال, اسم, ينسق_قيمة, قيمة_الكائن_ذاته.يقرأ_السمات(قارئ_قيمة)))
        return نتيجة


def تحليل_الأنواع(سلسلة_قيمة):
    نتيجة = []
    موضع = 0
    while موضع < len(سلسلة_قيمة):
        for ينسق_قيمة in ('Ljava/lang/String;', '[I', 'I', 'Z', 'B', 'C', 'S', 'V'):
            if سلسلة_قيمة.startswith(ينسق_قيمة, موضع):
                نتيجة.append(ينسق_قيمة)
                موضع += len(ينسق_قيمة)
                break
        else:
            raise خطأ_الترجمة('지원하지 않는 نوع_البيانات: ' + سلسلة_قيمة)
    return نتيجة


def واصف_الطريقة(قيمة_الوصف):
    وسائط, إرجاع_مقياس = قيمة_الوصف[1:].split(')')
    وسائط = تحليل_الأنواع(وسائط)
    إرجاع_نوع = تحليل_الأنواع(إرجاع_مقياس)
    if 'V' in وسائط or len(إرجاع_نوع) != 1:
        raise خطأ_الترجمة('دالة_قيمة قيمة_الوصف ينسق_قيمة خطأ: ' + قيمة_الوصف)
    return وسائط, إرجاع_مقياس


def رمز(قيمة_النوع, *قيمة_الجزء_الفرعي):
    مصدر = '\x00'.join(قيمة_الجزء_الفرعي).encode('utf-8')
    return 'j_{}_{}'.format(قيمة_النوع, hashlib.sha256(مصدر).hexdigest()[:24])


# CPU 경계는 이 클래스와 정확한 دالة_قيمة 서술에 대해서만 허용한다.
def ينفذ_أمر(وسائط=None):
    المحلل_48ee4b1b = argparse.ArgumentParser(description='ذاتي Java AOT, OpenJDK 앱 포장 또는 공식 OpenJDK مصدر_شجرة بنية_نظام')
    المحلل_48ee4b1b.add_argument('--target', choices=['linux', 'kernel', 'user', 'openjdk', 'openjdk-build'], default='linux')
    المحلل_48ee4b1b.add_argument('--classpath', action='append', default=[], help='openjdk 대상의 إلحاق_إدخال JAR/فئة_قيمة_55654bf1 디렉터리')
    المحلل_48ee4b1b.add_argument('--java-home', help='openjdk 앱의 بنية_نظام JDK 또는 openjdk-build의 부트 JDK مسار')
    المحلل_48ee4b1b.add_argument('--bundle-runtime', help='ينفذ_أمر 파일과 함께 제공할 같은 CPU/OS용 JDK/JRE 디렉터리')
    المحلل_48ee4b1b.add_argument('--cc', default='cc', help='OpenJDK تطبيق_مشغّل/مصدر_شجرة 빌드의 C محول_برمجي')
    المحلل_48ee4b1b.add_argument('--cxx', help='openjdk-build의 C++ محول_برمجي')
    المحلل_48ee4b1b.add_argument('--jobs', type=int, default=2, help='openjdk-build의 بنية_نظام تنفيذ_المهمة رقم')
    المحلل_48ee4b1b.add_argument('--openjdk-target', help='공식 OpenJDK 교차 بنية_نظام الهدف (예: aarch64-linux-gnu)')
    المحلل_48ee4b1b.add_argument('--sysroot', help='교차 بنية_نظام 대상의 libc/헤더/مكتبة 루트')
    المحلل_48ee4b1b.add_argument('--configure-arg', action='append', default=[], help='공식 configure에 전달할 옵션; --configure-arg=--옵션 ينسق_قيمة')
    المحلل_48ee4b1b.add_argument('--export', action='append', default=[], help='외부기호=فئة_قيمة_55654bf1.دالة_قيمة (ذاتي مُعامل_رمز ABI)')
    المحلل_48ee4b1b.add_argument('--entry', help='예: عملية_الحساب.تشغيل (openjdk-build 이외 대상에서 إلزامي)')
    المحلل_48ee4b1b.add_argument('-o', '--output', required=True, help='ينفذ_أمر ELF/.o مخرجات; openjdk-build는 전용 بنية_نظام 디렉터리')
    المحلل_48ee4b1b.add_argument('sources', nargs='+')
    معلمة_وسيطة = المحلل_48ee4b1b.parse_args(وسائط)
    if معلمة_وسيطة.target == 'openjdk-build':
        if len(معلمة_وسيطة.sources) != 1 or not معلمة_وسيطة.java_home or معلمة_وسيطة.entry or معلمة_وسيطة.export or معلمة_وسيطة.classpath or معلمة_وسيطة.bundle_runtime:
            raise خطأ_الترجمة('openjdk-build: OpenJDK مصدر_شجرة 디렉터리 하나와 --java-home 부트 JDK, -o بنية_نظام 디렉터리를 지정하세요')
        from openjdk_build import build, BuildError
        try:
            build(معلمة_وسيطة.sources[0], معلمة_وسيطة.output, معلمة_وسيطة.java_home, معلمة_وسيطة.jobs, معلمة_وسيطة.openjdk_target,
                  معلمة_وسيطة.sysroot, None if معلمة_وسيطة.cc == 'cc' else معلمة_وسيطة.cc, معلمة_وسيطة.cxx, معلمة_وسيطة.configure_arg)
        except BuildError as خطأ:
            raise خطأ_الترجمة(str(خطأ))
        return
    if not معلمة_وسيطة.entry:
        المحلل_48ee4b1b.error('--entry is required for this target')
    if معلمة_وسيطة.cxx or معلمة_وسيطة.openjdk_target or معلمة_وسيطة.sysroot or معلمة_وسيطة.configure_arg or معلمة_وسيطة.jobs != 2:
        raise خطأ_الترجمة('cxx/jobs/openjdk-target/sysroot/configure-arg 옵션은 openjdk-build الهدف 전용')
    if معلمة_وسيطة.target == 'openjdk':
        sys.modules.setdefault('محول_برمجي', sys.modules[__name__])
        from الملف_التنفيذي import فتح_إدخال
        فتح_إدخال(معلمة_وسيطة)
        return
    if معلمة_وسيطة.classpath or معلمة_وسيطة.java_home or معلمة_وسيطة.bundle_runtime or معلمة_وسيطة.cc != 'cc':
        raise خطأ_الترجمة('classpath/java-home/bundle-runtime/cc 옵션은 openjdk الهدف 전용')
    أمر_جافا = ['sh', str(Path(__file__).resolve().parent/'الترجمة_المسبقة.sh'),
                '--target', معلمة_وسيطة.target, '--entry', معلمة_وسيطة.entry, '-o', معلمة_وسيطة.output]
    for تعيين_قيمة in معلمة_وسيطة.export: أمر_جافا.extend(['--export', تعيين_قيمة])
    subprocess.run(أمر_جافا+معلمة_وسيطة.sources, check=True)
    return


if __name__ == '__main__':
    try:
        ينفذ_أمر()
    except (خطأ_الترجمة, OSError, ValueError, subprocess.CalledProcessError) as خطأ:
        print('يحول_برمجياً_مصدر خطأ: ' + str(خطأ), file=sys.stderr)
        sys.exit(1)
