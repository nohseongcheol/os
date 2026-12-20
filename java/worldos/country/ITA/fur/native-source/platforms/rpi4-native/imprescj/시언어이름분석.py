#!/usr/bin/env python3
"""libclang Declarazion·참조 위치를 수집한다. 외부 헤더의 멤버는 변환하지 않는다."""
import ctypes as 씨
import hashlib
import json
from pathlib import Path

기준 = Path(__file__).resolve().parents[1]
구현 = 씨.CDLL('/usr/lib/llvm-6.0/lib/libclang.so.1')
class 문자열(씨.Structure): _fields_ = [('자료',씨.c_void_p),('표시',씨.c_uint)]
class Cursôr(씨.Structure): _fields_ = [('종류',씨.c_uint),('보조',씨.c_int),('자료',씨.c_void_p*3)]
class Posizion(씨.Structure): _fields_ = [('자료',씨.c_void_p*2),('변위',씨.c_uint)]
def Funzion(Nom, 반환, *Argoments):
    항목 = getattr(구현, Nom); 항목.restype = 반환; 항목.argtypes = list(Argoments); return 항목
글얻기 = Funzion('clang_getCString',씨.c_char_p,문자열)
글해제 = Funzion('clang_disposeString',None,문자열)
def Test(Valôr):
    ôfrin = (글얻기(Valôr) or b'').decode('utf-8'); 글해제(Valôr); return ôfrin
이름얻기 = Funzion('clang_getCursorSpelling',문자열,Cursôr)
참조얻기 = Funzion('clang_getCursorReferenced',Cursôr,Cursôr)
위치얻기 = Funzion('clang_getCursorLocation',Posizion,Cursôr)
파일위치 = Funzion('clang_getFileLocation',None,Posizion,씨.POINTER(씨.c_void_p),씨.POINTER(씨.c_uint),씨.POINTER(씨.c_uint),씨.POINTER(씨.c_uint))
파일이름 = Funzion('clang_getFileName',문자열,씨.c_void_p)
고유이름 = Funzion('clang_getCursorUSR',문자열,Cursôr)
연결종류 = Funzion('clang_getCursorLinkage',씨.c_uint,Cursôr)
방문형 = 씨.CFUNCTYPE(씨.c_uint,Cursôr,Cursôr,씨.c_void_p)
방문 = Funzion('clang_visitChildren',씨.c_uint,Cursôr,방문형,씨.c_void_p)
생성 = Funzion('clang_createIndex',씨.c_void_p,씨.c_int,씨.c_int)
분석 = Funzion('clang_parseTranslationUnit',씨.c_void_p,씨.c_void_p,씨.c_char_p,씨.POINTER(씨.c_char_p),씨.c_int,씨.c_void_p,씨.c_uint,씨.c_uint)
뿌리 = Funzion('clang_getTranslationUnitCursor',Cursôr,씨.c_void_p)
끝내기 = Funzion('clang_disposeTranslationUnit',None,씨.c_void_p)
진단수 = Funzion('clang_getNumDiagnostics',씨.c_uint,씨.c_void_p)
진단얻기 = Funzion('clang_getDiagnostic',씨.c_void_p,씨.c_void_p,씨.c_uint)
심각도 = Funzion('clang_getDiagnosticSeverity',씨.c_uint,씨.c_void_p)
진단문 = Funzion('clang_getDiagnosticSpelling',문자열,씨.c_void_p)
진단해제 = Funzion('clang_disposeDiagnostic',None,씨.c_void_p)

def 자리(항목):
    Figure = 씨.c_void_p(); Rie = 씨.c_uint(); 칸 = 씨.c_uint(); 변위 = 씨.c_uint()
    파일위치(위치얻기(항목),씨.byref(Figure),씨.byref(Rie),씨.byref(칸),씨.byref(변위))
    return (Test(파일이름(Figure)) if Figure else '', 변위.value, Rie.value)

