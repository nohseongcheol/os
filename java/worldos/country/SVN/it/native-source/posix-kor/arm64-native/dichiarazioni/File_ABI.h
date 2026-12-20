#ifndef JKOROS_ARM64_NATIVE_FILE_H
#define JKOROS_ARM64_NATIVE_FILE_H
#include <stddef.h>
#include <stdint.h>
#ifdef __cplusplus
extern "C" {
#endif
// 독립된 bare-metal ABI. Linux/i386의 헤더나 libc와 혼합하지 않는다.
typedef intptr_t tipoDelRisultatoDiIO;
typedef size_t byte_CONTA_NUMERI_TIPO;
typedef int64_t File_SCARTO_TIPO;
int *pk_errno_location(void);
int pk_open(const char *percorso, int aperto_Impostazioni, ...);
tipoDelRisultatoDiIO pk_read(int File_descrittore, void *dati, size_t byte_CONTA_NUMERI);
tipoDelRisultatoDiIO pk_write(int File_descrittore, const void *dati, size_t byte_CONTA_NUMERI);
int pk_close(int File_descrittore);
File_SCARTO_TIPO pk_lseek(int File_descrittore, File_SCARTO_TIPO SCARTO_VALORE, int cercare_origine);
int pk_unlink(const char *percorso);
int pk_ftruncate(int File_descrittore, File_SCARTO_TIPO Dimensione);
int pk_fsync(int File_descrittore);
int pk_size(int File_descrittore);
int aperto_File(const char *percorso, int metodo_MODA, ...);
tipoDelRisultatoDiIO leggiDatiDelFile(int file, void *dati, size_t articolo_CONTA_NUMERI);
tipoDelRisultatoDiIO scrivere_File_dati(int file, const void *dati, size_t articolo_CONTA_NUMERI);
int Chiudi_File(int file);
File_SCARTO_TIPO cercare_File(int file, File_SCARTO_TIPO distanza, int azione_radice);
int rimuovere_File_voce_nome(const char *percorso);
int set_File_durata(int file, File_SCARTO_TIPO Dimensione);
int commit_File(int file);
int dimensioni_del_file(int file);
#ifdef __cplusplus
}
#endif
#define numero_errore (*pk_errno_location())
#define di_sola_lettura_VALORE 0
#define sola_scrittura_VALORE 1
#define in_lettura_scrittura 2
#define CreaSeAssente 0x40
#define creaNuovoFile 0xc0
#define tagliare_Sommario 0x200
#define aggiungiInFondo 0x400
#define DallInizio 0
#define Regolari_radice 1
#define chiudere_origine 2
#endif
