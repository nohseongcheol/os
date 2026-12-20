#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int crear_extremo(int 주소체계, int 통신종류, int 규약번호);
int ligar_ENDEREZO(int 파일서술자, const struct sockaddr *ENDEREZO, socklen_t ENDEREZO_duración);
ssize_t 자료전문보내기(int 파일서술자, const void *datos, size_t byte_CONTAR, int Configuración,
               const struct sockaddr *ENDEREZO, socklen_t ENDEREZO_duración);
ssize_t 자료전문받기(int 파일서술자, void *datos, size_t byte_CONTAR, int Configuración,
                 struct sockaddr *ENDEREZO, socklen_t *ENDEREZO_duración);
int 통신주소읽기(int 파일서술자, struct sockaddr *ENDEREZO, socklen_t *ENDEREZO_duración);
int modificar_Rede_Configuración(int 파일서술자, int capa_VALOR, int Configuración_nome, const void *VALOR, socklen_t VALOR_duración);
int analizar_Rede_ENDEREZO(int 주소체계, const char *cadea_VALOR, void *ENDEREZO);
const char *formato_Rede_ENDEREZO(int 주소체계, const void *ENDEREZO, char *cadea_VALOR, socklen_t capacidade_VALOR);
uint16_t 망차례짧은수(uint16_t VALOR);
uint32_t Rede_número_enteiro(uint32_t VALOR);
uint16_t 장치차례짧은수(uint16_t VALOR);
uint32_t dispositivo_orde_número_enteiro(uint32_t VALOR);
#ifdef __cplusplus
}
#endif
#endif
