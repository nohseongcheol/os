#!/usr/bin/env python3
"""libclang 선언·Азхьарԥш 위치를 수집한다. 외부 헤더의 멤버는 변환하지 않는다."""
import ctypes as 씨
import hashlib
import json
from pathlib import Path

기준 = Path(__file__).resolve().parents[1]
구현 = 씨.CDLL('/usr/lib/llvm-6.0/lib/libclang.so.1')
class 문자열(씨.Structure): _fields_ = [('자료',씨.c_void_p),('표시',씨.c_uint)]
class 커서(씨.Structure): _fields_ = [('종류',씨.c_uint),('보조',씨.c_int),('자료',씨.c_void_p*3)]
class Аҭагылазаашьа(씨.Structure): _fields_ = [('자료',씨.c_void_p*2),('변위',씨.c_uint)]
def Афункциа(Ахьӡ, 반환, *인수):
    항목 = getattr(구현, Ахьӡ); 항목.restype = 반환; 항목.argtypes = list(인수); return 항목
글얻기 = Афункциа('clang_getCString',씨.c_char_p,문자열)
글해제 = Афункциа('clang_disposeString',None,문자열)
def 글(Аҵакы):
    Алҵшәа = (글얻기(Аҵакы) or b'').decode('utf-8'); 글해제(Аҵакы); return Алҵшәа
이름얻기 = Афункциа('clang_getCursorSpelling',문자열,커서)
참조얻기 = Афункциа('clang_getCursorReferenced',커서,커서)
위치얻기 = Афункциа('clang_getCursorLocation',Аҭагылазаашьа,커서)
파일위치 = Афункциа('clang_getFileLocation',None,Аҭагылазаашьа,씨.POINTER(씨.c_void_p),씨.POINTER(씨.c_uint),씨.POINTER(씨.c_uint),씨.POINTER(씨.c_uint))
파일이름 = Афункциа('clang_getFileName',문자열,씨.c_void_p)
고유이름 = Афункциа('clang_getCursorUSR',문자열,커서)
연결종류 = Афункциа('clang_getCursorLinkage',씨.c_uint,커서)
방문형 = 씨.CFUNCTYPE(씨.c_uint,커서,커서,씨.c_void_p)
방문 = Афункциа('clang_visitChildren',씨.c_uint,커서,방문형,씨.c_void_p)
생성 = Афункциа('clang_createIndex',씨.c_void_p,씨.c_int,씨.c_int)
분석 = Афункциа('clang_parseTranslationUnit',씨.c_void_p,씨.c_void_p,씨.c_char_p,씨.POINTER(씨.c_char_p),씨.c_int,씨.c_void_p,씨.c_uint,씨.c_uint)
뿌리 = Афункциа('clang_getTranslationUnitCursor',커서,씨.c_void_p)
끝내기 = Афункциа('clang_disposeTranslationUnit',None,씨.c_void_p)
진단수 = Афункциа('clang_getNumDiagnostics',씨.c_uint,씨.c_void_p)
진단얻기 = Афункциа('clang_getDiagnostic',씨.c_void_p,씨.c_void_p,씨.c_uint)
심각도 = Афункциа('clang_getDiagnosticSeverity',씨.c_uint,씨.c_void_p)
진단문 = Афункциа('clang_getDiagnosticSpelling',문자열,씨.c_void_p)
진단해제 = Афункциа('clang_disposeDiagnostic',None,씨.c_void_p)

def 자리(항목):
    Афаил = 씨.c_void_p(); 줄 = 씨.c_uint(); 칸 = 씨.c_uint(); 변위 = 씨.c_uint()
    파일위치(위치얻기(항목),씨.byref(Афаил),씨.byref(줄),씨.byref(칸),씨.byref(변위))
    return (글(파일이름(Афаил)) if Афаил else '', 변위.value, 줄.value)

