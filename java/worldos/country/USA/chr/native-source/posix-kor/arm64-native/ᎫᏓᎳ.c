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

static int result(int ᏧᎬᏩᎶᏗᏯ) {
    if (ᏧᎬᏩᎶᏗᏯ < 0) { 오류번호 = -ᏧᎬᏩᎶᏗᏯ; return -1; }
    return ᏧᎬᏩᎶᏗᏯ;
}
static int path_set(const char *ᎠᏍᏓᏩᏛᏍᏗ) {
    if (!ᎠᏍᏓᏩᏛᏍᏗ) return result(-14);
    size_t ᏱᎦᏅᎯᏓ_ᏧᎬᏩᎶᏗᏯ = 0;
    while (ᏱᎦᏅᎯᏓ_ᏧᎬᏩᎶᏗᏯ < 64 && ᎠᏍᏓᏩᏛᏍᏗ[ᏱᎦᏅᎯᏓ_ᏧᎬᏩᎶᏗᏯ]) ᏱᎦᏅᎯᏓ_ᏧᎬᏩᎶᏗᏯ++;
    if (result(jfs_path_start((int32_t)ᏱᎦᏅᎯᏓ_ᏧᎬᏩᎶᏗᏯ)) < 0) return -1;
    for (size_t ᎭᏫᏂᏗᏜ_ᏗᎪᏪᎵ_ᏧᎬᏩᎶᏗᏯ = 0; ᎭᏫᏂᏗᏜ_ᏗᎪᏪᎵ_ᏧᎬᏩᎶᏗᏯ < ᏱᎦᏅᎯᏓ_ᏧᎬᏩᎶᏗᏯ; ᎭᏫᏂᏗᏜ_ᏗᎪᏪᎵ_ᏧᎬᏩᎶᏗᏯ++)
        if (result(jfs_path_byte(ᎭᏫᏂᏗᏜ_ᏗᎪᏪᎵ_ᏧᎬᏩᎶᏗᏯ, (unsigned char)ᎠᏍᏓᏩᏛᏍᏗ[ᎭᏫᏂᏗᏜ_ᏗᎪᏪᎵ_ᏧᎬᏩᎶᏗᏯ])) < 0) return -1;
    return 0;
}
int ᎯᏍᏚᎢ_ᎠᏍᏆᏂᎪᏙᏗ(const char *ᎠᏍᏓᏩᏛᏍᏗ, int ᎯᏍᏚᎢ_ᏕᎦᎧᎲᎢ, ...) {
    // 현재 파일에는 ᏗᏓᎵᏍᎪᎸᏓᏁᎯ 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(ᎠᏍᏓᏩᏛᏍᏗ) < 0) return -1;
    return result(jfs_open(ᎯᏍᏚᎢ_ᏕᎦᎧᎲᎢ));
}
입출력결과형 파일자료읽기(int fd, void *ᎦᏟᏌᏅᎯ, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!ᎦᏟᏌᏅᎯ && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *p = ᎦᏟᏌᏅᎯ;
    size_t done = 0;
    while (done < count) {
        int ᏧᎬᏩᎶᏗᏯ = jfs_read(fd);
        if (ᏧᎬᏩᎶᏗᏯ < 0) return done ? (입출력결과형)done : result(ᏧᎬᏩᎶᏗᏯ);
        if (ᏧᎬᏩᎶᏗᏯ == 256) break;
        p[done++] = ᏧᎬᏩᎶᏗᏯ;
    }
    return done;
}
입출력결과형 ᎪᏪᎶᏗ_ᎠᏍᏆᏂᎪᏙᏗ_ᎦᏟᏌᏅᎯ(int fd, const void *ᎦᏟᏌᏅᎯ, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!ᎦᏟᏌᏅᎯ && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *p = ᎦᏟᏌᏅᎯ;
    size_t done = 0;
    while (done < count) {
        int ᏧᎬᏩᎶᏗᏯ = jfs_write(fd, p[done]);
        if (ᏧᎬᏩᎶᏗᏯ < 0) return done ? (입출력결과형)done : result(ᏧᎬᏩᎶᏗᏯ);
        done++;
    }
    return done;
}
int ᎯᏍᏚᎲᎦ_ᎠᏍᏆᏂᎪᏙᏗ(int fd) { return result(jfs_close(fd)); }
파일위치형 파일위치옮기기(int fd, 파일위치형 offset, int origin) {
    if (offset < -16384 || offset > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)offset, origin));
}
int ᎯᎲᎾ_ᎠᏍᏆᏂᎪᏙᏗ_Ꭵ_ᎧᏁᏉᎢᏍᏙᏗ_ᏚᏙᎥᎢ(const char *ᎠᏍᏓᏩᏛᏍᏗ) { return path_set(ᎠᏍᏓᏩᏛᏍᏗ) < 0 ? -1 : result(jfs_unlink()); }
int ᎦᎪᏗ_ᎠᏍᏆᏂᎪᏙᏗ_ᏱᎦᏅᎯᏓ(int fd, 파일위치형 ᎢᎩᏓ) {
    if (ᎢᎩᏓ < 0 || ᎢᎩᏓ > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)ᎢᎩᏓ));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 거짓 응답하지 않는다.
}
int ᎠᏍᏆᏂᎪᏙᏗ_ᎢᎩᏓ(int fd) { return result(jfs_size(fd)); }

