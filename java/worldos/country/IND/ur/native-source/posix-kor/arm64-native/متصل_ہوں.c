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

static int result(int قدر) {
    if (قدر < 0) { 오류번호 = -قدر; return -1; }
    return قدر;
}
static int کرنل_کو_راستہ_بھیجیں(const char *راستہ_2) {
    if (!راستہ_2) return result(-14);
    size_t لمبا_ئی_قدر = 0;
    while (لمبا_ئی_قدر < 64 && راستہ_2[لمبا_ئی_قدر]) لمبا_ئی_قدر++;
    if (result(jfs_path_start((int32_t)لمبا_ئی_قدر)) < 0) return -1;
    for (size_t زیر_تحریر_قدر = 0; زیر_تحریر_قدر < لمبا_ئی_قدر; زیر_تحریر_قدر++)
        if (result(jfs_path_byte(زیر_تحریر_قدر, (unsigned char)راستہ_2[زیر_تحریر_قدر])) < 0) return -1;
    return 0;
}
int بنائیں_فائل(const char *راستہ_2, int بنائیں_سیٹنگز, ...) {
    // 현재 파일에는 اجازتیں 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (کرنل_کو_راستہ_بھیجیں(راستہ_2) < 0) return -1;
    return result(jfs_open(بنائیں_سیٹنگز));
}
입출력결과형 파일자료읽기(int fd, void *کوائف, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!کوائف && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *کوائف_پوزیشن_ٹھیک_کریں = کوائف;
    size_t done = 0;
    while (done < count) {
        int قدر = jfs_read(fd);
        if (قدر < 0) return done ? (입출력결과형)done : result(قدر);
        if (قدر == 256) break;
        کوائف_پوزیشن_ٹھیک_کریں[done++] = قدر;
    }
    return done;
}
입출력결과형 لکھیں_فائل_کوائف(int fd, const void *کوائف, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!کوائف && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *کوائف_پوزیشن_ٹھیک_کریں = کوائف;
    size_t done = 0;
    while (done < count) {
        int قدر = jfs_write(fd, کوائف_پوزیشن_ٹھیک_کریں[done]);
        if (قدر < 0) return done ? (입출력결과형)done : result(قدر);
        done++;
    }
    return done;
}
int بند_فائل(int fd) { return result(jfs_close(fd)); }
فائل_آفسٹ_ٹائپ_کریں تلاش_کرنا_فائل(int fd, فائل_آفسٹ_ٹائپ_کریں آفسٹ_قدر, int origin) {
    if (آفسٹ_قدر < -16384 || آفسٹ_قدر > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)آفسٹ_قدر, origin));
}
int ہٹائیں_فائل_اندراج_نام(const char *راستہ_2) { return کرنل_کو_راستہ_بھیجیں(راستہ_2) < 0 ? -1 : result(jfs_unlink()); }
int سیٹ_فائل_لمبا_ئی(int fd, فائل_آفسٹ_ٹائپ_کریں حجم) {
    if (حجم < 0 || حجم > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)حجم));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 جھوٹ 응답하지 않는다.
}
int فائل_سائز_دیں(int fd) { return result(jfs_size(fd)); }

/* فائل_کا_نام 함수도 독립된 اردو فعل_قدر 심볼로 제공한다. */
int pk_open(const char *راستہ_2,int طریقہ_موڈ,...) { return بنائیں_فائل(راستہ_2,طریقہ_موڈ); }
입출력결과형 pk_read(int فائل_کا_نام,void *کوائف,size_t 개수) { return 파일자료읽기(فائل_کا_نام,کوائف,개수); }
입출력결과형 pk_write(int فائل_کا_نام,const void *کوائف,size_t 개수) { return لکھیں_فائل_کوائف(فائل_کا_نام,کوائف,개수); }
int pk_close(int فائل_کا_نام) { return بند_فائل(فائل_کا_نام); }
فائل_آفسٹ_ٹائپ_کریں pk_lseek(int فائل_کا_نام,فائل_آفسٹ_ٹائپ_کریں دُوری,int عکس_ڈالنا_روٹ) { return تلاش_کرنا_فائل(فائل_کا_نام,دُوری,عکس_ڈالنا_روٹ); }
int pk_unlink(const char *راستہ_2) { return ہٹائیں_فائل_اندراج_نام(راستہ_2); }
int pk_ftruncate(int فائل_کا_نام,فائل_آفسٹ_ٹائپ_کریں حجم) { return سیٹ_فائل_لمبا_ئی(فائل_کا_نام,حجم); }
int pk_fsync(int فائل_کا_نام) { return 파일저장확정(فائل_کا_نام); }
int pk_size(int فائل_کا_نام) { return فائل_سائز_دیں(فائل_کا_نام); }
