#!/usr/bin/env python3
"""حديث_عنصر 커널과 الفعلي_بيانات اختبارات·배포물이 일치할 때에만 통합 التحقق_من_صحة 기록을 만든다."""
import datetime
import hashlib
import json
from pathlib import Path
import subprocess
import tempfile
import zipfile

يعرض_جذر = Path(__file__).resolve().parents[1]

def تجزئة_ملف(مسار):
    عملية_الحساب = hashlib.sha256()
    with مسار.open('rb') as ملف:
        for بيانات in iter(lambda: ملف.read(1048576), b''): عملية_الحساب.update(بيانات)
    return عملية_الحساب.hexdigest()

def تشغيل():
    التحقق_من_صحة_مسار = يعرض_جذر/'build/verification'
    نواة_تجزئة = تجزئة_ملف(يعرض_جذر/'build/kernel8.img')
    قيود_السجل = {}
    for اسم in ('boot','shell','desktop','windows','swing','stream','coding','jvm','examples','ftp','elf','remmina','pip','resolution','resize'):
        مسار_نسبي = 'report.json' if اسم == 'boot' else اسم+'/report.json'
        بيانات = json.loads((التحقق_من_صحة_مسار/مسار_نسبي).read_text())
        if not بيانات.get('passed') or بيانات.get('kernel_sha256') != نواة_تجزئة:
            raise SystemExit('حديث_عنصر 커널에 대한 نَجَاح 기록이 필요합니다: '+مسار_نسبي)
        قيود_السجل[اسم] = {'passed': True, 'report': مسار_نسبي}
    شيك_اسم = json.loads((التحقق_من_صحة_مسار/'naming/report.json').read_text())
    if not شيك_اسم['passed'] or not شيك_اسم['c_semantic_checked']: raise SystemExit('C 선언을 포함한 التسمية فحوص القيمة_المطلوبة')
    for مسار, القيمة_المتوقعة in شيك_اسم['c_source_sha256'].items():
        if تجزئة_ملف(يعرض_جذر/مسار) != القيمة_المتوقعة: raise SystemExit('التسمية فحوص عودة_قيمة 바뀐 C مصدر: '+مسار)
    فحص_جافا = json.loads((التحقق_من_صحة_مسار/'jvm/report.json').read_text())
    شاشة_مباشرة = json.loads((التحقق_من_صحة_مسار/'swing/report.json').read_text())
    if not شاشة_مباشرة.get('direct_korean_gui'): raise SystemExit('العربية 직접 شَاشَة ينفذ_أمر اختبارات القيمة_المطلوبة')
    شيك_بايت_قيمة = json.loads((التحقق_من_صحة_مسار/'naming/direct-bytecode.json').read_text())
    if not شيك_بايت_قيمة['passed'] or شيك_بايت_قيمة['jar_sha256'] != تجزئة_ملف(يعرض_جذر/'dist/jkoros-native-korean.jar'):
        raise SystemExit('حديث_عنصر العربية 라이브러리의 직접 استدعاء تعليمات_البايت يتحقق القيمة_المطلوبة')
    شيك_دقة = json.loads((التحقق_من_صحة_مسار/'resolution/report.json').read_text())
    شيك_يغير_الحجم = json.loads((التحقق_من_صحة_مسار/'resize/report.json').read_text())
    التحقق_من_التحديثات = json.loads((التحقق_من_صحة_مسار/'redraw/report.json').read_text())
    if not التحقق_من_التحديثات['passed'] or التحقق_من_التحديثات['kernel_sha256'] != نواة_تجزئة:
        raise SystemExit('حديث_عنصر 커널의 قيمة_الجزء_الفرعي يحدث اختبارات القيمة_المطلوبة')
    for مسار, القيمة_المتوقعة in التحقق_من_التحديثات['source_sha256'].items():
        if تجزئة_ملف(يعرض_جذر/مسار) != القيمة_المتوقعة: raise SystemExit('قيمة_الجزء_الفرعي يحدث اختبارات عودة_قيمة 바뀐 مصدر: '+مسار)
    if not فحص_جافا.get('direct_korean_thread_and_entry'):
        raise SystemExit('العربية 직접 가닥과 تشغيل نقطة_الإدخال اختبارات القيمة_المطلوبة')
    التحقق_من_المثال = json.loads((التحقق_من_صحة_مسار/'examples/report.json').read_text())
    if sorted(شيك_يغير_الحجم['resolutions']) != [[640,480],[1920,1080]]:
        raise SystemExit('두 해상도의 قيمة_الزاوية حجم 조절 اختبارات القيمة_المطلوبة')
    if not التحقق_من_المثال.get('swing_example_korean_input_button_label_and_close') or التحقق_من_المثال['examples_executed'] != 13:
        raise SystemExit('العربية Swing 창을 포함한 مِثَال 13개 اختبارات القيمة_المطلوبة')
    if sorted(شيك_دقة['resolutions']) != [[640,480], [1280,720], [1920,1080]]:
        raise SystemExit('640×480, 1280×720, 1920×1080 الفعلي_بيانات شَاشَة اختبارات القيمة_المطلوبة')
    if فحص_جافا['korean_library_sha256'] != تجزئة_ملف(يعرض_جذر/'dist/jkoros-native-korean.jar'):
        raise SystemExit('جافا اختبارات عودة_قيمة 라이브러리가 바뀌었습니다.')
    for اسم in ('اختبار_الشبكة_بالكورية','اختبار_الاستثناءات_الكورية'):
        if not any(إدخال_قيمة_962f286b['name']==اسم and إدخال_قيمة_962f286b.get('openjdk_output_equal') for إدخال_قيمة_962f286b in فحص_جافا['tests']):
            raise SystemExit('OpenJDK 대조 اختبارات القيمة_المطلوبة: '+اسم)
    استثناء_قائمة = sorted(مسار.stem for مسار in (يعرض_جذر/'جافا_الأصلية/العربية/ذاتي').glob('*استثناء.java'))
    استثناء_سجل = (التحقق_من_صحة_مسار/'jvm/اختبار_الاستثناءات_الكورية.log').read_text().replace('\r\n','\n')
    for اسم in استثناء_قائمة:
        if '\n'+اسم+'\n' not in استثناء_سجل: raise SystemExit('استثناء إنشاء·잡기·الوصف اختبارات القيمة_المطلوبة: '+اسم)
    المواصفات = json.loads((يعرض_جذر/'dist/manifest.json').read_text())
    if المواصفات['image_sha256'] != تجزئة_ملف(يعرض_جذر/'dist/jkoros-native-rpi4.img'):
        raise SystemExit('توزيع_قيمة صورة_قيمة تجزئة_ملف 불일치')
    with zipfile.ZipFile(str(يعرض_جذر/'dist/jkoros-native-rpi4-boot.zip')) as يُجمع:
        if hashlib.sha256(يُجمع.read('kernel8.img')).hexdigest() != نواة_تجزئة:
            raise SystemExit('إقلاع_الآلة ZIP نواة_قيمة 불일치')
        إعدادات_الإقلاع = يُجمع.read('config.txt')
        for اسم, حجم in zip(('width', 'height'), المواصفات['framebuffer_resolution']):
            if 'framebuffer_'+اسم+'='+str(حجم) not in إعدادات_الإقلاع.decode().splitlines():
                raise SystemExit('إقلاع_الآلة ZIP شَاشَة إعدادات 불일치')
    with tempfile.TemporaryDirectory(prefix='release-check-', dir=str(يعرض_جذر/'build')) as قيمة_مؤقتة:
        قيمة_منسوخة = Path(قيمة_مؤقتة)/'kernel8.img'
        subprocess.check_call(['mcopy','-i',str(يعرض_جذر/'dist/jkoros-native-rpi4.img')+'@@1048576','::/kernel8.img',str(قيمة_منسوخة)])
        if تجزئة_ملف(قيمة_منسوخة) != نواة_تجزئة: raise SystemExit('SD صورة_قيمة نواة_قيمة 불일치')
        مثيل_إعدادات = Path(قيمة_مؤقتة)/'config.txt'
        subprocess.check_call(['mcopy','-i',str(يعرض_جذر/'dist/jkoros-native-rpi4.img')+'@@1048576','::/config.txt',str(مثيل_إعدادات)])
        if مثيل_إعدادات.read_bytes() != إعدادات_الإقلاع: raise SystemExit('SD 영상과 ZIP شَاشَة إعدادات 불일치')
    سجل_سجل = {'passed': True, 'verified_at_utc': datetime.datetime.now(datetime.timezone.utc).isoformat(),
            'target': 'own Java AOT kernel, Raspberry Pi 4 ARM64', 'kernel_sha256': نواة_تجزئة,
            'linux_kernel_loaded': False, 'physical_board_tested': False,
            'full_regression_and_integration_reports': قيود_السجل, 'naming_report': 'naming/report.json',
            'korean_exception_classes': استثناء_قائمة, 'openjdk_korean_api_comparison': True,
            'korean_examples_executed': التحقق_من_المثال['examples_executed'], 'image_and_zip_kernel_match': True,
            'terminal_resize_mouse_button': 'left', 'native_resize_cursor': True,
            'live_shell_and_vi_resize': True, 'swing_example_tested': True,
            'direct_korean_gui_and_thread': True, 'korean_start_entry': True,
            'partial_redraw_report': 'redraw/report.json',
            'combined_desktop_network': True, 'remmina_actual_client_tested': True,
            'framebuffer_resolutions_tested': sorted(شيك_دقة['resolutions']),
            'sd_framebuffer_resolution': المواصفات['framebuffer_resolution'],
            'pip_external_source_install_tested': True, 'cpython_pip': False,
            'c_korean_structs_and_real_functions': True, 'python_korean_os_error': True,
            'artifacts_sha256': {اسم:تجزئة_ملف(يعرض_جذر/'dist'/اسم) for اسم in (
                'jkoros-native-rpi4.img', 'jkoros-native-rpi4-boot.zip', 'jkoros-native-korean.jar',
                'jkoros-native-korean-sources.zip', 'jkoros-native-aarch64-sdk.tar.gz', 'jkoros-native-compiler-source.tar.gz')}}
    (التحقق_من_صحة_مسار/'native-runtime-summary.json').write_text(json.dumps(سجل_سجل,ensure_ascii=False,indent=2)+'\n')
    print('PASS: حديث_عنصر 커널의',len(قيود_السجل),'개 통합 اختبارات سجل_سجل, العربية استثناء',len(استثناء_قائمة),'فئة_تعريف, SD صورة_قيمة·ZIP متساو')

if __name__ == '__main__': تشغيل()
