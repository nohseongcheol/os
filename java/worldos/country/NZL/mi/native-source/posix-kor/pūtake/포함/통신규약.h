#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int BIND_ADDRESS(int 파일서술자, const struct sockaddr *ADDRESS, socklen_t ADDRESS_roa);
ssize_t 자료전문보내기(int 파일서술자, const void *raraunga, size_t paita_COUNT, int Ngā_Tautuhinga,
               const struct sockaddr *ADDRESS, socklen_t ADDRESS_roa);
ssize_t 자료전문받기(int 파일서술자, void *raraunga, size_t paita_COUNT, int Ngā_Tautuhinga,
                 struct sockaddr *ADDRESS, socklen_t *ADDRESS_roa);
int 통신주소읽기(int 파일서술자, struct sockaddr *ADDRESS, socklen_t *ADDRESS_roa);
int huri_whatunga_Ngā_Tautuhinga(int 파일서술자, int apa_uara, int Ngā_Tautuhinga_ingoa, const void *uara, socklen_t uara_roa);
int poroporo_whatunga_ADDRESS(int 주소체계, const char *aho_uara, void *ADDRESS);
const char *hōputu_whatunga_ADDRESS(int 주소체계, const void *ADDRESS, char *aho_uara, socklen_t kītanga);
uint16_t 망차례짧은수(uint16_t uara);
uint32_t whatunga_tau_tōpū(uint32_t uara);
uint16_t 장치차례짧은수(uint16_t uara);
uint32_t pūkoro_whakaraupapa_tau_tōpū(uint32_t uara);
#ifdef __cplusplus
}
#endif
#endif
