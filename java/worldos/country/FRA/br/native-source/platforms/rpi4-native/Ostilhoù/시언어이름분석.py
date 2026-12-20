#!/usr/bin/env python3
"""libclang 선언·Dave 위치를 수집한다. 외부 헤더의 멤버는 변환하지 않는다."""
import ctypes as 씨
import hashlib
import json
from pathlib import Path

기준 = Path(__file__).resolve().parents[1]
구현 = 씨.CDLL('/usr/lib/llvm-6.0/lib/libclang.so.1')
class 문자열(씨.Structure): _fields_ = [('자료',씨.c_void_p),('표시',씨.c_uint)]
class 커서(씨.Structure): _fields_ = [('종류',씨.c_uint),('보조',씨.c_int),('자료',씨.c_void_p*3)]
class Lec_hiadur(씨.Structure): _fields_ = [('자료',씨.c_void_p*2),('변위',씨.c_uint)]
def Kevreizhenn(Anv, 반환, *Arventennoù):
    항목 = getattr(구현, Anv); 항목.restype = 반환; 항목.argtypes = list(Arventennoù); return 항목
글얻기 = Kevreizhenn('clang_getCString',씨.c_char_p,문자열)
글해제 = Kevreizhenn('clang_disposeString',None,문자열)
def Testenn(Talvoud):
    disoc_h = (글얻기(Talvoud) or b'').decode('utf-8'); 글해제(Talvoud); return disoc_h
이름얻기 = Kevreizhenn('clang_getCursorSpelling',문자열,커서)
참조얻기 = Kevreizhenn('clang_getCursorReferenced',커서,커서)
위치얻기 = Kevreizhenn('clang_getCursorLocation',Lec_hiadur,커서)
파일위치 = Kevreizhenn('clang_getFileLocation',None,Lec_hiadur,씨.POINTER(씨.c_void_p),씨.POINTER(씨.c_uint),씨.POINTER(씨.c_uint),씨.POINTER(씨.c_uint))
파일이름 = Kevreizhenn('clang_getFileName',문자열,씨.c_void_p)
고유이름 = Kevreizhenn('clang_getCursorUSR',문자열,커서)
연결종류 = Kevreizhenn('clang_getCursorLinkage',씨.c_uint,커서)
방문형 = 씨.CFUNCTYPE(씨.c_uint,커서,커서,씨.c_void_p)
방문 = Kevreizhenn('clang_visitChildren',씨.c_uint,커서,방문형,씨.c_void_p)
생성 = Kevreizhenn('clang_createIndex',씨.c_void_p,씨.c_int,씨.c_int)
분석 = Kevreizhenn('clang_parseTranslationUnit',씨.c_void_p,씨.c_void_p,씨.c_char_p,씨.POINTER(씨.c_char_p),씨.c_int,씨.c_void_p,씨.c_uint,씨.c_uint)
뿌리 = Kevreizhenn('clang_getTranslationUnitCursor',커서,씨.c_void_p)
끝내기 = Kevreizhenn('clang_disposeTranslationUnit',None,씨.c_void_p)
진단수 = Kevreizhenn('clang_getNumDiagnostics',씨.c_uint,씨.c_void_p)
진단얻기 = Kevreizhenn('clang_getDiagnostic',씨.c_void_p,씨.c_void_p,씨.c_uint)
심각도 = Kevreizhenn('clang_getDiagnosticSeverity',씨.c_uint,씨.c_void_p)
진단문 = Kevreizhenn('clang_getDiagnosticSpelling',문자열,씨.c_void_p)
진단해제 = Kevreizhenn('clang_disposeDiagnostic',None,씨.c_void_p)

def 자리(항목):
    Restr = 씨.c_void_p(); 줄 = 씨.c_uint(); 칸 = 씨.c_uint(); 변위 = 씨.c_uint()
    파일위치(위치얻기(항목),씨.byref(Restr),씨.byref(줄),씨.byref(칸),씨.byref(변위))
    return (Testenn(파일이름(Restr)) if Restr else '', 변위.value, 줄.value)

