#ifndef nativo_rete_Intestazione
#define nativo_rete_Intestazione
#include <stdint.h>
#include <stddef.h>
void Prepara_rete(void);
void ispezionaRete(void);
int Crea_socket_endpoint(int TIPO_area);
int NET_BIND(int handle_di_file, uint32_t e_mail, unsigned numero_di_porta);
int NET_essere_in_ascolto(int handle_di_file);
void riusaIndirizzoDelSocket(int handle_di_file);
int NET_CONNETTI(int handle_di_file, uint32_t e_mail, unsigned numero_di_porta);
int NET_accettare(int handle_di_file);
int leggiDallaRete(int handle_di_file, void *dati, unsigned articolo_CONTA_NUMERI);
int NET_scrivere(int handle_di_file, const void *dati, unsigned articolo_CONTA_NUMERI);
int inviare_datagramma(int handle_di_file, const void *dati, unsigned articolo_CONTA_NUMERI, uint32_t e_mail, unsigned numero_di_porta);
int ricevere_datagramma(int handle_di_file, void *dati, unsigned articolo_CONTA_NUMERI);
unsigned rete_numero_di_porta(int handle_di_file);
unsigned peer_numero_di_porta(int handle_di_file);
uint32_t NET_peer_e_mail(int handle_di_file);
void Chiudi_rete(int handle_di_file);
int trasferimento_di_file_controllo(int Azione);
void ispezionaTrasferimentoDiFile(void);
uint32_t leggiStatoDellaRete(unsigned voce_VALORE, unsigned INDICE);
int configurare_rete(unsigned Azione, uint32_t e_mail, uint32_t maschera_VALORE, uint32_t gateway_VALORE);
int START_risposta_test(uint32_t e_mail, unsigned ordine_VALORE);
int leggiRispostaDiProva(unsigned voce_VALORE);
#endif
