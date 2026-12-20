#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int Crear_extrem(int 주소체계, int 통신종류, int 규약번호);
int enllaçar_ADREÇA(int 파일서술자, const struct sockaddr *Adreça, socklen_t ADREÇA_durada);
ssize_t 자료전문보내기(int 파일서술자, const void *dades, size_t byte_COMPT, int Ajusts,
               const struct sockaddr *Adreça, socklen_t ADREÇA_durada);
ssize_t 자료전문받기(int 파일서술자, void *dades, size_t byte_COMPT, int Ajusts,
                 struct sockaddr *Adreça, socklen_t *ADREÇA_durada);
int 통신주소읽기(int 파일서술자, struct sockaddr *Adreça, socklen_t *ADREÇA_durada);
int canviar_xarxa_Configuració(int 파일서술자, int capa_VALOR, int Configuració_nom, const void *VALOR, socklen_t VALOR_durada);
int analitzar_xarxa_ADREÇA(int 주소체계, const char *cadena_VALOR, void *Adreça);
const char *format_xarxa_ADREÇA(int 주소체계, const void *Adreça, char *cadena_VALOR, socklen_t capacitat_VALOR);
uint16_t 망차례짧은수(uint16_t VALOR);
uint32_t 망차례정수(uint32_t VALOR);
uint16_t 장치차례짧은수(uint16_t VALOR);
uint32_t 장치차례정수(uint32_t VALOR);
#ifdef __cplusplus
}
#endif
#endif
