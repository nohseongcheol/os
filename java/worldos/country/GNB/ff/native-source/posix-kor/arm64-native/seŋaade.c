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

static int result(int njaru) {
    if (njaru < 0) { 오류번호 = -njaru; return -1; }
    return njaru;
}
static int path_set(const char *laawol) {
    if (!laawol) return result(-14);
    size_t njuuteendi_njaru = 0;
    while (njuuteendi_njaru < 64 && laawol[njuuteendi_njaru]) njuuteendi_njaru++;
    if (result(jfs_path_start((int32_t)njuuteendi_njaru)) < 0) return -1;
    for (size_t limtoore_sakkiinde_njaru = 0; limtoore_sakkiinde_njaru < njuuteendi_njaru; limtoore_sakkiinde_njaru++)
        if (result(jfs_path_byte(limtoore_sakkiinde_njaru, (unsigned char)laawol[limtoore_sakkiinde_njaru])) < 0) return -1;
    return 0;
}
int udditde_fiilde(const char *laawol, int flags, ...) {
    // 현재 파일에는 ɗaccitanɗe 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(laawol) < 0) return -1;
    return result(jfs_open(flags));
}
입출력결과형 파일자료읽기(int fd, void *keɓe, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!keɓe && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *p = keɓe;
    size_t done = 0;
    while (done < count) {
        int njaru = jfs_read(fd);
        if (njaru < 0) return done ? (입출력결과형)done : result(njaru);
        if (njaru == 256) break;
        p[done++] = njaru;
    }
    return done;
}
입출력결과형 winndude_fiilde_keɓe(int fd, const void *keɓe, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!keɓe && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *p = keɓe;
    size_t done = 0;
    while (done < count) {
        int njaru = jfs_write(fd, p[done]);
        if (njaru < 0) return done ? (입출력결과형)done : result(njaru);
        done++;
    }
    return done;
}
int uddude_fiilde(int fd) { return result(jfs_close(fd)); }
파일위치형 파일위치옮기기(int fd, 파일위치형 offset, int origin) {
    if (offset < -16384 || offset > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)offset, origin));
}
int ittude_fiilde_naatnugol_innde(const char *laawol) { return path_set(laawol) < 0 ? -1 : result(jfs_unlink()); }
int 파일길이정하기(int fd, 파일위치형 waylude_etannde) {
    if (waylude_etannde < 0 || waylude_etannde > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)waylude_etannde));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 거짓 응답하지 않는다.
}
int fiilde_waylude_etannde(int fd) { return result(jfs_size(fd)); }

/* fiilde 함수도 독립된 한국어 juɓɓol_njaru 심볼로 제공한다. */
int pk_open(const char *laawol,int 방식,...) { return udditde_fiilde(laawol,방식); }
입출력결과형 pk_read(int fiilde,void *keɓe,size_t 개수) { return 파일자료읽기(fiilde,keɓe,개수); }
입출력결과형 pk_write(int fiilde,const void *keɓe,size_t 개수) { return winndude_fiilde_keɓe(fiilde,keɓe,개수); }
int pk_close(int fiilde) { return uddude_fiilde(fiilde); }
파일위치형 pk_lseek(int fiilde,파일위치형 거리,int 기준) { return 파일위치옮기기(fiilde,거리,기준); }
int pk_unlink(const char *laawol) { return ittude_fiilde_naatnugol_innde(laawol); }
int pk_ftruncate(int fiilde,파일위치형 waylude_etannde) { return 파일길이정하기(fiilde,waylude_etannde); }
int pk_fsync(int fiilde) { return 파일저장확정(fiilde); }
int pk_size(int fiilde) { return fiilde_waylude_etannde(fiilde); }
