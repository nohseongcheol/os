#!/usr/bin/env python3
from pathlib import Path
import subprocess
import tempfile

Qubannoo = Path(__file__).resolve().parents[1]
with tempfile.TemporaryDirectory(prefix='jkoros-packet-test-') as 임시:
    kuusaa_faayilaa = Path(임시)
    daangaa = kuusaa_faayilaa / '시험장치.java'
    daangaa.write_text('''
class 장치 { static int 시각; static int 밀리초() { return 시각++; } static void 잠시양보() {} }
class 문자단말 { static void 쓰기(String Duudhaa) {} static void 수쓰기(int Duudhaa) {} }
class 망장치구동기 {
    static int 입출력기준주소 = 1, 송신수, 수신수;
    static int[] 장치주소 = {0x52,0x54,0,0x12,0x34,0x56}, 최근;
    static int 받기(int[] 자료) { return 0; }
    static int Ergi(int[] 자료, int dheerina) { 최근 = 자료.clone(); return dheerina; }
}''', encoding='utf-8')
    subprocess.run(['javac', '-encoding', 'UTF-8', '-d', str(kuusaa_faayilaa), str(daangaa),
                    str(Qubannoo / 'Lakkadda_maddaa/통신망.java'), str(Qubannoo / '시험/패킷시험.java')], check=True)
    subprocess.run(['java', '-cp', str(kuusaa_faayilaa), '패킷시험'], check=True, timeout=10)
