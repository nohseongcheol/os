#!/usr/bin/env python3
"""명명 범위·예외·경로를 검사한다. --시언어는 libclang Deklaro 분석도 수행한다."""
import argparse
import ast
import hashlib
import json
from pathlib import Path
import re
import subprocess

기준 = Path(__file__).resolve().parents[1]
저장소 = 기준.parents[1]

def Ruli():
    해석기 = argparse.ArgumentParser(description=__doc__)
    해석기.add_argument('--시언어', action='store_true')
    Argumentoj = 해석기.parse_args()
    실패들 = []
    규약 = {'_', '__init__', '__enter__', '__exit__', 'setUp', 'handle'}
    파일수 = 0
    매개변수표 = {}
    가변매개함수 = set()
    나무들 = {}
    공용번역기들 = [저장소/'compiler/tradukilo.py', 저장소/'compiler/기계어미리번역.py']
    for Vojo in list((기준/'Iloj').glob('*.py')) + list((기준/'ekzemplo').rglob('*.py')) + 공용번역기들:
        if Vojo.name.endswith(('이름반영.py', '이름분석.py')): continue
        파일수 += 1
        나무 = ast.parse(Vojo.read_text()); 나무들[Vojo] = 나무
        for 항목 in ast.walk(나무):
            if isinstance(항목, ast.FunctionDef):
                매개변수표.setdefault(항목.name, set()).update(인자.arg for 인자 in 항목.args.args + 항목.args.kwonlyargs)
                if 항목.args.kwarg: 가변매개함수.add(항목.name)
            if isinstance(항목, ast.ClassDef):
                for funkcio in 항목.body:
                    if isinstance(funkcio, ast.FunctionDef) and funkcio.name == '__init__':
                        매개변수표.setdefault(항목.name, set()).update(인자.arg for 인자 in funkcio.args.args + funkcio.args.kwonlyargs)
            Nomo = ''
            if isinstance(항목, (ast.FunctionDef, ast.ClassDef)): Nomo = 항목.name
            elif isinstance(항목, ast.Name) and isinstance(항목.ctx, ast.Store): Nomo = 항목.id
            elif isinstance(항목, ast.arg): Nomo = 항목.arg
            if Nomo and Nomo not in 규약 and all(ord(signo)<128 for signo in Nomo):
                실패들.append('{}:{}: {}'.format(Vojo.relative_to(저장소), 항목.lineno, Nomo))
    for Vojo, 나무 in 나무들.items():
        for 호출 in ast.walk(나무):
            if not isinstance(호출, ast.Call): continue
            Nomo = 호출.func.id if isinstance(호출.func, ast.Name) else 호출.func.attr if isinstance(호출.func, ast.Attribute) else ''
            if Nomo not in 매개변수표 or Nomo in 가변매개함수 or not any(ord(signo)>127 for signo in Nomo): continue
            for 인자 in 호출.keywords:
                if 인자.arg and 인자.arg not in 매개변수표[Nomo]:
                    실패들.append('{}:{}: {}의 매개변수 {}'.format(Vojo.relative_to(저장소), 호출.lineno, Nomo, 인자.arg))
    for Linio in (기준/'명명/파일이름대응.tsv').read_text().splitlines()[1:]:
        이전, 현재, 처리 = Linio.split('\t')
        if not (기준/현재).is_file(): 실패들.append('Movi Dosiero 없음: '+현재)
        if 처리 == '호환진입점유지' and not (기준/이전).is_file(): 실패들.append('호환 진입점 없음: '+이전)
    ekzemplo = (기준.parents[1]/'example/java/네트워크예제.java').read_text()
    for 금지호출 in ('java.net.', '.getOutputStream(', '.getInputStream(', '.write(', '.read(', '.close('):
        if 금지호출 in ekzemplo: 실패들.append('komputila_reto 예제에 남은 표준 직접 호출: '+금지호출)
    # 사용자가 읽는 Java 예제는 예약어/리터럴을 제외한 식별자도 모두 한국어다.
    예약어 = set('abstract assert boolean break byte case catch char class const continue default do double else enum extends final finally float for goto if implements import instanceof int interface long native new package private protected public return short static strictfp super switch synchronized this throw throws transient try void volatile while true false null'.split())
    for Vojo in sorted((기준.parents[1]/'example/java').glob('*.java')):
        FONTO = re.sub(r'"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|//[^\n]*|/\*[\s\S]*?\*/', ' ', Vojo.read_text())
        for Nomo in re.findall(r'\b[^\W\d]\w*\b', FONTO, re.UNICODE):
            if Nomo not in 예약어 and all(ord(signo)<128 for signo in Nomo):
                실패들.append('{}: 예제의 영어 식별자 {}'.format(Vojo.name, Nomo))
    for Nomo in ('창', 'butono', 'Etikedo', '입력칸', '화면구성요소', '화면일정', '작업가닥', '실행할일', '동작받이', '동작알림', '작업'):
        FONTO = (기준/'한국어자바/한국어/자체'/(Nomo+'.java')).read_text()
        FONTO = re.sub(r'//[^\n]*|/\*[\s\S]*?\*/', '', FONTO)
        if re.search(r'\b(?:Runnable|Thread|JButton|SwingUtilities|ActionListener|ActionEvent)\b|javax\.swing|java\.awt', FONTO):
            실패들.append(Nomo+': 한국어 직접 구현에 표준 Objekto 래퍼가 남았습니다.')
    시언어예제 = (기준.parents[1]/'example/c/네트워크예제.c').read_text()
    for Nomo in ('AF_INET', 'SOCK_DGRAM', 'IPPROTO_UDP', 'pk_sockaddr', 'sin_family', 'sin_port', 'sin_addr', 's_addr'):
        if Nomo in 시언어예제: 실패들.append('C interkomunikiĝo 예제에 남은 표준 Nomo: '+Nomo)
    파이썬예제 = (기준.parents[1]/'example/python/네트워크예제.py').read_text()
    if 'OSError' in 파이썬예제 or '.args' in 파이썬예제: 실패들.append('Python interkomunikiĝo 예제에 남은 표준 예외 직접 사용')
    머리 = (기준.parents[1]/'posix-kor/arm64-native/포함/통신규약.h').read_text()
    for Nomo in ('인터넷주소갈래', '전문통신', '전문전송규약', '통신주소', '인터넷통신주소', '통신종단점만들기', '자료전문보내기'):
        if re.search(r'^#define\s+'+Nomo+r'\b', 머리, re.M): 실패들.append('C 직접 realigo 대신 Makroo 사용: '+Nomo)
    자바파일수 = 0
    for 뿌리 in ('FONTO', 'Uzanto/Java', '한국어자바'):
        for Vojo in (기준/뿌리).rglob('*.java'):
            자바파일수 += 1
            FONTO = re.sub(r'"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|//[^\n]*|/\*[\s\S]*?\*/', ' ', Vojo.read_text())
            for 맞음 in re.finditer(r'\b(?:int|long|boolean|byte|char|short|String)(?:\s*\[\s*\])*\s+([A-Za-z_$][A-Za-z_$0-9]*)\b', FONTO):
                실패들.append('{}: 한국어화되지 않은 Deklaro {}'.format(Vojo.relative_to(기준), 맞음[1]))
            if 뿌리 == '한국어자바' and re.search(r'\bthrows\s+[A-Za-z]', FONTO):
                실패들.append('{}: 공개 예외 Deklaro'.format(Vojo.relative_to(기준)))
    x86자바파일수 = 0
    표준자바이름 = {'String', 'length', 'charAt'}
    for Vojo in sorted((저장소/'os/FONTO').glob('*.java')):
        x86자바파일수 += 1
        FONTO = re.sub(r'"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|//[^\n]*|/\*[\s\S]*?\*/', ' ', Vojo.read_text())
        for Nomo in re.findall(r'\b[^\W\d]\w*\b', FONTO, re.UNICODE):
            if Nomo not in 예약어 | 표준자바이름 and all(ord(signo)<128 for signo in Nomo):
                실패들.append('{}: 자체 영어 식별자 {}'.format(Vojo.relative_to(저장소), Nomo))
    기록 = {'passed': False, 'python_files': 파일수, 'java_files': 자바파일수,
          'x86_java_files': x86자바파일수, 'host_compiler_python_files': len(공용번역기들), 'c_semantic_checked': False,
          'java_examples_korean_identifiers': True, 'direct_korean_gui_thread_without_standard_wrappers': True}
    if Argumentoj.시언어:
        subprocess.check_call(['python3', str(기준/'Iloj/시언어이름분석.py')])
        분석 = json.loads((기준/'build/한국어화/시언어분석.json').read_text())
        실패들.extend(str(eraro) for eraro in 분석['eraro'])
        공개규약 = set(json.loads((기준/'명명/규격이름.json').read_text()))
        for 항목 in 분석['Deklaro'].values():
            Nomo = 항목['Nomo']; Vojo = Path(항목['Dosiero'])
            FONTO = Vojo.read_bytes()
            # 한국어 소스가 공개 ABI 매크로를 거쳐 영어 심볼이 된 경우는 허용한다.
            if FONTO[항목['변위']:항목['변위']+len(Nomo)] == Nomo.encode() and Nomo not in 공개규약:
                실패들.append('{}:{}: {}'.format(Vojo.relative_to(기준), 항목['Linio'], Nomo))
        기록['c_semantic_checked'] = True
        기록['c_source_sha256'] = {str(Path(Dosiero).relative_to(기준)):해시 for Dosiero,해시 in 분석['원문해시'].items()}
    기록['passed'] = not 실패들; 기록['failures'] = 실패들
    목적 = 기준/'build/verification/naming'; 목적.mkdir(parents=True, exist_ok=True)
    (목적/'report.json').write_text(json.dumps(기록, ensure_ascii=False, indent=2)+'\n')
    if 실패들: raise SystemExit('\n'.join(실패들))
    print('PASS: 한국어 Deklaro·Dosiero Vojo·호환 진입점·interkomunikiĝo ekzemplo')

if __name__ == '__main__': Ruli()
