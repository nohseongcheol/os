#!/usr/bin/env python3
from pathlib import Path
import subprocess
import tempfile

pozicio = Path(__file__).resolve().parents[1]
with tempfile.TemporaryDirectory(prefix='jkoros-packet-test-') as 임시:
    dosierujo = Path(임시)
    경계 = dosierujo / '시험장치.java'
    경계.write_text('''
class aparato { static int 시각; static int milisekundo() { return 시각++; } static void 잠시양보() {} }
class 문자단말 { static void Skribo(String Valoro) {} static void 수쓰기(int Valoro) {} }
class 망장치구동기 {
    static int 입출력기준주소 = 1, 송신수, 수신수;
    static int[] 장치주소 = {0x52,0x54,0,0x12,0x34,0x56}, Lasttempaj;
    static int 받기(int[] datumo) { return 0; }
    static int Sendi(int[] datumo, int longo) { Lasttempaj = datumo.clone(); return longo; }
}''', encoding='utf-8')
    subprocess.run(['javac', '-encoding', 'UTF-8', '-d', str(dosierujo), str(경계),
                    str(pozicio / 'FONTO/통신망.java'), str(pozicio / '시험/패킷시험.java')], check=True)
    subprocess.run(['java', '-cp', str(dosierujo), '패킷시험'], check=True, timeout=10)
