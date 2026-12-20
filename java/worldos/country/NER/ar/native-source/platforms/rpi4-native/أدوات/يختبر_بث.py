#!/usr/bin/env python3
import hashlib,json,subprocess
from ينفذ_أمر import يعرض_جذر

def تشغيل():
    مقياس_بيانات=يعرض_جذر/'build/verification/stream';مقياس_بيانات.mkdir(parents=True,exist_ok=True)
    التحقق_من_صحة_إبلاغ={'passed':False,'linux_loaded':False,'kernel_sha256':hashlib.sha256((يعرض_جذر/'build/kernel8.img').read_bytes()).hexdigest()}
    try:
        subprocess.check_call(['javac','--release','8','-encoding','UTF-8','-d',str(مقياس_بيانات),str(يعرض_جذر/'اختبارات/جافا/يختبر_بث.java')])
        بيانات_منصب=subprocess.run(['python3',str(يعرض_جذر/'أدوات/ينفذ_ملف.py'),str(مقياس_بيانات/'يختبر_بث.class')],stdout=subprocess.PIPE,stderr=subprocess.STDOUT,timeout=120)
        (مقياس_بيانات/'serial.log').write_bytes(بيانات_منصب.stdout);assert بيانات_منصب.returncode==0,بيانات_منصب.stdout.decode('utf-8','replace')
        نص=بيانات_منصب.stdout.decode('utf-8').replace('\r\n','\n');assert '\ntrue\n42\n-1\n시간 قيمة_الحد\nDNS غير_مدعوم\nSTREAM PASS\nexit 0\n' in نص,نص
        التحقق_من_صحة_إبلاغ.update(passed=True,checks=['Socket/ServerSocket connect/accept and local/peer ports','UTF-8 byte array slice I/O and bidirectional reply','EOF after peer close','accept timeout and listener port reuse','unsupported DNS name throws an exception'])
        print('PASS: own JVM stream sockets, UTF-8, EOF, timeout, port reuse')
    finally:(مقياس_بيانات/'report.json').write_text(json.dumps(التحقق_من_صحة_إبلاغ,ensure_ascii=False,indent=2)+'\n')
if __name__=='__main__':تشغيل()
