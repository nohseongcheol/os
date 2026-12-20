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
    if (VALUE < 0) { 오류번호 = -VALUE; return -1; }
    return VALUE;
}
static int path_set(const char *Cığır) {
    if (!Cığır) return result(-14);
    size_t uzunluq_VALUE = 0;
    while (uzunluq_VALUE < 64 && Cığır[uzunluq_VALUE]) uzunluq_VALUE++;
    if (result(jfs_path_start((int32_t)uzunluq_VALUE)) < 0) return -1;
    for (size_t aşağı_indeks_VALUE = 0; aşağı_indeks_VALUE < uzunluq_VALUE; aşağı_indeks_VALUE++)
        if (result(jfs_path_byte(aşağı_indeks_VALUE, (unsigned char)Cığır[aşağı_indeks_VALUE])) < 0) return -1;
    return 0;
}
int açmaq_fayl(const char *Cığır, int açmaq_Parametrlər, ...) {
    // 현재 파일에는 icazələr 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(Cığır) < 0) return -1;
    return result(jfs_open(açmaq_Parametrlər));
}
입출력결과형 파일자료읽기(int fd, void *verilənlər, size_t bayt_COUNT) {
    if (bayt_COUNT > INTPTR_MAX) return result(-22);
    if (!verilənlər && bayt_COUNT) return result(-14);
    if (!bayt_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *verilənlər_yerinə_qoymaq = verilənlər;
    size_t done = 0;
    while (done < bayt_COUNT) {
        int VALUE = jfs_read(fd);
        if (VALUE < 0) return done ? (입출력결과형)done : result(VALUE);
        if (VALUE == 256) break;
        verilənlər_yerinə_qoymaq[done++] = VALUE;
    }
    return done;
}
입출력결과형 yazmaq_fayl_verilənlər(int fd, const void *verilənlər, size_t bayt_COUNT) {
    if (bayt_COUNT > INTPTR_MAX) return result(-22);
    if (!verilənlər && bayt_COUNT) return result(-14);
    if (!bayt_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *verilənlər_yerinə_qoymaq = verilənlər;
    size_t done = 0;
    while (done < bayt_COUNT) {
        int VALUE = jfs_write(fd, verilənlər_yerinə_qoymaq[done]);
        if (VALUE < 0) return done ? (입출력결과형)done : result(VALUE);
        done++;
    }
    return done;
}
int bağlamaq_fayl(int fd) { return result(jfs_close(fd)); }
fayl_OFFSET_TYPE axtarmaq_fayl(int fd, fayl_OFFSET_TYPE OFFSET_VALUE, int origin) {
    if (OFFSET_VALUE < -16384 || OFFSET_VALUE > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)OFFSET_VALUE, origin));
}
int silmək_fayl_daxiletmə_ad(const char *Cığır) { return path_set(Cığır) < 0 ? -1 : result(jfs_unlink()); }
int Dəst_fayl_uzunluq(int fd, fayl_OFFSET_TYPE Böyüklük) {
    if (Böyüklük < 0 || Böyüklük > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Böyüklük));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSE_VALUE 응답하지 않는다.
}
int fayl_ölçünü_dəyişmək(int fd) { return result(jfs_size(fd)); }

/* FAYL 함수도 독립된 한국어 FUNCTION_VALUE 심볼로 제공한다. */
int pk_open(const char *Cığır,int metod_MODE,...) { return açmaq_fayl(Cığır,metod_MODE); }
입출력결과형 pk_read(int FAYL,void *verilənlər,size_t element_COUNT) { return 파일자료읽기(FAYL,verilənlər,element_COUNT); }
입출력결과형 pk_write(int FAYL,const void *verilənlər,size_t element_COUNT) { return yazmaq_fayl_verilənlər(FAYL,verilənlər,element_COUNT); }
int pk_close(int FAYL) { return bağlamaq_fayl(FAYL); }
fayl_OFFSET_TYPE pk_lseek(int FAYL,fayl_OFFSET_TYPE ara,int Project_kök) { return axtarmaq_fayl(FAYL,ara,Project_kök); }
int pk_unlink(const char *Cığır) { return silmək_fayl_daxiletmə_ad(Cığır); }
int pk_ftruncate(int FAYL,fayl_OFFSET_TYPE Böyüklük) { return Dəst_fayl_uzunluq(FAYL,Böyüklük); }
int pk_fsync(int FAYL) { return 파일저장확정(FAYL); }
int pk_size(int FAYL) { return fayl_ölçünü_dəyişmək(FAYL); }
