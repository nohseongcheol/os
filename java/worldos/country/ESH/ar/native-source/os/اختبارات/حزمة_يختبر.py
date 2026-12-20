#!/usr/bin/env python3
from pathlib import Path
import subprocess
import tempfile

موضع = Path(__file__).resolve().parents[1]
with tempfile.TemporaryDirectory(prefix='jkoros-packet-test-') as قيمة_مؤقتة:
    دليل_قيمة = Path(قيمة_مؤقتة)
    حَدّ = دليل_قيمة / '시험장치.java'
    حَدّ.write_text('''
class جهاز_قيمة { static int طابع_زمني_قيمة; static int ملي_ثانية() { return طابع_زمني_قيمة++; } static void إفساح_المعالج_وجيزا() {} }
class نص_الوحدة_الطرفية { static void كتابة(String قيمة) {} static void كتابة_رقم(int قيمة) {} }
class شبكة_برنامج_تشغيل_الجهاز {
    static int عنوان_أساس_الدخل_والخرج = 1, كمية_الإرسال, عدد_عمليات_الاستقبال;
    static int[] جهاز_عنوان = {0x52,0x54,0,0x12,0x34,0x56}, أصدقائي_قيمة;
    static int يستلم(int[] بيانات) { return 0; }
    static int يرسل(int[] بيانات, int الطُّول) { أصدقائي_قيمة = بيانات.clone(); return الطُّول; }
}''', encoding='utf-8')
    subprocess.run(['javac', '-encoding', 'UTF-8', '-d', str(دليل_قيمة), str(حَدّ),
                    str(موضع / 'مصدر/شبكة_رمز.java'), str(موضع / 'اختبارات/حزمة_يختبر.java')], check=True)
    subprocess.run(['java', '-cp', str(دليل_قيمة), 'حزمة_يختبر'], check=True, timeout=10)
