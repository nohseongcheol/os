#!/usr/bin/env python3
import hashlib,json,subprocess
from ᎠᎴᏅᏗᏱ_ᎤᏁᏤᎸᎩ import 기준

def ᎠᎢᏎᏍᏗ():
    결과자료=기준/'build/verification/stream';결과자료.mkdir(parents=True,exist_ok=True)
    ᎤᏙᎯᏳᏒᎢ_ᎬᏂᎨᏒᎢᎬᏁᏗ={'passed':False,'linux_loaded':False,'kernel_sha256':hashlib.sha256((기준/'build/kernel8.img').read_bytes()).hexdigest()}
    try:
        subprocess.check_call(['javac','--release','8','-encoding','UTF-8','-d',str(결과자료),str(기준/'시험/Java/ᎠᏓᎪᎵᏰᏍᎩ_ᎤᏪᎬ.java')])
        자료위치=subprocess.run(['python3',str(기준/'ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/ᎠᎴᏅᏗᏱ_ᎠᏍᏆᏂᎪᏙᏗ.py'),str(결과자료/'ᎠᏓᎪᎵᏰᏍᎩ_ᎤᏪᎬ.class')],stdout=subprocess.PIPE,stderr=subprocess.STDOUT,timeout=120)
        (결과자료/'serial.log').write_bytes(자료위치.stdout);assert 자료위치.returncode==0,자료위치.stdout.decode('utf-8','replace')
        ᎠᎪᎵᏰᏗ=자료위치.stdout.decode('utf-8').replace('\r\n','\n');assert '\ntrue\n42\n-1\n시간 제한\nDNS 미지원\nSTREAM PASS\nexit 0\n' in ᎠᎪᎵᏰᏗ,ᎠᎪᎵᏰᏗ
        ᎤᏙᎯᏳᏒᎢ_ᎬᏂᎨᏒᎢᎬᏁᏗ.update(passed=True,checks=['Socket/ServerSocket connect/accept and local/peer ports','UTF-8 byte array slice I/O and bidirectional reply','EOF after peer close','accept timeout and listener port reuse','unsupported DNS name throws an exception'])
        print('PASS: own JVM stream sockets, UTF-8, EOF, timeout, port reuse')
    finally:(결과자료/'report.json').write_text(json.dumps(ᎤᏙᎯᏳᏒᎢ_ᎬᏂᎨᏒᎢᎬᏁᏗ,ensure_ascii=False,indent=2)+'\n')
if __name__=='__main__':ᎠᎢᏎᏍᏗ()
