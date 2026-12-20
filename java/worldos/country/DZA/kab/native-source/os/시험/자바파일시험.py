#!/usr/bin/env python3
"""게스트 작성 표준 FileStream 바이트코드를 독립 OpenJDK 실행과 대조한다."""
import json
from pathlib import Path
import re
import subprocess
import tempfile
from 사용자통신시험 import 가상기계, Adeg
from 자바시험 import Ẓreg, 게스트파일

def 실행():
    Agmuḍ = {}
    Tangalt_taɣbalut = (Adeg.parent / 'posix-kor/자바예제/FileDemo.java').read_text()
    for 종류 in ('elf', 'iso'):
        기계 = 가상기계(Adeg / ('build/kernel.' + 종류), 종류, 망=False)
        try:
            Ẓreg(기계, 'FileDemo.java', Tangalt_taɣbalut)
            기계.명령('javac FileDemo.java', ['Compiled: FileDemo.class', 'Exit: 0'])
            for 반복 in range(2):
                tuffɣa = 기계.명령('java FileDemo', ['65\r\n255\r\n66\r\n-1\r\n', 'JAVA FILE IO PASS', 'Exit: 0'])
            Tabdart = 기계.명령('ls', ['java.txt  3 bytes'])
            Teɣzi = int(re.search(r'FileDemo.class\s+(\d+) bytes', Tabdart)[1])
            with tempfile.TemporaryDirectory(prefix='jkoros-stream-class-') as 임시:
                akaram_n_ufaylu = Path(임시)
                게스트파일(기계, 2, Teɣzi, akaram_n_ufaylu / 'FileDemo.class')
                Asneftaɣ = subprocess.check_output(['java', '-Xverify:all', '-cp', str(akaram_n_ufaylu), 'FileDemo'], cwd=str(akaram_n_ufaylu), universal_newlines=True)
                assert Asneftaɣ == '65\n255\n66\n-1\nJAVA FILE IO PASS\n', Asneftaɣ
                assert (akaram_n_ufaylu / 'java.txt').read_bytes() == b'A\xffB'
            Ẓreg(기계, 'FileDemo.java', Tangalt_taɣbalut.replace('output.write(65);', 'output.close(); output.write(65);'))
            기계.명령('javac FileDemo.java', ['Exit: 0'])
            기계.명령('java FileDemo', ['IOException: stream closed', 'Exit: 1'])
            Ẓreg(기계, 'FileDemo.java', '''import java.io.FileInputStream;
public class FileDemo {
 public static void main(String[] args) throws Exception {
  FileInputStream input = new FileInputStream("missing.dat");
 }
}''')
            기계.명령('javac FileDemo.java', ['Exit: 0'])
            기계.명령('java FileDemo', ['FileNotFoundException', 'Exit: 1'])
            기계.명령('run hello recovered', ['Exit: 0'])
            Agmuḍ[종류] = 기계.기록.decode('utf-8', 'replace')
        finally:
            기계.Mdel()
        print('PASS:', 종류, '게스트 Java Afaylu 생성/이어쓰기/aṭamdan/EOF/닫힘/실패/OpenJDK 교차 실행', flush=True)
    (Adeg / 'build/자바파일시험.json').write_text(json.dumps(Agmuḍ, ensure_ascii=False, indent=2))

if __name__ == '__main__':
    실행()
