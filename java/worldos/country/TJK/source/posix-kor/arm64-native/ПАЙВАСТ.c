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

static int result(int қимат) {
    if (қимат < 0) { 오류번호 = -қимат; return -1; }
    return қимат;
}
static int path_set(const char *масир) {
    if (!масир) return result(-14);
    size_t дарозӣ_қимат = 0;
    while (дарозӣ_қимат < 64 && масир[дарозӣ_қимат]) дарозӣ_қимат++;
    if (result(jfs_path_start((int32_t)дарозӣ_қимат)) < 0) return -1;
    for (size_t зернигошт_қимат = 0; зернигошт_қимат < дарозӣ_қимат; зернигошт_қимат++)
        if (result(jfs_path_byte(зернигошт_қимат, (unsigned char)масир[зернигошт_қимат])) < 0) return -1;
    return 0;
}
int кушодан_файл(const char *масир, int кушодан_Танзимот, ...) {
    // 현재 파일에는 иҷозаҳо 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(масир) < 0) return -1;
    return result(jfs_open(кушодан_Танзимот));
}
입출력결과형 파일자료읽기(int fd, void *иттилоот, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!иттилоот && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *p = иттилоот;
    size_t done = 0;
    while (done < count) {
        int қимат = jfs_read(fd);
        if (қимат < 0) return done ? (입출력결과형)done : result(қимат);
        if (қимат == 256) break;
        p[done++] = қимат;
    }
    return done;
}
입출력결과형 навиштан_файл_иттилоот(int fd, const void *иттилоот, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!иттилоот && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *p = иттилоот;
    size_t done = 0;
    while (done < count) {
        int қимат = jfs_write(fd, p[done]);
        if (қимат < 0) return done ? (입출력결과형)done : result(қимат);
        done++;
    }
    return done;
}
int пӯшидан_файл(int fd) { return result(jfs_close(fd)); }
файл_Интиқолшавӣ_навъ ҷустан_файл(int fd, файл_Интиқолшавӣ_навъ Интиқолшавӣ_қимат, int origin) {
    if (Интиқолшавӣ_қимат < -16384 || Интиқолшавӣ_қимат > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)Интиқолшавӣ_қимат, origin));
}
int тоза_кардан_файл_ворида_ном(const char *масир) { return path_set(масир) < 0 ? -1 : result(jfs_unlink()); }
int маҷмуъ_файл_дарозӣ(int fd, файл_Интиқолшавӣ_навъ андоза_кардан) {
    if (андоза_кардан < 0 || андоза_кардан > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)андоза_кардан));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 ҚАЛБАКӢ 응답하지 않는다.
}
int файл_андоза_кардан(int fd) { return result(jfs_size(fd)); }

/* Файл 함수도 독립된 한국어 функсия_қимат 심볼로 제공한다. */
int pk_open(const char *масир,int сабк_ҳолат,...) { return кушодан_файл(масир,сабк_ҳолат); }
입출력결과형 pk_read(int Файл,void *иттилоот,size_t 개수) { return 파일자료읽기(Файл,иттилоот,개수); }
입출력결과형 pk_write(int Файл,const void *иттилоот,size_t 개수) { return навиштан_файл_иттилоот(Файл,иттилоот,개수); }
int pk_close(int Файл) { return пӯшидан_файл(Файл); }
файл_Интиқолшавӣ_навъ pk_lseek(int Файл,файл_Интиқолшавӣ_навъ масофа,int 기준) { return ҷустан_файл(Файл,масофа,기준); }
int pk_unlink(const char *масир) { return тоза_кардан_файл_ворида_ном(масир); }
int pk_ftruncate(int Файл,файл_Интиқолшавӣ_навъ андоза_кардан) { return маҷмуъ_файл_дарозӣ(Файл,андоза_кардан); }
int pk_fsync(int Файл) { return 파일저장확정(Файл); }
int pk_size(int Файл) { return файл_андоза_кардан(Файл); }
