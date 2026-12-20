#!/usr/bin/env python3
"""독립 QEMU를 디스크 없이 실행해 ELF/GRUB ISO 및 قيمة_تسلسلية/PS2 입력을 검증한다."""
import json
from pathlib import Path
import select
import socket
import subprocess
import tempfile
import time

موضع = Path(__file__).resolve().parents[1]


def انتظار_الاكتمال(فحوص, الوصف, قيمة_الحد=15):
    النهاية = time.monotonic() + قيمة_الحد
    while time.monotonic() < النهاية:
        نتيجة = فحوص()
        if نتيجة:
            return نتيجة
        time.sleep(0.05)
    raise AssertionError('قيمة_الوقت 초과: ' + الوصف)


def اختبارات(قيمة_النوع):
    with tempfile.TemporaryDirectory(prefix='jkoros-boot-test-') as قيمة_مؤقتة:
        قيمة_مؤقتة = Path(قيمة_مؤقتة)
        المسار_التسلسلي = قيمة_مؤقتة / 'serial.sock'
        يراقب_مسار = قيمة_مؤقتة / 'monitor.sock'
        أمر = ['qemu-system-i386', '-m', '64M', '-display', 'none', '-no-reboot',
                '-serial', 'unix:' + str(المسار_التسلسلي) + ',server,nowait',
                '-monitor', 'unix:' + str(يراقب_مسار) + ',server,nowait']
        أمر += ['-kernel', str(موضع / 'build/kernel.elf')] if قيمة_النوع == 'elf' else [
            '-cdrom', str(موضع / 'build/kernel.iso'), '-boot', 'd']
        # قيمة_تسلسلية 클라이언트가 연결되기 전에 출력이 유실되지 않도록 CPU를 일시 정지한다.
        أمر += ['-S']
        عملية_قيمة = subprocess.Popen(أمر, stdout=subprocess.PIPE, stderr=subprocess.PIPE)
        قيمة_تسلسلية = socket.socket(socket.AF_UNIX)
        يراقب_قيمة = socket.socket(socket.AF_UNIX)
        سجل_سجل = bytearray()
        try:
            def إعداد_مأخذ_التوصيل():
                if عملية_قيمة.poll() is not None:
                    raise AssertionError(عملية_قيمة.stderr.read().decode('utf-8', 'replace'))
                return المسار_التسلسلي.exists() and يراقب_مسار.exists()
            انتظار_الاكتمال(إعداد_مأخذ_التوصيل, 'QEMU مأخذ_التوصيل_قيمة')
            قيمة_تسلسلية.connect(str(المسار_التسلسلي))
            يراقب_قيمة.connect(str(يراقب_مسار))
            قيمة_تسلسلية.setblocking(False)
            يراقب_قيمة.sendall(b'cont\n')

            def تصريحات(سلسلة_قيمة, تشغيل=0):
                قراءة, _, _ = select.select([قيمة_تسلسلية], [], [], 0.1)
                if قراءة:
                    بيانات = قيمة_تسلسلية.recv(65536)
                    if not بيانات:
                        raise AssertionError('قيمة_تسلسلية اتصال خروج_تطبيق')
                    سجل_سجل.extend(بيانات)
                if عملية_قيمة.poll() is not None:
                    raise AssertionError('QEMU 비정상 خروج_تطبيق: ' + str(عملية_قيمة.returncode))
                return سلسلة_قيمة.encode('utf-8') in سجل_سجل[تشغيل:]

            def اختبار_الأوامر(إدخال_قيمة, المتوقع):
                تشغيل = len(سجل_سجل)
                قيمة_تسلسلية.sendall(إدخال_قيمة.encode('ascii'))
                انتظار_الاكتمال(lambda: تصريحات(المتوقع, تشغيل), المتوقع)
                انتظار_الاكتمال(lambda: تصريحات('jkoros> ', تشغيل), 'أمر الحالة_اللاحقة 프롬프트')

            انتظار_الاكتمال(lambda: تصريحات('READY'), قيمة_النوع + ' إقلاع_الآلة')
            assert b'JAVA SELFTEST PASS' in سجل_سجل
            assert 'جافا 기계어 نواة_قيمة تشغيل'.encode() in سجل_سجل
            اختبار_الأوامر('info\r\n', 'embedded subset JVM / polling kernel')
            اختبار_الأوامر('help\n', 'free N | echo TEXT')
            اختبار_الأوامر('mem\n', ' / 8 (각 4096바이트)')
            اختبار_الأوامر('echo natix\bve\n', 'native\r\n')
            for فهرس in range(8):
                اختبار_الأوامر('alloc\n', 'قسم_قيمة_366e0bfa فهرس: ' + str(فهرس))
            اختبار_الأوامر('alloc\n', 'قسم_قيمة_366e0bfa فهرس: -1')
            اختبار_الأوامر('free 3\n', '반환됨')
            اختبار_الأوامر('free 3\n', '할당되지 않은 قسم_قيمة_366e0bfa')
            اختبار_الأوامر('free 99\n', '사용법: free 0..7')
            اختبار_الأوامر('alloc\n', 'قسم_قيمة_366e0bfa فهرس: 3')
            اختبار_الأوامر('free 0\n', '반환됨')
            اختبار_الأوامر('test\n', 'JAVA SELFTEST PASS')
            اختبار_الأوامر('unknown\n', '알 رقم 없는 명령입니다')
            اختبار_الأوامر('clear\n', 'jkoros> ')

            # GUI 자판과 동일한 PS/2 장치를 통해 명령을 주입한다.
            تشغيل = len(سجل_سجل)
            for مفتاح_قيمة in ('i', 'n', 'f', 'o', 'ret'):
                يراقب_قيمة.sendall(('sendkey ' + مفتاح_قيمة + ' 30\n').encode())
                time.sleep(0.09)
            انتظار_الاكتمال(lambda: تصريحات('embedded subset JVM / polling kernel', تشغيل), 'PS/2 info إدخال_قيمة')
            اختبار_الأوامر('echo ' + 'a' * 150 + '\n', 'a' * 123)
            قيمة_تسلسلية.sendall(b'halt\n')
            انتظار_الاكتمال(lambda: تصريحات('HALTED'), 'إيقاف_التنفيذ أمر')
            assert b'PANIC' not in سجل_سجل and b'SELFTEST FAIL' not in سجل_سجل
            print('PASS: {} إقلاع_الآلة, Java ذاتي اختبارات, قيمة_تسلسلية أمر, PS/2 إدخال_قيمة, يخصص_تخزين/إرجاع_مقياس, إيقاف_التنفيذ'.format(قيمة_النوع))
            return سجل_سجل.decode('utf-8', 'replace')
        finally:
            قيمة_تسلسلية.close()
            يراقب_قيمة.close()
            عملية_قيمة.terminate()
            try:
                عملية_قيمة.wait(timeout=3)
            except subprocess.TimeoutExpired:
                عملية_قيمة.kill()
                عملية_قيمة.wait()


if __name__ == '__main__':
    نتيجة = {قيمة_النوع: اختبارات(قيمة_النوع) for قيمة_النوع in ('elf', 'iso')}
    (موضع / 'build/اختبار_الإقلاع.json').write_text(json.dumps(نتيجة, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')
