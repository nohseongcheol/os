#!/usr/bin/env python3
"""게스트 작성 표준 FileStream 바이트코드를 독립 OpenJDK 실행과 대조한다."""
import json
from pathlib import Path
import re
import subprocess
import tempfile
from 사용자통신시험 import 가상기계, Qubannoo
from 자바시험 import Gulaali, 게스트파일

def 실행():
    Bu_aa = {}
    Lakkadda_maddaa = (Qubannoo.parent / 'posix-kor/자바예제/FileDemo.java').read_text()
    for 종류 in ('elf', 'iso'):
        maashinii = 가상기계(Qubannoo / ('build/kernel.' + 종류), 종류, 망=False)
        try:
            Gulaali(maashinii, 'FileDemo.java', Lakkadda_maddaa)
            maashinii.명령('javac FileDemo.java', ['Compiled: FileDemo.class', 'Exit: 0'])
            for 반복 in range(2):
                출력 = maashinii.명령('java FileDemo', ['65\r\n255\r\n66\r\n-1\r\n', 'JAVA FILE IO PASS', 'Exit: 0'])
            Tarree = maashinii.명령('ls', ['java.txt  3 bytes'])
            hammamaa = int(re.search(r'FileDemo.class\s+(\d+) bytes', Tarree)[1])
            with tempfile.TemporaryDirectory(prefix='jkoros-stream-class-') as 임시:
                kuusaa_faayilaa = Path(임시)
                게스트파일(maashinii, 2, hammamaa, kuusaa_faayilaa / 'FileDemo.class')
                호스트 = subprocess.check_output(['java', '-Xverify:all', '-cp', str(kuusaa_faayilaa), 'FileDemo'], cwd=str(kuusaa_faayilaa), universal_newlines=True)
                assert 호스트 == '65\n255\n66\n-1\nJAVA FILE IO PASS\n', 호스트
                assert (kuusaa_faayilaa / 'java.txt').read_bytes() == b'A\xffB'
            Gulaali(maashinii, 'FileDemo.java', Lakkadda_maddaa.replace('output.write(65);', 'output.close(); output.write(65);'))
            maashinii.명령('javac FileDemo.java', ['Exit: 0'])
            maashinii.명령('java FileDemo', ['IOException: stream closed', 'Exit: 1'])
            Gulaali(maashinii, 'FileDemo.java', '''import java.io.FileInputStream;
public class FileDemo {
 public static void main(String[] args) throws Exception {
  FileInputStream input = new FileInputStream("missing.dat");
 }
}''')
            maashinii.명령('javac FileDemo.java', ['Exit: 0'])
            maashinii.명령('java FileDemo', ['FileNotFoundException', 'Exit: 1'])
            maashinii.명령('run hello recovered', ['Exit: 0'])
            Bu_aa[종류] = maashinii.기록.decode('utf-8', 'replace')
        finally:
            maashinii.Cufi()
        print('PASS:', 종류, '게스트 Java Faayila 생성/이어쓰기/바이트/EOF/닫힘/실패/OpenJDK 교차 실행', flush=True)
    (Qubannoo / 'build/자바파일시험.json').write_text(json.dumps(Bu_aa, ensure_ascii=False, indent=2))

if __name__ == '__main__':
    실행()