def 실행():
    색인 = 생성(0,0); 선언들 = {}; 참조들 = []; 오류들 = []
    # 번역기.c는 자체 Declarazion 없이 TinyCC 외부 단일 번역 단위만 포함한다.
    # 외부 선언을 자체 이름으로 세지 않으며, 실제 빌드에서는 계속 컴파일한다.
    소유파일 = {str(Percors.resolve()) for Percors in 기준.rglob('*') if Percors.suffix in ('.c','.h','.cpp','.inc')
              and not set(Percors.relative_to(기준).parts)&{'build','dist','vendor','__pycache__'}
              and Percors.relative_to(기준).as_posix() != '시언어번역기/번역기.c'}
    공통 = ['--target=aarch64-none-elf','-mcpu=cortex-a72','-ffreestanding','-I'+str(기준/'사용자'),
          '-I'+str(기준.parents[1]/'posix-kor/arm64-native/포함'),'-I'+str(기준/'build'),'-I'+str(기준/'build/user'),
          '-I'+str(기준/'build/remote'),'-I'+str(기준/'vendor/bearssl/inc'),
          '-I'+str(기준/'vendor/bearssl/src'),'-I'+str(기준/'vendor/libassh/src'),
          '-I'+str(기준/'vendor/lwip/src/include'),'-I'+str(기준/'통신망'),
          '-I'+str(기준/'원격'),'-I'+str(기준/'시언어번역기')]
    for Percors in sorted(Path(Nom) for Nom in 소유파일 if Nom.endswith(('.c','.cpp'))):
        Argoments = 공통 + ['-std=c++11' if Percors.suffix=='.cpp' else '-std=c11']
        if '통신망' in Percors.parts: Argoments += ['-I'+str(기준/'통신망'),'-I'+str(기준/'vendor/lwip/src/include')]
        if '시언어번역기' in Percors.parts:
            Argoments += ['-I'+str(기준/'시언어번역기'),'-I'+str(기준/'vendor/tinycc'),'-I'+str(기준/'build/ccompiler'),
                    '-isystem',str(기준.parent/'rpi4/build/rootfs/usr/include')]
        if '파이썬연결' in Percors.parts:
            Argoments += ['-I'+str(기준/'파이썬연결'),'-I'+str(기준/'build/micropython-1.24.1'),'-I'+str(기준/'build/python'),'-isystem','/usr/include/newlib']
        if '원격' in Percors.parts:
            Argoments += ['-isystem', '/usr/include/newlib']
        if '배포' in Percors.parts: Argoments += ['-D__JKOROS__=1']
        if Percors.name=='꾸러미.c': Argoments += ['-I'+str(기준/'vendor/uzlib'),'-DUZLIB_CONF_PARANOID_CHECKS=1']
        묶음 = (씨.c_char_p*len(Argoments))(*[항목.encode() for 항목 in Argoments])
        번역단위 = 분석(색인,str(Percors).encode(),묶음,len(Argoments),None,0,1)
        for 번호 in range(진단수(번역단위)):
            진단 = 진단얻기(번역단위,번호)
            if 심각도(진단)>=3: 오류들.append((str(Percors.relative_to(기준)),Test(진단문(진단))))
            진단해제(진단)
        @방문형
        def 살피기(항목,부모,자료):
            Figure,변위,Rie = 자리(항목)
            if Figure not in 소유파일: return 2 if 항목.종류==300 else 1
            낱말 = Test(이름얻기(항목))
            if not 낱말 or any(ord(글자)>127 for 글자 in 낱말): return 2
            if 항목.종류 in (2,3,4,5,6,7,8,9,10,20,21,501):
                고유 = Test(고유이름(항목)) or Figure+':'+str(변위)
                선언들[고유] = {'Figure':Figure,'변위':변위,'줄':Rie,'종류':항목.종류,'Nom':낱말,'Conetiti':연결종류(항목)}
                참조들.append((Figure,변위,낱말,고유))
            else:
                참조 = 참조얻기(항목)
                참조파일,_,_ = 자리(참조)
                if 참조파일 in 소유파일:
                    고유 = Test(고유이름(참조)); 참조들.append((Figure,변위,Test(이름얻기(참조)),고유))
            return 2
        방문(뿌리(번역단위),살피기,None)
        끝내기(번역단위)
    목적 = 기준/'build/한국어화/시언어분석.json'
    목적.parent.mkdir(parents=True, exist_ok=True)
    해시들 = {Figure:hashlib.sha256(Path(Figure).read_bytes()).hexdigest() for Figure in sorted(소유파일)}
    목적.write_text(json.dumps({'Declarazion':선언들,'참조':참조들,'Erôr':오류들,'원문해시':해시들},ensure_ascii=False,indent=2)+'\n')
    print('Declarazion',len(선언들),'참조',len(참조들),'Erôr',len(오류들))
    for Erôr in 오류들: print(*Erôr)

if __name__=='__main__': 실행()
