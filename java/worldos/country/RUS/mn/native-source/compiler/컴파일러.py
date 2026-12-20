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


class 컴파일오류(Exception):
    pass


class 자료읽기:
    def __init__(자신, өгөгдөл):
        자신.өгөгдөл = өгөгдөл
        자신.Байрлал = 0

    def Унших(자신, урт_утга):
        if урт_утга < 0 or 자신.Байрлал + урт_утга > len(자신.өгөгдөл):
            raise 컴파일오류('잘린 класс_утга 또는 Тушаал өгөгдөл')
        дүн = 자신.өгөгдөл[자신.Байрлал:자신.Байрлал + урт_утга]
        자신.Байрлал += урт_утга
        return дүн

    def 수(자신, формат_утга):
        return struct.unpack('>' + формат_утга, 자신.Унших(struct.calcsize('>' + формат_утга)))[0]


def 수정유티에프해독(өгөгдөл):
    # CONSTANT_Utf8은 NUL 및 UTF-16 대리쌍을 사용하는 modified UTF-8이다.
    мөр_утга_6ca8363c = өгөгдөл.replace(b'\xc0\x80', b'\x00').decode('utf-8', 'surrogatepass')
    return мөр_утга_6ca8363c.encode('utf-16-le', 'surrogatepass').decode('utf-16-le', 'surrogatepass')


class класс_утга:
    def __init__(자신, ЗАМ):
        자신.ЗАМ = ЗАМ
        Уншигч_утга = 자료읽기(ЗАМ.read_bytes())
        if Уншигч_утга.수('I') != 0xcafebabe:
            raise 컴파일오류('Java класс_утга 표식이 아님')
        Уншигч_утга.Унших(4)
        개수 = Уншигч_утга.수('H')
        자신.тогтмол_утга = [None] * 개수
        индекс = 1
        while индекс < 개수:
            종류 = Уншигч_утга.수('B')
            if 종류 == 1:
                утга = 수정유티에프해독(Уншигч_утга.Унших(Уншигч_утга.수('H')))
            elif 종류 == 3:
                утга = Уншигч_утга.수('i')
            elif 종류 == 4:
                утга = Уншигч_утга.Унших(4)
            elif 종류 in (5, 6):
                утга = Уншигч_утга.Унших(8)
            elif 종류 in (7, 8, 16):
                утга = Уншигч_утга.수('H')
            elif 종류 in (9, 10, 11, 12, 18):
                утга = (Уншигч_утга.수('H'), Уншигч_утга.수('H'))
            elif 종류 == 15:
                утга = (Уншигч_утга.수('B'), Уншигч_утга.수('H'))
            else:
                raise 컴파일오류('지원하지 않는 тогтмол_утга 종류: {}'.format(종류))
            자신.тогтмол_утга[индекс] = (종류, утга)
            индекс += 2 if 종류 in (5, 6) else 1
        자신.хандах_оролт = Уншигч_утга.수('H')
        자신.Нэр = 자신.класс_нэр(Уншигч_утга.수('H'))
        부모 = Уншигч_утга.수('H')
        if 자신.класс_нэр(부모) != 'java/lang/Object' or Уншигч_утга.수('H') != 0:
            raise 컴파일오류(자신.Нэр + ': 상속 및 인터페이스는 아직 지원하지 않음')
        자신.талбар_утга = 자신.멤버읽기(Уншигч_утга)
        자신.ФУНКЦ_утга = 자신.멤버읽기(Уншигч_утга)
        자신.속성읽기(Уншигч_утга)

    def 문자(자신, индекс):
        if 자신.тогтмол_утга[индекс][0] != 1:
            raise 컴파일오류('мөр_утга_6ca8363c тогтмол_утга формат_утга Алдаа')
        return 자신.тогтмол_утга[индекс][1]

    def класс_нэр(자신, индекс):
        return 자신.문자(자신.тогтмол_утга[индекс][1])

    def Толь_лавлах(자신, индекс):
        эзэмшигч_утга, нэр_формат = 자신.тогтмол_утга[индекс][1]
        Нэр, формат_утга = 자신.тогтмол_утга[нэр_формат][1]
        return 자신.класс_нэр(эзэмшигч_утга), 자신.문자(Нэр), 자신.문자(формат_утга)

    def 속성읽기(자신, Уншигч_утга):
        дүн = {}
        for _ in range(Уншигч_утга.수('H')):
            Нэр = 자신.문자(Уншигч_утга.수('H'))
            дүн[Нэр] = Уншигч_утга.Унших(Уншигч_утга.수('I'))
        return дүн

    def 멤버읽기(자신, Уншигч_утга):
        дүн = []
        for _ in range(Уншигч_утга.수('H')):
            хандах_оролт = Уншигч_утга.수('H')
            Нэр = 자신.문자(Уншигч_утга.수('H'))
            формат_утга = 자신.문자(Уншигч_утга.수('H'))
            дүн.append((хандах_оролт, Нэр, формат_утга, 자신.속성읽기(Уншигч_утга)))
        return дүн


def 형식읽기(мөр_утга_6ca8363c):
    дүн = []
    Байрлал = 0
    while Байрлал < len(мөр_утга_6ca8363c):
        for формат_утга in ('Ljava/lang/String;', '[I', 'I', 'Z', 'B', 'C', 'S', 'V'):
            if мөр_утга_6ca8363c.startswith(формат_утга, Байрлал):
                дүн.append(формат_утга)
                Байрлал += len(формат_утга)
                break
        else:
            raise 컴파일오류('지원하지 않는 өгөгдлийн_төрөл: ' + мөр_утга_6ca8363c)
    return дүн


