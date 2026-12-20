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

static int result(int మూల్యం) {
    if (మూల్యం < 0) { 오류번호 = -మూల్యం; return -1; }
    return మూల్యం;
}
static int కెర్నల్కుమార్గాన్నిపంపు(const char *పాత్) {
    if (!పాత్) return result(-14);
    size_t పొడవు_మూల్యం = 0;
    while (పొడవు_మూల్యం < 64 && పాత్[పొడవు_మూల్యం]) పొడవు_మూల్యం++;
    if (result(jfs_path_start((int32_t)పొడవు_మూల్యం)) < 0) return -1;
    for (size_t ఉపలిపి_మూల్యం = 0; ఉపలిపి_మూల్యం < పొడవు_మూల్యం; ఉపలిపి_మూల్యం++)
        if (result(jfs_path_byte(ఉపలిపి_మూల్యం, (unsigned char)పాత్[ఉపలిపి_మూల్యం])) < 0) return -1;
    return 0;
}
int తెరువు_ఫైలు(const char *పాత్, int తెరువు_సెట్టింగ్_లు, ...) {
    // 현재 파일에는 అనుమతులు 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (కెర్నల్కుమార్గాన్నిపంపు(పాత్) < 0) return -1;
    return result(jfs_open(తెరువు_సెట్టింగ్_లు));
}
입출력결과형 파일자료읽기(int fd, void *డేటా, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!డేటా && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *డేటా_స్థాయి = డేటా;
    size_t done = 0;
    while (done < count) {
        int మూల్యం = jfs_read(fd);
        if (మూల్యం < 0) return done ? (입출력결과형)done : result(మూల్యం);
        if (మూల్యం == 256) break;
        డేటా_స్థాయి[done++] = మూల్యం;
    }
    return done;
}
입출력결과형 వ్రాయి_ఫైలు_డేటా(int fd, const void *డేటా, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!డేటా && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *డేటా_స్థాయి = డేటా;
    size_t done = 0;
    while (done < count) {
        int మూల్యం = jfs_write(fd, డేటా_స్థాయి[done]);
        if (మూల్యం < 0) return done ? (입출력결과형)done : result(మూల్యం);
        done++;
    }
    return done;
}
int మూసివేయి_ఫైలు(int fd) { return result(jfs_close(fd)); }
ఫైలు_ఆఫ్_సెట్_టైప్_చేయండి శోధించు_ఫైలు(int fd, ఫైలు_ఆఫ్_సెట్_టైప్_చేయండి ఆఫ్_సెట్_మూల్యం, int origin) {
    if (ఆఫ్_సెట్_మూల్యం < -16384 || ఆఫ్_సెట్_మూల్యం > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)ఆఫ్_సెట్_మూల్యం, origin));
}
int తీసివెయ్యి_ఫైలు_ప్రవేశం_పేరు(const char *పాత్) { return కెర్నల్కుమార్గాన్నిపంపు(పాత్) < 0 ? -1 : result(jfs_unlink()); }
int సెట్_ఫైలు_పొడవు(int fd, ఫైలు_ఆఫ్_సెట్_టైప్_చేయండి పరిమాణం) {
    if (పరిమాణం < 0 || పరిమాణం > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)పరిమాణం));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 అబద్దము 응답하지 않는다.
}
int ఫైలు_పరిమాణం_మార్చు(int fd) { return result(jfs_size(fd)); }

/* దస్త్రం 함수도 독립된 한국어 కార్యం_మూల్యం 심볼로 제공한다. */
int pk_open(const char *పాత్,int విధానం_మోడ్_3f5e5497,...) { return తెరువు_ఫైలు(పాత్,విధానం_మోడ్_3f5e5497); }
입출력결과형 pk_read(int దస్త్రం,void *డేటా,size_t 개수) { return 파일자료읽기(దస్త్రం,డేటా,개수); }
입출력결과형 pk_write(int దస్త్రం,const void *డేటా,size_t 개수) { return వ్రాయి_ఫైలు_డేటా(దస్త్రం,డేటా,개수); }
int pk_close(int దస్త్రం) { return మూసివేయి_ఫైలు(దస్త్రం); }
ఫైలు_ఆఫ్_సెట్_టైప్_చేయండి pk_lseek(int దస్త్రం,ఫైలు_ఆఫ్_సెట్_టైప్_చేయండి ఎడ,int ప్రొజెక్ట్_మూలం) { return శోధించు_ఫైలు(దస్త్రం,ఎడ,ప్రొజెక్ట్_మూలం); }
int pk_unlink(const char *పాత్) { return తీసివెయ్యి_ఫైలు_ప్రవేశం_పేరు(పాత్); }
int pk_ftruncate(int దస్త్రం,ఫైలు_ఆఫ్_సెట్_టైప్_చేయండి పరిమాణం) { return సెట్_ఫైలు_పొడవు(దస్త్రం,పరిమాణం); }
int pk_fsync(int దస్త్రం) { return 파일저장확정(దస్త్రం); }
int pk_size(int దస్త్రం) { return ఫైలు_పరిమాణం_మార్చు(దస్త్రం); }
