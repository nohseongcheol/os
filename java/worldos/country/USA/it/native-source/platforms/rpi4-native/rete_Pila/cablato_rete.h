#ifndef nativo_cablato_rete_Intestazione
#define nativo_cablato_rete_Intestazione
#include "lwip/netif.h"
int dispositivoCablatoPresente(void);
err_t Prepara_cablato_rete(struct netif *);
void ispezionaReteCablata(struct netif *);
uint32_t cablato_rete_Statistiche(unsigned);
#endif
