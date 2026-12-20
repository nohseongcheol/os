#include <Plik_ABI.h>
#include "Połącz_granica.h"

int numer_błędu;
int 호출결과(int WYNIK) {
    if (WYNIK < 0) { numer_błędu = -WYNIK; return -1; }
    return WYNIK;
}
int otwarty_Plik(const char *Plik_wpis_nazwa, int otwarty_Ustawienia, ...) {
    mode_t udzielenie_pozwolenie = 0;
    if (otwarty_Ustawienia & O_CREAT) {
        __builtin_va_list argumenty;
        __builtin_va_start(argumenty, otwarty_Ustawienia);
        udzielenie_pozwolenie = __builtin_va_arg(argumenty, mode_t);
        __builtin_va_end(argumenty);
    }
    return 호출결과(jkoros_syscall(30, (int)Plik_wpis_nazwa, otwarty_Ustawienia, udzielenie_pozwolenie, 0, 0));
}
int Twórca_Plik(const char *Plik_wpis_nazwa, mode_t udzielenie_pozwolenie) { return otwarty_Plik(Plik_wpis_nazwa, O_WRONLY | O_CREAT | O_TRUNC, udzielenie_pozwolenie); }
ssize_t 파일자료읽기(int Plik_deskryptor, void *dane, size_t bajt_ILE_LICZB) {
    return 호출결과(jkoros_syscall(31, Plik_deskryptor, (int)dane, bajt_ILE_LICZB, 0, 0));
}
ssize_t zapis_Plik_dane(int Plik_deskryptor, const void *dane, size_t bajt_ILE_LICZB) {
    return 호출결과(jkoros_syscall(32, Plik_deskryptor, (int)dane, bajt_ILE_LICZB, 0, 0));
}
int Zamknij_Plik(int Plik_deskryptor) { return 호출결과(jkoros_syscall(33, Plik_deskryptor, 0, 0, 0, 0)); }
off_t szukać_Plik(int Plik_deskryptor, off_t przesunąć_WARTOŚĆ_450fc799, int Project_korzeń) {
    return 호출결과(jkoros_syscall(34, Plik_deskryptor, przesunąć_WARTOŚĆ_450fc799, Project_korzeń, 0, 0));
}
int Duplikuj_Plik_deskryptor(int Plik_deskryptor) { return 호출결과(jkoros_syscall(35, Plik_deskryptor, 0, 0, 0, 0)); }
int 파일서술자지정복제(int Plik_deskryptor, int 새서술자) { return 호출결과(jkoros_syscall(36, Plik_deskryptor, 새서술자, 0, 0, 0)); }
int 파일상태읽기(int Plik_deskryptor, struct stat *Stan_WARTOŚĆ) { return 호출결과(jkoros_syscall(37, Plik_deskryptor, (int)Stan_WARTOŚĆ, 0, 0, 0)); }
int usuń_Plik_wpis_nazwa(const char *Plik_wpis_nazwa) { return 호출결과(jkoros_syscall(38, (int)Plik_wpis_nazwa, 0, 0, 0, 0)); }
int set_Plik_długość(int Plik_deskryptor, off_t bajt_ILE_LICZB) { return 호출결과(jkoros_syscall(39, Plik_deskryptor, bajt_ILE_LICZB, 0, 0, 0)); }
int przekazywać_Files(int Plik_deskryptor) { return 호출결과(jkoros_syscall(47, Plik_deskryptor, 0, 0, 0, 0)); }
int kontrola_Plik_deskryptor(int Plik_deskryptor, int polecenie, ...) {
    int WARTOŚĆ = 0;
    if (polecenie == F_DUPFD || polecenie == F_DUPFD_CLOEXEC || polecenie == F_SETFD || polecenie == F_SETFL) {
        __builtin_va_list argumenty;
        __builtin_va_start(argumenty, polecenie); WARTOŚĆ = __builtin_va_arg(argumenty, int); __builtin_va_end(argumenty);
    }
    return 호출결과(jkoros_syscall(40, Plik_deskryptor, polecenie, WARTOŚĆ, 0, 0));
}

int open(const char *Plik_wpis_nazwa, int otwarty_Ustawienia, ...) {
    mode_t udzielenie_pozwolenie = 0;
    if (otwarty_Ustawienia & O_CREAT) {
        __builtin_va_list argumenty;
        __builtin_va_start(argumenty, otwarty_Ustawienia);
        udzielenie_pozwolenie = __builtin_va_arg(argumenty, mode_t);
        __builtin_va_end(argumenty);
    }
    return otwarty_Plik(Plik_wpis_nazwa, otwarty_Ustawienia, udzielenie_pozwolenie);
}
int creat(const char *Plik_wpis_nazwa, mode_t udzielenie_pozwolenie) {
    return Twórca_Plik(Plik_wpis_nazwa, udzielenie_pozwolenie);
}
ssize_t read(int Plik_deskryptor, void *dane, size_t bajt_ILE_LICZB) {
    return 파일자료읽기(Plik_deskryptor, dane, bajt_ILE_LICZB);
}
ssize_t write(int Plik_deskryptor, const void *dane, size_t bajt_ILE_LICZB) {
    return zapis_Plik_dane(Plik_deskryptor, dane, bajt_ILE_LICZB);
}
int close(int Plik_deskryptor) {
    return Zamknij_Plik(Plik_deskryptor);
}
off_t lseek(int Plik_deskryptor, off_t przesunąć_WARTOŚĆ_450fc799, int Project_korzeń) {
    return szukać_Plik(Plik_deskryptor, przesunąć_WARTOŚĆ_450fc799, Project_korzeń);
}
int dup(int Plik_deskryptor) {
    return Duplikuj_Plik_deskryptor(Plik_deskryptor);
}
int dup2(int Plik_deskryptor, int 새서술자) {
    return 파일서술자지정복제(Plik_deskryptor, 새서술자);
}
int unlink(const char *Plik_wpis_nazwa) {
    return usuń_Plik_wpis_nazwa(Plik_wpis_nazwa);
}
int ftruncate(int Plik_deskryptor, off_t bajt_ILE_LICZB) {
    return set_Plik_długość(Plik_deskryptor, bajt_ILE_LICZB);
}
int fsync(int Plik_deskryptor) {
    return przekazywać_Files(Plik_deskryptor);
}
int fstat(int Plik_deskryptor, struct stat *Stan_WARTOŚĆ) {
    return 파일상태읽기(Plik_deskryptor, Stan_WARTOŚĆ);
}
int fcntl(int Plik_deskryptor, int polecenie, ...) {
    int WARTOŚĆ = 0;
    if (polecenie == F_DUPFD || polecenie == F_DUPFD_CLOEXEC || polecenie == F_SETFD || polecenie == F_SETFL) {
        __builtin_va_list argumenty;
        __builtin_va_start(argumenty, polecenie); WARTOŚĆ = __builtin_va_arg(argumenty, int); __builtin_va_end(argumenty);
    }
    return kontrola_Plik_deskryptor(Plik_deskryptor, polecenie, WARTOŚĆ);
}
