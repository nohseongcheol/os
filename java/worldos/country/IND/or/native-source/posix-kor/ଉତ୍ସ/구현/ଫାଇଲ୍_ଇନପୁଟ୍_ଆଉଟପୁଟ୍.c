#include <파일규약.h>
#include "호출경계.h"

int 오류번호;
int 호출결과(int ମାପ) {
    if (ମାପ < 0) { 오류번호 = -ମାପ; return -1; }
    return ମାପ;
}
int ଖୋଲିବା_ଫାଇଲ୍(const char *ଫାଇଲ୍_ଏଣ୍ଟ୍ରି_ନାମ, int ଖୋଲିବା_ସେଟିଂସ୍, ...) {
    mode_t 허가 = 0;
    if (ଖୋଲିବା_ସେଟିଂସ୍ & O_CREAT) {
        __builtin_va_list ସ୍ୱତନ୍ତ୍ରଚରଗୁଡ଼ିକ;
        __builtin_va_start(ସ୍ୱତନ୍ତ୍ରଚରଗୁଡ଼ିକ, ଖୋଲିବା_ସେଟିଂସ୍);
        허가 = __builtin_va_arg(ସ୍ୱତନ୍ତ୍ରଚରଗୁଡ଼ିକ, mode_t);
        __builtin_va_end(ସ୍ୱତନ୍ତ୍ରଚରଗୁଡ଼ିକ);
    }
    return 호출결과(jkoros_syscall(30, (int)ଫାଇଲ୍_ଏଣ୍ଟ୍ରି_ନାମ, ଖୋଲିବା_ସେଟିଂସ୍, 허가, 0, 0));
}
int ସୃଷ୍ଟି_ଫାଇଲ୍(const char *ଫାଇଲ୍_ଏଣ୍ଟ୍ରି_ନାମ, mode_t 허가) { return ଖୋଲିବା_ଫାଇଲ୍(ଫାଇଲ୍_ଏଣ୍ଟ୍ରି_ନାମ, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *ଡାଟା, size_t 바이트수) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)ଡାଟା, 바이트수, 0, 0));
}
ssize_t ଲିଖନ_ଫାଇଲ୍_ଡାଟା(int 파일서술자, const void *ଡାଟା, size_t 바이트수) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)ଡାଟା, 바이트수, 0, 0));
}
int ବନ୍ଦ_ଫାଇଲ୍(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t ସୀକ୍_ଫାଇଲ୍(int 파일서술자, off_t ଅଫ୍_ସେଟ୍_ମୂଲ୍ୟ, int ପ୍ରୋଜେକ୍ଟ୍_ରୁଟ୍) {
    return 호출결과(jkoros_syscall(34, 파일서술자, ଅଫ୍_ସେଟ୍_ମୂଲ୍ୟ, ପ୍ରୋଜେକ୍ଟ୍_ରୁଟ୍, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *ସ୍ଥିତି_ମୂଲ୍ୟ_e10195a1) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)ସ୍ଥିତି_ମୂଲ୍ୟ_e10195a1, 0, 0, 0)); }
int ଅପସାରଣ_କରିବା_ଫାଇଲ୍_ଏଣ୍ଟ୍ରି_ନାମ(const char *ଫାଇଲ୍_ଏଣ୍ଟ୍ରି_ନାମ) { return 호출결과(jkoros_syscall(38, (int)ଫାଇଲ୍_ଏଣ୍ଟ୍ରି_ନାମ, 0, 0, 0, 0)); }
int ସେଟ୍_ଫାଇଲ୍_ଦୈର୍ଘ୍ୟ(int 파일서술자, off_t 바이트수) { return 호출결과(jkoros_syscall(39, 파일서술자, 바이트수, 0, 0, 0)); }
int 파일저장확정(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int ନିର୍ଦ୍ଦେଶ, ...) {
    int ମୂଲ୍ୟ = 0;
    if (ନିର୍ଦ୍ଦେଶ == F_DUPFD || ନିର୍ଦ୍ଦେଶ == F_DUPFD_CLOEXEC || ନିର୍ଦ୍ଦେଶ == F_SETFD || ନିର୍ଦ୍ଦେଶ == F_SETFL) {
        __builtin_va_list ସ୍ୱତନ୍ତ୍ରଚରଗୁଡ଼ିକ;
        __builtin_va_start(ସ୍ୱତନ୍ତ୍ରଚରଗୁଡ଼ିକ, ନିର୍ଦ୍ଦେଶ); ମୂଲ୍ୟ = __builtin_va_arg(ସ୍ୱତନ୍ତ୍ରଚରଗୁଡ଼ିକ, int); __builtin_va_end(ସ୍ୱତନ୍ତ୍ରଚରଗୁଡ଼ିକ);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, ନିର୍ଦ୍ଦେଶ, ମୂଲ୍ୟ, 0, 0));
}

