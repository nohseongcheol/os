#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int BOG_LAMOQ_manzil(int 파일서술자, const struct sockaddr *manzil, socklen_t manzil_uzunlik);
ssize_t 자료전문보내기(int 파일서술자, const void *ma_lumotlar, size_t bayt_COUNT, int Moslamalar,
               const struct sockaddr *manzil, socklen_t manzil_uzunlik);
ssize_t 자료전문받기(int 파일서술자, void *ma_lumotlar, size_t bayt_COUNT, int Moslamalar,
                 struct sockaddr *manzil, socklen_t *manzil_uzunlik);
int 통신주소읽기(int 파일서술자, struct sockaddr *manzil, socklen_t *manzil_uzunlik);
int o_zgartirmoq_Tarmoq_Sozlamalar(int 파일서술자, int qatlam_VALUE, int Sozlamalar_nom, const void *VALUE, socklen_t VALUE_uzunlik);
int tahlil_qilmoq_Tarmoq_manzil(int 주소체계, const char *satr_VALUE, void *manzil);
const char *format_Tarmoq_manzil(int 주소체계, const void *manzil, char *satr_VALUE, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t VALUE);
uint32_t Tarmoq_butun_son(uint32_t VALUE);
uint16_t 장치차례짧은수(uint16_t VALUE);
uint32_t qurilma_tartib_butun_son(uint32_t VALUE);
#ifdef __cplusplus
}
#endif
#endif
