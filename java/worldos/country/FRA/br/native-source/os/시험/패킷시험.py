#!/usr/bin/env python3
from pathlib import Path
import subprocess
import tempfile

Lec_hiadur = Path(__file__).resolve().parents[1]
with tempfile.TemporaryDirectory(prefix='jkoros-packet-test-') as 임시:
    kleurenn = Path(임시)
    경계 = kleurenn / '시험장치.java'
    경계.write_text('''
class Trobarzhell { static int 시각; static int milieilenn() { return 시각++; } static void 잠시양보() {} }
class 문자단말 { static void Skrivañ(String Talvoud) {} static void 수쓰기(int Talvoud) {} }
class 망장치구동기 {
    static int 입출력기준주소 = 1, 송신수, 수신수;
    static int[] 장치주소 = {0x52,0x54,0,0x12,0x34,0x56}, Nevez_zo;
    static int 받기(int[] 자료) { return 0; }
    static int Kas(int[] 자료, int hed) { Nevez_zo = 자료.clone(); return hed; }
}''', encoding='utf-8')
    subprocess.run(['javac', '-encoding', 'UTF-8', '-d', str(kleurenn), str(경계),
                    str(Lec_hiadur / 'Tarzh/통신망.java'), str(Lec_hiadur / '시험/패킷시험.java')], check=True)
    subprocess.run(['java', '-cp', str(kleurenn), '패킷시험'], check=True, timeout=10)
