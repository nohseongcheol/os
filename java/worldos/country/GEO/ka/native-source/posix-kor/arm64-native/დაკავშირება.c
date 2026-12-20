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

static int result(int მნიშვნელობა) {
    if (მნიშვნელობა < 0) { 오류번호 = -მნიშვნელობა; return -1; }
    return მნიშვნელობა;
}
static int ბირთვისთვის_ბილიკის_გადაცემა(const char *გეზი) {
    if (!გეზი) return result(-14);
    size_t სიგრძე_მნიშვნელობა = 0;
    while (სიგრძე_მნიშვნელობა < 64 && გეზი[სიგრძე_მნიშვნელობა]) სიგრძე_მნიშვნელობა++;
    if (result(jfs_path_start((int32_t)სიგრძე_მნიშვნელობა)) < 0) return -1;
    for (size_t ქვედა_ინდექსი_მნიშვნელობა = 0; ქვედა_ინდექსი_მნიშვნელობა < სიგრძე_მნიშვნელობა; ქვედა_ინდექსი_მნიშვნელობა++)
        if (result(jfs_path_byte(ქვედა_ინდექსი_მნიშვნელობა, (unsigned char)გეზი[ქვედა_ინდექსი_მნიშვნელობა])) < 0) return -1;
    return 0;
}
int გახსნა_ფაილი(const char *გეზი, int გახსნა_პარამეტრები, ...) {
    // 현재 파일에는 უფლებები 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (ბირთვისთვის_ბილიკის_გადაცემა(გეზი) < 0) return -1;
    return result(jfs_open(გახსნა_პარამეტრები));
}
입출력결과형 파일자료읽기(int fd, void *მონაცემები, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!მონაცემები && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *მონაცემები_პოზიცია = მონაცემები;
    size_t done = 0;
    while (done < count) {
        int მნიშვნელობა = jfs_read(fd);
        if (მნიშვნელობა < 0) return done ? (입출력결과형)done : result(მნიშვნელობა);
        if (მნიშვნელობა == 256) break;
        მონაცემები_პოზიცია[done++] = მნიშვნელობა;
    }
    return done;
}
입출력결과형 ჩაწერა_ფაილი_მონაცემები(int fd, const void *მონაცემები, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!მონაცემები && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *მონაცემები_პოზიცია = მონაცემები;
    size_t done = 0;
    while (done < count) {
        int მნიშვნელობა = jfs_write(fd, მონაცემები_პოზიცია[done]);
        if (მნიშვნელობა < 0) return done ? (입출력결과형)done : result(მნიშვნელობა);
        done++;
    }
    return done;
}
int დახურვა_ფაილი(int fd) { return result(jfs_close(fd)); }
ფაილი_ოფსეტი_აკრეფა ძებნა_ფაილი(int fd, ფაილი_ოფსეტი_აკრეფა ოფსეტი_მნიშვნელობა, int origin) {
    if (ოფსეტი_მნიშვნელობა < -16384 || ოფსეტი_მნიშვნელობა > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)ოფსეტი_მნიშვნელობა, origin));
}
int ამოშლა_ფაილი_შენატანი_სახელი(const char *გეზი) { return ბირთვისთვის_ბილიკის_გადაცემა(გეზი) < 0 ? -1 : result(jfs_unlink()); }
int ნაკრები_ფაილი_სიგრძე(int fd, ფაილი_ოფსეტი_აკრეფა ზომა) {
    if (ზომა < 0 || ზომა > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)ზომა));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 ცრუ 응답하지 않는다.
}
int ფაილი_ზომის_შეცვლა(int fd) { return result(jfs_size(fd)); }

/* ფაილი 함수도 독립된 한국어 ფუნქცია_მნიშვნელობა 심볼로 제공한다. */
int pk_open(const char *გეზი,int მეთოდი_რეჟიმი,...) { return გახსნა_ფაილი(გეზი,მეთოდი_რეჟიმი); }
입출력결과형 pk_read(int ფაილი,void *მონაცემები,size_t 개수) { return 파일자료읽기(ფაილი,მონაცემები,개수); }
입출력결과형 pk_write(int ფაილი,const void *მონაცემები,size_t 개수) { return ჩაწერა_ფაილი_მონაცემები(ფაილი,მონაცემები,개수); }
int pk_close(int ფაილი) { return დახურვა_ფაილი(ფაილი); }
ფაილი_ოფსეტი_აკრეფა pk_lseek(int ფაილი,ფაილი_ოფსეტი_აკრეფა დაშორება,int პროეცირება_ფესვი) { return ძებნა_ფაილი(ფაილი,დაშორება,პროეცირება_ფესვი); }
int pk_unlink(const char *გეზი) { return ამოშლა_ფაილი_შენატანი_სახელი(გეზი); }
int pk_ftruncate(int ფაილი,ფაილი_ოფსეტი_აკრეფა ზომა) { return ნაკრები_ფაილი_სიგრძე(ფაილი,ზომა); }
int pk_fsync(int ფაილი) { return 파일저장확정(ფაილი); }
int pk_size(int ფაილი) { return ფაილი_ზომის_შეცვლა(ფაილი); }
