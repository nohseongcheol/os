#!/usr/bin/env python3
"""기존 مسار 호환 نقطة_الإدخال. الفعلي_بيانات التنفيذ_البرمجي: ../أدوات/ينفذ_أمر.py"""
import importlib as أخذ_القيمة
import sys as نظام_تشغيل_قيمة
from pathlib import Path as مسار
نظام_تشغيل_قيمة.path.insert(0, str(مسار(__file__).resolve().parents[1] / 'أدوات'))
if __name__ == '__main__':
    import runpy as تطبيق_مشغّل
    تطبيق_مشغّل.run_module('ينفذ_أمر', run_name='__main__', alter_sys=True)
else:
    التنفيذ_البرمجي = أخذ_القيمة.import_module('ينفذ_أمر')
    قيمة_التعيين = {'supported': 'المزايا_المدعومة', 'parser': 'المحلل', 'qemu': 'آلة_محاكاة', 'run_desktop': 'يشغّل_سطح_مكتب', 'main': 'تشغيل', 'host': 'مضيف', 'status': 'حالة_قيمة', 'NetworkBridge': 'جسر_3de4fe3a', 'ROOT': 'يعرض_جذر', 'bridge': 'جسر', 'loader': 'أداة_تحميل', 'base': 'خلفية_قيمة', 'options': 'خيارات', 'binary': 'ثنائي', 'args': 'وسيطة_صفيف', 'command': 'أمر'}
    for العنصر_السابق, حديث_عنصر in قيمة_التعيين.items():
        if hasattr(التنفيذ_البرمجي, حديث_عنصر): globals()[العنصر_السابق] = getattr(التنفيذ_البرمجي, حديث_عنصر)
