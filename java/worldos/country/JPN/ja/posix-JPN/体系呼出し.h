#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int 開く(const char *経路, int 方式, ...) {
    if ((方式 & O_CREAT)
#ifdef O_TMPFILE
        || (方式 & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list 引数;
        va_start(引数, 方式);
        mode_t 設定 = va_arg(引数, mode_t);
        va_end(引数);
        return (open)(経路, 方式, 設定);
    }
    return (open)(経路, 方式);
}

static inline ssize_t 読む(int 文書, void *資料, size_t 大きさ) {
    return (read)(文書, 資料, 大きさ);
}

static inline ssize_t 書く(int 文書, const void *資料, size_t 大きさ) {
    return (write)(文書, 資料, 大きさ);
}

static inline int 閉じる(int 文書) {
    return (close)(文書);
}

static inline off_t 位置を移す(int 文書, off_t 位置, int 方式) {
    return (lseek)(文書, 位置, 方式);
}

static inline int 記録を同期する(int 文書) {
    return (fsync)(文書);
}

static inline int 削除する(const char *経路) {
    return (unlink)(経路);
}

static inline int 接続する(int 文書, const struct sockaddr *住所, socklen_t 大きさ) {
    return (connect)(文書, 住所, 大きさ);
}
