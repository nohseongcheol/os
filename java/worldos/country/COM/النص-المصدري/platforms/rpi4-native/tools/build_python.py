#!/usr/bin/env python3
"""기존 مسار 호환 نقطة_الإدخال. الفعلي_بيانات التنفيذ_البرمجي: ../أدوات/بناء_بايثون.py"""
import importlib as أخذ_القيمة
import sys as نظام_تشغيل_قيمة
from pathlib import Path as مسار
نظام_تشغيل_قيمة.path.insert(0, str(مسار(__file__).resolve().parents[1] / 'أدوات'))
if __name__ == '__main__':
    import runpy as تطبيق_مشغّل
    تطبيق_مشغّل.run_module('بناء_بايثون', run_name='__main__', alter_sys=True)
else:
    التنفيذ_البرمجي = أخذ_القيمة.import_module('بناء_بايثون')
    قيمة_التعيين = {'ld': 'برنامج_ربط_أداة', 'archive': 'أرشيف', 'SHA256': 'التحقق_من_صحة_تجزئة', 'build_python': 'إنشاء_بايثون', 'root': 'جذر_عنوان', 'source': 'البيانات_الأصلية', 'name': 'اسم', 'path': 'مسار', 'VERSION': 'قيمة_الإصدار', 'cc': 'الرمز_البريدي_محول_برمجي', 'tar': 'أرشيف_TAR', 'newlib': 'مسار_ترويسات_Newlib', 'member': 'عضو'}
    for العنصر_السابق, حديث_عنصر in قيمة_التعيين.items():
        if hasattr(التنفيذ_البرمجي, حديث_عنصر): globals()[العنصر_السابق] = getattr(التنفيذ_البرمجي, حديث_عنصر)
