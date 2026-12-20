#!/usr/bin/env python3
"""기존 مسار 호환 نقطة_الإدخال. الفعلي_بيانات التنفيذ_البرمجي: ../أدوات/يختبر_جهاز_Java_ظاهري.py"""
import importlib as أخذ_القيمة
import sys as نظام_تشغيل_قيمة
from pathlib import Path as مسار
نظام_تشغيل_قيمة.path.insert(0, str(مسار(__file__).resolve().parents[1] / 'أدوات'))
if __name__ == '__main__':
    import runpy as تطبيق_مشغّل
    تطبيق_مشغّل.run_module('يختبر_جهاز_Java_ظاهري', run_name='__main__', alter_sys=True)
else:
    التنفيذ_البرمجي = أخذ_القيمة.import_module('يختبر_جهاز_Java_ظاهري')
    قيمة_التعيين = {'message': 'إشعار_نص', 's': 'سلسلة_بيانات', 'actual': 'الفعلي_مقياس', 'match': 'متساو', 'payload': 'حمولة_بيانات', 'cases': 'حالة_اختبار', 'fixture': 'يختبر_بيانات', 'main': 'تشغيل', 'ROOT': 'يعرض_جذر', 'text': 'نص', 'valid': 'صالح', 'includes': 'التضمينات', 'include': 'تضمين', 'expected': 'الناتج_المتوقع', 'sources': 'قائمة_المصادر', 'tmp': 'مسار_مؤقت', 'done': 'مكتمل_مبلغ', 'classes': 'فئة_مسار', 'output': 'الناتج', 'result': 'نتيجة', 'cmd': 'وسائط_الأمر', 'name': 'اسم', 'jar': 'حزمة_جافا', 'report': 'التحقق_من_صحة_إبلاغ', 'tests': 'قائمة_الاخبارات'}
    for العنصر_السابق, حديث_عنصر in قيمة_التعيين.items():
        if hasattr(التنفيذ_البرمجي, حديث_عنصر): globals()[العنصر_السابق] = getattr(التنفيذ_البرمجي, حديث_عنصر)
