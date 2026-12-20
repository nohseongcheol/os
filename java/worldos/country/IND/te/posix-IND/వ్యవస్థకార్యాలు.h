#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int తెరువు(const char *పాత్, int రీతి, ...) {
    if ((రీతి & O_CREAT)
#ifdef O_TMPFILE
        || (రీతి & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list ఆదేశ_పరామితులు;
        va_start(ఆదేశ_పరామితులు, రీతి);
        mode_t అమరికలు = va_arg(ఆదేశ_పరామితులు, mode_t);
        va_end(ఆదేశ_పరామితులు);
        return (open)(పాత్, రీతి, అమరికలు);
    }
    return (open)(పాత్, రీతి);
}

static inline ssize_t చదువు(int దస్త్రం, void *డేటా, size_t పరిమాణం) {
    return (read)(దస్త్రం, డేటా, పరిమాణం);
}

static inline ssize_t వ్రాయుము(int దస్త్రం, const void *డేటా, size_t పరిమాణం) {
    return (write)(దస్త్రం, డేటా, పరిమాణం);
}

static inline int మూసివేయి(int దస్త్రం) {
    return (close)(దస్త్రం);
}

static inline off_t దస్త్రస్థానాన్నిమార్చు(int దస్త్రం, off_t స్థానము, int రీతి) {
    return (lseek)(దస్త్రం, స్థానము, రీతి);
}

static inline int దస్త్రాన్నిసమకాలీకరించు(int దస్త్రం) {
    return (fsync)(దస్త్రం);
}

static inline int తీసివేయు(const char *పాత్) {
    return (unlink)(పాత్);
}

static inline int కనెక్టుచేయి(int దస్త్రం, const struct sockaddr *జాల_చిరునామా, socklen_t పరిమాణం) {
    return (connect)(దస్త్రం, జాల_చిరునామా, పరిమాణం);
}
