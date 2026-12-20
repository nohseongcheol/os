#!/usr/bin/env python3
"""게스트 작성 표준 FileStream 바이트코드를 독립 OpenJDK 실행과 대조한다."""
import json
from pathlib import Path
import re
import subprocess
import tempfile
from 사용자통신시험 import 가상기계, जाय_प्य्यटठ
from 자바시험 import ایڈیٹ, 게스트파일

def 실행():
    نتیجئ = {}
    ماخذکوڈ = (जाय_प्य्यटठ.parent / 'posix-kor/자바예제/FileDemo.java').read_text()
    for 종류 in ('elf', 'iso'):
        기계 = 가상기계(जाय_प्य्यटठ / ('build/kernel.' + 종류), 종류, 망=False)
        try:
            ایڈیٹ(기계, 'FileDemo.java', ماخذکوڈ)
            기계.명령('javac FileDemo.java', ['Compiled: FileDemo.class', 'Exit: 0'])
            for 반복 in range(2):
                출력 = 기계.명령('java FileDemo', ['65\r\n255\r\n66\r\n-1\r\n', 'JAVA FILE IO PASS', 'Exit: 0'])
            لسٹ = 기계.명령('ls', ['java.txt  3 bytes'])
            नाप = int(re.search(r'FileDemo.class\s+(\d+) bytes', لسٹ)[1])
            with tempfile.TemporaryDirectory(prefix='jkoros-stream-class-') as 임시:
                폴더 = Path(임시)
                게스트파일(기계, 2, नाप, 폴더 / 'FileDemo.class')
                호스트 = subprocess.check_output(['java', '-Xverify:all', '-cp', str(폴더), 'FileDemo'], cwd=str(폴더), universal_newlines=True)
                assert 호스트 == '65\n255\n66\n-1\nJAVA FILE IO PASS\n', 호스트
                assert (폴더 / 'java.txt').read_bytes() == b'A\xffB'
            ایڈیٹ(기계, 'FileDemo.java', ماخذکوڈ.replace('output.write(65);', 'output.close(); output.write(65);'))
            기계.명령('javac FileDemo.java', ['Exit: 0'])
            기계.명령('java FileDemo', ['IOException: stream closed', 'Exit: 1'])
            ایڈیٹ(기계, 'FileDemo.java', '''import java.io.FileInputStream;
public class FileDemo {
 public static void main(String[] args) throws Exception {
  FileInputStream input = new FileInputStream("missing.dat");
 }
}''')
            기계.명령('javac FileDemo.java', ['Exit: 0'])
            기계.명령('java FileDemo', ['FileNotFoundException', 'Exit: 1'])
            기계.명령('run hello recovered', ['Exit: 0'])
            نتیجئ[종류] = 기계.기록.decode('utf-8', 'replace')
        finally:
            기계.बंद_करिव()
        print('PASS:', 종류, '게스트 Java फ़ाइल 생성/이어쓰기/바이트/EOF/닫힘/실패/OpenJDK 교차 실행', flush=True)
    (जाय_प्य्यटठ / 'build/자바파일시험.json').write_text(json.dumps(نتیجئ, ensure_ascii=False, indent=2))

if __name__ == '__main__':
    실행()
