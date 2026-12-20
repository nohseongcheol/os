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
        자신.plak = 0

    def Lêze(자신, lingtemaat):
        if lingtemaat < 0 or 자신.plak + lingtemaat > len(자신.자료):
            raise 컴파일오류('잘린 클래스 또는 Kommando 자료')
        ôfrin = 자신.자료[자신.plak:자신.plak + lingtemaat]
        자신.plak += lingtemaat
        return ôfrin

    def nûmer(자신, Opmaak):
        return struct.unpack('>' + Opmaak, 자신.Lêze(struct.calcsize('>' + Opmaak)))[0]


def 수정유티에프해독(자료):
    # CONSTANT_Utf8은 NUL 및 UTF-16 대리쌍을 사용하는 modified UTF-8이다.
    문자열 = 자료.replace(b'\xc0\x80', b'\x00').decode('utf-8', 'surrogatepass')
    return 문자열.encode('utf-16-le', 'surrogatepass').decode('utf-16-le', 'surrogatepass')


class 클래스:
    def __init__(자신, 경로):
        자신.경로 = 경로
        읽개 = 자료읽기(경로.read_bytes())
        if 읽개.nûmer('I') != 0xcafebabe:
            raise 컴파일오류('Java 클래스 표식이 아님')
        읽개.Lêze(4)
        개수 = 읽개.nûmer('H')
        자신.상수 = [None] * 개수
        번호 = 1
        while 번호 < 개수:
            종류 = 읽개.nûmer('B')
            if 종류 == 1:
                Wearde = 수정유티에프해독(읽개.Lêze(읽개.nûmer('H')))
            elif 종류 == 3:
                Wearde = 읽개.nûmer('i')
            elif 종류 == 4:
                Wearde = 읽개.Lêze(4)
            elif 종류 in (5, 6):
                Wearde = 읽개.Lêze(8)
            elif 종류 in (7, 8, 16):
                Wearde = 읽개.nûmer('H')
            elif 종류 in (9, 10, 11, 12, 18):
                Wearde = (읽개.nûmer('H'), 읽개.nûmer('H'))
            elif 종류 == 15:
                Wearde = (읽개.nûmer('B'), 읽개.nûmer('H'))
            else:
                raise 컴파일오류('지원하지 않는 상수 종류: {}'.format(종류))
            자신.상수[번호] = (종류, Wearde)
            번호 += 2 if 종류 in (5, 6) else 1
        자신.접근 = 읽개.nûmer('H')
        자신.Namme = 자신.클래스명(읽개.nûmer('H'))
        부모 = 읽개.nûmer('H')
        if 자신.클래스명(부모) != 'java/lang/Object' or 읽개.nûmer('H') != 0:
            raise 컴파일오류(자신.Namme + ': 상속 및 인터페이스는 아직 지원하지 않음')
        자신.Fjild = 자신.멤버읽기(읽개)
        자신.Funksje = 자신.멤버읽기(읽개)
        자신.속성읽기(읽개)

    def 문자(자신, 번호):
        if 자신.상수[번호][0] != 1:
            raise 컴파일오류('문자열 상수 Opmaak Flater')
        return 자신.상수[번호][1]

    def 클래스명(자신, 번호):
        return 자신.문자(자신.상수[번호][1])

    def Ferwizing(자신, 번호):
        소유, 이름형식 = 자신.상수[번호][1]
        Namme, Opmaak = 자신.상수[이름형식][1]
        return 자신.클래스명(소유), 자신.문자(Namme), 자신.문자(Opmaak)

    def 속성읽기(자신, 읽개):
        ôfrin = {}
        for _ in range(읽개.nûmer('H')):
            Namme = 자신.문자(읽개.nûmer('H'))
            ôfrin[Namme] = 읽개.Lêze(읽개.nûmer('I'))
        return ôfrin

    def 멤버읽기(자신, 읽개):
        ôfrin = []
        for _ in range(읽개.nûmer('H')):
            접근 = 읽개.nûmer('H')
            Namme = 자신.문자(읽개.nûmer('H'))
            Opmaak = 자신.문자(읽개.nûmer('H'))
            ôfrin.append((접근, Namme, Opmaak, 자신.속성읽기(읽개)))
        return ôfrin


def 형식읽기(문자열):
    ôfrin = []
    plak = 0
    while plak < len(문자열):
        for Opmaak in ('Ljava/lang/String;', '[I', 'I', 'Z', 'B', 'C', 'S', 'V'):
            if 문자열.startswith(Opmaak, plak):
                ôfrin.append(Opmaak)
                plak += len(Opmaak)
                break
        else:
            raise 컴파일오류('지원하지 않는 Gegevens_type: ' + 문자열)
    return ôfrin


