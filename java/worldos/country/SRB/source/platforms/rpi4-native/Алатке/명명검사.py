#!/usr/bin/env python3
"""명명 клип·изузетак·경로를 검사한다. --시언어는 libclang декларација 분석도 수행한다."""
import argparse
import ast
import hashlib
import json
from pathlib import Path
import re
import subprocess

пројектовати_корен = Path(__file__).resolve().parents[1]
депо_корен = пројектовати_корен.parents[1]

def Покрени():
    анализатор_48ee4b1b = argparse.ArgumentParser(description=__doc__)
    анализатор_48ee4b1b.add_argument('--시언어', action='store_true')
    Аргументи = анализатор_48ee4b1b.parse_args()
    실패들 = []
    случај_вриједност = {'_', '__init__', '__enter__', '__exit__', 'setUp', 'handle'}
    파일수 = 0
    параметар_табела = {}
    가변매개함수 = set()
    나무들 = {}
    공용번역기들 = [депо_корен/'compiler/Компајлер.py', депо_корен/'compiler/기계어미리번역.py']
    for ПУТАЊА in list((пројектовати_корен/'Алатке').glob('*.py')) + list((пројектовати_корен/'Примери').rglob('*.py')) + 공용번역기들:
        if ПУТАЊА.name.endswith(('이름반영.py', '이름분석.py')): continue
        파일수 += 1
        나무 = ast.parse(ПУТАЊА.read_text()); 나무들[ПУТАЊА] = 나무
        for унос_вриједност in ast.walk(나무):
            if isinstance(унос_вриједност, ast.FunctionDef):
                параметар_табела.setdefault(унос_вриједност.name, set()).update(параметар_аргумент.arg for параметар_аргумент in унос_вриједност.args.args + унос_вриједност.args.kwonlyargs)
                if унос_вриједност.args.kwarg: 가변매개함수.add(унос_вриједност.name)
            if isinstance(унос_вриједност, ast.ClassDef):
                for функција_вриједност in унос_вриједност.body:
                    if isinstance(функција_вриједност, ast.FunctionDef) and функција_вриједност.name == '__init__':
                        параметар_табела.setdefault(унос_вриједност.name, set()).update(параметар_аргумент.arg for параметар_аргумент in функција_вриједност.args.args + функција_вриједност.args.kwonlyargs)
            Назив = ''
            if isinstance(унос_вриједност, (ast.FunctionDef, ast.ClassDef)): Назив = унос_вриједност.name
            elif isinstance(унос_вриједност, ast.Name) and isinstance(унос_вриједност.ctx, ast.Store): Назив = унос_вриједност.id
            elif isinstance(унос_вриједност, ast.arg): Назив = унос_вриједност.arg
            if Назив and Назив not in случај_вриједност and all(ord(знак_вриједност)<128 for знак_вриједност in Назив):
                실패들.append('{}:{}: {}'.format(ПУТАЊА.relative_to(депо_корен), унос_вриједност.lineno, Назив))
    for ПУТАЊА, 나무 in 나무들.items():
        for 호출 in ast.walk(나무):
            if not isinstance(호출, ast.Call): continue
            Назив = 호출.func.id if isinstance(호출.func, ast.Name) else 호출.func.attr if isinstance(호출.func, ast.Attribute) else ''
            if Назив not in параметар_табела or Назив in 가변매개함수 or not any(ord(знак_вриједност)>127 for знак_вриједност in Назив): continue
            for параметар_аргумент in 호출.keywords:
                if параметар_аргумент.arg and параметар_аргумент.arg not in параметар_табела[Назив]:
                    실패들.append('{}:{}: {}의 매개변수 {}'.format(ПУТАЊА.relative_to(депо_корен), 호출.lineno, Назив, параметар_аргумент.arg))
    for Ред in (пројектовати_корен/'명명/파일이름대응.tsv').read_text().splitlines()[1:]:
        이전, актуелно_ставка, Процес_вриједност_унос = Ред.split('\t')
        if not (пројектовати_корен/актуелно_ставка).is_file(): 실패들.append('помаћи_вриједност Датотека 없음: '+актуелно_ставка)
        if Процес_вриједност_унос == '호환진입점유지' and not (пројектовати_корен/이전).is_file(): 실패들.append('호환 унос_поен 없음: '+이전)
    Примери = (пројектовати_корен.parents[1]/'example/java/네트워크예제.java').read_text()
    for 금지호출 in ('java.net.', '.getOutputStream(', '.getInputStream(', '.write(', '.read(', '.close('):
        if 금지호출 in Примери: 실패들.append('네트워크 예제에 남은 표준 직접 호출: '+금지호출)
    # 사용자가 읽는 Java 예제는 예약어/리터럴을 제외한 식별자도 모두 한국어다.
    예약어 = set('abstract assert boolean break byte case catch char class const continue default do double else enum extends final finally float for goto if implements import instanceof int interface long native new package private protected public return short static strictfp super switch synchronized this throw throws transient try void volatile while true false null'.split())
    for ПУТАЊА in sorted((пројектовати_корен.parents[1]/'example/java').glob('*.java')):
        ИЗВОР = re.sub(r'"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|//[^\n]*|/\*[\s\S]*?\*/', ' ', ПУТАЊА.read_text())
        for Назив in re.findall(r'\b[^\W\d]\w*\b', ИЗВОР, re.UNICODE):
            if Назив not in 예약어 and all(ord(знак_вриједност)<128 for знак_вриједност in Назив):
                실패들.append('{}: 예제의 영어 идентификатор_вриједност {}'.format(ПУТАЊА.name, Назив))
    for Назив in ('Прозор', 'дугме', 'Натпис', 'текстуално_поље', '화면구성요소', 'догађај_редослед', '작업가닥', '실행할일', '동작받이', '동작알림', '작업'):
        ИЗВОР = (пројектовати_корен/'한국어자바/한국어/자체'/(Назив+'.java')).read_text()
        ИЗВОР = re.sub(r'//[^\n]*|/\*[\s\S]*?\*/', '', ИЗВОР)
        if re.search(r'\b(?:Runnable|Thread|JButton|SwingUtilities|ActionListener|ActionEvent)\b|javax\.swing|java\.awt', ИЗВОР):
            실패들.append(Назив+': 한국어 직접 구현에 표준 објекат_вриједност 래퍼가 남았습니다.')
    시언어예제 = (пројектовати_корен.parents[1]/'example/c/네트워크예제.c').read_text()
    for Назив in ('AF_INET', 'SOCK_DGRAM', 'IPPROTO_UDP', 'pk_sockaddr', 'sin_family', 'sin_port', 'sin_addr', 's_addr'):
        if Назив in 시언어예제: 실패들.append('C комуникација 예제에 남은 표준 Назив: '+Назив)
    파이썬예제 = (пројектовати_корен.parents[1]/'example/python/네트워크예제.py').read_text()
    if 'OSError' in 파이썬예제 or '.args' in 파이썬예제: 실패들.append('Python комуникација 예제에 남은 표준 изузетак 직접 사용')
    머리 = (пројектовати_корен.parents[1]/'posix-kor/arm64-native/포함/통신규약.h').read_text()
    for Назив in ('облак_Породица', '전문통신', '전문전송규약', '통신주소', '인터넷통신주소', 'Направи_крајња_тачка', '자료전문보내기'):
        if re.search(r'^#define\s+'+Назив+r'\b', 머리, re.M): 실패들.append('C 직접 구현 대신 макро_вриједност 사용: '+Назив)
    자바파일수 = 0
    for корен_вриједност in ('ИЗВОР', 'корисник/Јава', '한국어자바'):
        for ПУТАЊА in (пројектовати_корен/корен_вриједност).rglob('*.java'):
            자바파일수 += 1
            ИЗВОР = re.sub(r'"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|//[^\n]*|/\*[\s\S]*?\*/', ' ', ПУТАЊА.read_text())
            for 맞음 in re.finditer(r'\b(?:int|long|boolean|byte|char|short|String)(?:\s*\[\s*\])*\s+([A-Za-z_$][A-Za-z_$0-9]*)\b', ИЗВОР):
                실패들.append('{}: 한국어화되지 않은 декларација {}'.format(ПУТАЊА.relative_to(пројектовати_корен), 맞음[1]))
            if корен_вриједност == '한국어자바' and re.search(r'\bthrows\s+[A-Za-z]', ИЗВОР):
                실패들.append('{}: 공개 изузетак декларација'.format(ПУТАЊА.relative_to(пројектовати_корен)))
    x86자바파일수 = 0
    표준자바이름 = {'String', 'length', 'charAt'}
    for ПУТАЊА in sorted((депо_корен/'os/ИЗВОР').glob('*.java')):
        x86자바파일수 += 1
        ИЗВОР = re.sub(r'"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|//[^\n]*|/\*[\s\S]*?\*/', ' ', ПУТАЊА.read_text())
        for Назив in re.findall(r'\b[^\W\d]\w*\b', ИЗВОР, re.UNICODE):
            if Назив not in 예약어 | 표준자바이름 and all(ord(знак_вриједност)<128 for знак_вриједност in Назив):
                실패들.append('{}: 자체 영어 идентификатор_вриједност {}'.format(ПУТАЊА.relative_to(депо_корен), Назив))
    евиденција_ред = {'passed': False, 'python_files': 파일수, 'java_files': 자바파일수,
          'x86_java_files': x86자바파일수, 'host_compiler_python_files': len(공용번역기들), 'c_semantic_checked': False,
          'java_examples_korean_identifiers': True, 'direct_korean_gui_thread_without_standard_wrappers': True}
    if Аргументи.시언어:
        subprocess.check_call(['python3', str(пројектовати_корен/'Алатке/시언어이름분석.py')])
        Анализа_вриједност = json.loads((пројектовати_корен/'build/한국어화/시언어분석.json').read_text())
        실패들.extend(str(ГРЕШКА) for ГРЕШКА in Анализа_вриједност['ГРЕШКА'])
        공개규약 = set(json.loads((пројектовати_корен/'명명/규격이름.json').read_text()))
        for унос_вриједност in Анализа_вриједност['декларација'].values():
            Назив = унос_вриједност['Назив']; ПУТАЊА = Path(унос_вриједност['Датотека'])
            ИЗВОР = ПУТАЊА.read_bytes()
            # 한국어 소스가 공개 ABI 매크로를 거쳐 영어 심볼이 된 경우는 허용한다.
            if ИЗВОР[унос_вриједност['Помак_вриједност']:унос_вриједност['Помак_вриједност']+len(Назив)] == Назив.encode() and Назив not in 공개규약:
                실패들.append('{}:{}: {}'.format(ПУТАЊА.relative_to(пројектовати_корен), унос_вриједност['Ред'], Назив))
        евиденција_ред['c_semantic_checked'] = True
        евиденција_ред['c_source_sha256'] = {str(Path(Датотека).relative_to(пројектовати_корен)):хеш_фајл for Датотека,хеш_фајл in Анализа_вриједност['원문해시'].items()}
    евиденција_ред['passed'] = not 실패들; евиденција_ред['failures'] = 실패들
    одредиште_вриједност = пројектовати_корен/'build/verification/naming'; одредиште_вриједност.mkdir(parents=True, exist_ok=True)
    (одредиште_вриједност/'report.json').write_text(json.dumps(евиденција_ред, ensure_ascii=False, indent=2)+'\n')
    if 실패들: raise SystemExit('\n'.join(실패들))
    print('PASS: 한국어 декларација·Датотека ПУТАЊА·호환 унос_поен·комуникација Примери')

if __name__ == '__main__': Покрени()
