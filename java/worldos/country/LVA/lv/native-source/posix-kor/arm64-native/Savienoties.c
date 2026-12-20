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

static int result(int VALUE) {
    if (VALUE < 0) { kļūdas_numurs = -VALUE; return -1; }
    return VALUE;
}
static int nosūtītCeļuKodolam(const char *CEĻŠ) {
    if (!CEĻŠ) return result(-14);
    size_t length = 0;
    while (length < 64 && CEĻŠ[length]) length++;
    if (result(jfs_path_start((int32_t)length)) < 0) return -1;
    for (size_t apakšraksts_VALUE = 0; apakšraksts_VALUE < length; apakšraksts_VALUE++)
        if (result(jfs_path_byte(apakšraksts_VALUE, (unsigned char)CEĻŠ[apakšraksts_VALUE])) < 0) return -1;
    return 0;
}
int atvērt_Fails(const char *CEĻŠ, int atvērt_Iestatījumi, ...) {
    // pašreizējais_krājums 파일에는 atļaujas 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (nosūtītCeļuKodolam(CEĻŠ) < 0) return -1;
    return result(jfs_open(atvērt_Iestatījumi));
}
입출력결과형 파일자료읽기(int fd, void *dati, size_t byte_COUNT) {
    if (byte_COUNT > INTPTR_MAX) return result(-22);
    if (!dati && byte_COUNT) return result(-14);
    if (!byte_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *dati_amats = dati;
    size_t Pabeigti_COUNT = 0;
    while (Pabeigti_COUNT < byte_COUNT) {
        int VALUE = jfs_read(fd);
        if (VALUE < 0) return Pabeigti_COUNT ? (입출력결과형)Pabeigti_COUNT : result(VALUE);
        if (VALUE == 256) break;
        dati_amats[Pabeigti_COUNT++] = VALUE;
    }
    return Pabeigti_COUNT;
}
입출력결과형 rakstīšana_Fails_dati(int fd, const void *dati, size_t byte_COUNT) {
    if (byte_COUNT > INTPTR_MAX) return result(-22);
    if (!dati && byte_COUNT) return result(-14);
    if (!byte_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *dati_amats = dati;
    size_t Pabeigti_COUNT = 0;
    while (Pabeigti_COUNT < byte_COUNT) {
        int VALUE = jfs_write(fd, dati_amats[Pabeigti_COUNT]);
        if (VALUE < 0) return Pabeigti_COUNT ? (입출력결과형)Pabeigti_COUNT : result(VALUE);
        Pabeigti_COUNT++;
    }
    return Pabeigti_COUNT;
}
int Aizvērt_Fails(int fd) { return result(jfs_close(fd)); }
Fails_Nobīde_TYPE meklēt_Fails(int fd, Fails_Nobīde_TYPE Nobīde_VALUE, int origin) {
    if (Nobīde_VALUE < -16384 || Nobīde_VALUE > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)Nobīde_VALUE, origin));
}
int noņemt_Fails_ievade_nosaukums(const char *CEĻŠ) { return nosūtītCeļuKodolam(CEĻŠ) < 0 ? -1 : result(jfs_unlink()); }
int 파일길이정하기(int fd, Fails_Nobīde_TYPE Izmērs) {
    if (Izmērs < 0 || Izmērs > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Izmērs));
}
int izpilde_failu_krātuve(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSE_VALUE 응답하지 않는다.
}
int faila_lielums(int fd) { return result(jfs_size(fd)); }

/* Fails 함수도 독립된 Latviešu FUNCTION_VALUE 심볼로 제공한다. */
int pk_open(const char *CEĻŠ,int metode_MODE,...) { return atvērt_Fails(CEĻŠ,metode_MODE); }
입출력결과형 pk_read(int Fails,void *dati,size_t krājums_COUNT) { return 파일자료읽기(Fails,dati,krājums_COUNT); }
입출력결과형 pk_write(int Fails,const void *dati,size_t krājums_COUNT) { return rakstīšana_Fails_dati(Fails,dati,krājums_COUNT); }
int pk_close(int Fails) { return Aizvērt_Fails(Fails); }
Fails_Nobīde_TYPE pk_lseek(int Fails,Fails_Nobīde_TYPE atstatums,int Project_sakne) { return meklēt_Fails(Fails,atstatums,Project_sakne); }
int pk_unlink(const char *CEĻŠ) { return noņemt_Fails_ievade_nosaukums(CEĻŠ); }
int pk_ftruncate(int Fails,Fails_Nobīde_TYPE Izmērs) { return 파일길이정하기(Fails,Izmērs); }
int pk_fsync(int Fails) { return izpilde_failu_krātuve(Fails); }
int pk_size(int Fails) { return faila_lielums(Fails); }
