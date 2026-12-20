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

static int result(int вриједност) {
    if (вриједност < 0) { број_грешке = -вриједност; return -1; }
    return вриједност;
}
static int path_set(const char *ПУТАЊА) {
    if (!ПУТАЊА) return result(-14);
    size_t дужина_вриједност = 0;
    while (дужина_вриједност < 64 && ПУТАЊА[дужина_вриједност]) дужина_вриједност++;
    if (result(jfs_path_start((int32_t)дужина_вриједност)) < 0) return -1;
    for (size_t субскрипт_вриједност = 0; субскрипт_вриједност < дужина_вриједност; субскрипт_вриједност++)
        if (result(jfs_path_byte(субскрипт_вриједност, (unsigned char)ПУТАЊА[субскрипт_вриједност])) < 0) return -1;
    return 0;
}
int креирати_фајл(const char *ПУТАЊА, int креирати_Поставке, ...) {
    // актуелно_ставка 파일에는 дозволе 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(ПУТАЊА) < 0) return -1;
    return result(jfs_open(креирати_Поставке));
}
입출력결과형 파일자료읽기(int fd, void *подаци, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!подаци && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *подаци_позиција = подаци;
    size_t done = 0;
    while (done < count) {
        int вриједност = jfs_read(fd);
        if (вриједност < 0) return done ? (입출력결과형)done : result(вриједност);
        if (вриједност == 256) break;
        подаци_позиција[done++] = вриједност;
    }
    return done;
}
입출력결과형 писати_фајл_подаци(int fd, const void *подаци, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!подаци && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *подаци_позиција = подаци;
    size_t done = 0;
    while (done < count) {
        int вриједност = jfs_write(fd, подаци_позиција[done]);
        if (вриједност < 0) return done ? (입출력결과형)done : result(вриједност);
        done++;
    }
    return done;
}
int затварање_фајл(int fd) { return result(jfs_close(fd)); }
фајл_Помак_тип тражити_фајл(int fd, фајл_Помак_тип Помак_вриједност, int origin) {
    if (Помак_вриједност < -16384 || Помак_вриједност > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)Помак_вриједност, origin));
}
int уклонити_фајл_унос_име(const char *ПУТАЊА) { return path_set(ПУТАЊА) < 0 ? -1 : result(jfs_unlink()); }
int скуп_фајл_дужина(int fd, фајл_Помак_тип Величина) {
    if (Величина < 0 || Величина > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Величина));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 Нетачно 응답하지 않는다.
}
int фајл_подесити_величину(int fd) { return result(jfs_size(fd)); }

/* Датотека 함수도 독립된 한국어 функција_вриједност 심볼로 제공한다. */
int pk_open(const char *ПУТАЊА,int метода_мод,...) { return креирати_фајл(ПУТАЊА,метода_мод); }
입출력결과형 pk_read(int Датотека,void *подаци,size_t 개수) { return 파일자료읽기(Датотека,подаци,개수); }
입출력결과형 pk_write(int Датотека,const void *подаци,size_t 개수) { return писати_фајл_подаци(Датотека,подаци,개수); }
int pk_close(int Датотека) { return затварање_фајл(Датотека); }
фајл_Помак_тип pk_lseek(int Датотека,фајл_Помак_тип даљина,int пројектовати_корен) { return тражити_фајл(Датотека,даљина,пројектовати_корен); }
int pk_unlink(const char *ПУТАЊА) { return уклонити_фајл_унос_име(ПУТАЊА); }
int pk_ftruncate(int Датотека,фајл_Помак_тип Величина) { return скуп_фајл_дужина(Датотека,Величина); }
int pk_fsync(int Датотека) { return 파일저장확정(Датотека); }
int pk_size(int Датотека) { return фајл_подесити_величину(Датотека); }
