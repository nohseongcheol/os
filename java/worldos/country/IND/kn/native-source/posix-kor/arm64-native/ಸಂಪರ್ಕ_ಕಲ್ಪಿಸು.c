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

static int result(int ಮೌಲ್ಯ) {
    if (ಮೌಲ್ಯ < 0) { 오류번호 = -ಮೌಲ್ಯ; return -1; }
    return ಮೌಲ್ಯ;
}
static int path_set(const char *ಮಾರ್ಗ) {
    if (!ಮಾರ್ಗ) return result(-14);
    size_t ಉದ್ದ_ಮೌಲ್ಯ = 0;
    while (ಉದ್ದ_ಮೌಲ್ಯ < 64 && ಮಾರ್ಗ[ಉದ್ದ_ಮೌಲ್ಯ]) ಉದ್ದ_ಮೌಲ್ಯ++;
    if (result(jfs_path_start((int32_t)ಉದ್ದ_ಮೌಲ್ಯ)) < 0) return -1;
    for (size_t ಉಪಲಿಪಿ_ಮೌಲ್ಯ = 0; ಉಪಲಿಪಿ_ಮೌಲ್ಯ < ಉದ್ದ_ಮೌಲ್ಯ; ಉಪಲಿಪಿ_ಮೌಲ್ಯ++)
        if (result(jfs_path_byte(ಉಪಲಿಪಿ_ಮೌಲ್ಯ, (unsigned char)ಮಾರ್ಗ[ಉಪಲಿಪಿ_ಮೌಲ್ಯ])) < 0) return -1;
    return 0;
}
int ರಚಿಸು_ಫೈಲ್(const char *ಮಾರ್ಗ, int ರಚಿಸು_ಸೆಟ್ಟಿಂಗ್ಸ್, ...) {
    // 현재 파일에는 ಅನುಮತಿಗಳು 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(ಮಾರ್ಗ) < 0) return -1;
    return result(jfs_open(ರಚಿಸು_ಸೆಟ್ಟಿಂಗ್ಸ್));
}
입출력결과형 파일자료읽기(int fd, void *ಡೇಟಾ, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!ಡೇಟಾ && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *ಡೇಟಾ_ಹುದ್ದೆ = ಡೇಟಾ;
    size_t done = 0;
    while (done < count) {
        int ಮೌಲ್ಯ = jfs_read(fd);
        if (ಮೌಲ್ಯ < 0) return done ? (입출력결과형)done : result(ಮೌಲ್ಯ);
        if (ಮೌಲ್ಯ == 256) break;
        ಡೇಟಾ_ಹುದ್ದೆ[done++] = ಮೌಲ್ಯ;
    }
    return done;
}
입출력결과형 ಬರೆ_ಫೈಲ್_ಡೇಟಾ(int fd, const void *ಡೇಟಾ, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!ಡೇಟಾ && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *ಡೇಟಾ_ಹುದ್ದೆ = ಡೇಟಾ;
    size_t done = 0;
    while (done < count) {
        int ಮೌಲ್ಯ = jfs_write(fd, ಡೇಟಾ_ಹುದ್ದೆ[done]);
        if (ಮೌಲ್ಯ < 0) return done ? (입출력결과형)done : result(ಮೌಲ್ಯ);
        done++;
    }
    return done;
}
int ಮುಚ್ಚು_ಫೈಲ್(int fd) { return result(jfs_close(fd)); }
ಫೈಲ್_ಆಫ್_ಸೆಟ್_ಪ್ರಕಾರ ಸೀಕ್_ಫೈಲ್(int fd, ಫೈಲ್_ಆಫ್_ಸೆಟ್_ಪ್ರಕಾರ ಆಫ್_ಸೆಟ್_ಮೌಲ್ಯ, int origin) {
    if (ಆಫ್_ಸೆಟ್_ಮೌಲ್ಯ < -16384 || ಆಫ್_ಸೆಟ್_ಮೌಲ್ಯ > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)ಆಫ್_ಸೆಟ್_ಮೌಲ್ಯ, origin));
}
int ತೆಗೆ_ಫೈಲ್_ನಮೂದು_ಹೆಸರು(const char *ಮಾರ್ಗ) { return path_set(ಮಾರ್ಗ) < 0 ? -1 : result(jfs_unlink()); }
int ಸೆಟ್_ಫೈಲ್_ಉದ್ದ(int fd, ಫೈಲ್_ಆಫ್_ಸೆಟ್_ಪ್ರಕಾರ ಗಾತ್ರ) {
    if (ಗಾತ್ರ < 0 || ಗಾತ್ರ > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)ಗಾತ್ರ));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 ಅಸತ್ಯ 응답하지 않는다.
}
int ಫೈಲ್_ಗಾತ್ರಿಸು(int fd) { return result(jfs_size(fd)); }

/* ಕಡತ 함수도 독립된 ಕನ್ನಡ ಕಾರ್ಯ_ಮೌಲ್ಯ 심볼로 제공한다. */
int pk_open(const char *ಮಾರ್ಗ,int ವಿಧಾನ_ಮೋಡ್,...) { return ರಚಿಸು_ಫೈಲ್(ಮಾರ್ಗ,ವಿಧಾನ_ಮೋಡ್); }
입출력결과형 pk_read(int ಕಡತ,void *ಡೇಟಾ,size_t 개수) { return 파일자료읽기(ಕಡತ,ಡೇಟಾ,개수); }
입출력결과형 pk_write(int ಕಡತ,const void *ಡೇಟಾ,size_t 개수) { return ಬರೆ_ಫೈಲ್_ಡೇಟಾ(ಕಡತ,ಡೇಟಾ,개수); }
int pk_close(int ಕಡತ) { return ಮುಚ್ಚು_ಫೈಲ್(ಕಡತ); }
ಫೈಲ್_ಆಫ್_ಸೆಟ್_ಪ್ರಕಾರ pk_lseek(int ಕಡತ,ಫೈಲ್_ಆಫ್_ಸೆಟ್_ಪ್ರಕಾರ 거리,int ಬಿಂಬಿಸು_ಮೂಲ) { return ಸೀಕ್_ಫೈಲ್(ಕಡತ,거리,ಬಿಂಬಿಸು_ಮೂಲ); }
int pk_unlink(const char *ಮಾರ್ಗ) { return ತೆಗೆ_ಫೈಲ್_ನಮೂದು_ಹೆಸರು(ಮಾರ್ಗ); }
int pk_ftruncate(int ಕಡತ,ಫೈಲ್_ಆಫ್_ಸೆಟ್_ಪ್ರಕಾರ ಗಾತ್ರ) { return ಸೆಟ್_ಫೈಲ್_ಉದ್ದ(ಕಡತ,ಗಾತ್ರ); }
int pk_fsync(int ಕಡತ) { return 파일저장확정(ಕಡತ); }
int pk_size(int ಕಡತ) { return ಫೈಲ್_ಗಾತ್ರಿಸು(ಕಡತ); }
