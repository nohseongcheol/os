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

static int result(int മൂല്യം) {
    if (മൂല്യം < 0) { 오류번호 = -മൂല്യം; return -1; }
    return മൂല്യം;
}
static int path_set(const char *വഴി) {
    if (!വഴി) return result(-14);
    size_t ദൈര്_ഘ്യം_മൂല്യം = 0;
    while (ദൈര്_ഘ്യം_മൂല്യം < 64 && വഴി[ദൈര്_ഘ്യം_മൂല്യം]) ദൈര്_ഘ്യം_മൂല്യം++;
    if (result(jfs_path_start((int32_t)ദൈര്_ഘ്യം_മൂല്യം)) < 0) return -1;
    for (size_t സബ്സ്ക്രിപ്റ്റ്_മൂല്യം = 0; സബ്സ്ക്രിപ്റ്റ്_മൂല്യം < ദൈര്_ഘ്യം_മൂല്യം; സബ്സ്ക്രിപ്റ്റ്_മൂല്യം++)
        if (result(jfs_path_byte(സബ്സ്ക്രിപ്റ്റ്_മൂല്യം, (unsigned char)വഴി[സബ്സ്ക്രിപ്റ്റ്_മൂല്യം])) < 0) return -1;
    return 0;
}
int തുറക്കുക_ഫയല്(const char *വഴി, int തുറക്കുക_ക്രമീകരണം, ...) {
    // 현재 파일에는 അനുമതി 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(വഴി) < 0) return -1;
    return result(jfs_open(തുറക്കുക_ക്രമീകരണം));
}
입출력결과형 파일자료읽기(int fd, void *ഡാറ്റാ, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!ഡാറ്റാ && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *ഡാറ്റാ_പദവി = ഡാറ്റാ;
    size_t done = 0;
    while (done < count) {
        int മൂല്യം = jfs_read(fd);
        if (മൂല്യം < 0) return done ? (입출력결과형)done : result(മൂല്യം);
        if (മൂല്യം == 256) break;
        ഡാറ്റാ_പദവി[done++] = മൂല്യം;
    }
    return done;
}
입출력결과형 റൈറ്റ്_ചെയ്യുക_ഫയല്_ഡാറ്റാ(int fd, const void *ഡാറ്റാ, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!ഡാറ്റാ && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *ഡാറ്റാ_പദവി = ഡാറ്റാ;
    size_t done = 0;
    while (done < count) {
        int മൂല്യം = jfs_write(fd, ഡാറ്റാ_പദവി[done]);
        if (മൂല്യം < 0) return done ? (입출력결과형)done : result(മൂല്യം);
        done++;
    }
    return done;
}
int അടയ്ക്കുക_ഫയല്(int fd) { return result(jfs_close(fd)); }
ഫയല്_ഓഫ്_സെറ്റ്_ടൈപ്പ്_ചെയ്യുക തിരയുക_ഫയല്(int fd, ഫയല്_ഓഫ്_സെറ്റ്_ടൈപ്പ്_ചെയ്യുക ഓഫ്_സെറ്റ്_മൂല്യം, int origin) {
    if (ഓഫ്_സെറ്റ്_മൂല്യം < -16384 || ഓഫ്_സെറ്റ്_മൂല്യം > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)ഓഫ്_സെറ്റ്_മൂല്യം, origin));
}
int നീക്കംചെയ്യുക_ഫയല്_എന്_ട്രി_നാ_മം(const char *വഴി) { return path_set(വഴി) < 0 ? -1 : result(jfs_unlink()); }
int ഗണം_ഫയല്_ദൈര്_ഘ്യം(int fd, ഫയല്_ഓഫ്_സെറ്റ്_ടൈപ്പ്_ചെയ്യുക വലിപ്പം) {
    if (വലിപ്പം < 0 || വലിപ്പം > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)വലിപ്പം));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 തെറ്റ് 응답하지 않는다.
}
int ഫയല്_വലുപ്പം_ക്രമീകരിക്കുക(int fd) { return result(jfs_size(fd)); }

/* ഫയല് 함수도 독립된 한국어 കാര്യപ്രവര്_ത്തനം_മൂല്യം 심볼로 제공한다. */
int pk_open(const char *വഴി,int విధానం_മോഡ്,...) { return തുറക്കുക_ഫയല്(വഴി,విధానం_മോഡ്); }
입출력결과형 pk_read(int ഫയല്,void *ഡാറ്റാ,size_t 개수) { return 파일자료읽기(ഫയല്,ഡാറ്റാ,개수); }
입출력결과형 pk_write(int ഫയല്,const void *ഡാറ്റാ,size_t 개수) { return റൈറ്റ്_ചെയ്യുക_ഫയല്_ഡാറ്റാ(ഫയല്,ഡാറ്റാ,개수); }
int pk_close(int ഫയല്) { return അടയ്ക്കുക_ഫയല്(ഫയല്); }
ഫയല്_ഓഫ്_സെറ്റ്_ടൈപ്പ്_ചെയ്യുക pk_lseek(int ഫയല്,ഫയല്_ഓഫ്_സെറ്റ്_ടൈപ്പ്_ചെയ്യുക അകലം,int പ്രൊജക്റ്റ്_ചെയ്യുക_വർഗ്ഗമൂലം) { return തിരയുക_ഫയല്(ഫയല്,അകലം,പ്രൊജക്റ്റ്_ചെയ്യുക_വർഗ്ഗമൂലം); }
int pk_unlink(const char *വഴി) { return നീക്കംചെയ്യുക_ഫയല്_എന്_ട്രി_നാ_മം(വഴി); }
int pk_ftruncate(int ഫയല്,ഫയല്_ഓഫ്_സെറ്റ്_ടൈപ്പ്_ചെയ്യുക വലിപ്പം) { return ഗണം_ഫയല്_ദൈര്_ഘ്യം(ഫയല്,വലിപ്പം); }
int pk_fsync(int ഫയല്) { return 파일저장확정(ഫയല്); }
int pk_size(int ഫയല്) { return ഫയല്_വലുപ്പം_ക്രമീകരിക്കുക(ഫയല്); }
