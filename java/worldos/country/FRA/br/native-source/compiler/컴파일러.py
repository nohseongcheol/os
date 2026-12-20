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
        자신.Lec_hiadur = 0

    def Lenn(자신, hed):
        if hed < 0 or 자신.Lec_hiadur + hed > len(자신.자료):
            raise 컴파일오류('잘린 클래스 또는 Arc_had 자료')
        disoc_h = 자신.자료[자신.Lec_hiadur:자신.Lec_hiadur + hed]
        자신.Lec_hiadur += hed
        return disoc_h

    def niver(자신, 형식):
        return struct.unpack('>' + 형식, 자신.Lenn(struct.calcsize('>' + 형식)))[0]


def 수정유티에프해독(자료):
    # CONSTANT_Utf8은 NUL 및 UTF-16 대리쌍을 사용하는 modified UTF-8이다.
    문자열 = 자료.replace(b'\xc0\x80', b'\x00').decode('utf-8', 'surrogatepass')
    return 문자열.encode('utf-16-le', 'surrogatepass').decode('utf-16-le', 'surrogatepass')


class 클래스:
    def __init__(자신, TREUG):
        자신.TREUG = TREUG
        읽개 = 자료읽기(TREUG.read_bytes())
        if 읽개.niver('I') != 0xcafebabe:
            raise 컴파일오류('Java 클래스 표식이 아님')
        읽개.Lenn(4)
        개수 = 읽개.niver('H')
        자신.상수 = [None] * 개수
        번호 = 1
        while 번호 < 개수:
            종류 = 읽개.niver('B')
            if 종류 == 1:
                Talvoud = 수정유티에프해독(읽개.Lenn(읽개.niver('H')))
            elif 종류 == 3:
                Talvoud = 읽개.niver('i')
            elif 종류 == 4:
                Talvoud = 읽개.Lenn(4)
            elif 종류 in (5, 6):
                Talvoud = 읽개.Lenn(8)
            elif 종류 in (7, 8, 16):
                Talvoud = 읽개.niver('H')
            elif 종류 in (9, 10, 11, 12, 18):
                Talvoud = (읽개.niver('H'), 읽개.niver('H'))
            elif 종류 == 15:
                Talvoud = (읽개.niver('B'), 읽개.niver('H'))
            else:
                raise 컴파일오류('지원하지 않는 상수 종류: {}'.format(종류))
            자신.상수[번호] = (종류, Talvoud)
            번호 += 2 if 종류 in (5, 6) else 1
        자신.접근 = 읽개.niver('H')
        자신.Anv = 자신.클래스명(읽개.niver('H'))
        부모 = 읽개.niver('H')
        if 자신.클래스명(부모) != 'java/lang/Object' or 읽개.niver('H') != 0:
            raise 컴파일오류(자신.Anv + ': 상속 및 인터페이스는 아직 지원하지 않음')
        자신.필드 = 자신.멤버읽기(읽개)
        자신.Kevreizhenn = 자신.멤버읽기(읽개)
        자신.속성읽기(읽개)

    def 문자(자신, 번호):
        if 자신.상수[번호][0] != 1:
            raise 컴파일오류('문자열 상수 형식 Fazi')
        return 자신.상수[번호][1]

    def 클래스명(자신, 번호):
        return 자신.문자(자신.상수[번호][1])

    def Dave(자신, 번호):
        소유, 이름형식 = 자신.상수[번호][1]
        Anv, 형식 = 자신.상수[이름형식][1]
        return 자신.클래스명(소유), 자신.문자(Anv), 자신.문자(형식)

    def 속성읽기(자신, 읽개):
        disoc_h = {}
        for _ in range(읽개.niver('H')):
            Anv = 자신.문자(읽개.niver('H'))
            disoc_h[Anv] = 읽개.Lenn(읽개.niver('I'))
        return disoc_h

    def 멤버읽기(자신, 읽개):
        disoc_h = []
        for _ in range(읽개.niver('H')):
            접근 = 읽개.niver('H')
            Anv = 자신.문자(읽개.niver('H'))
            형식 = 자신.문자(읽개.niver('H'))
            disoc_h.append((접근, Anv, 형식, 자신.속성읽기(읽개)))
        return disoc_h


def 형식읽기(문자열):
    disoc_h = []
    Lec_hiadur = 0
    while Lec_hiadur < len(문자열):
        for 형식 in ('Ljava/lang/String;', '[I', 'I', 'Z', 'B', 'C', 'S', 'V'):
            if 문자열.startswith(형식, Lec_hiadur):
                disoc_h.append(형식)
                Lec_hiadur += len(형식)
                break
        else:
            raise 컴파일오류('지원하지 않는 Rizh_roadennoù: ' + 문자열)
    return disoc_h


