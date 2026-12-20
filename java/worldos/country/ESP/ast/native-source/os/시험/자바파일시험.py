#!/usr/bin/env python3
"""게스트 작성 표준 FileStream 바이트코드를 독립 OpenJDK 실행과 대조한다."""
import json
from pathlib import Path
import re
import subprocess
import tempfile
from 사용자통신시험 import 가상기계, Posición
from 자바시험 import Editar, 게스트파일

def 실행():
    resultáu = {}
    FONTE = (Posición.parent / 'posix-kor/자바예제/FileDemo.java').read_text()
    for clas in ('elf', 'iso'):
        máquina = 가상기계(Posición / ('build/kernel.' + clas), clas, 망=False)
        try:
            Editar(máquina, 'FileDemo.java', FONTE)
            máquina.Comandu('javac FileDemo.java', ['Compiled: FileDemo.class', 'Exit: 0'])
            for 반복 in range(2):
                Salida = máquina.Comandu('java FileDemo', ['65\r\n255\r\n66\r\n-1\r\n', 'JAVA FILE IO PASS', 'Exit: 0'])
            llista = máquina.Comandu('ls', ['java.txt  3 bytes'])
            Tamañu = int(re.search(r'FileDemo.class\s+(\d+) bytes', llista)[1])
            with tempfile.TemporaryDirectory(prefix='jkoros-stream-class-') as 임시:
                폴더 = Path(임시)
                게스트파일(máquina, 2, Tamañu, 폴더 / 'FileDemo.class')
                agospiu = subprocess.check_output(['java', '-Xverify:all', '-cp', str(폴더), 'FileDemo'], cwd=str(폴더), universal_newlines=True)
                assert agospiu == '65\n255\n66\n-1\nJAVA FILE IO PASS\n', agospiu
                assert (폴더 / 'java.txt').read_bytes() == b'A\xffB'
            Editar(máquina, 'FileDemo.java', FONTE.replace('output.write(65);', 'output.close(); output.write(65);'))
            máquina.Comandu('javac FileDemo.java', ['Exit: 0'])
            máquina.Comandu('java FileDemo', ['IOException: stream closed', 'Exit: 1'])
            Editar(máquina, 'FileDemo.java', '''import java.io.FileInputStream;
public class FileDemo {
 public static void main(String[] args) throws Exception {
  FileInputStream input = new FileInputStream("missing.dat");
 }
}''')
            máquina.Comandu('javac FileDemo.java', ['Exit: 0'])
            máquina.Comandu('java FileDemo', ['FileNotFoundException', 'Exit: 1'])
            máquina.Comandu('run hello recovered', ['Exit: 0'])
            resultáu[clas] = máquina.기록.decode('utf-8', 'replace')
        finally:
            máquina.Zarrar()
        print('PASS:', clas, '게스트 Java Ficheru 생성/이어쓰기/바이트/EOF/닫힘/fallu/OpenJDK 교차 실행', flush=True)
    (Posición / 'build/자바파일시험.json').write_text(json.dumps(resultáu, ensure_ascii=False, indent=2))

if __name__ == '__main__':
    실행()
