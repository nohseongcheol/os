#!/usr/bin/env python3
"""게스트 작성 표준 FileStream 바이트코드를 독립 OpenJDK 실행과 대조한다."""
import json
from pathlib import Path
import re
import subprocess
import tempfile
from 사용자통신시험 import 가상기계, Положај
from 자바시험 import Уреди, 게스트파일

def 실행():
    ИСХОД = {}
    ИЗВОР = (Положај.parent / 'posix-kor/자바예제/FileDemo.java').read_text()
    for 종류 in ('elf', 'iso'):
        기계 = 가상기계(Положај / ('build/kernel.' + 종류), 종류, рачунарска_мрежа=False)
        try:
            Уреди(기계, 'FileDemo.java', ИЗВОР)
            기계.Наредба('javac FileDemo.java', ['Compiled: FileDemo.class', 'Exit: 0'])
            for 반복 in range(2):
                Излаз = 기계.Наредба('java FileDemo', ['65\r\n255\r\n66\r\n-1\r\n', 'JAVA FILE IO PASS', 'Exit: 0'])
            목록 = 기계.Наредба('ls', ['java.txt  3 bytes'])
            Величина = int(re.search(r'FileDemo.class\s+(\d+) bytes', 목록)[1])
            with tempfile.TemporaryDirectory(prefix='jkoros-stream-class-') as 임시:
                директоријум = Path(임시)
                게스트파일(기계, 2, Величина, директоријум / 'FileDemo.class')
                호스트 = subprocess.check_output(['java', '-Xverify:all', '-cp', str(директоријум), 'FileDemo'], cwd=str(директоријум), universal_newlines=True)
                assert 호스트 == '65\n255\n66\n-1\nJAVA FILE IO PASS\n', 호스트
                assert (директоријум / 'java.txt').read_bytes() == b'A\xffB'
            Уреди(기계, 'FileDemo.java', ИЗВОР.replace('output.write(65);', 'output.close(); output.write(65);'))
            기계.Наредба('javac FileDemo.java', ['Exit: 0'])
            기계.Наредба('java FileDemo', ['IOException: stream closed', 'Exit: 1'])
            Уреди(기계, 'FileDemo.java', '''import java.io.FileInputStream;
public class FileDemo {
 public static void main(String[] args) throws Exception {
  FileInputStream input = new FileInputStream("missing.dat");
 }
}''')
            기계.Наредба('javac FileDemo.java', ['Exit: 0'])
            기계.Наредба('java FileDemo', ['FileNotFoundException', 'Exit: 1'])
            기계.Наредба('run hello recovered', ['Exit: 0'])
            ИСХОД[종류] = 기계.기록.decode('utf-8', 'replace')
        finally:
            기계.Затворен()
        print('PASS:', 종류, '게스트 Java Датотека 생성/이어쓰기/бајт/EOF/닫힘/실패/OpenJDK 교차 실행', flush=True)
    (Положај / 'build/자바파일시험.json').write_text(json.dumps(ИСХОД, ensure_ascii=False, indent=2))

if __name__ == '__main__':
    실행()
