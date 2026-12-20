#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int 開啟(const char *路徑, int 方式, ...) {
    if ((方式 & O_CREAT)
#ifdef O_TMPFILE
        || (方式 & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list 引數;
        va_start(引數, 方式);
        mode_t 設定 = va_arg(引數, mode_t);
        va_end(引數);
        return (open)(路徑, 方式, 設定);
    }
    return (open)(路徑, 方式);
}

static inline ssize_t 讀取位元組(int 檔案, void *資料, size_t 大小) {
    return (read)(檔案, 資料, 大小);
}

static inline ssize_t 寫入(int 檔案, const void *資料, size_t 大小) {
    return (write)(檔案, 資料, 大小);
}

static inline int 關閉(int 檔案) {
    return (close)(檔案);
}

static inline off_t 定位(int 檔案, off_t 位置, int 方式) {
    return (lseek)(檔案, 位置, 方式);
}

static inline int 同步(int 檔案) {
    return (fsync)(檔案);
}

static inline int 刪除(const char *路徑) {
    return (unlink)(路徑);
}

static inline int 連線(int 檔案, const struct sockaddr *位址, socklen_t 大小) {
    return (connect)(檔案, 位址, 大小);
}
