#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int გახსნა(const char *გეზი, int რეჟიმი, ...) {
    if ((რეჟიმი & O_CREAT)
#ifdef O_TMPFILE
        || (რეჟიმი & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list ბრძანებისარგუმენტები;
        va_start(ბრძანებისარგუმენტები, რეჟიმი);
        mode_t პარამეტრები = va_arg(ბრძანებისარგუმენტები, mode_t);
        va_end(ბრძანებისარგუმენტები);
        return (open)(გეზი, რეჟიმი, პარამეტრები);
    }
    return (open)(გეზი, რეჟიმი);
}

static inline ssize_t კითხვა(int ფაილი, void *მონაცემები, size_t ზომა) {
    return (read)(ფაილი, მონაცემები, ზომა);
}

static inline ssize_t ჩაწერა(int ფაილი, const void *მონაცემები, size_t ზომა) {
    return (write)(ფაილი, მონაცემები, ზომა);
}

static inline int დახურვა(int ფაილი) {
    return (close)(ფაილი);
}

static inline off_t ფაილში_პოზიციის_დაყენება(int ფაილი, off_t პოზიციაფაილში, int რეჟიმი) {
    return (lseek)(ფაილი, პოზიციაფაილში, რეჟიმი);
}

static inline int ფაილის_სინქრონიზაცია(int ფაილი) {
    return (fsync)(ფაილი);
}

static inline int წაშლა(const char *გეზი) {
    return (unlink)(გეზი);
}

static inline int დაკავშირება(int ფაილი, const struct sockaddr *ქსელისმისამართი, socklen_t ზომა) {
    return (connect)(ფაილი, ქსელისმისამართი, ზომა);
}
