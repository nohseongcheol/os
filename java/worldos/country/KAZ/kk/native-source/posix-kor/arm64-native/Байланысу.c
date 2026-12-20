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

static int result(int мән) {
    if (мән < 0) { қате_нөмірі = -мән; return -1; }
    return мән;
}
static int path_set(const char *Жол_2) {
    if (!Жол_2) return result(-14);
    size_t ұзындық_мән = 0;
    while (ұзындық_мән < 64 && Жол_2[ұзындық_мән]) ұзындық_мән++;
    if (result(jfs_path_start((int32_t)ұзындық_мән)) < 0) return -1;
    for (size_t жоласты_мән = 0; жоласты_мән < ұзындық_мән; жоласты_мән++)
        if (result(jfs_path_byte(жоласты_мән, (unsigned char)Жол_2[жоласты_мән])) < 0) return -1;
    return 0;
}
int ашу_файл(const char *Жол_2, int ашу_Параметрлер, ...) {
    // ток_элемент 파일에는 рұқсаттар 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(Жол_2) < 0) return -1;
    return result(jfs_open(ашу_Параметрлер));
}
입출력결과형 파일자료읽기(int fd, void *деректер, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!деректер && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *деректер_лауазым = деректер;
    size_t done = 0;
    while (done < count) {
        int мән = jfs_read(fd);
        if (мән < 0) return done ? (입출력결과형)done : result(мән);
        if (мән == 256) break;
        деректер_лауазым[done++] = мән;
    }
    return done;
}
입출력결과형 жазу_файл_деректер(int fd, const void *деректер, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!деректер && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *деректер_лауазым = деректер;
    size_t done = 0;
    while (done < count) {
        int мән = jfs_write(fd, деректер_лауазым[done]);
        if (мән < 0) return done ? (입출력결과형)done : result(мән);
        done++;
    }
    return done;
}
int Жабу_файл(int fd) { return result(jfs_close(fd)); }
файл_жылжыту_Түрі іздеу_файл(int fd, файл_жылжыту_Түрі жылжыту_мән_450fc799, int origin) {
    if (жылжыту_мән_450fc799 < -16384 || жылжыту_мән_450fc799 > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)жылжыту_мән_450fc799, origin));
}
int жою_файл_енгізу_аты(const char *Жол_2) { return path_set(Жол_2) < 0 ? -1 : result(jfs_unlink()); }
int жинақ_файл_ұзындық(int fd, файл_жылжыту_Түрі Өлшемі) {
    if (Өлшемі < 0 || Өлшемі > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Өлшемі));
}
int бекіту_файл_сақтау_орны(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 Жалған 응답하지 않는다.
}
int файл_өлшемі(int fd) { return result(jfs_size(fd)); }

/* Файл 함수도 독립된 한국어 функция_мән 심볼로 제공한다. */
int pk_open(const char *Жол_2,int әдіс_режим,...) { return ашу_файл(Жол_2,әдіс_режим); }
입출력결과형 pk_read(int Файл,void *деректер,size_t 개수) { return 파일자료읽기(Файл,деректер,개수); }
입출력결과형 pk_write(int Файл,const void *деректер,size_t 개수) { return жазу_файл_деректер(Файл,деректер,개수); }
int pk_close(int Файл) { return Жабу_файл(Файл); }
файл_жылжыту_Түрі pk_lseek(int Файл,файл_жылжыту_Түрі арақашықтық,int жоба_түбір) { return іздеу_файл(Файл,арақашықтық,жоба_түбір); }
int pk_unlink(const char *Жол_2) { return жою_файл_енгізу_аты(Жол_2); }
int pk_ftruncate(int Файл,файл_жылжыту_Түрі Өлшемі) { return жинақ_файл_ұзындық(Файл,Өлшемі); }
int pk_fsync(int Файл) { return бекіту_файл_сақтау_орны(Файл); }
int pk_size(int Файл) { return файл_өлшемі(Файл); }
