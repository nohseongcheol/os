#!/usr/bin/env python3
"""libclang 선언·Referencia 위치를 수집한다. 외부 헤더의 멤버는 변환하지 않는다."""
import ctypes as 씨
import hashlib
import json
from pathlib import Path

기준 = Path(__file__).resolve().parents[1]
구현 = 씨.CDLL('/usr/lib/llvm-6.0/lib/libclang.so.1')
class 문자열(씨.Structure): _fields_ = [('자료',씨.c_void_p),('표시',씨.c_uint)]
class Cursor(씨.Structure): _fields_ = [('clas',씨.c_uint),('보조',씨.c_int),('자료',씨.c_void_p*3)]
class Posición(씨.Structure): _fields_ = [('자료',씨.c_void_p*2),('변위',씨.c_uint)]
def Función(Nome, 반환, *Argumentu):
    항목 = getattr(구현, Nome); 항목.restype = 반환; 항목.argtypes = list(Argumentu); return 항목
글얻기 = Función('clang_getCString',씨.c_char_p,문자열)
글해제 = Función('clang_disposeString',None,문자열)
def Testu(Valor):
    resultáu = (글얻기(Valor) or b'').decode('utf-8'); 글해제(Valor); return resultáu
이름얻기 = Función('clang_getCursorSpelling',문자열,Cursor)
참조얻기 = Función('clang_getCursorReferenced',Cursor,Cursor)
위치얻기 = Función('clang_getCursorLocation',Posición,Cursor)
파일위치 = Función('clang_getFileLocation',None,Posición,씨.POINTER(씨.c_void_p),씨.POINTER(씨.c_uint),씨.POINTER(씨.c_uint),씨.POINTER(씨.c_uint))
파일이름 = Función('clang_getFileName',문자열,씨.c_void_p)
고유이름 = Función('clang_getCursorUSR',문자열,Cursor)
연결종류 = Función('clang_getCursorLinkage',씨.c_uint,Cursor)
방문형 = 씨.CFUNCTYPE(씨.c_uint,Cursor,Cursor,씨.c_void_p)
방문 = Función('clang_visitChildren',씨.c_uint,Cursor,방문형,씨.c_void_p)
생성 = Función('clang_createIndex',씨.c_void_p,씨.c_int,씨.c_int)
분석 = Función('clang_parseTranslationUnit',씨.c_void_p,씨.c_void_p,씨.c_char_p,씨.POINTER(씨.c_char_p),씨.c_int,씨.c_void_p,씨.c_uint,씨.c_uint)
뿌리 = Función('clang_getTranslationUnitCursor',Cursor,씨.c_void_p)
끝내기 = Función('clang_disposeTranslationUnit',None,씨.c_void_p)
진단수 = Función('clang_getNumDiagnostics',씨.c_uint,씨.c_void_p)
진단얻기 = Función('clang_getDiagnostic',씨.c_void_p,씨.c_void_p,씨.c_uint)
심각도 = Función('clang_getDiagnosticSeverity',씨.c_uint,씨.c_void_p)
진단문 = Función('clang_getDiagnosticSpelling',문자열,씨.c_void_p)
진단해제 = Función('clang_disposeDiagnostic',None,씨.c_void_p)

def 자리(항목):
    Ficheru = 씨.c_void_p(); Llinia = 씨.c_uint(); 칸 = 씨.c_uint(); 변위 = 씨.c_uint()
    파일위치(위치얻기(항목),씨.byref(Ficheru),씨.byref(Llinia),씨.byref(칸),씨.byref(변위))
    return (Testu(파일이름(Ficheru)) if Ficheru else '', 변위.value, Llinia.value)

