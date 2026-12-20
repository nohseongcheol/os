#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int ತೆರೆ(const char *ಮಾರ್ಗ, int ಸ್ಥಿತಿ, ...) {
    if ((ಸ್ಥಿತಿ & O_CREAT)
#ifdef O_TMPFILE
        || (ಸ್ಥಿತಿ & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list ಆದೇಶದ_ಆರ್ಗ್ಯುಮೆಂಟುಗಳು;
        va_start(ಆದೇಶದ_ಆರ್ಗ್ಯುಮೆಂಟುಗಳು, ಸ್ಥಿತಿ);
        mode_t ಸಿದ್ಧತೆಗಳು = va_arg(ಆದೇಶದ_ಆರ್ಗ್ಯುಮೆಂಟುಗಳು, mode_t);
        va_end(ಆದೇಶದ_ಆರ್ಗ್ಯುಮೆಂಟುಗಳು);
        return (open)(ಮಾರ್ಗ, ಸ್ಥಿತಿ, ಸಿದ್ಧತೆಗಳು);
    }
    return (open)(ಮಾರ್ಗ, ಸ್ಥಿತಿ);
}

static inline ssize_t ಓದು(int ಕಡತ, void *ಡೇಟಾ, size_t ಗಾತ್ರ) {
    return (read)(ಕಡತ, ಡೇಟಾ, ಗಾತ್ರ);
}

static inline ssize_t ಬರೆ(int ಕಡತ, const void *ಡೇಟಾ, size_t ಗಾತ್ರ) {
    return (write)(ಕಡತ, ಡೇಟಾ, ಗಾತ್ರ);
}

static inline int ಮುಚ್ಚು(int ಕಡತ) {
    return (close)(ಕಡತ);
}

static inline off_t ಕಡತದಸ್ಥಾನಬದಲಿಸು(int ಕಡತ, off_t ಸ್ಥಾನ, int ಸ್ಥಿತಿ) {
    return (lseek)(ಕಡತ, ಸ್ಥಾನ, ಸ್ಥಿತಿ);
}

static inline int ಕಡತವನ್ನುಸಿಂಕ್ರೊನೈಸ್ಮಾಡು(int ಕಡತ) {
    return (fsync)(ಕಡತ);
}

static inline int ತೆಗೆದು_ಹಾಕು(const char *ಮಾರ್ಗ) {
    return (unlink)(ಮಾರ್ಗ);
}

static inline int ಸಂಪರ್ಕ_ಕಲ್ಪಿಸು(int ಕಡತ, const struct sockaddr *ಜಾಲ_ವಿಳಾಸ, socklen_t ಗಾತ್ರ) {
    return (connect)(ಕಡತ, ಜಾಲ_ವಿಳಾಸ, ಗಾತ್ರ);
}
