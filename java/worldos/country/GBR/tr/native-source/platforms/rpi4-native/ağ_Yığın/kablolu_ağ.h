#ifndef yerel_kablolu_ağ_Başlık
#define yerel_kablolu_ağ_Başlık
#include "lwip/netif.h"
int kabloluAygıtVarMı(void);
err_t Hazırlan_kablolu_ağ(struct netif *);
void kabloluAğıİncele(struct netif *);
uint32_t kablolu_ağ_İstatistik(unsigned);
#endif
