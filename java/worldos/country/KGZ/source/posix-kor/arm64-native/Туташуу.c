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

static int result(int маани) {
    if (маани < 0) { 오류번호 = -маани; return -1; }
    return маани;
}
static int path_set(const char *ЖОЛ) {
    if (!ЖОЛ) return result(-14);
    size_t узундук_маани = 0;
    while (узундук_маани < 64 && ЖОЛ[узундук_маани]) узундук_маани++;
    if (result(jfs_path_start((int32_t)узундук_маани)) < 0) return -1;
    for (size_t астынкы_индекс_маани = 0; астынкы_индекс_маани < узундук_маани; астынкы_индекс_маани++)
        if (result(jfs_path_byte(астынкы_индекс_маани, (unsigned char)ЖОЛ[астынкы_индекс_маани])) < 0) return -1;
    return 0;
}
int ачуу_файл(const char *ЖОЛ, int ачуу_Орнотуулар, ...) {
    // 현재 파일에는 уруксаттар 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(ЖОЛ) < 0) return -1;
    return result(jfs_open(ачуу_Орнотуулар));
}
입출력결과형 파일자료읽기(int fd, void *берилмелер, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!берилмелер && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *p = берилмелер;
    size_t done = 0;
    while (done < count) {
        int маани = jfs_read(fd);
        if (маани < 0) return done ? (입출력결과형)done : result(маани);
        if (маани == 256) break;
        p[done++] = маани;
    }
    return done;
}
입출력결과형 жазуу_файл_берилмелер(int fd, const void *берилмелер, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!берилмелер && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *p = берилмелер;
    size_t done = 0;
    while (done < count) {
        int маани = jfs_write(fd, p[done]);
        if (маани < 0) return done ? (입출력결과형)done : result(маани);
        done++;
    }
    return done;
}
int жабуу_файл(int fd) { return result(jfs_close(fd)); }
файл_Жылбышуу_түрү издөө_файл(int fd, файл_Жылбышуу_түрү Жылбышуу_маани, int origin) {
    if (Жылбышуу_маани < -16384 || Жылбышуу_маани > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)Жылбышуу_маани, origin));
}
int алып_салуу_файл_киргизме_жазуу_аты(const char *ЖОЛ) { return path_set(ЖОЛ) < 0 ? -1 : result(jfs_unlink()); }
int топ_файл_узундук(int fd, файл_Жылбышуу_түрү Өлчөмү) {
    if (Өлчөмү < 0 || Өлчөмү > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Өлчөмү));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 Калп 응답하지 않는다.
}
int файл_көлөм(int fd) { return result(jfs_size(fd)); }

/* Файл 함수도 독립된 한국어 функция_маани 심볼로 제공한다. */
int pk_open(const char *ЖОЛ,int ыкма_режим,...) { return ачуу_файл(ЖОЛ,ыкма_режим); }
입출력결과형 pk_read(int Файл,void *берилмелер,size_t 개수) { return 파일자료읽기(Файл,берилмелер,개수); }
입출력결과형 pk_write(int Файл,const void *берилмелер,size_t 개수) { return жазуу_файл_берилмелер(Файл,берилмелер,개수); }
int pk_close(int Файл) { return жабуу_файл(Файл); }
файл_Жылбышуу_түрү pk_lseek(int Файл,файл_Жылбышуу_түрү аралык,int 기준) { return издөө_файл(Файл,аралык,기준); }
int pk_unlink(const char *ЖОЛ) { return алып_салуу_файл_киргизме_жазуу_аты(ЖОЛ); }
int pk_ftruncate(int Файл,файл_Жылбышуу_түрү Өлчөмү) { return топ_файл_узундук(Файл,Өлчөмү); }
int pk_fsync(int Файл) { return 파일저장확정(Файл); }
int pk_size(int Файл) { return файл_көлөм(Файл); }
