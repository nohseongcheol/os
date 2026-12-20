#!/usr/bin/env python3
"""Native Swing rendering, Java callbacks, Korean wrappers and session switching."""
import hashlib,json,re,selectors,socket,subprocess,tempfile,time
from pathlib import Path
from ينفذ_أمر import يعرض_جذر,أمر

def تشغيل():
    وجهة_قيمة_منصب=يعرض_جذر/'build/verification/swing';وجهة_قيمة_منصب.mkdir(parents=True,exist_ok=True)
    فئة_مسار=يعرض_جذر/'build/verification/new-java';فئة_مسار.mkdir(parents=True,exist_ok=True)
    subprocess.check_call(['javac','--release','8','-encoding','UTF-8','-cp',str(يعرض_جذر/'dist/jkoros-native-korean.jar'),'-d',str(فئة_مسار),str(يعرض_جذر/'اختبارات/جافا/اختبار_Swing.java'),str(يعرض_جذر/'اختبارات/جافا/اختبار_نافذة_هانغل.java')])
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
            بيانات=(يعرض_جذر/'build/verification/new-java/اختبار_Swing.class').read_bytes()
            يرسل('load اختبار_Swing.class\n'.encode(),b'hex> ')
            for الفهرس_الترتيبي in range(0,len(بيانات),64):يرسل(بيانات[الفهرس_الترتيبي:الفهرس_الترتيبي+64].hex().encode()+b'\n',b'hex> ')
            يرسل(b'.\n')
            يرسل('java اختبار_Swing\n'.encode(),b'SWING READY')
            إنهاء_مكالمة_إزاحة=time.monotonic()+3
            while time.monotonic()<إنهاء_مكالمة_إزاحة:مؤشر_حدث(.1)
            # JFrame centered at (120,100), content at y=130.
            يرسل(نقرة_زر(200,210),b'',)  # focus JTextField
            بيانات_منصب.stdin.write('누리'.encode());بيانات_منصب.stdin.flush()
            إنهاء_مكالمة_إزاحة=time.monotonic()+.3
            while time.monotonic()<إنهاء_مكالمة_إزاحة:مؤشر_حدث(.05)
            نتيجة=يرسل(نقرة_زر(200,255),'SWING CLICK 이름누리'.encode())
            انتظار_الاكتمال(b'true',len(سجل_سجل)-len(نتيجة))
            يرسل(اختصار_قيمة(1),b'TERMINAL FOCUS 2')
            نتيجة=الصدفة('echo GUI_SUSPENDED_OK');assert b'GUI_SUSPENDED_OK' in نتيجة
            يرسل(نقرة_زر(180,12),b'TERMINAL FOCUS 1')
            إنهاء_مكالمة_إزاحة=time.monotonic()+.3
            while time.monotonic()<إنهاء_مكالمة_إزاحة:مؤشر_حدث(.05)
            with socket.socket(socket.AF_UNIX) as رمز_الحرف:
                رمز_الحرف.settimeout(10);رمز_الحرف.connect(str(اتصال_التحكم_المحاكى))
                with رمز_الحرف.makefile('rwb') as ملف_إدخال_3d0c1245:
                    json.loads(ملف_إدخال_3d0c1245.readline())
                    for طلب_قيمة in ({'execute':'qmp_capabilities'},{'execute':'screendump','arguments':{'filename':str(وجهة_قيمة_منصب/'native-swing.png'),'format':'png'}}):
                        ملف_إدخال_3d0c1245.write((json.dumps(طلب_قيمة)+'\n').encode());ملف_إدخال_3d0c1245.flush()
                        while True:
                            القيمة_المعادة=json.loads(ملف_إدخال_3d0c1245.readline())
                            if 'error' in القيمة_المعادة:raise AssertionError(القيمة_المعادة)
                            if 'return' in القيمة_المعادة:break
            يرسل(نقرة_زر(505,115))
            الصدفة('echo SWING_CLOSED_OK')
            بيانات=(فئة_مسار/'اختبار_نافذة_هانغل.class').read_bytes()
            يرسل('load اختبار_نافذة_هانغل.class\n'.encode(),b'hex> ')
            for الفهرس_الترتيبي in range(0,len(بيانات),64):يرسل(بيانات[الفهرس_الترتيبي:الفهرس_الترتيبي+64].hex().encode()+b'\n',b'hex> ')
            يرسل(b'.\n')
            يرسل('java اختبار_نافذة_هانغل\n'.encode(),b'KOREAN SWING READY')
            يرسل(نقرة_زر(200,255),'KOREAN SWING CLICK اسم'.encode())
            يرسل(نقرة_زر(505,115))
            الصدفة('echo KOREAN_SWING_CLOSED_OK')
            التحقق_من_صحة_إبلاغ.update(passed=True,direct_korean_gui=True,checks=['standard javax.swing JFrame/JLabel/JTextField/JButton in own EL0 JVM','SwingUtilities.invokeLater and ActionListener callbacks','Korean GUI text and UTF-8 keyboard input','3-second GUI lifetime and suspend/resume across terminals','JFrame title-bar X disposes window and returns to shell','العربية نافذة/زر/إجراء_إشعار/حدث_يدرج directly allocate objects and dispatch Korean callbacks; distinct from standard GUI types'])
            print('PASS: native Swing subset, Unicode input, action callback, lifecycle and suspension')
        finally:
            if بيانات_منصب.poll() is None:بيانات_منصب.terminate()
            try:بيانات_منصب.wait(timeout=5)
            except subprocess.TimeoutExpired:بيانات_منصب.kill();بيانات_منصب.wait()
            محدد_a916db4e.close();بيانات_منصب.stdin.close();بيانات_منصب.stdout.close();(وجهة_قيمة_منصب/'serial.log').write_bytes(سجل_سجل);(وجهة_قيمة_منصب/'report.json').write_text(json.dumps(التحقق_من_صحة_إبلاغ,ensure_ascii=False,indent=2)+'\n')
if __name__=='__main__':تشغيل()