int open(const char *ଫାଇଲ୍_ଏଣ୍ଟ୍ରି_ନାମ, int ଖୋଲିବା_ସେଟିଂସ୍, ...) {
    mode_t 허가 = 0;
    if (ଖୋଲିବା_ସେଟିଂସ୍ & O_CREAT) {
        __builtin_va_list ସ୍ୱତନ୍ତ୍ରଚରଗୁଡ଼ିକ;
        __builtin_va_start(ସ୍ୱତନ୍ତ୍ରଚରଗୁଡ଼ିକ, ଖୋଲିବା_ସେଟିଂସ୍);
        허가 = __builtin_va_arg(ସ୍ୱତନ୍ତ୍ରଚରଗୁଡ଼ିକ, mode_t);
        __builtin_va_end(ସ୍ୱତନ୍ତ୍ରଚରଗୁଡ଼ିକ);
    }
    return ଖୋଲିବା_ଫାଇଲ୍(ଫାଇଲ୍_ଏଣ୍ଟ୍ରି_ନାମ, ଖୋଲିବା_ସେଟିଂସ୍, 허가);
}
int creat(const char *ଫାଇଲ୍_ଏଣ୍ଟ୍ରି_ନାମ, mode_t 허가) {
    return ସୃଷ୍ଟି_ଫାଇଲ୍(ଫାଇଲ୍_ଏଣ୍ଟ୍ରି_ନାମ, 허가);
}
ssize_t read(int 파일서술자, void *ଡାଟା, size_t 바이트수) {
    return 파일자료읽기(파일서술자, ଡାଟା, 바이트수);
}
ssize_t write(int 파일서술자, const void *ଡାଟା, size_t 바이트수) {
    return ଲିଖନ_ଫାଇଲ୍_ଡାଟା(파일서술자, ଡାଟା, 바이트수);
}
int close(int 파일서술자) {
    return ବନ୍ଦ_ଫାଇଲ୍(파일서술자);
}
off_t lseek(int 파일서술자, off_t ଅଫ୍_ସେଟ୍_ମୂଲ୍ୟ, int ପ୍ରୋଜେକ୍ଟ୍_ରୁଟ୍) {
    return ସୀକ୍_ଫାଇଲ୍(파일서술자, ଅଫ୍_ସେଟ୍_ମୂଲ୍ୟ, ପ୍ରୋଜେକ୍ଟ୍_ରୁଟ୍);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *ଫାଇଲ୍_ଏଣ୍ଟ୍ରି_ନାମ) {
    return ଅପସାରଣ_କରିବା_ଫାଇଲ୍_ଏଣ୍ଟ୍ରି_ନାମ(ଫାଇଲ୍_ଏଣ୍ଟ୍ରି_ନାମ);
}
int ftruncate(int 파일서술자, off_t 바이트수) {
    return ସେଟ୍_ଫାଇଲ୍_ଦୈର୍ଘ୍ୟ(파일서술자, 바이트수);
}
int fsync(int 파일서술자) {
    return 파일저장확정(파일서술자);
}
int fstat(int 파일서술자, struct stat *ସ୍ଥିତି_ମୂଲ୍ୟ_e10195a1) {
    return 파일상태읽기(파일서술자, ସ୍ଥିତି_ମୂଲ୍ୟ_e10195a1);
}
int fcntl(int 파일서술자, int ନିର୍ଦ୍ଦେଶ, ...) {
    int ମୂଲ୍ୟ = 0;
    if (ନିର୍ଦ୍ଦେଶ == F_DUPFD || ନିର୍ଦ୍ଦେଶ == F_DUPFD_CLOEXEC || ନିର୍ଦ୍ଦେଶ == F_SETFD || ନିର୍ଦ୍ଦେଶ == F_SETFL) {
        __builtin_va_list ସ୍ୱତନ୍ତ୍ରଚରଗୁଡ଼ିକ;
        __builtin_va_start(ସ୍ୱତନ୍ତ୍ରଚରଗୁଡ଼ିକ, ନିର୍ଦ୍ଦେଶ); ମୂଲ୍ୟ = __builtin_va_arg(ସ୍ୱତନ୍ତ୍ରଚରଗୁଡ଼ିକ, int); __builtin_va_end(ସ୍ୱତନ୍ତ୍ରଚରଗୁଡ଼ିକ);
    }
    return 파일서술자제어(파일서술자, ନିର୍ଦ୍ଦେଶ, ମୂଲ୍ୟ);
}
