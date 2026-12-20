#!/usr/bin/env python3
from pathlib import Path
import subprocess
import tempfile

위치 = Path(__file__).resolve().parents[1]
with tempfile.TemporaryDirectory(prefix='jkoros-packet-test-') as 임시:
    директориј_вриједност = Path(임시)
    경계 = директориј_вриједност / '시험장치.java'
    경계.write_text('''
class уређај_вриједност { static int 시각; static int милисекунда() { return 시각++; } static void 잠시양보() {} }
class 문자단말 { static void писати(String вриједност) {} static void 수쓰기(int вриједност) {} }
class Мрежа_драјвер_уређаја {
    static int 입출력기준주소 = 1, 송신수, 수신수;
    static int[] уређај_адреса = {0x52,0x54,0,0x12,0x34,0x56}, 최근;
    static int 받기(int[] подаци) { return 0; }
    static int послати(int[] подаци, int дужина_вриједност) { 최근 = подаци.clone(); return дужина_вриједност; }
}''', encoding='utf-8')
    subprocess.run(['javac', '-encoding', 'UTF-8', '-d', str(директориј_вриједност), str(경계),
                    str(위치 / 'извор/통신망.java'), str(위치 / '시험/패킷시험.java')], check=True)
    subprocess.run(['java', '-cp', str(директориј_вриједност), '패킷시험'], check=True, timeout=10)
