#!/usr/bin/env python3
"""게스트 작성 표준 FileStream 바이트코드를 독립 OpenJDK 실행과 대조한다."""
import json
from pathlib import Path
import re
import subprocess
import tempfile
from 사용자통신시험 import 가상기계, Pozicija
from 자바시험 import Wobbźěłaś, 게스트파일

def 실행():
    wuslědk = {}
    Žrědłowy_kod = (Pozicija.parent / 'posix-kor/자바예제/FileDemo.java').read_text()
    for 종류 in ('elf', 'iso'):
        mašina = 가상기계(Pozicija / ('build/kernel.' + 종류), 종류, 망=False)
        try:
            Wobbźěłaś(mašina, 'FileDemo.java', Žrědłowy_kod)
            mašina.명령('javac FileDemo.java', ['Compiled: FileDemo.class', 'Exit: 0'])
            for 반복 in range(2):
                Wudaśe = mašina.명령('java FileDemo', ['65\r\n255\r\n66\r\n-1\r\n', 'JAVA FILE IO PASS', 'Exit: 0'])
            Lisćina = mašina.명령('ls', ['java.txt  3 bytes'])
            Wjelikosć_byte = int(re.search(r'FileDemo.class\s+(\d+) bytes', Lisćina)[1])
            with tempfile.TemporaryDirectory(prefix='jkoros-stream-class-') as 임시:
                zarědnik = Path(임시)
                게스트파일(mašina, 2, Wjelikosć_byte, zarědnik / 'FileDemo.class')
                host = subprocess.check_output(['java', '-Xverify:all', '-cp', str(zarědnik), 'FileDemo'], cwd=str(zarědnik), universal_newlines=True)
                assert host == '65\n255\n66\n-1\nJAVA FILE IO PASS\n', host
                assert (zarědnik / 'java.txt').read_bytes() == b'A\xffB'
            Wobbźěłaś(mašina, 'FileDemo.java', Žrědłowy_kod.replace('output.write(65);', 'output.close(); output.write(65);'))
            mašina.명령('javac FileDemo.java', ['Exit: 0'])
            mašina.명령('java FileDemo', ['IOException: stream closed', 'Exit: 1'])
            Wobbźěłaś(mašina, 'FileDemo.java', '''import java.io.FileInputStream;
public class FileDemo {
 public static void main(String[] args) throws Exception {
  FileInputStream input = new FileInputStream("missing.dat");
 }
}''')
            mašina.명령('javac FileDemo.java', ['Exit: 0'])
            mašina.명령('java FileDemo', ['FileNotFoundException', 'Exit: 1'])
            mašina.명령('run hello recovered', ['Exit: 0'])
            wuslědk[종류] = mašina.기록.decode('utf-8', 'replace')
        finally:
            mašina.Zacyniś()
        print('PASS:', 종류, '게스트 Java Dataja 생성/이어쓰기/byteow/EOF/닫힘/실패/OpenJDK 교차 실행', flush=True)
    (Pozicija / 'build/자바파일시험.json').write_text(json.dumps(wuslědk, ensure_ascii=False, indent=2))

if __name__ == '__main__':
    실행()
