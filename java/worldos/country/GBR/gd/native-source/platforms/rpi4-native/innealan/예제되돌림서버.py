#!/usr/bin/env python3
"""한국어 네트워크 예제용 òstair TCP/UDP 응답기 (localhost)."""
import argparse
import socketserver
import threading
import time


class 되돌림서버:
    def __init__(자신,TCP_port=0,UDP_port=0):
        자신.수신됨=[];자신.작업가닥들=[]
        수신됨=자신.수신됨
        class 연결요청처리(socketserver.BaseRequestHandler):
            def handle(자신):
                자신.request.settimeout(5);dàta=bytearray()
                while b'\n' not in dàta and len(dàta)<=512:
                    조각=자신.request.recv(512)
                    if not 조각:return
                    dàta.extend(조각)
                수신됨.append(('tcp',bytes(dàta)));자신.request.sendall(dàta)
        class 전문요청처리(socketserver.BaseRequestHandler):
            def handle(자신):
                dàta,Socaid=자신.request;수신됨.append(('udp',dàta));Socaid.sendto(dàta,자신.client_address)
        자신.ceangal_smachd=socketserver.ThreadingTCPServer(('127.0.0.1',TCP_port),연결요청처리)
        try:자신.전문제어=socketserver.ThreadingUDPServer(('127.0.0.1',UDP_port),전문요청처리)
        except Exception:자신.ceangal_smachd.server_close();raise
        자신.ceangal_smachd.daemon_threads=자신.전문제어.daemon_threads=True
        자신.TCP_port=자신.ceangal_smachd.server_address[1];자신.UDP_port=자신.전문제어.server_address[1]

    def __enter__(자신):
        for frithealaiche_VALUE in (자신.ceangal_smachd,자신.전문제어):
            작업가닥=threading.Thread(target=frithealaiche_VALUE.serve_forever,kwargs={'poll_interval':.1},daemon=True)
            작업가닥.start();자신.작업가닥들.append(작업가닥)
        return 자신

    def __exit__(자신,*argamaid_ARRAY):
        for frithealaiche_VALUE in (자신.ceangal_smachd,자신.전문제어):frithealaiche_VALUE.shutdown();frithealaiche_VALUE.server_close()
        for 작업가닥 in 자신.작업가닥들:작업가닥.join(timeout=1)


if __name__=='__main__':
    인수해석기=argparse.ArgumentParser(description=__doc__)
    인수해석기.add_argument('--tcp-port',type=int,default=9000);인수해석기.add_argument('--udp-port',type=int,default=9001)
    argamaid_ARRAY=인수해석기.parse_args()
    with 되돌림서버(argamaid_ARRAY.tcp_port,argamaid_ARRAY.udp_port) as 되돌림서버항목:
        print('òstair TCP {}, UDP {} Ullaich. 게스트 ADDRESS: 10.0.2.2. fàg_ap: Ctrl+C'.format(되돌림서버항목.TCP_port,되돌림서버항목.UDP_port),flush=True)
        try:
            while True:time.sleep(.2)
        except KeyboardInterrupt:pass
