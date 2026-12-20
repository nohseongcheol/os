#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int Άνοιγμα(const char *ΔΙΑΔΡΟΜΗ, int Κατάσταση, ...) {
    if ((Κατάσταση & O_CREAT)
#ifdef O_TMPFILE
        || (Κατάσταση & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list Παράμετροι;
        va_start(Παράμετροι, Κατάσταση);
        mode_t Ρυθμίσεις = va_arg(Παράμετροι, mode_t);
        va_end(Παράμετροι);
        return (open)(ΔΙΑΔΡΟΜΗ, Κατάσταση, Ρυθμίσεις);
    }
    return (open)(ΔΙΑΔΡΟΜΗ, Κατάσταση);
}

static inline ssize_t Ανάγνωση(int Αρχείο, void *δεδομένα, size_t Μέγεθος) {
    return (read)(Αρχείο, δεδομένα, Μέγεθος);
}

static inline ssize_t Εγγραφή(int Αρχείο, const void *δεδομένα, size_t Μέγεθος) {
    return (write)(Αρχείο, δεδομένα, Μέγεθος);
}

static inline int Κλείσιμο(int Αρχείο) {
    return (close)(Αρχείο);
}

static inline off_t ορισμόςΘέσηςΑρχείου(int Αρχείο, off_t Θέση, int Κατάσταση) {
    return (lseek)(Αρχείο, Θέση, Κατάσταση);
}

static inline int συγχρονισμόςΑρχείου(int Αρχείο) {
    return (fsync)(Αρχείο);
}

static inline int Αφαίρεση(const char *ΔΙΑΔΡΟΜΗ) {
    return (unlink)(ΔΙΑΔΡΟΜΗ);
}

static inline int Σύνδεση(int Αρχείο, const struct sockaddr *διεύθυνσηΔικτύου, socklen_t Μέγεθος) {
    return (connect)(Αρχείο, διεύθυνσηΔικτύου, Μέγεθος);
}
