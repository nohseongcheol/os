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
    def __init__(자신, data):
        자신.data = data
        자신.Boemo = 0

    def Bala(자신, botelele_boleng):
        if botelele_boleng < 0 or 자신.Boemo + botelele_boleng > len(자신.data):
            raise 컴파일오류('잘린 legoro_boleng_55654bf1 또는 Taelo data')
        결과 = 자신.data[자신.Boemo:자신.Boemo + botelele_boleng]
        자신.Boemo += botelele_boleng
        return 결과

    def 수(자신, fomete_boleng):
        return struct.unpack('>' + fomete_boleng, 자신.Bala(struct.calcsize('>' + fomete_boleng)))[0]


def 수정유티에프해독(data):
    # CONSTANT_Utf8은 NUL 및 UTF-16 대리쌍을 사용하는 modified UTF-8이다.
    molokoloko_boleng = data.replace(b'\xc0\x80', b'\x00').decode('utf-8', 'surrogatepass')
    return molokoloko_boleng.encode('utf-16-le', 'surrogatepass').decode('utf-16-le', 'surrogatepass')


class legoro_boleng_55654bf1:
    def __init__(자신, Tsejana):
        자신.Tsejana = Tsejana
        mmadi_boleng = 자료읽기(Tsejana.read_bytes())
        if mmadi_boleng.수('I') != 0xcafebabe:
            raise 컴파일오류('Java legoro_boleng_55654bf1 표식이 아님')
        mmadi_boleng.Bala(4)
        개수 = mmadi_boleng.수('H')
        자신.ya_go_se_fetoge_boleng = [None] * 개수
        lokela = 1
        while lokela < 개수:
            종류 = mmadi_boleng.수('B')
            if 종류 == 1:
                boleng = 수정유티에프해독(mmadi_boleng.Bala(mmadi_boleng.수('H')))
            elif 종류 == 3:
                boleng = mmadi_boleng.수('i')
            elif 종류 == 4:
                boleng = mmadi_boleng.Bala(4)
            elif 종류 in (5, 6):
                boleng = mmadi_boleng.Bala(8)
            elif 종류 in (7, 8, 16):
                boleng = mmadi_boleng.수('H')
            elif 종류 in (9, 10, 11, 12, 18):
                boleng = (mmadi_boleng.수('H'), mmadi_boleng.수('H'))
            elif 종류 == 15:
                boleng = (mmadi_boleng.수('B'), mmadi_boleng.수('H'))
            else:
                raise 컴파일오류('지원하지 않는 ya_go_se_fetoge_boleng 종류: {}'.format(종류))
            자신.ya_go_se_fetoge_boleng[lokela] = (종류, boleng)
            lokela += 2 if 종류 in (5, 6) else 1
        자신.fihlelela_go_tsenya_tshedimošo = mmadi_boleng.수('H')
        자신.Leina = 자신.legoro_leina(mmadi_boleng.수('H'))
        부모 = mmadi_boleng.수('H')
        if 자신.legoro_leina(부모) != 'java/lang/Object' or mmadi_boleng.수('H') != 0:
            raise 컴파일오류(자신.Leina + ': 상속 및 인터페이스는 아직 지원하지 않음')
        자신.lefelwana_boleng = 자신.멤버읽기(mmadi_boleng)
        자신.TIRO_boleng = 자신.멤버읽기(mmadi_boleng)
        자신.속성읽기(mmadi_boleng)

    def 문자(자신, lokela):
        if 자신.ya_go_se_fetoge_boleng[lokela][0] != 1:
            raise 컴파일오류('molokoloko_boleng ya_go_se_fetoge_boleng fomete_boleng Phošo')
        return 자신.ya_go_se_fetoge_boleng[lokela][1]

    def legoro_leina(자신, lokela):
        return 자신.문자(자신.ya_go_se_fetoge_boleng[lokela][1])

    def Dipadišo(자신, lokela):
        mong_boleng, leina_fomete = 자신.ya_go_se_fetoge_boleng[lokela][1]
        Leina, fomete_boleng = 자신.ya_go_se_fetoge_boleng[leina_fomete][1]
        return 자신.legoro_leina(mong_boleng), 자신.문자(Leina), 자신.문자(fomete_boleng)

    def 속성읽기(자신, mmadi_boleng):
        결과 = {}
        for _ in range(mmadi_boleng.수('H')):
            Leina = 자신.문자(mmadi_boleng.수('H'))
            결과[Leina] = mmadi_boleng.Bala(mmadi_boleng.수('I'))
        return 결과

    def 멤버읽기(자신, mmadi_boleng):
        결과 = []
        for _ in range(mmadi_boleng.수('H')):
            fihlelela_go_tsenya_tshedimošo = mmadi_boleng.수('H')
            Leina = 자신.문자(mmadi_boleng.수('H'))
            fomete_boleng = 자신.문자(mmadi_boleng.수('H'))
            결과.append((fihlelela_go_tsenya_tshedimošo, Leina, fomete_boleng, 자신.속성읽기(mmadi_boleng)))
        return 결과


