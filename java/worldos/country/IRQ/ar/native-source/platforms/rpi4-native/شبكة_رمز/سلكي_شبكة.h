#ifndef أصلي_سلكي_شبكة_عنوان
#define أصلي_سلكي_شبكة_عنوان
#include "lwip/netif.h"
int يوجد_جهاز_سلكي(void);
err_t إعداد_سلكي_شبكة(struct netif *);
void فحص_الشبكة_السلكية(struct netif *);
uint32_t إحصاءات_الشبكة_السلكية(unsigned);
#endif
