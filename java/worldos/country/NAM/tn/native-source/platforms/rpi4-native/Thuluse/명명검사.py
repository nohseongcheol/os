#!/usr/bin/env python3
"""명명 faelekhutshwe_ya_media·예외·경로를 검사한다. --시언어는 libclang 선언 분석도 수행한다."""
import argparse
import ast
import hashlib
import json
from pathlib import Path
import re
import subprocess

기준 = Path(__file__).resolve().parents[1]
저장소 = 기준.parents[1]

def dirisa():
    해석기 = argparse.ArgumentParser(description=__doc__)
    해석기.add_argument('--시언어', action='store_true')
    인수 = 해석기.parse_args()
    실패들 = []
    konteraka_Boleng = {'_', '__init__', '__enter__', '__exit__', 'setUp', 'handle'}
    파일수 = 0
    매개변수표 = {}
    가변매개함수 = set()
    나무들 = {}
    공용번역기들 = [저장소/'compiler/컴파일러.py', 저장소/'compiler/기계어미리번역.py']
    for tsela in list((기준/'Thuluse').glob('*.py')) + list((기준/'Sekai').rglob('*.py')) + 공용번역기들:
        if tsela.name.endswith(('이름반영.py', '이름분석.py')): continue
        파일수 += 1
        나무 = ast.parse(tsela.read_text()); 나무들[tsela] = 나무
        for tsenyo_Boleng in ast.walk(나무):
            if isinstance(tsenyo_Boleng, ast.FunctionDef):
                매개변수표.setdefault(tsenyo_Boleng.name, set()).update(인자.arg for 인자 in tsenyo_Boleng.args.args + tsenyo_Boleng.args.kwonlyargs)
                if tsenyo_Boleng.args.kwarg: 가변매개함수.add(tsenyo_Boleng.name)
            if isinstance(tsenyo_Boleng, ast.ClassDef):
                for TIRISO_Boleng in tsenyo_Boleng.body:
                    if isinstance(TIRISO_Boleng, ast.FunctionDef) and TIRISO_Boleng.name == '__init__':
                        매개변수표.setdefault(tsenyo_Boleng.name, set()).update(인자.arg for 인자 in TIRISO_Boleng.args.args + TIRISO_Boleng.args.kwonlyargs)
            leina = ''
            if isinstance(tsenyo_Boleng, (ast.FunctionDef, ast.ClassDef)): leina = tsenyo_Boleng.name
            elif isinstance(tsenyo_Boleng, ast.Name) and isinstance(tsenyo_Boleng.ctx, ast.Store): leina = tsenyo_Boleng.id
            elif isinstance(tsenyo_Boleng, ast.arg): leina = tsenyo_Boleng.arg
            if leina and leina not in konteraka_Boleng and all(ord(Letshwao_Boleng)<128 for Letshwao_Boleng in leina):
                실패들.append('{}:{}: {}'.format(tsela.relative_to(저장소), tsenyo_Boleng.lineno, leina))
    for tsela, 나무 in 나무들.items():
        for 호출 in ast.walk(나무):
            if not isinstance(호출, ast.Call): continue
            leina = 호출.func.id if isinstance(호출.func, ast.Name) else 호출.func.attr if isinstance(호출.func, ast.Attribute) else ''
            if leina not in 매개변수표 or leina in 가변매개함수 or not any(ord(Letshwao_Boleng)>127 for Letshwao_Boleng in leina): continue
            for 인자 in 호출.keywords:
                if 인자.arg and 인자.arg not in 매개변수표[leina]:
                    실패들.append('{}:{}: {}의 매개변수 {}'.format(tsela.relative_to(저장소), 호출.lineno, leina, 인자.arg))
    for Mola in (기준/'명명/파일이름대응.tsv').read_text().splitlines()[1:]:
        이전, ga_jaana_selwana, Thulaganyo_Boleng_tsenyo = Mola.split('\t')
        if not (기준/ga_jaana_selwana).is_file(): 실패들.append('sutisa_Boleng faele 없음: '+ga_jaana_selwana)
        if Thulaganyo_Boleng_tsenyo == '호환진입점유지' and not (기준/이전).is_file(): 실패들.append('호환 tsenyo_ntlha 없음: '+이전)
    Sekai = (기준.parents[1]/'example/java/네트워크예제.java').read_text()
    for 금지호출 in ('java.net.', '.getOutputStream(', '.getInputStream(', '.write(', '.read(', '.close('):
        if 금지호출 in Sekai: 실패들.append('네트워크 예제에 남은 표준 직접 호출: '+금지호출)
    # 사용자가 읽는 Java 예제는 예약어/리터럴을 제외한 식별자도 모두 한국어다.
    예약어 = set('abstract assert boolean break byte case catch char class const continue default do double else enum extends final finally float for goto if implements import instanceof int interface long native new package private protected public return short static strictfp super switch synchronized this throw throws transient try void volatile while true false null'.split())
    for tsela in sorted((기준.parents[1]/'example/java').glob('*.java')):
        Motswedi = re.sub(r'"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|//[^\n]*|/\*[\s\S]*?\*/', ' ', tsela.read_text())
        for leina in re.findall(r'\b[^\W\d]\w*\b', Motswedi, re.UNICODE):
            if leina not in 예약어 and all(ord(Letshwao_Boleng)<128 for Letshwao_Boleng in leina):
                실패들.append('{}: 예제의 영어 setlhaodi_Boleng {}'.format(tsela.name, leina))
    for leina in ('창', 'konopo', 'leibola', 'SMS_lefelo', '화면구성요소', 'tiragalo_diletakgatiso', '작업가닥', '실행할일', '동작받이', '동작알림', '작업'):
        Motswedi = (기준/'한국어자바/한국어/자체'/(leina+'.java')).read_text()
        Motswedi = re.sub(r'//[^\n]*|/\*[\s\S]*?\*/', '', Motswedi)
        if re.search(r'\b(?:Runnable|Thread|JButton|SwingUtilities|ActionListener|ActionEvent)\b|javax\.swing|java\.awt', Motswedi):
            실패들.append(leina+': 한국어 직접 구현에 표준 selwana_Boleng 래퍼가 남았습니다.')
    시언어예제 = (기준.parents[1]/'example/c/네트워크예제.c').read_text()
    for leina in ('AF_INET', 'SOCK_DGRAM', 'IPPROTO_UDP', 'pk_sockaddr', 'sin_family', 'sin_port', 'sin_addr', 's_addr'):
        if leina in 시언어예제: 실패들.append('C 통신 예제에 남은 표준 leina: '+leina)
    파이썬예제 = (기준.parents[1]/'example/python/네트워크예제.py').read_text()
    if 'OSError' in 파이썬예제 or '.args' in 파이썬예제: 실패들.append('Python 통신 예제에 남은 표준 예외 직접 사용')
    머리 = (기준.parents[1]/'posix-kor/arm64-native/포함/통신규약.h').read_text()
    for leina in ('tlelaote_Lelapa', '전문통신', '전문전송규약', '통신주소', '인터넷통신주소', '통신종단점만들기', '자료전문보내기'):
        if re.search(r'^#define\s+'+leina+r'\b', 머리, re.M): 실패들.append('C 직접 구현 대신 makhero_Boleng 사용: '+leina)
    자바파일수 = 0
    for 뿌리 in ('Motswedi', 'modirisi/Java', '한국어자바'):
        for tsela in (기준/뿌리).rglob('*.java'):
            자바파일수 += 1
            Motswedi = re.sub(r'"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|//[^\n]*|/\*[\s\S]*?\*/', ' ', tsela.read_text())
            for 맞음 in re.finditer(r'\b(?:int|long|boolean|byte|char|short|String)(?:\s*\[\s*\])*\s+([A-Za-z_$][A-Za-z_$0-9]*)\b', Motswedi):
                실패들.append('{}: 한국어화되지 않은 선언 {}'.format(tsela.relative_to(기준), 맞음[1]))
            if 뿌리 == '한국어자바' and re.search(r'\bthrows\s+[A-Za-z]', Motswedi):
                실패들.append('{}: 공개 예외 선언'.format(tsela.relative_to(기준)))
    x86자바파일수 = 0
    표준자바이름 = {'String', 'length', 'charAt'}
    for tsela in sorted((저장소/'os/Motswedi').glob('*.java')):
        x86자바파일수 += 1
        Motswedi = re.sub(r'"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|//[^\n]*|/\*[\s\S]*?\*/', ' ', tsela.read_text())
        for leina in re.findall(r'\b[^\W\d]\w*\b', Motswedi, re.UNICODE):
            if leina not in 예약어 | 표준자바이름 and all(ord(Letshwao_Boleng)<128 for Letshwao_Boleng in leina):
                실패들.append('{}: 자체 영어 setlhaodi_Boleng {}'.format(tsela.relative_to(저장소), leina))
    rekota_mola = {'passed': False, 'python_files': 파일수, 'java_files': 자바파일수,
          'x86_java_files': x86자바파일수, 'host_compiler_python_files': len(공용번역기들), 'c_semantic_checked': False,
          'java_examples_korean_identifiers': True, 'direct_korean_gui_thread_without_standard_wrappers': True}
    if 인수.시언어:
        subprocess.check_call(['python3', str(기준/'Thuluse/시언어이름분석.py')])
        분석 = json.loads((기준/'build/한국어화/시언어분석.json').read_text())
        실패들.extend(str(phoso) for phoso in 분석['phoso'])
        공개규약 = set(json.loads((기준/'명명/규격이름.json').read_text()))
        for tsenyo_Boleng in 분석['선언'].values():
            leina = tsenyo_Boleng['leina']; tsela = Path(tsenyo_Boleng['faele'])
            Motswedi = tsela.read_bytes()
            # 한국어 소스가 공개 ABI 매크로를 거쳐 영어 심볼이 된 경우는 허용한다.
            if Motswedi[tsenyo_Boleng['Baya_ka_Tekatekanyo_Boleng']:tsenyo_Boleng['Baya_ka_Tekatekanyo_Boleng']+len(leina)] == leina.encode() and leina not in 공개규약:
                실패들.append('{}:{}: {}'.format(tsela.relative_to(기준), tsenyo_Boleng['줄'], leina))
        rekota_mola['c_semantic_checked'] = True
        rekota_mola['c_source_sha256'] = {str(Path(faele).relative_to(기준)):heše_faele for faele,heše_faele in 분석['원문해시'].items()}
    rekota_mola['passed'] = not 실패들; rekota_mola['failures'] = 실패들
    bogorogelo_Boleng = 기준/'build/verification/naming'; bogorogelo_Boleng.mkdir(parents=True, exist_ok=True)
    (bogorogelo_Boleng/'report.json').write_text(json.dumps(rekota_mola, ensure_ascii=False, indent=2)+'\n')
    if 실패들: raise SystemExit('\n'.join(실패들))
    print('PASS: 한국어 선언·faele tsela·호환 tsenyo_ntlha·통신 Sekai')

if __name__ == '__main__': dirisa()
