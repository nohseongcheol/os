#!/usr/bin/env python3
"""مستودع_جذر 전체의 ذاتي 원문을 목록화한다. خارجي_قيمة/إنشاء 코드는 قيمة_العد 전에 제외한다."""
import ast
import hashlib
import json
import os
from pathlib import Path

يعرض_جذر = Path(__file__).resolve().parents[1]
مستودع_جذر = يعرض_جذر.parents[1]

def تشغيل():
    استبعاد_قيمة = {'build', 'dist', 'vendor', '.git', '.vbox', '__pycache__', '.venv'}
    سجل_سجل = []
    for دليل_قيمة, قائمة_الفروع, مدخلات_الملفات in os.walk(str(مستودع_جذر)):
        قائمة_الفروع[:] = sorted(اسم for اسم in قائمة_الفروع if اسم not in استبعاد_قيمة)
        for اسم in sorted(مدخلات_الملفات):
            مسار = Path(دليل_قيمة)/اسم
            if مسار.suffix not in ('.java', '.c', '.h', '.cpp', '.py'): continue
            بيانات = مسار.read_bytes()
            إدخال_قيمة_962f286b = {'path': str(مسار.relative_to(مستودع_جذر)), 'sha256': hashlib.sha256(بيانات).hexdigest(),
                  'ascii_filename': all(ord(حرف_قيمة)<128 for حرف_قيمة in مسار.stem)}
            if مسار.suffix == '.py':
                التصريحات_المتبقية = []
                try:
                    for عقدة_قيمة in ast.walk(ast.parse(بيانات.decode('utf-8-sig'))):
                        وحدة_معجمية = ''
                        if isinstance(عقدة_قيمة, (ast.FunctionDef, ast.ClassDef)): وحدة_معجمية = عقدة_قيمة.name
                        elif isinstance(عقدة_قيمة, ast.arg): وحدة_معجمية = عقدة_قيمة.arg
                        elif isinstance(عقدة_قيمة, ast.Name) and isinstance(عقدة_قيمة.ctx, ast.Store): وحدة_معجمية = عقدة_قيمة.id
                        if وحدة_معجمية and all(ord(حرف_قيمة)<128 for حرف_قيمة in وحدة_معجمية) and وحدة_معجمية != '_' and not وحدة_معجمية.startswith('__'):
                            التصريحات_المتبقية.append({'name': وحدة_معجمية, 'line': عقدة_قيمة.lineno})
                    إدخال_قيمة_962f286b['ascii_python_declarations'] = التصريحات_المتبقية
                except (SyntaxError, UnicodeError) as خطأ:
                    إدخال_قيمة_962f286b['parse_error'] = str(خطأ)
            سجل_سجل.append(إدخال_قيمة_962f286b)
    نتيجة = {'scope': 'first-party Java/C/C++/Python, entire jkoros repository',
          'excluded_directory_names': sorted(استبعاد_قيمة), 'files': سجل_سجل,
          'file_count': len(سجل_سجل), 'ascii_filename_count': sum(إدخال_قيمة_962f286b['ascii_filename'] for إدخال_قيمة_962f286b in سجل_سجل),
          'python_files_with_ascii_declarations': sum(bool(إدخال_قيمة_962f286b.get('ascii_python_declarations')) for إدخال_قيمة_962f286b in سجل_سجل),
          'all_repository_identifiers_korean': False,
          'note': '표준 اتصال 계약과 호환 진입점도 목록에 포함한다. ASCII가 곧 결함이라는 뜻은 아니다. C 의미 분석은 naming/report.json을 본다.'}
    وجهة_قيمة = يعرض_جذر/'build/verification/naming'; وجهة_قيمة.mkdir(parents=True, exist_ok=True)
    (وجهة_قيمة/'source-review.json').write_text(json.dumps(نتيجة, ensure_ascii=False, indent=2)+'\n')
    print('مصدر', نتيجة['file_count'], '개; ASCII اسم_الملف_نص', نتيجة['ascii_filename_count'],
          '개; 영어 선언이 남은 Python ملف', نتيجة['python_files_with_ascii_declarations'], '개')

if __name__ == '__main__': تشغيل()
