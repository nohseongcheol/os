#!/usr/bin/env python3
"""الفعلي_بيانات RFB 클라이언트로 QEMU 창의 한글/مفتاح_قيمة/클립보드/마우스와 شَاشَة 전송을 검사한다."""
import hashlib
import json
import re
import selectors
import socket
import struct
import subprocess
import time
from pathlib import Path
from سطح_مكتب_عرض import القيمة_المضبوطة
from ينفذ_أمر import يعرض_جذر


def تشغيل():
    الناتج=يعرض_جذر/'build/verification/desktop'; الناتج.mkdir(parents=True,exist_ok=True)
    عملية=subprocess.Popen(['python3',str(يعرض_جذر/'أدوات/سطح_مكتب_عرض.py'),'--port','0'],stdout=subprocess.PIPE,stderr=subprocess.STDOUT,bufsize=0)
    مراقب_الجاهزية=selectors.DefaultSelector(); مراقب_الجاهزية.register(عملية.stdout,selectors.EVENT_READ)
    نسخة_مكتوبة=bytearray(); التحقق_من_صحة_إبلاغ={'passed':False,'linux_loaded':False,'kernel_sha256':hashlib.sha256((يعرض_جذر/'build/kernel8.img').read_bytes()).hexdigest()}
    def حتى_الحد(علامة,تشغيل=0):
        موعد_نهائي_وقت=time.monotonic()+45
        while علامة not in نسخة_مكتوبة[تشغيل:]:
            if time.monotonic()>موعد_نهائي_وقت or عملية.poll() is not None: raise AssertionError(نسخة_مكتوبة[تشغيل:].decode('utf-8','replace'))
            for قيمة_المفتاح_المضغوط,_ in مراقب_الجاهزية.select(.1):
                بيانات=قيمة_المفتاح_المضغوط.fileobj.read(4096)
                if بيانات: نسخة_مكتوبة.extend(بيانات)
        return bytes(نسخة_مكتوبة[تشغيل:])
    try:
        حتى_الحد(b'TERMINAL READY')
        رقم_المنفذ=int(re.search(rb'DESKTOP VNC 127.0.0.1:(\d+)',نسخة_مكتوبة).group(1))
        with socket.create_connection(('127.0.0.1',رقم_المنفذ),timeout=10) as عميل:
            assert القيمة_المضبوطة(عميل,12)==b'RFB 003.008\n'; عميل.sendall(b'RFB 003.008\n')
            assert 1 in القيمة_المضبوطة(عميل,القيمة_المضبوطة(عميل,1)[0]); عميل.sendall(b'\x01'); assert القيمة_المضبوطة(عميل,4)==b'\0'*4
            عميل.sendall(b'\x01'); القيمة_الابتدائية=القيمة_المضبوطة(عميل,24); assert struct.unpack('>HH',القيمة_الابتدائية[:4])==(640,480); القيمة_المضبوطة(عميل,struct.unpack('>I',القيمة_الابتدائية[20:])[0])
            عميل.sendall(b'\x00\x00\x00\x00'+struct.pack('>BBBBHHHBBB3x',32,24,0,1,255,255,255,16,8,0))
            عميل.sendall(struct.pack('>BBHi',2,0,1,0))
            def قيمة_المفتاح_المضغوط(رمز_قيمة,جار_الضغط=True): عميل.sendall(struct.pack('>BBHI',4,int(جار_الضغط),0,رمز_قيمة))
            def المحرف_المدخل(نص):
                for بيانات_الأحرف in نص:
                    رمز=0xff0d if بيانات_الأحرف=='\n' else ord(بيانات_الأحرف) if ord(بيانات_الأحرف)<256 else 0x01000000|ord(بيانات_الأحرف)
                    قيمة_المفتاح_المضغوط(رمز); قيمة_المفتاح_المضغوط(رمز,False)
            def ضغط_مفتاح(رمز_قيمة): قيمة_المفتاح_المضغوط(رمز_قيمة); قيمة_المفتاح_المضغوط(رمز_قيمة,False)
            # Start with English keys only, as delivered without a host IME.
            إزاحة_قيمة=len(نسخة_مكتوبة); المحرف_المدخل('echo '); ضغط_مفتاح(0xffc6)
            المحرف_المدخل('dkssudgktpdy gksrmf'); ضغط_مفتاح(0xffc6); المحرف_المدخل('\n')
            حتى_الحد('\r\n안녕하세요 한글\r\njkoros-native> '.encode(),إزاحة_قيمة)
            إزاحة_قيمة=len(نسخة_مكتوبة); المحرف_المدخل('echo ')
            قيمة_المفتاح_المضغوط(0xffe1); ضغط_مفتاح(32); قيمة_المفتاح_المضغوط(0xffe1,False)
            المحرف_المدخل('dlfr'); ضغط_مفتاح(0xff08); ضغط_مفتاح(0xff08); المحرف_المدخل('fr')
            ضغط_مفتاح(0xff31); المحرف_المدخل(' EN\n')
            حتى_الحد('\r\n읽 EN\r\njkoros-native> '.encode(),إزاحة_قيمة)
            إزاحة_قيمة=len(نسخة_مكتوبة); المحرف_المدخل('echo '); ضغط_مفتاح(0xff31)
            المحرف_المدخل('rhk rkqtk RkRnd'); ضغط_مفتاح(0xff31); المحرف_المدخل('\n')
            حتى_الحد('\r\n과 갑사 까꿍\r\njkoros-native> '.encode(),إزاحة_قيمة)
            # The same composition edits UTF-8 text in the native vi editor.
            إزاحة_قيمة=len(نسخة_مكتوبة); المحرف_المدخل('vi دخل_هانغل.txt\n'); حتى_الحد(b'NORMAL',إزاحة_قيمة)
            المحرف_المدخل('i'); ضغط_مفتاح(0xffc6); المحرف_المدخل('gksrmf dlfr'); ضغط_مفتاح(0xffc6)
            ضغط_مفتاح(0xff1b); المحرف_المدخل(':wq\n'); حتى_الحد(b'jkoros-native> ',إزاحة_قيمة)
            إزاحة_قيمة=len(نسخة_مكتوبة); المحرف_المدخل('cat دخل_هانغل.txt\n')
            حتى_الحد('한글 읽'.encode(),إزاحة_قيمة); حتى_الحد(b'jkoros-native> ',إزاحة_قيمة)
            إزاحة_قيمة=len(نسخة_مكتوبة); المحرف_المدخل('help ko\n')
            حتى_الحد('한/صفر_مُعامل مفتاح_قيمة, Shift+Space 또는 F9'.encode(),إزاحة_قيمة); حتى_الحد(b'jkoros-native> ',إزاحة_قيمة)
            إزاحة_قيمة=len(نسخة_مكتوبة); المحرف_المدخل('clear\necho "VNC 한글 إدخال_قيمة 😀"\n'); حتى_الحد('VNC 한글 إدخال_قيمة 😀\r\n'.encode(),إزاحة_قيمة)
            إزاحة_قيمة=len(نسخة_مكتوبة); قيمة_المفتاح_المضغوط(0xffe3); قيمة_المفتاح_المضغوط(ord('u')); قيمة_المفتاح_المضغوط(ord('u'),False); قيمة_المفتاح_المضغوط(0xffe3,False); المحرف_المدخل('echo CONTROL_OK\n'); حتى_الحد(b'\r\nCONTROL_OK\r\n',إزاحة_قيمة)
            # A shared clipboard is not a paste command. Require explicit Ctrl+Shift+V.
            حافظة_قيمة='echo "لصق_قيمة مكتمل"\n'.encode(); إزاحة_قيمة=len(نسخة_مكتوبة)
            عميل.sendall(struct.pack('>B3xI',6,len(حافظة_قيمة))+حافظة_قيمة)
            for حدث,_ in مراقب_الجاهزية.select(.15):
                بيانات_حظر=حدث.fileobj.read(4096)
                if بيانات_حظر: نسخة_مكتوبة.extend(بيانات_حظر)
            assert 'لصق_قيمة مكتمل'.encode() not in نسخة_مكتوبة[إزاحة_قيمة:]
            قيمة_المفتاح_المضغوط(0xffe3); قيمة_المفتاح_المضغوط(0xffe1); قيمة_المفتاح_المضغوط(ord('v')); قيمة_المفتاح_المضغوط(ord('v'),False); قيمة_المفتاح_المضغوط(0xffe1,False); قيمة_المفتاح_المضغوط(0xffe3,False)
            # The prompt follows the guest's terminal redraw after command completion.
            حتى_الحد('\r\n붙여넣기 مكتمل\r\njkoros-native> '.encode(),إزاحة_قيمة)
            عميل.sendall(struct.pack('>BBHHHH',3,0,0,0,640,480))
            لون_RGB=bytearray(640*480*3); مدخلات_شوهدت=False
            while not مدخلات_شوهدت:
                إشعار_نص=القيمة_المضبوطة(عميل,1)[0]
                if إشعار_نص==2: continue
                if إشعار_نص==3:
                    حجم=struct.unpack('>I',القيمة_المضبوطة(عميل,7)[3:])[0]; القيمة_المضبوطة(عميل,حجم); continue
                assert إشعار_نص==0,إشعار_نص
                قائمة_المستطيلات=struct.unpack('>H',القيمة_المضبوطة(عميل,3)[1:])[0]
                for _ in range(قائمة_المستطيلات):
                    الإحداثي_س,الزر_Y_إحداثيات,قيمة_العرض_المطلوب,مطلوب_ارتفاع_قيمة,مجموعة_أحرف=struct.unpack('>HHHHi',القيمة_المضبوطة(عميل,12)); assert مجموعة_أحرف==0,مجموعة_أحرف
                    قائمة_البكسلات=القيمة_المضبوطة(عميل,قيمة_العرض_المطلوب*مطلوب_ارتفاع_قيمة*4)
                    for الترتيب_الداخلي in range(مطلوب_ارتفاع_قيمة):
                        for الفهرس_الترتيبي in range(قيمة_العرض_المطلوب):
                            العنوان_الأصلي=(الترتيب_الداخلي*قيمة_العرض_المطلوب+الفهرس_الترتيبي)*4; وجهة_عنوان=((الزر_Y_إحداثيات+الترتيب_الداخلي)*640+الإحداثي_س+الفهرس_الترتيبي)*3
                            لون_RGB[وجهة_عنوان:وجهة_عنوان+3]=bytes((قائمة_البكسلات[العنوان_الأصلي+2],قائمة_البكسلات[العنوان_الأصلي+1],قائمة_البكسلات[العنوان_الأصلي]))
                    مدخلات_شوهدت=True
            assert لون_RGB[(48*640+12)*3:(48*640+12)*3+3]==bytes((32,80,144))
            (الناتج/'vnc-terminal.ppm').write_bytes(b'P6\n640 480\n255\n'+لون_RGB)
            from PIL import Image
            Image.frombytes('RGB',(640,480),bytes(لون_RGB)).save(str(الناتج/'vnc-terminal.png'))
            إزاحة_قيمة=len(نسخة_مكتوبة)
            قيمة_المفتاح_المضغوط(0xffe3); قيمة_المفتاح_المضغوط(0xffe1); قيمة_المفتاح_المضغوط(ord('t')); قيمة_المفتاح_المضغوط(ord('t'),False); قيمة_المفتاح_المضغوط(0xffe1,False); قيمة_المفتاح_المضغوط(0xffe3,False)
            حتى_الحد(b'TERMINAL FOCUS 2',إزاحة_قيمة)
            إزاحة_قيمة=len(نسخة_مكتوبة); المحرف_المدخل('echo SECOND_VNC_WINDOW\n'); حتى_الحد(b'\r\nSECOND_VNC_WINDOW\r\n',إزاحة_قيمة)
            إزاحة_قيمة=len(نسخة_مكتوبة); عميل.sendall(struct.pack('>BBHH',5,1,576,81)); عميل.sendall(struct.pack('>BBHH',5,0,576,81)); حتى_الحد(b'TERMINAL FOCUS 1',إزاحة_قيمة)
            إزاحة_قيمة=len(نسخة_مكتوبة); المحرف_المدخل('python -c \'print("x"*9000)\'\n'); حتى_الحد(b'\r\njkoros-native> ',إزاحة_قيمة)
            assert len(نسخة_مكتوبة)-إزاحة_قيمة>8192,'exercise output longer than bridge status buffer'
            إزاحة_قيمة=len(نسخة_مكتوبة); عميل.sendall(struct.pack('>BBHH',5,1,560,63)); عميل.sendall(struct.pack('>BBHH',5,0,560,63)); حتى_الحد(b'TERMINAL FOCUS 1',إزاحة_قيمة)
            إزاحة_قيمة=len(نسخة_مكتوبة); عميل.sendall(struct.pack('>BBHH',5,1,80,16)); عميل.sendall(struct.pack('>BBHH',5,0,80,16)); حتى_الحد(b'TERMINAL FOCUS 1',إزاحة_قيمة)
            إزاحة_قيمة=len(نسخة_مكتوبة); المحرف_المدخل('echo REOPENED_VNC_WINDOW\n'); حتى_الحد(b'\r\nREOPENED_VNC_WINDOW\r\n',إزاحة_قيمة)
            إزاحة_قيمة=len(نسخة_مكتوبة); المحرف_المدخل('gui\n'); حتى_الحد(b'GUI READY:',إزاحة_قيمة)
            إزاحة_قيمة=len(نسخة_مكتوبة); عميل.sendall(struct.pack('>BBHH',5,1,80,332)); عميل.sendall(struct.pack('>BBHH',5,0,80,332)); حتى_الحد(b'TERMINAL READY',إزاحة_قيمة)
            التحقق_من_صحة_إبلاغ.update(passed=True,checks=['RFB 3.8 handshake and actual 640x480 raw framebuffer','F9, Shift+Space and Hangul toggle: ASCII two-set keys compose Korean in shell and vi','compound vowels/finals, resyllabification and composition Backspace','help ko lists implemented shortcuts','Unicode Hangul/emoji keysyms -> guest shell','Ctrl modifiers and explicit clipboard paste; no clipboard auto-execution','Ctrl+Shift+T creates second native terminal, mouse X closes it','mouse close after 9 KiB output, desktop new-terminal button and legacy launcher button'])
        print('PASS: actual VNC keyboard/Unicode/paste/mouse/framebuffer -> native terminal')
    finally:
        if عملية.poll() is None:
            عملية.terminate()
            try: عملية.wait(timeout=8)
            except subprocess.TimeoutExpired: عملية.kill(); عملية.wait()
        مراقب_الجاهزية.close(); عملية.stdout.close()
        (الناتج/'serial.log').write_bytes(نسخة_مكتوبة)
        (الناتج/'report.json').write_text(json.dumps(التحقق_من_صحة_إبلاغ,indent=2)+'\n')


if __name__=='__main__': تشغيل()
