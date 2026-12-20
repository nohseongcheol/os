#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int atvērt_dalībnieks(int 주소체계, int 통신종류, int līgums_numurs);
int BIND_adrese(int 파일서술자, const struct sockaddr *adrese, socklen_t 주소길이);
ssize_t sūtīt_datogramma_dati(int 파일서술자, const void *dati, size_t byte_COUNT, int Uzstādījumi,
               const struct sockaddr *adrese, socklen_t 주소길이);
ssize_t saņemt_datogramma_dati(int 파일서술자, void *dati, size_t byte_COUNT, int Uzstādījumi,
                 struct sockaddr *adrese, socklen_t *주소길이);
int 통신주소읽기(int 파일서술자, struct sockaddr *adrese, socklen_t *주소길이);
int mainīt_tīkls_Iestatījumi(int 파일서술자, int slānis_VALUE, int Iestatījumi_nosaukums, const void *VALUE, socklen_t 값길이);
int parsēt_tīkla_ID(int 주소체계, const char *virkne_VALUE, void *adrese);
const char *formāts_tīkla_ID(int 주소체계, const void *adrese, char *virkne_VALUE, socklen_t noslodze_VALUE);
uint16_t 망차례짧은수(uint16_t VALUE);
uint32_t tīkls_vesels_skaitlis(uint32_t VALUE);
uint16_t 장치차례짧은수(uint16_t VALUE);
uint32_t ierīce_secība_vesels_skaitlis(uint32_t VALUE);
#ifdef __cplusplus
}
#endif
#endif
