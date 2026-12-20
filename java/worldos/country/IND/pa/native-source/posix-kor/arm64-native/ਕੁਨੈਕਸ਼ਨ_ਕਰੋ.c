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

static int result(int ਕੀਮਤ) {
    if (ਕੀਮਤ < 0) { 오류번호 = -ਕੀਮਤ; return -1; }
    return ਕੀਮਤ;
}
static int path_set(const char *ਮਾਰਗ) {
    if (!ਮਾਰਗ) return result(-14);
    size_t ਲੰਬਾਈ_ਕੀਮਤ = 0;
    while (ਲੰਬਾਈ_ਕੀਮਤ < 64 && ਮਾਰਗ[ਲੰਬਾਈ_ਕੀਮਤ]) ਲੰਬਾਈ_ਕੀਮਤ++;
    if (result(jfs_path_start((int32_t)ਲੰਬਾਈ_ਕੀਮਤ)) < 0) return -1;
    for (size_t ਉਪਲਿਪੀ_ਕੀਮਤ = 0; ਉਪਲਿਪੀ_ਕੀਮਤ < ਲੰਬਾਈ_ਕੀਮਤ; ਉਪਲਿਪੀ_ਕੀਮਤ++)
        if (result(jfs_path_byte(ਉਪਲਿਪੀ_ਕੀਮਤ, (unsigned char)ਮਾਰਗ[ਉਪਲਿਪੀ_ਕੀਮਤ])) < 0) return -1;
    return 0;
}
int ਖੋਲੋ_ਲਿਖਤ_ਪੱਤਰ(const char *ਮਾਰਗ, int ਖੋਲੋ_ਸੈਟਿੰਗਾਂ, ...) {
    // 현재 파일에는 ਆਗਿਆਵਾਂ 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(ਮਾਰਗ) < 0) return -1;
    return result(jfs_open(ਖੋਲੋ_ਸੈਟਿੰਗਾਂ));
}
입출력결과형 파일자료읽기(int fd, void *ਸਮੱਗਰੀ, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!ਸਮੱਗਰੀ && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *ਸਮੱਗਰੀ_ਸਥਿਤੀ_ਬਦਲੋ = ਸਮੱਗਰੀ;
    size_t done = 0;
    while (done < count) {
        int ਕੀਮਤ = jfs_read(fd);
        if (ਕੀਮਤ < 0) return done ? (입출력결과형)done : result(ਕੀਮਤ);
        if (ਕੀਮਤ == 256) break;
        ਸਮੱਗਰੀ_ਸਥਿਤੀ_ਬਦਲੋ[done++] = ਕੀਮਤ;
    }
    return done;
}
입출력결과형 ਲਿੱਖੋ_ਲਿਖਤ_ਪੱਤਰ_ਸਮੱਗਰੀ(int fd, const void *ਸਮੱਗਰੀ, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!ਸਮੱਗਰੀ && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *ਸਮੱਗਰੀ_ਸਥਿਤੀ_ਬਦਲੋ = ਸਮੱਗਰੀ;
    size_t done = 0;
    while (done < count) {
        int ਕੀਮਤ = jfs_write(fd, ਸਮੱਗਰੀ_ਸਥਿਤੀ_ਬਦਲੋ[done]);
        if (ਕੀਮਤ < 0) return done ? (입출력결과형)done : result(ਕੀਮਤ);
        done++;
    }
    return done;
}
int ਬੰਦ_ਕਰੋ_ਲਿਖਤ_ਪੱਤਰ(int fd) { return result(jfs_close(fd)); }
ਲਿਖਤ_ਪੱਤਰ_ਔਫਸੈਟ_ਟਾਈਪ_ਕਰੋ ਸੀਕ_ਲਿਖਤ_ਪੱਤਰ(int fd, ਲਿਖਤ_ਪੱਤਰ_ਔਫਸੈਟ_ਟਾਈਪ_ਕਰੋ ਔਫਸੈਟ_ਕੀਮਤ, int origin) {
    if (ਔਫਸੈਟ_ਕੀਮਤ < -16384 || ਔਫਸੈਟ_ਕੀਮਤ > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)ਔਫਸੈਟ_ਕੀਮਤ, origin));
}
int ਹਟਾਉਣਾ_ਲਿਖਤ_ਪੱਤਰ_ਦਾਖਲਾ_ਨਾਮ(const char *ਮਾਰਗ) { return path_set(ਮਾਰਗ) < 0 ? -1 : result(jfs_unlink()); }
int ਸੈਟ_ਲਿਖਤ_ਪੱਤਰ_ਲੰਬਾਈ(int fd, ਲਿਖਤ_ਪੱਤਰ_ਔਫਸੈਟ_ਟਾਈਪ_ਕਰੋ ਆਕਾਰ) {
    if (ਆਕਾਰ < 0 || ਆਕਾਰ > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)ਆਕਾਰ));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 거짓 응답하지 않는다.
}
int ਲਿਖਤ_ਪੱਤਰ_ਆਕਾਰ(int fd) { return result(jfs_size(fd)); }

