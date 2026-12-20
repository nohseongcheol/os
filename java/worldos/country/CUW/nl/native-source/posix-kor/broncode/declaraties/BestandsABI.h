#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int open_Bestand(const char *Bestand_invoer_naam, int open_Instellingen, ...);
int maken_Bestand(const char *Bestand_invoer_naam, mode_t toekenning_machtiging);
ssize_t leesBestandsgegevens(int bestandsdescriptor, void *gegevens, size_t byte_AANTAL);
ssize_t schrijven_Bestand_gegevens(int bestandsdescriptor, const void *gegevens, size_t byte_AANTAL);
int Sluiten_Bestand(int bestandsdescriptor);
off_t zoeken_Bestand(int bestandsdescriptor, off_t VERSCHUIVING_WAARDE, int Taken_wortel);
int dupliceerBestandsdescriptor(int bestandsdescriptor);
int dupliceerBestandsdescriptorOpPositie(int bestandsdescriptor, int nieuweDescriptor);
int verwijderen_Bestand_invoer_naam(const char *Bestand_invoer_naam);
int set_Bestand_tijdsduur(int bestandsdescriptor, off_t byte_AANTAL);
int doorvoeren_Files(int bestandsdescriptor);
int leesBestandsstatus(int bestandsdescriptor, struct stat *Status_WAARDE);
int beheerBestandsdescriptor(int bestandsdescriptor, int opdracht, ...);
#ifdef __cplusplus
}
#endif
#define alleen_lezen_WAARDE O_RDONLY
#define waardeVoorAlleenSchrijven O_WRONLY
#define lezen_schrijven O_RDWR
#define MaakAanBijOntbreken O_CREAT
#define maakNieuwBestand (O_CREAT | O_EXCL)
#define afkappen_Inhoud O_TRUNC
#define voegAchteraanToe O_APPEND
#define wachtNiet O_NONBLOCK
#define VanafHetBegin SEEK_SET
#define actueel_wortel SEEK_CUR
#define beëindigen_oorsprong SEEK_END
#define bestandsstatus stat
typedef size_t byte_AANTAL_TYPE;
typedef ssize_t typeVanIOResultaat;
typedef off_t Bestand_VERSCHUIVING_TYPE;
#endif
