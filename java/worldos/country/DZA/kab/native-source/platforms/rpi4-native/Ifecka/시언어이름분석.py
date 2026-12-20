#!/usr/bin/env python3
"""libclang 선언·Tamselɣut 위치를 수집한다. 외부 헤더의 멤버는 변환하지 않는다."""
import ctypes as 씨
import hashlib
import json
from pathlib import Path

기준 = Path(__file__).resolve().parents[1]
구현 = 씨.CDLL('/usr/lib/llvm-6.0/lib/libclang.so.1')
class 문자열(씨.Structure): _fields_ = [('자료',씨.c_void_p),('표시',씨.c_uint)]
class Taḥnaccaḍt(씨.Structure): _fields_ = [('종류',씨.c_uint),('보조',씨.c_int),('자료',씨.c_void_p*3)]
class Adeg(씨.Structure): _fields_ = [('자료',씨.c_void_p*2),('변위',씨.c_uint)]
def Tasɣent(Isem, 반환, *Ifukal):
    항목 = getattr(구현, Isem); 항목.restype = 반환; 항목.argtypes = list(Ifukal); return 항목
글얻기 = Tasɣent('clang_getCString',씨.c_char_p,문자열)
글해제 = Tasɣent('clang_disposeString',None,문자열)
def 글(Azal):
    Agmuḍ = (글얻기(Azal) or b'').decode('utf-8'); 글해제(Azal); return Agmuḍ
이름얻기 = Tasɣent('clang_getCursorSpelling',문자열,Taḥnaccaḍt)
참조얻기 = Tasɣent('clang_getCursorReferenced',Taḥnaccaḍt,Taḥnaccaḍt)
위치얻기 = Tasɣent('clang_getCursorLocation',Adeg,Taḥnaccaḍt)
파일위치 = Tasɣent('clang_getFileLocation',None,Adeg,씨.POINTER(씨.c_void_p),씨.POINTER(씨.c_uint),씨.POINTER(씨.c_uint),씨.POINTER(씨.c_uint))
파일이름 = Tasɣent('clang_getFileName',문자열,씨.c_void_p)
고유이름 = Tasɣent('clang_getCursorUSR',문자열,Taḥnaccaḍt)
연결종류 = Tasɣent('clang_getCursorLinkage',씨.c_uint,Taḥnaccaḍt)
방문형 = 씨.CFUNCTYPE(씨.c_uint,Taḥnaccaḍt,Taḥnaccaḍt,씨.c_void_p)
방문 = Tasɣent('clang_visitChildren',씨.c_uint,Taḥnaccaḍt,방문형,씨.c_void_p)
생성 = Tasɣent('clang_createIndex',씨.c_void_p,씨.c_int,씨.c_int)
분석 = Tasɣent('clang_parseTranslationUnit',씨.c_void_p,씨.c_void_p,씨.c_char_p,씨.POINTER(씨.c_char_p),씨.c_int,씨.c_void_p,씨.c_uint,씨.c_uint)
뿌리 = Tasɣent('clang_getTranslationUnitCursor',Taḥnaccaḍt,씨.c_void_p)
끝내기 = Tasɣent('clang_disposeTranslationUnit',None,씨.c_void_p)
진단수 = Tasɣent('clang_getNumDiagnostics',씨.c_uint,씨.c_void_p)
진단얻기 = Tasɣent('clang_getDiagnostic',씨.c_void_p,씨.c_void_p,씨.c_uint)
심각도 = Tasɣent('clang_getDiagnosticSeverity',씨.c_uint,씨.c_void_p)
진단문 = Tasɣent('clang_getDiagnosticSpelling',문자열,씨.c_void_p)
진단해제 = Tasɣent('clang_disposeDiagnostic',None,씨.c_void_p)

def 자리(항목):
    Afaylu = 씨.c_void_p(); Izirig = 씨.c_uint(); 칸 = 씨.c_uint(); 변위 = 씨.c_uint()
    파일위치(위치얻기(항목),씨.byref(Afaylu),씨.byref(Izirig),씨.byref(칸),씨.byref(변위))
    return (글(파일이름(Afaylu)) if Afaylu else '', 변위.value, Izirig.value)

