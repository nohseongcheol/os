#!/usr/bin/env python3
"""게스트 작성 표준 FileStream 바이트코드를 독립 OpenJDK 실행과 대조한다."""
import json
from pathlib import Path
import re
import subprocess
import tempfile
from 사용자통신시험 import 가상기계, Eplaeçmint
from 자바시험 import 편집, 게스트파일

def 실행():
    rizultat = {}
    Sourdant = (Eplaeçmint.parent / 'posix-kor/자바예제/FileDemo.java').read_text()
    for 종류 in ('elf', 'iso'):
        machene = 가상기계(Eplaeçmint / ('build/kernel.' + 종류), 종류, 망=False)
        try:
            편집(machene, 'FileDemo.java', Sourdant)
            machene.Comande('javac FileDemo.java', ['Compiled: FileDemo.class', 'Exit: 0'])
            for 반복 in range(2):
                출력 = machene.Comande('java FileDemo', ['65\r\n255\r\n66\r\n-1\r\n', 'JAVA FILE IO PASS', 'Exit: 0'])
            lisse = machene.Comande('ls', ['java.txt  3 bytes'])
            Grandeu = int(re.search(r'FileDemo.class\s+(\d+) bytes', lisse)[1])
            with tempfile.TemporaryDirectory(prefix='jkoros-stream-class-') as 임시:
                폴더 = Path(임시)
                게스트파일(machene, 2, Grandeu, 폴더 / 'FileDemo.class')
                호스트 = subprocess.check_output(['java', '-Xverify:all', '-cp', str(폴더), 'FileDemo'], cwd=str(폴더), universal_newlines=True)
                assert 호스트 == '65\n255\n66\n-1\nJAVA FILE IO PASS\n', 호스트
                assert (폴더 / 'java.txt').read_bytes() == b'A\xffB'
            편집(machene, 'FileDemo.java', Sourdant.replace('output.write(65);', 'output.close(); output.write(65);'))
            machene.Comande('javac FileDemo.java', ['Exit: 0'])
            machene.Comande('java FileDemo', ['IOException: stream closed', 'Exit: 1'])
            편집(machene, 'FileDemo.java', '''import java.io.FileInputStream;
public class FileDemo {
 public static void main(String[] args) throws Exception {
  FileInputStream input = new FileInputStream("missing.dat");
 }
}''')
            machene.Comande('javac FileDemo.java', ['Exit: 0'])
            machene.Comande('java FileDemo', ['FileNotFoundException', 'Exit: 1'])
            machene.Comande('run hello recovered', ['Exit: 0'])
            rizultat[종류] = machene.기록.decode('utf-8', 'replace')
        finally:
            machene.Clôre()
        print('PASS:', 종류, '게스트 Java Fitchî 생성/이어쓰기/바이트/EOF/닫힘/실패/OpenJDK 교차 실행', flush=True)
    (Eplaeçmint / 'build/자바파일시험.json').write_text(json.dumps(rizultat, ensure_ascii=False, indent=2))

if __name__ == '__main__':
    실행()
