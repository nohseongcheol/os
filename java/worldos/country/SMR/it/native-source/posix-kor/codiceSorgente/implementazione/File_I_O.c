#include <File_ABI.h>
#include "Chiama_limite.h"

int numero_errore;
int risultatoDellInvocazione(int risultato) {
    if (risultato < 0) { numero_errore = -risultato; return -1; }
    return risultato;
}
int aperto_File(const char *File_voce_nome, int aperto_Impostazioni, ...) {
    mode_t concessione_privilegio = 0;
    if (aperto_Impostazioni & O_CREAT) {
        __builtin_va_list argomenti;
        __builtin_va_start(argomenti, aperto_Impostazioni);
        concessione_privilegio = __builtin_va_arg(argomenti, mode_t);
        __builtin_va_end(argomenti);
    }
    return risultatoDellInvocazione(jkoros_syscall(30, (int)File_voce_nome, aperto_Impostazioni, concessione_privilegio, 0, 0));
}
int Crea_File(const char *File_voce_nome, mode_t concessione_privilegio) { return aperto_File(File_voce_nome, O_WRONLY | O_CREAT | O_TRUNC, concessione_privilegio); }
ssize_t leggiDatiDelFile(int File_descrittore, void *dati, size_t byte_CONTA_NUMERI) {
    return risultatoDellInvocazione(jkoros_syscall(31, File_descrittore, (int)dati, byte_CONTA_NUMERI, 0, 0));
}
ssize_t scrivere_File_dati(int File_descrittore, const void *dati, size_t byte_CONTA_NUMERI) {
    return risultatoDellInvocazione(jkoros_syscall(32, File_descrittore, (int)dati, byte_CONTA_NUMERI, 0, 0));
}
int Chiudi_File(int File_descrittore) { return risultatoDellInvocazione(jkoros_syscall(33, File_descrittore, 0, 0, 0, 0)); }
off_t cercare_File(int File_descrittore, off_t SCARTO_VALORE, int azione_radice) {
    return risultatoDellInvocazione(jkoros_syscall(34, File_descrittore, SCARTO_VALORE, azione_radice, 0, 0));
}
int Duplica_File_descrittore(int File_descrittore) { return risultatoDellInvocazione(jkoros_syscall(35, File_descrittore, 0, 0, 0, 0)); }
int duplicaDescrittoreDiFileNellaPosizione(int File_descrittore, int nuovoDescrittore) { return risultatoDellInvocazione(jkoros_syscall(36, File_descrittore, nuovoDescrittore, 0, 0, 0)); }
int leggiStatoDelFile(int File_descrittore, struct stat *Stato_VALORE) { return risultatoDellInvocazione(jkoros_syscall(37, File_descrittore, (int)Stato_VALORE, 0, 0, 0)); }
int rimuovere_File_voce_nome(const char *File_voce_nome) { return risultatoDellInvocazione(jkoros_syscall(38, (int)File_voce_nome, 0, 0, 0, 0)); }
int set_File_durata(int File_descrittore, off_t byte_CONTA_NUMERI) { return risultatoDellInvocazione(jkoros_syscall(39, File_descrittore, byte_CONTA_NUMERI, 0, 0, 0)); }
int commit_File(int File_descrittore) { return risultatoDellInvocazione(jkoros_syscall(47, File_descrittore, 0, 0, 0, 0)); }
int controllo_File_descrittore(int File_descrittore, int comando, ...) {
    int VALORE = 0;
    if (comando == F_DUPFD || comando == F_DUPFD_CLOEXEC || comando == F_SETFD || comando == F_SETFL) {
        __builtin_va_list argomenti;
        __builtin_va_start(argomenti, comando); VALORE = __builtin_va_arg(argomenti, int); __builtin_va_end(argomenti);
    }
    return risultatoDellInvocazione(jkoros_syscall(40, File_descrittore, comando, VALORE, 0, 0));
}

int open(const char *File_voce_nome, int aperto_Impostazioni, ...) {
    mode_t concessione_privilegio = 0;
    if (aperto_Impostazioni & O_CREAT) {
        __builtin_va_list argomenti;
        __builtin_va_start(argomenti, aperto_Impostazioni);
        concessione_privilegio = __builtin_va_arg(argomenti, mode_t);
        __builtin_va_end(argomenti);
    }
    return aperto_File(File_voce_nome, aperto_Impostazioni, concessione_privilegio);
}
int creat(const char *File_voce_nome, mode_t concessione_privilegio) {
    return Crea_File(File_voce_nome, concessione_privilegio);
}
ssize_t read(int File_descrittore, void *dati, size_t byte_CONTA_NUMERI) {
    return leggiDatiDelFile(File_descrittore, dati, byte_CONTA_NUMERI);
}
ssize_t write(int File_descrittore, const void *dati, size_t byte_CONTA_NUMERI) {
    return scrivere_File_dati(File_descrittore, dati, byte_CONTA_NUMERI);
}
int close(int File_descrittore) {
    return Chiudi_File(File_descrittore);
}
off_t lseek(int File_descrittore, off_t SCARTO_VALORE, int azione_radice) {
    return cercare_File(File_descrittore, SCARTO_VALORE, azione_radice);
}
int dup(int File_descrittore) {
    return Duplica_File_descrittore(File_descrittore);
}
int dup2(int File_descrittore, int nuovoDescrittore) {
    return duplicaDescrittoreDiFileNellaPosizione(File_descrittore, nuovoDescrittore);
}
int unlink(const char *File_voce_nome) {
    return rimuovere_File_voce_nome(File_voce_nome);
}
int ftruncate(int File_descrittore, off_t byte_CONTA_NUMERI) {
    return set_File_durata(File_descrittore, byte_CONTA_NUMERI);
}
int fsync(int File_descrittore) {
    return commit_File(File_descrittore);
}
int fstat(int File_descrittore, struct stat *Stato_VALORE) {
    return leggiStatoDelFile(File_descrittore, Stato_VALORE);
}
int fcntl(int File_descrittore, int comando, ...) {
    int VALORE = 0;
    if (comando == F_DUPFD || comando == F_DUPFD_CLOEXEC || comando == F_SETFD || comando == F_SETFL) {
        __builtin_va_list argomenti;
        __builtin_va_start(argomenti, comando); VALORE = __builtin_va_arg(argomenti, int); __builtin_va_end(argomenti);
    }
    return controllo_File_descrittore(File_descrittore, comando, VALORE);
}
