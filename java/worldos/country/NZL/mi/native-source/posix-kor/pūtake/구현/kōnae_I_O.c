#include <파일규약.h>
#include "호출경계.h"

int 오류번호;
int 호출결과(int mēhua) {
    if (mēhua < 0) { 오류번호 = -mēhua; return -1; }
    return mēhua;
}
int tiwhikete_kōnae(const char *kōnae_tāurunga_ingoa, int tiwhikete_Ngā_Tautuhinga, ...) {
    mode_t 허가 = 0;
    if (tiwhikete_Ngā_Tautuhinga & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, tiwhikete_Ngā_Tautuhinga);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(30, (int)kōnae_tāurunga_ingoa, tiwhikete_Ngā_Tautuhinga, 허가, 0, 0));
}
int Waihanga_kōnae(const char *kōnae_tāurunga_ingoa, mode_t 허가) { return tiwhikete_kōnae(kōnae_tāurunga_ingoa, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *raraunga, size_t paita_COUNT) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)raraunga, paita_COUNT, 0, 0));
}
ssize_t tuhi_kōnae_raraunga(int 파일서술자, const void *raraunga, size_t paita_COUNT) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)raraunga, paita_COUNT, 0, 0));
}
int kati_kōnae(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t kimi_kōnae(int 파일서술자, off_t OFFSET_uara, int whakaatu_pūtake) {
    return 호출결과(jkoros_syscall(34, 파일서술자, OFFSET_uara, whakaatu_pūtake, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *tūnga_uara) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)tūnga_uara, 0, 0, 0)); }
int tango_kōnae_tāurunga_ingoa(const char *kōnae_tāurunga_ingoa) { return 호출결과(jkoros_syscall(38, (int)kōnae_tāurunga_ingoa, 0, 0, 0, 0)); }
int huinga_kōnae_roa(int 파일서술자, off_t paita_COUNT) { return 호출결과(jkoros_syscall(39, 파일서술자, paita_COUNT, 0, 0, 0)); }
int 파일저장확정(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int tono, ...) {
    int uara = 0;
    if (tono == F_DUPFD || tono == F_DUPFD_CLOEXEC || tono == F_SETFD || tono == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, tono); uara = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, tono, uara, 0, 0));
}

int open(const char *kōnae_tāurunga_ingoa, int tiwhikete_Ngā_Tautuhinga, ...) {
    mode_t 허가 = 0;
    if (tiwhikete_Ngā_Tautuhinga & O_CREAT) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, tiwhikete_Ngā_Tautuhinga);
        허가 = __builtin_va_arg(인수, mode_t);
        __builtin_va_end(인수);
    }
    return tiwhikete_kōnae(kōnae_tāurunga_ingoa, tiwhikete_Ngā_Tautuhinga, 허가);
}
int creat(const char *kōnae_tāurunga_ingoa, mode_t 허가) {
    return Waihanga_kōnae(kōnae_tāurunga_ingoa, 허가);
}
ssize_t read(int 파일서술자, void *raraunga, size_t paita_COUNT) {
    return 파일자료읽기(파일서술자, raraunga, paita_COUNT);
}
ssize_t write(int 파일서술자, const void *raraunga, size_t paita_COUNT) {
    return tuhi_kōnae_raraunga(파일서술자, raraunga, paita_COUNT);
}
int close(int 파일서술자) {
    return kati_kōnae(파일서술자);
}
off_t lseek(int 파일서술자, off_t OFFSET_uara, int whakaatu_pūtake) {
    return kimi_kōnae(파일서술자, OFFSET_uara, whakaatu_pūtake);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *kōnae_tāurunga_ingoa) {
    return tango_kōnae_tāurunga_ingoa(kōnae_tāurunga_ingoa);
}
int ftruncate(int 파일서술자, off_t paita_COUNT) {
    return huinga_kōnae_roa(파일서술자, paita_COUNT);
}
int fsync(int 파일서술자) {
    return 파일저장확정(파일서술자);
}
int fstat(int 파일서술자, struct stat *tūnga_uara) {
    return 파일상태읽기(파일서술자, tūnga_uara);
}
int fcntl(int 파일서술자, int tono, ...) {
    int uara = 0;
    if (tono == F_DUPFD || tono == F_DUPFD_CLOEXEC || tono == F_SETFD || tono == F_SETFL) {
        __builtin_va_list 인수;
        __builtin_va_start(인수, tono); uara = __builtin_va_arg(인수, int); __builtin_va_end(인수);
    }
    return 파일서술자제어(파일서술자, tono, uara);
}
