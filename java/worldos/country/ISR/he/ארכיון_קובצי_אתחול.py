"""Deterministic newc initramfs writer; no mount, mknod, or root needed."""
import os
from pathlib import Path
import stat

def כתיבת_ארכיון_אתחול(רשומות_לארכיון, נתיב_פלט):
    מספר_איינוד = 1
    with Path(נתיב_פלט).open('wb') as זרם_פלט:
        for שם_רשומה, סוג_והרשאות_הקובץ, בתי_התוכן, מספר_התקן_ראשי, מספר_התקן_משני in list(רשומות_לארכיון) + [('TRAILER!!!', 0, b'', 0, 0)]:
            בתי_השם = שם_רשומה.encode('utf-8') + b'\0'
            שדות_כותרת = [מספר_איינוד, סוג_והרשאות_הקובץ, 0, 0, 1, 0, len(בתי_התוכן), 0, 0, מספר_התקן_ראשי, מספר_התקן_משני, len(בתי_השם), 0]
            זרם_פלט.write(b'070701' + b''.join(('%08x' % ערך_השדה).encode() for ערך_השדה in שדות_כותרת))
            זרם_פלט.write(בתי_השם)
            זרם_פלט.write(b'\0' * (-(110 + len(בתי_השם)) % 4))
            זרם_פלט.write(בתי_התוכן)
            זרם_פלט.write(b'\0' * (-len(בתי_התוכן) % 4))
            מספר_איינוד += 1

def מניית_רשומות_תיקייה(תיקיית_שורש):
    תיקיית_שורש = Path(תיקיית_שורש)
    for נתיב_הרשומה in sorted(תיקיית_שורש.rglob('*')):
        מצב_הקובץ = נתיב_הרשומה.lstat()
        סוג_והרשאות_הקובץ = מצב_הקובץ.st_mode
        if נתיב_הרשומה.is_symlink():
            בתי_התוכן = os.readlink(str(נתיב_הרשומה)).encode()
        elif stat.S_ISREG(סוג_והרשאות_הקובץ):
            בתי_התוכן = נתיב_הרשומה.read_bytes()
        elif stat.S_ISDIR(סוג_והרשאות_הקובץ):
            בתי_התוכן = b''
        else:
            raise ValueError('Unsupported host filesystem node: ' + str(נתיב_הרשומה))
        yield str(נתיב_הרשומה.relative_to(תיקיית_שורש)), סוג_והרשאות_הקובץ, בתי_התוכן, 0, 0
