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
    def __init__(자신, 자료):
        자신.자료 = 자료
        자신.Аҭагылазаашьа = 0

    def 읽기(자신, Аура):
        if Аура < 0 or 자신.Аҭагылазаашьа + Аура > len(자신.자료):
            raise 컴파일오류('잘린 클래스 또는 명령 자료')
        Алҵшәа = 자신.자료[자신.Аҭагылазаашьа:자신.Аҭагылазаашьа + Аура]
        자신.Аҭагылазаашьа += Аура
        return Алҵшәа

    def аномер(자신, 형식):
        return struct.unpack('>' + 형식, 자신.읽기(struct.calcsize('>' + 형식)))[0]


def 수정유티에프해독(자료):
    # CONSTANT_Utf8은 NUL 및 UTF-16 대리쌍을 사용하는 modified UTF-8이다.
    문자열 = 자료.replace(b'\xc0\x80', b'\x00').decode('utf-8', 'surrogatepass')
    return 문자열.encode('utf-16-le', 'surrogatepass').decode('utf-16-le', 'surrogatepass')


class 클래스:
    def __init__(자신, 경로):
        자신.경로 = 경로
        읽개 = 자료읽기(경로.read_bytes())
        if 읽개.аномер('I') != 0xcafebabe:
            raise 컴파일오류('Java 클래스 표식이 아님')
        읽개.읽기(4)
        개수 = 읽개.аномер('H')
        자신.상수 = [None] * 개수
        аиндекс = 1
        while аиндекс < 개수:
            종류 = 읽개.аномер('B')
            if 종류 == 1:
                Аҵакы = 수정유티에프해독(읽개.읽기(읽개.аномер('H')))
            elif 종류 == 3:
                Аҵакы = 읽개.аномер('i')
            elif 종류 == 4:
                Аҵакы = 읽개.읽기(4)
            elif 종류 in (5, 6):
                Аҵакы = 읽개.읽기(8)
            elif 종류 in (7, 8, 16):
                Аҵакы = 읽개.аномер('H')
            elif 종류 in (9, 10, 11, 12, 18):
                Аҵакы = (읽개.аномер('H'), 읽개.аномер('H'))
            elif 종류 == 15:
                Аҵакы = (읽개.аномер('B'), 읽개.аномер('H'))
            else:
                raise 컴파일오류('지원하지 않는 상수 종류: {}'.format(종류))
            자신.상수[аиндекс] = (종류, Аҵакы)
            аиндекс += 2 if 종류 in (5, 6) else 1
        자신.접근 = 읽개.аномер('H')
        자신.Ахьӡ = 자신.클래스명(읽개.аномер('H'))
        부모 = 읽개.аномер('H')
        if 자신.클래스명(부모) != 'java/lang/Object' or 읽개.аномер('H') != 0:
            raise 컴파일오류(자신.Ахьӡ + ': 상속 및 인터페이스는 아직 지원하지 않음')
        자신.Аҭакыра = 자신.멤버읽기(읽개)
        자신.Афункциа = 자신.멤버읽기(읽개)
        자신.속성읽기(읽개)

    def 문자(자신, аиндекс):
        if 자신.상수[аиндекс][0] != 1:
            raise 컴파일오류('문자열 상수 형식 Агха')
        return 자신.상수[аиндекс][1]

    def 클래스명(자신, аиндекс):
        return 자신.문자(자신.상수[аиндекс][1])

    def Азхьарԥш(자신, аиндекс):
        소유, 이름형식 = 자신.상수[аиндекс][1]
        Ахьӡ, 형식 = 자신.상수[이름형식][1]
        return 자신.클래스명(소유), 자신.문자(Ахьӡ), 자신.문자(형식)

    def 속성읽기(자신, 읽개):
        Алҵшәа = {}
        for _ in range(읽개.аномер('H')):
            Ахьӡ = 자신.문자(읽개.аномер('H'))
            Алҵшәа[Ахьӡ] = 읽개.읽기(읽개.аномер('I'))
        return Алҵшәа

    def 멤버읽기(자신, 읽개):
        Алҵшәа = []
        for _ in range(읽개.аномер('H')):
            접근 = 읽개.аномер('H')
            Ахьӡ = 자신.문자(읽개.аномер('H'))
            형식 = 자신.문자(읽개.аномер('H'))
            Алҵшәа.append((접근, Ахьӡ, 형식, 자신.속성읽기(읽개)))
        return Алҵшәа


def 형식읽기(문자열):
    Алҵшәа = []
    Аҭагылазаашьа = 0
    while Аҭагылазаашьа < len(문자열):
        for 형식 in ('Ljava/lang/String;', '[I', 'I', 'Z', 'B', 'C', 'S', 'V'):
            if 문자열.startswith(형식, Аҭагылазаашьа):
                Алҵшәа.append(형식)
                Аҭагылазаашьа += len(형식)
                break
        else:
            raise 컴파일오류('지원하지 않는 Адырқәа_ртип: ' + 문자열)
    return Алҵшәа


