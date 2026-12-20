#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int BIND_àdírẹ́ẹ̀sì(int 파일서술자, const struct sockaddr *àdírẹ́ẹ̀sì, socklen_t àdírẹ́ẹ̀sì_gígùn);
ssize_t 자료전문보내기(int 파일서술자, const void *détà, size_t 바이트수, int Àwọn_ààtò,
               const struct sockaddr *àdírẹ́ẹ̀sì, socklen_t àdírẹ́ẹ̀sì_gígùn);
ssize_t 자료전문받기(int 파일서술자, void *détà, size_t 바이트수, int Àwọn_ààtò,
                 struct sockaddr *àdírẹ́ẹ̀sì, socklen_t *àdírẹ́ẹ̀sì_gígùn);
int 통신주소읽기(int 파일서술자, struct sockaddr *àdírẹ́ẹ̀sì, socklen_t *àdírẹ́ẹ̀sì_gígùn);
int ṣàyípadà_Alásopọ̀_Àwọn_ààtò(int 파일서술자, int ìpele_iye, int Àwọn_ààtò_orúkọ, const void *iye, socklen_t iye_gígùn);
int ìpínsíwẹ́wẹ́_Alásopọ̀_àdírẹ́ẹ̀sì(int 주소체계, const char *fọ́nrán_iye, void *àdírẹ́ẹ̀sì);
const char *ìgúnrégé_Alásopọ̀_àdírẹ́ẹ̀sì(int 주소체계, const void *àdírẹ́ẹ̀sì, char *fọ́nrán_iye, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t iye);
uint32_t Alásopọ̀_nọ́ńbà_odindi(uint32_t iye);
uint16_t 장치차례짧은수(uint16_t iye);
uint32_t ohun_èlò_ìtodátà_nọ́ńbà_odindi(uint32_t iye);
#ifdef __cplusplus
}
#endif
#endif
