#ifndef JKOROS_SOCKET_H
#define JKOROS_SOCKET_H
#include <sys/types.h>
typedef unsigned int socklen_t;
typedef unsigned short sa_family_t;
struct sockaddr { sa_family_t sa_family; char sa_data[14]; };
#define AF_INET 2
#define SOCK_STREAM 1
#define SOCK_DGRAM 2
#define MSG_DONTWAIT 64
#define SOL_SOCKET 1
#define SO_RCVTIMEO 20
int socket(int مخطط_العنونة, int نوع_الشبكة, int عقد_رقم);
int bind(int واصف_الملف, const struct sockaddr *عنوان, socklen_t طول_العنوان);
ssize_t sendto(int واصف_الملف, const void *بيانات, size_t عدد_البايتات, int إعدادات,
               const struct sockaddr *عنوان, socklen_t طول_العنوان);
ssize_t recvfrom(int واصف_الملف, void *بيانات, size_t عدد_البايتات, int إعدادات,
                 struct sockaddr *عنوان, socklen_t *طول_العنوان);
int getsockname(int واصف_الملف, struct sockaddr *عنوان, socklen_t *طول_العنوان);
int setsockopt(int واصف_الملف, int طبقة_قيمة, int إعدادات_اسم, const void *قيمة, socklen_t طول_القيمة);
#endif
