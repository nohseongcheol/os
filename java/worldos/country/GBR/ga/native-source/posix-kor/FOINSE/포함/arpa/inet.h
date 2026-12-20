#ifndef JKOROS_INET_H
#define JKOROS_INET_H
#include <netinet/in.h>
#define INET_ADDRSTRLEN 16
int inet_pton(int 주소체계, const char *teaghrán_VALUE, void *ADDRESS);
const char *inet_ntop(int 주소체계, const void *ADDRESS, char *teaghrán_VALUE, socklen_t acmhainn);
#endif
