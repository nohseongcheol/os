from pathlib import Path
import tempfile
import sys
sys.path.insert(0, str(Path(__file__).resolve().parents[1] / 'tools'))
from ip_config import write_header


def فتح_شبكة_48d29d6d(جذر_مسار, الرمز_البريدي_محول_برمجي, أرشيف_أداة, تكوين_خدمة_النقل_الذكي_في_الخلفية, ينفذ_أمر):
    البيانات_الأصلية = جذر_مسار / 'vendor/lwip/src'
    رقم_المنفذ = جذر_مسار / 'شبكة_رمز'
    الناتج = جذر_مسار / 'build/network'
    الناتج.mkdir(exist_ok=True)
    write_header(جذر_مسار, الناتج / 'ip_config.h')
    ملف_قائمة = sorted((البيانات_الأصلية / 'core').glob('*.c')) + sorted((البيانات_الأصلية / 'core/ipv4').glob('*.c'))
    ملف_قائمة += [البيانات_الأصلية / 'netif/ethernet.c']
    ملف_قائمة += sorted(رقم_المنفذ.glob('*.c'))
    وجهة_الملفات = []
    for مسار in ملف_قائمة:
        الملف_الوجهة = الناتج / (مسار.stem + '.o')
        ينفذ_أمر([الرمز_البريدي_محول_برمجي] + تكوين_خدمة_النقل_الذكي_في_الخلفية + ['-include', الناتج / 'ip_config.h', '-std=c11', '-I', رقم_المنفذ, '-I', البيانات_الأصلية / 'include',
             '-I', جذر_مسار.parents[1] / 'posix-kor/arm64-native/تصريحات', '-c', مسار, '-o', الملف_الوجهة])
        وجهة_الملفات.append(الملف_الوجهة)
    مكتبة = الناتج / 'libnetwork.a'
    # ar rcs retains members removed or renamed in the source tree. Build a
    # fresh archive so old English/Korean object names cannot coexist.
    with tempfile.TemporaryDirectory(prefix='archive-', dir=str(الناتج)) as مسار_مؤقت:
        المكتبة_الجديدة=Path(مسار_مؤقت)/'libnetwork.a'
        ينفذ_أمر([أرشيف_أداة, 'rcs', المكتبة_الجديدة] + وجهة_الملفات)
        المكتبة_الجديدة.replace(مكتبة)
    return مكتبة
