#include <BestandsABI.h>
#include "Bellen_grens.h"

int foutnummer;
int aanroepresultaat(int resultaat) {
    if (resultaat < 0) { foutnummer = -resultaat; return -1; }
    return resultaat;
}
int open_Bestand(const char *Bestand_invoer_naam, int open_Instellingen, ...) {
    mode_t toekenning_machtiging = 0;
    if (open_Instellingen & O_CREAT) {
        __builtin_va_list argumenten;
        __builtin_va_start(argumenten, open_Instellingen);
        toekenning_machtiging = __builtin_va_arg(argumenten, mode_t);
        __builtin_va_end(argumenten);
    }
    return aanroepresultaat(jkoros_syscall(30, (int)Bestand_invoer_naam, open_Instellingen, toekenning_machtiging, 0, 0));
}
int maken_Bestand(const char *Bestand_invoer_naam, mode_t toekenning_machtiging) { return open_Bestand(Bestand_invoer_naam, O_WRONLY | O_CREAT | O_TRUNC, toekenning_machtiging); }
ssize_t leesBestandsgegevens(int bestandsdescriptor, void *gegevens, size_t byte_AANTAL) {
    return aanroepresultaat(jkoros_syscall(31, bestandsdescriptor, (int)gegevens, byte_AANTAL, 0, 0));
}
ssize_t schrijven_Bestand_gegevens(int bestandsdescriptor, const void *gegevens, size_t byte_AANTAL) {
    return aanroepresultaat(jkoros_syscall(32, bestandsdescriptor, (int)gegevens, byte_AANTAL, 0, 0));
}
int Sluiten_Bestand(int bestandsdescriptor) { return aanroepresultaat(jkoros_syscall(33, bestandsdescriptor, 0, 0, 0, 0)); }
off_t zoeken_Bestand(int bestandsdescriptor, off_t VERSCHUIVING_WAARDE, int Taken_wortel) {
    return aanroepresultaat(jkoros_syscall(34, bestandsdescriptor, VERSCHUIVING_WAARDE, Taken_wortel, 0, 0));
}
int dupliceerBestandsdescriptor(int bestandsdescriptor) { return aanroepresultaat(jkoros_syscall(35, bestandsdescriptor, 0, 0, 0, 0)); }
int dupliceerBestandsdescriptorOpPositie(int bestandsdescriptor, int nieuweDescriptor) { return aanroepresultaat(jkoros_syscall(36, bestandsdescriptor, nieuweDescriptor, 0, 0, 0)); }
int leesBestandsstatus(int bestandsdescriptor, struct stat *Status_WAARDE) { return aanroepresultaat(jkoros_syscall(37, bestandsdescriptor, (int)Status_WAARDE, 0, 0, 0)); }
int verwijderen_Bestand_invoer_naam(const char *Bestand_invoer_naam) { return aanroepresultaat(jkoros_syscall(38, (int)Bestand_invoer_naam, 0, 0, 0, 0)); }
int set_Bestand_tijdsduur(int bestandsdescriptor, off_t byte_AANTAL) { return aanroepresultaat(jkoros_syscall(39, bestandsdescriptor, byte_AANTAL, 0, 0, 0)); }
int doorvoeren_Files(int bestandsdescriptor) { return aanroepresultaat(jkoros_syscall(47, bestandsdescriptor, 0, 0, 0, 0)); }
int beheerBestandsdescriptor(int bestandsdescriptor, int opdracht, ...) {
    int WAARDE = 0;
    if (opdracht == F_DUPFD || opdracht == F_DUPFD_CLOEXEC || opdracht == F_SETFD || opdracht == F_SETFL) {
        __builtin_va_list argumenten;
        __builtin_va_start(argumenten, opdracht); WAARDE = __builtin_va_arg(argumenten, int); __builtin_va_end(argumenten);
    }
    return aanroepresultaat(jkoros_syscall(40, bestandsdescriptor, opdracht, WAARDE, 0, 0));
}

int open(const char *Bestand_invoer_naam, int open_Instellingen, ...) {
    mode_t toekenning_machtiging = 0;
    if (open_Instellingen & O_CREAT) {
        __builtin_va_list argumenten;
        __builtin_va_start(argumenten, open_Instellingen);
        toekenning_machtiging = __builtin_va_arg(argumenten, mode_t);
        __builtin_va_end(argumenten);
    }
    return open_Bestand(Bestand_invoer_naam, open_Instellingen, toekenning_machtiging);
}
int creat(const char *Bestand_invoer_naam, mode_t toekenning_machtiging) {
    return maken_Bestand(Bestand_invoer_naam, toekenning_machtiging);
}
ssize_t read(int bestandsdescriptor, void *gegevens, size_t byte_AANTAL) {
    return leesBestandsgegevens(bestandsdescriptor, gegevens, byte_AANTAL);
}
ssize_t write(int bestandsdescriptor, const void *gegevens, size_t byte_AANTAL) {
    return schrijven_Bestand_gegevens(bestandsdescriptor, gegevens, byte_AANTAL);
}
int close(int bestandsdescriptor) {
    return Sluiten_Bestand(bestandsdescriptor);
}
off_t lseek(int bestandsdescriptor, off_t VERSCHUIVING_WAARDE, int Taken_wortel) {
    return zoeken_Bestand(bestandsdescriptor, VERSCHUIVING_WAARDE, Taken_wortel);
}
int dup(int bestandsdescriptor) {
    return dupliceerBestandsdescriptor(bestandsdescriptor);
}
int dup2(int bestandsdescriptor, int nieuweDescriptor) {
    return dupliceerBestandsdescriptorOpPositie(bestandsdescriptor, nieuweDescriptor);
}
int unlink(const char *Bestand_invoer_naam) {
    return verwijderen_Bestand_invoer_naam(Bestand_invoer_naam);
}
int ftruncate(int bestandsdescriptor, off_t byte_AANTAL) {
    return set_Bestand_tijdsduur(bestandsdescriptor, byte_AANTAL);
}
int fsync(int bestandsdescriptor) {
    return doorvoeren_Files(bestandsdescriptor);
}
int fstat(int bestandsdescriptor, struct stat *Status_WAARDE) {
    return leesBestandsstatus(bestandsdescriptor, Status_WAARDE);
}
int fcntl(int bestandsdescriptor, int opdracht, ...) {
    int WAARDE = 0;
    if (opdracht == F_DUPFD || opdracht == F_DUPFD_CLOEXEC || opdracht == F_SETFD || opdracht == F_SETFL) {
        __builtin_va_list argumenten;
        __builtin_va_start(argumenten, opdracht); WAARDE = __builtin_va_arg(argumenten, int); __builtin_va_end(argumenten);
    }
    return beheerBestandsdescriptor(bestandsdescriptor, opdracht, WAARDE);
}
