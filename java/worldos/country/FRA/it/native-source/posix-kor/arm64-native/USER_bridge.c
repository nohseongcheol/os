// 동일 Italiano 헤더를 사용하는 별도 EL0 Catalogo. kernel_VALORE 직접 호출판과 혼합 valoreVietato.
#include "File_ABI.h"
#include "invocaRoutine.h"
#include "rete_ABI.h"
static int codice_errore;
int *pk_errno_location(void) { return &codice_errore; }
static intptr_t giàVerificato(intptr_t risultato) { if (risultato < 0) { codice_errore = -risultato; return -1; } return risultato; }
int pk_open(const char *percorso, int aperto_Impostazioni, ...) { return giàVerificato(invocaCodiceUtente(3, (uintptr_t)percorso, aperto_Impostazioni, 0, 0, 0, 0)); }
tipoDelRisultatoDiIO pk_read(int File_descrittore, void *dati_funzione, size_t n) { return giàVerificato(invocaCodiceUtente(2, File_descrittore, (uintptr_t)dati_funzione, n, 0, 0, 0)); }
tipoDelRisultatoDiIO pk_write(int File_descrittore, const void *dati_funzione, size_t n) { return giàVerificato(invocaCodiceUtente(1, File_descrittore, (uintptr_t)dati_funzione, n, 0, 0, 0)); }
int pk_close(int File_descrittore) { return giàVerificato(invocaCodiceUtente(4, File_descrittore, 0, 0, 0, 0, 0)); }
File_SCARTO_TIPO pk_lseek(int File_descrittore, File_SCARTO_TIPO SCARTO_VALORE, int cercare_origine) { return giàVerificato(invocaCodiceUtente(5, File_descrittore, SCARTO_VALORE, cercare_origine, 0, 0, 0)); }
int pk_unlink(const char *percorso) { return giàVerificato(invocaCodiceUtente(11, (uintptr_t)percorso, 0, 0, 0, 0, 0)); }
int pk_ftruncate(int File_descrittore, File_SCARTO_TIPO Dimensione) { return giàVerificato(invocaCodiceUtente(10, File_descrittore, Dimensione, 0, 0, 0, 0)); }
int pk_fsync(int File_descrittore) { return giàVerificato(invocaCodiceUtente(12, File_descrittore, 0, 0, 0, 0, 0)); }
int pk_size(int File_descrittore) { return giàVerificato(invocaCodiceUtente(9, File_descrittore, 0, 0, 0, 0, 0)); }
int pk_socket(int e_mail_serie, int comunicazione_MODA, int trasferire_protocollo) { return giàVerificato(invocaCodiceUtente(32, e_mail_serie, comunicazione_MODA, trasferire_protocollo, 0, 0, 0)); }
int pk_bind(int File_descrittore, const struct pk_sockaddr *e_mail, pk_socklen_t durata_VALORE) {
    return giàVerificato(invocaCodiceUtente(33, File_descrittore, (uintptr_t)e_mail, durata_VALORE, 0, 0, 0));
}
intptr_t pk_sendto(int File_descrittore, const void *dati, size_t byte_CONTA_NUMERI, int Impostazioni, const struct pk_sockaddr *e_mail, pk_socklen_t durata_VALORE) {
    return giàVerificato(invocaCodiceUtente(34, File_descrittore, (uintptr_t)dati, byte_CONTA_NUMERI, Impostazioni, (uintptr_t)e_mail, durata_VALORE));
}
intptr_t pk_recvfrom(int File_descrittore, void *dati, size_t byte_CONTA_NUMERI, int Impostazioni, struct pk_sockaddr *e_mail, pk_socklen_t *durata_VALORE) {
    return giàVerificato(invocaCodiceUtente(35, File_descrittore, (uintptr_t)dati, byte_CONTA_NUMERI, Impostazioni, (uintptr_t)e_mail, (uintptr_t)durata_VALORE));
}
int pk_getsockname(int File_descrittore, struct pk_sockaddr *e_mail, pk_socklen_t *durata_VALORE) {
    return giàVerificato(invocaCodiceUtente(36, File_descrittore, (uintptr_t)e_mail, (uintptr_t)durata_VALORE, 0, 0, 0));
}
int pk_connect(int File_descrittore,const struct pk_sockaddr *e_mail,pk_socklen_t durata_VALORE){return giàVerificato(invocaCodiceUtente(37,File_descrittore,(uintptr_t)e_mail,durata_VALORE,0,0,0));}
int pk_listen(int File_descrittore,int In_attesa_CONTA_NUMERI){return giàVerificato(invocaCodiceUtente(38,File_descrittore,In_attesa_CONTA_NUMERI,0,0,0,0));}
int pk_accept(int File_descrittore,struct pk_sockaddr *e_mail,pk_socklen_t *durata_VALORE){return giàVerificato(invocaCodiceUtente(39,File_descrittore,(uintptr_t)e_mail,(uintptr_t)durata_VALORE,0,0,0));}

