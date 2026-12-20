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

static int result(int مقدار) {
    if (مقدار < 0) { 오류번호 = -مقدار; return -1; }
    return مقدار;
}
static int ارسال_مسیر_به_هسته(const char *مسیر) {
    if (!مسیر) return result(-14);
    size_t طول_مقدار = 0;
    while (طول_مقدار < 64 && مسیر[طول_مقدار]) طول_مقدار++;
    if (result(jfs_path_start((int32_t)طول_مقدار)) < 0) return -1;
    for (size_t زیرنگاشت_مقدار = 0; زیرنگاشت_مقدار < طول_مقدار; زیرنگاشت_مقدار++)
        if (result(jfs_path_byte(زیرنگاشت_مقدار, (unsigned char)مسیر[زیرنگاشت_مقدار])) < 0) return -1;
    return 0;
}
int ایجاد_فایل(const char *مسیر, int ایجاد_تنظیمات, ...) {
    // 현재 파일에는 مجوزها 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (ارسال_مسیر_به_هسته(مسیر) < 0) return -1;
    return result(jfs_open(ایجاد_تنظیمات));
}
입출력결과형 파일자료읽기(int fd, void *داده_ها, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!داده_ها && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *داده_ها_مرتب_کردن = داده_ها;
    size_t done = 0;
    while (done < count) {
        int مقدار = jfs_read(fd);
        if (مقدار < 0) return done ? (입출력결과형)done : result(مقدار);
        if (مقدار == 256) break;
        داده_ها_مرتب_کردن[done++] = مقدار;
    }
    return done;
}
입출력결과형 نوشتن_فایل_داده_ها(int fd, const void *داده_ها, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!داده_ها && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *داده_ها_مرتب_کردن = داده_ها;
    size_t done = 0;
    while (done < count) {
        int مقدار = jfs_write(fd, داده_ها_مرتب_کردن[done]);
        if (مقدار < 0) return done ? (입출력결과형)done : result(مقدار);
        done++;
    }
    return done;
}
int بستن_فایل(int fd) { return result(jfs_close(fd)); }
فایل_جابجایی_لایه_ای_تایپ_کردن جستجو_کردن_فایل(int fd, فایل_جابجایی_لایه_ای_تایپ_کردن جابجایی_لایه_ای_مقدار, int origin) {
    if (جابجایی_لایه_ای_مقدار < -16384 || جابجایی_لایه_ای_مقدار > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)جابجایی_لایه_ای_مقدار, origin));
}
int حذف_فایل_ورودی_نام(const char *مسیر) { return ارسال_مسیر_به_هسته(مسیر) < 0 ? -1 : result(jfs_unlink()); }
int مجموعه_فایل_طول(int fd, فایل_جابجایی_لایه_ای_تایپ_کردن اندازه) {
    if (اندازه < 0 || اندازه > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)اندازه));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 غلط 응답하지 않는다.
}
int فایل_اندازه_کردن(int fd) { return result(jfs_size(fd)); }

/* پرونده 함수도 독립된 فارسی عملکرد_مقدار 심볼로 제공한다. */
int pk_open(const char *مسیر,int روش_حالت,...) { return ایجاد_فایل(مسیر,روش_حالت); }
입출력결과형 pk_read(int پرونده,void *داده_ها,size_t 개수) { return 파일자료읽기(پرونده,داده_ها,개수); }
입출력결과형 pk_write(int پرونده,const void *داده_ها,size_t 개수) { return نوشتن_فایل_داده_ها(پرونده,داده_ها,개수); }
int pk_close(int پرونده) { return بستن_فایل(پرونده); }
فایل_جابجایی_لایه_ای_تایپ_کردن pk_lseek(int پرونده,فایل_جابجایی_لایه_ای_تایپ_کردن مسافت,int نمایش_دادن_جذر) { return جستجو_کردن_فایل(پرونده,مسافت,نمایش_دادن_جذر); }
int pk_unlink(const char *مسیر) { return حذف_فایل_ورودی_نام(مسیر); }
int pk_ftruncate(int پرونده,فایل_جابجایی_لایه_ای_تایپ_کردن اندازه) { return مجموعه_فایل_طول(پرونده,اندازه); }
int pk_fsync(int پرونده) { return 파일저장확정(پرونده); }
int pk_size(int پرونده) { return فایل_اندازه_کردن(پرونده); }
