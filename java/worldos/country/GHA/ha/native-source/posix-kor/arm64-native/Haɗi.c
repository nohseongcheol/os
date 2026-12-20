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

static int result(int Daraja) {
    if (Daraja < 0) { 오류번호 = -Daraja; return -1; }
    return Daraja;
}
static int path_set(const char *Hanyar_shiga) {
    if (!Hanyar_shiga) return result(-14);
    size_t Tsawo_Daraja = 0;
    while (Tsawo_Daraja < 64 && Hanyar_shiga[Tsawo_Daraja]) Tsawo_Daraja++;
    if (result(jfs_path_start((int32_t)Tsawo_Daraja)) < 0) return -1;
    for (size_t Alamar_karkashin_harafi_Daraja = 0; Alamar_karkashin_harafi_Daraja < Tsawo_Daraja; Alamar_karkashin_harafi_Daraja++)
        if (result(jfs_path_byte(Alamar_karkashin_harafi_Daraja, (unsigned char)Hanyar_shiga[Alamar_karkashin_harafi_Daraja])) < 0) return -1;
    return 0;
}
int buɗe_Fayil(const char *Hanyar_shiga, int buɗe_Saituna, ...) {
    // 현재 파일에는 umurni 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(Hanyar_shiga) < 0) return -1;
    return result(jfs_open(buɗe_Saituna));
}
입출력결과형 파일자료읽기(int fd, void *Tarin_bayani, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!Tarin_bayani && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *p = Tarin_bayani;
    size_t done = 0;
    while (done < count) {
        int Daraja = jfs_read(fd);
        if (Daraja < 0) return done ? (입출력결과형)done : result(Daraja);
        if (Daraja == 256) break;
        p[done++] = Daraja;
    }
    return done;
}
입출력결과형 Rubuta_Fayil_Tarin_bayani(int fd, const void *Tarin_bayani, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!Tarin_bayani && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *p = Tarin_bayani;
    size_t done = 0;
    while (done < count) {
        int Daraja = jfs_write(fd, p[done]);
        if (Daraja < 0) return done ? (입출력결과형)done : result(Daraja);
        done++;
    }
    return done;
}
int Rufe_Fayil(int fd) { return result(jfs_close(fd)); }
Fayil_Sassautawa_rubuta binciko_Fayil(int fd, Fayil_Sassautawa_rubuta Sassautawa_Daraja, int origin) {
    if (Sassautawa_Daraja < -16384 || Sassautawa_Daraja > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)Sassautawa_Daraja, origin));
}
int Cire_Fayil_Mashigar_bayanai_Suna(const char *Hanyar_shiga) { return path_set(Hanyar_shiga) < 0 ? -1 : result(jfs_unlink()); }
int zubi_Fayil_Tsawo(int fd, Fayil_Sassautawa_rubuta Girma) {
    if (Girma < 0 || Girma > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Girma));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 거짓 응답하지 않는다.
}
int Fayil_girma(int fd) { return result(jfs_size(fd)); }

/* Fayil 함수도 독립된 한국어 AIKI_Daraja 심볼로 제공한다. */
int pk_open(const char *Hanyar_shiga,int tsari_yanayin_aiki,...) { return buɗe_Fayil(Hanyar_shiga,tsari_yanayin_aiki); }
입출력결과형 pk_read(int Fayil,void *Tarin_bayani,size_t 개수) { return 파일자료읽기(Fayil,Tarin_bayani,개수); }
입출력결과형 pk_write(int Fayil,const void *Tarin_bayani,size_t 개수) { return Rubuta_Fayil_Tarin_bayani(Fayil,Tarin_bayani,개수); }
int pk_close(int Fayil) { return Rufe_Fayil(Fayil); }
Fayil_Sassautawa_rubuta pk_lseek(int Fayil,Fayil_Sassautawa_rubuta nisa,int 기준) { return binciko_Fayil(Fayil,nisa,기준); }
int pk_unlink(const char *Hanyar_shiga) { return Cire_Fayil_Mashigar_bayanai_Suna(Hanyar_shiga); }
int pk_ftruncate(int Fayil,Fayil_Sassautawa_rubuta Girma) { return zubi_Fayil_Tsawo(Fayil,Girma); }
int pk_fsync(int Fayil) { return 파일저장확정(Fayil); }
int pk_size(int Fayil) { return Fayil_girma(Fayil); }
