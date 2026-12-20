#ifndef systeemeigen_bekabeld_net_header
#define systeemeigen_bekabeld_net_header
#include "lwip/netif.h"
int heeftBekabeldApparaat(void);
err_t Bereid_voor_bekabeld_net(struct netif *);
void inspecteerBekabeldNetwerk(struct netif *);
uint32_t bekabeld_net_Statistieken(unsigned);
#endif
