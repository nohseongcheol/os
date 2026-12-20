#!/usr/bin/env python3
"""التسمية يقص·استثناء·경로를 검사한다. --시언어는 libclang إعلان 분석도 수행한다."""
import argparse
import ast
import hashlib
import json
from pathlib import Path
import re
import subprocess

يعرض_جذر = Path(__file__).resolve().parents[1]
مستودع_جذر = يعرض_جذر.parents[1]

def تشغيل():
    المحلل_48ee4b1b = argparse.ArgumentParser(description=__doc__)
    المحلل_48ee4b1b.add_argument('--الرمز_البريدي_لغة', action='store_true')
    وسائط = المحلل_48ee4b1b.parse_args()
    قائمة_الإخفاقات = []
    قيمة_العقد = {'_', '__init__', '__enter__', '__exit__', 'setUp', 'handle'}
    عدد_الملفات = 0
    معلمة_جدول = {}
    دالة_متغيرة_الوسائط = set()
    عقد_شجرة_التحليل = {}
    المترجمات_المشتركة = [مستودع_جذر/'compiler/محول_برمجي.py', مستودع_جذر/'compiler/مترجممسبق.py']
    for مسار in list((يعرض_جذر/'أدوات').glob('*.py')) + list((يعرض_جذر/'مِثَال').rglob('*.py')) + المترجمات_المشتركة:
        if مسار.name.endswith(('이름반영.py', '이름분석.py')): continue
        عدد_الملفات += 1
        عقدة_شجرة_التحليل = ast.parse(مسار.read_text()); عقد_شجرة_التحليل[مسار] = عقدة_شجرة_التحليل
        for إدخال_قيمة_962f286b in ast.walk(عقدة_شجرة_التحليل):
            if isinstance(إدخال_قيمة_962f286b, ast.FunctionDef):
                معلمة_جدول.setdefault(إدخال_قيمة_962f286b.name, set()).update(معلمة_وسيطة.arg for معلمة_وسيطة in إدخال_قيمة_962f286b.args.args + إدخال_قيمة_962f286b.args.kwonlyargs)
                if إدخال_قيمة_962f286b.args.kwarg: دالة_متغيرة_الوسائط.add(إدخال_قيمة_962f286b.name)
            if isinstance(إدخال_قيمة_962f286b, ast.ClassDef):
                for دالة_قيمة in إدخال_قيمة_962f286b.body:
                    if isinstance(دالة_قيمة, ast.FunctionDef) and دالة_قيمة.name == '__init__':
                        معلمة_جدول.setdefault(إدخال_قيمة_962f286b.name, set()).update(معلمة_وسيطة.arg for معلمة_وسيطة in دالة_قيمة.args.args + دالة_قيمة.args.kwonlyargs)
            اسم = ''
            if isinstance(إدخال_قيمة_962f286b, (ast.FunctionDef, ast.ClassDef)): اسم = إدخال_قيمة_962f286b.name
            elif isinstance(إدخال_قيمة_962f286b, ast.Name) and isinstance(إدخال_قيمة_962f286b.ctx, ast.Store): اسم = إدخال_قيمة_962f286b.id
            elif isinstance(إدخال_قيمة_962f286b, ast.arg): اسم = إدخال_قيمة_962f286b.arg
            if اسم and اسم not in قيمة_العقد and all(ord(حرف_قيمة)<128 for حرف_قيمة in اسم):
                قائمة_الإخفاقات.append('{}:{}: {}'.format(مسار.relative_to(مستودع_جذر), إدخال_قيمة_962f286b.lineno, اسم))
    for مسار, عقدة_شجرة_التحليل in عقد_شجرة_التحليل.items():
        for استدعاء in ast.walk(عقدة_شجرة_التحليل):
            if not isinstance(استدعاء, ast.Call): continue
            اسم = استدعاء.func.id if isinstance(استدعاء.func, ast.Name) else استدعاء.func.attr if isinstance(استدعاء.func, ast.Attribute) else ''
            if اسم not in معلمة_جدول or اسم in دالة_متغيرة_الوسائط or not any(ord(حرف_قيمة)>127 for حرف_قيمة in اسم): continue
            for معلمة_وسيطة in استدعاء.keywords:
                if معلمة_وسيطة.arg and معلمة_وسيطة.arg not in معلمة_جدول[اسم]:
                    قائمة_الإخفاقات.append('{}:{}: {}의 매개변수 {}'.format(مسار.relative_to(مستودع_جذر), استدعاء.lineno, اسم, معلمة_وسيطة.arg))
    for سطر in (يعرض_جذر/'التسمية/جدول_مقابلة_أسماء_الملفات.tsv').read_text().splitlines()[1:]:
        العنصر_السابق, حديث_عنصر, عملية_قيمة_إدخال = سطر.split('\t')
        if not (يعرض_جذر/حديث_عنصر).is_file(): قائمة_الإخفاقات.append('نقل_قيمة ملف 없음: '+حديث_عنصر)
        if عملية_قيمة_إدخال == '호환진입점유지' and not (يعرض_جذر/العنصر_السابق).is_file(): قائمة_الإخفاقات.append('호환 نقطة_الإدخال 없음: '+العنصر_السابق)
    مِثَال = (يعرض_جذر.parents[1]/'example/java/مثالشبكة.java').read_text()
    for استدعاءات_محظورة in ('java.net.', '.getOutputStream(', '.getInputStream(', '.write(', '.read(', '.close('):
        if استدعاءات_محظورة in مِثَال: قائمة_الإخفاقات.append('네트워크 예제에 남은 표준 직접 استدعاء: '+استدعاءات_محظورة)
    # 사용자가 읽는 Java 예제는 الكلمات_المحجوزة/리터럴을 제외한 식별자도 بناء_الكل 한국어다.
    الكلمات_المحجوزة = set('abstract assert boolean break byte case catch char class const continue default do double else enum extends final finally float for goto if implements import instanceof int interface long native new package private protected public return short static strictfp super switch synchronized this throw throws transient try void volatile while true false null'.split())
    for مسار in sorted((يعرض_جذر.parents[1]/'example/java').glob('*.java')):
        مصدر = re.sub(r'"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|//[^\n]*|/\*[\s\S]*?\*/', ' ', مسار.read_text())
        for اسم in re.findall(r'\b[^\W\d]\w*\b', مصدر, re.UNICODE):
            if اسم not in الكلمات_المحجوزة and all(ord(حرف_قيمة)<128 for حرف_قيمة in اسم):
                قائمة_الإخفاقات.append('{}: 예제의 영어 معرف_قيمة {}'.format(مسار.name, اسم))
    for اسم in ('نافذة', 'زر', 'تسمية', 'حقل_نصي', 'عنصر_الشاشة', 'حدث_يدرج', 'خيطالعمل', 'مهمة_قابلة_للتشغيل', 'مستقبل_الإجراءات', 'إجراء_إشعار', 'تنفيذ_المهمة'):
        مصدر = (يعرض_جذر/'جافا_الأصلية/العربية/ذاتي'/(اسم+'.java')).read_text()
        مصدر = re.sub(r'//[^\n]*|/\*[\s\S]*?\*/', '', مصدر)
        if re.search(r'\b(?:Runnable|Thread|JButton|SwingUtilities|ActionListener|ActionEvent)\b|javax\.swing|java\.awt', مصدر):
            قائمة_الإخفاقات.append(اسم+': العربية 직접 구현에 표준 عنصر_قيمة_2ed200e9 래퍼가 남았습니다.')
    مثال_بلغة_C = (يعرض_جذر.parents[1]/'example/c/مثالشبكة.c').read_text()
    for اسم in ('AF_INET', 'SOCK_DGRAM', 'IPPROTO_UDP', 'pk_sockaddr', 'sin_family', 'sin_port', 'sin_addr', 's_addr'):
        if اسم in مثال_بلغة_C: قائمة_الإخفاقات.append('C الاتصالات 예제에 남은 표준 اسم: '+اسم)
    مثال_بايثون = (يعرض_جذر.parents[1]/'example/python/مثالشبكة.py').read_text()
    if 'OSError' in مثال_بايثون or '.args' in مثال_بايثون: قائمة_الإخفاقات.append('Python الاتصالات 예제에 남은 표준 استثناء 직접 يستخدم_قيمة')
    رأس_قيمة = (يعرض_جذر.parents[1]/'posix-kor/arm64-native/تصريحات/واجهة_الشبكة_الثنائية.h').read_text()
    for اسم in ('سحابة_عائلة', 'مأخذ_مخطط_البيانات', 'مخطط_بيانات_بروتوكول', 'مأخذ_التوصيل_عنوان', 'سحابة_مأخذ_التوصيل_عنوان', 'فتح_المشارك', 'يرسل_مخطط_بيانات_بيانات'):
        if re.search(r'^#define\s+'+اسم+r'\b', رأس_قيمة, re.M): قائمة_الإخفاقات.append('C 직접 التنفيذ_البرمجي 대신 ماكرو_قيمة يستخدم_قيمة: '+اسم)
    عدد_ملفات_جافا = 0
    for جذر_قيمة in ('مصدر', 'فضاء_المستخدم/جافا', 'جافا_الأصلية'):
        for مسار in (يعرض_جذر/جذر_قيمة).rglob('*.java'):
            عدد_ملفات_جافا += 1
            مصدر = re.sub(r'"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|//[^\n]*|/\*[\s\S]*?\*/', ' ', مسار.read_text())
            for تمت_المطابقة in re.finditer(r'\b(?:int|long|boolean|byte|char|short|String)(?:\s*\[\s*\])*\s+([A-Za-z_$][A-Za-z_$0-9]*)\b', مصدر):
                قائمة_الإخفاقات.append('{}: 한국어화되지 않은 إعلان {}'.format(مسار.relative_to(يعرض_جذر), تمت_المطابقة[1]))
            if جذر_قيمة == 'جافا_الأصلية' and re.search(r'\bthrows\s+[A-Za-z]', مصدر):
                قائمة_الإخفاقات.append('{}: 공개 استثناء إعلان'.format(مسار.relative_to(يعرض_جذر)))
    عدد_ملفات_جافا_x86 = 0
    أسماء_جافا_القياسية = {'String', 'length', 'charAt'}
    for مسار in sorted((مستودع_جذر/'os/مصدر').glob('*.java')):
        عدد_ملفات_جافا_x86 += 1
        مصدر = re.sub(r'"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|//[^\n]*|/\*[\s\S]*?\*/', ' ', مسار.read_text())
        for اسم in re.findall(r'\b[^\W\d]\w*\b', مصدر, re.UNICODE):
            if اسم not in الكلمات_المحجوزة | أسماء_جافا_القياسية and all(ord(حرف_قيمة)<128 for حرف_قيمة in اسم):
                قائمة_الإخفاقات.append('{}: ذاتي 영어 معرف_قيمة {}'.format(مسار.relative_to(مستودع_جذر), اسم))
    سجل_سجل = {'passed': False, 'python_files': عدد_الملفات, 'java_files': عدد_ملفات_جافا,
          'x86_java_files': عدد_ملفات_جافا_x86, 'host_compiler_python_files': len(المترجمات_المشتركة), 'c_semantic_checked': False,
          'java_examples_korean_identifiers': True, 'direct_korean_gui_thread_without_standard_wrappers': True}
    if وسائط.الرمز_البريدي_لغة:
        subprocess.check_call(['python3', str(يعرض_جذر/'أدوات/تحليل_أسماء_C.py')])
        تحليل_قيمة = json.loads((يعرض_جذر/'build/한국어화/시언어분석.json').read_text())
        قائمة_الإخفاقات.extend(str(خطأ) for خطأ in تحليل_قيمة['خطأ'])
        تصدير_واجهة_ABI = set(json.loads((يعرض_جذر/'التسمية/الأسماء_القياسية.json').read_text()))
        for إدخال_قيمة_962f286b in تحليل_قيمة['إعلان'].values():
            اسم = إدخال_قيمة_962f286b['اسم']; مسار = Path(إدخال_قيمة_962f286b['ملف'])
            مصدر = مسار.read_bytes()
            # العربية 소스가 공개 ABI 매크로를 거쳐 영어 심볼이 된 경우는 허용한다.
            if مصدر[إدخال_قيمة_962f286b['إزاحة_قيمة']:إدخال_قيمة_962f286b['إزاحة_قيمة']+len(اسم)] == اسم.encode() and اسم not in تصدير_واجهة_ABI:
                قائمة_الإخفاقات.append('{}:{}: {}'.format(مسار.relative_to(يعرض_جذر), إدخال_قيمة_962f286b['سطر'], اسم))
        سجل_سجل['c_semantic_checked'] = True
        سجل_سجل['c_source_sha256'] = {str(Path(ملف).relative_to(يعرض_جذر)):تجزئة_ملف for ملف,تجزئة_ملف in تحليل_قيمة['원문해시'].items()}
    سجل_سجل['passed'] = not قائمة_الإخفاقات; سجل_سجل['failures'] = قائمة_الإخفاقات
    وجهة_قيمة = يعرض_جذر/'build/verification/naming'; وجهة_قيمة.mkdir(parents=True, exist_ok=True)
    (وجهة_قيمة/'report.json').write_text(json.dumps(سجل_سجل, ensure_ascii=False, indent=2)+'\n')
    if قائمة_الإخفاقات: raise SystemExit('\n'.join(قائمة_الإخفاقات))
    print('PASS: العربية إعلان·ملف مسار·호환 نقطة_الإدخال·الاتصالات مِثَال')

if __name__ == '__main__': تشغيل()
