#ifndef JKOROS_STRING_H
#define JKOROS_STRING_H
#include <stddef.h>
size_t strlen(const char *سلسلة_قيمة);
int strcmp(const char *الكاميرا_الأمامية_قيمة, const char *عودة_قيمة);
int memcmp(const void *الكاميرا_الأمامية_قيمة, const void *عودة_قيمة, size_t عدد_البايتات);
void *memcpy(void *وجهة_قيمة, const void *الأصل, size_t عدد_البايتات);
void *memset(void *وجهة_قيمة, int قيمة, size_t عدد_البايتات);
#endif
