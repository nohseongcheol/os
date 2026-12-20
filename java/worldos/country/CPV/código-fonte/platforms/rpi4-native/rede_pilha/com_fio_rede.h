#ifndef nativo_com_fio_rede_Cabeçalho
#define nativo_com_fio_rede_Cabeçalho
#include "lwip/netif.h"
int temDispositivoComCabo(void);
err_t Preparar_com_fio_rede(struct netif *);
void inspecionarRedePorCabo(struct netif *);
uint32_t com_fio_rede_Estatísticas(unsigned);
#endif
