#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int פתח(const char *נתיב, int מצב, ...) {
    if ((מצב & O_CREAT)
#ifdef O_TMPFILE
        || (מצב & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list ארגומנטים;
        va_start(ארגומנטים, מצב);
        mode_t הגדרות = va_arg(ארגומנטים, mode_t);
        va_end(ארגומנטים);
        return (open)(נתיב, מצב, הגדרות);
    }
    return (open)(נתיב, מצב);
}

static inline ssize_t קרא(int קובץ, void *נתונים, size_t גודל) {
    return (read)(קובץ, נתונים, גודל);
}

static inline ssize_t כתוב(int קובץ, const void *נתונים, size_t גודל) {
    return (write)(קובץ, נתונים, גודל);
}

static inline int סגירה(int קובץ) {
    return (close)(קובץ);
}

static inline off_t קביעתמיקוםבקובץ(int קובץ, off_t מיקום, int מצב) {
    return (lseek)(קובץ, מיקום, מצב);
}

static inline int סנכרוןקובץ(int קובץ) {
    return (fsync)(קובץ);
}

static inline int הסר(const char *נתיב) {
    return (unlink)(נתיב);
}

static inline int חיבור(int קובץ, const struct sockaddr *כתובת_רשת, socklen_t גודל) {
    return (connect)(קובץ, כתובת_רשת, גודל);
}
