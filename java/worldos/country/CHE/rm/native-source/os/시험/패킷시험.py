#!/usr/bin/env python3
from pathlib import Path
import subprocess
import tempfile

li = Path(__file__).resolve().parents[1]
with tempfile.TemporaryDirectory(prefix='jkoros-packet-test-') as 임시:
    dossier = Path(임시)
    경계 = dossier / '시험장치.java'
    경계.write_text('''
class 장치 { static int 시각; static int millisecunda() { return 시각++; } static void 잠시양보() {} }
class 문자단말 { static void 쓰기(String Valuta) {} static void 수쓰기(int Valuta) {} }
class 망장치구동기 {
    static int 입출력기준주소 = 1, 송신수, 수신수;
    static int[] 장치주소 = {0x52,0x54,0,0x12,0x34,0x56}, 최근;
    static int 받기(int[] 자료) { return 0; }
    static int 보내기(int[] 자료, int 길이) { 최근 = 자료.clone(); return 길이; }
}''', encoding='utf-8')
    subprocess.run(['javac', '-encoding', 'UTF-8', '-d', str(dossier), str(경계),
                    str(li / '원문/통신망.java'), str(li / '시험/패킷시험.java')], check=True)
    subprocess.run(['java', '-cp', str(dossier), '패킷시험'], check=True, timeout=10)