def 함수형식(서술):
    인수, 반환 = 서술[1:].split(')')
    인수 = 형식읽기(인수)
    반환형 = 형식읽기(반환)
    if 'V' in 인수 or len(반환형) != 1:
        raise 컴파일오류('Афункциа 서술 형식 Агха: ' + 서술)
    return 인수, 반환


def 기호(종류, *부분):
    Ахалагаратәи_акод = '\x00'.join(부분).encode('utf-8')
    return 'j_{}_{}'.format(종류, hashlib.sha256(Ахалагаратәи_акод).hexdigest()[:24])


# CPU 경계는 이 클래스와 정확한 Афункциа 서술에 대해서만 허용한다.
def 실행(인수=None):
    해석기 = argparse.ArgumentParser(description='자체 Java AOT, OpenJDK 앱 포장 또는 공식 OpenJDK 소스 빌드')
    해석기.add_argument('--target', choices=['linux', 'kernel', 'user', 'openjdk', 'openjdk-build'], default='linux')
    해석기.add_argument('--classpath', action='append', default=[], help='openjdk 대상의 추가 JAR/클래스 디렉터리')
    해석기.add_argument('--java-home', help='openjdk 앱의 빌드 JDK 또는 openjdk-build의 부트 JDK 경로')
    해석기.add_argument('--bundle-runtime', help='실행 파일과 함께 제공할 같은 CPU/OS용 JDK/JRE 디렉터리')
    해석기.add_argument('--cc', default='cc', help='OpenJDK 실행기/소스 빌드의 C 컴파일러')
    해석기.add_argument('--cxx', help='openjdk-build의 C++ 컴파일러')
    해석기.add_argument('--jobs', type=int, default=2, help='openjdk-build의 빌드 작업 аномер')
    해석기.add_argument('--openjdk-target', help='공식 OpenJDK 교차 빌드 Ахықәкы (예: aarch64-linux-gnu)')
    해석기.add_argument('--sysroot', help='교차 빌드 대상의 libc/헤더/Абиблиотека 루트')
    해석기.add_argument('--configure-arg', action='append', default=[], help='공식 configure에 전달할 옵션; --configure-arg=--옵션 형식')
    해석기.add_argument('--export', action='append', default=[], help='외부기호=클래스.Афункциа (자체 스택 ABI)')
    해석기.add_argument('--entry', help='예: аҳасаб.시작 (openjdk-build 이외 대상에서 필수)')
    해석기.add_argument('-o', '--output', required=True, help='실행 ELF/.o Аҭыгара; openjdk-build는 전용 빌드 디렉터리')
    해석기.add_argument('sources', nargs='+')
    인자 = 해석기.parse_args(인수)
    if 인자.target == 'openjdk-build':
        if len(인자.sources) != 1 or not 인자.java_home or 인자.entry or 인자.export or 인자.classpath or 인자.bundle_runtime:
            raise 컴파일오류('openjdk-build: OpenJDK 소스 디렉터리 하나와 --java-home 부트 JDK, -o 빌드 디렉터리를 지정하세요')
        from openjdk_build import build, BuildError
        try:
            build(인자.sources[0], 인자.output, 인자.java_home, 인자.jobs, 인자.openjdk_target,
                  인자.sysroot, None if 인자.cc == 'cc' else 인자.cc, 인자.cxx, 인자.configure_arg)
        except BuildError as Агха:
            raise 컴파일오류(str(Агха))
        return
    if not 인자.entry:
        해석기.error('--entry is required for this target')
    if 인자.cxx or 인자.openjdk_target or 인자.sysroot or 인자.configure_arg or 인자.jobs != 2:
        raise 컴파일오류('cxx/jobs/openjdk-target/sysroot/configure-arg 옵션은 openjdk-build Ахықәкы 전용')
    if 인자.target == 'openjdk':
        sys.modules.setdefault('컴파일러', sys.modules[__name__])
        from 실행파일 import 만들기
        만들기(인자)
        return
    if 인자.classpath or 인자.java_home or 인자.bundle_runtime or 인자.cc != 'cc':
        raise 컴파일오류('classpath/java-home/bundle-runtime/cc 옵션은 openjdk Ахықәкы 전용')
    자바명령 = ['sh', str(Path(__file__).resolve().parent/'미리번역.sh'),
                '--target', 인자.target, '--entry', 인자.entry, '-o', 인자.output]
    for 지정 in 인자.export: 자바명령.extend(['--export', 지정])
    subprocess.run(자바명령+인자.sources, check=True)
    return


if __name__ == '__main__':
    try:
        실행()
    except (컴파일오류, OSError, ValueError, subprocess.CalledProcessError) as Агха:
        print('컴파일 Агха: ' + str(Агха), file=sys.stderr)
        sys.exit(1)
