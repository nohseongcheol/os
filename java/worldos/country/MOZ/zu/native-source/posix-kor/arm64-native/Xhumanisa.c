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

static int result(int inani) {
    if (inani < 0) { 오류번호 = -inani; return -1; }
    return inani;
}
static int path_set(const char *Indlela_2) {
    if (!Indlela_2) return result(-14);
    size_t ubude_inani = 0;
    while (ubude_inani < 64 && Indlela_2[ubude_inani]) ubude_inani++;
    if (result(jfs_path_start((int32_t)ubude_inani)) < 0) return -1;
    for (size_t umbhalo_ongezansi_inani = 0; umbhalo_ongezansi_inani < ubude_inani; umbhalo_ongezansi_inani++)
        if (result(jfs_path_byte(umbhalo_ongezansi_inani, (unsigned char)Indlela_2[umbhalo_ongezansi_inani])) < 0) return -1;
    return 0;
}
int vula_ifayela(const char *Indlela_2, int vula_Amasethingi, ...) {
    // 현재 파일에는 izimvume 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(Indlela_2) < 0) return -1;
    return result(jfs_open(vula_Amasethingi));
}
입출력결과형 파일자료읽기(int fd, void *imininingwane, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!imininingwane && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *p = imininingwane;
    size_t done = 0;
    while (done < count) {
        int inani = jfs_read(fd);
        if (inani < 0) return done ? (입출력결과형)done : result(inani);
        if (inani == 256) break;
        p[done++] = inani;
    }
    return done;
}
입출력결과형 bhala_ifayela_imininingwane(int fd, const void *imininingwane, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!imininingwane && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *p = imininingwane;
    size_t done = 0;
    while (done < count) {
        int inani = jfs_write(fd, p[done]);
        if (inani < 0) return done ? (입출력결과형)done : result(inani);
        done++;
    }
    return done;
}
int vala_ifayela(int fd) { return result(jfs_close(fd)); }
ifayela_I_ofisethi_thayipha cinga_ifayela(int fd, ifayela_I_ofisethi_thayipha I_ofisethi_inani, int origin) {
    if (I_ofisethi_inani < -16384 || I_ofisethi_inani > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)I_ofisethi_inani, origin));
}
int khipha_ifayela_okufakwayo_igama(const char *Indlela_2) { return path_set(Indlela_2) < 0 ? -1 : result(jfs_unlink()); }
int isethi_ifayela_ubude(int fd, ifayela_I_ofisethi_thayipha Ubungako) {
    if (Ubungako < 0 || Ubungako > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Ubungako));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 Amanga 응답하지 않는다.
}
int ifayela_linganisa(int fd) { return result(jfs_size(fd)); }

/* Ihele 함수도 독립된 Isi_Zulu umsebenzi_inani 심볼로 제공한다. */
int pk_open(const char *Indlela_2,int indlela_inqubo,...) { return vula_ifayela(Indlela_2,indlela_inqubo); }
입출력결과형 pk_read(int Ihele,void *imininingwane,size_t 개수) { return 파일자료읽기(Ihele,imininingwane,개수); }
입출력결과형 pk_write(int Ihele,const void *imininingwane,size_t 개수) { return bhala_ifayela_imininingwane(Ihele,imininingwane,개수); }
int pk_close(int Ihele) { return vala_ifayela(Ihele); }
ifayela_I_ofisethi_thayipha pk_lseek(int Ihele,ifayela_I_ofisethi_thayipha ibanga,int 기준) { return cinga_ifayela(Ihele,ibanga,기준); }
int pk_unlink(const char *Indlela_2) { return khipha_ifayela_okufakwayo_igama(Indlela_2); }
int pk_ftruncate(int Ihele,ifayela_I_ofisethi_thayipha Ubungako) { return isethi_ifayela_ubude(Ihele,Ubungako); }
int pk_fsync(int Ihele) { return 파일저장확정(Ihele); }
int pk_size(int Ihele) { return ifayela_linganisa(Ihele); }
