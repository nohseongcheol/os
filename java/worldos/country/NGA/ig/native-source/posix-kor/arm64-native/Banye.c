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

static int result(int valuu) {
    if (valuu < 0) { 오류번호 = -valuu; return -1; }
    return valuu;
}
static int path_set(const char *ụzọ_ozi) {
    if (!ụzọ_ozi) return result(-14);
    size_t ogologo_valuu = 0;
    while (ogologo_valuu < 64 && ụzọ_ozi[ogologo_valuu]) ogologo_valuu++;
    if (result(jfs_path_start((int32_t)ogologo_valuu)) < 0) return -1;
    for (size_t ntụkwàsa_n_akụkụ_n_àlà_valuu = 0; ntụkwàsa_n_akụkụ_n_àlà_valuu < ogologo_valuu; ntụkwàsa_n_akụkụ_n_àlà_valuu++)
        if (result(jfs_path_byte(ntụkwàsa_n_akụkụ_n_àlà_valuu, (unsigned char)ụzọ_ozi[ntụkwàsa_n_akụkụ_n_àlà_valuu])) < 0) return -1;
    return 0;
}
int mepee_ọbọakwụkwọ(const char *ụzọ_ozi, int mepee_Mwube, ...) {
    // 현재 파일에는 Òhèrèikike 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(ụzọ_ozi) < 0) return -1;
    return result(jfs_open(mepee_Mwube));
}
입출력결과형 파일자료읽기(int fd, void *datà, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!datà && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *p = datà;
    size_t done = 0;
    while (done < count) {
        int valuu = jfs_read(fd);
        if (valuu < 0) return done ? (입출력결과형)done : result(valuu);
        if (valuu == 256) break;
        p[done++] = valuu;
    }
    return done;
}
입출력결과형 dee_ọbọakwụkwọ_datà(int fd, const void *datà, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!datà && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *p = datà;
    size_t done = 0;
    while (done < count) {
        int valuu = jfs_write(fd, p[done]);
        if (valuu < 0) return done ? (입출력결과형)done : result(valuu);
        done++;
    }
    return done;
}
int mmechi_ọbọakwụkwọ(int fd) { return result(jfs_close(fd)); }
ọbọakwụkwọ_Nnokwata_pinye ọchịchọ_ọbọakwụkwọ(int fd, ọbọakwụkwọ_Nnokwata_pinye Nnokwata_valuu, int origin) {
    if (Nnokwata_valuu < -16384 || Nnokwata_valuu > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)Nnokwata_valuu, origin));
}
int wepụ_ọbọakwụkwọ_ndebà_akara_ahà(const char *ụzọ_ozi) { return path_set(ụzọ_ozi) < 0 ? -1 : result(jfs_unlink()); }
int Seti_ọbọakwụkwọ_ogologo(int fd, ọbọakwụkwọ_Nnokwata_pinye Ụhara) {
    if (Ụhara < 0 || Ụhara > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Ụhara));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 거짓 응답하지 않는다.
}
int ọbọakwụkwọ_ụha(int fd) { return result(jfs_size(fd)); }

/* Faịlụ 함수도 독립된 한국어 ọrụ_valuu 심볼로 제공한다. */
int pk_open(const char *ụzọ_ozi,int usoro_moòdù,...) { return mepee_ọbọakwụkwọ(ụzọ_ozi,usoro_moòdù); }
입출력결과형 pk_read(int Faịlụ,void *datà,size_t 개수) { return 파일자료읽기(Faịlụ,datà,개수); }
입출력결과형 pk_write(int Faịlụ,const void *datà,size_t 개수) { return dee_ọbọakwụkwọ_datà(Faịlụ,datà,개수); }
int pk_close(int Faịlụ) { return mmechi_ọbọakwụkwọ(Faịlụ); }
ọbọakwụkwọ_Nnokwata_pinye pk_lseek(int Faịlụ,ọbọakwụkwọ_Nnokwata_pinye 거리,int 기준) { return ọchịchọ_ọbọakwụkwọ(Faịlụ,거리,기준); }
int pk_unlink(const char *ụzọ_ozi) { return wepụ_ọbọakwụkwọ_ndebà_akara_ahà(ụzọ_ozi); }
int pk_ftruncate(int Faịlụ,ọbọakwụkwọ_Nnokwata_pinye Ụhara) { return Seti_ọbọakwụkwọ_ogologo(Faịlụ,Ụhara); }
int pk_fsync(int Faịlụ) { return 파일저장확정(Faịlụ); }
int pk_size(int Faịlụ) { return ọbọakwụkwọ_ụha(Faịlụ); }
