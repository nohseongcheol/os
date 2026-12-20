#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int BIND_aderesi(int 파일서술자, const struct sockaddr *aderesi, socklen_t aderesi_uburebure);
ssize_t 자료전문보내기(int 파일서술자, const void *amakurushingiro, size_t 바이트수, int Amagenamiterere,
               const struct sockaddr *aderesi, socklen_t aderesi_uburebure);
ssize_t 자료전문받기(int 파일서술자, void *amakurushingiro, size_t 바이트수, int Amagenamiterere,
                 struct sockaddr *aderesi, socklen_t *aderesi_uburebure);
int 통신주소읽기(int 파일서술자, struct sockaddr *aderesi, socklen_t *aderesi_uburebure);
int guhindura_Urusobemiyoboro_Amagenamiterere(int 파일서술자, int akugara_agaciro, int Amagenamiterere_izina, const void *agaciro, socklen_t agaciro_uburebure);
int gusesengura_Urusobemiyoboro_aderesi(int 주소체계, const char *igicenteruro_agaciro, void *aderesi);
const char *imiterere_Urusobemiyoboro_aderesi(int 주소체계, const void *aderesi, char *igicenteruro_agaciro, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t agaciro);
uint32_t Urusobemiyoboro_umubare_wuzuye(uint32_t agaciro);
uint16_t 장치차례짧은수(uint16_t agaciro);
uint32_t igendanwa_umujyo_umubare_wuzuye(uint32_t agaciro);
#ifdef __cplusplus
}
#endif
#endif
