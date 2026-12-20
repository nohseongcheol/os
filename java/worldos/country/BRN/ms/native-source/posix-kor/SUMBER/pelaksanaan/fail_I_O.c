#include <파일규약.h>
#include "호출경계.h"

int 오류번호;
int 호출결과(int ukuran) {
    if (ukuran < 0) { 오류번호 = -ukuran; return -1; }
    return ukuran;
}
int buka_fail(const char *fail_pemasukan_nama, int buka_Seting, ...) {
    mode_t 허가 = 0;
    if (buka_Seting & O_CREAT) {
        __builtin_va_list Argumen;
        __builtin_va_start(Argumen, buka_Seting);
        허가 = __builtin_va_arg(Argumen, mode_t);
        __builtin_va_end(Argumen);
    }
    return 호출결과(jkoros_syscall(30, (int)fail_pemasukan_nama, buka_Seting, 허가, 0, 0));
}
int cipta_fail(const char *fail_pemasukan_nama, mode_t 허가) { return buka_fail(fail_pemasukan_nama, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *data, size_t bait_COUNT) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)data, bait_COUNT, 0, 0));
}
ssize_t tulis_fail_data(int 파일서술자, const void *data, size_t bait_COUNT) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)data, bait_COUNT, 0, 0));
}
int Tutup_fail(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t cari_fail(int 파일서술자, off_t Ofset_VALUE, int projek_akar) {
    return 호출결과(jkoros_syscall(34, 파일서술자, Ofset_VALUE, projek_akar, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *status_VALUE) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)status_VALUE, 0, 0, 0)); }
int alih_keluar_fail_pemasukan_nama(const char *fail_pemasukan_nama) { return 호출결과(jkoros_syscall(38, (int)fail_pemasukan_nama, 0, 0, 0, 0)); }
int set_fail_kepanjangan(int 파일서술자, off_t bait_COUNT) { return 호출결과(jkoros_syscall(39, 파일서술자, bait_COUNT, 0, 0, 0)); }
int lakukan_storan_fail(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int Perintah, ...) {
    int VALUE = 0;
    if (Perintah == F_DUPFD || Perintah == F_DUPFD_CLOEXEC || Perintah == F_SETFD || Perintah == F_SETFL) {
        __builtin_va_list Argumen;
        __builtin_va_start(Argumen, Perintah); VALUE = __builtin_va_arg(Argumen, int); __builtin_va_end(Argumen);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, Perintah, VALUE, 0, 0));
}

int open(const char *fail_pemasukan_nama, int buka_Seting, ...) {
    mode_t 허가 = 0;
    if (buka_Seting & O_CREAT) {
        __builtin_va_list Argumen;
        __builtin_va_start(Argumen, buka_Seting);
        허가 = __builtin_va_arg(Argumen, mode_t);
        __builtin_va_end(Argumen);
    }
    return buka_fail(fail_pemasukan_nama, buka_Seting, 허가);
}
int creat(const char *fail_pemasukan_nama, mode_t 허가) {
    return cipta_fail(fail_pemasukan_nama, 허가);
}
ssize_t read(int 파일서술자, void *data, size_t bait_COUNT) {
    return 파일자료읽기(파일서술자, data, bait_COUNT);
}
ssize_t write(int 파일서술자, const void *data, size_t bait_COUNT) {
    return tulis_fail_data(파일서술자, data, bait_COUNT);
}
int close(int 파일서술자) {
    return Tutup_fail(파일서술자);
}
off_t lseek(int 파일서술자, off_t Ofset_VALUE, int projek_akar) {
    return cari_fail(파일서술자, Ofset_VALUE, projek_akar);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *fail_pemasukan_nama) {
    return alih_keluar_fail_pemasukan_nama(fail_pemasukan_nama);
}
int ftruncate(int 파일서술자, off_t bait_COUNT) {
    return set_fail_kepanjangan(파일서술자, bait_COUNT);
}
int fsync(int 파일서술자) {
    return lakukan_storan_fail(파일서술자);
}
int fstat(int 파일서술자, struct stat *status_VALUE) {
    return 파일상태읽기(파일서술자, status_VALUE);
}
int fcntl(int 파일서술자, int Perintah, ...) {
    int VALUE = 0;
    if (Perintah == F_DUPFD || Perintah == F_DUPFD_CLOEXEC || Perintah == F_SETFD || Perintah == F_SETFL) {
        __builtin_va_list Argumen;
        __builtin_va_start(Argumen, Perintah); VALUE = __builtin_va_arg(Argumen, int); __builtin_va_end(Argumen);
    }
    return 파일서술자제어(파일서술자, Perintah, VALUE);
}