/* ᎠᏍᏆᏂᎪᏙᏗ 함수도 독립된 한국어 ᏧᎸᏫᏍᏓᏁᏗᏱ_ᏧᎬᏩᎶᏗᏯ 심볼로 제공한다. */
int pk_open(const char *ᎠᏍᏓᏩᏛᏍᏗ,int method_ᎬᏙᏗ,...) { return ᎯᏍᏚᎢ_ᎠᏍᏆᏂᎪᏙᏗ(ᎠᏍᏓᏩᏛᏍᏗ,method_ᎬᏙᏗ); }
입출력결과형 pk_read(int ᎠᏍᏆᏂᎪᏙᏗ,void *ᎦᏟᏌᏅᎯ,size_t 개수) { return 파일자료읽기(ᎠᏍᏆᏂᎪᏙᏗ,ᎦᏟᏌᏅᎯ,개수); }
입출력결과형 pk_write(int ᎠᏍᏆᏂᎪᏙᏗ,const void *ᎦᏟᏌᏅᎯ,size_t 개수) { return ᎪᏪᎶᏗ_ᎠᏍᏆᏂᎪᏙᏗ_ᎦᏟᏌᏅᎯ(ᎠᏍᏆᏂᎪᏙᏗ,ᎦᏟᏌᏅᎯ,개수); }
int pk_close(int ᎠᏍᏆᏂᎪᏙᏗ) { return ᎯᏍᏚᎲᎦ_ᎠᏍᏆᏂᎪᏙᏗ(ᎠᏍᏆᏂᎪᏙᏗ); }
파일위치형 pk_lseek(int ᎠᏍᏆᏂᎪᏙᏗ,파일위치형 ᏀᎾ_ᎢᏴᎢ,int 기준) { return 파일위치옮기기(ᎠᏍᏆᏂᎪᏙᏗ,ᏀᎾ_ᎢᏴᎢ,기준); }
int pk_unlink(const char *ᎠᏍᏓᏩᏛᏍᏗ) { return ᎯᎲᎾ_ᎠᏍᏆᏂᎪᏙᏗ_Ꭵ_ᎧᏁᏉᎢᏍᏙᏗ_ᏚᏙᎥᎢ(ᎠᏍᏓᏩᏛᏍᏗ); }
int pk_ftruncate(int ᎠᏍᏆᏂᎪᏙᏗ,파일위치형 ᎢᎩᏓ) { return ᎦᎪᏗ_ᎠᏍᏆᏂᎪᏙᏗ_ᏱᎦᏅᎯᏓ(ᎠᏍᏆᏂᎪᏙᏗ,ᎢᎩᏓ); }
int pk_fsync(int ᎠᏍᏆᏂᎪᏙᏗ) { return 파일저장확정(ᎠᏍᏆᏂᎪᏙᏗ); }
int pk_size(int ᎠᏍᏆᏂᎪᏙᏗ) { return ᎠᏍᏆᏂᎪᏙᏗ_ᎢᎩᏓ(ᎠᏍᏆᏂᎪᏙᏗ); }
