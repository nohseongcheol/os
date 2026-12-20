#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int 打开(const char *路径, int 方式, ...) {
    if ((方式 & O_CREAT)
#ifdef O_TMPFILE
        || (方式 & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list 参数;
        va_start(参数, 方式);
        mode_t 设置 = va_arg(参数, mode_t);
        va_end(参数);
        return (open)(路径, 方式, 设置);
    }
    return (open)(路径, 方式);
}

static inline ssize_t 读取字节(int 文件, void *数据, size_t 大小) {
    return (read)(文件, 数据, 大小);
}

static inline ssize_t 写入(int 文件, const void *数据, size_t 大小) {
    return (write)(文件, 数据, 大小);
}

static inline int 关闭(int 文件) {
    return (close)(文件);
}

static inline off_t 定位(int 文件, off_t 位置, int 方式) {
    return (lseek)(文件, 位置, 方式);
}

static inline int 同步(int 文件) {
    return (fsync)(文件);
}

static inline int 删除(const char *路径) {
    return (unlink)(路径);
}

static inline int 连接(int 文件, const struct sockaddr *地址, socklen_t 大小) {
    return (connect)(文件, 地址, 大小);
}
