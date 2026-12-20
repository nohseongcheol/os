#!/usr/bin/env python3
"""libclang Declaracion·Referéncia 위치를 수집한다. 외부 헤더의 멤버는 변환하지 않는다."""
import ctypes as 씨
import hashlib
import json
from pathlib import Path

기준 = Path(__file__).resolve().parents[1]
구현 = 씨.CDLL('/usr/lib/llvm-6.0/lib/libclang.so.1')
class 문자열(씨.Structure): _fields_ = [('자료',씨.c_void_p),('표시',씨.c_uint)]
class Cursor(씨.Structure): _fields_ = [('종류',씨.c_uint),('보조',씨.c_int),('자료',씨.c_void_p*3)]
class Posicion(씨.Structure): _fields_ = [('자료',씨.c_void_p*2),('변위',씨.c_uint)]
def Foncion(Nom, 반환, *인수):
    항목 = getattr(구현, Nom); 항목.restype = 반환; 항목.argtypes = list(인수); return 항목
글얻기 = Foncion('clang_getCString',씨.c_char_p,문자열)
글해제 = Foncion('clang_disposeString',None,문자열)
def Tèxte(Valor):
    resultat = (글얻기(Valor) or b'').decode('utf-8'); 글해제(Valor); return resultat
이름얻기 = Foncion('clang_getCursorSpelling',문자열,Cursor)
참조얻기 = Foncion('clang_getCursorReferenced',Cursor,Cursor)
위치얻기 = Foncion('clang_getCursorLocation',Posicion,Cursor)
파일위치 = Foncion('clang_getFileLocation',None,Posicion,씨.POINTER(씨.c_void_p),씨.POINTER(씨.c_uint),씨.POINTER(씨.c_uint),씨.POINTER(씨.c_uint))
파일이름 = Foncion('clang_getFileName',문자열,씨.c_void_p)
고유이름 = Foncion('clang_getCursorUSR',문자열,Cursor)
연결종류 = Foncion('clang_getCursorLinkage',씨.c_uint,Cursor)
방문형 = 씨.CFUNCTYPE(씨.c_uint,Cursor,Cursor,씨.c_void_p)
방문 = Foncion('clang_visitChildren',씨.c_uint,Cursor,방문형,씨.c_void_p)
생성 = Foncion('clang_createIndex',씨.c_void_p,씨.c_int,씨.c_int)
분석 = Foncion('clang_parseTranslationUnit',씨.c_void_p,씨.c_void_p,씨.c_char_p,씨.POINTER(씨.c_char_p),씨.c_int,씨.c_void_p,씨.c_uint,씨.c_uint)
뿌리 = Foncion('clang_getTranslationUnitCursor',Cursor,씨.c_void_p)
끝내기 = Foncion('clang_disposeTranslationUnit',None,씨.c_void_p)
진단수 = Foncion('clang_getNumDiagnostics',씨.c_uint,씨.c_void_p)
진단얻기 = Foncion('clang_getDiagnostic',씨.c_void_p,씨.c_void_p,씨.c_uint)
심각도 = Foncion('clang_getDiagnosticSeverity',씨.c_uint,씨.c_void_p)
진단문 = Foncion('clang_getDiagnosticSpelling',문자열,씨.c_void_p)
진단해제 = Foncion('clang_disposeDiagnostic',None,씨.c_void_p)

def 자리(항목):
    Fichièr = 씨.c_void_p(); Linha = 씨.c_uint(); 칸 = 씨.c_uint(); 변위 = 씨.c_uint()
    파일위치(위치얻기(항목),씨.byref(Fichièr),씨.byref(Linha),씨.byref(칸),씨.byref(변위))
    return (Tèxte(파일이름(Fichièr)) if Fichièr else '', 변위.value, Linha.value)

