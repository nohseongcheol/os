#include <파일규약.h>
#include "호출경계.h"

int מספר_שגיאה;
int 호출결과(int תוצאה) {
    if (תוצאה < 0) { מספר_שגיאה = -תוצאה; return -1; }
    return תוצאה;
}
int פתח_קובץ(const char *קובץ_ערך_שם, int פתח_הגדרות, ...) {
    mode_t 허가 = 0;
    if (פתח_הגדרות & O_CREAT) {
        __builtin_va_list ארגומנטים;
        __builtin_va_start(ארגומנטים, פתח_הגדרות);
        허가 = __builtin_va_arg(ארגומנטים, mode_t);
        __builtin_va_end(ארגומנטים);
    }
    return 호출결과(jkoros_syscall(30, (int)קובץ_ערך_שם, פתח_הגדרות, 허가, 0, 0));
}
int ליצור_קובץ(const char *קובץ_ערך_שם, mode_t 허가) { return פתח_קובץ(קובץ_ערך_שם, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *נתונים, size_t 바이트수) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)נתונים, 바이트수, 0, 0));
}
ssize_t כתיבה_קובץ_נתונים(int 파일서술자, const void *נתונים, size_t 바이트수) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)נתונים, 바이트수, 0, 0));
}
int סגור_קובץ(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t חפש_קובץ(int 파일서술자, off_t היסט_ערך, int לשקף_בסיס) {
    return 호출결과(jkoros_syscall(34, 파일서술자, היסט_ערך, לשקף_בסיס, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *מצב_ערך) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)מצב_ערך, 0, 0, 0)); }
int הסר_קובץ_ערך_שם(const char *קובץ_ערך_שם) { return 호출결과(jkoros_syscall(38, (int)קובץ_ערך_שם, 0, 0, 0, 0)); }
int 파일길이정하기(int 파일서술자, off_t 바이트수) { return 호출결과(jkoros_syscall(39, 파일서술자, 바이트수, 0, 0, 0)); }
int 파일저장확정(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int פקודה, ...) {
    int ערך = 0;
    if (פקודה == F_DUPFD || פקודה == F_DUPFD_CLOEXEC || פקודה == F_SETFD || פקודה == F_SETFL) {
        __builtin_va_list ארגומנטים;
        __builtin_va_start(ארגומנטים, פקודה); ערך = __builtin_va_arg(ארגומנטים, int); __builtin_va_end(ארגומנטים);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, פקודה, ערך, 0, 0));
}

int open(const char *קובץ_ערך_שם, int פתח_הגדרות, ...) {
    mode_t 허가 = 0;
    if (פתח_הגדרות & O_CREAT) {
        __builtin_va_list ארגומנטים;
        __builtin_va_start(ארגומנטים, פתח_הגדרות);
        허가 = __builtin_va_arg(ארגומנטים, mode_t);
        __builtin_va_end(ארגומנטים);
    }
    return פתח_קובץ(קובץ_ערך_שם, פתח_הגדרות, 허가);
}
int creat(const char *קובץ_ערך_שם, mode_t 허가) {
    return ליצור_קובץ(קובץ_ערך_שם, 허가);
}
ssize_t read(int 파일서술자, void *נתונים, size_t 바이트수) {
    return 파일자료읽기(파일서술자, נתונים, 바이트수);
}
ssize_t write(int 파일서술자, const void *נתונים, size_t 바이트수) {
    return כתיבה_קובץ_נתונים(파일서술자, נתונים, 바이트수);
}
int close(int 파일서술자) {
    return סגור_קובץ(파일서술자);
}
off_t lseek(int 파일서술자, off_t היסט_ערך, int לשקף_בסיס) {
    return חפש_קובץ(파일서술자, היסט_ערך, לשקף_בסיס);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *קובץ_ערך_שם) {
    return הסר_קובץ_ערך_שם(קובץ_ערך_שם);
}
int ftruncate(int 파일서술자, off_t 바이트수) {
    return 파일길이정하기(파일서술자, 바이트수);
}
int fsync(int 파일서술자) {
    return 파일저장확정(파일서술자);
}
int fstat(int 파일서술자, struct stat *מצב_ערך) {
    return 파일상태읽기(파일서술자, מצב_ערך);
}
int fcntl(int 파일서술자, int פקודה, ...) {
    int ערך = 0;
    if (פקודה == F_DUPFD || פקודה == F_DUPFD_CLOEXEC || פקודה == F_SETFD || פקודה == F_SETFL) {
        __builtin_va_list ארגומנטים;
        __builtin_va_start(ארגומנטים, פקודה); ערך = __builtin_va_arg(ארגומנטים, int); __builtin_va_end(ארגומנטים);
    }
    return 파일서술자제어(파일서술자, פקודה, ערך);
}
