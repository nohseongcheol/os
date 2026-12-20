#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int kurti_dalyvis(int 주소체계, int 통신종류, int atvejis_numeris);
int BIND_ADDRESS(int 파일서술자, const struct sockaddr *ADDRESS, socklen_t 주소길이);
ssize_t siųsti_paketų_kelio_schema_duomenys(int 파일서술자, const void *duomenys, size_t baitas_COUNT, int Nustatymai,
               const struct sockaddr *ADDRESS, socklen_t 주소길이);
ssize_t gauti_paketų_kelio_schema_duomenys(int 파일서술자, void *duomenys, size_t baitas_COUNT, int Nustatymai,
                 struct sockaddr *ADDRESS, socklen_t *주소길이);
int 통신주소읽기(int 파일서술자, struct sockaddr *ADDRESS, socklen_t *주소길이);
int keisti_tinklas_Parametrai(int 파일서술자, int sluoksnis_VALUE, int Parametrai_pavadinimas, const void *VALUE, socklen_t 값길이);
int analizuoti_sintaksę_tinklo_identifikatorius(int 주소체계, const char *eilutė_VALUE, void *ADDRESS);
const char *formatas_tinklo_identifikatorius(int 주소체계, const void *ADDRESS, char *eilutė_VALUE, socklen_t pajėgumas_VALUE);
uint16_t 망차례짧은수(uint16_t VALUE);
uint32_t tinklas_sveikasis_skaičius(uint32_t VALUE);
uint16_t 장치차례짧은수(uint16_t VALUE);
uint32_t įrenginys_tvarka_sveikasis_skaičius(uint32_t VALUE);
#ifdef __cplusplus
}
#endif
#endif
