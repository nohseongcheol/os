#include <파일규약.h>
#include "KUTSU_rajattu_alue.h"

int virhenumero;
int 호출결과(int TULOS) {
    if (TULOS < 0) { virhenumero = -TULOS; return -1; }
    return TULOS;
}
int avata_Tiedosto(const char *Tiedosto_merkintä_nimi, int avata_Asetukset, ...) {
    mode_t 허가 = 0;
    if (avata_Asetukset & O_CREAT) {
        __builtin_va_list argumentit;
        __builtin_va_start(argumentit, avata_Asetukset);
        허가 = __builtin_va_arg(argumentit, mode_t);
        __builtin_va_end(argumentit);
    }
    return 호출결과(jkoros_syscall(30, (int)Tiedosto_merkintä_nimi, avata_Asetukset, 허가, 0, 0));
}
int Luo_Tiedosto(const char *Tiedosto_merkintä_nimi, mode_t 허가) { return avata_Tiedosto(Tiedosto_merkintä_nimi, O_WRONLY | O_CREAT | O_TRUNC, 허가); }
ssize_t lukea_Tiedosto_data(int 파일서술자, void *data, size_t tavu_LASKE) {
    return 호출결과(jkoros_syscall(31, 파일서술자, (int)data, tavu_LASKE, 0, 0));
}
ssize_t kirjoitus_Tiedosto_data(int 파일서술자, const void *data, size_t tavu_LASKE) {
    return 호출결과(jkoros_syscall(32, 파일서술자, (int)data, tavu_LASKE, 0, 0));
}
int Sulje_Tiedosto(int 파일서술자) { return 호출결과(jkoros_syscall(33, 파일서술자, 0, 0, 0, 0)); }
off_t hae_Tiedosto(int 파일서술자, off_t SIIRTYMÄ_ARVO, int aloite_juuri) {
    return 호출결과(jkoros_syscall(34, 파일서술자, SIIRTYMÄ_ARVO, aloite_juuri, 0, 0));
}
int 파일서술자복제(int 파일서술자) { return 호출결과(jkoros_syscall(35, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자지정복제(int 파일서술자, int 새서술자) { return 호출결과(jkoros_syscall(36, 파일서술자, 새서술자, 0, 0, 0)); }
int lukea_Tiedosto_tila(int 파일서술자, struct stat *Tila_ARVO) { return 호출결과(jkoros_syscall(37, 파일서술자, (int)Tila_ARVO, 0, 0, 0)); }
int poistaa_Tiedosto_merkintä_nimi(const char *Tiedosto_merkintä_nimi) { return 호출결과(jkoros_syscall(38, (int)Tiedosto_merkintä_nimi, 0, 0, 0, 0)); }
int ryhmä_Tiedosto_kesto(int 파일서술자, off_t tavu_LASKE) { return 호출결과(jkoros_syscall(39, 파일서술자, tavu_LASKE, 0, 0, 0)); }
int vahvistaa_muutokset_Files(int 파일서술자) { return 호출결과(jkoros_syscall(47, 파일서술자, 0, 0, 0, 0)); }
int 파일서술자제어(int 파일서술자, int komento, ...) {
    int ARVO = 0;
    if (komento == F_DUPFD || komento == F_DUPFD_CLOEXEC || komento == F_SETFD || komento == F_SETFL) {
        __builtin_va_list argumentit;
        __builtin_va_start(argumentit, komento); ARVO = __builtin_va_arg(argumentit, int); __builtin_va_end(argumentit);
    }
    return 호출결과(jkoros_syscall(40, 파일서술자, komento, ARVO, 0, 0));
}

int open(const char *Tiedosto_merkintä_nimi, int avata_Asetukset, ...) {
    mode_t 허가 = 0;
    if (avata_Asetukset & O_CREAT) {
        __builtin_va_list argumentit;
        __builtin_va_start(argumentit, avata_Asetukset);
        허가 = __builtin_va_arg(argumentit, mode_t);
        __builtin_va_end(argumentit);
    }
    return avata_Tiedosto(Tiedosto_merkintä_nimi, avata_Asetukset, 허가);
}
int creat(const char *Tiedosto_merkintä_nimi, mode_t 허가) {
    return Luo_Tiedosto(Tiedosto_merkintä_nimi, 허가);
}
ssize_t read(int 파일서술자, void *data, size_t tavu_LASKE) {
    return lukea_Tiedosto_data(파일서술자, data, tavu_LASKE);
}
ssize_t write(int 파일서술자, const void *data, size_t tavu_LASKE) {
    return kirjoitus_Tiedosto_data(파일서술자, data, tavu_LASKE);
}
int close(int 파일서술자) {
    return Sulje_Tiedosto(파일서술자);
}
off_t lseek(int 파일서술자, off_t SIIRTYMÄ_ARVO, int aloite_juuri) {
    return hae_Tiedosto(파일서술자, SIIRTYMÄ_ARVO, aloite_juuri);
}
int dup(int 파일서술자) {
    return 파일서술자복제(파일서술자);
}
int dup2(int 파일서술자, int 새서술자) {
    return 파일서술자지정복제(파일서술자, 새서술자);
}
int unlink(const char *Tiedosto_merkintä_nimi) {
    return poistaa_Tiedosto_merkintä_nimi(Tiedosto_merkintä_nimi);
}
int ftruncate(int 파일서술자, off_t tavu_LASKE) {
    return ryhmä_Tiedosto_kesto(파일서술자, tavu_LASKE);
}
int fsync(int 파일서술자) {
    return vahvistaa_muutokset_Files(파일서술자);
}
int fstat(int 파일서술자, struct stat *Tila_ARVO) {
    return lukea_Tiedosto_tila(파일서술자, Tila_ARVO);
}
int fcntl(int 파일서술자, int komento, ...) {
    int ARVO = 0;
    if (komento == F_DUPFD || komento == F_DUPFD_CLOEXEC || komento == F_SETFD || komento == F_SETFL) {
        __builtin_va_list argumentit;
        __builtin_va_start(argumentit, komento); ARVO = __builtin_va_arg(argumentit, int); __builtin_va_end(argumentit);
    }
    return 파일서술자제어(파일서술자, komento, ARVO);
}