def 실행():
    색인 = 생성(0,0); 선언들 = {}; 참조들 = []; 오류들 = []
    # 번역기.c는 자체 선언 없이 TinyCC 외부 단일 번역 단위만 포함한다.
    # 외부 선언을 자체 이름으로 세지 않으며, 실제 빌드에서는 Ацҵара 컴파일한다.
    소유파일 = {str(경로.resolve()) for 경로 in 기준.rglob('*') if 경로.suffix in ('.c','.h','.cpp','.inc')
              and not set(경로.relative_to(기준).parts)&{'build','dist','vendor','__pycache__'}
              and 경로.relative_to(기준).as_posix() != '시언어번역기/번역기.c'}
    공통 = ['--target=aarch64-none-elf','-mcpu=cortex-a72','-ffreestanding','-I'+str(기준/'Ахапхәаҩ_иитәу'),
          '-I'+str(기준.parents[1]/'posix-kor/arm64-native/포함'),'-I'+str(기준/'build'),'-I'+str(기준/'build/user'),
          '-I'+str(기준/'build/remote'),'-I'+str(기준/'vendor/bearssl/inc'),
          '-I'+str(기준/'vendor/bearssl/src'),'-I'+str(기준/'vendor/libassh/src'),
          '-I'+str(기준/'vendor/lwip/src/include'),'-I'+str(기준/'통신망'),
          '-I'+str(기준/'원격'),'-I'+str(기준/'시언어번역기')]
    for 경로 in sorted(Path(Ахьӡ) for Ахьӡ in 소유파일 if Ахьӡ.endswith(('.c','.cpp'))):
        인수 = 공통 + ['-std=c++11' if 경로.suffix=='.cpp' else '-std=c11']
        if '통신망' in 경로.parts: 인수 += ['-I'+str(기준/'통신망'),'-I'+str(기준/'vendor/lwip/src/include')]
        if '시언어번역기' in 경로.parts:
            인수 += ['-I'+str(기준/'시언어번역기'),'-I'+str(기준/'vendor/tinycc'),'-I'+str(기준/'build/ccompiler'),
                    '-isystem',str(기준.parent/'rpi4/build/rootfs/usr/include')]
        if '파이썬연결' in 경로.parts:
            인수 += ['-I'+str(기준/'파이썬연결'),'-I'+str(기준/'build/micropython-1.24.1'),'-I'+str(기준/'build/python'),'-isystem','/usr/include/newlib']
        if '원격' in 경로.parts:
            인수 += ['-isystem', '/usr/include/newlib']
        if 'Аихшара' in 경로.parts: 인수 += ['-D__JKOROS__=1']
        if 경로.name=='꾸러미.c': 인수 += ['-I'+str(기준/'vendor/uzlib'),'-DUZLIB_CONF_PARANOID_CHECKS=1']
        묶음 = (씨.c_char_p*len(인수))(*[항목.encode() for 항목 in 인수])
        번역단위 = 분석(색인,str(경로).encode(),묶음,len(인수),None,0,1)
        for аиндекс in range(진단수(번역단위)):
            진단 = 진단얻기(번역단위,аиндекс)
            if 심각도(진단)>=3: 오류들.append((str(경로.relative_to(기준)),글(진단문(진단))))
            진단해제(진단)
        @방문형
        def 살피기(항목,부모,자료):
            Афаил,변위,줄 = 자리(항목)
            if Афаил not in 소유파일: return 2 if 항목.종류==300 else 1
            낱말 = 글(이름얻기(항목))
            if not 낱말 or any(ord(Асимвол)>127 for Асимвол in 낱말): return 2
            if 항목.종류 in (2,3,4,5,6,7,8,9,10,20,21,501):
                Иуникалтәу = 글(고유이름(항목)) or Афаил+':'+str(변위)
                선언들[Иуникалтәу] = {'Афаил':Афаил,'변위':변위,'줄':줄,'종류':항목.종류,'Ахьӡ':낱말,'Аҽаҿакра':연결종류(항목)}
                참조들.append((Афаил,변위,낱말,Иуникалтәу))
            else:
                Азхьарԥш = 참조얻기(항목)
                참조파일,_,_ = 자리(Азхьарԥш)
                if 참조파일 in 소유파일:
                    Иуникалтәу = 글(고유이름(Азхьарԥш)); 참조들.append((Афаил,변위,글(이름얻기(Азхьарԥш)),Иуникалтәу))
            return 2
        방문(뿌리(번역단위),살피기,None)
        끝내기(번역단위)
    목적 = 기준/'build/한국어화/시언어분석.json'
    목적.parent.mkdir(parents=True, exist_ok=True)
    해시들 = {Афаил:hashlib.sha256(Path(Афаил).read_bytes()).hexdigest() for Афаил in sorted(소유파일)}
    목적.write_text(json.dumps({'선언':선언들,'Азхьарԥш':참조들,'Агха':오류들,'원문해시':해시들},ensure_ascii=False,indent=2)+'\n')
    print('선언',len(선언들),'Азхьарԥш',len(참조들),'Агха',len(오류들))
    for Агха in 오류들: print(*Агха)

if __name__=='__main__': 실행()
