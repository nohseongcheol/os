#ifndef JKOROS_ARM64_NATIVE_FILE_H
#define JKOROS_ARM64_NATIVE_FILE_H
#include <stddef.h>
#include <stdint.h>
#ifdef __cplusplus
extern "C" {
#endif
// 독립된 bare-metal ABI. Linux/i386의 헤더나 libc와 혼합하지 않는다.
typedef intptr_t typeVanIOResultaat;
typedef size_t byte_AANTAL_TYPE;
typedef int64_t Bestand_VERSCHUIVING_TYPE;
int *pk_errno_location(void);
int pk_open(const char *pad, int open_Instellingen, ...);
typeVanIOResultaat pk_read(int fd, void *gegevens, size_t byte_AANTAL);
typeVanIOResultaat pk_write(int fd, const void *gegevens, size_t byte_AANTAL);
int pk_close(int fd);
Bestand_VERSCHUIVING_TYPE pk_lseek(int fd, Bestand_VERSCHUIVING_TYPE VERSCHUIVING_WAARDE, int zoeken_oorsprong);
int pk_unlink(const char *pad);
int pk_ftruncate(int fd, Bestand_VERSCHUIVING_TYPE Grootte);
int pk_fsync(int fd);
int pk_size(int fd);
int open_Bestand(const char *pad, int methode_MODUS, ...);
typeVanIOResultaat leesBestandsgegevens(int bestand, void *gegevens, size_t item_AANTAL);
typeVanIOResultaat schrijven_Bestand_gegevens(int bestand, const void *gegevens, size_t item_AANTAL);
int Sluiten_Bestand(int bestand);
Bestand_VERSCHUIVING_TYPE zoeken_Bestand(int bestand, Bestand_VERSCHUIVING_TYPE afstand, int Taken_wortel);
int verwijderen_Bestand_invoer_naam(const char *pad);
int set_Bestand_tijdsduur(int bestand, Bestand_VERSCHUIVING_TYPE Grootte);
int doorvoeren_Files(int bestand);
int bestandsgrootte(int bestand);
#ifdef __cplusplus
}
#endif
#define foutnummer (*pk_errno_location())
#define alleen_lezen_WAARDE 0
#define waardeVoorAlleenSchrijven 1
#define lezen_schrijven 2
#define MaakAanBijOntbreken 0x40
#define maakNieuwBestand 0xc0
#define afkappen_Inhoud 0x200
#define voegAchteraanToe 0x400
#define VanafHetBegin 0
#define actueel_wortel 1
#define beëindigen_oorsprong 2
#endif
