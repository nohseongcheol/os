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

static int result(int मान) {
    if (मान < 0) { 오류번호 = -मान; return -1; }
    return मान;
}
static int कर्नेलमामार्गपठाउनुहोस्(const char *मार्ग) {
    if (!मार्ग) return result(-14);
    size_t लम्बाइ_मान = 0;
    while (लम्बाइ_मान < 64 && मार्ग[लम्बाइ_मान]) लम्बाइ_मान++;
    if (result(jfs_path_start((int32_t)लम्बाइ_मान)) < 0) return -1;
    for (size_t सबस्क्रिप्ट_मान = 0; सबस्क्रिप्ट_मान < लम्बाइ_मान; सबस्क्रिप्ट_मान++)
        if (result(jfs_path_byte(सबस्क्रिप्ट_मान, (unsigned char)मार्ग[सबस्क्रिप्ट_मान])) < 0) return -1;
    return 0;
}
int सिर्जना_फाइल(const char *मार्ग, int सिर्जना_सेटिङहरू, ...) {
    // 현재 파일에는 अनुमतिहरू 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (कर्नेलमामार्गपठाउनुहोस्(मार्ग) < 0) return -1;
    return result(jfs_open(सिर्जना_सेटिङहरू));
}
입출력결과형 파일자료읽기(int fd, void *लगत, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!लगत && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *लगत_राख्नुहोस् = लगत;
    size_t done = 0;
    while (done < count) {
        int मान = jfs_read(fd);
        if (मान < 0) return done ? (입출력결과형)done : result(मान);
        if (मान == 256) break;
        लगत_राख्नुहोस्[done++] = मान;
    }
    return done;
}
입출력결과형 लेख्नुहोस्_फाइल_लगत(int fd, const void *लगत, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!लगत && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *लगत_राख्नुहोस् = लगत;
    size_t done = 0;
    while (done < count) {
        int मान = jfs_write(fd, लगत_राख्नुहोस्[done]);
        if (मान < 0) return done ? (입출력결과형)done : result(मान);
        done++;
    }
    return done;
}
int बन्द_गर्नुहोस्_फाइल(int fd) { return result(jfs_close(fd)); }
फाइल_अफसेट_प्रकार खोज्नुहोस्_फाइल(int fd, फाइल_अफसेट_प्रकार अफसेट_मान, int origin) {
    if (अफसेट_मान < -16384 || अफसेट_मान > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)अफसेट_मान, origin));
}
int हटाउनुहोस्_फाइल_प्रविष्टि_नाम(const char *मार्ग) { return कर्नेलमामार्गपठाउनुहोस्(मार्ग) < 0 ? -1 : result(jfs_unlink()); }
int सेट_फाइल_लम्बाइ(int fd, फाइल_अफसेट_प्रकार आकार) {
    if (आकार < 0 || आकार > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)आकार));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 गलत 응답하지 않는다.
}
int फाइल_साइज(int fd) { return result(jfs_size(fd)); }

/* फाइल 함수도 독립된 नेपाली प्रकार्य_मान 심볼로 제공한다. */
int pk_open(const char *मार्ग,int तरिका_मोड,...) { return सिर्जना_फाइल(मार्ग,तरिका_मोड); }
입출력결과형 pk_read(int फाइल,void *लगत,size_t 개수) { return 파일자료읽기(फाइल,लगत,개수); }
입출력결과형 pk_write(int फाइल,const void *लगत,size_t 개수) { return लेख्नुहोस्_फाइल_लगत(फाइल,लगत,개수); }
int pk_close(int फाइल) { return बन्द_गर्नुहोस्_फाइल(फाइल); }
फाइल_अफसेट_प्रकार pk_lseek(int फाइल,फाइल_अफसेट_प्रकार 거리,int परियोजना_रूट) { return खोज्नुहोस्_फाइल(फाइल,거리,परियोजना_रूट); }
int pk_unlink(const char *मार्ग) { return हटाउनुहोस्_फाइल_प्रविष्टि_नाम(मार्ग); }
int pk_ftruncate(int फाइल,फाइल_अफसेट_प्रकार आकार) { return सेट_फाइल_लम्बाइ(फाइल,आकार); }
int pk_fsync(int फाइल) { return 파일저장확정(फाइल); }
int pk_size(int फाइल) { return फाइल_साइज(फाइल); }