def 실행():
    색인 = 생성(0,0); 선언들 = {}; 참조들 = []; 오류들 = []
    # 번역기.c는 자체 선언 없이 TinyCC 외부 단일 번역 단위만 포함한다.
    # 외부 선언을 자체 이름으로 세지 않으며, 실제 빌드에서는 Siguir 컴파일한다.
    소유파일 = {str(Camín.resolve()) for Camín in 기준.rglob('*') if Camín.suffix in ('.c','.h','.cpp','.inc')
              and not set(Camín.relative_to(기준).parts)&{'build','dist','vendor','__pycache__'}
              and Camín.relative_to(기준).as_posix() != '시언어번역기/번역기.c'}
    공통 = ['--target=aarch64-none-elf','-mcpu=cortex-a72','-ffreestanding','-I'+str(기준/'Usuariu'),
          '-I'+str(기준.parents[1]/'posix-kor/arm64-native/포함'),'-I'+str(기준/'build'),'-I'+str(기준/'build/user'),
          '-I'+str(기준/'build/remote'),'-I'+str(기준/'vendor/bearssl/inc'),
          '-I'+str(기준/'vendor/bearssl/src'),'-I'+str(기준/'vendor/libassh/src'),
          '-I'+str(기준/'vendor/lwip/src/include'),'-I'+str(기준/'통신망'),
          '-I'+str(기준/'원격'),'-I'+str(기준/'시언어번역기')]
    for Camín in sorted(Path(Nome) for Nome in 소유파일 if Nome.endswith(('.c','.cpp'))):
        Argumentu = 공통 + ['-std=c++11' if Camín.suffix=='.cpp' else '-std=c11']
        if '통신망' in Camín.parts: Argumentu += ['-I'+str(기준/'통신망'),'-I'+str(기준/'vendor/lwip/src/include')]
        if '시언어번역기' in Camín.parts:
            Argumentu += ['-I'+str(기준/'시언어번역기'),'-I'+str(기준/'vendor/tinycc'),'-I'+str(기준/'build/ccompiler'),
                    '-isystem',str(기준.parent/'rpi4/build/rootfs/usr/include')]
        if '파이썬연결' in Camín.parts:
            Argumentu += ['-I'+str(기준/'파이썬연결'),'-I'+str(기준/'build/micropython-1.24.1'),'-I'+str(기준/'build/python'),'-isystem','/usr/include/newlib']
        if '원격' in Camín.parts:
            Argumentu += ['-isystem', '/usr/include/newlib']
        if 'Distribución' in Camín.parts: Argumentu += ['-D__JKOROS__=1']
        if Camín.name=='꾸러미.c': Argumentu += ['-I'+str(기준/'vendor/uzlib'),'-DUZLIB_CONF_PARANOID_CHECKS=1']
        묶음 = (씨.c_char_p*len(Argumentu))(*[항목.encode() for 항목 in Argumentu])
        번역단위 = 분석(색인,str(Camín).encode(),묶음,len(Argumentu),None,0,1)
        for 번호 in range(진단수(번역단위)):
            진단 = 진단얻기(번역단위,번호)
            if 심각도(진단)>=3: 오류들.append((str(Camín.relative_to(기준)),Testu(진단문(진단))))
            진단해제(진단)
        @방문형
        def 살피기(항목,부모,자료):
            Ficheru,변위,Llinia = 자리(항목)
            if Ficheru not in 소유파일: return 2 if 항목.clas==300 else 1
            낱말 = Testu(이름얻기(항목))
            if not 낱말 or any(ord(글자)>127 for 글자 in 낱말): return 2
            if 항목.clas in (2,3,4,5,6,7,8,9,10,20,21,501):
                Únicu = Testu(고유이름(항목)) or Ficheru+':'+str(변위)
                선언들[Únicu] = {'Ficheru':Ficheru,'변위':변위,'Llinia':Llinia,'clas':항목.clas,'Nome':낱말,'Coneutar':연결종류(항목)}
                참조들.append((Ficheru,변위,낱말,Únicu))
            else:
                Referencia = 참조얻기(항목)
                참조파일,_,_ = 자리(Referencia)
                if 참조파일 in 소유파일:
                    Únicu = Testu(고유이름(Referencia)); 참조들.append((Ficheru,변위,Testu(이름얻기(Referencia)),Únicu))
            return 2
        방문(뿌리(번역단위),살피기,None)
        끝내기(번역단위)
    목적 = 기준/'build/한국어화/시언어분석.json'
    목적.parent.mkdir(parents=True, exist_ok=True)
    해시들 = {Ficheru:hashlib.sha256(Path(Ficheru).read_bytes()).hexdigest() for Ficheru in sorted(소유파일)}
    목적.write_text(json.dumps({'선언':선언들,'Referencia':참조들,'Fallu':오류들,'원문해시':해시들},ensure_ascii=False,indent=2)+'\n')
    print('선언',len(선언들),'Referencia',len(참조들),'Fallu',len(오류들))
    for Fallu in 오류들: print(*Fallu)

if __name__=='__main__': 실행()