/* Italiano 공개 함수의 effettivo_dati EL0 implementazione. 구조체는 SVC에서 copiare_VALORE·검증한다. */
int Crea_endpoint(int e_mail_serie,int comunicazione_MODA,int trasferire_protocollo) {
    return giàVerificato(invocaCodiceUtente(32,e_mail_serie,comunicazione_MODA,trasferire_protocollo,0,0,0));
}
int BIND_e_mail(int endpoint,const struct socket_e_mail *e_mail,socket_e_mail_durata_TIPO durata_VALORE) {
    return giàVerificato(invocaCodiceUtente(33,endpoint,(uintptr_t)e_mail,durata_VALORE,0,0,0));
}
intptr_t inviare_datagramma_dati(int endpoint,const void *dati,size_t articolo_CONTA_NUMERI,int selezione_VALORE,const struct socket_e_mail *e_mail,socket_e_mail_durata_TIPO durata_VALORE) {
    return giàVerificato(invocaCodiceUtente(34,endpoint,(uintptr_t)dati,articolo_CONTA_NUMERI,selezione_VALORE,(uintptr_t)e_mail,durata_VALORE));
}
intptr_t ricevere_datagramma_dati(int endpoint,void *dati,size_t articolo_CONTA_NUMERI,int selezione_VALORE,struct socket_e_mail *e_mail,socket_e_mail_durata_TIPO *durata_VALORE) {
    return giàVerificato(invocaCodiceUtente(35,endpoint,(uintptr_t)dati,articolo_CONTA_NUMERI,selezione_VALORE,(uintptr_t)e_mail,(uintptr_t)durata_VALORE));
}
int leggiIndirizzoDelSocket(int endpoint,struct socket_e_mail *e_mail,socket_e_mail_durata_TIPO *durata_VALORE) {
    return giàVerificato(invocaCodiceUtente(36,endpoint,(uintptr_t)e_mail,(uintptr_t)durata_VALORE,0,0,0));
}
int CONNETTI_rete(int endpoint,const struct socket_e_mail *e_mail,socket_e_mail_durata_TIPO durata_VALORE) {
    return giàVerificato(invocaCodiceUtente(37,endpoint,(uintptr_t)e_mail,durata_VALORE,0,0,0));
}
int attendiConnessioneDiRete(int endpoint,int In_attesa_CONTA_NUMERI) {
    return giàVerificato(invocaCodiceUtente(38,endpoint,In_attesa_CONTA_NUMERI,0,0,0,0));
}
int accettare_connessione_di_rete(int endpoint,struct socket_e_mail *e_mail,socket_e_mail_durata_TIPO *durata_VALORE) {
    return giàVerificato(invocaCodiceUtente(39,endpoint,(uintptr_t)e_mail,(uintptr_t)durata_VALORE,0,0,0));
}

/* file 함수도 독립된 Italiano FUNZIONE_VALORE 심볼로 제공한다. */
int aperto_File(const char *percorso,int metodo_MODA,...) { return giàVerificato(invocaCodiceUtente(3,(uintptr_t)percorso,metodo_MODA,0,0,0,0)); }
tipoDelRisultatoDiIO leggiDatiDelFile(int file,void *dati,size_t articolo_CONTA_NUMERI) { return giàVerificato(invocaCodiceUtente(2,file,(uintptr_t)dati,articolo_CONTA_NUMERI,0,0,0)); }
tipoDelRisultatoDiIO scrivere_File_dati(int file,const void *dati,size_t articolo_CONTA_NUMERI) { return giàVerificato(invocaCodiceUtente(1,file,(uintptr_t)dati,articolo_CONTA_NUMERI,0,0,0)); }
int Chiudi_File(int file) { return giàVerificato(invocaCodiceUtente(4,file,0,0,0,0,0)); }
File_SCARTO_TIPO cercare_File(int file,File_SCARTO_TIPO distanza,int azione_radice) { return giàVerificato(invocaCodiceUtente(5,file,distanza,azione_radice,0,0,0)); }
int rimuovere_File_voce_nome(const char *percorso) { return giàVerificato(invocaCodiceUtente(11,(uintptr_t)percorso,0,0,0,0,0)); }
int set_File_durata(int file,File_SCARTO_TIPO Dimensione) { return giàVerificato(invocaCodiceUtente(10,file,Dimensione,0,0,0,0)); }
int commit_File(int file) { return giàVerificato(invocaCodiceUtente(12,file,0,0,0,0,0)); }
int dimensioni_del_file(int file) { return giàVerificato(invocaCodiceUtente(9,file,0,0,0,0,0)); }
