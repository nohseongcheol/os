"""고정한 공식 MicroPython 소스로 ذاتي SVC용 EL0 실행기를 빌드한다."""
import hashlib
import os
from pathlib import Path
import subprocess
import tarfile

قيمة_الإصدار = '1.24.1'
التحقق_من_صحة_تجزئة = 'a291173de1d680786a66dd2381805b6d134defaecea670a560dc7e7d8de540ad'


def إنشاء_بايثون(جذر_مسار, الرمز_البريدي_محول_برمجي, برنامج_ربط_أداة):
    اسم = 'micropython-' + قيمة_الإصدار
    أرشيف = جذر_مسار / 'vendor' / (اسم + '.tar.gz')
    if not أرشيف.is_file() or hashlib.sha256(أرشيف.read_bytes()).hexdigest() != التحقق_من_صحة_تجزئة:
        raise SystemExit('MicroPython مصدر_شجرة 없음/تجزئة_ملف 불일치: ' + str(أرشيف))
    البيانات_الأصلية = جذر_مسار / 'build' / اسم
    if not (البيانات_الأصلية / '.jkoros-source-sha256').is_file():
        with tarfile.open(str(أرشيف)) as أرشيف_TAR:
            for عضو in أرشيف_TAR.getmembers():
                مسار = Path(عضو.name)
                if مسار.is_absolute() or '..' in مسار.parts or مسار.parts[0] != اسم:
                    raise SystemExit('안전하지 않은 مصدر_شجرة مسار')
                if عضو.isfile() or عضو.isdir():
                    أرشيف_TAR.extract(عضو, str(جذر_مسار / 'build'))
        (البيانات_الأصلية / '.jkoros-source-sha256').write_text(التحقق_من_صحة_تجزئة + '\n')
    مسار_ترويسات_Newlib = os.environ.get('NEWLIB_INCLUDE', '/usr/include/newlib')
    if not (Path(مسار_ترويسات_Newlib) / 'stdio.h').is_file():
        raise SystemExit('libnewlib-dev 헤더 또는 NEWLIB_INCLUDE القيمة_المطلوبة')
    subprocess.check_call(['make', '-j2', 'CC=' + الرمز_البريدي_محول_برمجي, 'LD=' + برنامج_ربط_أداة, 'NEWLIB_INCLUDE=' + مسار_ترويسات_Newlib], cwd=str(جذر_مسار / 'جسر_بايثون'))
