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
    if (VALUE < 0) { klaidos_numeris = -VALUE; return -1; }
    return VALUE;
}
static int perduotiKeliąBranduoliui(const char *KELIAS) {
    if (!KELIAS) return result(-14);
    size_t length = 0;
    while (length < 64 && KELIAS[length]) length++;
    if (result(jfs_path_start((int32_t)length)) < 0) return -1;
    for (size_t apatinis_indeksas_VALUE = 0; apatinis_indeksas_VALUE < length; apatinis_indeksas_VALUE++)
        if (result(jfs_path_byte(apatinis_indeksas_VALUE, (unsigned char)KELIAS[apatinis_indeksas_VALUE])) < 0) return -1;
    return 0;
}
int kurti_Failas(const char *KELIAS, int kurti_Parametrai, ...) {
    // dabartinis_prekė 파일에는 teisės 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (perduotiKeliąBranduoliui(KELIAS) < 0) return -1;
    return result(jfs_open(kurti_Parametrai));
}
입출력결과형 파일자료읽기(int fd, void *duomenys, size_t baitas_COUNT) {
    if (baitas_COUNT > INTPTR_MAX) return result(-22);
    if (!duomenys && baitas_COUNT) return result(-14);
    if (!baitas_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *duomenys_padėtis = duomenys;
    size_t baigta_COUNT = 0;
    while (baigta_COUNT < baitas_COUNT) {
        int VALUE = jfs_read(fd);
        if (VALUE < 0) return baigta_COUNT ? (입출력결과형)baigta_COUNT : result(VALUE);
        if (VALUE == 256) break;
        duomenys_padėtis[baigta_COUNT++] = VALUE;
    }
    return baigta_COUNT;
}
입출력결과형 rašymas_Failas_duomenys(int fd, const void *duomenys, size_t baitas_COUNT) {
    if (baitas_COUNT > INTPTR_MAX) return result(-22);
    if (!duomenys && baitas_COUNT) return result(-14);
    if (!baitas_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *duomenys_padėtis = duomenys;
    size_t baigta_COUNT = 0;
    while (baigta_COUNT < baitas_COUNT) {
        int VALUE = jfs_write(fd, duomenys_padėtis[baigta_COUNT]);
        if (VALUE < 0) return baigta_COUNT ? (입출력결과형)baigta_COUNT : result(VALUE);
        baigta_COUNT++;
    }
    return baigta_COUNT;
}
int Uždaryti_Failas(int fd) { return result(jfs_close(fd)); }
Failas_OFFSET_TYPE ieškoti_Failas(int fd, Failas_OFFSET_TYPE OFFSET_VALUE, int origin) {
    if (OFFSET_VALUE < -16384 || OFFSET_VALUE > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)OFFSET_VALUE, origin));
}
int pašalinti_Failas_įrašas_pavadinimas(const char *KELIAS) { return perduotiKeliąBranduoliui(KELIAS) < 0 ? -1 : result(jfs_unlink()); }
int 파일길이정하기(int fd, Failas_OFFSET_TYPE Dydis) {
    if (Dydis < 0 || Dydis > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Dydis));
}
int vykdymas_failų_saugykla(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSE_VALUE 응답하지 않는다.
}
int failo_dydis(int fd) { return result(jfs_size(fd)); }

/* Failas 함수도 독립된 Lietuvių FUNCTION_VALUE 심볼로 제공한다. */
int pk_open(const char *KELIAS,int metodas_MODE,...) { return kurti_Failas(KELIAS,metodas_MODE); }
입출력결과형 pk_read(int Failas,void *duomenys,size_t prekė_COUNT) { return 파일자료읽기(Failas,duomenys,prekė_COUNT); }
입출력결과형 pk_write(int Failas,const void *duomenys,size_t prekė_COUNT) { return rašymas_Failas_duomenys(Failas,duomenys,prekė_COUNT); }
int pk_close(int Failas) { return Uždaryti_Failas(Failas); }
Failas_OFFSET_TYPE pk_lseek(int Failas,Failas_OFFSET_TYPE distancija,int Project_šaknis) { return ieškoti_Failas(Failas,distancija,Project_šaknis); }
int pk_unlink(const char *KELIAS) { return pašalinti_Failas_įrašas_pavadinimas(KELIAS); }
int pk_ftruncate(int Failas,Failas_OFFSET_TYPE Dydis) { return 파일길이정하기(Failas,Dydis); }
int pk_fsync(int Failas) { return vykdymas_failų_saugykla(Failas); }
int pk_size(int Failas) { return failo_dydis(Failas); }
