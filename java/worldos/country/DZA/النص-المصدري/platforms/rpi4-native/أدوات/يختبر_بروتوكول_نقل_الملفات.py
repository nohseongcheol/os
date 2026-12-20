#!/usr/bin/env python3
"""Real host TCP client -> SLIP -> bare-metal lwIP -> FTP -> Java VFS."""
import ftplib
import hashlib
import io
import json
import selectors
import socket
import subprocess
import time
import zipfile
from جسر_3de4fe3a import جسر_3de4fe3a
from ينفذ_أمر import يعرض_جذر, أمر
from أداة_اختبار_الصدى import أداة_اختبار_الصدى
from اختبار_ELF import مثال_لينكس


def تشغيل():
    مقياس_بيانات = يعرض_جذر / 'build/verification/ftp'; مقياس_بيانات.mkdir(parents=True, exist_ok=True)
    التحقق_من_صحة_إبلاغ = {'passed': False, 'linux_loaded': False, 'checks': [],
              'kernel_sha256': hashlib.sha256((يعرض_جذر / 'build/kernel8.img').read_bytes()).hexdigest()}
    نسخة_مكتوبة = bytearray()
    شفرة_جافا_المصدرية = مقياس_بيانات / 'يختبر_يُجمع.java'
    شفرة_جافا_المصدرية.write_text('public class يختبر_يُجمع { public static void main(String[] وسائط) throws Exception { العربية.ذاتي.مخرجات.كتابة_خط("JAR ينفذ_أمر: " + وسائط[0]); العربية.ذاتي.ملف.كتابة("jar.txt", "ذاتي نواة_قيمة ملف"); العربية.ذاتي.مخرجات.كتابة_خط(العربية.ذاتي.ملف.قراءة("jar.txt")); } }', encoding='utf-8')
    subprocess.check_call(['javac', '--release', '8', '-encoding', 'UTF-8', '-cp', str(يعرض_جذر/'build/java-library/classes'), '-d', str(مقياس_بيانات), str(شفرة_جافا_المصدرية)])
    أرشيف = io.BytesIO()
    with zipfile.ZipFile(أرشيف, 'w', zipfile.ZIP_DEFLATED) as حزمة_جافا:
        حزمة_جافا.writestr('META-INF/MANIFEST.MF', 'Manifest-Version: 1.0\r\nMain-Class: يختبر_يُجمع\r\n\r\n')
        حزمة_جافا.write(str(مقياس_بيانات/'يختبر_يُجمع.class'), 'يختبر_يُجمع.class')
    with socket.socket() as مؤقت:
        مؤقت.bind(('127.0.0.1', 0)); رقم_المنفذ = مؤقت.getsockname()[1]
    with socket.socket() as مؤقت:
        مؤقت.bind(('127.0.0.1', 0)); خادم_بث_منفذ = مؤقت.getsockname()[1]
    with socket.socket(socket.AF_INET, socket.SOCK_DGRAM) as مؤقت:
        مؤقت.bind(('127.0.0.1', 0)); خادم_مخطط_بيانات_منفذ = مؤقت.getsockname()[1]
    with جسر_3de4fe3a(رقم_المنفذ, ['tcp:{}:9300'.format(خادم_بث_منفذ), 'udp:{}:9301'.format(خادم_مخطط_بيانات_منفذ)], يسجل=True) as جسر:
        عملية = subprocess.Popen(أمر() + ['-display', 'none', '-monitor', 'none', '-serial', 'stdio'] + جسر.الوسيط_الممرر(),
                                stdin=subprocess.PIPE, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, bufsize=0)
        محدد = selectors.DefaultSelector(); محدد.register(عملية.stdout, selectors.EVENT_READ)
        def يستلم_رسالة(علامة=b'jkoros-native> ', مهلة_التنفيذ=60):
            بيانات = bytearray(); إنهاء_مكالمة_إزاحة = time.monotonic() + مهلة_التنفيذ
            while علامة not in بيانات:
                if time.monotonic() > إنهاء_مكالمة_إزاحة or عملية.poll() is not None:
                    raise AssertionError('UART timeout/exit: ' + بيانات.decode('utf-8', 'replace'))
                for قيمة_المفتاح_المضغوط, _ in محدد.select(.1):
                    قيمة_الجزء = قيمة_المفتاح_المضغوط.fileobj.read(4096)
                    if قيمة_الجزء: بيانات.extend(قيمة_الجزء); نسخة_مكتوبة.extend(قيمة_الجزء)
                if b'PANIC:' in بيانات or b'FAIL ' in بيانات: raise AssertionError(بيانات)
            return بيانات.decode('utf-8', 'replace').replace('\r\n', '\n')
        def الصدفة(سطر):
            عملية.stdin.write(سطر.encode() + b'\n'); عملية.stdin.flush(); return يستلم_رسالة()
        try:
            يستلم_رسالة(); assert 'FTP listening' in الصدفة('ftpd start')
            نقل_الملفات_صديق = ftplib.FTP(); نقل_الملفات_صديق.encoding = 'utf-8'; نقل_الملفات_صديق.connect('127.0.0.1', رقم_المنفذ, timeout=20); نقل_الملفات_صديق.login()
            حمولة_بيانات = bytes(range(256)) * 32
            نقل_الملفات_صديق.storbinary('STOR binary.dat', io.BytesIO(حمولة_بيانات))
            نتيجة = bytearray(); نقل_الملفات_صديق.retrbinary('RETR binary.dat', نتيجة.extend)
            assert نتيجة == حمولة_بيانات; assert نقل_الملفات_صديق.size('binary.dat') == len(حمولة_بيانات)
            التحقق_من_صحة_إبلاغ['checks'].append('real TCP PASV binary STOR/RETR and SIZE, 8192 bytes including SLIP escapes')
            نقل_الملفات_صديق.storbinary('STOR 한글.txt', io.BytesIO('안녕하세요 😀\n'.encode()))
            assert '안녕하세요 😀' in الصدفة('cat 한글.txt')
            assert '한글.txt' in نقل_الملفات_صديق.nlst()
            assert dict(نقل_الملفات_صديق.mlsd())['한글.txt']['size'] == str(len('안녕하세요 😀\n'.encode()))
            التحقق_من_صحة_إبلاغ['checks'].append('UTF-8 filename and content visible in guest shell')
            try: نقل_الملفات_صديق.storbinary('STOR binary.dat', io.BytesIO(b'x' * 16385))
            except ftplib.error_perm as مدخل_مساعد: assert str(مدخل_مساعد).startswith('552'), str(مدخل_مساعد)
            else: raise AssertionError('oversized upload accepted')
            نتيجة = bytearray(); نقل_الملفات_صديق.retrbinary('RETR binary.dat', نتيجة.extend); assert نتيجة == حمولة_بيانات
            التحقق_من_صحة_إبلاغ['checks'].append('oversized replacement rejected; previous file preserved')
            with نقل_الملفات_صديق.transfercmd('STOR pending.txt') as تحميل_الملفات:
                # A control command must not change the active upload's destination.
                assert نقل_الملفات_صديق.size('binary.dat') == len(حمولة_بيانات)
                تحميل_الملفات.sendall(b'UPLOAD TARGET PRESERVED')
            assert نقل_الملفات_صديق.voidresp().startswith('226')
            نتيجة = bytearray(); نقل_الملفات_صديق.retrbinary('RETR pending.txt', نتيجة.extend)
            assert نتيجة == b'UPLOAD TARGET PRESERVED'
            نتيجة = bytearray(); نقل_الملفات_صديق.retrbinary('RETR binary.dat', نتيجة.extend)
            assert نتيجة == حمولة_بيانات
            نقل_الملفات_صديق.delete('pending.txt')
            التحقق_من_صحة_إبلاغ['checks'].append('interleaved SIZE cannot change the active STOR destination')
            نقل_الملفات_صديق.storbinary('STOR برنامج_التحية.jar', io.BytesIO(أرشيف.getvalue()))
            نص = الصدفة('java -jar برنامج_التحية.jar 누리')
            assert 'JAR ينفذ_أمر: 누리' in نص and 'ذاتي نواة_قيمة ملف' in نص and 'exit 0' in نص, نص
            نص = الصدفة('./برنامج_التحية.jar 세상')
            assert 'JAR ينفذ_أمر: 세상' in نص and 'exit 0' in نص, نص
            التحقق_من_صحة_إبلاغ['checks'].append('DEFLATE JAR upload, Main-Class, Korean API/file I/O, arguments, java -jar and direct shell execution')
            البيانات_الأصلية = '#include <واجهة_الملفات_الثنائية.h>\nstruct بيانات { int رقم; double 비율; };\nint مَجْمُوع(int n) { return n ? n + مَجْمُوع(n-1) : 0; }\nint main(void) { struct بيانات قيمة = {مَجْمُوع(10), 1.25}; if (قيمة.رقم != 55 || قيمة.비율 * 2 != 2.5) return 3; const char برنامج_التحية[] = "CC NATIVE PASS\\n"; int التوثيق = فتح_ملف("cc.txt", مقروء_مكتوب | إنشاء_عند_الغياب | يقتطع_المحتويات, 0600); if (التوثيق < 0) return 1; كتابة_ملف_بيانات(التوثيق, برنامج_التحية, sizeof(برنامج_التحية)-1); يغلق_ملف(التوثيق); كتابة_ملف_بيانات(1, برنامج_التحية, sizeof(برنامج_التحية)-1); return 0; }\n'
            نقل_الملفات_صديق.storbinary('STOR نص_هانغل.c', io.BytesIO(البيانات_الأصلية.encode()))
            نص = الصدفة('cc نص_هانغل.c -o نص_هانغل.elf'); assert 'Compiled native ARM64 ELF:' in نص and 'exit 0' in نص, نص
            نص = الصدفة('run نص_هانغل.elf'); assert 'CC NATIVE PASS' in نص and 'exit 0' in نص, نص
            assert 'CC NATIVE PASS' in الصدفة('cat cc.txt')
            الملف_التنفيذي = bytearray(); نقل_الملفات_صديق.retrbinary('RETR نص_هانغل.elf', الملف_التنفيذي.extend)
            assert الملف_التنفيذي[:4] == b'\x7fELF' and الملف_التنفيذي[18:20] == b'\xb7\x00'
            نقل_الملفات_صديق.storbinary('STOR مثيل_قيمة.elf', io.BytesIO(الملف_التنفيذي)); نص = الصدفة('run مثيل_قيمة.elf'); assert 'CC NATIVE PASS' in نص and 'exit 0' in نص, نص
            نقل_الملفات_صديق.storbinary('STOR ينفذ_أمر', io.BytesIO(الملف_التنفيذي)); نص=الصدفة('./ينفذ_أمر');assert 'CC NATIVE PASS' in نص and 'exit 0' in نص,نص
            نقل_الملفات_صديق.storbinary('STOR اسم.txt', io.BytesIO(الملف_التنفيذي)); نص=الصدفة('./اسم.txt');assert 'CC NATIVE PASS' in نص and 'exit 0' in نص,نص
            الصدفة('rm ينفذ_أمر اسم.txt')
            التحقق_من_صحة_إبلاغ['checks'].append('guest TinyCC compiles UTF-8 C with recursion/struct/double and Korean POSIX; ELF64 download, re-upload and EL0 execution')
            الصدفة('rm binary.dat نص_هانغل.txt نص_هانغل.c نص_هانغل.elf مثيل_قيمة.elf cc.txt jar.txt')
            ملف_لينكس,الناتج_المتوقع=مثال_لينكس(مقياس_بيانات/'linux-reference')
            نقل_الملفات_صديق.storbinary('STOR 리눅스인사',io.BytesIO(ملف_لينكس.read_bytes()))
            نص=الصدفة('./리눅스인사');assert 'exit -8' in نص,نص
            نص=الصدفة('run --linux 리눅스인사 한글인수');assert الناتج_المتوقع+'exit 0' in نص,نص
            assert 'LINUX ELF FILE IO' in الصدفة('cat linux.txt')
            نقل_الملفات_صديق.delete('리눅스인사');نقل_الملفات_صديق.delete('linux.txt')
            نقل_الملفات_صديق.storbinary('STOR قيمة_الخطأ_المنطقي.elf',io.BytesIO(b'plain text'))
            assert '실행할 رقم 없습니다:' in الصدفة('./قيمة_الخطأ_المنطقي.elf');نقل_الملفات_صديق.delete('قيمة_الخطأ_المنطقي.elf')
            التحقق_من_صحة_إبلاغ['checks'].append('ELF header detection independent of suffix, extensionless and .txt native binaries; same extensionless Linux ARM64 ELF uploaded and run through explicit Linux ABI')
            with أداة_اختبار_الصدى() as ارتداد_خادم_إدخال:
                صافي_مصدر = مقياس_بيانات/'바깥통신.java'
                صافي_مصدر.write_text('''import java.net.*; import java.io.*;
public class 바깥통신 { public static void main(String[] args) throws Exception {
 Socket اتصال = العربية.ذاتي.صديق_نقل.اتصال("10.0.2.2", Integer.parseInt(args[0]));
 اتصال.getOutputStream().write("TCP 한글\\n".getBytes("UTF-8"));
 byte[] مصدر = "TCP 한글\\n".getBytes("UTF-8");
 for (int i=0;i<مصدر.length;i++) if (اتصال.getInputStream().read() != (مصدر[i]&255)) throw new RuntimeException("TCP mismatch");
 اتصال.close();
 DatagramSocket المشارك = العربية.ذاتي.الاتصالات.فتح(0); العربية.ذاتي.الاتصالات.مهلة_الانتظار(المشارك, 500);
 العربية.ذاتي.الاتصالات.يرسل(المشارك, "10.0.2.2", Integer.parseInt(args[1]), "UDP 한글");
 if (!العربية.ذاتي.الاتصالات.يستلم(المشارك).equals("UDP 한글")) throw new RuntimeException("UDP mismatch");
 المشارك.close(); System.out.println(InetAddress.getByName("10.0.2.2").getHostAddress()); System.out.println("EXTERNAL TCP UDP PASS");
} }''', encoding='utf-8')
                subprocess.check_call(['javac','--release','8','-encoding','UTF-8','-cp',str(يعرض_جذر/'build/java-library/classes'),'-d',str(مقياس_بيانات),str(صافي_مصدر)])
                نقل_الملفات_صديق.storbinary('STOR 바깥통신.class', io.BytesIO((مقياس_بيانات/'바깥통신.class').read_bytes()))
                نص = الصدفة('java 바깥통신 {} {}'.format(ارتداد_خادم_إدخال.TCP_منفذ, ارتداد_خادم_إدخال.بروتوكول_مخطط_بيانات_المستخدم_منفذ))
                assert 'EXTERNAL TCP UDP PASS' in نص and '10.0.2.2' in نص and 'exit 0' in نص, نص
                assert ارتداد_خادم_إدخال.تم_الاستلام == {'tcp':'TCP 한글\n'.encode(), 'udp':'UDP 한글'.encode()}, ارتداد_خادم_إدخال.تم_الاستلام
                assert not ارتداد_خادم_إدخال.قائمة_الأخطاء, ارتداد_خادم_إدخال.قائمة_الأخطاء
            التحقق_من_صحة_إبلاغ['checks'].append('guest Java/Korean Socket and DatagramSocket send real IPv4 TCP/UDP to independent host peers')
            نقل_الملفات_صديق.delete('바깥통신.class')
            خادم_مصدر=مقياس_بيانات/'خادم_يختبر.java'
            خادم_مصدر.write_text('''import java.net.*; public class خادم_يختبر {
 public static void main(String[] args) throws Exception {
  ServerSocket خادم_قيمة = new ServerSocket(9300); DatagramSocket المشارك = new DatagramSocket(9301);
  System.out.println("SERVER READY"); Socket ضيف_قيمة = خادم_قيمة.accept();
  ضيف_قيمة.getOutputStream().write(ضيف_قيمة.getInputStream().read()+1); ضيف_قيمة.close(); خادم_قيمة.close();
  byte[] محتوى_قيمة = new byte[8]; DatagramPacket رزمةمستقلة = new DatagramPacket(محتوى_قيمة, محتوى_قيمة.length); المشارك.receive(رزمةمستقلة);
  المشارك.send(رزمةمستقلة); المشارك.close(); System.out.println("INBOUND TCP UDP PASS");
 }
}''',encoding='utf-8')
            subprocess.check_call(['javac','--release','8','-encoding','UTF-8','-d',str(مقياس_بيانات),str(خادم_مصدر)])
            نقل_الملفات_صديق.storbinary('STOR خادم_يختبر.class',io.BytesIO((مقياس_بيانات/'خادم_يختبر.class').read_bytes()))
            عملية.stdin.write('java خادم_يختبر\n'.encode());عملية.stdin.flush();يستلم_رسالة(b'SERVER READY\r\n')
            with socket.create_connection(('127.0.0.1',خادم_بث_منفذ),timeout=5) as نظير_قيمة:
                نظير_قيمة.sendall(b'A');assert نظير_قيمة.recv(1)==b'B'
            with socket.socket(socket.AF_INET,socket.SOCK_DGRAM) as نظير_قيمة:
                نظير_قيمة.settimeout(5);نظير_قيمة.sendto(b'UDP-IN',('127.0.0.1',خادم_مخطط_بيانات_منفذ));assert نظير_قيمة.recvfrom(512)[0]==b'UDP-IN'
            نص=يستلم_رسالة();assert 'INBOUND TCP UDP PASS' in نص and 'exit 0' in نص,نص
            التحقق_من_صحة_إبلاغ['checks'].append('host initiates TCP/UDP to guest ServerSocket/DatagramSocket through explicit port forwards')
            نقل_الملفات_صديق.delete('خادم_يختبر.class')
            تعليمة_تسلسل = 'public class لون_الرسم { public static void main(String[] وسائط) throws Exception { int مَجْمُوع = 0; int رقم = 1; while (رقم <= 10) { مَجْمُوع = مَجْمُوع + رقم; رقم = رقم + 1; } العربية.ذاتي.مخرجات.كتابة_رقم(مَجْمُوع); العربية.ذاتي.ملف.كتابة("aot.txt", "한글 AOT ملف 😀"); العربية.ذاتي.مخرجات.كتابة_خط(العربية.ذاتي.ملف.قراءة("aot.txt")); } }'
            نقل_الملفات_صديق.storbinary('STOR لون_الرسم.java', io.BytesIO(تعليمة_تسلسل.encode()))
            نص = الصدفة('javac لون_الرسم.java'); assert 'exit 0' in نص and 'Compiled:' in نص, نص
            نص = الصدفة('jaot لون_الرسم.class -o لون_الرسم.elf'); assert 'AOT compiled native ARM64 ELF:' in نص and 'exit 0' in نص, نص
            نص = الصدفة('run لون_الرسم.elf'); assert '\n55\n' in نص and '한글 AOT ملف 😀' in نص and 'exit 0' in نص, نص
            أصلي = bytearray(); نقل_الملفات_صديق.retrbinary('RETR لون_الرسم.elf', أصلي.extend)
            نص = الصدفة('jaot برنامج_التحية.jar -o لون_الرسم.elf'); assert 'exit 1' in نص and 'unsupported' in نص, نص
            بيانات_محفوظة = bytearray(); نقل_الملفات_صديق.retrbinary('RETR لون_الرسم.elf', بيانات_محفوظة.extend); assert أصلي == بيانات_محفوظة
            تعليمات_البايت = bytearray(); نقل_الملفات_صديق.retrbinary('RETR لون_الرسم.class', تعليمات_البايت.extend)
            معبأ = io.BytesIO()
            with zipfile.ZipFile(معبأ, 'w', zipfile.ZIP_DEFLATED) as حزمة_جافا:
                حزمة_جافا.writestr('META-INF/MANIFEST.MF', 'Manifest-Version: 1.0\r\nMain-Class: لون_الرسم\r\n\r\n')
                حزمة_جافا.writestr('لون_الرسم.class', تعليمات_البايت)
            نقل_الملفات_صديق.storbinary('STOR لون_الرسم.jar', io.BytesIO(معبأ.getvalue()))
            نص = الصدفة('jaot لون_الرسم.jar -o لون_الرسم.elf'); assert 'AOT compiled native ARM64 ELF:' in نص and 'exit 0' in نص, نص
            نص = الصدفة('run لون_الرسم.elf'); assert '\n55\n' in نص and '한글 AOT ملف 😀' in نص and 'exit 0' in نص, نص
            التحقق_من_صحة_إبلاغ['checks'].append('guest javac -> guest jaot -> native ARM64 ELF executes arithmetic and Korean file/print intrinsics')
            التحقق_من_صحة_إبلاغ['checks'].append('guest JAR -> native AOT ELF; unsupported bytecode rejected without overwriting previous ELF; MUTF-8 emoji')
            ثابت_مصدر=مقياس_بيانات/'ثابت_يختبر.java'
            ثابت_مصدر.write_text('''public class ثابت_يختبر {
 static int يعرض_جذر = 3;
 static int مَجْمُوع(int n) { return n == 0 ? 0 : n + مَجْمُوع(n-1); }
 public static void main(String[] وسائط) {
  int[] قيمة = new int[] {يعرض_جذر, مَجْمُوع(10)};
  System.out.println(قيمة[0] + قيمة[1]); System.out.println(وسائط[0]);
 }
}''',encoding='utf-8')
            subprocess.check_call(['javac','--release','8','-encoding','UTF-8','-d',str(مقياس_بيانات),str(ثابت_مصدر)])
            نقل_الملفات_صديق.storbinary('STOR ثابت_يختبر.class',io.BytesIO((مقياس_بيانات/'ثابت_يختبر.class').read_bytes()))
            نص=الصدفة('jaot ثابت_يختبر.class -o ثابت_يختبر.elf');assert 'exit 0' in نص,نص
            نص=الصدفة('run ثابت_يختبر.elf 한글인수');assert '\n58\n한글인수\nexit 0' in نص,نص
            نقل_الملفات_صديق.delete('ثابت_يختبر.class');نقل_الملفات_صديق.delete('ثابت_يختبر.elf')
            التحقق_من_صحة_إبلاغ['checks'].append('native AOT static initialization, recursion, arrays and Unicode arguments')
            تالف=bytearray(أرشيف.getvalue());تالف[14]^=1
            نقل_الملفات_صديق.storbinary('STOR برنامج_التحية.jar',io.BytesIO(تالف))
            نص=الصدفة('java -jar برنامج_التحية.jar');assert 'Main-Class\nexit 1' in نص,نص
            التحقق_من_صحة_إبلاغ['checks'].append('tampered ZIP metadata rejected by guest JAR loader')
            نقل_الملفات_صديق.quit(); assert 'FTP stopped' in الصدفة('ftpd stop')
            assert not جسر.خطأ, جسر.خطأ
            التحقق_من_صحة_إبلاغ.update(passed=True, frames_to_guest=جسر.إطارات_صادرة_إلى_الضيف, frames_from_guest=جسر.إطارات_واردة_من_الضيف)
            print('PASS native ARM64 TCP/FTP upload, download, Unicode, failed overwrite preservation')
        finally:
            for قيمة_المفتاح_المضغوط,_ in محدد.select(0):
                قيمة_الجزء=قيمة_المفتاح_المضغوط.fileobj.read(65536)
                if قيمة_الجزء: نسخة_مكتوبة.extend(قيمة_الجزء)
            جسر.إيقاف_مؤقت_حدث.set()
            عملية.terminate()
            try: عملية.wait(timeout=5)
            except subprocess.TimeoutExpired: عملية.kill(); عملية.wait()
            محدد.close(); عملية.stdin.close(); عملية.stdout.close()
            التحقق_من_صحة_إبلاغ['bridge_error'] = جسر.خطأ
            التحقق_من_صحة_إبلاغ['frames_to_guest'] = جسر.إطارات_صادرة_إلى_الضيف; التحقق_من_صحة_إبلاغ['frames_from_guest'] = جسر.إطارات_واردة_من_الضيف
            (مقياس_بيانات/'packets.json').write_text(json.dumps(جسر.سجل_التتبّع,indent=2)+'\n')
            (مقياس_بيانات / 'serial.log').write_bytes(نسخة_مكتوبة)
            (مقياس_بيانات / 'report.json').write_text(json.dumps(التحقق_من_صحة_إبلاغ, ensure_ascii=False, indent=2) + '\n')


if __name__ == '__main__': تشغيل()
