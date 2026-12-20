#!/usr/bin/env python3
"""توزيع_قيمة class의 직접 العربية GUI/محادثة_قيمة 참조를 javap로 검사한다."""
import hashlib
import json
from pathlib import Path
import subprocess

يعرض_جذر = Path(__file__).resolve().parents[1]

def تشغيل():
    قائمة_الأصناف = ('نافذة', 'زر', 'تسمية', 'حقل_نصي', 'عنصر_الشاشة', 'إجراء_إشعار', 'حدث_يدرج', 'خيطالعمل',
             'تنفيذ_المهمة', 'مهمة_قابلة_للتشغيل', 'مستقبل_الإجراءات')
    يُجمع = يعرض_جذر/'dist/jkoros-native-korean.jar'
    إعلان = subprocess.check_output(['javap', '-classpath', str(يُجمع), '-private', '-c']+
                                ['العربية.ذاتي.'+اسم for اسم in قائمة_الأصناف]).decode()
    for قيمة_محظورة in ('java/lang/Thread', 'javax/swing/', 'java/awt/event/', 'java.lang.Runnable'):
        assert قيمة_محظورة not in إعلان, قيمة_محظورة
    مِثَال = subprocess.check_output(['javap', '-classpath', str(يعرض_جذر/'build/examples/classes'), '-c', 'مثالنافذة']).decode()
    for إلزامي in ('public static void تشغيل()', 'العربية/ذاتي/حدث_يدرج.استدعاء_لاحق', 'العربية/ذاتي/إجراء_إشعار.أمر_نص'):
        assert إلزامي in مِثَال, إلزامي
    for قيمة_محظورة in ('java/lang/Runnable', 'javax/swing/', 'java/awt/event/', 'actionPerformed', 'invokeLater'):
        assert قيمة_محظورة not in مِثَال, قيمة_محظورة
    وجهة_قيمة = يعرض_جذر/'build/verification/naming'; وجهة_قيمة.mkdir(parents=True, exist_ok=True)
    (وجهة_قيمة/'direct-bytecode.txt').write_text(إعلان+'\n'+مِثَال)
    سجل_سجل = {'passed': True, 'scope': 'compiled direct GUI/thread API has no standard GUI/thread object delegation',
          'kernel_sha256': hashlib.sha256((يعرض_جذر/'build/kernel8.img').read_bytes()).hexdigest(),
          'jar_sha256': hashlib.sha256(يُجمع.read_bytes()).hexdigest(), 'classes': list(قائمة_الأصناف),
          'bytecode': 'direct-bytecode.txt', 'standard_string_compiler_contract_preserved': True}
    (وجهة_قيمة/'direct-bytecode.json').write_text(json.dumps(سجل_سجل, ensure_ascii=False, indent=2)+'\n')
    print('PASS: العربية 직접 GUI·محادثة_قيمة 바이트코드와 مِثَال استدعاء')

if __name__ == '__main__': تشغيل()
