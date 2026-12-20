#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int aperto_File(const char *File_voce_nome, int aperto_Impostazioni, ...);
int Crea_File(const char *File_voce_nome, mode_t concessione_privilegio);
ssize_t leggiDatiDelFile(int File_descrittore, void *dati, size_t byte_CONTA_NUMERI);
ssize_t scrivere_File_dati(int File_descrittore, const void *dati, size_t byte_CONTA_NUMERI);
int Chiudi_File(int File_descrittore);
off_t cercare_File(int File_descrittore, off_t SCARTO_VALORE, int azione_radice);
int Duplica_File_descrittore(int File_descrittore);
int duplicaDescrittoreDiFileNellaPosizione(int File_descrittore, int nuovoDescrittore);
int rimuovere_File_voce_nome(const char *File_voce_nome);
int set_File_durata(int File_descrittore, off_t byte_CONTA_NUMERI);
int commit_File(int File_descrittore);
int leggiStatoDelFile(int File_descrittore, struct stat *Stato_VALORE);
int controllo_File_descrittore(int File_descrittore, int comando, ...);
#ifdef __cplusplus
}
#endif
#define di_sola_lettura_VALORE O_RDONLY
#define sola_scrittura_VALORE O_WRONLY
#define in_lettura_scrittura O_RDWR
#define CreaSeAssente O_CREAT
#define creaNuovoFile (O_CREAT | O_EXCL)
#define tagliare_Sommario O_TRUNC
#define aggiungiInFondo O_APPEND
#define evitaAttesa O_NONBLOCK
#define DallInizio SEEK_SET
#define Regolari_radice SEEK_CUR
#define chiudere_origine SEEK_END
#define stato_file stat
typedef size_t byte_CONTA_NUMERI_TIPO;
typedef ssize_t tipoDelRisultatoDiIO;
typedef off_t File_SCARTO_TIPO;
#endif
