#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int जारी_फ़ाइल(const char *फ़ाइल_एन्ट्री_नाम, int जारी_सेटिंग, ...);
int बनाएँ_फ़ाइल(const char *फ़ाइल_एन्ट्री_नाम, mode_t 허가);
ssize_t पढें_फ़ाइल_डेटा(int 파일서술자, void *आँकड़े, size_t 바이트수);
ssize_t लिखना_फ़ाइल_डेटा(int 파일서술자, const void *आँकड़े, size_t 바이트수);
int बंद_फ़ाइल(int 파일서술자);
off_t खोजें_फ़ाइल(int 파일서술자, off_t ऑफ़सेट_मान, int प्रोजेक्ट_करें_मूल);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int निकालें_फ़ाइल_एन्ट्री_नाम(const char *फ़ाइल_एन्ट्री_नाम);
int 파일길이정하기(int 파일서술자, off_t 바이트수);
int कमिट_फ़ाइल_संग्रहण(int 파일서술자);
int पढें_फ़ाइल_स्थिति(int 파일서술자, struct stat *अवस्था_मान);
int 파일서술자제어(int 파일서술자, int आदेश, ...);
#ifdef __cplusplus
}
#endif
#define केवल_पढ़ने_के_लिए_मान O_RDONLY
#define सिर्फ_लिखे_मान O_WRONLY
#define पठन_लेखन O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define कम_करें_सामग्री O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define अद्यतित_मूल SEEK_CUR
#define 끝기준 SEEK_END
#define फ़ाइल_स्थिति stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t फ़ाइल_ऑफ़सेट_लिखें;
#endif
