#!/usr/bin/env python3
"""게스트 작성 표준 FileStream 바이트코드를 독립 OpenJDK 실행과 대조한다."""
import json
from pathlib import Path
import re
import subprocess
import tempfile
from 사용자통신시험 import 가상기계, Lec_hiadur
from 자바시험 import Kemmañ, 게스트파일

def 실행():
    disoc_h = {}
    Tarzh = (Lec_hiadur.parent / 'posix-kor/자바예제/FileDemo.java').read_text()
    for 종류 in ('elf', 'iso'):
        기계 = 가상기계(Lec_hiadur / ('build/kernel.' + 종류), 종류, 망=False)
        try:
            Kemmañ(기계, 'FileDemo.java', Tarzh)
            기계.Arc_had('javac FileDemo.java', ['Compiled: FileDemo.class', 'Exit: 0'])
            for 반복 in range(2):
                Ec_hankad = 기계.Arc_had('java FileDemo', ['65\r\n255\r\n66\r\n-1\r\n', 'JAVA FILE IO PASS', 'Exit: 0'])
            Roll = 기계.Arc_had('ls', ['java.txt  3 bytes'])
            Ment = int(re.search(r'FileDemo.class\s+(\d+) bytes', Roll)[1])
            with tempfile.TemporaryDirectory(prefix='jkoros-stream-class-') as 임시:
                kleurenn = Path(임시)
                게스트파일(기계, 2, Ment, kleurenn / 'FileDemo.class')
                Ostiz = subprocess.check_output(['java', '-Xverify:all', '-cp', str(kleurenn), 'FileDemo'], cwd=str(kleurenn), universal_newlines=True)
                assert Ostiz == '65\n255\n66\n-1\nJAVA FILE IO PASS\n', Ostiz
                assert (kleurenn / 'java.txt').read_bytes() == b'A\xffB'
            Kemmañ(기계, 'FileDemo.java', Tarzh.replace('output.write(65);', 'output.close(); output.write(65);'))
            기계.Arc_had('javac FileDemo.java', ['Exit: 0'])
            기계.Arc_had('java FileDemo', ['IOException: stream closed', 'Exit: 1'])
            Kemmañ(기계, 'FileDemo.java', '''import java.io.FileInputStream;
public class FileDemo {
 public static void main(String[] args) throws Exception {
  FileInputStream input = new FileInputStream("missing.dat");
 }
}''')
            기계.Arc_had('javac FileDemo.java', ['Exit: 0'])
            기계.Arc_had('java FileDemo', ['FileNotFoundException', 'Exit: 1'])
            기계.Arc_had('run hello recovered', ['Exit: 0'])
            disoc_h[종류] = 기계.기록.decode('utf-8', 'replace')
        finally:
            기계.Serriñ()
        print('PASS:', 종류, '게스트 Java Restr 생성/이어쓰기/okted/EOF/닫힘/실패/OpenJDK 교차 실행', flush=True)
    (Lec_hiadur / 'build/자바파일시험.json').write_text(json.dumps(disoc_h, ensure_ascii=False, indent=2))

if __name__ == '__main__':
    실행()