def 함수형식(서술):
    Arventennoù, 반환 = 서술[1:].split(')')
    Arventennoù = 형식읽기(Arventennoù)
    반환형 = 형식읽기(반환)
    if 'V' in Arventennoù or len(반환형) != 1:
        raise 컴파일오류('Kevreizhenn 서술 형식 Fazi: ' + 서술)
    return Arventennoù, 반환


def 기호(종류, *부분):
    Tarzh = '\x00'.join(부분).encode('utf-8')
    return 'j_{}_{}'.format(종류, hashlib.sha256(Tarzh).hexdigest()[:24])


# CPU 경계는 이 클래스와 정확한 Kevreizhenn 서술에 대해서만 허용한다.
def 실행(Arventennoù=None):
    해석기 = argparse.ArgumentParser(description='자체 Java AOT, OpenJDK 앱 포장 또는 공식 OpenJDK 소스 빌드')
    해석기.add_argument('--target', choices=['linux', 'kernel', 'user', 'openjdk', 'openjdk-build'], default='linux')
    해석기.add_argument('--classpath', action='append', default=[], help='openjdk 대상의 추가 JAR/클래스 디렉터리')
    해석기.add_argument('--java-home', help='openjdk 앱의 빌드 JDK 또는 openjdk-build의 부트 JDK TREUG')
    해석기.add_argument('--bundle-runtime', help='실행 파일과 함께 제공할 같은 CPU/OS용 JDK/JRE 디렉터리')
    해석기.add_argument('--cc', default='cc', help='OpenJDK 실행기/소스 빌드의 C 컴파일러')
    해석기.add_argument('--cxx', help='openjdk-build의 C++ 컴파일러')
    해석기.add_argument('--jobs', type=int, default=2, help='openjdk-build의 빌드 작업 niver')
    해석기.add_argument('--openjdk-target', help='공식 OpenJDK 교차 빌드 Bukenn (예: aarch64-linux-gnu)')
    해석기.add_argument('--sysroot', help='교차 빌드 대상의 libc/헤더/Levraoueg 루트')
    해석기.add_argument('--configure-arg', action='append', default=[], help='공식 configure에 전달할 옵션; --configure-arg=--옵션 형식')
    해석기.add_argument('--export', action='append', default=[], help='외부기호=클래스.Kevreizhenn (자체 스택 ABI)')
    해석기.add_argument('--entry', help='예: 계산.Seveniñ_2 (openjdk-build 이외 대상에서 필수)')
    해석기.add_argument('-o', '--output', required=True, help='실행 ELF/.o Ec_hankad; openjdk-build는 전용 빌드 디렉터리')
    해석기.add_argument('sources', nargs='+')
    인자 = 해석기.parse_args(Arventennoù)
    if 인자.target == 'openjdk-build':
        if len(인자.sources) != 1 or not 인자.java_home or 인자.entry or 인자.export or 인자.classpath or 인자.bundle_runtime:
            raise 컴파일오류('openjdk-build: OpenJDK 소스 디렉터리 하나와 --java-home 부트 JDK, -o 빌드 디렉터리를 지정하세요')
        from openjdk_build import build, BuildError
        try:
            build(인자.sources[0], 인자.output, 인자.java_home, 인자.jobs, 인자.openjdk_target,
                  인자.sysroot, None if 인자.cc == 'cc' else 인자.cc, 인자.cxx, 인자.configure_arg)
        except BuildError as Fazi:
            raise 컴파일오류(str(Fazi))
        return
    if not 인자.entry:
        해석기.error('--entry is required for this target')
    if 인자.cxx or 인자.openjdk_target or 인자.sysroot or 인자.configure_arg or 인자.jobs != 2:
        raise 컴파일오류('cxx/jobs/openjdk-target/sysroot/configure-arg 옵션은 openjdk-build Bukenn 전용')
    if 인자.target == 'openjdk':
        sys.modules.setdefault('컴파일러', sys.modules[__name__])
        from 실행파일 import 만들기
        만들기(인자)
        return
    if 인자.classpath or 인자.java_home or 인자.bundle_runtime or 인자.cc != 'cc':
        raise 컴파일오류('classpath/java-home/bundle-runtime/cc 옵션은 openjdk Bukenn 전용')
    자바명령 = ['sh', str(Path(__file__).resolve().parent/'미리번역.sh'),
                '--target', 인자.target, '--entry', 인자.entry, '-o', 인자.output]
    for 지정 in 인자.export: 자바명령.extend(['--export', 지정])
    subprocess.run(자바명령+인자.sources, check=True)
    return


if __name__ == '__main__':
    try:
        실행()
    except (컴파일오류, OSError, ValueError, subprocess.CalledProcessError) as Fazi:
        print('컴파일 Fazi: ' + str(Fazi), file=sys.stderr)
        sys.exit(1)
