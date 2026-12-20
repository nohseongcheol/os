#ifndef JKOROS_INET_H
#define JKOROS_INET_H
#include <netinet/in.h>
#define INET_ADDRSTRLEN 16
int inet_pton(int adreslemeDüzeni, const char *dize_değer, void *ADRES);
const char *inet_ntop(int adreslemeDüzeni, const void *ADRES, char *dize_değer, socklen_t kapasite_değer);
#endif
