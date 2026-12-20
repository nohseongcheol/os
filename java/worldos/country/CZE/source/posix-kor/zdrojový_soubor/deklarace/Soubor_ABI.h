#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int otevřít_Soubor(const char *Soubor_položka_název, int otevřít_Nastavení, ...);
int Create_Soubor(const char *Soubor_položka_název, mode_t oprávnění_oprávnění);
ssize_t 파일자료읽기(int Soubor_popisovač, void *data, size_t bajt_POČET);
ssize_t zápis_Soubor_data(int Soubor_popisovač, const void *data, size_t bajt_POČET);
int Zavřít_Soubor(int Soubor_popisovač);
off_t hledat_Soubor(int Soubor_popisovač, off_t POSUN_HODNOTA, int akce_kořen);
int duplikát_Soubor_popisovač(int Soubor_popisovač);
int 파일서술자지정복제(int Soubor_popisovač, int 새서술자);
int odebrat_Soubor_položka_název(const char *Soubor_položka_název);
int sada_Soubor_délka(int Soubor_popisovač, off_t bajt_POČET);
int zápis_Files(int Soubor_popisovač);
int 파일상태읽기(int Soubor_popisovač, struct stat *Stav_HODNOTA);
int řízení_Soubor_popisovač(int Soubor_popisovač, int příkaz, ...);
#ifdef __cplusplus
}
#endif
#define jen_pro_čtení_HODNOTA O_RDONLY
#define 쓰기전용 O_WRONLY
#define pro_čtení_i_zápis O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define stříhat_Obsah O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define dobrá_kořen SEEK_CUR
#define konec_origin SEEK_END
#define stav_souboru stat
typedef size_t bajt_POČET_TYP;
typedef ssize_t 입출력결과형;
typedef off_t Soubor_POSUN_TYP;
#endif
