#!/usr/bin/env python3
"""naamgeving clip·uitzondering·경로를 검사한다. --시언어는 libclang aangifte 분석도 수행한다."""
import argparse
import ast
import hashlib
import json
from pathlib import Path
import re
import subprocess

Taken_wortel = Path(__file__).resolve().parents[1]
opslagplaats_wortel = Taken_wortel.parents[1]

def starten():
    parser_48ee4b1b = argparse.ArgumentParser(description=__doc__)
    parser_48ee4b1b.add_argument('--C_Taal', action='store_true')
    argumenten = parser_48ee4b1b.parse_args()
    mislukkingen = []
    contractwaarde = {'_', '__init__', '__enter__', '__exit__', 'setUp', 'handle'}
    Bestand_AANTAL = 0
    parameter_tabel = {}
    functieMetVariabelAantalArgumenten = set()
    syntaxisboomknopen = {}
    gedeeldeCompilers = [opslagplaats_wortel/'compiler/compiler.py', opslagplaats_wortel/'compiler/Voorafcompiler.py']
    for pad in list((Taken_wortel/'hulpmiddelen').glob('*.py')) + list((Taken_wortel/'voorbeeld').rglob('*.py')) + gedeeldeCompilers:
        if pad.name.endswith(('이름반영.py', '이름분석.py')): continue
        Bestand_AANTAL += 1
        syntaxisboomknoop = ast.parse(pad.read_text()); syntaxisboomknopen[pad] = syntaxisboomknoop
        for invoer_WAARDE_962f286b in ast.walk(syntaxisboomknoop):
            if isinstance(invoer_WAARDE_962f286b, ast.FunctionDef):
                parameter_tabel.setdefault(invoer_WAARDE_962f286b.name, set()).update(parameter_argument.arg for parameter_argument in invoer_WAARDE_962f286b.args.args + invoer_WAARDE_962f286b.args.kwonlyargs)
                if invoer_WAARDE_962f286b.args.kwarg: functieMetVariabelAantalArgumenten.add(invoer_WAARDE_962f286b.name)
            if isinstance(invoer_WAARDE_962f286b, ast.ClassDef):
                for FUNCTIE_WAARDE in invoer_WAARDE_962f286b.body:
                    if isinstance(FUNCTIE_WAARDE, ast.FunctionDef) and FUNCTIE_WAARDE.name == '__init__':
                        parameter_tabel.setdefault(invoer_WAARDE_962f286b.name, set()).update(parameter_argument.arg for parameter_argument in FUNCTIE_WAARDE.args.args + FUNCTIE_WAARDE.args.kwonlyargs)
            Naam = ''
            if isinstance(invoer_WAARDE_962f286b, (ast.FunctionDef, ast.ClassDef)): Naam = invoer_WAARDE_962f286b.name
            elif isinstance(invoer_WAARDE_962f286b, ast.Name) and isinstance(invoer_WAARDE_962f286b.ctx, ast.Store): Naam = invoer_WAARDE_962f286b.id
            elif isinstance(invoer_WAARDE_962f286b, ast.arg): Naam = invoer_WAARDE_962f286b.arg
            if Naam and Naam not in contractwaarde and all(ord(teken_WAARDE)<128 for teken_WAARDE in Naam):
                mislukkingen.append('{}:{}: {}'.format(pad.relative_to(opslagplaats_wortel), invoer_WAARDE_962f286b.lineno, Naam))
    for pad, syntaxisboomknoop in syntaxisboomknopen.items():
        for roepAan in ast.walk(syntaxisboomknoop):
            if not isinstance(roepAan, ast.Call): continue
            Naam = roepAan.func.id if isinstance(roepAan.func, ast.Name) else roepAan.func.attr if isinstance(roepAan.func, ast.Attribute) else ''
            if Naam not in parameter_tabel or Naam in functieMetVariabelAantalArgumenten or not any(ord(teken_WAARDE)>127 for teken_WAARDE in Naam): continue
            for parameter_argument in roepAan.keywords:
                if parameter_argument.arg and parameter_argument.arg not in parameter_tabel[Naam]:
                    mislukkingen.append('{}:{}: {}의 매개변수 {}'.format(pad.relative_to(opslagplaats_wortel), roepAan.lineno, Naam, parameter_argument.arg))
    for invoerregel in (Taken_wortel/'naamgeving/bestandsnaam_toewijzing.tsv').read_text().splitlines()[1:]:
        Vorige_item, actueel_item, Proces_WAARDE_invoer = invoerregel.split('\t')
        if not (Taken_wortel/actueel_item).is_file(): mislukkingen.append('verplaatsen_WAARDE_83b651b8 bestand 없음: '+actueel_item)
        if Proces_WAARDE_invoer == '호환진입점유지' and not (Taken_wortel/Vorige_item).is_file(): mislukkingen.append('호환 beginpunt 없음: '+Vorige_item)
    voorbeeld = (Taken_wortel.parents[1]/'example/java/Netwerkvoorbeeld.java').read_text()
    for verbodenAanroepen in ('java.net.', '.getOutputStream(', '.getInputStream(', '.write(', '.read(', '.close('):
        if verbodenAanroepen in voorbeeld: mislukkingen.append('네트워크 예제에 남은 표준 직접 roepAan: '+verbodenAanroepen)
    # 사용자가 읽는 Java 예제는 gereserveerdeWoorden/리터럴을 제외한 식별자도 bouwAlles 한국어다.
    gereserveerdeWoorden = set('abstract assert boolean break byte case catch char class const continue default do double else enum extends final finally float for goto if implements import instanceof int interface long native new package private protected public return short static strictfp super switch synchronized this throw throws transient try void volatile while true false null'.split())
    for pad in sorted((Taken_wortel.parents[1]/'example/java').glob('*.java')):
        broncode = re.sub(r'"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|//[^\n]*|/\*[\s\S]*?\*/', ' ', pad.read_text())
        for Naam in re.findall(r'\b[^\W\d]\w*\b', broncode, re.UNICODE):
            if Naam not in gereserveerdeWoorden and all(ord(teken_WAARDE)<128 for teken_WAARDE in Naam):
                mislukkingen.append('{}: 예제의 영어 id_WAARDE {}'.format(pad.name, Naam))
    for Naam in ('Venster', 'knop', 'Etiket', 'tekstveld', 'scherm_element', 'gebeurtenis_wachtrij', 'achtergrondwerker', 'UitvoerbareTaak', 'Actieontvanger', 'Actie_kennisgeving', 'voerTaakUit'):
        broncode = (Taken_wortel/'EigenJava/Nederlands/Eigen'/(Naam+'.java')).read_text()
        broncode = re.sub(r'//[^\n]*|/\*[\s\S]*?\*/', '', broncode)
        if re.search(r'\b(?:Runnable|Thread|JButton|SwingUtilities|ActionListener|ActionEvent)\b|javax\.swing|java\.awt', broncode):
            mislukkingen.append(Naam+': Nederlands 직접 구현에 표준 object_WAARDE 래퍼가 남았습니다.')
    CVoorbeeld = (Taken_wortel.parents[1]/'example/c/Netwerkvoorbeeld.c').read_text()
    for Naam in ('AF_INET', 'SOCK_DGRAM', 'IPPROTO_UDP', 'pk_sockaddr', 'sin_family', 'sin_port', 'sin_addr', 's_addr'):
        if Naam in CVoorbeeld: mislukkingen.append('C communicatie 예제에 남은 표준 Naam: '+Naam)
    PythonVoorbeeld = (Taken_wortel.parents[1]/'example/python/Netwerkvoorbeeld.py').read_text()
    if 'OSError' in PythonVoorbeeld or '.args' in PythonVoorbeeld: mislukkingen.append('Python communicatie 예제에 남은 표준 uitzondering 직접 gebruik_WAARDE')
    kop_WAARDE = (Taken_wortel.parents[1]/'posix-kor/arm64-native/declaraties/NetwerkABI.h').read_text()
    for Naam in ('mesh_Gezin', 'datagramsocket', 'datagram_protocol', 'socket_ADRES', 'mesh_socket_ADRES', 'maken_eindpunt', 'e_mailen_datagram_gegevens'):
        if re.search(r'^#define\s+'+Naam+r'\b', kop_WAARDE, re.M): mislukkingen.append('C 직접 implementatie 대신 macro_WAARDE gebruik_WAARDE: '+Naam)
    aantalJavaBestanden = 0
    for wortel_WAARDE in ('broncode', 'gebruikersruimte/Javataal', 'EigenJava'):
        for pad in (Taken_wortel/wortel_WAARDE).rglob('*.java'):
            aantalJavaBestanden += 1
            broncode = re.sub(r'"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|//[^\n]*|/\*[\s\S]*?\*/', ' ', pad.read_text())
            for komtOvereenMetPatroon in re.finditer(r'\b(?:int|long|boolean|byte|char|short|String)(?:\s*\[\s*\])*\s+([A-Za-z_$][A-Za-z_$0-9]*)\b', broncode):
                mislukkingen.append('{}: 한국어화되지 않은 aangifte {}'.format(pad.relative_to(Taken_wortel), komtOvereenMetPatroon[1]))
            if wortel_WAARDE == 'EigenJava' and re.search(r'\bthrows\s+[A-Za-z]', broncode):
                mislukkingen.append('{}: 공개 uitzondering aangifte'.format(pad.relative_to(Taken_wortel)))
    aantalX86JavaBestanden = 0
    standaardJavaNamen = {'String', 'length', 'charAt'}
    for pad in sorted((opslagplaats_wortel/'os/broncode').glob('*.java')):
        aantalX86JavaBestanden += 1
        broncode = re.sub(r'"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|//[^\n]*|/\*[\s\S]*?\*/', ' ', pad.read_text())
        for Naam in re.findall(r'\b[^\W\d]\w*\b', broncode, re.UNICODE):
            if Naam not in gereserveerdeWoorden | standaardJavaNamen and all(ord(teken_WAARDE)<128 for teken_WAARDE in Naam):
                mislukkingen.append('{}: Eigen 영어 id_WAARDE {}'.format(pad.relative_to(opslagplaats_wortel), Naam))
    LOG_RECORD = {'passed': False, 'python_files': Bestand_AANTAL, 'java_files': aantalJavaBestanden,
          'x86_java_files': aantalX86JavaBestanden, 'host_compiler_python_files': len(gedeeldeCompilers), 'c_semantic_checked': False,
          'java_examples_korean_identifiers': True, 'direct_korean_gui_thread_without_standard_wrappers': True}
    if argumenten.C_Taal:
        subprocess.check_call(['python3', str(Taken_wortel/'hulpmiddelen/analyseerCNamen.py')])
        Analyseren_WAARDE = json.loads((Taken_wortel/'build/한국어화/시언어분석.json').read_text())
        mislukkingen.extend(str(fout) for fout in Analyseren_WAARDE['fout'])
        exportABI = set(json.loads((Taken_wortel/'naamgeving/standaardnamen.json').read_text()))
        for invoer_WAARDE_962f286b in Analyseren_WAARDE['aangifte'].values():
            Naam = invoer_WAARDE_962f286b['Naam']; pad = Path(invoer_WAARDE_962f286b['bestand'])
            broncode = pad.read_bytes()
            # Nederlands 소스가 공개 ABI 매크로를 거쳐 영어 심볼이 된 경우는 허용한다.
            if broncode[invoer_WAARDE_962f286b['VERSCHUIVING_WAARDE']:invoer_WAARDE_962f286b['VERSCHUIVING_WAARDE']+len(Naam)] == Naam.encode() and Naam not in exportABI:
                mislukkingen.append('{}:{}: {}'.format(pad.relative_to(Taken_wortel), invoer_WAARDE_962f286b['invoerregel'], Naam))
        LOG_RECORD['c_semantic_checked'] = True
        LOG_RECORD['c_source_sha256'] = {str(Path(bestand).relative_to(Taken_wortel)):hash_Bestand for bestand,hash_Bestand in Analyseren_WAARDE['원문해시'].items()}
    LOG_RECORD['passed'] = not mislukkingen; LOG_RECORD['failures'] = mislukkingen
    doel_WAARDE = Taken_wortel/'build/verification/naming'; doel_WAARDE.mkdir(parents=True, exist_ok=True)
    (doel_WAARDE/'report.json').write_text(json.dumps(LOG_RECORD, ensure_ascii=False, indent=2)+'\n')
    if mislukkingen: raise SystemExit('\n'.join(mislukkingen))
    print('PASS: Nederlands aangifte·bestand pad·호환 beginpunt·communicatie voorbeeld')

if __name__ == '__main__': starten()
