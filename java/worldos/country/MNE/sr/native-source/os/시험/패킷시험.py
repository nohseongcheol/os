#!/usr/bin/env python3
from pathlib import Path
import subprocess
import tempfile

Положај = Path(__file__).resolve().parents[1]
with tempfile.TemporaryDirectory(prefix='jkoros-packet-test-') as 임시:
    директоријум = Path(임시)
    경계 = директоријум / '시험장치.java'
    경계.write_text('''
class Уређај { static int 시각; static int милисекунда() { return 시각++; } static void 잠시양보() {} }
class 문자단말 { static void Пише(String Вредност) {} static void 수쓰기(int Вредност) {} }
class 망장치구동기 {
    static int 입출력기준주소 = 1, 송신수, 수신수;
    static int[] 장치주소 = {0x52,0x54,0,0x12,0x34,0x56}, Скорашње;
    static int 받기(int[] податак) { return 0; }
    static int Пошаљи(int[] податак, int дужина) { Скорашње = податак.clone(); return дужина; }
}''', encoding='utf-8')
    subprocess.run(['javac', '-encoding', 'UTF-8', '-d', str(директоријум), str(경계),
                    str(Положај / 'ИЗВОР/통신망.java'), str(Положај / '시험/패킷시험.java')], check=True)
    subprocess.run(['java', '-cp', str(директоријум), '패킷시험'], check=True, timeout=10)
