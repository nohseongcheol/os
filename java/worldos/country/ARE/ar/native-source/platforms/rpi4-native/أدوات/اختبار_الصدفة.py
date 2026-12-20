#!/usr/bin/env python3
"""ذاتي 커널의 الصدفة, 프로세스 إدخال_إخراج, Unicode GUI 터미널을 الفعلي_بيانات raspi4b에서 اختبارات."""
import hashlib
import json
from pathlib import Path
import re
import selectors
import socket
import subprocess
import tempfile
import time
from ينفذ_أمر import يعرض_جذر, أمر


def تشغيل():
    الناتج = يعرض_جذر / 'build/verification/shell'; الناتج.mkdir(parents=True, exist_ok=True)
    التحقق_من_صحة_إبلاغ = {'passed': False, 'linux_loaded': False, 'checks': [], 'kernel_sha256': hashlib.sha256((يعرض_جذر / 'build/kernel8.img').read_bytes()).hexdigest()}
    نسخة_مكتوبة = bytearray()
    with tempfile.TemporaryDirectory(prefix='native-shell-') as مسار_العمل:
        اتصال_التحكم_المحاكى = Path(مسار_العمل) / 'qmp.sock'
        عملية = subprocess.Popen(أمر()+['-display','none','-monitor','none','-serial','stdio','-qmp','unix:{},server=on,wait=off'.format(اتصال_التحكم_المحاكى)],stdin=subprocess.PIPE,stdout=subprocess.PIPE,stderr=subprocess.STDOUT,bufsize=0)
        مراقب_الجاهزية=selectors.DefaultSelector(); مراقب_الجاهزية.register(عملية.stdout,selectors.EVENT_READ)
        def يستلم_رسالة(علامة, مهلة_التنفيذ=45):
            بيانات=bytearray(); إنهاء_مكالمة_إزاحة=time.monotonic()+مهلة_التنفيذ
            while علامة not in بيانات:
                if time.monotonic()>إنهاء_مكالمة_إزاحة or عملية.poll() is not None: raise AssertionError('UART timeout/exit: '+بيانات.decode('utf-8','replace'))
                for قيمة_المفتاح_المضغوط,_ in مراقب_الجاهزية.select(.1):
                    قيمة_الجزء=قيمة_المفتاح_المضغوط.fileobj.read(4096)
                    if قيمة_الجزء: بيانات.extend(قيمة_الجزء); نسخة_مكتوبة.extend(قيمة_الجزء)
                if b'PANIC:' in بيانات or b'FAIL ' in بيانات: raise AssertionError(بيانات)
            return بيانات.decode('utf-8','replace').replace('\r\n','\n')
        def يرسل(بيانات, علامة=b'jkoros-native> '):
            عملية.stdin.write(بيانات); عملية.stdin.flush(); return يستلم_رسالة(علامة)
        def الصدفة(سطر, *الناتج_المتوقع):
            نتيجة=يرسل(سطر.encode()+b'\n')
            for قيمة in الناتج_المتوقع: assert قيمة in نتيجة, (سطر,قيمة,نتيجة)
            return نتيجة
        def ملف(اسم):
            نص=الصدفة('hex '+اسم,'HEX BEGIN','HEX END'); بحث_مقياس=re.search(r'HEX BEGIN (\d+)\n(.*?)HEX END',نص,re.S)
            بيانات=bytes.fromhex(''.join(بحث_مقياس.group(2).split())); assert len(بيانات)==int(بحث_مقياس.group(1)); return بيانات
        try:
            يستلم_رسالة(b'jkoros-native> ')
            الصدفة('mkdir تنفيذ_المهمة; cd تنفيذ_المهمة; pwd','/تنفيذ_المهمة')
            الصدفة('mkdir 하위; echo "한글 بيانات 😀" > برنامج_التحية.txt')
            assert ملف('برنامج_التحية.txt')=='한글 بيانات 😀\n'.encode()
            الصدفة('cp برنامج_التحية.txt مثيل_قيمة.txt; mv مثيل_قيمة.txt 하위/옮김.txt; cat 하위/옮김.txt','한글 بيانات 😀')
            الصدفة('cd 하위; cat ../برنامج_التحية.txt; cat /تنفيذ_المهمة/برنامج_التحية.txt; pwd','한글 بيانات 😀','/تنفيذ_المهمة/하위')
            الصدفة('cd ..; rmdir 하위; echo $?','1\n')
            الصدفة('rm 하위/옮김.txt; rmdir 하위; touch 빈파일; wc -c 빈파일','0\n')
            الصدفة('cp برنامج_التحية.txt برنامج_التحية.txt; echo $?','1\n'); assert ملف('برنامج_التحية.txt')=='한글 بيانات 😀\n'.encode()
            الصدفة('export برنامج_التحية=누리; echo "$인사:${PWD}"; false && echo BAD || echo GOOD','누리:/تنفيذ_المهمة','GOOD')
            assert b'BAD\n' not in ملف('برنامج_التحية.txt')
            الصدفة("echo '$인사' > 리터럴; echo $인사 >> 리터럴")
            assert ملف('리터럴')=='$인사\n누리\n'.encode()
            الصدفة('echo one > كشف_قيمة; echo two >> كشف_قيمة; echo three >> كشف_قيمة')
            الصدفة('cat < كشف_قيمة | grep t | tee 추림 | wc -l','2\n'); assert ملف('추림')==b'two\nthree\n'
            الصدفة('head -n 1 كشف_قيمة > الكاميرا_الأمامية_قيمة; tail -n 1 كشف_قيمة > عودة_قيمة'); assert ملف('앞')==b'one\n'; assert ملف('뒤')==b'three\n'
            الصدفة('grep absent كشف_قيمة; echo $?','1\n')
            الصدفة('echo untouched > يحمي_قيمة')
            الصدفة('echo destroyed > يحمي_قيمة |','명령이 빠졌습니다'); assert ملف('يحمي_قيمة')==b'untouched\n'
            الصدفة('echo "oops','따옴표가 닫히지 않았습니다')
            الصدفة('echo bad &','뒤에서 실행하는 작업은 지원하지 않습니다')
            الصدفة('echo bad 2> يحمي_قيمة','번호를 지정한 ملف مدخل_الواصف إدخال_إخراج تبديل_الوضع'); assert ملف('يحمي_قيمة')==b'untouched\n'
            الصدفة('rm 빈파일 리터럴 كشف_قيمة 추림 الكاميرا_الأمامية_قيمة عودة_قيمة يحمي_قيمة')
            التحقق_من_صحة_إبلاغ['checks'].append('directories/relative and absolute paths/cp/mv/unlink/rmdir/variables/conditions/redirects/pipes/filters/errors')
            # EL0 stdout reaches pipeline, without the shell exit marker leaking into data.
            الصدفة("python -c 'print(123)' | wc -c",'4\n')
            الصدفة("python -c 'print(456)' > تطبيق_f5044b9b.txt"); assert ملف('تطبيق_f5044b9b.txt')==b'456\n'
            الصدفة("echo input | python -c 'import jkoros; print(jkoros.stdin(64)); print(jkoros.stdin(64))'", "b'input\\n'", "b''")
            الصدفة("python -c 'import jkoros; print(jkoros.stdin(64)); print(jkoros.stdin(64))' < تطبيق_f5044b9b.txt", "b'456\\n'", "b''")
            الصدفة("python -c 'print(\"x\"*17000)' | wc -c", 'خطأ -28')
            الصدفة('echo recovered | wc -c','10\n')
            الصدفة("python -c 'import jkoros; print(jkoros.read("+'"/تنفيذ_المهمة/تطبيق_f5044b9b.txt"'+"))'",'456','exit 0')
            الصدفة('cd /; javac Hello.java','Compiled:','exit 0')
            الصدفة('java Hello > /تنفيذ_المهمة/جافا.txt'); assert '안녕하세요'.encode() in ملف('/تنفيذ_المهمة/جافا.txt')
            الصدفة('cd تنفيذ_المهمة; echo "echo script > نتيجة_التنفيذ" > أمر.sh; echo "false || echo recovered >> نتيجة_التنفيذ" >> أمر.sh; sh أمر.sh')
            assert ملف('نتيجة_التنفيذ')==b'script\nrecovered\n'
            الصدفة('rm نتيجة_التنفيذ; echo "exit 7" > خروج_تطبيق.sh; sh خروج_تطبيق.sh; echo $?','7\n')
            الصدفة('rm خروج_تطبيق.sh أمر.sh تطبيق_f5044b9b.txt جافا.txt برنامج_التحية.txt; cd /; rmdir تنفيذ_المهمة')
            التحقق_من_صحة_إبلاغ['checks'].append('EL0 Python/Java stdout routing and absolute VFS paths; script execution and exit status')
            الصدفة('echo history-proof','history-proof')
            نتيجة=يرسل(b'\x1b[A\n',b'\r\nhistory-proof\r\njkoros-native> '); assert نتيجة.count('history-proof')>=2, نتيجة
            يرسل(b'echo eraseX\x7f\n',b'\r\nerase\r\njkoros-native> ')
            نتيجة=يرسل(b'echo ac\x1b[Db\n',b'\r\nabc\r\njkoros-native> '); assert '\nabc\n' in نتيجة, نتيجة
            نتيجة=يرسل(b'ec\tcomplete\n',b'\r\ncomplete\r\njkoros-native> '); assert '\ncomplete\n' in نتيجة,نتيجة
            نتيجة=يرسل('echo 한글X'.encode()+b'\x7f\n', '\r\n한글\r\njkoros-native> '.encode()); assert '\n한글\n' in نتيجة,نتيجة
            نص_طويل='한글'*50
            نتيجة=يرسل(('echo '+نص_طويل+'X').encode()+b'\x7f\x01\x05\n', ('\r\n'+نص_طويل+'\r\njkoros-native> ').encode()); assert '\n'+نص_طويل+'\n' in نتيجة
            الصدفة('terminal','TERMINAL READY')
            الصدفة('clear')
            الصدفة('echo "한글 طرفية ABC xyz 012 😀"','한글 طرفية ABC xyz 012 😀')
            with socket.socket(socket.AF_UNIX) as عميل:
                عميل.settimeout(10); عميل.connect(str(اتصال_التحكم_المحاكى))
                with عميل.makefile('rwb') as بث_قيمة:
                    json.loads(بث_قيمة.readline())
                    def استدعاء(اسم,وسيطة_صفيف=None):
                        شبكة_رسالة={'execute':اسم}
                        if وسيطة_صفيف: شبكة_رسالة['arguments']=وسيطة_صفيف
                        بث_قيمة.write((json.dumps(شبكة_رسالة)+'\n').encode()); بث_قيمة.flush()
                        while True:
                            رد=json.loads(بث_قيمة.readline())
                            if 'error' in رد: raise AssertionError(رد)
                            if 'return' in رد: return رد['return']
                    استدعاء('qmp_capabilities')
                    صورة=الناتج/'terminal.ppm'; استدعاء('screendump',{'filename':str(صورة),'format':'ppm'})
                    استدعاء('screendump',{'filename':str(الناتج/'terminal.png'),'format':'png'})
                    بيانات=صورة.read_bytes().split(b'\n',3)[3]
                    def عنصر_صورة(الإحداثي_س,الزر_Y_إحداثيات): return tuple(بيانات[(الزر_Y_إحداثيات*640+الإحداثي_س)*3:(الزر_Y_إحداثيات*640+الإحداثي_س)*3+3])
                    assert عنصر_صورة(12,48)==(32,80,144),عنصر_صورة(12,48)
                    assert len(set(عنصر_صورة(الإحداثي_س,الزر_Y_إحداثيات) for الزر_Y_إحداثيات in range(100,116) for الإحداثي_س in range(24,56)))>1,'Hangul glyphs missing'
                    الصدفة('python -c \'print("GUI PROCESS OUTPUT")\'','GUI PROCESS OUTPUT','exit 0')
                    الصدفة("python -c 'import jkoros; jkoros.rect(0,0,640,480,0)'", 'exit 0')
                    استدعاء('screendump',{'filename':str(صورة),'format':'ppm'})
                    بيانات_مستعادة=صورة.read_bytes().split(b'\n',3)[3]
                    assert tuple(بيانات_مستعادة[(48*640+12)*3:(48*640+12)*3+3])==(32,80,144),'terminal frame not restored after graphics program'
                    الصدفة('echo test > visible.txt; cat visible.txt','test')
                    for الفهرس_الترتيبي in range(27): الصدفة('echo scroll-'+str(الفهرس_الترتيبي),'scroll-'+str(الفهرس_الترتيبي))
                    يرسل(b'\x1b[5~\x1b[6~\n')
                    استدعاء('screendump',{'filename':str(الناتج/'terminal-scroll.png'),'format':'png'})
                    نتيجة=يرسل(b'\x1b[24~\n',b'jkoros-native> '); assert 'TERMINAL CLOSED' in نتيجة,نتيجة
                    الصدفة('rm visible.txt')
                    استدعاء('quit')
            عملية.wait(timeout=5)
            التحقق_من_صحة_إبلاغ['checks'].append('history/arrows/UTF-8 deletion/completion/terminal open/close/scrollback/Hangul framebuffer pixels/EL0 GUI output')
            التحقق_من_صحة_إبلاغ['passed']=True; print('PASS: native shell, directories, redirects/pipelines, scripts, editor, Unicode terminal')
        finally:
            if عملية.poll() is None:
                عملية.terminate()
                try: عملية.wait(timeout=5)
                except subprocess.TimeoutExpired: عملية.kill(); عملية.wait()
            مراقب_الجاهزية.close(); عملية.stdin.close(); عملية.stdout.close()
            (الناتج/'serial.log').write_bytes(نسخة_مكتوبة)
            (الناتج/'report.json').write_text(json.dumps(التحقق_من_صحة_إبلاغ,ensure_ascii=False,indent=2)+'\n')


if __name__=='__main__': تشغيل()
