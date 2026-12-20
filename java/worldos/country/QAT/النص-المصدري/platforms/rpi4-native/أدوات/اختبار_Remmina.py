#!/usr/bin/env python3
"""Exercise the installed Remmina in an isolated X display and D-Bus session.

Needs Remmina's VNC plugin, xdotool, Xvfb (or the existing ARM64 Xvfb rootfs
and qemu-aarch64), dbus-run-session, and ImageMagick import. Never uses :0.
"""
import hashlib
import json
import os
from pathlib import Path
import re
import selectors
import shutil
import subprocess
import tempfile
import time
from ينفذ_أمر import يعرض_جذر


def تشغيل():
    مقياس_بيانات=يعرض_جذر/'build/verification/remmina';مقياس_بيانات.mkdir(parents=True,exist_ok=True)
    التحقق_من_صحة_إبلاغ={'passed':False,'linux_loaded':False,'kernel_sha256':hashlib.sha256((يعرض_جذر/'build/kernel8.img').read_bytes()).hexdigest()}
    with tempfile.TemporaryDirectory(prefix='jkoros-remmina-') as مسار_العمل:
        مسار_العمل=Path(مسار_العمل);العمليات_الجارية=[];محدد=selectors.DefaultSelector();الدخل_والخرج_التسلسلي=bytearray()
        قيود_السجل=[]
        try:
            ظاهري_يعرض=shutil.which('Xvfb')
            if ظاهري_يعرض: خادم_قيمة=[ظاهري_يعرض]
            else:
                نظام_الملفات_الجذري=يعرض_جذر.parent/'rpi4/build/rootfs'
                خادم_قيمة=['qemu-aarch64','-L',str(نظام_الملفات_الجذري),str(نظام_الملفات_الجذري/'usr/bin/Xvfb')]
            def تشغيل(وسيطة_صفيف,بيئة_التشغيل=None,**وسيطات_مسمّاة):
                سجل_سجل=(مقياس_بيانات/('process-%d.log'%len(قيود_السجل))).open('wb');قيود_السجل.append(سجل_سجل)
                بيانات_منصب=subprocess.Popen(وسيطة_صفيف,env=بيئة_التشغيل,stdout=سجل_سجل,stderr=subprocess.STDOUT,**وسيطات_مسمّاة)
                العمليات_الجارية.append(بيانات_منصب);return بيانات_منصب
            بيئة_التشغيل=dict(os.environ)
            for اسم in ('DISPLAY','WAYLAND_DISPLAY','DBUS_SESSION_BUS_ADDRESS','XAUTHORITY'):بيئة_التشغيل.pop(اسم,None)
            بيئة_التشغيل.update(GTK_IM_MODULE='gtk-im-context-simple',NO_AT_BRIDGE='1',
                XDG_CONFIG_HOME=str(مسار_العمل/'config'),XDG_DATA_HOME=str(مسار_العمل/'data'),XDG_CACHE_HOME=str(مسار_العمل/'cache'))
            قيمة_عددية=next(عدد_العناصر for عدد_العناصر in range(80,200) if not Path('/tmp/.X11-unix/X'+str(عدد_العناصر)).exists() and not Path('/tmp/.X%d-lock'%عدد_العناصر).exists())
            بيئة_التشغيل['DISPLAY']=':'+str(قيمة_عددية)
            جهاز_عرض=تشغيل(خادم_قيمة+[بيئة_التشغيل['DISPLAY'],'-screen','0','1024x768x24','-nolisten','tcp','-ac','-noreset','-extension','GLX'],بيئة_التشغيل=بيئة_التشغيل)
            موعد_نهائي_وقت=time.monotonic()+30
            while True:
                assert جهاز_عرض.poll() is None and time.monotonic()<موعد_نهائي_وقت,'Xvfb failed; see process-0.log'
                اكتمل_الإعداد=subprocess.run(['xdotool','getdisplaygeometry'],env=بيئة_التشغيل,stdout=subprocess.DEVNULL,stderr=subprocess.DEVNULL)
                if اكتمل_الإعداد.returncode==0:break
                time.sleep(.1)
            ضيف=subprocess.Popen(['python3',str(يعرض_جذر/'أدوات/ينفذ_أمر.py'),'--desktop','--port','0'],
                stdin=subprocess.DEVNULL,stdout=subprocess.PIPE,stderr=subprocess.STDOUT,bufsize=0)
            العمليات_الجارية.append(ضيف);محدد.register(ضيف.stdout,selectors.EVENT_READ)
            def انتظار_الاكتمال(علامة,إزاحة_قيمة=0):
                موعد_نهائي_وقت=time.monotonic()+45
                while علامة not in الدخل_والخرج_التسلسلي[إزاحة_قيمة:]:
                    assert ضيف.poll() is None and time.monotonic()<موعد_نهائي_وقت,الدخل_والخرج_التسلسلي[إزاحة_قيمة:].decode('utf-8','replace')
                    for قيمة_المفتاح_المضغوط,_ in محدد.select(.1):
                        بيانات=قيمة_المفتاح_المضغوط.fileobj.read(65536)
                        if بيانات:الدخل_والخرج_التسلسلي.extend(بيانات)
            انتظار_الاكتمال(b'TERMINAL READY');انتظار_الاكتمال(b'jkoros-native> ',الدخل_والخرج_التسلسلي.rfind(b'TERMINAL READY'))
            رقم_المنفذ=int(re.search(rb'DESKTOP VNC 127.0.0.1:(\d+)',الدخل_والخرج_التسلسلي).group(1))
            يحلل=مسار_العمل/'test.remmina'
            يحلل.write_text('[remmina]\nname=JKOROS_KOREAN_TEST\nprotocol=VNC\nserver=127.0.0.1:%d\nviewmode=1\nquality=9\ncolordepth=32\nscale=0\nviewonly=0\n'%رقم_المنفذ)
            تشغيل(['dbus-run-session','--','remmina','-c',str(يحلل)],بيئة_التشغيل=بيئة_التشغيل,start_new_session=True)
            def ظاهري_إدخال_أداة(*وسيطة_صفيف):return subprocess.check_output(['xdotool']+list(وسيطة_صفيف),env=بيئة_التشغيل,stderr=subprocess.STDOUT)
            موعد_نهائي_وقت=time.monotonic()+60;نافذة=None
            while time.monotonic()<موعد_نهائي_وقت:
                بحث_مقياس=subprocess.run(['xdotool','search','--onlyvisible','--name','JKOROS_KOREAN_TEST'],env=بيئة_التشغيل,stdout=subprocess.PIPE,stderr=subprocess.DEVNULL)
                if بحث_مقياس.returncode==0:
                    المرشح=بحث_مقياس.stdout.splitlines()[-1].decode()
                    time.sleep(.5)
                    المركّز_عليه=subprocess.run(['xdotool','windowfocus','--sync',المرشح],env=بيئة_التشغيل,stdout=subprocess.PIPE,stderr=subprocess.STDOUT)
                    if المركّز_عليه.returncode==0:نافذة=المرشح;break
                time.sleep(.1)
            assert نافذة,'Remmina window not found'
            # Click the VNC surface, away from its toolbar and title bar.
            ظاهري_إدخال_أداة('mousemove','--window',نافذة,'280','240','click','1')
            time.sleep(1)
            def المحرف_المدخل(نص):ظاهري_إدخال_أداة('type','--clearmodifiers','--delay','50',نص)
            def قيمة_المفتاح_المضغوط(*المفاتيح_المضغوطة):ظاهري_إدخال_أداة('key','--clearmodifiers',*المفاتيح_المضغوطة)
            إزاحة_قيمة=len(الدخل_والخرج_التسلسلي);المحرف_المدخل('echo ');قيمة_المفتاح_المضغوط('F9');المحرف_المدخل('dkssudgktpdy gksrmf');قيمة_المفتاح_المضغوط('F9','Return')
            انتظار_الاكتمال('\r\n안녕하세요 한글\r\njkoros-native> '.encode(),إزاحة_قيمة)
            إزاحة_قيمة=len(الدخل_والخرج_التسلسلي);المحرف_المدخل('echo ');قيمة_المفتاح_المضغوط('shift+space');المحرف_المدخل('rhk rkqtk');قيمة_المفتاح_المضغوط('shift+space','Return')
            انتظار_الاكتمال('\r\n과 갑사\r\njkoros-native> '.encode(),إزاحة_قيمة)
            إزاحة_قيمة=len(الدخل_والخرج_التسلسلي);المحرف_المدخل('help ko');قيمة_المفتاح_المضغوط('Return')
            انتظار_الاكتمال('한/صفر_مُعامل مفتاح_قيمة, Shift+Space 또는 F9'.encode(),إزاحة_قيمة);انتظار_الاكتمال(b'jkoros-native> ',إزاحة_قيمة)
            إزاحة_قيمة=len(الدخل_والخرج_التسلسلي);المحرف_المدخل('echo ');قيمة_المفتاح_المضغوط('F9');المحرف_المدخل('gksrmf dlfr')
            انتظار_الاكتمال('읽'.encode(),إزاحة_قيمة)
            subprocess.check_call(['import','-display',بيئة_التشغيل['DISPLAY'],'-window',نافذة,str(مقياس_بيانات/'remmina-korean.png')])
            قيمة_المفتاح_المضغوط('F9','Return')
            انتظار_الاكتمال(b'jkoros-native> ',إزاحة_قيمة)
            # الفعلي_بيانات Remmina의 شَاشَة 여백을 찾아 게스트 모서리를 왼쪽으로 끈다.
            from PIL import Image
            رسم_قيمة=Image.open(str(مقياس_بيانات/'remmina-korean.png')).convert('RGB')
            شريط_العناوين=None
            for عمودي_منصب in range(رسم_قيمة.height):
                المواضع_الأفقية=[الموضع_الأفقي for الموضع_الأفقي in range(رسم_قيمة.width) if رسم_قيمة.getpixel((الموضع_الأفقي,عمودي_منصب))==(32,80,144)]
                if len(المواضع_الأفقية)>=500:شريط_العناوين=(min(المواضع_الأفقية),عمودي_منصب);break
            assert شريط_العناوين,'native terminal title bar not found'
            الموضع_الأفقي,عمودي_منصب=شريط_العناوين[0]+564,شريط_العناوين[1]+356
            ظاهري_إدخال_أداة('mousemove','--window',نافذة,str(الموضع_الأفقي),str(عمودي_منصب))
            def انتظار_الصورة_النقطية(اسم,قائمة_النقاط):
                موعد_نهائي_قيمة=time.monotonic()+15
                while True:
                    subprocess.check_call(['import','-display',بيئة_التشغيل['DISPLAY'],'-window',نافذة,str(مقياس_بيانات/اسم)])
                    صورة_نقطية_صورة=Image.open(str(مقياس_بيانات/اسم)).convert('RGB')
                    if all(صورة_نقطية_صورة.getpixel(موضع)==لون_الرسم for موضع,لون_الرسم in قائمة_النقاط):return
                    assert time.monotonic()<موعد_نهائي_قيمة,'Remmina framebuffer did not settle: '+اسم
                    time.sleep(.1)
            انتظار_الصورة_النقطية('remmina-resize-cursor.png',[
                ((الموضع_الأفقي-7,عمودي_منصب-7),(255,255,255)),((الموضع_الأفقي+7,عمودي_منصب+7),(255,255,255))])
            ظاهري_إدخال_أداة('mousedown','1','mousemove','--window',نافذة,str(الموضع_الأفقي-120),str(عمودي_منصب-80),'mouseup','1')
            time.sleep(.4)
            إزاحة_قيمة=len(الدخل_والخرج_التسلسلي);المحرف_المدخل('terminal size');قيمة_المفتاح_المضغوط('Return')
            انتظار_الاكتمال(b'TERMINAL SIZE 53x14\r\n',إزاحة_قيمة)
            ظاهري_إدخال_أداة('mousemove','--window',نافذة,'500','45')
            انتظار_الصورة_النقطية('remmina-resized.png',[
                ((شريط_العناوين[0]+447,شريط_العناوين[1]+279),(39,49,64)),((الموضع_الأفقي,عمودي_منصب),(24,32,48))])
            if shutil.which('dpkg-query'):
                رقم_الإصدار=subprocess.check_output(['dpkg-query','-W','-f','${Version}','remmina']).decode().strip()
            else:
                رقم_الإصدار=subprocess.check_output(['remmina','--version'],env=بيئة_التشغيل,stderr=subprocess.STDOUT).decode('utf-8','replace')
            التحقق_من_صحة_إبلاغ.update(passed=True,display=بيئة_التشغيل['DISPLAY'],remmina_version=رقم_الإصدار,
                checks=['actual Remmina VNC client, isolated X display and D-Bus',
                        'English ASCII keys -> F9 -> Korean composition -> English',
                        'Shift+Space toggles with compound vowels/final splitting',
                        'guest help ko advertises implemented shortcuts','KO title and Korean guest text screenshot',
                        'actual Remmina left-button corner resize changes grid to 53x14'])
            print('PASS: actual Remmina F9/Shift+Space Korean input and help',flush=True)
        finally:
            if not التحقق_من_صحة_إبلاغ['passed'] and 'بيئة_التشغيل' in locals() and بيئة_التشغيل.get('DISPLAY','').startswith(':'):
                try:
                    subprocess.run(['import','-display',بيئة_التشغيل['DISPLAY'],'-window','root',str(مقياس_بيانات/'failure.png')],stdout=subprocess.DEVNULL,stderr=subprocess.DEVNULL,timeout=10)
                except (OSError,subprocess.TimeoutExpired):pass
            for بيانات_منصب in reversed(العمليات_الجارية):
                if بيانات_منصب.poll() is None:
                    if بيانات_منصب.args[0]=='dbus-run-session':
                        import signal
                        os.killpg(بيانات_منصب.pid,signal.SIGTERM)
                    else:بيانات_منصب.terminate()
                    try:بيانات_منصب.wait(timeout=5)
                    except subprocess.TimeoutExpired:بيانات_منصب.kill();بيانات_منصب.wait()
            محدد.close()
            for ملف_إدخال_3d0c1245 in قيود_السجل:ملف_إدخال_3d0c1245.close()
            (مقياس_بيانات/'serial.log').write_bytes(الدخل_والخرج_التسلسلي)
            (مقياس_بيانات/'report.json').write_text(json.dumps(التحقق_من_صحة_إبلاغ,ensure_ascii=False,indent=2)+'\n')


if __name__=='__main__':تشغيل()
