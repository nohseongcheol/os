#!/usr/bin/env python3
"""기존 مسار 호환 نقطة_الإدخال. الفعلي_بيانات التنفيذ_البرمجي: ../أدوات/تصدير_عدة_تطوير_البرامج.py"""
import importlib as أخذ_القيمة
import sys as نظام_تشغيل_قيمة
from pathlib import Path as مسار
نظام_تشغيل_قيمة.path.insert(0, str(مسار(__file__).resolve().parents[1] / 'أدوات'))
if __name__ == '__main__':
    import runpy as تطبيق_مشغّل
    تطبيق_مشغّل.run_module('تصدير_عدة_تطوير_البرامج', run_name='__main__', alter_sys=True)
else:
    التنفيذ_البرمجي = أخذ_القيمة.import_module('تصدير_عدة_تطوير_البرامج')
    قيمة_التعيين = {'out': 'مقياس_بيانات', 'obj': 'الملف_الوجهة', 'relative': 'مسار_نسبي', 'compiler_archive': 'محول_برمجي_أرشيف', 'sdk': 'أداة_التطوير', 'dist': 'توزيع_مسار', 'archive': 'أرشيف', 'main': 'تشغيل', 'posix': 'مسار_مصدر_POSIX', 'files': 'ملف_قائمة', 'source': 'البيانات_الأصلية', 'name': 'اسم', 'target': 'الهدف', 'ROOT': 'يعرض_جذر', 'destination': 'وجهة_بيانات_عنوان', 'manifest': 'يُجمع_بيان', 'work': 'مسار_العمل'}
    for العنصر_السابق, حديث_عنصر in قيمة_التعيين.items():
        if hasattr(التنفيذ_البرمجي, حديث_عنصر): globals()[العنصر_السابق] = getattr(التنفيذ_البرمجي, حديث_عنصر)
