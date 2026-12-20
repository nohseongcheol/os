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

static int result(int মান) {
    if (মান < 0) { 오류번호 = -মান; return -1; }
    return মান;
}
static int path_set(const char *পথ) {
    if (!পথ) return result(-14);
    size_t দৈর্ঘ্য_মান = 0;
    while (দৈর্ঘ্য_মান < 64 && পথ[দৈর্ঘ্য_মান]) দৈর্ঘ্য_মান++;
    if (result(jfs_path_start((int32_t)দৈর্ঘ্য_মান)) < 0) return -1;
    for (size_t চাবস্ক্ৰিপ্ট_মান = 0; চাবস্ক্ৰিপ্ট_মান < দৈর্ঘ্য_মান; চাবস্ক্ৰিপ্ট_মান++)
        if (result(jfs_path_byte(চাবস্ক্ৰিপ্ট_মান, (unsigned char)পথ[চাবস্ক্ৰিপ্ট_মান])) < 0) return -1;
    return 0;
}
int খোলক_ফাইল(const char *পথ, int খোলক_ছেটিংছ, ...) {
    // 현재 파일에는 অনুমতি 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(পথ) < 0) return -1;
    return result(jfs_open(খোলক_ছেটিংছ));
}
입출력결과형 파일자료읽기(int fd, void *ডাটা, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!ডাটা && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *ডাটা_স্থান_সলনি_কৰক = ডাটা;
    size_t done = 0;
    while (done < count) {
        int মান = jfs_read(fd);
        if (মান < 0) return done ? (입출력결과형)done : result(মান);
        if (মান == 256) break;
        ডাটা_স্থান_সলনি_কৰক[done++] = মান;
    }
    return done;
}
입출력결과형 লিখক_ফাইল_ডাটা(int fd, const void *ডাটা, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!ডাটা && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *ডাটা_স্থান_সলনি_কৰক = ডাটা;
    size_t done = 0;
    while (done < count) {
        int মান = jfs_write(fd, ডাটা_স্থান_সলনি_কৰক[done]);
        if (মান < 0) return done ? (입출력결과형)done : result(মান);
        done++;
    }
    return done;
}
int বন্ধ_কৰক_ফাইল(int fd) { return result(jfs_close(fd)); }
ফাইল_অফছেট_প্ৰকাৰ ছীক_ফাইল(int fd, ফাইল_অফছেট_প্ৰকাৰ অফছেট_মান, int origin) {
    if (অফছেট_মান < -16384 || অফছেট_মান > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)অফছেট_মান, origin));
}
int আঁতৰাওক_ফাইল_প্রবিষ্ট_নাম(const char *পথ) { return path_set(পথ) < 0 ? -1 : result(jfs_unlink()); }
int ছেট_ফাইল_দৈর্ঘ্য(int fd, ফাইল_অফছেট_প্ৰকাৰ মাপ) {
    if (মাপ < 0 || মাপ > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)মাপ));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 মিছা 응답하지 않는다.
}
int ফাইল_আকাৰ_কৰক(int fd) { return result(jfs_size(fd)); }

/* নথিপত্ৰ 함수도 독립된 한국어 ফাংছন_মান 심볼로 제공한다. */
int pk_open(const char *পথ,int পদ্ধতি_মোড,...) { return খোলক_ফাইল(পথ,পদ্ধতি_মোড); }
입출력결과형 pk_read(int নথিপত্ৰ,void *ডাটা,size_t 개수) { return 파일자료읽기(নথিপত্ৰ,ডাটা,개수); }
입출력결과형 pk_write(int নথিপত্ৰ,const void *ডাটা,size_t 개수) { return লিখক_ফাইল_ডাটা(নথিপত্ৰ,ডাটা,개수); }
int pk_close(int নথিপত্ৰ) { return বন্ধ_কৰক_ফাইল(নথিপত্ৰ); }
ফাইল_অফছেট_প্ৰকাৰ pk_lseek(int নথিপত্ৰ,ফাইল_অফছেট_প্ৰকাৰ দূৰৈ,int 기준) { return ছীক_ফাইল(নথিপত্ৰ,দূৰৈ,기준); }
int pk_unlink(const char *পথ) { return আঁতৰাওক_ফাইল_প্রবিষ্ট_নাম(পথ); }
int pk_ftruncate(int নথিপত্ৰ,ফাইল_অফছেট_প্ৰকাৰ মাপ) { return ছেট_ফাইল_দৈর্ঘ্য(নথিপত্ৰ,মাপ); }
int pk_fsync(int নথিপত্ৰ) { return 파일저장확정(নথিপত্ৰ); }
int pk_size(int নথিপত্ৰ) { return ফাইল_আকাৰ_কৰক(নথিপত্ৰ); }