def 형식읽기(molokoloko_boleng):
    결과 = []
    Boemo = 0
    while Boemo < len(molokoloko_boleng):
        for fomete_boleng in ('Ljava/lang/String;', '[I', 'I', 'Z', 'B', 'C', 'S', 'V'):
            if molokoloko_boleng.startswith(fomete_boleng, Boemo):
                결과.append(fomete_boleng)
                Boemo += len(fomete_boleng)
                break
        else:
            raise 컴파일오류('지원하지 않는 mohuta_wa_data: ' + molokoloko_boleng)
    return 결과


def 함수형식(서술):
    인수, 반환 = 서술[1:].split(')')
    인수 = 형식읽기(인수)
    반환형 = 형식읽기(반환)
    if 'V' in 인수 or len(반환형) != 1:
        raise 컴파일오류('TIRO_boleng 서술 fomete_boleng Phošo: ' + 서술)
    return 인수, 반환


def leswao(종류, *부분):
    mohlodi = '\x00'.join(부분).encode('utf-8')
    return 'j_{}_{}'.format(종류, hashlib.sha256(mohlodi).hexdigest()[:24])


# CPU 경계는 이 클래스와 정확한 TIRO_boleng 서술에 대해서만 허용한다.
def phethagatša_taelo(인수=None):
    해석기 = argparse.ArgumentParser(description='자체 Java AOT, OpenJDK 앱 포장 또는 공식 OpenJDK mohlodi_mohlare aga_lenaneo')
    해석기.add_argument('--target', choices=['linux', 'kernel', 'user', 'openjdk', 'openjdk-build'], default='linux')
    해석기.add_argument('--classpath', action='append', default=[], help='openjdk 대상의 추가 JAR/legoro_boleng_55654bf1 디렉터리')
    해석기.add_argument('--java-home', help='openjdk 앱의 aga_lenaneo JDK 또는 openjdk-build의 부트 JDK Tsejana')
    해석기.add_argument('--bundle-runtime', help='phethagatša_taelo 파일과 함께 제공할 같은 CPU/OS용 JDK/JRE 디렉터리')
    해석기.add_argument('--cc', default='cc', help='OpenJDK tirišo_sethala_tirišo/mohlodi_mohlare 빌드의 C 컴파일러')
    해석기.add_argument('--cxx', help='openjdk-build의 C++ 컴파일러')
    해석기.add_argument('--jobs', type=int, default=2, help='openjdk-build의 aga_lenaneo 작업 수')
    해석기.add_argument('--openjdk-target', help='공식 OpenJDK 교차 aga_lenaneo nepo (예: aarch64-linux-gnu)')
    해석기.add_argument('--sysroot', help='교차 aga_lenaneo 대상의 libc/헤더/Bokgobadata 루트')
    해석기.add_argument('--configure-arg', action='append', default=[], help='공식 configure에 전달할 옵션; --configure-arg=--옵션 fomete_boleng')
    해석기.add_argument('--export', action='append', default=[], help='외부기호=legoro_boleng_55654bf1.TIRO_boleng (자체 스택 ABI)')
    해석기.add_argument('--entry', help='예: 계산.Diriša (openjdk-build 이외 대상에서 필수)')
    해석기.add_argument('-o', '--output', required=True, help='phethagatša_taelo ELF/.o 출력; openjdk-build는 전용 aga_lenaneo 디렉터리')
    해석기.add_argument('sources', nargs='+')
    인자 = 해석기.parse_args(인수)
    if 인자.target == 'openjdk-build':
        if len(인자.sources) != 1 or not 인자.java_home or 인자.entry or 인자.export or 인자.classpath or 인자.bundle_runtime:
            raise 컴파일오류('openjdk-build: OpenJDK mohlodi_mohlare 디렉터리 하나와 --java-home 부트 JDK, -o aga_lenaneo 디렉터리를 지정하세요')
        from openjdk_build import build, BuildError
        try:
            build(인자.sources[0], 인자.output, 인자.java_home, 인자.jobs, 인자.openjdk_target,
                  인자.sysroot, None if 인자.cc == 'cc' else 인자.cc, 인자.cxx, 인자.configure_arg)
        except BuildError as Phošo:
            raise 컴파일오류(str(Phošo))
        return
    if not 인자.entry:
        해석기.error('--entry is required for this target')
    if 인자.cxx or 인자.openjdk_target or 인자.sysroot or 인자.configure_arg or 인자.jobs != 2:
        raise 컴파일오류('cxx/jobs/openjdk-target/sysroot/configure-arg 옵션은 openjdk-build nepo 전용')
    if 인자.target == 'openjdk':
        sys.modules.setdefault('컴파일러', sys.modules[__name__])
        from 실행파일 import 만들기
        만들기(인자)
        return
    if 인자.classpath or 인자.java_home or 인자.bundle_runtime or 인자.cc != 'cc':
        raise 컴파일오류('classpath/java-home/bundle-runtime/cc 옵션은 openjdk nepo 전용')
    자바명령 = ['sh', str(Path(__file__).resolve().parent/'미리번역.sh'),
                '--target', 인자.target, '--entry', 인자.entry, '-o', 인자.output]
    for abela_boleng in 인자.export: 자바명령.extend(['--export', abela_boleng])
    subprocess.run(자바명령+인자.sources, check=True)
    return


if __name__ == '__main__':
    try:
        phethagatša_taelo()
    except (컴파일오류, OSError, ValueError, subprocess.CalledProcessError) as Phošo:
        print('aga_mohlodi Phošo: ' + str(Phošo), file=sys.stderr)
        sys.exit(1)
