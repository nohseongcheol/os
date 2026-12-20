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

static int result(int iye) {
    if (iye < 0) { 오류번호 = -iye; return -1; }
    return iye;
}
static int path_set(const char *ọ̀nà) {
    if (!ọ̀nà) return result(-14);
    size_t gígùn_iye = 0;
    while (gígùn_iye < 64 && ọ̀nà[gígùn_iye]) gígùn_iye++;
    if (result(jfs_path_start((int32_t)gígùn_iye)) < 0) return -1;
    for (size_t òǹtẹ̀_ìsàlẹ̀_iye = 0; òǹtẹ̀_ìsàlẹ̀_iye < gígùn_iye; òǹtẹ̀_ìsàlẹ̀_iye++)
        if (result(jfs_path_byte(òǹtẹ̀_ìsàlẹ̀_iye, (unsigned char)ọ̀nà[òǹtẹ̀_ìsàlẹ̀_iye])) < 0) return -1;
    return 0;
}
int ṣí_fáìlì(const char *ọ̀nà, int ṣí_Àwọn_ààtò, ...) {
    // 현재 파일에는 ìyànda 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(ọ̀nà) < 0) return -1;
    return result(jfs_open(ṣí_Àwọn_ààtò));
}
입출력결과형 파일자료읽기(int fd, void *détà, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!détà && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *p = détà;
    size_t done = 0;
    while (done < count) {
        int iye = jfs_read(fd);
        if (iye < 0) return done ? (입출력결과형)done : result(iye);
        if (iye == 256) break;
        p[done++] = iye;
    }
    return done;
}
입출력결과형 kọ_fáìlì_détà(int fd, const void *détà, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!détà && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *p = détà;
    size_t done = 0;
    while (done < count) {
        int iye = jfs_write(fd, p[done]);
        if (iye < 0) return done ? (입출력결과형)done : result(iye);
        done++;
    }
    return done;
}
int pa_dé_fáìlì(int fd) { return result(jfs_close(fd)); }
fáìlì_Ìtayọ_irú ṣàwárí_fáìlì(int fd, fáìlì_Ìtayọ_irú Ìtayọ_iye, int origin) {
    if (Ìtayọ_iye < -16384 || Ìtayọ_iye > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)Ìtayọ_iye, origin));
}
int ṣèmúkúro_fáìlì_ìgbéwọlé_orúkọ(const char *ọ̀nà) { return path_set(ọ̀nà) < 0 ? -1 : result(jfs_unlink()); }
int ọ̀wọ̀_fáìlì_gígùn(int fd, fáìlì_Ìtayọ_irú Ìwọ̀n) {
    if (Ìwọ̀n < 0 || Ìwọ̀n > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Ìwọ̀n));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 거짓 응답하지 않는다.
}
int fáìlì_ìwọn(int fd) { return result(jfs_size(fd)); }

/* Fáìlì 함수도 독립된 한국어 ÀKÀNṢEFỌMÚLÀ_iye 심볼로 제공한다. */
int pk_open(const char *ọ̀nà,int ìlànà_móòdù,...) { return ṣí_fáìlì(ọ̀nà,ìlànà_móòdù); }
입출력결과형 pk_read(int Fáìlì,void *détà,size_t 개수) { return 파일자료읽기(Fáìlì,détà,개수); }
입출력결과형 pk_write(int Fáìlì,const void *détà,size_t 개수) { return kọ_fáìlì_détà(Fáìlì,détà,개수); }
int pk_close(int Fáìlì) { return pa_dé_fáìlì(Fáìlì); }
fáìlì_Ìtayọ_irú pk_lseek(int Fáìlì,fáìlì_Ìtayọ_irú 거리,int 기준) { return ṣàwárí_fáìlì(Fáìlì,거리,기준); }
int pk_unlink(const char *ọ̀nà) { return ṣèmúkúro_fáìlì_ìgbéwọlé_orúkọ(ọ̀nà); }
int pk_ftruncate(int Fáìlì,fáìlì_Ìtayọ_irú Ìwọ̀n) { return ọ̀wọ̀_fáìlì_gígùn(Fáìlì,Ìwọ̀n); }
int pk_fsync(int Fáìlì) { return 파일저장확정(Fáìlì); }
int pk_size(int Fáìlì) { return fáìlì_ìwọn(Fáìlì); }
