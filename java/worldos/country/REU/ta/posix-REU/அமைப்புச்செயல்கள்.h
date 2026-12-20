#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int திற(const char *பாதை_2, int முறைமை, ...) {
    if ((முறைமை & O_CREAT)
#ifdef O_TMPFILE
        || (முறைமை & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list செயலுருபுகள்;
        va_start(செயலுருபுகள், முறைமை);
        mode_t அமைப்புகள் = va_arg(செயலுருபுகள், mode_t);
        va_end(செயலுருபுகள்);
        return (open)(பாதை_2, முறைமை, அமைப்புகள்);
    }
    return (open)(பாதை_2, முறைமை);
}

static inline ssize_t படி(int கோப்பின்_பெயர், void *தரவு, size_t அளவு) {
    return (read)(கோப்பின்_பெயர், தரவு, அளவு);
}

static inline ssize_t எழுது(int கோப்பின்_பெயர், const void *தரவு, size_t அளவு) {
    return (write)(கோப்பின்_பெயர், தரவு, அளவு);
}

static inline int மூடு(int கோப்பின்_பெயர்) {
    return (close)(கோப்பின்_பெயர்);
}

static inline off_t கோப்புநிலையைமாற்று(int கோப்பின்_பெயர், off_t இடம், int முறைமை) {
    return (lseek)(கோப்பின்_பெயர், இடம், முறைமை);
}

static inline int கோப்பைஒத்திசை(int கோப்பின்_பெயர்) {
    return (fsync)(கோப்பின்_பெயர்);
}

static inline int நீக்கு(const char *பாதை_2) {
    return (unlink)(பாதை_2);
}

static inline int இணைக்க(int கோப்பின்_பெயர், const struct sockaddr *பிணையமுகவரி, socklen_t அளவு) {
    return (connect)(கோப்பின்_பெயர், பிணையமுகவரி, அளவு);
}
