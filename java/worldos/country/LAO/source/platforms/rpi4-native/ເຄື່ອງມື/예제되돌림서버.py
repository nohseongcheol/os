#!/usr/bin/env python3
"""한국어 네트워크 예제용 ໂຮສ TCP/UDP 응답기 (localhost)."""
import argparse
import socketserver
import threading
import time


class 되돌림서버:
    def __init__(자신,ທີຊີພີ_ຜອດ=0,ຢູດີພີ_ຜອດ=0):
        자신.수신됨=[];자신.작업가닥들=[]
        수신됨=자신.수신됨
        class 연결요청처리(socketserver.BaseRequestHandler):
            def handle(자신):
                자신.request.settimeout(5);ຂໍ້ມູນ=bytearray()
                while b'\n' not in ຂໍ້ມູນ and len(ຂໍ້ມູນ)<=512:
                    조각=자신.request.recv(512)
                    if not 조각:return
                    ຂໍ້ມູນ.extend(조각)
                수신됨.append(('tcp',bytes(ຂໍ້ມູນ)));자신.request.sendall(ຂໍ້ມູນ)
        class 전문요청처리(socketserver.BaseRequestHandler):
            def handle(자신):
                ຂໍ້ມູນ,소켓=자신.request;수신됨.append(('udp',ຂໍ້ມູນ));소켓.sendto(ຂໍ້ມູນ,자신.client_address)
        자신.ການເຊື່ອມຕໍ່_ຄວບຄຸມ=socketserver.ThreadingTCPServer(('127.0.0.1',ທີຊີພີ_ຜອດ),연결요청처리)
        try:자신.전문제어=socketserver.ThreadingUDPServer(('127.0.0.1',ຢູດີພີ_ຜອດ),전문요청처리)
        except Exception:자신.ການເຊື່ອມຕໍ່_ຄວບຄຸມ.server_close();raise
        자신.ການເຊື່ອມຕໍ່_ຄວບຄຸມ.daemon_threads=자신.전문제어.daemon_threads=True
        자신.ທີຊີພີ_ຜອດ=자신.ການເຊື່ອມຕໍ່_ຄວບຄຸມ.server_address[1];자신.ຢູດີພີ_ຜອດ=자신.전문제어.server_address[1]

    def __enter__(자신):
        for ເຊີຟເວີ in (자신.ການເຊື່ອມຕໍ່_ຄວບຄຸມ,자신.전문제어):
            작업가닥=threading.Thread(target=ເຊີຟເວີ.serve_forever,kwargs={'poll_interval':.1},daemon=True)
            작업가닥.start();자신.작업가닥들.append(작업가닥)
        return 자신

    def __exit__(자신,*ຂໍ້ພິສູດ_ການຈັດຄ່າຮອບວຽນ):
        for ເຊີຟເວີ in (자신.ການເຊື່ອມຕໍ່_ຄວບຄຸມ,자신.전문제어):ເຊີຟເວີ.shutdown();ເຊີຟເວີ.server_close()
        for 작업가닥 in 자신.작업가닥들:작업가닥.join(timeout=1)


if __name__=='__main__':
    ຕົວແຍກວິເຄາະ=argparse.ArgumentParser(description=__doc__)
    ຕົວແຍກວິເຄາະ.add_argument('--tcp-port',type=int,default=9000);ຕົວແຍກວິເຄາະ.add_argument('--udp-port',type=int,default=9001)
    ຂໍ້ພິສູດ_ການຈັດຄ່າຮອບວຽນ=ຕົວແຍກວິເຄາະ.parse_args()
    with 되돌림서버(ຂໍ້ພິສູດ_ການຈັດຄ່າຮອບວຽນ.tcp_port,ຂໍ້ພິສູດ_ການຈັດຄ່າຮອບວຽນ.udp_port) as 되돌림서버항목:
        print('ໂຮສ TCP {}, UDP {} ກະ_ກຽມ. 게스트 ອີເມວ: 10.0.2.2. ອອກ_ແອັບ: Ctrl+C'.format(되돌림서버항목.ທີຊີພີ_ຜອດ,되돌림서버항목.ຢູດີພີ_ຜອດ),flush=True)
        try:
            while True:time.sleep(.2)
        except KeyboardInterrupt:pass