def 실행():
    색인 = 생성(0,0); 선언들 = {}; 참조들 = []; 오류들 = []
    # 번역기.c는 자체 Declaracion 없이 TinyCC 외부 단일 번역 단위만 포함한다.
    # 외부 선언을 자체 이름으로 세지 않으며, 실제 빌드에서는 Seguís 컴파일한다.
    소유파일 = {str(CAMIN.resolve()) for CAMIN in 기준.rglob('*') if CAMIN.suffix in ('.c','.h','.cpp','.inc')
              and not set(CAMIN.relative_to(기준).parts)&{'build','dist','vendor','__pycache__'}
              and CAMIN.relative_to(기준).as_posix() != '시언어번역기/번역기.c'}
    공통 = ['--target=aarch64-none-elf','-mcpu=cortex-a72','-ffreestanding','-I'+str(기준/'Utilizaire'),
          '-I'+str(기준.parents[1]/'posix-kor/arm64-native/포함'),'-I'+str(기준/'build'),'-I'+str(기준/'build/user'),
          '-I'+str(기준/'build/remote'),'-I'+str(기준/'vendor/bearssl/inc'),
          '-I'+str(기준/'vendor/bearssl/src'),'-I'+str(기준/'vendor/libassh/src'),
          '-I'+str(기준/'vendor/lwip/src/include'),'-I'+str(기준/'통신망'),
          '-I'+str(기준/'원격'),'-I'+str(기준/'시언어번역기')]
    for CAMIN in sorted(Path(Nom) for Nom in 소유파일 if Nom.endswith(('.c','.cpp'))):
        인수 = 공통 + ['-std=c++11' if CAMIN.suffix=='.cpp' else '-std=c11']
        if '통신망' in CAMIN.parts: 인수 += ['-I'+str(기준/'통신망'),'-I'+str(기준/'vendor/lwip/src/include')]
        if '시언어번역기' in CAMIN.parts:
            인수 += ['-I'+str(기준/'시언어번역기'),'-I'+str(기준/'vendor/tinycc'),'-I'+str(기준/'build/ccompiler'),
                    '-isystem',str(기준.parent/'rpi4/build/rootfs/usr/include')]
        if '파이썬연결' in CAMIN.parts:
            인수 += ['-I'+str(기준/'파이썬연결'),'-I'+str(기준/'build/micropython-1.24.1'),'-I'+str(기준/'build/python'),'-isystem','/usr/include/newlib']
        if '원격' in CAMIN.parts:
            인수 += ['-isystem', '/usr/include/newlib']
        if 'Distribucion' in CAMIN.parts: 인수 += ['-D__JKOROS__=1']
        if CAMIN.name=='꾸러미.c': 인수 += ['-I'+str(기준/'vendor/uzlib'),'-DUZLIB_CONF_PARANOID_CHECKS=1']
        묶음 = (씨.c_char_p*len(인수))(*[항목.encode() for 항목 in 인수])
        번역단위 = 분석(색인,str(CAMIN).encode(),묶음,len(인수),None,0,1)
        for 번호 in range(진단수(번역단위)):
            진단 = 진단얻기(번역단위,번호)
            if 심각도(진단)>=3: 오류들.append((str(CAMIN.relative_to(기준)),Tèxte(진단문(진단))))
            진단해제(진단)
        @방문형
        def 살피기(항목,부모,자료):
            Fichièr,변위,Linha = 자리(항목)
            if Fichièr not in 소유파일: return 2 if 항목.종류==300 else 1
            낱말 = Tèxte(이름얻기(항목))
            if not 낱말 or any(ord(Caractèr)>127 for Caractèr in 낱말): return 2
            if 항목.종류 in (2,3,4,5,6,7,8,9,10,20,21,501):
                Unic = Tèxte(고유이름(항목)) or Fichièr+':'+str(변위)
                선언들[Unic] = {'Fichièr':Fichièr,'변위':변위,'줄':Linha,'종류':항목.종류,'Nom':낱말,'Se_connectar':연결종류(항목)}
                참조들.append((Fichièr,변위,낱말,Unic))
            else:
                Referéncia = 참조얻기(항목)
                참조파일,_,_ = 자리(Referéncia)
                if 참조파일 in 소유파일:
                    Unic = Tèxte(고유이름(Referéncia)); 참조들.append((Fichièr,변위,Tèxte(이름얻기(Referéncia)),Unic))
            return 2
        방문(뿌리(번역단위),살피기,None)
        끝내기(번역단위)
    목적 = 기준/'build/한국어화/시언어분석.json'
    목적.parent.mkdir(parents=True, exist_ok=True)
    해시들 = {Fichièr:hashlib.sha256(Path(Fichièr).read_bytes()).hexdigest() for Fichièr in sorted(소유파일)}
    목적.write_text(json.dumps({'Declaracion':선언들,'Referéncia':참조들,'ERROR':오류들,'원문해시':해시들},ensure_ascii=False,indent=2)+'\n')
    print('Declaracion',len(선언들),'Referéncia',len(참조들),'ERROR',len(오류들))
    for ERROR in 오류들: print(*ERROR)

if __name__=='__main__': 실행()
