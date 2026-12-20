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
    if (मान < 0) { त्रुटि_संख्या = -मान; return -1; }
    return मान;
}
static int कर्नेलकोपथभेजें(const char *पथ) {
    if (!पथ) return result(-14);
    size_t length = 0;
    while (length < 64 && पथ[length]) length++;
    if (result(jfs_path_start((int32_t)length)) < 0) return -1;
    for (size_t सबस्क्रिप्ट_मान = 0; सबस्क्रिप्ट_मान < length; सबस्क्रिप्ट_मान++)
        if (result(jfs_path_byte(सबस्क्रिप्ट_मान, (unsigned char)पथ[सबस्क्रिप्ट_मान])) < 0) return -1;
    return 0;
}
int जारी_फ़ाइल(const char *पथ, int जारी_सेटिंग, ...) {
    // अद्यतित_आइटम 파일에는 अनुमतियाँ 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (कर्नेलकोपथभेजें(पथ) < 0) return -1;
    return result(jfs_open(जारी_सेटिंग));
}
입출력결과형 पढें_फ़ाइल_डेटा(int fd, void *आँकड़े, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!आँकड़े && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *डेटा_पद = आँकड़े;
    size_t done = 0;
    while (done < count) {
        int मान = jfs_read(fd);
        if (मान < 0) return done ? (입출력결과형)done : result(मान);
        if (मान == 256) break;
        डेटा_पद[done++] = मान;
    }
    return done;
}
입출력결과형 लिखना_फ़ाइल_डेटा(int fd, const void *आँकड़े, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!आँकड़े && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *डेटा_पद = आँकड़े;
    size_t done = 0;
    while (done < count) {
        int मान = jfs_write(fd, डेटा_पद[done]);
        if (मान < 0) return done ? (입출력결과형)done : result(मान);
        done++;
    }
    return done;
}
int बंद_फ़ाइल(int fd) { return result(jfs_close(fd)); }
फ़ाइल_ऑफ़सेट_लिखें खोजें_फ़ाइल(int fd, फ़ाइल_ऑफ़सेट_लिखें ऑफ़सेट_मान, int origin) {
    if (ऑफ़सेट_मान < -16384 || ऑफ़सेट_मान > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)ऑफ़सेट_मान, origin));
}
int निकालें_फ़ाइल_एन्ट्री_नाम(const char *पथ) { return कर्नेलकोपथभेजें(पथ) < 0 ? -1 : result(jfs_unlink()); }
int 파일길이정하기(int fd, फ़ाइल_ऑफ़सेट_लिखें आकार) {
    if (आकार < 0 || आकार > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)आकार));
}
int कमिट_फ़ाइल_संग्रहण(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 गलत 응답하지 않는다.
}
int फ़ाइल_आकार(int fd) { return result(jfs_size(fd)); }

/* संचिका 함수도 독립된 हिंदी फ़ंक्_शन_मान 심볼로 제공한다. */
int pk_open(const char *पथ,int विधि_मोड,...) { return जारी_फ़ाइल(पथ,विधि_मोड); }
입출력결과형 pk_read(int संचिका,void *आँकड़े,size_t 개수) { return पढें_फ़ाइल_डेटा(संचिका,आँकड़े,개수); }
입출력결과형 pk_write(int संचिका,const void *आँकड़े,size_t 개수) { return लिखना_फ़ाइल_डेटा(संचिका,आँकड़े,개수); }
int pk_close(int संचिका) { return बंद_फ़ाइल(संचिका); }
फ़ाइल_ऑफ़सेट_लिखें pk_lseek(int संचिका,फ़ाइल_ऑफ़सेट_लिखें दूरी,int प्रोजेक्ट_करें_मूल) { return खोजें_फ़ाइल(संचिका,दूरी,प्रोजेक्ट_करें_मूल); }
int pk_unlink(const char *पथ) { return निकालें_फ़ाइल_एन्ट्री_नाम(पथ); }
int pk_ftruncate(int संचिका,फ़ाइल_ऑफ़सेट_लिखें आकार) { return 파일길이정하기(संचिका,आकार); }
int pk_fsync(int संचिका) { return कमिट_फ़ाइल_संग्रहण(संचिका); }
int pk_size(int संचिका) { return फ़ाइल_आकार(संचिका); }
