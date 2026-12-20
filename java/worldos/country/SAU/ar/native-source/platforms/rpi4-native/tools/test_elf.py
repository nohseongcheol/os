#!/usr/bin/env python3
"""기존 مسار 호환 نقطة_الإدخال. الفعلي_بيانات التنفيذ_البرمجي: ../أدوات/اختبار_ELF.py"""
import importlib as أخذ_القيمة
import sys as نظام_تشغيل_قيمة
from pathlib import Path as مسار
نظام_تشغيل_قيمة.path.insert(0, str(مسار(__file__).resolve().parents[1] / 'أدوات'))
if __name__ == '__main__':
    import runpy as تطبيق_مشغّل
    تطبيق_مشغّل.run_module('اختبار_ELF', run_name='__main__', alter_sys=True)
else:
    التنفيذ_البرمجي = أخذ_القيمة.import_module('اختبار_ELF')
    قيمة_التعيين = {'out': 'مقياس_بيانات', 'expected': 'الناتج_المتوقع', 'phoff': 'تطبيق_عنوان_إزاحة', 'offset': 'إزاحة_قيمة', 'invalid': 'غير_صالح_بيانات', 'path': 'مسار', 'executable': 'صورة_تنفيذية', 'rejected': 'نتيجة_الرفض', 'linux_example': 'مثال_لينكس', 'original': 'الأصل', 'result': 'نتيجة', 'format_': 'ينسق_b87fd068', 'main': 'تشغيل', 'content': 'محتوى_قيمة', 'source': 'البيانات_الأصلية', 'name': 'اسم', 'reference': 'مقارنة_الأساس', 'ROOT': 'يعرض_جذر', 'value': 'قيمة', 'report': 'التحقق_من_صحة_إبلاغ'}
    for العنصر_السابق, حديث_عنصر in قيمة_التعيين.items():
        if hasattr(التنفيذ_البرمجي, حديث_عنصر): globals()[العنصر_السابق] = getattr(التنفيذ_البرمجي, حديث_عنصر)
