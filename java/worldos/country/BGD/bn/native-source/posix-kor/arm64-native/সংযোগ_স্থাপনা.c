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
static int কার্নেলেপাঠাওপথ(const char *পথ_2) {
    if (!পথ_2) return result(-14);
    size_t দৈর্ঘ্য_মান = 0;
    while (দৈর্ঘ্য_মান < 64 && পথ_2[দৈর্ঘ্য_মান]) দৈর্ঘ্য_মান++;
    if (result(jfs_path_start((int32_t)দৈর্ঘ্য_মান)) < 0) return -1;
    for (size_t অধলিপি_মান = 0; অধলিপি_মান < দৈর্ঘ্য_মান; অধলিপি_মান++)
        if (result(jfs_path_byte(অধলিপি_মান, (unsigned char)পথ_2[অধলিপি_মান])) < 0) return -1;
    return 0;
}
int খোলা_ফাইল(const char *পথ_2, int খোলা_সেটিংস, ...) {
    // 현재 파일에는 অনুমতি 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (কার্নেলেপাঠাওপথ(পথ_2) < 0) return -1;
    return result(jfs_open(খোলা_সেটিংস));
}
입출력결과형 파일자료읽기(int fd, void *ডাটা, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!ডাটা && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *ডাটা_পদ = ডাটা;
    size_t done = 0;
    while (done < count) {
        int মান = jfs_read(fd);
        if (মান < 0) return done ? (입출력결과형)done : result(মান);
        if (মান == 256) break;
        ডাটা_পদ[done++] = মান;
    }
    return done;
}
입출력결과형 লেখা_ফাইল_ডাটা(int fd, const void *ডাটা, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!ডাটা && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *ডাটা_পদ = ডাটা;
    size_t done = 0;
    while (done < count) {
        int মান = jfs_write(fd, ডাটা_পদ[done]);
        if (মান < 0) return done ? (입출력결과형)done : result(মান);
        done++;
    }
    return done;
}
int বন্ধ_ফাইল(int fd) { return result(jfs_close(fd)); }
ফাইল_অফসেট_টাইপ_করুন সিক_ফাইল(int fd, ফাইল_অফসেট_টাইপ_করুন অফসেট_মান, int origin) {
    if (অফসেট_মান < -16384 || অফসেট_মান > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)অফসেট_মান, origin));
}
int সরানো_ফাইল_ভুক্তি_নাম(const char *পথ_2) { return কার্নেলেপাঠাওপথ(পথ_2) < 0 ? -1 : result(jfs_unlink()); }
int সেট_ফাইল_দৈর্ঘ্য(int fd, ফাইল_অফসেট_টাইপ_করুন আকার) {
    if (আকার < 0 || আকার > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)আকার));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 মিথ্যা 응답하지 않는다.
}
int ফাইল_আয়তন(int fd) { return result(jfs_size(fd)); }

/* নথির_নাম 함수도 독립된 বাংলা ফাংশন_মান 심볼로 제공한다. */
int pk_open(const char *পথ_2,int পদ্ধতি_মোড,...) { return খোলা_ফাইল(পথ_2,পদ্ধতি_মোড); }
입출력결과형 pk_read(int নথির_নাম,void *ডাটা,size_t 개수) { return 파일자료읽기(নথির_নাম,ডাটা,개수); }
입출력결과형 pk_write(int নথির_নাম,const void *ডাটা,size_t 개수) { return লেখা_ফাইল_ডাটা(নথির_নাম,ডাটা,개수); }
int pk_close(int নথির_নাম) { return বন্ধ_ফাইল(নথির_নাম); }
ফাইল_অফসেট_টাইপ_করুন pk_lseek(int নথির_নাম,ফাইল_অফসেট_টাইপ_করুন দূরত্ব,int প্রকল্প_মূল) { return সিক_ফাইল(নথির_নাম,দূরত্ব,প্রকল্প_মূল); }
int pk_unlink(const char *পথ_2) { return সরানো_ফাইল_ভুক্তি_নাম(পথ_2); }
int pk_ftruncate(int নথির_নাম,ফাইল_অফসেট_টাইপ_করুন আকার) { return সেট_ফাইল_দৈর্ঘ্য(নথির_নাম,আকার); }
int pk_fsync(int নথির_নাম) { return 파일저장확정(নথির_নাম); }
int pk_size(int নথির_নাম) { return ফাইল_আয়তন(নথির_নাম); }
