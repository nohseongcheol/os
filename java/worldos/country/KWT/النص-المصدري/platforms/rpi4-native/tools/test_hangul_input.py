#!/usr/bin/env python3
"""기존 مسار 호환 نقطة_الإدخال. الفعلي_بيانات التنفيذ_البرمجي: ../أدوات/اختبار_إدخال_هانغل.py"""
import importlib as أخذ_القيمة
import sys as نظام_تشغيل_قيمة
from pathlib import Path as مسار
نظام_تشغيل_قيمة.path.insert(0, str(مسار(__file__).resolve().parents[1] / 'أدوات'))
if __name__ == '__main__':
    import runpy as تطبيق_مشغّل
    تطبيق_مشغّل.run_module('اختبار_إدخال_هانغل', run_name='__main__', alter_sys=True)
else:
    التنفيذ_البرمجي = أخذ_القيمة.import_module('اختبار_إدخال_هانغل')
    قيمة_التعيين = {'expected': 'الناتج_المتوقع', 'Keyboard': 'لوحة_المفاتيح', 'press': 'ضغط_مفتاح', 'self': 'قيمة_الكائن_ذاته', 'test_modes_repeat_and_commit': 'test_تبديل_النمط_والتكرار_والتثبيت', 'keys': 'المفاتيح_المضغوطة', 'test_paste_and_unicode': 'test_اللصق_ويونيكود', 'data': 'بيانات', 'key': 'قيمة_المفتاح_المضغوط', 'send': 'يرسل', 'test_words': 'test_الوحدات_المعجمية', 'InputTests': 'اختبار_إدخال_هانغل', 'test_backspace': 'test_حذف_المحرف_السابق', 'symbol': 'رمز_قيمة', 'char': 'بيانات_الأحرف', 'type': 'نوع_فئة'}
    for العنصر_السابق, حديث_عنصر in قيمة_التعيين.items():
        if hasattr(التنفيذ_البرمجي, حديث_عنصر): globals()[العنصر_السابق] = getattr(التنفيذ_البرمجي, حديث_عنصر)
