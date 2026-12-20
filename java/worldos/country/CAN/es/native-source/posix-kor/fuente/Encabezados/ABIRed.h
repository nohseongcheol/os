#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int crearExtremo(int esquemaDirección, int claseTipoRed, int númeroContrato);
int asociarDirección(int descriptorArchivo, const struct sockaddr *dirección, socklen_t longitudDirección);
ssize_t enviarDatosDatagrama(int descriptorArchivo, const void *Datos, size_t númeroElementosByte, int ajustes,
               const struct sockaddr *dirección, socklen_t longitudDirección);
ssize_t recibirDatosDatagrama(int descriptorArchivo, void *Datos, size_t númeroElementosByte, int ajustes,
                 struct sockaddr *dirección, socklen_t *longitudDirección);
int leerDirecciónConectorRed(int descriptorArchivo, struct sockaddr *dirección, socklen_t *longitudDirección);
int cambiarAjustesRed(int descriptorArchivo, int valorCapa, int nombreAjustes, const void *valor, socklen_t longitudValor);
int analizarDirecciónRed(int esquemaDirección, const char *Cadena, void *dirección);
const char *direcciónRedFormato(int esquemaDirección, const void *dirección, char *Cadena, socklen_t valorCapacidad);
uint16_t cortoRed(uint16_t valor);
uint32_t enteroValorRed(uint32_t valor);
uint16_t cortoOrdenDispositivo(uint16_t valor);
uint32_t enteroValorOrdenDispositivo(uint32_t valor);
#ifdef __cplusplus
}
#endif
#endif
