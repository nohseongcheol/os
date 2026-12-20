#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int készít_végpont(int 주소체계, int hálózat_Altípus, int eset_szám);
int BIND_CÍM(int 파일서술자, const struct sockaddr *CÍM, socklen_t CÍM_hossz);
ssize_t küld_datagram_adat(int 파일서술자, const void *adat, size_t bájt_DARAB, int Beállítások,
               const struct sockaddr *CÍM, socklen_t CÍM_hossz);
ssize_t fogad_datagram_adat(int 파일서술자, void *adat, size_t bájt_DARAB, int Beállítások,
                 struct sockaddr *CÍM, socklen_t *CÍM_hossz);
int 통신주소읽기(int 파일서술자, struct sockaddr *CÍM, socklen_t *CÍM_hossz);
int módosítás_hálózat_Gépház(int 파일서술자, int réteg_ÉRTÉK, int Gépház_név, const void *ÉRTÉK, socklen_t ÉRTÉK_hossz);
int elemez_hálózati_azonosító(int 주소체계, const char *sztring_ÉRTÉK, void *CÍM);
const char *formáz_hálózati_azonosító(int 주소체계, const void *CÍM, char *sztring_ÉRTÉK, socklen_t kapacitás_ÉRTÉK);
uint16_t 망차례짧은수(uint16_t ÉRTÉK);
uint32_t hálózat_egész_szám(uint32_t ÉRTÉK);
uint16_t 장치차례짧은수(uint16_t ÉRTÉK);
uint32_t mobil_rendel_egész_szám(uint32_t ÉRTÉK);
#ifdef __cplusplus
}
#endif
#endif