/* ਫਾਇਲ 함수도 독립된 ਪੰਜਾਬੀ ਫੰਗਸ਼ਨ_ਕੀਮਤ 심볼로 제공한다. */
int pk_open(const char *ਮਾਰਗ,int ਮੈਥਡ_ਮੋਡ,...) { return ਖੋਲੋ_ਲਿਖਤ_ਪੱਤਰ(ਮਾਰਗ,ਮੈਥਡ_ਮੋਡ); }
입출력결과형 pk_read(int ਫਾਇਲ,void *ਸਮੱਗਰੀ,size_t 개수) { return 파일자료읽기(ਫਾਇਲ,ਸਮੱਗਰੀ,개수); }
입출력결과형 pk_write(int ਫਾਇਲ,const void *ਸਮੱਗਰੀ,size_t 개수) { return ਲਿੱਖੋ_ਲਿਖਤ_ਪੱਤਰ_ਸਮੱਗਰੀ(ਫਾਇਲ,ਸਮੱਗਰੀ,개수); }
int pk_close(int ਫਾਇਲ) { return ਬੰਦ_ਕਰੋ_ਲਿਖਤ_ਪੱਤਰ(ਫਾਇਲ); }
ਲਿਖਤ_ਪੱਤਰ_ਔਫਸੈਟ_ਟਾਈਪ_ਕਰੋ pk_lseek(int ਫਾਇਲ,ਲਿਖਤ_ਪੱਤਰ_ਔਫਸੈਟ_ਟਾਈਪ_ਕਰੋ 거리,int ਪ੍ਰੋਜੈਕਟ_ਰੂਟ) { return ਸੀਕ_ਲਿਖਤ_ਪੱਤਰ(ਫਾਇਲ,거리,ਪ੍ਰੋਜੈਕਟ_ਰੂਟ); }
int pk_unlink(const char *ਮਾਰਗ) { return ਹਟਾਉਣਾ_ਲਿਖਤ_ਪੱਤਰ_ਦਾਖਲਾ_ਨਾਮ(ਮਾਰਗ); }
int pk_ftruncate(int ਫਾਇਲ,ਲਿਖਤ_ਪੱਤਰ_ਔਫਸੈਟ_ਟਾਈਪ_ਕਰੋ ਆਕਾਰ) { return ਸੈਟ_ਲਿਖਤ_ਪੱਤਰ_ਲੰਬਾਈ(ਫਾਇਲ,ਆਕਾਰ); }
int pk_fsync(int ਫਾਇਲ) { return 파일저장확정(ਫਾਇਲ); }
int pk_size(int ਫਾਇਲ) { return ਲਿਖਤ_ਪੱਤਰ_ਆਕਾਰ(ਫਾਇਲ); }
