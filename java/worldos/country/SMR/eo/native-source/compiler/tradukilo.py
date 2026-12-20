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
    def __init__(자신, datumo):
        자신.datumo = datumo
        자신.pozicio = 0

    def Lego(자신, longo):
        if longo < 0 or 자신.pozicio + longo > len(자신.datumo):
            raise 컴파일오류('잘린 클래스 또는 Komando datumo')
        rezulto = 자신.datumo[자신.pozicio:자신.pozicio + longo]
        자신.pozicio += longo
        return rezulto

    def nombro(자신, 형식):
        return struct.unpack('>' + 형식, 자신.Lego(struct.calcsize('>' + 형식)))[0]


def 수정유티에프해독(datumo):
    # CONSTANT_Utf8은 NUL 및 UTF-16 대리쌍을 사용하는 modified UTF-8이다.
    signoĉeno = datumo.replace(b'\xc0\x80', b'\x00').decode('utf-8', 'surrogatepass')
    return signoĉeno.encode('utf-16-le', 'surrogatepass').decode('utf-16-le', 'surrogatepass')


class 클래스:
    def __init__(자신, Vojo):
        자신.Vojo = Vojo
        읽개 = 자료읽기(Vojo.read_bytes())
        if 읽개.nombro('I') != 0xcafebabe:
            raise 컴파일오류('Java 클래스 표식이 아님')
        읽개.Lego(4)
        개수 = 읽개.nombro('H')
        자신.konstanto = [None] * 개수
        indekso = 1
        while indekso < 개수:
            종류 = 읽개.nombro('B')
            if 종류 == 1:
                Valoro = 수정유티에프해독(읽개.Lego(읽개.nombro('H')))
            elif 종류 == 3:
                Valoro = 읽개.nombro('i')
            elif 종류 == 4:
                Valoro = 읽개.Lego(4)
            elif 종류 in (5, 6):
                Valoro = 읽개.Lego(8)
            elif 종류 in (7, 8, 16):
                Valoro = 읽개.nombro('H')
            elif 종류 in (9, 10, 11, 12, 18):
                Valoro = (읽개.nombro('H'), 읽개.nombro('H'))
            elif 종류 == 15:
                Valoro = (읽개.nombro('B'), 읽개.nombro('H'))
            else:
                raise 컴파일오류('지원하지 않는 konstanto 종류: {}'.format(종류))
            자신.konstanto[indekso] = (종류, Valoro)
            indekso += 2 if 종류 in (5, 6) else 1
        자신.접근 = 읽개.nombro('H')
        자신.Nomo = 자신.클래스명(읽개.nombro('H'))
        부모 = 읽개.nombro('H')
        if 자신.클래스명(부모) != 'java/lang/Object' or 읽개.nombro('H') != 0:
            raise 컴파일오류(자신.Nomo + ': 상속 및 인터페이스는 아직 지원하지 않음')
        자신.Kampo = 자신.멤버읽기(읽개)
        자신.funkcio = 자신.멤버읽기(읽개)
        자신.속성읽기(읽개)

    def 문자(자신, indekso):
        if 자신.konstanto[indekso][0] != 1:
            raise 컴파일오류('signoĉeno konstanto 형식 eraro')
        return 자신.konstanto[indekso][1]

    def 클래스명(자신, indekso):
        return 자신.문자(자신.konstanto[indekso][1])

    def Referenco(자신, indekso):
        소유, 이름형식 = 자신.konstanto[indekso][1]
        Nomo, 형식 = 자신.konstanto[이름형식][1]
        return 자신.클래스명(소유), 자신.문자(Nomo), 자신.문자(형식)

    def 속성읽기(자신, 읽개):
        rezulto = {}
        for _ in range(읽개.nombro('H')):
            Nomo = 자신.문자(읽개.nombro('H'))
            rezulto[Nomo] = 읽개.Lego(읽개.nombro('I'))
        return rezulto

    def 멤버읽기(자신, 읽개):
        rezulto = []
        for _ in range(읽개.nombro('H')):
            접근 = 읽개.nombro('H')
            Nomo = 자신.문자(읽개.nombro('H'))
            형식 = 자신.문자(읽개.nombro('H'))
            rezulto.append((접근, Nomo, 형식, 자신.속성읽기(읽개)))
        return rezulto


def 형식읽기(signoĉeno):
    rezulto = []
    pozicio = 0
    while pozicio < len(signoĉeno):
        for 형식 in ('Ljava/lang/String;', '[I', 'I', 'Z', 'B', 'C', 'S', 'V'):
            if signoĉeno.startswith(형식, pozicio):
                rezulto.append(형식)
                pozicio += len(형식)
                break
        else:
            raise 컴파일오류('지원하지 않는 Tipo_de_datumoj: ' + signoĉeno)
    return rezulto


