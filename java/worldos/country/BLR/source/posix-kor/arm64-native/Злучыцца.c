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

static int result(int значэнне) {
    if (значэнне < 0) { 오류번호 = -значэнне; return -1; }
    return значэнне;
}
static int path_set(const char *ШЛЯХ) {
    if (!ШЛЯХ) return result(-14);
    size_t даўжыня_значэнне = 0;
    while (даўжыня_значэнне < 64 && ШЛЯХ[даўжыня_значэнне]) даўжыня_значэнне++;
    if (result(jfs_path_start((int32_t)даўжыня_значэнне)) < 0) return -1;
    for (size_t ніжні_індэкс_значэнне = 0; ніжні_індэкс_значэнне < даўжыня_значэнне; ніжні_індэкс_значэнне++)
        if (result(jfs_path_byte(ніжні_індэкс_значэнне, (unsigned char)ШЛЯХ[ніжні_індэкс_значэнне])) < 0) return -1;
    return 0;
}
int адкрыць_файл(const char *ШЛЯХ, int адкрыць_Налады, ...) {
    // 현재 파일에는 дазволы 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(ШЛЯХ) < 0) return -1;
    return result(jfs_open(адкрыць_Налады));
}
입출력결과형 파일자료읽기(int fd, void *дадзеныя, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!дадзеныя && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *p = дадзеныя;
    size_t done = 0;
    while (done < count) {
        int значэнне = jfs_read(fd);
        if (значэнне < 0) return done ? (입출력결과형)done : result(значэнне);
        if (значэнне == 256) break;
        p[done++] = значэнне;
    }
    return done;
}
입출력결과형 напісаць_файл_дадзеныя(int fd, const void *дадзеныя, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!дадзеныя && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *p = дадзеныя;
    size_t done = 0;
    while (done < count) {
        int значэнне = jfs_write(fd, p[done]);
        if (значэнне < 0) return done ? (입출력결과형)done : result(значэнне);
        done++;
    }
    return done;
}
int закрыць_файл(int fd) { return result(jfs_close(fd)); }
файл_Зрух_друкаваць шукаць_файл(int fd, файл_Зрух_друкаваць Зрух_значэнне, int origin) {
    if (Зрух_значэнне < -16384 || Зрух_значэнне > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)Зрух_значэнне, origin));
}
int выдаліць_файл_увядзенне_імя(const char *ШЛЯХ) { return path_set(ШЛЯХ) < 0 ? -1 : result(jfs_unlink()); }
int набор_файл_даўжыня(int fd, файл_Зрух_друкаваць Памер) {
    if (Памер < 0 || Памер > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Памер));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 Несапраўдна 응답하지 않는다.
}
int файл_памер(int fd) { return result(jfs_size(fd)); }

/* Файл 함수도 독립된 한국어 функцыя_значэнне 심볼로 제공한다. */
int pk_open(const char *ШЛЯХ,int спосаб_рэжым,...) { return адкрыць_файл(ШЛЯХ,спосаб_рэжым); }
입출력결과형 pk_read(int Файл,void *дадзеныя,size_t 개수) { return 파일자료읽기(Файл,дадзеныя,개수); }
입출력결과형 pk_write(int Файл,const void *дадзеныя,size_t 개수) { return напісаць_файл_дадзеныя(Файл,дадзеныя,개수); }
int pk_close(int Файл) { return закрыць_файл(Файл); }
файл_Зрух_друкаваць pk_lseek(int Файл,файл_Зрух_друкаваць дыстанцыя,int 기준) { return шукаць_файл(Файл,дыстанцыя,기준); }
int pk_unlink(const char *ШЛЯХ) { return выдаліць_файл_увядзенне_імя(ШЛЯХ); }
int pk_ftruncate(int Файл,файл_Зрух_друкаваць Памер) { return набор_файл_даўжыня(Файл,Памер); }
int pk_fsync(int Файл) { return 파일저장확정(Файл); }
int pk_size(int Файл) { return файл_памер(Файл); }
