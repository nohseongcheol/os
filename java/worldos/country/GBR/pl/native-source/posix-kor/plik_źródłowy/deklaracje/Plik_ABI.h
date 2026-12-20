#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int otwarty_Plik(const char *Plik_wpis_nazwa, int otwarty_Ustawienia, ...);
int Twórca_Plik(const char *Plik_wpis_nazwa, mode_t udzielenie_pozwolenie);
ssize_t 파일자료읽기(int Plik_deskryptor, void *dane, size_t bajt_ILE_LICZB);
ssize_t zapis_Plik_dane(int Plik_deskryptor, const void *dane, size_t bajt_ILE_LICZB);
int Zamknij_Plik(int Plik_deskryptor);
off_t szukać_Plik(int Plik_deskryptor, off_t przesunąć_WARTOŚĆ_450fc799, int Project_korzeń);
int Duplikuj_Plik_deskryptor(int Plik_deskryptor);
int 파일서술자지정복제(int Plik_deskryptor, int 새서술자);
int usuń_Plik_wpis_nazwa(const char *Plik_wpis_nazwa);
int set_Plik_długość(int Plik_deskryptor, off_t bajt_ILE_LICZB);
int przekazywać_Files(int Plik_deskryptor);
int 파일상태읽기(int Plik_deskryptor, struct stat *Stan_WARTOŚĆ);
int kontrola_Plik_deskryptor(int Plik_deskryptor, int polecenie, ...);
#ifdef __cplusplus
}
#endif
#define tylko_do_odczytu_WARTOŚĆ O_RDONLY
#define tylko_do_zapisu_WARTOŚĆ O_WRONLY
#define R_W O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define obcinać_Spis_treści O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define bieżący_korzeń SEEK_CUR
#define Koniec_źródło SEEK_END
#define stan_pliku stat
typedef size_t bajt_ILE_LICZB_TYP;
typedef ssize_t 입출력결과형;
typedef off_t Plik_przesunąć_TYP;
#endif
