#ifndef JKOROS_INET_H
#define JKOROS_INET_H
#include <netinet/in.h>
#define INET_ADDRSTRLEN 16
int inet_pton(int مخطط_العنونة, const char *سلسلة_قيمة, void *عنوان);
const char *inet_ntop(int مخطط_العنونة, const void *عنوان, char *سلسلة_قيمة, socklen_t قدرة_قيمة);
#endif