def 함수형식(서술):
    인수, 반환 = 서술[1:].split(')')
    인수 = 형식읽기(인수)
    반환형 = 형식읽기(반환)
    if 'V' in 인수 or len(반환형) != 1:
        raise 컴파일오류('ФУНКЦ_утга 서술 формат_утга Алдаа: ' + 서술)
    return 인수, 반환


def тэмдэг(종류, *부분):
    ЭХ = '\x00'.join(부분).encode('utf-8')
    return 'j_{}_{}'.format(종류, hashlib.sha256(ЭХ).hexdigest()[:24])


# CPU 경계는 이 클래스와 정확한 ФУНКЦ_утга 서술에 대해서만 허용한다.
def Гүйцэтгэх_команд(인수=None):
    해석기 = argparse.ArgumentParser(description='자체 Java AOT, OpenJDK 앱 포장 또는 공식 OpenJDK эх_мод хувилбар_систем')
    해석기.add_argument('--target', choices=['linux', 'kernel', 'user', 'openjdk', 'openjdk-build'], default='linux')
    해석기.add_argument('--classpath', action='append', default=[], help='openjdk 대상의 추가 JAR/класс_утга 디렉터리')
    해석기.add_argument('--java-home', help='openjdk 앱의 хувилбар_систем JDK 또는 openjdk-build의 부트 JDK ЗАМ')
    해석기.add_argument('--bundle-runtime', help='Гүйцэтгэх_команд 파일과 함께 제공할 같은 CPU/OS용 JDK/JRE 디렉터리')
    해석기.add_argument('--cc', default='cc', help='OpenJDK програм_гишүүн/эх_мод 빌드의 C 컴파일러')
    해석기.add_argument('--cxx', help='openjdk-build의 C++ 컴파일러')
    해석기.add_argument('--jobs', type=int, default=2, help='openjdk-build의 хувилбар_систем 작업 수')
    해석기.add_argument('--openjdk-target', help='공식 OpenJDK 교차 хувилбар_систем зорилго (예: aarch64-linux-gnu)')
    해석기.add_argument('--sysroot', help='교차 хувилбар_систем 대상의 libc/헤더/сан 루트')
    해석기.add_argument('--configure-arg', action='append', default=[], help='공식 configure에 전달할 옵션; --configure-arg=--옵션 формат_утга')
    해석기.add_argument('--export', action='append', default=[], help='외부기호=класс_утга.ФУНКЦ_утга (자체 스택 ABI)')
    해석기.add_argument('--entry', help='예: 계산.Ажиллуулах (openjdk-build 이외 대상에서 필수)')
    해석기.add_argument('-o', '--output', required=True, help='Гүйцэтгэх_команд ELF/.o Хариу; openjdk-build는 전용 хувилбар_систем 디렉터리')
    해석기.add_argument('sources', nargs='+')
    인자 = 해석기.parse_args(인수)
    if 인자.target == 'openjdk-build':
        if len(인자.sources) != 1 or not 인자.java_home or 인자.entry or 인자.export or 인자.classpath or 인자.bundle_runtime:
            raise 컴파일오류('openjdk-build: OpenJDK эх_мод 디렉터리 하나와 --java-home 부트 JDK, -o хувилбар_систем 디렉터리를 지정하세요')
        from openjdk_build import build, BuildError
        try:
            build(인자.sources[0], 인자.output, 인자.java_home, 인자.jobs, 인자.openjdk_target,
                  인자.sysroot, None if 인자.cc == 'cc' else 인자.cc, 인자.cxx, 인자.configure_arg)
        except BuildError as Алдаа:
            raise 컴파일오류(str(Алдаа))
        return
    if not 인자.entry:
        해석기.error('--entry is required for this target')
    if 인자.cxx or 인자.openjdk_target or 인자.sysroot or 인자.configure_arg or 인자.jobs != 2:
        raise 컴파일오류('cxx/jobs/openjdk-target/sysroot/configure-arg 옵션은 openjdk-build зорилго 전용')
    if 인자.target == 'openjdk':
        sys.modules.setdefault('컴파일러', sys.modules[__name__])
        from 실행파일 import үүсгэх_оролт
        үүсгэх_оролт(인자)
        return
    if 인자.classpath or 인자.java_home or 인자.bundle_runtime or 인자.cc != 'cc':
        raise 컴파일오류('classpath/java-home/bundle-runtime/cc 옵션은 openjdk зорилго 전용')
    자바명령 = ['sh', str(Path(__file__).resolve().parent/'미리번역.sh'),
                '--target', 인자.target, '--entry', 인자.entry, '-o', 인자.output]
    for 지정 in 인자.export: 자바명령.extend(['--export', 지정])
    subprocess.run(자바명령+인자.sources, check=True)
    return


if __name__ == '__main__':
    try:
        Гүйцэтгэх_команд()
    except (컴파일오류, OSError, ValueError, subprocess.CalledProcessError) as Алдаа:
        print('хөрвүүлэх_эх Алдаа: ' + str(Алдаа), file=sys.stderr)
        sys.exit(1)
