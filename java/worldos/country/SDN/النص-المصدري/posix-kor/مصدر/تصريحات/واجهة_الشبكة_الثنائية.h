#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int فتح_المشارك(int مخطط_العنونة, int نوع_الشبكة, int عقد_رقم);
int يربط_عنوان(int واصف_الملف, const struct sockaddr *عنوان, socklen_t طول_العنوان);
ssize_t يرسل_مخطط_بيانات_بيانات(int واصف_الملف, const void *بيانات, size_t عدد_البايتات, int إعدادات,
               const struct sockaddr *عنوان, socklen_t طول_العنوان);
ssize_t يستلم_مخطط_بيانات_بيانات(int واصف_الملف, void *بيانات, size_t عدد_البايتات, int إعدادات,
                 struct sockaddr *عنوان, socklen_t *طول_العنوان);
int يقرأ_مأخذ_التوصيل_عنوان(int واصف_الملف, struct sockaddr *عنوان, socklen_t *طول_العنوان);
int يغيّر_شبكة_إعدادات(int واصف_الملف, int طبقة_قيمة, int إعدادات_اسم, const void *قيمة, socklen_t طول_القيمة);
int يوزّع_معرف_الشبكة(int مخطط_العنونة, const char *سلسلة_قيمة, void *عنوان);
const char *ينسق_معرف_الشبكة(int مخطط_العنونة, const void *عنوان, char *سلسلة_قيمة, socklen_t قدرة_قيمة);
uint16_t عدد_قصير_بترتيب_الشبكة(uint16_t قيمة);
uint32_t شبكة_عدد_صحيح(uint32_t قيمة);
uint16_t عدد_قصير_بترتيب_الجهاز(uint16_t قيمة);
uint32_t جهاز_أمر_عدد_صحيح(uint32_t قيمة);
#ifdef __cplusplus
}
#endif
#endif
