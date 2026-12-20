#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int 開檔案(const char *檔案路徑, int 開檔模式, ...) {
    if ((開檔模式 & O_CREAT)
#ifdef O_TMPFILE
        || (開檔模式 & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list 指令參數;
        va_start(指令參數, 開檔模式);
        mode_t 執行設定 = va_arg(指令參數, mode_t);
        va_end(指令參數);
        return (open)(檔案路徑, 開檔模式, 執行設定);
    }
    return (open)(檔案路徑, 開檔模式);
}

static inline ssize_t 讀取位元組(int 檔案, void *位元組資料, size_t 檔案大小) {
    return (read)(檔案, 位元組資料, 檔案大小);
}

static inline ssize_t 寫入位元組(int 檔案, const void *位元組資料, size_t 檔案大小) {
    return (write)(檔案, 位元組資料, 檔案大小);
}

static inline int 閂檔案(int 檔案) {
    return (close)(檔案);
}

static inline off_t 移動檔案位置(int 檔案, off_t 檔案位置, int 開檔模式) {
    return (lseek)(檔案, 檔案位置, 開檔模式);
}

static inline int 同步檔案(int 檔案) {
    return (fsync)(檔案);
}

static inline int 刪除檔案(const char *檔案路徑) {
    return (unlink)(檔案路徑);
}

static inline int 連線到主機(int 檔案, const struct sockaddr *網絡位址, socklen_t 檔案大小) {
    return (connect)(檔案, 網絡位址, 檔案大小);
}
