#ifndef JKOROS_UNISTD_H
#define JKOROS_UNISTD_H
#include <sys/types.h>
#define STDIN_FILENO 0
#define STDOUT_FILENO 1
#define STDERR_FILENO 2
#define SEEK_SET 0
#define SEEK_CUR 1
#define SEEK_END 2
ssize_t read(int واصف_الملف, void *بيانات, size_t عدد_البايتات);
ssize_t write(int واصف_الملف, const void *بيانات, size_t عدد_البايتات);
int close(int واصف_الملف);
off_t lseek(int واصف_الملف, off_t إزاحة_قيمة, int يعرض_جذر);
int dup(int واصف_الملف);
int dup2(int واصف_الملف, int الواصف_الجديد);
int unlink(const char *ملف_إدخال_اسم);
int ftruncate(int واصف_الملف, off_t عدد_البايتات);
int fsync(int واصف_الملف);
void _exit(int التعليمة_البرمجية_للخروج) __attribute__((noreturn));
#endif
