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

static int result(int قىممىتى) {
    if (قىممىتى < 0) { 오류번호 = -قىممىتى; return -1; }
    return قىممىتى;
}
static int path_set(const char *يول) {
    if (!يول) return result(-14);
    size_t ئۇزۇنلۇق_قىممىتى = 0;
    while (ئۇزۇنلۇق_قىممىتى < 64 && يول[ئۇزۇنلۇق_قىممىتى]) ئۇزۇنلۇق_قىممىتى++;
    if (result(jfs_path_start((int32_t)ئۇزۇنلۇق_قىممىتى)) < 0) return -1;
    for (size_t تۆۋەن_ئىندېكس_قىممىتى = 0; تۆۋەن_ئىندېكس_قىممىتى < ئۇزۇنلۇق_قىممىتى; تۆۋەن_ئىندېكس_قىممىتى++)
        if (result(jfs_path_byte(تۆۋەن_ئىندېكس_قىممىتى, (unsigned char)يول[تۆۋەن_ئىندېكس_قىممىتى])) < 0) return -1;
    return 0;
}
int قۇرۇش_ھۆججەت(const char *يول, int قۇرۇش_تەڭشەك, ...) {
    // 현재 파일에는 ھوقۇق 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(يول) < 0) return -1;
    return result(jfs_open(قۇرۇش_تەڭشەك));
}
입출력결과형 파일자료읽기(int fd, void *مەلۇمات, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!مەلۇمات && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *مەلۇمات_ئورۇنلاشتۇرۇش = مەلۇمات;
    size_t done = 0;
    while (done < count) {
        int قىممىتى = jfs_read(fd);
        if (قىممىتى < 0) return done ? (입출력결과형)done : result(قىممىتى);
        if (قىممىتى == 256) break;
        مەلۇمات_ئورۇنلاشتۇرۇش[done++] = قىممىتى;
    }
    return done;
}
입출력결과형 يازماق_ھۆججەت_مەلۇمات(int fd, const void *مەلۇمات, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!مەلۇمات && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *مەلۇمات_ئورۇنلاشتۇرۇش = مەلۇمات;
    size_t done = 0;
    while (done < count) {
        int قىممىتى = jfs_write(fd, مەلۇمات_ئورۇنلاشتۇرۇش[done]);
        if (قىممىتى < 0) return done ? (입출력결과형)done : result(قىممىتى);
        done++;
    }
    return done;
}
int ئاياغ_ھۆججەت(int fd) { return result(jfs_close(fd)); }
ھۆججەت_ئاغما_تىپ ئىزدەش_ھۆججەت(int fd, ھۆججەت_ئاغما_تىپ ئاغما_قىممىتى, int origin) {
    if (ئاغما_قىممىتى < -16384 || ئاغما_قىممىتى > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)ئاغما_قىممىتى, origin));
}
int چىقىرىۋەتمەك_ھۆججەت_كىرگۈزۈش_نامى(const char *يول) { return path_set(يول) < 0 ? -1 : result(jfs_unlink()); }
int توپ_ھۆججەت_ئۇزۇنلۇق(int fd, ھۆججەت_ئاغما_تىپ چوڭلۇقى) {
    if (چوڭلۇقى < 0 || چوڭلۇقى > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)چوڭلۇقى));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 يالغان 응답하지 않는다.
}
int ھۆججەت_ئۆزگەرتمەك(int fd) { return result(jfs_size(fd)); }

/* ھۆججەت 함수도 독립된 한국어 فۇنكسىيە_قىممىتى 심볼로 제공한다. */
int pk_open(const char *يول,int ئۇسۇل_ھالەت,...) { return قۇرۇش_ھۆججەت(يول,ئۇسۇل_ھالەت); }
입출력결과형 pk_read(int ھۆججەت,void *مەلۇمات,size_t 개수) { return 파일자료읽기(ھۆججەت,مەلۇمات,개수); }
입출력결과형 pk_write(int ھۆججەت,const void *مەلۇمات,size_t 개수) { return يازماق_ھۆججەت_مەلۇمات(ھۆججەت,مەلۇمات,개수); }
int pk_close(int ھۆججەت) { return ئاياغ_ھۆججەت(ھۆججەت); }
ھۆججەت_ئاغما_تىپ pk_lseek(int ھۆججەت,ھۆججەت_ئاغما_تىپ ئارىلىق,int كۆرسىتىش_يىلتىز) { return ئىزدەش_ھۆججەت(ھۆججەت,ئارىلىق,كۆرسىتىش_يىلتىز); }
int pk_unlink(const char *يول) { return چىقىرىۋەتمەك_ھۆججەت_كىرگۈزۈش_نامى(يول); }
int pk_ftruncate(int ھۆججەت,ھۆججەت_ئاغما_تىپ چوڭلۇقى) { return توپ_ھۆججەت_ئۇزۇنلۇق(ھۆججەت,چوڭلۇقى); }
int pk_fsync(int ھۆججەت) { return 파일저장확정(ھۆججەت); }
int pk_size(int ھۆججەت) { return ھۆججەت_ئۆزگەرتمەك(ھۆججەت); }