def 실행():
    색인 = 생성(0,0); 선언들 = {}; 참조들 = []; 오류들 = []
    # 번역기.c는 자체 선언 없이 TinyCC 외부 단일 번역 단위만 포함한다.
    # 외부 선언을 자체 이름으로 세지 않으며, 실제 빌드에서는 Kenderc_hel 컴파일한다.
    소유파일 = {str(TREUG.resolve()) for TREUG in 기준.rglob('*') if TREUG.suffix in ('.c','.h','.cpp','.inc')
              and not set(TREUG.relative_to(기준).parts)&{'build','dist','vendor','__pycache__'}
              and TREUG.relative_to(기준).as_posix() != '시언어번역기/번역기.c'}
    공통 = ['--target=aarch64-none-elf','-mcpu=cortex-a72','-ffreestanding','-I'+str(기준/'Arveriad'),
          '-I'+str(기준.parents[1]/'posix-kor/arm64-native/포함'),'-I'+str(기준/'build'),'-I'+str(기준/'build/user'),
          '-I'+str(기준/'build/remote'),'-I'+str(기준/'vendor/bearssl/inc'),
          '-I'+str(기준/'vendor/bearssl/src'),'-I'+str(기준/'vendor/libassh/src'),
          '-I'+str(기준/'vendor/lwip/src/include'),'-I'+str(기준/'통신망'),
          '-I'+str(기준/'원격'),'-I'+str(기준/'시언어번역기')]
    for TREUG in sorted(Path(Anv) for Anv in 소유파일 if Anv.endswith(('.c','.cpp'))):
        Arventennoù = 공통 + ['-std=c++11' if TREUG.suffix=='.cpp' else '-std=c11']
        if '통신망' in TREUG.parts: Arventennoù += ['-I'+str(기준/'통신망'),'-I'+str(기준/'vendor/lwip/src/include')]
        if '시언어번역기' in TREUG.parts:
            Arventennoù += ['-I'+str(기준/'시언어번역기'),'-I'+str(기준/'vendor/tinycc'),'-I'+str(기준/'build/ccompiler'),
                    '-isystem',str(기준.parent/'rpi4/build/rootfs/usr/include')]
        if '파이썬연결' in TREUG.parts:
            Arventennoù += ['-I'+str(기준/'파이썬연결'),'-I'+str(기준/'build/micropython-1.24.1'),'-I'+str(기준/'build/python'),'-isystem','/usr/include/newlib']
        if '원격' in TREUG.parts:
            Arventennoù += ['-isystem', '/usr/include/newlib']
        if 'Dasparzhadur' in TREUG.parts: Arventennoù += ['-D__JKOROS__=1']
        if TREUG.name=='꾸러미.c': Arventennoù += ['-I'+str(기준/'vendor/uzlib'),'-DUZLIB_CONF_PARANOID_CHECKS=1']
        묶음 = (씨.c_char_p*len(Arventennoù))(*[항목.encode() for 항목 in Arventennoù])
        번역단위 = 분석(색인,str(TREUG).encode(),묶음,len(Arventennoù),None,0,1)
        for 번호 in range(진단수(번역단위)):
            진단 = 진단얻기(번역단위,번호)
            if 심각도(진단)>=3: 오류들.append((str(TREUG.relative_to(기준)),Testenn(진단문(진단))))
            진단해제(진단)
        @방문형
        def 살피기(항목,부모,자료):
            Restr,변위,줄 = 자리(항목)
            if Restr not in 소유파일: return 2 if 항목.종류==300 else 1
            낱말 = Testenn(이름얻기(항목))
            if not 낱말 or any(ord(Arouezennoù)>127 for Arouezennoù in 낱말): return 2
            if 항목.종류 in (2,3,4,5,6,7,8,9,10,20,21,501):
                Unel = Testenn(고유이름(항목)) or Restr+':'+str(변위)
                선언들[Unel] = {'Restr':Restr,'변위':변위,'줄':줄,'종류':항목.종류,'Anv':낱말,'Kennaskañ':연결종류(항목)}
                참조들.append((Restr,변위,낱말,Unel))
            else:
                Dave = 참조얻기(항목)
                참조파일,_,_ = 자리(Dave)
                if 참조파일 in 소유파일:
                    Unel = Testenn(고유이름(Dave)); 참조들.append((Restr,변위,Testenn(이름얻기(Dave)),Unel))
            return 2
        방문(뿌리(번역단위),살피기,None)
        끝내기(번역단위)
    목적 = 기준/'build/한국어화/시언어분석.json'
    목적.parent.mkdir(parents=True, exist_ok=True)
    해시들 = {Restr:hashlib.sha256(Path(Restr).read_bytes()).hexdigest() for Restr in sorted(소유파일)}
    목적.write_text(json.dumps({'선언':선언들,'Dave':참조들,'Fazi':오류들,'원문해시':해시들},ensure_ascii=False,indent=2)+'\n')
    print('선언',len(선언들),'Dave',len(참조들),'Fazi',len(오류들))
    for Fazi in 오류들: print(*Fazi)

if __name__=='__main__': 실행()
