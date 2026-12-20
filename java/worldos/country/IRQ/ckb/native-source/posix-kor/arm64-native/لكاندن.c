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

static int result(int نرخ) {
    if (نرخ < 0) { 오류번호 = -نرخ; return -1; }
    return نرخ;
}
static int path_set(const char *گوزەر) {
    if (!گوزەر) return result(-14);
    size_t درێژی_نرخ = 0;
    while (درێژی_نرخ < 64 && گوزەر[درێژی_نرخ]) درێژی_نرخ++;
    if (result(jfs_path_start((int32_t)درێژی_نرخ)) < 0) return -1;
    for (size_t ژێرنەسک_نرخ = 0; ژێرنەسک_نرخ < درێژی_نرخ; ژێرنەسک_نرخ++)
        if (result(jfs_path_byte(ژێرنەسک_نرخ, (unsigned char)گوزەر[ژێرنەسک_نرخ])) < 0) return -1;
    return 0;
}
int کردنەوە_فایل(const char *گوزەر, int کردنەوە_ڕێكبەندەكان, ...) {
    // 현재 파일에는 ڕێپێدانەکان 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(گوزەر) < 0) return -1;
    return result(jfs_open(کردنەوە_ڕێكبەندەكان));
}
입출력결과형 파일자료읽기(int fd, void *دەیتا, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!دەیتا && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *p = دەیتا;
    size_t done = 0;
    while (done < count) {
        int نرخ = jfs_read(fd);
        if (نرخ < 0) return done ? (입출력결과형)done : result(نرخ);
        if (نرخ == 256) break;
        p[done++] = نرخ;
    }
    return done;
}
입출력결과형 ڕایت_کردن_فایل_دەیتا(int fd, const void *دەیتا, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!دەیتا && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *p = دەیتا;
    size_t done = 0;
    while (done < count) {
        int نرخ = jfs_write(fd, p[done]);
        if (نرخ < 0) return done ? (입출력결과형)done : result(نرخ);
        done++;
    }
    return done;
}
int داخستن_فایل(int fd) { return result(jfs_close(fd)); }
فایل_ئۆفسێت_چاپکردن گەڕان_فایل(int fd, فایل_ئۆفسێت_چاپکردن ئۆفسێت_نرخ, int origin) {
    if (ئۆفسێت_نرخ < -16384 || ئۆفسێت_نرخ > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)ئۆفسێت_نرخ, origin));
}
int لابردن_فایل_تێنووسین_ناو(const char *گوزەر) { return path_set(گوزەر) < 0 ? -1 : result(jfs_unlink()); }
int سێت_فایل_درێژی(int fd, فایل_ئۆفسێت_چاپکردن گۆڕینی_ئەندازە) {
    if (گۆڕینی_ئەندازە < 0 || گۆڕینی_ئەندازە > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)گۆڕینی_ئەندازە));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 هەڵەیە 응답하지 않는다.
}
int فایل_گۆڕینی_ئەندازە(int fd) { return result(jfs_size(fd)); }

/* فایل 함수도 독립된 한국어 کردار_نرخ 심볼로 제공한다. */
int pk_open(const char *گوزەر,int ڕێگا_دۆخ,...) { return کردنەوە_فایل(گوزەر,ڕێگا_دۆخ); }
입출력결과형 pk_read(int فایل,void *دەیتا,size_t 개수) { return 파일자료읽기(فایل,دەیتا,개수); }
입출력결과형 pk_write(int فایل,const void *دەیتا,size_t 개수) { return ڕایت_کردن_فایل_دەیتا(فایل,دەیتا,개수); }
int pk_close(int فایل) { return داخستن_فایل(فایل); }
فایل_ئۆفسێت_چاپکردن pk_lseek(int فایل,فایل_ئۆفسێت_چاپکردن دووری,int 기준) { return گەڕان_فایل(فایل,دووری,기준); }
int pk_unlink(const char *گوزەر) { return لابردن_فایل_تێنووسین_ناو(گوزەر); }
int pk_ftruncate(int فایل,فایل_ئۆفسێت_چاپکردن گۆڕینی_ئەندازە) { return سێت_فایل_درێژی(فایل,گۆڕینی_ئەندازە); }
int pk_fsync(int فایل) { return 파일저장확정(فایل); }
int pk_size(int فایل) { return فایل_گۆڕینی_ئەندازە(فایل); }
