#!/usr/bin/env python3
"""기존 مسار 호환 نقطة_الإدخال. الفعلي_بيانات التنفيذ_البرمجي: ../أدوات/بناء_مكتبة_جافا.py"""
import importlib as أخذ_القيمة
import sys as نظام_تشغيل_قيمة
from pathlib import Path as مسار
نظام_تشغيل_قيمة.path.insert(0, str(مسار(__file__).resolve().parents[1] / 'أدوات'))
if __name__ == '__main__':
    import runpy as تطبيق_مشغّل
    تطبيق_مشغّل.run_module('بناء_مكتبة_جافا', run_name='__main__', alter_sys=True)
else:
    التنفيذ_البرمجي = أخذ_القيمة.import_module('بناء_مكتبة_جافا')
    قيمة_التعيين = {'header': 'عنوان_قيمة_4a42eba5', 'sources': 'قائمة_المصادر', 'i': 'الفهرس_الترتيبي', 'info': 'معلومات_النظام', 'payload': 'حمولة_بيانات', 'src': 'العنوان_الأصلي', 'run': 'ينفذ_أمر', 'build_java_library': 'إنشاء_مكتبة_جافا', 'relative': 'مسار_نسبي', 'classes': 'فئة_مسار', 'dist': 'توزيع_مسار', 'archive': 'أرشيف', 'output': 'الناتج', 'root': 'جذر_عنوان', 'name': 'اسم', 'jar': 'حزمة_جافا', 'b': 'القيمة_الثانية', 'entries': 'قائمة_المدخلات'}
    for العنصر_السابق, حديث_عنصر in قيمة_التعيين.items():
        if hasattr(التنفيذ_البرمجي, حديث_عنصر): globals()[العنصر_السابق] = getattr(التنفيذ_البرمجي, حديث_عنصر)
