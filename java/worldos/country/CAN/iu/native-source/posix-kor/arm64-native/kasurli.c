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

static int result(int atuutilik) {
    if (atuutilik < 0) { 오류번호 = -atuutilik; return -1; }
    return atuutilik;
}
static int path_set(const char *aqqut) {
    if (!aqqut) return result(-14);
    size_t takininga_atuutilik = 0;
    while (takininga_atuutilik < 64 && aqqut[takininga_atuutilik]) takininga_atuutilik++;
    if (result(jfs_path_start((int32_t)takininga_atuutilik)) < 0) return -1;
    for (size_t qulikkanniagut_titiraqsimajuq_atuutilik = 0; qulikkanniagut_titiraqsimajuq_atuutilik < takininga_atuutilik; qulikkanniagut_titiraqsimajuq_atuutilik++)
        if (result(jfs_path_byte(qulikkanniagut_titiraqsimajuq_atuutilik, (unsigned char)aqqut[qulikkanniagut_titiraqsimajuq_atuutilik])) < 0) return -1;
    return 0;
}
int matuirli_ini(const char *aqqut, int flags, ...) {
    // 현재 파일에는 pijunnaqtitaujut 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(aqqut) < 0) return -1;
    return result(jfs_open(flags));
}
입출력결과형 파일자료읽기(int fd, void *titiqqat, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!titiqqat && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *p = titiqqat;
    size_t done = 0;
    while (done < count) {
        int atuutilik = jfs_read(fd);
        if (atuutilik < 0) return done ? (입출력결과형)done : result(atuutilik);
        if (atuutilik == 256) break;
        p[done++] = atuutilik;
    }
    return done;
}
입출력결과형 titiraq_ini_titiqqat(int fd, const void *titiqqat, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!titiqqat && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *p = titiqqat;
    size_t done = 0;
    while (done < count) {
        int atuutilik = jfs_write(fd, p[done]);
        if (atuutilik < 0) return done ? (입출력결과형)done : result(atuutilik);
        done++;
    }
    return done;
}
int matuli_ini(int fd) { return result(jfs_close(fd)); }
파일위치형 qinirli_ini(int fd, 파일위치형 offset, int origin) {
    if (offset < -16384 || offset > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)offset, origin));
}
int sanirvalli_ini_Iliniku_atiq(const char *aqqut) { return path_set(aqqut) < 0 ? -1 : result(jfs_unlink()); }
int attiqsimaniit_ini_takininga(int fd, 파일위치형 anininga) {
    if (anininga < 0 || anininga > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)anininga));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 거짓 응답하지 않는다.
}
int ini_anininga(int fd) { return result(jfs_size(fd)); }

/* ini 함수도 독립된 한국어 sugiakkannirut_atuutilik 심볼로 제공한다. */
int pk_open(const char *aqqut,int 방식,...) { return matuirli_ini(aqqut,방식); }
입출력결과형 pk_read(int ini,void *titiqqat,size_t 개수) { return 파일자료읽기(ini,titiqqat,개수); }
입출력결과형 pk_write(int ini,const void *titiqqat,size_t 개수) { return titiraq_ini_titiqqat(ini,titiqqat,개수); }
int pk_close(int ini) { return matuli_ini(ini); }
파일위치형 pk_lseek(int ini,파일위치형 거리,int 기준) { return qinirli_ini(ini,거리,기준); }
int pk_unlink(const char *aqqut) { return sanirvalli_ini_Iliniku_atiq(aqqut); }
int pk_ftruncate(int ini,파일위치형 anininga) { return attiqsimaniit_ini_takininga(ini,anininga); }
int pk_fsync(int ini) { return 파일저장확정(ini); }
int pk_size(int ini) { return ini_anininga(ini); }
