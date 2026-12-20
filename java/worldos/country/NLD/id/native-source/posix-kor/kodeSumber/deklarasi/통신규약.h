#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int Buat_peserta(int 주소체계, int 통신종류, int 규약번호);
int ikat_surel(int 파일서술자, const struct sockaddr *surel, socklen_t surel_panjang);
ssize_t 자료전문보내기(int 파일서술자, const void *data, size_t byte_COUNT, int Konfigurasi,
               const struct sockaddr *surel, socklen_t surel_panjang);
ssize_t 자료전문받기(int 파일서술자, void *data, size_t byte_COUNT, int Konfigurasi,
                 struct sockaddr *surel, socklen_t *surel_panjang);
int 통신주소읽기(int 파일서술자, struct sockaddr *surel, socklen_t *surel_panjang);
int ubah_jaringan_Pengaturan(int 파일서술자, int lapisan_VALUE, int Pengaturan_nama, const void *VALUE, socklen_t VALUE_panjang);
int urai_jaringan_surel(int 주소체계, const char *string_VALUE, void *surel);
const char *format_jaringan_surel(int 주소체계, const void *surel, char *string_VALUE, socklen_t kapasitas_VALUE);
uint16_t 망차례짧은수(uint16_t VALUE);
uint32_t jaringan_bilangan_bulat(uint32_t VALUE);
uint16_t 장치차례짧은수(uint16_t VALUE);
uint32_t Ponsel_urutan_bilangan_bulat(uint32_t VALUE);
#ifdef __cplusplus
}
#endif
#endif
