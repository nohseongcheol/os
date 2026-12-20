#include "파일규약.h"
// 이 기호는 ARM64 AOT 변환기가 Java 메서드의 AAPCS64 래퍼로 만든다.
extern int32_t jfs_path_start(int32_t);
extern int32_t jfs_path_byte(int32_t, int32_t);
extern int32_t jfs_open(int32_t);
extern int32_t jfs_read(int32_t);
extern int32_t jfs_write(int32_t, int32_t);
extern int32_t jfs_close(int32_t);
extern int32_t jfs_seek(int32_t, int32_t, int32_t);
extern int32_t jfs_unlink(void);
extern int32_t jfs_truncate(int32_t, int32_t);
extern int32_t jfs_size(int32_t);

static int result(int ערך) {
    if (ערך < 0) { מספר_שגיאה = -ערך; return -1; }
    return ערך;
}
static int שליחתנתיבלליבה(const char *נתיב) {
    if (!נתיב) return result(-14);
    size_t length = 0;
    while (length < 64 && נתיב[length]) length++;
    if (result(jfs_path_start((int32_t)length)) < 0) return -1;
    for (size_t כתב_תחתי_ערך = 0; כתב_תחתי_ערך < length; כתב_תחתי_ערך++)
        if (result(jfs_path_byte(כתב_תחתי_ערך, (unsigned char)נתיב[כתב_תחתי_ערך])) < 0) return -1;
    return 0;
}
int פתח_קובץ(const char *נתיב, int פתח_הגדרות, ...) {
    // נוכחי_פריט 파일에는 הרשאות 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (שליחתנתיבלליבה(נתיב) < 0) return -1;
    return result(jfs_open(פתח_הגדרות));
}
입출력결과형 파일자료읽기(int fd, void *נתונים, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!נתונים && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *נתונים_עמדה = נתונים;
    size_t done = 0;
    while (done < count) {
        int ערך = jfs_read(fd);
        if (ערך < 0) return done ? (입출력결과형)done : result(ערך);
        if (ערך == 256) break;
        נתונים_עמדה[done++] = ערך;
    }
    return done;
}
입출력결과형 כתיבה_קובץ_נתונים(int fd, const void *נתונים, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!נתונים && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *נתונים_עמדה = נתונים;
    size_t done = 0;
    while (done < count) {
        int ערך = jfs_write(fd, נתונים_עמדה[done]);
        if (ערך < 0) return done ? (입출력결과형)done : result(ערך);
        done++;
    }
    return done;
}
int סגור_קובץ(int fd) { return result(jfs_close(fd)); }
קובץ_היסט_כתב חפש_קובץ(int fd, קובץ_היסט_כתב היסט_ערך, int חפש_מקור) {
    if (היסט_ערך < -16384 || היסט_ערך > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)היסט_ערך, חפש_מקור));
}
int הסר_קובץ_ערך_שם(const char *נתיב) { return שליחתנתיבלליבה(נתיב) < 0 ? -1 : result(jfs_unlink()); }
int 파일길이정하기(int fd, קובץ_היסט_כתב גודל) {
    if (גודל < 0 || גודל > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)גודל));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 שקר 응답하지 않는다.
}
int גודל_קובץ(int fd) { return result(jfs_size(fd)); }

/* קובץ 함수도 독립된 עברית פונקציה_ערך 심볼로 제공한다. */
int pk_open(const char *נתיב,int פעולת_שירות_מצב,...) { return פתח_קובץ(נתיב,פעולת_שירות_מצב); }
입출력결과형 pk_read(int קובץ,void *נתונים,size_t 개수) { return 파일자료읽기(קובץ,נתונים,개수); }
입출력결과형 pk_write(int קובץ,const void *נתונים,size_t 개수) { return כתיבה_קובץ_נתונים(קובץ,נתונים,개수); }
int pk_close(int קובץ) { return סגור_קובץ(קובץ); }
קובץ_היסט_כתב pk_lseek(int קובץ,קובץ_היסט_כתב מֶרְחָק,int לשקף_בסיס) { return חפש_קובץ(קובץ,מֶרְחָק,לשקף_בסיס); }
int pk_unlink(const char *נתיב) { return הסר_קובץ_ערך_שם(נתיב); }
int pk_ftruncate(int קובץ,קובץ_היסט_כתב גודל) { return 파일길이정하기(קובץ,גודל); }
int pk_fsync(int קובץ) { return 파일저장확정(קובץ); }
int pk_size(int קובץ) { return גודל_קובץ(קובץ); }