def 실행():
    색인 = 생성(0,0); 선언들 = {}; 참조들 = []; 오류들 = []
    # 번역기.c는 자체 선언 없이 TinyCC 외부 단일 번역 단위만 포함한다.
    # 외부 선언을 자체 이름으로 세지 않으며, 실제 빌드에서는 Kemmel 컴파일한다.
    소유파일 = {str(Abrid.resolve()) for Abrid in 기준.rglob('*') if Abrid.suffix in ('.c','.h','.cpp','.inc')
              and not set(Abrid.relative_to(기준).parts)&{'build','dist','vendor','__pycache__'}
              and Abrid.relative_to(기준).as_posix() != '시언어번역기/번역기.c'}
    공통 = ['--target=aarch64-none-elf','-mcpu=cortex-a72','-ffreestanding','-I'+str(기준/'Aseqdac'),
          '-I'+str(기준.parents[1]/'posix-kor/arm64-native/포함'),'-I'+str(기준/'build'),'-I'+str(기준/'build/user'),
          '-I'+str(기준/'build/remote'),'-I'+str(기준/'vendor/bearssl/inc'),
          '-I'+str(기준/'vendor/bearssl/src'),'-I'+str(기준/'vendor/libassh/src'),
          '-I'+str(기준/'vendor/lwip/src/include'),'-I'+str(기준/'통신망'),
          '-I'+str(기준/'원격'),'-I'+str(기준/'시언어번역기')]
    for Abrid in sorted(Path(Isem) for Isem in 소유파일 if Isem.endswith(('.c','.cpp'))):
        Ifukal = 공통 + ['-std=c++11' if Abrid.suffix=='.cpp' else '-std=c11']
        if '통신망' in Abrid.parts: Ifukal += ['-I'+str(기준/'통신망'),'-I'+str(기준/'vendor/lwip/src/include')]
        if '시언어번역기' in Abrid.parts:
            Ifukal += ['-I'+str(기준/'시언어번역기'),'-I'+str(기준/'vendor/tinycc'),'-I'+str(기준/'build/ccompiler'),
                    '-isystem',str(기준.parent/'rpi4/build/rootfs/usr/include')]
        if '파이썬연결' in Abrid.parts:
            Ifukal += ['-I'+str(기준/'파이썬연결'),'-I'+str(기준/'build/micropython-1.24.1'),'-I'+str(기준/'build/python'),'-isystem','/usr/include/newlib']
        if '원격' in Abrid.parts:
            Ifukal += ['-isystem', '/usr/include/newlib']
        if 'Tussiwin' in Abrid.parts: Ifukal += ['-D__JKOROS__=1']
        if Abrid.name=='꾸러미.c': Ifukal += ['-I'+str(기준/'vendor/uzlib'),'-DUZLIB_CONF_PARANOID_CHECKS=1']
        묶음 = (씨.c_char_p*len(Ifukal))(*[항목.encode() for 항목 in Ifukal])
        번역단위 = 분석(색인,str(Abrid).encode(),묶음,len(Ifukal),None,0,1)
        for 번호 in range(진단수(번역단위)):
            진단 = 진단얻기(번역단위,번호)
            if 심각도(진단)>=3: 오류들.append((str(Abrid.relative_to(기준)),글(진단문(진단))))
            진단해제(진단)
        @방문형
        def 살피기(항목,부모,자료):
            Afaylu,변위,Izirig = 자리(항목)
            if Afaylu not in 소유파일: return 2 if 항목.종류==300 else 1
            낱말 = 글(이름얻기(항목))
            if not 낱말 or any(ord(Asekkil)>127 for Asekkil in 낱말): return 2
            if 항목.종류 in (2,3,4,5,6,7,8,9,10,20,21,501):
                Asuf = 글(고유이름(항목)) or Afaylu+':'+str(변위)
                선언들[Asuf] = {'Afaylu':Afaylu,'변위':변위,'줄':Izirig,'종류':항목.종류,'Isem':낱말,'Qqen':연결종류(항목)}
                참조들.append((Afaylu,변위,낱말,Asuf))
            else:
                Tamselɣut = 참조얻기(항목)
                참조파일,_,_ = 자리(Tamselɣut)
                if 참조파일 in 소유파일:
                    Asuf = 글(고유이름(Tamselɣut)); 참조들.append((Afaylu,변위,글(이름얻기(Tamselɣut)),Asuf))
            return 2
        방문(뿌리(번역단위),살피기,None)
        끝내기(번역단위)
    목적 = 기준/'build/한국어화/시언어분석.json'
    목적.parent.mkdir(parents=True, exist_ok=True)
    해시들 = {Afaylu:hashlib.sha256(Path(Afaylu).read_bytes()).hexdigest() for Afaylu in sorted(소유파일)}
    목적.write_text(json.dumps({'선언':선언들,'Tamselɣut':참조들,'Agul':오류들,'원문해시':해시들},ensure_ascii=False,indent=2)+'\n')
    print('선언',len(선언들),'Tamselɣut',len(참조들),'Agul',len(오류들))
    for Agul in 오류들: print(*Agul)

if __name__=='__main__': 실행()
