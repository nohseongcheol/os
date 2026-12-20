#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int Create_účastník(int 주소체계, int síť_Druh, int případ_číslo);
int vázat_ODKAZ(int Soubor_popisovač, const struct sockaddr *Adresa, socklen_t ODKAZ_délka);
ssize_t poslat_datagram_data(int Soubor_popisovač, const void *data, size_t bajt_POČET, int Nastavení,
               const struct sockaddr *Adresa, socklen_t ODKAZ_délka);
ssize_t dostat_datagram_data(int Soubor_popisovač, void *data, size_t bajt_POČET, int Nastavení,
                 struct sockaddr *Adresa, socklen_t *ODKAZ_délka);
int 통신주소읽기(int Soubor_popisovač, struct sockaddr *Adresa, socklen_t *ODKAZ_délka);
int změnit_síť_Nastavení(int Soubor_popisovač, int vrstva_HODNOTA, int Nastavení_název, const void *HODNOTA, socklen_t HODNOTA_délka);
int parsovat_ID_sítě(int 주소체계, const char *řetězec_HODNOTA, void *Adresa);
const char *formát_ID_sítě(int 주소체계, const void *Adresa, char *řetězec_HODNOTA, socklen_t kapacita_HODNOTA);
uint16_t 망차례짧은수(uint16_t HODNOTA);
uint32_t síť_integer(uint32_t HODNOTA);
uint16_t 장치차례짧은수(uint16_t HODNOTA);
uint32_t mobilní_pořadí_integer(uint32_t HODNOTA);
#ifdef __cplusplus
}
#endif
#endif
