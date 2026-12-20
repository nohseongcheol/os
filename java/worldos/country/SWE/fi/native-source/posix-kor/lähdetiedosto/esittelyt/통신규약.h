#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int Luo_päätepiste(int 주소체계, int 통신종류, int työ_numero);
int BIND_OSOITE(int 파일서술자, const struct sockaddr *OSOITE, socklen_t OSOITE_kesto);
ssize_t lähettää_datagrammi_data(int 파일서술자, const void *data, size_t tavu_LASKE, int Asetukset,
               const struct sockaddr *OSOITE, socklen_t OSOITE_kesto);
ssize_t saada_datagrammi_data(int 파일서술자, void *data, size_t tavu_LASKE, int Asetukset,
                 struct sockaddr *OSOITE, socklen_t *OSOITE_kesto);
int lukea_vastake_OSOITE(int 파일서술자, struct sockaddr *OSOITE, socklen_t *OSOITE_kesto);
int muuttaa_verkko_Asetukset(int 파일서술자, int kerros_ARVO_e65604ef, int Asetukset_nimi, const void *ARVO, socklen_t ARVO_kesto);
int jäsentää_verkkotunnus(int 주소체계, const char *merkkijono_ARVO, void *OSOITE);
const char *muoto_verkkotunnus(int 주소체계, const void *OSOITE, char *merkkijono_ARVO, socklen_t kapasiteetti_ARVO);
uint16_t 망차례짧은수(uint16_t ARVO);
uint32_t verkko_kokonaisluku(uint32_t ARVO);
uint16_t 장치차례짧은수(uint16_t ARVO);
uint32_t laite_tilata_kokonaisluku(uint32_t ARVO);
#ifdef __cplusplus
}
#endif
#endif
