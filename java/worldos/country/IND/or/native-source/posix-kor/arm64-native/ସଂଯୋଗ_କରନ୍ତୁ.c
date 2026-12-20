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

static int result(int ମୂଲ୍ୟ) {
    if (ମୂଲ୍ୟ < 0) { 오류번호 = -ମୂଲ୍ୟ; return -1; }
    return ମୂଲ୍ୟ;
}
static int path_set(const char *ପଥ) {
    if (!ପଥ) return result(-14);
    size_t ଦୈର୍ଘ୍ୟ_ମୂଲ୍ୟ = 0;
    while (ଦୈର୍ଘ୍ୟ_ମୂଲ୍ୟ < 64 && ପଥ[ଦୈର୍ଘ୍ୟ_ମୂଲ୍ୟ]) ଦୈର୍ଘ୍ୟ_ମୂଲ୍ୟ++;
    if (result(jfs_path_start((int32_t)ଦୈର୍ଘ୍ୟ_ମୂଲ୍ୟ)) < 0) return -1;
    for (size_t ପାଦାଙ୍କ_ମୂଲ୍ୟ = 0; ପାଦାଙ୍କ_ମୂଲ୍ୟ < ଦୈର୍ଘ୍ୟ_ମୂଲ୍ୟ; ପାଦାଙ୍କ_ମୂଲ୍ୟ++)
        if (result(jfs_path_byte(ପାଦାଙ୍କ_ମୂଲ୍ୟ, (unsigned char)ପଥ[ପାଦାଙ୍କ_ମୂଲ୍ୟ])) < 0) return -1;
    return 0;
}
int ଖୋଲିବା_ଫାଇଲ୍(const char *ପଥ, int ଖୋଲିବା_ସେଟିଂସ୍, ...) {
    // 현재 파일에는 ଅନୁମତି_ସମୂହ 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(ପଥ) < 0) return -1;
    return result(jfs_open(ଖୋଲିବା_ସେଟିଂସ୍));
}
입출력결과형 파일자료읽기(int fd, void *ଡାଟା, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!ଡାଟା && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *ଡାଟା_ସ୍ଥିତି = ଡାଟା;
    size_t done = 0;
    while (done < count) {
        int ମୂଲ୍ୟ = jfs_read(fd);
        if (ମୂଲ୍ୟ < 0) return done ? (입출력결과형)done : result(ମୂଲ୍ୟ);
        if (ମୂଲ୍ୟ == 256) break;
        ଡାଟା_ସ୍ଥିତି[done++] = ମୂଲ୍ୟ;
    }
    return done;
}
입출력결과형 ଲିଖନ_ଫାଇଲ୍_ଡାଟା(int fd, const void *ଡାଟା, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!ଡାଟା && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *ଡାଟା_ସ୍ଥିତି = ଡାଟା;
    size_t done = 0;
    while (done < count) {
        int ମୂଲ୍ୟ = jfs_write(fd, ଡାଟା_ସ୍ଥିତି[done]);
        if (ମୂଲ୍ୟ < 0) return done ? (입출력결과형)done : result(ମୂଲ୍ୟ);
        done++;
    }
    return done;
}
int ବନ୍ଦ_ଫାଇଲ୍(int fd) { return result(jfs_close(fd)); }
ଫାଇଲ୍_ଅଫ୍_ସେଟ୍_ଟାଇପ୍_କରିବା ସୀକ୍_ଫାଇଲ୍(int fd, ଫାଇଲ୍_ଅଫ୍_ସେଟ୍_ଟାଇପ୍_କରିବା ଅଫ୍_ସେଟ୍_ମୂଲ୍ୟ, int origin) {
    if (ଅଫ୍_ସେଟ୍_ମୂଲ୍ୟ < -16384 || ଅଫ୍_ସେଟ୍_ମୂଲ୍ୟ > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)ଅଫ୍_ସେଟ୍_ମୂଲ୍ୟ, origin));
}
int ଅପସାରଣ_କରିବା_ଫାଇଲ୍_ଏଣ୍ଟ୍ରି_ନାମ(const char *ପଥ) { return path_set(ପଥ) < 0 ? -1 : result(jfs_unlink()); }
int ସେଟ୍_ଫାଇଲ୍_ଦୈର୍ଘ୍ୟ(int fd, ଫାଇଲ୍_ଅଫ୍_ସେଟ୍_ଟାଇପ୍_କରିବା ଆକାର) {
    if (ଆକାର < 0 || ଆକାର > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)ଆକାର));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 ମିଥ୍ଯା 응답하지 않는다.
}
int ଫାଇଲ୍_ଅକାର(int fd) { return result(jfs_size(fd)); }

/* ଫାଇଲ 함수도 독립된 한국어 Excel_ଟେବଲ୍_ମୂଲ୍ୟ 심볼로 제공한다. */
int pk_open(const char *ପଥ,int ପଦ୍ଧତି_ମୋଡ୍,...) { return ଖୋଲିବା_ଫାଇଲ୍(ପଥ,ପଦ୍ଧତି_ମୋଡ୍); }
입출력결과형 pk_read(int ଫାଇଲ,void *ଡାଟା,size_t 개수) { return 파일자료읽기(ଫାଇଲ,ଡାଟା,개수); }
입출력결과형 pk_write(int ଫାଇଲ,const void *ଡାଟା,size_t 개수) { return ଲିଖନ_ଫାଇଲ୍_ଡାଟା(ଫାଇଲ,ଡାଟା,개수); }
int pk_close(int ଫାଇଲ) { return ବନ୍ଦ_ଫାଇଲ୍(ଫାଇଲ); }
ଫାଇଲ୍_ଅଫ୍_ସେଟ୍_ଟାଇପ୍_କରିବା pk_lseek(int ଫାଇଲ,ଫାଇଲ୍_ଅଫ୍_ସେଟ୍_ଟାଇପ୍_କରିବା ବାଟ,int ପ୍ରୋଜେକ୍ଟ୍_ରୁଟ୍) { return ସୀକ୍_ଫାଇଲ୍(ଫାଇଲ,ବାଟ,ପ୍ରୋଜେକ୍ଟ୍_ରୁଟ୍); }
int pk_unlink(const char *ପଥ) { return ଅପସାରଣ_କରିବା_ଫାଇଲ୍_ଏଣ୍ଟ୍ରି_ନାମ(ପଥ); }
int pk_ftruncate(int ଫାଇଲ,ଫାଇଲ୍_ଅଫ୍_ସେଟ୍_ଟାଇପ୍_କରିବା ଆକାର) { return ସେଟ୍_ଫାଇଲ୍_ଦୈର୍ଘ୍ୟ(ଫାଇଲ,ଆକାର); }
int pk_fsync(int ଫାଇଲ) { return 파일저장확정(ଫାଇଲ); }
int pk_size(int ଫାଇଲ) { return ଫାଇଲ୍_ଅକାର(ଫାଇଲ); }
