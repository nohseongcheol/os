#!/usr/bin/env python3
"""libclang Проглас·Референца 위치를 수집한다. 외부 헤더의 멤버는 변환하지 않는다."""
import ctypes as 씨
import hashlib
import json
from pathlib import Path

기준 = Path(__file__).resolve().parents[1]
구현 = 씨.CDLL('/usr/lib/llvm-6.0/lib/libclang.so.1')
class 문자열(씨.Structure): _fields_ = [('податак',씨.c_void_p),('표시',씨.c_uint)]
class Курзор(씨.Structure): _fields_ = [('종류',씨.c_uint),('보조',씨.c_int),('податак',씨.c_void_p*3)]
class Положај(씨.Structure): _fields_ = [('податак',씨.c_void_p*2),('변위',씨.c_uint)]
def Функција(Назив, 반환, *Аргументи):
    항목 = getattr(구현, Назив); 항목.restype = 반환; 항목.argtypes = list(Аргументи); return 항목
글얻기 = Функција('clang_getCString',씨.c_char_p,문자열)
글해제 = Функција('clang_disposeString',None,문자열)
def Текст(Вредност):
    ИСХОД = (글얻기(Вредност) or b'').decode('utf-8'); 글해제(Вредност); return ИСХОД
이름얻기 = Функција('clang_getCursorSpelling',문자열,Курзор)
참조얻기 = Функција('clang_getCursorReferenced',Курзор,Курзор)
위치얻기 = Функција('clang_getCursorLocation',Положај,Курзор)
파일위치 = Функција('clang_getFileLocation',None,Положај,씨.POINTER(씨.c_void_p),씨.POINTER(씨.c_uint),씨.POINTER(씨.c_uint),씨.POINTER(씨.c_uint))
파일이름 = Функција('clang_getFileName',문자열,씨.c_void_p)
고유이름 = Функција('clang_getCursorUSR',문자열,Курзор)
연결종류 = Функција('clang_getCursorLinkage',씨.c_uint,Курзор)
방문형 = 씨.CFUNCTYPE(씨.c_uint,Курзор,Курзор,씨.c_void_p)
방문 = Функција('clang_visitChildren',씨.c_uint,Курзор,방문형,씨.c_void_p)
생성 = Функција('clang_createIndex',씨.c_void_p,씨.c_int,씨.c_int)
분석 = Функција('clang_parseTranslationUnit',씨.c_void_p,씨.c_void_p,씨.c_char_p,씨.POINTER(씨.c_char_p),씨.c_int,씨.c_void_p,씨.c_uint,씨.c_uint)
뿌리 = Функција('clang_getTranslationUnitCursor',Курзор,씨.c_void_p)
끝내기 = Функција('clang_disposeTranslationUnit',None,씨.c_void_p)
진단수 = Функција('clang_getNumDiagnostics',씨.c_uint,씨.c_void_p)
진단얻기 = Функција('clang_getDiagnostic',씨.c_void_p,씨.c_void_p,씨.c_uint)
심각도 = Функција('clang_getDiagnosticSeverity',씨.c_uint,씨.c_void_p)
진단문 = Функција('clang_getDiagnosticSpelling',문자열,씨.c_void_p)
진단해제 = Функција('clang_disposeDiagnostic',None,씨.c_void_p)

def 자리(항목):
    Датотека = 씨.c_void_p(); Ред = 씨.c_uint(); 칸 = 씨.c_uint(); 변위 = 씨.c_uint()
    파일위치(위치얻기(항목),씨.byref(Датотека),씨.byref(Ред),씨.byref(칸),씨.byref(변위))
    return (Текст(파일이름(Датотека)) if Датотека else '', 변위.value, Ред.value)

