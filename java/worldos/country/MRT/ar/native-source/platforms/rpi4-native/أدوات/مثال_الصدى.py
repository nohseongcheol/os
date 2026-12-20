#!/usr/bin/env python3
"""العربية 네트워크 예제용 مضيف TCP/UDP 응답기 (localhost)."""
import argparse
import socketserver
import threading
import time


class ارتداد_خوادم:
    def __init__(قيمة_الكائن_ذاته,TCP_منفذ=0,بروتوكول_مخطط_بيانات_المستخدم_منفذ=0):
        قيمة_الكائن_ذاته.تم_الاستلام=[];قيمة_الكائن_ذاته.الخيوط=[]
        تم_الاستلام=قيمة_الكائن_ذاته.تم_الاستلام
        class مؤشر_صديق_طلب(socketserver.BaseRequestHandler):
            def handle(قيمة_الكائن_ذاته):
                قيمة_الكائن_ذاته.request.settimeout(5);بيانات=bytearray()
                while b'\n' not in بيانات and len(بيانات)<=512:
                    قيمة_الجزء=قيمة_الكائن_ذاته.request.recv(512)
                    if not قيمة_الجزء:return
                    بيانات.extend(قيمة_الجزء)
                تم_الاستلام.append(('tcp',bytes(بيانات)));قيمة_الكائن_ذاته.request.sendall(بيانات)
        class مخطط_بيانات_مؤشر_طلب(socketserver.BaseRequestHandler):
            def handle(قيمة_الكائن_ذاته):
                بيانات,مأخذ_التوصيل_قيمة=قيمة_الكائن_ذاته.request;تم_الاستلام.append(('udp',بيانات));مأخذ_التوصيل_قيمة.sendto(بيانات,قيمة_الكائن_ذاته.client_address)
        قيمة_الكائن_ذاته.صديق_تحكم=socketserver.ThreadingTCPServer(('127.0.0.1',TCP_منفذ),مؤشر_صديق_طلب)
        try:قيمة_الكائن_ذاته.مخطط_بيانات_تحكم=socketserver.ThreadingUDPServer(('127.0.0.1',بروتوكول_مخطط_بيانات_المستخدم_منفذ),مخطط_بيانات_مؤشر_طلب)
        except Exception:قيمة_الكائن_ذاته.صديق_تحكم.server_close();raise
        قيمة_الكائن_ذاته.صديق_تحكم.daemon_threads=قيمة_الكائن_ذاته.مخطط_بيانات_تحكم.daemon_threads=True
        قيمة_الكائن_ذاته.TCP_منفذ=قيمة_الكائن_ذاته.صديق_تحكم.server_address[1];قيمة_الكائن_ذاته.بروتوكول_مخطط_بيانات_المستخدم_منفذ=قيمة_الكائن_ذاته.مخطط_بيانات_تحكم.server_address[1]

    def __enter__(قيمة_الكائن_ذاته):
        for خادم_قيمة in (قيمة_الكائن_ذاته.صديق_تحكم,قيمة_الكائن_ذاته.مخطط_بيانات_تحكم):
            خيطالعمل=threading.Thread(target=خادم_قيمة.serve_forever,kwargs={'poll_interval':.1},daemon=True)
            خيطالعمل.start();قيمة_الكائن_ذاته.الخيوط.append(خيطالعمل)
        return قيمة_الكائن_ذاته

    def __exit__(قيمة_الكائن_ذاته,*وسيطة_صفيف):
        for خادم_قيمة in (قيمة_الكائن_ذاته.صديق_تحكم,قيمة_الكائن_ذاته.مخطط_بيانات_تحكم):خادم_قيمة.shutdown();خادم_قيمة.server_close()
        for خيطالعمل in قيمة_الكائن_ذاته.الخيوط:خيطالعمل.join(timeout=1)


if __name__=='__main__':
    المحلل=argparse.ArgumentParser(description=__doc__)
    المحلل.add_argument('--tcp-port',type=int,default=9000);المحلل.add_argument('--udp-port',type=int,default=9001)
    وسيطة_صفيف=المحلل.parse_args()
    with ارتداد_خوادم(وسيطة_صفيف.tcp_port,وسيطة_صفيف.udp_port) as ارتداد_خادم_إدخال:
        print('مضيف TCP {}, UDP {} إعداد. 게스트 عنوان: 10.0.2.2. خروج_تطبيق: Ctrl+C'.format(ارتداد_خادم_إدخال.TCP_منفذ,ارتداد_خادم_إدخال.بروتوكول_مخطط_بيانات_المستخدم_منفذ),flush=True)
        try:
            while True:time.sleep(.2)
        except KeyboardInterrupt:pass
