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

static int result(int ixabiso) {
    if (ixabiso < 0) { 오류번호 = -ixabiso; return -1; }
    return ixabiso;
}
static int path_set(const char *INDLELA) {
    if (!INDLELA) return result(-14);
    size_t ubude_ixabiso = 0;
    while (ubude_ixabiso < 64 && INDLELA[ubude_ixabiso]) ubude_ixabiso++;
    if (result(jfs_path_start((int32_t)ubude_ixabiso)) < 0) return -1;
    for (size_t umbhalo_omncinane_ixabiso = 0; umbhalo_omncinane_ixabiso < ubude_ixabiso; umbhalo_omncinane_ixabiso++)
        if (result(jfs_path_byte(umbhalo_omncinane_ixabiso, (unsigned char)INDLELA[umbhalo_omncinane_ixabiso])) < 0) return -1;
    return 0;
}
int vula_ifayile(const char *INDLELA, int vula_Iisetingi, ...) {
    // 현재 파일에는 iimvume 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(INDLELA) < 0) return -1;
    return result(jfs_open(vula_Iisetingi));
}
입출력결과형 파일자료읽기(int fd, void *iingcombolo, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!iingcombolo && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *p = iingcombolo;
    size_t done = 0;
    while (done < count) {
        int ixabiso = jfs_read(fd);
        if (ixabiso < 0) return done ? (입출력결과형)done : result(ixabiso);
        if (ixabiso == 256) break;
        p[done++] = ixabiso;
    }
    return done;
}
입출력결과형 bhala_ifayile_iingcombolo(int fd, const void *iingcombolo, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!iingcombolo && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *p = iingcombolo;
    size_t done = 0;
    while (done < count) {
        int ixabiso = jfs_write(fd, p[done]);
        if (ixabiso < 0) return done ? (입출력결과형)done : result(ixabiso);
        done++;
    }
    return done;
}
int vala_ifayile(int fd) { return result(jfs_close(fd)); }
ifayile_Ukulinganisa_uhlobo khangela_ifayile(int fd, ifayile_Ukulinganisa_uhlobo Ukulinganisa_ixabiso, int origin) {
    if (Ukulinganisa_ixabiso < -16384 || Ukulinganisa_ixabiso > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)Ukulinganisa_ixabiso, origin));
}
int shenxisa_ifayile_ufako_nkcukacha_igama(const char *INDLELA) { return path_set(INDLELA) < 0 ? -1 : result(jfs_unlink()); }
int isethi_ifayile_ubude(int fd, ifayile_Ukulinganisa_uhlobo Ubukhulu) {
    if (Ubukhulu < 0 || Ubukhulu > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Ubukhulu));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 Asiyonyaniso 응답하지 않는다.
}
int ifayile_isayizi(int fd) { return result(jfs_size(fd)); }

/* iFayili 함수도 독립된 isiXhosa INKQUBO_ixabiso 심볼로 제공한다. */
int pk_open(const char *INDLELA,int imethodi_imo,...) { return vula_ifayile(INDLELA,imethodi_imo); }
입출력결과형 pk_read(int iFayili,void *iingcombolo,size_t 개수) { return 파일자료읽기(iFayili,iingcombolo,개수); }
입출력결과형 pk_write(int iFayili,const void *iingcombolo,size_t 개수) { return bhala_ifayile_iingcombolo(iFayili,iingcombolo,개수); }
int pk_close(int iFayili) { return vala_ifayile(iFayili); }
ifayile_Ukulinganisa_uhlobo pk_lseek(int iFayili,ifayile_Ukulinganisa_uhlobo umgama,int 기준) { return khangela_ifayile(iFayili,umgama,기준); }
int pk_unlink(const char *INDLELA) { return shenxisa_ifayile_ufako_nkcukacha_igama(INDLELA); }
int pk_ftruncate(int iFayili,ifayile_Ukulinganisa_uhlobo Ubukhulu) { return isethi_ifayile_ubude(iFayili,Ubukhulu); }
int pk_fsync(int iFayili) { return 파일저장확정(iFayili); }
int pk_size(int iFayili) { return ifayile_isayizi(iFayili); }
