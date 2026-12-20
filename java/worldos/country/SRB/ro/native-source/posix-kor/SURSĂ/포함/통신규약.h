#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int crea_participant(int 주소체계, int 통신종류, int 규약번호);
int BIND_adresa(int 파일서술자, const struct sockaddr *adresa, socklen_t adresa_lungime);
ssize_t trimite_diagramă_informații_date(int 파일서술자, const void *date, size_t byte_COUNT, int Setări,
               const struct sockaddr *adresa, socklen_t adresa_lungime);
ssize_t primi_diagramă_informații_date(int 파일서술자, void *date, size_t byte_COUNT, int Setări,
                 struct sockaddr *adresa, socklen_t *adresa_lungime);
int 통신주소읽기(int 파일서술자, struct sockaddr *adresa, socklen_t *adresa_lungime);
int schimba_rețea_Setări(int 파일서술자, int strat_VALUE, int Setări_nume, const void *VALUE, socklen_t VALUE_lungime);
int analiza_ID_rețea(int 주소체계, const char *șir_VALUE, void *adresa);
const char *format_ID_rețea(int 주소체계, const void *adresa, char *șir_VALUE, socklen_t capacitate_VALUE);
uint16_t 망차례짧은수(uint16_t VALUE);
uint32_t rețea_întreg(uint32_t VALUE);
uint16_t 장치차례짧은수(uint16_t VALUE);
uint32_t mobil_ordine_întreg(uint32_t VALUE);
#ifdef __cplusplus
}
#endif
#endif
