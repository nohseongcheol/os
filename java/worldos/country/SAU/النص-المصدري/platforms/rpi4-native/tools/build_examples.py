#!/usr/bin/env python3
"""기존 مسار 호환 نقطة_الإدخال. الفعلي_بيانات التنفيذ_البرمجي: ../أدوات/بناء_الأمثلة.py"""
import importlib as أخذ_القيمة
import sys as نظام_تشغيل_قيمة
from pathlib import Path as مسار
نظام_تشغيل_قيمة.path.insert(0, str(مسار(__file__).resolve().parents[1] / 'أدوات'))
if __name__ == '__main__':
    import runpy as تطبيق_مشغّل
    تطبيق_مشغّل.run_module('بناء_الأمثلة', run_name='__main__', alter_sys=True)
else:
    التنفيذ_البرمجي = أخذ_القيمة.import_module('بناء_الأمثلة')
    قيمة_التعيين = {'out': 'مقياس_بيانات', 'build_examples': 'إنشاء_الأمثلة', 'files': 'ملف_قائمة', 'java': 'تشغيل_جافا', 'run': 'ينفذ_أمر', 'path': 'مسار', 'p': 'بيانات_منصب', 'readme': 'ملف_الدليل', 'build_java_library': 'إنشاء_مكتبة_جافا', 'code': 'تعليمة_تسلسل', 'index': 'البحث_فهرس', 'classes': 'فئة_مسار', 'repo': 'مستودع_مسار', 'root': 'جذر_عنوان', 'content': 'محتوى_قيمة', 'source': 'البيانات_الأصلية', 'name': 'اسم', 'target': 'الهدف', 'manifest': 'يُجمع_بيان', 'language': 'لغة'}
    for العنصر_السابق, حديث_عنصر in قيمة_التعيين.items():
        if hasattr(التنفيذ_البرمجي, حديث_عنصر): globals()[العنصر_السابق] = getattr(التنفيذ_البرمجي, حديث_عنصر)
