#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int cipta_peserta(int 주소체계, int 통신종류, int 규약번호);
int ikat_e_mel(int 파일서술자, const struct sockaddr *e_mel, socklen_t e_mel_kepanjangan);
ssize_t 자료전문보내기(int 파일서술자, const void *data, size_t bait_COUNT, int Tetapan,
               const struct sockaddr *e_mel, socklen_t e_mel_kepanjangan);
ssize_t 자료전문받기(int 파일서술자, void *data, size_t bait_COUNT, int Tetapan,
                 struct sockaddr *e_mel, socklen_t *e_mel_kepanjangan);
int 통신주소읽기(int 파일서술자, struct sockaddr *e_mel, socklen_t *e_mel_kepanjangan);
int ubah_rangkaian_Seting(int 파일서술자, int lapisan_VALUE, int Seting_nama, const void *VALUE, socklen_t VALUE_kepanjangan);
int hurai_rangkaian_e_mel(int 주소체계, const char *rentetan_VALUE, void *e_mel);
const char *format_rangkaian_e_mel(int 주소체계, const void *e_mel, char *rentetan_VALUE, socklen_t kapasiti_VALUE);
uint16_t 망차례짧은수(uint16_t VALUE);
uint32_t rangkaian_integer(uint32_t VALUE);
uint16_t 장치차례짧은수(uint16_t VALUE);
uint32_t peranti_tertib_integer(uint32_t VALUE);
#ifdef __cplusplus
}
#endif
#endif
