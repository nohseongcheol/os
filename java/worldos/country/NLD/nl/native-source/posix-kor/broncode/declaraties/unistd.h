#ifndef JKOROS_UNISTD_H
#define JKOROS_UNISTD_H
#include <sys/types.h>
#define STDIN_FILENO 0
#define STDOUT_FILENO 1
#define STDERR_FILENO 2
#define SEEK_SET 0
#define SEEK_CUR 1
#define SEEK_END 2
ssize_t read(int bestandsdescriptor, void *gegevens, size_t byte_AANTAL);
ssize_t write(int bestandsdescriptor, const void *gegevens, size_t byte_AANTAL);
int close(int bestandsdescriptor);
off_t lseek(int bestandsdescriptor, off_t VERSCHUIVING_WAARDE, int Taken_wortel);
int dup(int bestandsdescriptor);
int dup2(int bestandsdescriptor, int nieuweDescriptor);
int unlink(const char *Bestand_invoer_naam);
int ftruncate(int bestandsdescriptor, off_t byte_AANTAL);
int fsync(int bestandsdescriptor);
void _exit(int afsluitcode) __attribute__((noreturn));
#endif
