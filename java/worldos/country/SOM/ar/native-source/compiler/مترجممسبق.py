#!/usr/bin/env python3
"""العنصر_السابق Python 경로를 Java 미리 번역기에 연결한다. تحويل_مصدر 구현은 أدواتجافا/에 있다."""
from pathlib import Path
import subprocess
import sys
import tempfile
from محول_برمجي import خطأ_الترجمة

يعرض_جذر = Path(__file__).resolve().parent

class جهاز_رمز_محول_برمجي:
    def __init__(قيمة_الكائن_ذاته, أصناف_الدخل, هدف_التنفيذ='kernel', كومة_ذاكرة_مؤقتة_عدد_الكلمات=262144):
        قيمة_الكائن_ذاته.مسار_قائمة = [بيانات.مسار for بيانات in أصناف_الدخل]
        قيمة_الكائن_ذاته.هدف_التنفيذ = هدف_التنفيذ
        قيمة_الكائن_ذاته.كومة_ذاكرة_مؤقتة_عدد_الكلمات = كومة_ذاكرة_مؤقتة_عدد_الكلمات

    def إنشاء(قيمة_الكائن_ذاته, نقطة_الإدخال, المدخلات_المصدرة, تمثيل_المحارف_الشامل=False):
        with tempfile.TemporaryDirectory(prefix='java-aot-') as تنفيذ_المهمة:
            مقياس_مسار = Path(تنفيذ_المهمة)/'generated.c'
            أمر = ['sh', str(يعرض_جذر/'الترجمة_المسبقة.sh'), '--entry', نقطة_الإدخال,
                    '--profile', قيمة_الكائن_ذاته.هدف_التنفيذ, '--heap-words', str(قيمة_الكائن_ذاته.كومة_ذاكرة_مؤقتة_عدد_الكلمات), '-o', str(مقياس_مسار)]
            if تمثيل_المحارف_الشامل: أمر.append('--ucn')
            for تعيين_قيمة in المدخلات_المصدرة: أمر.extend(['--export', تعيين_قيمة])
            أمر.extend(str(مسار) for مسار in قيمة_الكائن_ذاته.مسار_قائمة)
            نتيجة = subprocess.run(أمر, stdout=subprocess.PIPE, stderr=subprocess.PIPE)
            if نتيجة.returncode: raise خطأ_الترجمة(نتيجة.stderr.decode('utf-8', 'replace'))
            return مقياس_مسار.read_text()

def تشغيل():
    raise SystemExit(subprocess.call(['sh', str(يعرض_جذر/'الترجمة_المسبقة.sh')] + sys.argv[1:]))

if __name__ == '__main__': تشغيل()
