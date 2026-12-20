#ifndef собственный_проводной_сеть_Заголовок
#define собственный_проводной_сеть_Заголовок
#include "lwip/netif.h"
int естьПроводноеУстройство(void);
err_t Подготовить_проводной_сеть(struct netif *);
void проверитьПроводнуюСеть(struct netif *);
uint32_t проводной_сеть_Статистика(unsigned);
#endif
