#!/usr/bin/env python3
"""Actual EL0 vi, independently preserved terminal sessions and process snapshots."""
import hashlib,json,re,selectors,socket,subprocess,tempfile,time
from pathlib import Path
from ينفذ_أمر import يعرض_جذر,أمر

def تشغيل():
    وجهة_قيمة_منصب=يعرض_جذر/'build/verification/windows';وجهة_قيمة_منصب.mkdir(parents=True,exist_ok=True)
    التحقق_من_صحة_إبلاغ={'passed':False,'linux_loaded':False,'kernel_sha256':hashlib.sha256((يعرض_جذر/'build/kernel8.img').read_bytes()).hexdigest()};سجل_سجل=bytearray()
    with tempfile.TemporaryDirectory(prefix='native-windows-') as مسار_العمل:
        اتصال_التحكم_المحاكى=Path(مسار_العمل)/'qmp.sock'
        بيانات_منصب=subprocess.Popen(أمر()+['-display','none','-monitor','none','-serial','stdio','-qmp','unix:{},server=on,wait=off'.format(اتصال_التحكم_المحاكى)],stdin=subprocess.PIPE,stdout=subprocess.PIPE,stderr=subprocess.STDOUT,bufsize=0)
        محدد_a916db4e=selectors.DefaultSelector();محدد_a916db4e.register(بيانات_منصب.stdout,selectors.EVENT_READ)
        def مؤشر_حدث(وحدة_الثواني=.1):
            for قيمة_المفتاح_المضغوط,_ in محدد_a916db4e.select(وحدة_الثواني):
                القيمة_الثانية=قيمة_المفتاح_المضغوط.fileobj.read(65536)
                if القيمة_الثانية:سجل_سجل.extend(القيمة_الثانية)
            assert b'PANIC:' not in سجل_سجل and b'HALTED' not in سجل_سجل,سجل_سجل[-2048:]
        def انتظار_الاكتمال(علامة,حديث_منصب,وحدة_الثواني=50):
            إنهاء_مكالمة_إزاحة=time.monotonic()+وحدة_الثواني
            while علامة not in سجل_سجل[حديث_منصب:]:
                if time.monotonic()>إنهاء_مكالمة_إزاحة or بيانات_منصب.poll() is not None:raise AssertionError(سجل_سجل[حديث_منصب:].decode('utf-8','replace'))
                مؤشر_حدث()
            return bytes(سجل_سجل[حديث_منصب:])
        def يرسل(القيمة_الثانية,علامة=b'jkoros-native> '):
            حديث_منصب=len(سجل_سجل);بيانات_منصب.stdin.write(القيمة_الثانية);بيانات_منصب.stdin.flush();return انتظار_الاكتمال(علامة,حديث_منصب)
        def الصدفة(سلسلة_بيانات):return يرسل((سلسلة_بيانات+'; echo __DONE__').encode()+b'\n',b'\r\n__DONE__\r\n')
        def اختصار_قيمة(الفهرس_الثالث):return bytes([30,2,الفهرس_الثالث,0,0,0,0])
        def نقرة_زر(الإحداثي_س,الزر_Y_إحداثيات):return bytes([30,1,1,الإحداثي_س&255,الإحداثي_س>>8,الزر_Y_إحداثيات&255,الزر_Y_إحداثيات>>8,30,1,0,الإحداثي_س&255,الإحداثي_س>>8,الزر_Y_إحداثيات&255,الزر_Y_إحداثيات>>8])
        def أمر_الوضع():
            بيانات_منصب.stdin.write(b'\x1b');بيانات_منصب.stdin.flush();إنهاء_مكالمة_إزاحة=time.monotonic()+.2
            while time.monotonic()<إنهاء_مكالمة_إزاحة:مؤشر_حدث(.03)
        try:
            انتظار_الاكتمال(b'jkoros-native> ',0)
            الصدفة('terminal');مؤشر_حدث(.3)
            الصدفة('mkdir first; cd first; export NAME=one')
            يرسل('vi أول.py\n'.encode(),b'NORMAL')
            يرسل('i값 = 21\nprint(قيمة * 2)\n'.encode(),b'INSERT')
            # A live editor survives the old two-second deadline and can be suspended.
            إنهاء_مكالمة_إزاحة=time.monotonic()+3
            while time.monotonic()<إنهاء_مكالمة_إزاحة:مؤشر_حدث(.1)
            يرسل(اختصار_قيمة(1),b'TERMINAL FOCUS 2');مؤشر_حدث(.2)
            assert b'/\r\n' in الصدفة('pwd')
            الصدفة('export NAME=two')
            يرسل('vi ثان.txt\n'.encode(),b'NORMAL')
            يرسل('i두 번째 نافذة\n'.encode(),b'INSERT')
            يرسل(نقرة_زر(180,12),b'TERMINAL FOCUS 1');مؤشر_حدث(.2)
            أمر_الوضع();يرسل(b':wq\r')
            assert b'one:/first' in الصدفة('echo "$NAME:$PWD"')
            assert 'قيمة = 21\r\nprint(قيمة * 2)'.encode() in الصدفة('cat أول.py')
            نتيجة=الصدفة('python أول.py');assert b'42\r\n' in نتيجة,نتيجة
            # Close the first shell with its actual title-bar X; second editor resumes.
            يرسل(نقرة_زر(560,63),b'TERMINAL FOCUS 2');مؤشر_حدث(.2)
            أمر_الوضع();يرسل(b':wq\r')
            assert b'two:/' in الصدفة('echo "$NAME:$PWD"')
            assert '두 번째 نافذة'.encode() in الصدفة('cat ثان.txt')
            # Edit persisted text, undo, refuse an unsaved quit, then explicitly discard.
            يرسل('vi ثان.txt\n'.encode(),b'NORMAL');يرسل(b'xu',b'NORMAL')
            يرسل(b'iX',b'INSERT');أمر_الوضع();يرسل(b':q\r',b'Unsaved')
            يرسل(b':q!\r');assert '두 번째 نافذة'.encode() in الصدفة('cat ثان.txt')
            يرسل(اختصار_قيمة(1),b'TERMINAL FOCUS 1');مؤشر_حدث(.2)
            يرسل(اختصار_قيمة(1),b'TERMINAL FOCUS 3');مؤشر_حدث(.2)
            يرسل(اختصار_قيمة(1),b'TERMINAL FOCUS 4');مؤشر_حدث(.2)
            # Drag the fourth terminal, then close a running editor with unsaved text.
            بيانات_منصب.stdin.write(bytes([30,1,1,200,0,116,0,30,1,1,170,0,96,0,30,1,0,170,0,96,0]));بيانات_منصب.stdin.flush()
            الصدفة('echo DRAGGED_OK')
            يرسل('vi 버릴문서.txt\n'.encode(),b'NORMAL')
            يرسل('i저장하지 않은 بيانات'.encode(),b'INSERT')
            يرسل(نقرة_زر(578,97),b'TERMINAL FOCUS 3');مؤشر_حدث(.2)
            assert '버릴문서.txt'.encode() not in الصدفة('ls')
            يرسل(اختصار_قيمة(1),b'TERMINAL FOCUS 4');مؤشر_حدث(.2)
            الصدفة('echo REUSED_WINDOW_OK')
            مكتمل_مبلغ=سجل_سجل.rfind(b'\r\n__DONE__\r\n')+len(b'\r\n__DONE__\r\n')
            انتظار_الاكتمال(b'jkoros-native> ',مكتمل_مبلغ)
            # UART completion precedes the next QEMU display refresh.
            إنهاء_مكالمة_إزاحة=time.monotonic()+.3
            while time.monotonic()<إنهاء_مكالمة_إزاحة:مؤشر_حدث(.05)
            with socket.socket(socket.AF_UNIX) as رمز_الحرف:
                رمز_الحرف.settimeout(10);رمز_الحرف.connect(str(اتصال_التحكم_المحاكى))
                with رمز_الحرف.makefile('rwb') as ملف_إدخال_3d0c1245:
                    json.loads(ملف_إدخال_3d0c1245.readline())
                    for طلب_قيمة in ({'execute':'qmp_capabilities'},{'execute':'screendump','arguments':{'filename':str(وجهة_قيمة_منصب/'four-terminals.png'),'format':'png'}}):
                        ملف_إدخال_3d0c1245.write((json.dumps(طلب_قيمة)+'\n').encode());ملف_إدخال_3d0c1245.flush()
                        while True:
                            القيمة_المعادة=json.loads(ملف_إدخال_3d0c1245.readline())
                            if 'error' in القيمة_المعادة:raise AssertionError(القيمة_المعادة)
                            if 'return' in القيمة_المعادة:break
            from PIL import Image
            قائمة_البكسلات=Image.open(str(وجهة_قيمة_منصب/'four-terminals.png')).convert('RGB')
            for زوج_إحداثيات,لون_البكسل in [((12,48),(56,68,96)),((590,66),(56,68,96)),((44,84),(56,68,96)),((60,102),(32,80,144))]:
                assert قائمة_البكسلات.getpixel(زوج_إحداثيات)==لون_البكسل,(زوج_إحداثيات,قائمة_البكسلات.getpixel(زوج_إحداثيات))
            الصدفة('echo FOUR_WINDOWS_OK')
            التحقق_من_صحة_إبلاغ.update(passed=True,checks=['EL0 UTF-8 vi create/save/edit/undo/unsaved quit/discard','interactive editor survives 3 seconds','two suspended vi instances preserve memory/registers and independent cwd/env','dragged title-bar X terminates unsaved vi, frees process, and permits window reuse','four native terminal windows','Korean Python identifiers compile and run after vi save'])
            print('PASS: native four-window desktop, independent shells, suspended EL0 vi, Korean coding')
        finally:
            if بيانات_منصب.poll() is None:بيانات_منصب.terminate()
            try:بيانات_منصب.wait(timeout=5)
            except subprocess.TimeoutExpired:بيانات_منصب.kill();بيانات_منصب.wait()
            محدد_a916db4e.close();بيانات_منصب.stdin.close();بيانات_منصب.stdout.close();(وجهة_قيمة_منصب/'serial.log').write_bytes(سجل_سجل);(وجهة_قيمة_منصب/'report.json').write_text(json.dumps(التحقق_من_صحة_إبلاغ,ensure_ascii=False,indent=2)+'\n')
if __name__=='__main__':تشغيل()
