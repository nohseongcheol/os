"""ذاتي JVM용 العربية class/JAR와 EL0에 넣을 قراءة 전용 class 자료를 만든다."""
from pathlib import Path
import json
import zipfile


def إنشاء_مكتبة_جافا(جذر_مسار, ينفذ_أمر):
    (جذر_مسار / 'build/user').mkdir(parents=True, exist_ok=True)
    الناتج = جذر_مسار / 'build/java-library'
    فئة_مسار = الناتج / 'classes'
    فئة_مسار.mkdir(parents=True, exist_ok=True)
    قائمة_المصادر = sorted((جذر_مسار / 'جافا_الأصلية').rglob('*.java'))
    ينفذ_أمر(['javac', '--release', '8', '-encoding', 'UTF-8', '-d', فئة_مسار] + قائمة_المصادر)
    قائمة_المدخلات = []
    for العنوان_الأصلي in قائمة_المصادر:
        مسار_نسبي = العنوان_الأصلي.relative_to(جذر_مسار / 'جافا_الأصلية').with_suffix('.class')
        حمولة_بيانات = (فئة_مسار / مسار_نسبي).read_bytes()
        اسم = str(مسار_نسبي).replace('/', '.')
        if len(حمولة_بيانات) > 16384 or len(اسم.encode('utf-8')) > 511:
            raise ValueError('JVM class/name limit: ' + اسم)
        قائمة_المدخلات.append((مسار_نسبي, اسم, حمولة_بيانات))
    عنوان_قيمة_4a42eba5 = ['/* Generated class resources; accessed only within the EL0 JVM. */',
              'typedef struct { const char *اسم; const unsigned char *بيانات; unsigned حجم; } 자바자원;']
    for الفهرس_الترتيبي, (_, اسم, حمولة_بيانات) in enumerate(قائمة_المدخلات):
        عنوان_قيمة_4a42eba5.append('static const unsigned char 자바클래스자료_%d[] = {%s};' % (الفهرس_الترتيبي, ','.join(str(القيمة_الثانية) for القيمة_الثانية in حمولة_بيانات)))
    عنوان_قيمة_4a42eba5.append('static const 자바자원 قائمة_أصناف_جافا[] = {')
    for الفهرس_الترتيبي, (_, اسم, حمولة_بيانات) in enumerate(قائمة_المدخلات):
        عنوان_قيمة_4a42eba5.append('{%s, 자바클래스자료_%d, %d},' % (json.dumps(اسم, ensure_ascii=False), الفهرس_الترتيبي, len(حمولة_بيانات)))
    عنوان_قيمة_4a42eba5.append('};')
    (جذر_مسار / 'build/user/java-resources.h').write_text('\n'.join(عنوان_قيمة_4a42eba5) + '\n', encoding='utf-8')
    توزيع_مسار = جذر_مسار / 'dist'; توزيع_مسار.mkdir(exist_ok=True)
    with zipfile.ZipFile(str(توزيع_مسار / 'jkoros-native-korean.jar'), 'w', compression=zipfile.ZIP_DEFLATED) as حزمة_جافا:
        for مسار_نسبي, _, حمولة_بيانات in قائمة_المدخلات:
            معلومات_النظام = zipfile.ZipInfo(str(مسار_نسبي), date_time=(1980, 1, 1, 0, 0, 0)); معلومات_النظام.compress_type = zipfile.ZIP_DEFLATED
            حزمة_جافا.writestr(معلومات_النظام, حمولة_بيانات)
    with zipfile.ZipFile(str(توزيع_مسار / 'jkoros-native-korean-sources.zip'), 'w', compression=zipfile.ZIP_DEFLATED) as أرشيف:
        for العنوان_الأصلي in قائمة_المصادر:
            معلومات_النظام = zipfile.ZipInfo(str(العنوان_الأصلي.relative_to(جذر_مسار / 'جافا_الأصلية')), date_time=(1980, 1, 1, 0, 0, 0)); معلومات_النظام.compress_type = zipfile.ZIP_DEFLATED
            أرشيف.writestr(معلومات_النظام, العنوان_الأصلي.read_bytes())
