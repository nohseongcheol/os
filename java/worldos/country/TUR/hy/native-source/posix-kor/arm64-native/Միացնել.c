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

static int result(int արժեք) {
    if (արժեք < 0) { 오류번호 = -արժեք; return -1; }
    return արժեք;
}
static int ուղինՓոխանցելՄիջուկին(const char *Ճանապարհ) {
    if (!Ճանապարհ) return result(-14);
    size_t տեւողություն_արժեք = 0;
    while (տեւողություն_արժեք < 64 && Ճանապարհ[տեւողություն_արժեք]) տեւողություն_արժեք++;
    if (result(jfs_path_start((int32_t)տեւողություն_արժեք)) < 0) return -1;
    for (size_t վարգիր_արժեք = 0; վարգիր_արժեք < տեւողություն_արժեք; վարգիր_արժեք++)
        if (result(jfs_path_byte(վարգիր_արժեք, (unsigned char)Ճանապարհ[վարգիր_արժեք])) < 0) return -1;
    return 0;
}
int բացել_նիշք(const char *Ճանապարհ, int բացել_Կարգավորումներ, ...) {
    // 현재 파일에는 թույլտվություններ 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (ուղինՓոխանցելՄիջուկին(Ճանապարհ) < 0) return -1;
    return result(jfs_open(բացել_Կարգավորումներ));
}
입출력결과형 파일자료읽기(int fd, void *տվյալ, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!տվյալ && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *տվյալ_դիրք = տվյալ;
    size_t done = 0;
    while (done < count) {
        int արժեք = jfs_read(fd);
        if (արժեք < 0) return done ? (입출력결과형)done : result(արժեք);
        if (արժեք == 256) break;
        տվյալ_դիրք[done++] = արժեք;
    }
    return done;
}
입출력결과형 գրել_նիշք_տվյալ(int fd, const void *տվյալ, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!տվյալ && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *տվյալ_դիրք = տվյալ;
    size_t done = 0;
    while (done < count) {
        int արժեք = jfs_write(fd, տվյալ_դիրք[done]);
        if (արժեք < 0) return done ? (입출력결과형)done : result(արժեք);
        done++;
    }
    return done;
}
int փակել_նիշք(int fd) { return result(jfs_close(fd)); }
նիշք_Տեղաշարժում_մուտքագրել որոնել_նիշք(int fd, նիշք_Տեղաշարժում_մուտքագրել Տեղաշարժում_արժեք, int origin) {
    if (Տեղաշարժում_արժեք < -16384 || Տեղաշարժում_արժեք > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)Տեղաշարժում_արժեք, origin));
}
int հեռացնել_նիշք_մուտքագրում_անուն(const char *Ճանապարհ) { return ուղինՓոխանցելՄիջուկին(Ճանապարհ) < 0 ? -1 : result(jfs_unlink()); }
int կազմ_նիշք_տեւողություն(int fd, նիշք_Տեղաշարժում_մուտքագրել Չափս) {
    if (Չափս < 0 || Չափս > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Չափս));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 Կեղծ 응답하지 않는다.
}
int նիշք_չափափոխել(int fd) { return result(jfs_size(fd)); }

/* Ֆայլ 함수도 독립된 한국어 ՖՈՒՆԿՑԻԱ_արժեք 심볼로 제공한다. */
int pk_open(const char *Ճանապարհ,int եղանակ_կերպ,...) { return բացել_նիշք(Ճանապարհ,եղանակ_կերպ); }
입출력결과형 pk_read(int Ֆայլ,void *տվյալ,size_t 개수) { return 파일자료읽기(Ֆայլ,տվյալ,개수); }
입출력결과형 pk_write(int Ֆայլ,const void *տվյալ,size_t 개수) { return գրել_նիշք_տվյալ(Ֆայլ,տվյալ,개수); }
int pk_close(int Ֆայլ) { return փակել_նիշք(Ֆայլ); }
նիշք_Տեղաշարժում_մուտքագրել pk_lseek(int Ֆայլ,նիշք_Տեղաշարժում_մուտքագրել հեռավորություն,int արձակել_արմատ) { return որոնել_նիշք(Ֆայլ,հեռավորություն,արձակել_արմատ); }
int pk_unlink(const char *Ճանապարհ) { return հեռացնել_նիշք_մուտքագրում_անուն(Ճանապարհ); }
int pk_ftruncate(int Ֆայլ,նիշք_Տեղաշարժում_մուտքագրել Չափս) { return կազմ_նիշք_տեւողություն(Ֆայլ,Չափս); }
int pk_fsync(int Ֆայլ) { return 파일저장확정(Ֆայլ); }
int pk_size(int Ֆայլ) { return նիշք_չափափոխել(Ֆայլ); }
