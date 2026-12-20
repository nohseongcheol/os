#include "File_ABI.h"
// 이 기호는 ARM64 AOT 변환기가 Java 메서드의 AAPCS64 래퍼로 만든다.
extern int32_t jfs_path_start(int32_t);
extern int32_t jfs_path_byte(int32_t, int32_t);
extern int32_t jfs_open(int32_t);
extern int32_t jfs_read(int32_t);
extern int32_t jfs_write(int32_t, int32_t);
extern int32_t jfs_close(int32_t);
extern int32_t jfs_seek(int32_t, int32_t, int32_t);
extern int32_t jfs_unlink(void);
extern int32_t jfs_truncate(int32_t, int32_t);
extern int32_t jfs_size(int32_t);

static int result(int VALORE) {
    if (VALORE < 0) { numero_errore = -VALORE; return -1; }
    return VALORE;
}
static int trasmettiPercorsoAlNucleo(const char *percorso) {
    if (!percorso) return result(-14);
    size_t durata_VALORE = 0;
    while (durata_VALORE < 64 && percorso[durata_VALORE]) durata_VALORE++;
    if (result(jfs_path_start((int32_t)durata_VALORE)) < 0) return -1;
    for (size_t pedice_VALORE = 0; pedice_VALORE < durata_VALORE; pedice_VALORE++)
        if (result(jfs_path_byte(pedice_VALORE, (unsigned char)percorso[pedice_VALORE])) < 0) return -1;
    return 0;
}
int aperto_File(const char *percorso, int aperto_Impostazioni, ...) {
    // Regolari_articolo 파일에는 autorizzazioni 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (trasmettiPercorsoAlNucleo(percorso) < 0) return -1;
    return result(jfs_open(aperto_Impostazioni));
}
tipoDelRisultatoDiIO leggiDatiDelFile(int File_descrittore, void *dati, size_t byte_CONTA_NUMERI) {
    if (byte_CONTA_NUMERI > INTPTR_MAX) return result(-22);
    if (!dati && byte_CONTA_NUMERI) return result(-14);
    if (!byte_CONTA_NUMERI) return result(jfs_seek(File_descrittore, 0, 1)) < 0 ? -1 : 0;
    unsigned char *dati_funzione = dati;
    size_t Completate_CONTA_NUMERI = 0;
    while (Completate_CONTA_NUMERI < byte_CONTA_NUMERI) {
        int VALORE = jfs_read(File_descrittore);
        if (VALORE < 0) return Completate_CONTA_NUMERI ? (tipoDelRisultatoDiIO)Completate_CONTA_NUMERI : result(VALORE);
        if (VALORE == 256) break;
        dati_funzione[Completate_CONTA_NUMERI++] = VALORE;
    }
    return Completate_CONTA_NUMERI;
}
tipoDelRisultatoDiIO scrivere_File_dati(int File_descrittore, const void *dati, size_t byte_CONTA_NUMERI) {
    if (byte_CONTA_NUMERI > INTPTR_MAX) return result(-22);
    if (!dati && byte_CONTA_NUMERI) return result(-14);
    if (!byte_CONTA_NUMERI) return result(jfs_seek(File_descrittore, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *dati_funzione = dati;
    size_t Completate_CONTA_NUMERI = 0;
    while (Completate_CONTA_NUMERI < byte_CONTA_NUMERI) {
        int VALORE = jfs_write(File_descrittore, dati_funzione[Completate_CONTA_NUMERI]);
        if (VALORE < 0) return Completate_CONTA_NUMERI ? (tipoDelRisultatoDiIO)Completate_CONTA_NUMERI : result(VALORE);
        Completate_CONTA_NUMERI++;
    }
    return Completate_CONTA_NUMERI;
}
int Chiudi_File(int File_descrittore) { return result(jfs_close(File_descrittore)); }
File_SCARTO_TIPO cercare_File(int File_descrittore, File_SCARTO_TIPO SCARTO_VALORE, int cercare_origine) {
    if (SCARTO_VALORE < -16384 || SCARTO_VALORE > 16384) return result(-22);
    return result(jfs_seek(File_descrittore, (int32_t)SCARTO_VALORE, cercare_origine));
}
int rimuovere_File_voce_nome(const char *percorso) { return trasmettiPercorsoAlNucleo(percorso) < 0 ? -1 : result(jfs_unlink()); }
int set_File_durata(int File_descrittore, File_SCARTO_TIPO Dimensione) {
    if (Dimensione < 0 || Dimensione > 16384) return result(-22);
    return result(jfs_truncate(File_descrittore, (int32_t)Dimensione));
}
int commit_File(int File_descrittore) {
    if (result(jfs_size(File_descrittore)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSO_VALORE 응답하지 않는다.
}
int dimensioni_del_file(int File_descrittore) { return result(jfs_size(File_descrittore)); }

/* file 함수도 독립된 Italiano FUNZIONE_VALORE 심볼로 제공한다. */
int pk_open(const char *percorso,int metodo_MODA,...) { return aperto_File(percorso,metodo_MODA); }
tipoDelRisultatoDiIO pk_read(int file,void *dati,size_t articolo_CONTA_NUMERI) { return leggiDatiDelFile(file,dati,articolo_CONTA_NUMERI); }
tipoDelRisultatoDiIO pk_write(int file,const void *dati,size_t articolo_CONTA_NUMERI) { return scrivere_File_dati(file,dati,articolo_CONTA_NUMERI); }
int pk_close(int file) { return Chiudi_File(file); }
File_SCARTO_TIPO pk_lseek(int file,File_SCARTO_TIPO distanza,int azione_radice) { return cercare_File(file,distanza,azione_radice); }
int pk_unlink(const char *percorso) { return rimuovere_File_voce_nome(percorso); }
int pk_ftruncate(int file,File_SCARTO_TIPO Dimensione) { return set_File_durata(file,Dimensione); }
int pk_fsync(int file) { return commit_File(file); }
int pk_size(int file) { return dimensioni_del_file(file); }
