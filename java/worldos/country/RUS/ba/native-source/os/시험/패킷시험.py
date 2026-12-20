#!/usr/bin/env python3
from pathlib import Path
import subprocess
import tempfile

вазифа = Path(__file__).resolve().parents[1]
with tempfile.TemporaryDirectory(prefix='jkoros-packet-test-') as 임시:
    папка = Path(임시)
    경계 = папка / '시험장치.java'
    경계.write_text('''
class ҡоролма { static int 시각; static int миллисекунд() { return 시각++; } static void 잠시양보() {} }
class 문자단말 { static void 쓰기(String Мәғәнәһе) {} static void 수쓰기(int Мәғәнәһе) {} }
class 망장치구동기 {
    static int 입출력기준주소 = 1, 송신수, 수신수;
    static int[] 장치주소 = {0x52,0x54,0,0x12,0x34,0x56}, 최근;
    static int 받기(int[] мәғлүмәт) { return 0; }
    static int 보내기(int[] мәғлүмәт, int оҙонлоҡ) { 최근 = мәғлүмәт.clone(); return оҙонлоҡ; }
}''', encoding='utf-8')
    subprocess.run(['javac', '-encoding', 'UTF-8', '-d', str(папка), str(경계),
                    str(вазифа / '원문/통신망.java'), str(вазифа / '시험/패킷시험.java')], check=True)
    subprocess.run(['java', '-cp', str(папка), '패킷시험'], check=True, timeout=10)