def 함수형식(서술):
    Argumentoj, 반환 = 서술[1:].split(')')
    Argumentoj = 형식읽기(Argumentoj)
    반환형 = 형식읽기(반환)
    if 'V' in Argumentoj or len(반환형) != 1:
        raise 컴파일오류('funkcio 서술 형식 eraro: ' + 서술)
    return Argumentoj, 반환


def simbolo(종류, *부분):
    FONTO = '\x00'.join(부분).encode('utf-8')
    return 'j_{}_{}'.format(종류, hashlib.sha256(FONTO).hexdigest()[:24])


# CPU 경계는 이 클래스와 정확한 funkcio 서술에 대해서만 허용한다.
def 실행(Argumentoj=None):
    해석기 = argparse.ArgumentParser(description='자체 Java AOT, OpenJDK 앱 포장 또는 공식 OpenJDK 소스 빌드')
    해석기.add_argument('--target', choices=['linux', 'kernel', 'user', 'openjdk', 'openjdk-build'], default='linux')
    해석기.add_argument('--classpath', action='append', default=[], help='openjdk 대상의 추가 JAR/클래스 디렉터리')
    해석기.add_argument('--java-home', help='openjdk 앱의 빌드 JDK 또는 openjdk-build의 부트 JDK Vojo')
    해석기.add_argument('--bundle-runtime', help='실행 파일과 함께 제공할 같은 CPU/OS용 JDK/JRE 디렉터리')
    해석기.add_argument('--cc', default='cc', help='OpenJDK 실행기/소스 빌드의 C tradukilo')
    해석기.add_argument('--cxx', help='openjdk-build의 C++ tradukilo')
    해석기.add_argument('--jobs', type=int, default=2, help='openjdk-build의 빌드 작업 nombro')
    해석기.add_argument('--openjdk-target', help='공식 OpenJDK 교차 빌드 Celo (예: aarch64-linux-gnu)')
    해석기.add_argument('--sysroot', help='교차 빌드 대상의 libc/헤더/Biblioteko 루트')
    해석기.add_argument('--configure-arg', action='append', default=[], help='공식 configure에 전달할 옵션; --configure-arg=--옵션 형식')
    해석기.add_argument('--export', action='append', default=[], help='외부기호=클래스.funkcio (자체 스택 ABI)')
    해석기.add_argument('--entry', help='예: kalkulado.Ruli (openjdk-build 이외 대상에서 필수)')
    해석기.add_argument('-o', '--output', required=True, help='실행 ELF/.o Eligo; openjdk-build는 전용 빌드 디렉터리')
    해석기.add_argument('sources', nargs='+')
    인자 = 해석기.parse_args(Argumentoj)
    if 인자.target == 'openjdk-build':
        if len(인자.sources) != 1 or not 인자.java_home or 인자.entry or 인자.export or 인자.classpath or 인자.bundle_runtime:
            raise 컴파일오류('openjdk-build: OpenJDK 소스 디렉터리 하나와 --java-home 부트 JDK, -o 빌드 디렉터리를 지정하세요')
        from openjdk_build import build, BuildError
        try:
            build(인자.sources[0], 인자.output, 인자.java_home, 인자.jobs, 인자.openjdk_target,
                  인자.sysroot, None if 인자.cc == 'cc' else 인자.cc, 인자.cxx, 인자.configure_arg)
        except BuildError as eraro:
            raise 컴파일오류(str(eraro))
        return
    if not 인자.entry:
        해석기.error('--entry is required for this target')
    if 인자.cxx or 인자.openjdk_target or 인자.sysroot or 인자.configure_arg or 인자.jobs != 2:
        raise 컴파일오류('cxx/jobs/openjdk-target/sysroot/configure-arg 옵션은 openjdk-build Celo 전용')
    if 인자.target == 'openjdk':
        sys.modules.setdefault('tradukilo', sys.modules[__name__])
        from 실행파일 import 만들기
        만들기(인자)
        return
    if 인자.classpath or 인자.java_home or 인자.bundle_runtime or 인자.cc != 'cc':
        raise 컴파일오류('classpath/java-home/bundle-runtime/cc 옵션은 openjdk Celo 전용')
    자바명령 = ['sh', str(Path(__file__).resolve().parent/'미리번역.sh'),
                '--target', 인자.target, '--entry', 인자.entry, '-o', 인자.output]
    for 지정 in 인자.export: 자바명령.extend(['--export', 지정])
    subprocess.run(자바명령+인자.sources, check=True)
    return


if __name__ == '__main__':
    try:
        실행()
    except (컴파일오류, OSError, ValueError, subprocess.CalledProcessError) as eraro:
        print('컴파일 eraro: ' + str(eraro), file=sys.stderr)
        sys.exit(1)
