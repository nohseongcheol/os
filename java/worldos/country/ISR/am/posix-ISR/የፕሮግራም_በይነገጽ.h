#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int መክፈቻ(const char *መተላለፊያ, int የአሠራሩ_ዘዴ, ...) {
    if ((የአሠራሩ_ዘዴ & O_CREAT)
#ifdef O_TMPFILE
        || (የአሠራሩ_ዘዴ & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list የፕሮግራም_ግቤቶች;
        va_start(የፕሮግራም_ግቤቶች, የአሠራሩ_ዘዴ);
        mode_t ማሰናጃዎች = va_arg(የፕሮግራም_ግቤቶች, mode_t);
        va_end(የፕሮግራም_ግቤቶች);
        return (open)(መተላለፊያ, የአሠራሩ_ዘዴ, ማሰናጃዎች);
    }
    return (open)(መተላለፊያ, የአሠራሩ_ዘዴ);
}

static inline ssize_t ማንበቢያ(int ፋይል, void *ውሂብ, size_t መጠን) {
    return (read)(ፋይል, ውሂብ, መጠን);
}

static inline ssize_t መጻፊያ(int ፋይል, const void *ውሂብ, size_t መጠን) {
    return (write)(ፋይል, ውሂብ, መጠን);
}

static inline int መዝጊያ(int ፋይል) {
    return (close)(ፋይል);
}

static inline off_t የፋይል_ቦታ_ቀይር(int ፋይል, off_t አካባቢ, int የአሠራሩ_ዘዴ) {
    return (lseek)(ፋይል, አካባቢ, የአሠራሩ_ዘዴ);
}

static inline int የፋይል_ጽሑፍን_በዲስክ_አስቀምጥ(int ፋይል) {
    return (fsync)(ፋይል);
}

static inline int ማስወገጃ(const char *መተላለፊያ) {
    return (unlink)(መተላለፊያ);
}

static inline int መገናኛ(int ፋይል, const struct sockaddr *የአውታረመረብ_አድራሻ, socklen_t መጠን) {
    return (connect)(ፋይል, የአውታረመረብ_አድራሻ, መጠን);
}