def 실행():
    색인 = 생성(0,0); 선언들 = {}; 참조들 = []; 오류들 = []
    # 번역기.c는 자체 Проглас 없이 TinyCC 외부 단일 번역 단위만 포함한다.
    # 외부 선언을 자체 이름으로 세지 않으며, 실제 빌드에서는 Настави 컴파일한다.
    소유파일 = {str(ПУТАЊА.resolve()) for ПУТАЊА in 기준.rglob('*') if ПУТАЊА.suffix in ('.c','.h','.cpp','.inc')
              and not set(ПУТАЊА.relative_to(기준).parts)&{'build','dist','vendor','__pycache__'}
              and ПУТАЊА.relative_to(기준).as_posix() != '시언어번역기/번역기.c'}
    공통 = ['--target=aarch64-none-elf','-mcpu=cortex-a72','-ffreestanding','-I'+str(기준/'Корисник'),
          '-I'+str(기준.parents[1]/'posix-kor/arm64-native/포함'),'-I'+str(기준/'build'),'-I'+str(기준/'build/user'),
          '-I'+str(기준/'build/remote'),'-I'+str(기준/'vendor/bearssl/inc'),
          '-I'+str(기준/'vendor/bearssl/src'),'-I'+str(기준/'vendor/libassh/src'),
          '-I'+str(기준/'vendor/lwip/src/include'),'-I'+str(기준/'통신망'),
          '-I'+str(기준/'원격'),'-I'+str(기준/'시언어번역기')]
    for ПУТАЊА in sorted(Path(Назив) for Назив in 소유파일 if Назив.endswith(('.c','.cpp'))):
        Аргументи = 공통 + ['-std=c++11' if ПУТАЊА.suffix=='.cpp' else '-std=c11']
        if '통신망' in ПУТАЊА.parts: Аргументи += ['-I'+str(기준/'통신망'),'-I'+str(기준/'vendor/lwip/src/include')]
        if '시언어번역기' in ПУТАЊА.parts:
            Аргументи += ['-I'+str(기준/'시언어번역기'),'-I'+str(기준/'vendor/tinycc'),'-I'+str(기준/'build/ccompiler'),
                    '-isystem',str(기준.parent/'rpi4/build/rootfs/usr/include')]
        if '파이썬연결' in ПУТАЊА.parts:
            Аргументи += ['-I'+str(기준/'파이썬연결'),'-I'+str(기준/'build/micropython-1.24.1'),'-I'+str(기준/'build/python'),'-isystem','/usr/include/newlib']
        if '원격' in ПУТАЊА.parts:
            Аргументи += ['-isystem', '/usr/include/newlib']
        if '배포' in ПУТАЊА.parts: Аргументи += ['-D__JKOROS__=1']
        if ПУТАЊА.name=='꾸러미.c': Аргументи += ['-I'+str(기준/'vendor/uzlib'),'-DUZLIB_CONF_PARANOID_CHECKS=1']
        묶음 = (씨.c_char_p*len(Аргументи))(*[항목.encode() for 항목 in Аргументи])
        번역단위 = 분석(색인,str(ПУТАЊА).encode(),묶음,len(Аргументи),None,0,1)
        for 번호 in range(진단수(번역단위)):
            진단 = 진단얻기(번역단위,번호)
            if 심각도(진단)>=3: 오류들.append((str(ПУТАЊА.relative_to(기준)),Текст(진단문(진단))))
            진단해제(진단)
        @방문형
        def 살피기(항목,부모,податак):
            Датотека,변위,Ред = 자리(항목)
            if Датотека not in 소유파일: return 2 if 항목.종류==300 else 1
            낱말 = Текст(이름얻기(항목))
            if not 낱말 or any(ord(Знак)>127 for Знак in 낱말): return 2
            if 항목.종류 in (2,3,4,5,6,7,8,9,10,20,21,501):
                고유 = Текст(고유이름(항목)) or Датотека+':'+str(변위)
                선언들[고유] = {'Датотека':Датотека,'변위':변위,'Ред':Ред,'종류':항목.종류,'Назив':낱말,'Повежи_се':연결종류(항목)}
                참조들.append((Датотека,변위,낱말,고유))
            else:
                Референца = 참조얻기(항목)
                참조파일,_,_ = 자리(Референца)
                if 참조파일 in 소유파일:
                    고유 = Текст(고유이름(Референца)); 참조들.append((Датотека,변위,Текст(이름얻기(Референца)),고유))
            return 2
        방문(뿌리(번역단위),살피기,None)
        끝내기(번역단위)
    목적 = 기준/'build/한국어화/시언어분석.json'
    목적.parent.mkdir(parents=True, exist_ok=True)
    해시들 = {Датотека:hashlib.sha256(Path(Датотека).read_bytes()).hexdigest() for Датотека in sorted(소유파일)}
    목적.write_text(json.dumps({'Проглас':선언들,'Референца':참조들,'ГРЕШКА':오류들,'원문해시':해시들},ensure_ascii=False,indent=2)+'\n')
    print('Проглас',len(선언들),'Референца',len(참조들),'ГРЕШКА',len(오류들))
    for ГРЕШКА in 오류들: print(*ГРЕШКА)

if __name__=='__main__': 실행()
