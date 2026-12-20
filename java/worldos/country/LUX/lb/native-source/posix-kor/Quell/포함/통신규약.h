#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int BANNEN_Adress(int 파일서술자, const struct sockaddr *Adress, socklen_t Adress_Längt);
ssize_t 자료전문보내기(int 파일서술자, const void *Daten, size_t Byte_COUNT, int Astellungen,
               const struct sockaddr *Adress, socklen_t Adress_Längt);
ssize_t 자료전문받기(int 파일서술자, void *Daten, size_t Byte_COUNT, int Astellungen,
                 struct sockaddr *Adress, socklen_t *Adress_Längt);
int 통신주소읽기(int 파일서술자, struct sockaddr *Adress, socklen_t *Adress_Längt);
int änneren_Reseau_Astellungen(int 파일서술자, int Layer_VALUE, int Astellungen_Numm, const void *VALUE, socklen_t VALUE_Längt);
int analyséieren_Reseau_Adress(int 주소체계, const char *Zeechefolleg_VALUE, void *Adress);
const char *Format_Reseau_Adress(int 주소체계, const void *Adress, char *Zeechefolleg_VALUE, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t VALUE);
uint32_t Reseau_Ganzzuel(uint32_t VALUE);
uint16_t 장치차례짧은수(uint16_t VALUE);
uint32_t Mobil_Reiefolleg_Ganzzuel(uint32_t VALUE);
#ifdef __cplusplus
}
#endif
#endif
