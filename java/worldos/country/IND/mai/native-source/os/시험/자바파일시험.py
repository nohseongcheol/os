#!/usr/bin/env python3
"""게스트 작성 표준 FileStream 바이트코드를 독립 OpenJDK 실행과 대조한다."""
import json
from pathlib import Path
import re
import subprocess
import tempfile
from 사용자통신시험 import 가상기계, स्थिति
from 자바시험 import संपादन, 게스트파일

def 실행():
    नतीजा = {}
    श्रोोत = (स्थिति.parent / 'posix-kor/자바예제/FileDemo.java').read_text()
    for 종류 in ('elf', 'iso'):
        기계 = 가상기계(स्थिति / ('build/kernel.' + 종류), 종류, 망=False)
        try:
            संपादन(기계, 'FileDemo.java', श्रोोत)
            기계.कमांड('javac FileDemo.java', ['Compiled: FileDemo.class', 'Exit: 0'])
            for 반복 in range(2):
                आउटपुट = 기계.कमांड('java FileDemo', ['65\r\n255\r\n66\r\n-1\r\n', 'JAVA FILE IO PASS', 'Exit: 0'])
            सूची = 기계.कमांड('ls', ['java.txt  3 bytes'])
            आकार = int(re.search(r'FileDemo.class\s+(\d+) bytes', सूची)[1])
            with tempfile.TemporaryDirectory(prefix='jkoros-stream-class-') as 임시:
                폴더 = Path(임시)
                게스트파일(기계, 2, आकार, 폴더 / 'FileDemo.class')
                호스트 = subprocess.check_output(['java', '-Xverify:all', '-cp', str(폴더), 'FileDemo'], cwd=str(폴더), universal_newlines=True)
                assert 호스트 == '65\n255\n66\n-1\nJAVA FILE IO PASS\n', 호스트
                assert (폴더 / 'java.txt').read_bytes() == b'A\xffB'
            संपादन(기계, 'FileDemo.java', श्रोोत.replace('output.write(65);', 'output.close(); output.write(65);'))
            기계.कमांड('javac FileDemo.java', ['Exit: 0'])
            기계.कमांड('java FileDemo', ['IOException: stream closed', 'Exit: 1'])
            संपादन(기계, 'FileDemo.java', '''import java.io.FileInputStream;
public class FileDemo {
 public static void main(String[] args) throws Exception {
  FileInputStream input = new FileInputStream("missing.dat");
 }
}''')
            기계.कमांड('javac FileDemo.java', ['Exit: 0'])
            기계.कमांड('java FileDemo', ['FileNotFoundException', 'Exit: 1'])
            기계.कमांड('run hello recovered', ['Exit: 0'])
            नतीजा[종류] = 기계.기록.decode('utf-8', 'replace')
        finally:
            기계.बन्न_करू()
        print('PASS:', 종류, '게스트 Java फाइल 생성/이어쓰기/바이트/EOF/닫힘/실패/OpenJDK 교차 실행', flush=True)
    (स्थिति / 'build/자바파일시험.json').write_text(json.dumps(नतीजा, ensure_ascii=False, indent=2))

if __name__ == '__main__':
    실행()
