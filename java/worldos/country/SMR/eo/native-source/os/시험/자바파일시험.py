#!/usr/bin/env python3
"""게스트 작성 표준 FileStream 바이트코드를 독립 OpenJDK 실행과 대조한다."""
import json
from pathlib import Path
import re
import subprocess
import tempfile
from 사용자통신시험 import 가상기계, pozicio
from 자바시험 import Redakti, 게스트파일

def 실행():
    rezulto = {}
    FONTO = (pozicio.parent / 'posix-kor/자바예제/FileDemo.java').read_text()
    for 종류 in ('elf', 'iso'):
        maŝino = 가상기계(pozicio / ('build/kernel.' + 종류), 종류, reto=False)
        try:
            Redakti(maŝino, 'FileDemo.java', FONTO)
            maŝino.Komando('javac FileDemo.java', ['Compiled: FileDemo.class', 'Exit: 0'])
            for 반복 in range(2):
                Eligo = maŝino.Komando('java FileDemo', ['65\r\n255\r\n66\r\n-1\r\n', 'JAVA FILE IO PASS', 'Exit: 0'])
            listo = maŝino.Komando('ls', ['java.txt  3 bytes'])
            Amplekso = int(re.search(r'FileDemo.class\s+(\d+) bytes', listo)[1])
            with tempfile.TemporaryDirectory(prefix='jkoros-stream-class-') as 임시:
                dosierujo = Path(임시)
                게스트파일(maŝino, 2, Amplekso, dosierujo / 'FileDemo.class')
                servilo = subprocess.check_output(['java', '-Xverify:all', '-cp', str(dosierujo), 'FileDemo'], cwd=str(dosierujo), universal_newlines=True)
                assert servilo == '65\n255\n66\n-1\nJAVA FILE IO PASS\n', servilo
                assert (dosierujo / 'java.txt').read_bytes() == b'A\xffB'
            Redakti(maŝino, 'FileDemo.java', FONTO.replace('output.write(65);', 'output.close(); output.write(65);'))
            maŝino.Komando('javac FileDemo.java', ['Exit: 0'])
            maŝino.Komando('java FileDemo', ['IOException: stream closed', 'Exit: 1'])
            Redakti(maŝino, 'FileDemo.java', '''import java.io.FileInputStream;
public class FileDemo {
 public static void main(String[] args) throws Exception {
  FileInputStream input = new FileInputStream("missing.dat");
 }
}''')
            maŝino.Komando('javac FileDemo.java', ['Exit: 0'])
            maŝino.Komando('java FileDemo', ['FileNotFoundException', 'Exit: 1'])
            maŝino.Komando('run hello recovered', ['Exit: 0'])
            rezulto[종류] = maŝino.기록.decode('utf-8', 'replace')
        finally:
            maŝino.Fermu()
        print('PASS:', 종류, '게스트 Java Dosiero 생성/이어쓰기/bitoko/EOF/닫힘/malsukceso/OpenJDK 교차 실행', flush=True)
    (pozicio / 'build/자바파일시험.json').write_text(json.dumps(rezulto, ensure_ascii=False, indent=2))

if __name__ == '__main__':
    실행()
