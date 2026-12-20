#!/usr/bin/env python3
from pathlib import Path
import subprocess
import tempfile

Adeg = Path(__file__).resolve().parents[1]
with tempfile.TemporaryDirectory(prefix='jkoros-packet-test-') as 임시:
    akaram_n_ufaylu = Path(임시)
    경계 = akaram_n_ufaylu / '시험장치.java'
    경계.write_text('''
class Ibenk { static int 시각; static int n_tmilisint() { return 시각++; } static void 잠시양보() {} }
class 문자단말 { static void 쓰기(String Azal) {} static void 수쓰기(int Azal) {} }
class 망장치구동기 {
    static int 입출력기준주소 = 1, 송신수, 수신수;
    static int[] 장치주소 = {0x52,0x54,0,0x12,0x34,0x56}, Melmi_kan;
    static int 받기(int[] 자료) { return 0; }
    static int Azen(int[] 자료, int Tanzagt) { Melmi_kan = 자료.clone(); return Tanzagt; }
}''', encoding='utf-8')
    subprocess.run(['javac', '-encoding', 'UTF-8', '-d', str(akaram_n_ufaylu), str(경계),
                    str(Adeg / 'Tangalt_taɣbalut/통신망.java'), str(Adeg / '시험/패킷시험.java')], check=True)
    subprocess.run(['java', '-cp', str(akaram_n_ufaylu), '패킷시험'], check=True, timeout=10)
