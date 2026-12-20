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
    if (VALUE < 0) { tõrke_number = -VALUE; return -1; }
    return VALUE;
}
static int saadaTeeTuumale(const char *RADA) {
    if (!RADA) return result(-14);
    size_t length = 0;
    while (length < 64 && RADA[length]) length++;
    if (result(jfs_path_start((int32_t)length)) < 0) return -1;
    for (size_t allindeks_VALUE = 0; allindeks_VALUE < length; allindeks_VALUE++)
        if (result(jfs_path_byte(allindeks_VALUE, (unsigned char)RADA[allindeks_VALUE])) < 0) return -1;
    return 0;
}
int avama_Fail(const char *RADA, int avama_Sätted, ...) {
    // tähtaja_piires_kaup 파일에는 õigused 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (saadaTeeTuumale(RADA) < 0) return -1;
    return result(jfs_open(avama_Sätted));
}
입출력결과형 파일자료읽기(int fd, void *andmed, size_t bait_COUNT) {
    if (bait_COUNT > INTPTR_MAX) return result(-22);
    if (!andmed && bait_COUNT) return result(-14);
    if (!bait_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *andmed_ametikoht = andmed;
    size_t Lõpetatud_COUNT = 0;
    while (Lõpetatud_COUNT < bait_COUNT) {
        int VALUE = jfs_read(fd);
        if (VALUE < 0) return Lõpetatud_COUNT ? (입출력결과형)Lõpetatud_COUNT : result(VALUE);
        if (VALUE == 256) break;
        andmed_ametikoht[Lõpetatud_COUNT++] = VALUE;
    }
    return Lõpetatud_COUNT;
}
입출력결과형 kirjutamine_Fail_andmed(int fd, const void *andmed, size_t bait_COUNT) {
    if (bait_COUNT > INTPTR_MAX) return result(-22);
    if (!andmed && bait_COUNT) return result(-14);
    if (!bait_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *andmed_ametikoht = andmed;
    size_t Lõpetatud_COUNT = 0;
    while (Lõpetatud_COUNT < bait_COUNT) {
        int VALUE = jfs_write(fd, andmed_ametikoht[Lõpetatud_COUNT]);
        if (VALUE < 0) return Lõpetatud_COUNT ? (입출력결과형)Lõpetatud_COUNT : result(VALUE);
        Lõpetatud_COUNT++;
    }
    return Lõpetatud_COUNT;
}
int Sule_Fail(int fd) { return result(jfs_close(fd)); }
Fail_nihe_TYPE otsima_Fail(int fd, Fail_nihe_TYPE nihe_VALUE, int origin) {
    if (nihe_VALUE < -16384 || nihe_VALUE > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)nihe_VALUE, origin));
}
int eemaldama_Fail_kirje_nimetus(const char *RADA) { return saadaTeeTuumale(RADA) < 0 ? -1 : result(jfs_unlink()); }
int 파일길이정하기(int fd, Fail_nihe_TYPE Suurus) {
    if (Suurus < 0 || Suurus > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Suurus));
}
int kinnitamine_failisalvestusruum(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSE_VALUE 응답하지 않는다.
}
int faili_maht(int fd) { return result(jfs_size(fd)); }

/* Fail 함수도 독립된 Eesti FUNCTION_VALUE 심볼로 제공한다. */
int pk_open(const char *RADA,int meetod_MODE,...) { return avama_Fail(RADA,meetod_MODE); }
입출력결과형 pk_read(int Fail,void *andmed,size_t kaup_COUNT) { return 파일자료읽기(Fail,andmed,kaup_COUNT); }
입출력결과형 pk_write(int Fail,const void *andmed,size_t kaup_COUNT) { return kirjutamine_Fail_andmed(Fail,andmed,kaup_COUNT); }
int pk_close(int Fail) { return Sule_Fail(Fail); }
Fail_nihe_TYPE pk_lseek(int Fail,Fail_nihe_TYPE kaugus,int Project_juur) { return otsima_Fail(Fail,kaugus,Project_juur); }
int pk_unlink(const char *RADA) { return eemaldama_Fail_kirje_nimetus(RADA); }
int pk_ftruncate(int Fail,Fail_nihe_TYPE Suurus) { return 파일길이정하기(Fail,Suurus); }
int pk_fsync(int Fail) { return kinnitamine_failisalvestusruum(Fail); }
int pk_size(int Fail) { return faili_maht(Fail); }
