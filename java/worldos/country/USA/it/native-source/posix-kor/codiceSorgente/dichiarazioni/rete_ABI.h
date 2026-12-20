#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int Crea_endpoint(int schemaDiIndirizzamento, int rete_Kind, int caso_numero);
int BIND_e_mail(int File_descrittore, const struct sockaddr *e_mail, socklen_t e_mail_durata);
ssize_t inviare_datagramma_dati(int File_descrittore, const void *dati, size_t byte_CONTA_NUMERI, int Impostazioni,
               const struct sockaddr *e_mail, socklen_t e_mail_durata);
ssize_t ricevere_datagramma_dati(int File_descrittore, void *dati, size_t byte_CONTA_NUMERI, int Impostazioni,
                 struct sockaddr *e_mail, socklen_t *e_mail_durata);
int leggiIndirizzoDelSocket(int File_descrittore, struct sockaddr *e_mail, socklen_t *e_mail_durata);
int cambiare_rete_Impostazioni(int File_descrittore, int layer_VALORE, int Impostazioni_nome, const void *VALORE, socklen_t VALORE_durata);
int analizzare_ID_rete(int schemaDiIndirizzamento, const char *stringa_VALORE, void *e_mail);
const char *formato_ID_rete(int schemaDiIndirizzamento, const void *e_mail, char *stringa_VALORE, socklen_t capacità_VALORE);
uint16_t interoCortoInOrdineDiRete(uint16_t VALORE);
uint32_t rete_intero(uint32_t VALORE);
uint16_t interoCortoInOrdineDelDispositivo(uint16_t VALORE);
uint32_t cellulare_ordine_intero(uint32_t VALORE);
#ifdef __cplusplus
}
#endif
#endif