def 함수형식(서술):
    Arguminten, 반환 = 서술[1:].split(')')
    Arguminten = 형식읽기(Arguminten)
    반환형 = 형식읽기(반환)
    if 'V' in Arguminten or len(반환형) != 1:
        raise 컴파일오류('Funksje 서술 Opmaak Flater: ' + 서술)
    return Arguminten, 반환


def teken(종류, *부분):
    Boarne_koade = '\x00'.join(부분).encode('utf-8')
    return 'j_{}_{}'.format(종류, hashlib.sha256(Boarne_koade).hexdigest()[:24])


# CPU 경계는 이 클래스와 정확한 Funksje 서술에 대해서만 허용한다.
def 실행(Arguminten=None):
    해석기 = argparse.ArgumentParser(description='자체 Java AOT, OpenJDK 앱 포장 또는 공식 OpenJDK 소스 빌드')
    해석기.add_argument('--target', choices=['linux', 'kernel', 'user', 'openjdk', 'openjdk-build'], default='linux')
    해석기.add_argument('--classpath', action='append', default=[], help='openjdk 대상의 추가 JAR/클래스 디렉터리')
    해석기.add_argument('--java-home', help='openjdk 앱의 빌드 JDK 또는 openjdk-build의 부트 JDK 경로')
    해석기.add_argument('--bundle-runtime', help='실행 파일과 함께 제공할 같은 CPU/OS용 JDK/JRE 디렉터리')
    해석기.add_argument('--cc', default='cc', help='OpenJDK 실행기/소스 빌드의 C 컴파일러')
    해석기.add_argument('--cxx', help='openjdk-build의 C++ 컴파일러')
    해석기.add_argument('--jobs', type=int, default=2, help='openjdk-build의 빌드 작업 nûmer')
    해석기.add_argument('--openjdk-target', help='공식 OpenJDK 교차 빌드 Doel (예: aarch64-linux-gnu)')
    해석기.add_argument('--sysroot', help='교차 빌드 대상의 libc/헤더/Biblioteek 루트')
    해석기.add_argument('--configure-arg', action='append', default=[], help='공식 configure에 전달할 옵션; --configure-arg=--옵션 Opmaak')
    해석기.add_argument('--export', action='append', default=[], help='외부기호=클래스.Funksje (자체 스택 ABI)')
    해석기.add_argument('--entry', help='예: 계산.Start (openjdk-build 이외 대상에서 필수)')
    해석기.add_argument('-o', '--output', required=True, help='실행 ELF/.o Utkomst; openjdk-build는 전용 빌드 디렉터리')
    해석기.add_argument('sources', nargs='+')
    인자 = 해석기.parse_args(Arguminten)
    if 인자.target == 'openjdk-build':
        if len(인자.sources) != 1 or not 인자.java_home or 인자.entry or 인자.export or 인자.classpath or 인자.bundle_runtime:
            raise 컴파일오류('openjdk-build: OpenJDK 소스 디렉터리 하나와 --java-home 부트 JDK, -o 빌드 디렉터리를 지정하세요')
        from openjdk_build import build, BuildError
        try:
            build(인자.sources[0], 인자.output, 인자.java_home, 인자.jobs, 인자.openjdk_target,
                  인자.sysroot, None if 인자.cc == 'cc' else 인자.cc, 인자.cxx, 인자.configure_arg)
        except BuildError as Flater:
            raise 컴파일오류(str(Flater))
        return
    if not 인자.entry:
        해석기.error('--entry is required for this target')
    if 인자.cxx or 인자.openjdk_target or 인자.sysroot or 인자.configure_arg or 인자.jobs != 2:
        raise 컴파일오류('cxx/jobs/openjdk-target/sysroot/configure-arg 옵션은 openjdk-build Doel 전용')
    if 인자.target == 'openjdk':
        sys.modules.setdefault('컴파일러', sys.modules[__name__])
        from 실행파일 import 만들기
        만들기(인자)
        return
    if 인자.classpath or 인자.java_home or 인자.bundle_runtime or 인자.cc != 'cc':
        raise 컴파일오류('classpath/java-home/bundle-runtime/cc 옵션은 openjdk Doel 전용')
    자바명령 = ['sh', str(Path(__file__).resolve().parent/'미리번역.sh'),
                '--target', 인자.target, '--entry', 인자.entry, '-o', 인자.output]
    for 지정 in 인자.export: 자바명령.extend(['--export', 지정])
    subprocess.run(자바명령+인자.sources, check=True)
    return


if __name__ == '__main__':
    try:
        실행()
    except (컴파일오류, OSError, ValueError, subprocess.CalledProcessError) as Flater:
        print('컴파일 Flater: ' + str(Flater), file=sys.stderr)
        sys.exit(1)
