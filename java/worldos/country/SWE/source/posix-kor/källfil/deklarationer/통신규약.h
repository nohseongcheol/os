#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int Skapa_deltagare(int 주소체계, int nätverk_variant, int jobb_nummer);
int BIND_ADRESS(int 파일서술자, const struct sockaddr *Adress, socklen_t ADRESS_längd);
ssize_t skicka_datagram_data(int 파일서술자, const void *data, size_t byte_ANTAL, int Inställningar,
               const struct sockaddr *Adress, socklen_t ADRESS_längd);
ssize_t få_datagram_data(int 파일서술자, void *data, size_t byte_ANTAL, int Inställningar,
                 struct sockaddr *Adress, socklen_t *ADRESS_längd);
int läsa_socket_ADRESS(int 파일서술자, struct sockaddr *Adress, socklen_t *ADRESS_längd);
int ändra_nätverk_Inställningar(int 파일서술자, int nivå_värde, int Inställningar_namn, const void *värde, socklen_t värde_längd);
int parsa_Nätverks_ID(int 주소체계, const char *sträng_värde, void *Adress);
const char *format_Nätverks_ID(int 주소체계, const void *Adress, char *sträng_värde, socklen_t kapacitet_värde);
uint16_t 망차례짧은수(uint16_t värde);
uint32_t nätverk_heltal(uint32_t värde);
uint16_t 장치차례짧은수(uint16_t värde);
uint32_t enhet_order_heltal(uint32_t värde);
#ifdef __cplusplus
}
#endif
#endif
