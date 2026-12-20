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

static int result(int मोल) {
    if (मोल < 0) { 오류번호 = -मोल; return -1; }
    return मोल;
}
static int path_set(const char *पाथ) {
    if (!पाथ) return result(-14);
    size_t लांबाय_मोल = 0;
    while (लांबाय_मोल < 64 && पाथ[लांबाय_मोल]) लांबाय_मोल++;
    if (result(jfs_path_start((int32_t)लांबाय_मोल)) < 0) return -1;
    for (size_t सबस्क्रिप्ट_मोल = 0; सबस्क्रिप्ट_मोल < लांबाय_मोल; सबस्क्रिप्ट_मोल++)
        if (result(jfs_path_byte(सबस्क्रिप्ट_मोल, (unsigned char)पाथ[सबस्क्रिप्ट_मोल])) < 0) return -1;
    return 0;
}
int उगडचें_फायल(const char *पाथ, int उगडचें_मांडावळी, ...) {
    // 현재 파일에는 अनुमती 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(पाथ) < 0) return -1;
    return result(jfs_open(उगडचें_मांडावळी));
}
입출력결과형 파일자료읽기(int fd, void *डेटा, size_t बायट_COUNT) {
    if (बायट_COUNT > INTPTR_MAX) return result(-22);
    if (!डेटा && बायट_COUNT) return result(-14);
    if (!बायट_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *डेटा_स्थिती = डेटा;
    size_t done = 0;
    while (done < बायट_COUNT) {
        int मोल = jfs_read(fd);
        if (मोल < 0) return done ? (입출력결과형)done : result(मोल);
        if (मोल == 256) break;
        डेटा_स्थिती[done++] = मोल;
    }
    return done;
}
입출력결과형 बरोवचें_फायल_डेटा(int fd, const void *डेटा, size_t बायट_COUNT) {
    if (बायट_COUNT > INTPTR_MAX) return result(-22);
    if (!डेटा && बायट_COUNT) return result(-14);
    if (!बायट_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *डेटा_स्थिती = डेटा;
    size_t done = 0;
    while (done < बायट_COUNT) {
        int मोल = jfs_write(fd, डेटा_स्थिती[done]);
        if (मोल < 0) return done ? (입출력결과형)done : result(मोल);
        done++;
    }
    return done;
}
int शेवट_फायल(int fd) { return result(jfs_close(fd)); }
फायल_ऑफसॅट_TYPE सोद_फायल(int fd, फायल_ऑफसॅट_TYPE ऑफसॅट_मोल, int origin) {
    if (ऑफसॅट_मोल < -16384 || ऑफसॅट_मोल > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)ऑफसॅट_मोल, origin));
}
int काडचें_फायल_प्रवेश_नांव(const char *पाथ) { return path_set(पाथ) < 0 ? -1 : result(jfs_unlink()); }
int संच_फायल_लांबाय(int fd, फायल_ऑफसॅट_TYPE आवाठ) {
    if (आवाठ < 0 || आवाठ > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)आवाठ));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSE_मोल 응답하지 않는다.
}
int फायल_आवाठ(int fd) { return result(jfs_size(fd)); }

/* फायल 함수도 독립된 한국어 फंक्शन_मोल 심볼로 제공한다. */
int pk_open(const char *पाथ,int पद्दत_मोड,...) { return उगडचें_फायल(पाथ,पद्दत_मोड); }
입출력결과형 pk_read(int फायल,void *डेटा,size_t आयटम_COUNT) { return 파일자료읽기(फायल,डेटा,आयटम_COUNT); }
입출력결과형 pk_write(int फायल,const void *डेटा,size_t आयटम_COUNT) { return बरोवचें_फायल_डेटा(फायल,डेटा,आयटम_COUNT); }
int pk_close(int फायल) { return शेवट_फायल(फायल); }
फायल_ऑफसॅट_TYPE pk_lseek(int फायल,फायल_ऑफसॅट_TYPE 거리,int प्रॉजॅक्ट_रूट) { return सोद_फायल(फायल,거리,प्रॉजॅक्ट_रूट); }
int pk_unlink(const char *पाथ) { return काडचें_फायल_प्रवेश_नांव(पाथ); }
int pk_ftruncate(int फायल,फायल_ऑफसॅट_TYPE आवाठ) { return संच_फायल_लांबाय(फायल,आवाठ); }
int pk_fsync(int फायल) { return 파일저장확정(फायल); }
int pk_size(int फायल) { return फायल_आवाठ(फायल); }
