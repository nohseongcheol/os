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

static int result(int утга) {
    if (утга < 0) { 오류번호 = -утга; return -1; }
    return утга;
}
static int path_set(const char *ЗАМ) {
    if (!ЗАМ) return result(-14);
    size_t урт_утга = 0;
    while (урт_утга < 64 && ЗАМ[урт_утга]) урт_утга++;
    if (result(jfs_path_start((int32_t)урт_утга)) < 0) return -1;
    for (size_t мөрний_доод_индекс_утга = 0; мөрний_доод_индекс_утга < урт_утга; мөрний_доод_индекс_утга++)
        if (result(jfs_path_byte(мөрний_доод_индекс_утга, (unsigned char)ЗАМ[мөрний_доод_индекс_утга])) < 0) return -1;
    return 0;
}
int нээх_файл(const char *ЗАМ, int нээх_Тохиргоо, ...) {
    // 현재 파일에는 зөвшөөрөл 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(ЗАМ) < 0) return -1;
    return result(jfs_open(нээх_Тохиргоо));
}
입출력결과형 파일자료읽기(int fd, void *өгөгдөл, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!өгөгдөл && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *p = өгөгдөл;
    size_t done = 0;
    while (done < count) {
        int утга = jfs_read(fd);
        if (утга < 0) return done ? (입출력결과형)done : result(утга);
        if (утга == 256) break;
        p[done++] = утга;
    }
    return done;
}
입출력결과형 бичих_файл_өгөгдөл(int fd, const void *өгөгдөл, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!өгөгдөл && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *p = өгөгдөл;
    size_t done = 0;
    while (done < count) {
        int утга = jfs_write(fd, p[done]);
        if (утга < 0) return done ? (입출력결과형)done : result(утга);
        done++;
    }
    return done;
}
int хаах_файл(int fd) { return result(jfs_close(fd)); }
файл_Оффсет_бичих хайх_файл(int fd, файл_Оффсет_бичих Оффсет_утга, int origin) {
    if (Оффсет_утга < -16384 || Оффсет_утга > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)Оффсет_утга, origin));
}
int арилгах_файл_оролт_нэр(const char *ЗАМ) { return path_set(ЗАМ) < 0 ? -1 : result(jfs_unlink()); }
int багц_файл_урт(int fd, файл_Оффсет_бичих Хэмжээ) {
    if (Хэмжээ < 0 || Хэмжээ > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Хэмжээ));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 Худал 응답하지 않는다.
}
int файл_хэмжээ(int fd) { return result(jfs_size(fd)); }

/* Файл 함수도 독립된 Монгол ФУНКЦ_утга 심볼로 제공한다. */
int pk_open(const char *ЗАМ,int арга_горим,...) { return нээх_файл(ЗАМ,арга_горим); }
입출력결과형 pk_read(int Файл,void *өгөгдөл,size_t 개수) { return 파일자료읽기(Файл,өгөгдөл,개수); }
입출력결과형 pk_write(int Файл,const void *өгөгдөл,size_t 개수) { return бичих_файл_өгөгдөл(Файл,өгөгдөл,개수); }
int pk_close(int Файл) { return хаах_файл(Файл); }
файл_Оффсет_бичих pk_lseek(int Файл,файл_Оффсет_бичих зай,int 기준) { return хайх_файл(Файл,зай,기준); }
int pk_unlink(const char *ЗАМ) { return арилгах_файл_оролт_нэр(ЗАМ); }
int pk_ftruncate(int Файл,файл_Оффсет_бичих Хэмжээ) { return багц_файл_урт(Файл,Хэмжээ); }
int pk_fsync(int Файл) { return 파일저장확정(Файл); }
int pk_size(int Файл) { return файл_хэмжээ(Файл); }
