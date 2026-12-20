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

static int result(int agaciro) {
    if (agaciro < 0) { 오류번호 = -agaciro; return -1; }
    return agaciro;
}
static int path_set(const char *Inzira) {
    if (!Inzira) return result(-14);
    size_t uburebure_agaciro = 0;
    while (uburebure_agaciro < 64 && Inzira[uburebure_agaciro]) uburebure_agaciro++;
    if (result(jfs_path_start((int32_t)uburebure_agaciro)) < 0) return -1;
    for (size_t injyesi_agaciro = 0; injyesi_agaciro < uburebure_agaciro; injyesi_agaciro++)
        if (result(jfs_path_byte(injyesi_agaciro, (unsigned char)Inzira[injyesi_agaciro])) < 0) return -1;
    return 0;
}
int kurema_dosiye(const char *Inzira, int kurema_Amagenamiterere, ...) {
    // 현재 파일에는 impushya 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(Inzira) < 0) return -1;
    return result(jfs_open(kurema_Amagenamiterere));
}
입출력결과형 파일자료읽기(int fd, void *amakurushingiro, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!amakurushingiro && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *p = amakurushingiro;
    size_t done = 0;
    while (done < count) {
        int agaciro = jfs_read(fd);
        if (agaciro < 0) return done ? (입출력결과형)done : result(agaciro);
        if (agaciro == 256) break;
        p[done++] = agaciro;
    }
    return done;
}
입출력결과형 kwandika_dosiye_amakurushingiro(int fd, const void *amakurushingiro, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!amakurushingiro && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *p = amakurushingiro;
    size_t done = 0;
    while (done < count) {
        int agaciro = jfs_write(fd, p[done]);
        if (agaciro < 0) return done ? (입출력결과형)done : result(agaciro);
        done++;
    }
    return done;
}
int gufunga_dosiye(int fd) { return result(jfs_close(fd)); }
파일위치형 파일위치옮기기(int fd, 파일위치형 Ofuseti_agaciro, int origin) {
    if (Ofuseti_agaciro < -16384 || Ofuseti_agaciro > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)Ofuseti_agaciro, origin));
}
int gukuramo_dosiye_icyinjizwa_izina(const char *Inzira) { return path_set(Inzira) < 0 ? -1 : result(jfs_unlink()); }
int itsinda_dosiye_uburebure(int fd, 파일위치형 Ingano) {
    if (Ingano < 0 || Ingano > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Ingano));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 거짓 응답하지 않는다.
}
int dosiye_ingano(int fd) { return result(jfs_size(fd)); }

/* Idosiye 함수도 독립된 Ikinyarwanda FUNCTION_agaciro 심볼로 제공한다. */
int pk_open(const char *Inzira,int uburyo_uburyo,...) { return kurema_dosiye(Inzira,uburyo_uburyo); }
입출력결과형 pk_read(int Idosiye,void *amakurushingiro,size_t 개수) { return 파일자료읽기(Idosiye,amakurushingiro,개수); }
입출력결과형 pk_write(int Idosiye,const void *amakurushingiro,size_t 개수) { return kwandika_dosiye_amakurushingiro(Idosiye,amakurushingiro,개수); }
int pk_close(int Idosiye) { return gufunga_dosiye(Idosiye); }
파일위치형 pk_lseek(int Idosiye,파일위치형 거리,int 기준) { return 파일위치옮기기(Idosiye,거리,기준); }
int pk_unlink(const char *Inzira) { return gukuramo_dosiye_icyinjizwa_izina(Inzira); }
int pk_ftruncate(int Idosiye,파일위치형 Ingano) { return itsinda_dosiye_uburebure(Idosiye,Ingano); }
int pk_fsync(int Idosiye) { return 파일저장확정(Idosiye); }
int pk_size(int Idosiye) { return dosiye_ingano(Idosiye); }
