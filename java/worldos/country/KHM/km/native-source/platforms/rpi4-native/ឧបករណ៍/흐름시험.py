#!/usr/bin/env python3
import hashlib,json,subprocess
from អនុវត្ត_ពាក្យបញ្ជា import បញ្ចាំង_ឬស

def រត់():
    ការវាស់វែង_ទិន្នន័យ=បញ្ចាំង_ឬស/'build/verification/stream';ការវាស់វែង_ទិន្នន័យ.mkdir(parents=True,exist_ok=True)
    សុពលភាព_រាយការណ៍={'passed':False,'linux_loaded':False,'kernel_sha256':hashlib.sha256((បញ្ចាំង_ឬស/'build/kernel8.img').read_bytes()).hexdigest()}
    try:
        subprocess.check_call(['javac','--release','8','-encoding','UTF-8','-d',str(ការវាស់វែង_ទិន្នន័យ),str(បញ្ចាំង_ឬស/'시험/Java/흐름시험.java')])
        ទិន្នន័យ_កំណត់ទីតាំង=subprocess.run(['python3',str(បញ្ចាំង_ឬស/'ឧបករណ៍/អនុវត្ត_ឯកសារ.py'),str(ការវាស់វែង_ទិន្នន័យ/'흐름시험.class')],stdout=subprocess.PIPE,stderr=subprocess.STDOUT,timeout=120)
        (ការវាស់វែង_ទិន្នន័យ/'serial.log').write_bytes(ទិន្នន័យ_កំណត់ទីតាំង.stdout);assert ទិន្នន័យ_កំណត់ទីតាំង.returncode==0,ទិន្នន័យ_កំណត់ទីតាំង.stdout.decode('utf-8','replace')
        អត្ថបទ=ទិន្នន័យ_កំណត់ទីតាំង.stdout.decode('utf-8').replace('\r\n','\n');assert '\ntrue\n42\n-1\n시간 제한\nDNS 미지원\nSTREAM PASS\nexit 0\n' in អត្ថបទ,អត្ថបទ
        សុពលភាព_រាយការណ៍.update(passed=True,checks=['Socket/ServerSocket connect/accept and local/peer ports','UTF-8 byte array slice I/O and bidirectional reply','EOF after peer close','accept timeout and listener port reuse','unsupported DNS name throws an exception'])
        print('PASS: own JVM stream sockets, UTF-8, EOF, timeout, port reuse')
    finally:(ការវាស់វែង_ទិន្នន័យ/'report.json').write_text(json.dumps(សុពលភាព_រាយការណ៍,ensure_ascii=False,indent=2)+'\n')
if __name__=='__main__':រត់()
