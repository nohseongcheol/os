#include <파일규약.h>
#include "καλώ_όριο.h"

int αριθμός_σφάλματος;
int 호출결과(int μέτρηση) {
    if (μέτρηση < 0) { αριθμός_σφάλματος = -μέτρηση; return -1; }
    return μέτρηση;
}
int ανοίγω_Αρχείο(const char *Αρχείο_καταχώρηση_όνομα, int ανοίγω_Ρυθμίσεις, ...) {
    mode_t 허가 = 0;
    if (ανοίγω_Ρυθμίσεις & O_CREAT) {
        __builtin_va_list Παράμετροι;
        __builtin_va_start(Παράμετροι, ανοίγω_Ρυθμίσεις);
        허가 = __builtin_va_arg(Παράμετροι, mode_t);
        __builtin_va_end(Παράμετροι);
    }
    return 호출결과(jkoros_syscall(30, (int)Αρχείο_καταχώρηση_όνομα, ανοίγω_Ρυθμίσεις, 허가, 0, 0));
}
int ανοίγω_Αρχείο_e47823fb(const char *Αρχείο_καταχώρηση_όνομα, mode_t 허가) { return ανοίγω_Αρχείο(Αρχείο_καταχώρηση_όνομα, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t 파일자료읽기(int 파일서술자, void *δεδομένα, size_t 바이트수) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)δεδομένα, 바이트수, 0, 0));
}
ssize_t εγγράφω_Αρχείο_δεδομένα(int 파일서술자, const void *δεδομένα, size_t 바이트수) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)δεδομένα, 바이트수, 0, 0));
}
int κλείνω_Αρχείο(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t αναζητώ_Αρχείο(int 파일서술자, off_t Υπέρθεση_τιμή, int έργο_ρίζα) {
    return 호출결과(jkoros_syscall(34, 파일서술자, Υπέρθεση_τιμή, έργο_ρίζα, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int 파일서술자, struct stat *Κατάσταση_τιμή) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)Κατάσταση_τιμή, 0, 0, 0)); }
int καταργώ_Αρχείο_καταχώρηση_όνομα(const char *Αρχείο_καταχώρηση_όνομα) { return 호출결과(jkoros_syscall(38, (int)Αρχείο_καταχώρηση_όνομα, 0, 0, 0, 0)); }
int σύνολο_Αρχείο_διάρκεια(int 파일서술자, off_t 바이트수) { return 호출결과(jkoros_syscall(39, 파일서술자, 바이트수, 0, 0, 0)); }
int δέσμευση_Αρχεία(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int Εντολή, ...) {
    int τιμή = 0;
    if (Εντολή == F_DUPFD || Εντολή == F_DUPFD_CLOEXEC || Εντολή == F_SETFD || Εντολή == F_SETFL) {
        __builtin_va_list Παράμετροι;
        __builtin_va_start(Παράμετροι, Εντολή); τιμή = __builtin_va_arg(Παράμετροι, int); __builtin_va_end(Παράμετροι);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, Εντολή, τιμή, 0, 0));
}

int open(const char *Αρχείο_καταχώρηση_όνομα, int ανοίγω_Ρυθμίσεις, ...) {
    mode_t 허가 = 0;
    if (ανοίγω_Ρυθμίσεις & O_CREAT) {
        __builtin_va_list Παράμετροι;
        __builtin_va_start(Παράμετροι, ανοίγω_Ρυθμίσεις);
        허가 = __builtin_va_arg(Παράμετροι, mode_t);
        __builtin_va_end(Παράμετροι);
    }
    return ανοίγω_Αρχείο(Αρχείο_καταχώρηση_όνομα, ανοίγω_Ρυθμίσεις, 허가);
}
int creat(const char *Αρχείο_καταχώρηση_όνομα, mode_t 허가) {
    return ανοίγω_Αρχείο_e47823fb(Αρχείο_καταχώρηση_όνομα, 허가);
}
ssize_t read(int 파일서술자, void *δεδομένα, size_t 바이트수) {
    return 파일자료읽기(파일서술자, δεδομένα, 바이트수);
}
ssize_t write(int 파일서술자, const void *δεδομένα, size_t 바이트수) {
    return εγγράφω_Αρχείο_δεδομένα(파일서술자, δεδομένα, 바이트수);
}
int close(int 파일서술자) {
    return κλείνω_Αρχείο(파일서술자);
}
off_t lseek(int 파일서술자, off_t Υπέρθεση_τιμή, int έργο_ρίζα) {
    return αναζητώ_Αρχείο(파일서술자, Υπέρθεση_τιμή, έργο_ρίζα);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *Αρχείο_καταχώρηση_όνομα) {
    return καταργώ_Αρχείο_καταχώρηση_όνομα(Αρχείο_καταχώρηση_όνομα);
}
int ftruncate(int 파일서술자, off_t 바이트수) {
    return σύνολο_Αρχείο_διάρκεια(파일서술자, 바이트수);
}
int fsync(int 파일서술자) {
    return δέσμευση_Αρχεία(파일서술자);
}
int fstat(int 파일서술자, struct stat *Κατάσταση_τιμή) {
    return 파일상태읽기(파일서술자, Κατάσταση_τιμή);
}
int fcntl(int 파일서술자, int Εντολή, ...) {
    int τιμή = 0;
    if (Εντολή == F_DUPFD || Εντολή == F_DUPFD_CLOEXEC || Εντολή == F_SETFD || Εντολή == F_SETFL) {
        __builtin_va_list Παράμετροι;
        __builtin_va_start(Παράμετροι, Εντολή); τιμή = __builtin_va_arg(Παράμετροι, int); __builtin_va_end(Παράμετροι);
    }
    return 파일서술자제어(파일서술자, Εντολή, τιμή);
}
