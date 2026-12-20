#include "../Denominazione/NomiDiCollegamentoMacchina.h"
/* Passive FTP service in EL1. Uploads commit to the Java RAM VFS only after EOF. */
#include "rete_Pila.h"
#include "string.h"
#include "File_ABI.h"
extern uintptr_t millisecondiDellaScheda(void);
extern int32_t lunghezzaDellaVoceJava(int32_t), byteDellaVoceJava(int32_t,int32_t), dimensioneDellaVoceJava(int32_t);
extern int32_t numeroDiVociJava(void);
static int porta_di_ricezione = -1, controllo = -1, manuale_connessione = -1, dati = -1;
static unsigned sessioneAvviata, USER_OK, riga_ridimensionare, rigaNonValida, esci_app, attivitàInEsecuzione, capacitàUtilizzata, quantitàInviata, operazioneFallita;
static unsigned replica_ridimensionare, quantitàDiRispostaInviata, Avanti_numero_di_porta;
static uint32_t Azioni;
static char riga_di_ingresso[256], risposteInviate[2048], File_voce_nome[64], trasferire_nome[64];
static unsigned char trasferire_Stato[16384];
static int hannoLoStessoValore(const char *primoValore, const char *SECONDO_VALORE) { while (*primoValore && *primoValore == *SECONDO_VALORE) { primoValore++; SECONDO_VALORE++; } return *primoValore == *SECONDO_VALORE; }
static void replica(const char *stringa_dati) {
    size_t articolo_CONTA_NUMERI = strlen(stringa_dati);
    if (quantitàDiRispostaInviata) { memmove(risposteInviate, risposteInviate + quantitàDiRispostaInviata, replica_ridimensionare - quantitàDiRispostaInviata); replica_ridimensionare -= quantitàDiRispostaInviata; quantitàDiRispostaInviata = 0; }
    if (articolo_CONTA_NUMERI > sizeof(risposteInviate) - replica_ridimensionare) { esci_app = 1; return; }
    memcpy(risposteInviate + replica_ridimensionare, stringa_dati, articolo_CONTA_NUMERI); replica_ridimensionare += articolo_CONTA_NUMERI;
}
static void valoreNumerico(unsigned VALORE, char *KR_dati, unsigned *articolo_CONTA_NUMERI) {
    char cifra_CONTA_NUMERI[10]; unsigned voce_CONTA_NUMERI = 0;
    do { cifra_CONTA_NUMERI[voce_CONTA_NUMERI++] = '0' + VALORE % 10; VALORE /= 10; } while (VALORE);
    while (voce_CONTA_NUMERI) KR_dati[(*articolo_CONTA_NUMERI)++] = cifra_CONTA_NUMERI[--voce_CONTA_NUMERI];
}
static void Stop_trasferire(void) {
    if (dati >= 0) Chiudi_rete(dati); if (manuale_connessione >= 0) Chiudi_rete(manuale_connessione);
    dati = manuale_connessione = -1; attivitàInEsecuzione = capacitàUtilizzata = quantitàInviata = operazioneFallita = 0;
}
static void scollegare(void) {
    Stop_trasferire(); if (controllo >= 0) Chiudi_rete(controllo); controllo = -1;
    sessioneAvviata = USER_OK = riga_ridimensionare = rigaNonValida = replica_ridimensionare = quantitàDiRispostaInviata = esci_app = 0;
}
int trasferimento_di_file_controllo(int Azione) {
    if (Azione == 2) return porta_di_ricezione >= 0;
    if (Azione == 0) { scollegare(); if (porta_di_ricezione >= 0) Chiudi_rete(porta_di_ricezione); porta_di_ricezione = -1; return 0; }
    if (Azione != 1) return -22; if (porta_di_ricezione >= 0) return 0;
    porta_di_ricezione = Crea_socket_endpoint(1); if (porta_di_ricezione < 0) return porta_di_ricezione;
    int valoreRestituito = NET_BIND(porta_di_ricezione, leggiStatoDellaRete(0,0), 21); if (!valoreRestituito) valoreRestituito = NET_essere_in_ascolto(porta_di_ricezione);
    if (valoreRestituito < 0) { Chiudi_rete(porta_di_ricezione); porta_di_ricezione = -1; } return valoreRestituito;
}
static int percorso(const char *Nome) {
    unsigned articolo_CONTA_NUMERI = 0; if (*Nome == '/') Nome++;
    if (!*Nome || hannoLoStessoValore(Nome, ".") || hannoLoStessoValore(Nome, "..")) return 0;
    File_voce_nome[articolo_CONTA_NUMERI++] = '/';
    while (*Nome) {
        unsigned char punto_di_codice = *Nome++;
        if (articolo_CONTA_NUMERI >= 63 || punto_di_codice < 32 || punto_di_codice == 127 || punto_di_codice == '/' || punto_di_codice == '\\') return 0;
        File_voce_nome[articolo_CONTA_NUMERI++] = punto_di_codice;
    }
    File_voce_nome[articolo_CONTA_NUMERI] = 0; return 1;
}
static void inviare_elenco(int dettaglio) {
    capacitàUtilizzata = quantitàInviata = 0;
    for (int indiceOrdinale = 0; indiceOrdinale < numeroDiVociJava(); indiceOrdinale++) {
        int articolo_CONTA_NUMERI = lunghezzaDellaVoceJava(indiceOrdinale); if (articolo_CONTA_NUMERI <= 0) continue;
        const char *interlinea_parte = dettaglio == 2 ? "type=file;size=" : dettaglio == 1 ? "-rw-rw-rw- 1 user user " : "";
        unsigned voce_CONTA_NUMERI = strlen(interlinea_parte); memcpy(trasferire_Stato + capacitàUtilizzata, interlinea_parte, voce_CONTA_NUMERI); capacitàUtilizzata += voce_CONTA_NUMERI;
        if (dettaglio) valoreNumerico(dimensioneDellaVoceJava(indiceOrdinale), (char *)trasferire_Stato, &capacitàUtilizzata);
        const char *valoreDelSuffisso = dettaglio == 2 ? "; " : dettaglio == 1 ? " Jan 01 00:00 " : "";
        voce_CONTA_NUMERI = strlen(valoreDelSuffisso); memcpy(trasferire_Stato + capacitàUtilizzata, valoreDelSuffisso, voce_CONTA_NUMERI); capacitàUtilizzata += voce_CONTA_NUMERI;
        for (int ordinaleInterno = 0; ordinaleInterno < articolo_CONTA_NUMERI; ordinaleInterno++) trasferire_Stato[capacitàUtilizzata++] = byteDellaVoceJava(indiceOrdinale,ordinaleInterno);
        trasferire_Stato[capacitàUtilizzata++] = '\r'; trasferire_Stato[capacitàUtilizzata++] = '\n';
    }
}
static void Prepara_manuale_connessione(int estensioneEseguita) {
    if (attivitàInEsecuzione) { replica("450 Transfer in progress\r\n"); return; }
    Stop_trasferire(); manuale_connessione = Crea_socket_endpoint(1);
    if (manuale_connessione >= 0) riusaIndirizzoDelSocket(manuale_connessione);
    unsigned numero_di_porta = 50000 + Avanti_numero_di_porta++ % 8;
    if (manuale_connessione < 0 || NET_BIND(manuale_connessione, leggiStatoDellaRete(0,0), numero_di_porta) || NET_essere_in_ascolto(manuale_connessione)) {
        Stop_trasferire(); replica("425 Cannot open passive listener\r\n"); return;
    }
    char risposta[96]; const char *interlinea_parte = estensioneEseguita ? "229 Entering Extended Passive Mode (|||" : "227 Entering Passive Mode (";
    unsigned articolo_CONTA_NUMERI = strlen(interlinea_parte); memcpy(risposta, interlinea_parte, articolo_CONTA_NUMERI);
    if (estensioneEseguita) { valoreNumerico(numero_di_porta, risposta, &articolo_CONTA_NUMERI); risposta[articolo_CONTA_NUMERI++] = '|'; }
    else {
        uint32_t e_mail=leggiStatoDellaRete(0,0);
        for (int funzione_INDICE=24;funzione_INDICE>=0;funzione_INDICE-=8) { valoreNumerico((e_mail>>funzione_INDICE)&255,risposta,&articolo_CONTA_NUMERI);risposta[articolo_CONTA_NUMERI++]=','; }
        valoreNumerico(numero_di_porta / 256, risposta, &articolo_CONTA_NUMERI); risposta[articolo_CONTA_NUMERI++] = ','; valoreNumerico(numero_di_porta % 256, risposta, &articolo_CONTA_NUMERI);
    }
    risposta[articolo_CONTA_NUMERI++] = ')'; risposta[articolo_CONTA_NUMERI++] = '\r'; risposta[articolo_CONTA_NUMERI++] = '\n'; risposta[articolo_CONTA_NUMERI] = 0; replica(risposta);
}
static void comando(void) {
    riga_di_ingresso[riga_ridimensionare] = 0;
    char *argomentiSupplementari = riga_di_ingresso; while (*argomentiSupplementari && *argomentiSupplementari != ' ') { if (*argomentiSupplementari >= 'a' && *argomentiSupplementari <= 'z') *argomentiSupplementari -= 32; argomentiSupplementari++; }
    if (*argomentiSupplementari) *argomentiSupplementari++ = 0; while (*argomentiSupplementari == ' ') argomentiSupplementari++;
    if (hannoLoStessoValore(riga_di_ingresso, "QUIT")) { Stop_trasferire(); replica("221 Goodbye\r\n"); esci_app = 1; return; }
    if (hannoLoStessoValore(riga_di_ingresso, "NOOP")) { replica("200 OK\r\n"); return; }
    if (hannoLoStessoValore(riga_di_ingresso, "SYST")) { replica("215 UNIX Type: L8\r\n"); return; }
    if (hannoLoStessoValore(riga_di_ingresso, "FEAT")) { replica("211-Features\r\n UTF8\r\n EPSV\r\n SIZE\r\n MLST type*;size*;\r\n211 End\r\n"); return; }
    if (hannoLoStessoValore(riga_di_ingresso, "USER")) { sessioneAvviata = 0; USER_OK = hannoLoStessoValore(argomentiSupplementari, "anonymous") || hannoLoStessoValore(argomentiSupplementari, "jkoros"); replica(USER_OK ? "331 Password required\r\n" : "530 Unknown user\r\n"); return; }
    if (hannoLoStessoValore(riga_di_ingresso, "PASS")) { sessioneAvviata = USER_OK; replica(sessioneAvviata ? "230 Anonymous RAM workspace\r\n" : "530 Send USER first\r\n"); return; }
    if (!sessioneAvviata) { replica("530 Login first\r\n"); return; }
    if (hannoLoStessoValore(riga_di_ingresso, "PWD")) replica("257 \"/\"\r\n");
    else if (hannoLoStessoValore(riga_di_ingresso, "CWD")) replica(hannoLoStessoValore(argomentiSupplementari, "/") || hannoLoStessoValore(argomentiSupplementari, ".") ? "250 Root directory\r\n" : "550 Root files only\r\n");
    else if (hannoLoStessoValore(riga_di_ingresso, "TYPE")) replica(hannoLoStessoValore(argomentiSupplementari, "I") || hannoLoStessoValore(argomentiSupplementari, "A") ? "200 Type set\r\n" : "504 Unsupported type\r\n");
    else if (hannoLoStessoValore(riga_di_ingresso, "OPTS")) replica(hannoLoStessoValore(argomentiSupplementari, "UTF8 ON") ? "200 UTF8 enabled\r\n" : "501 Unsupported option\r\n");
    else if (hannoLoStessoValore(riga_di_ingresso, "PASV")) Prepara_manuale_connessione(0);
    else if (hannoLoStessoValore(riga_di_ingresso, "EPSV")) { if (*argomentiSupplementari && !hannoLoStessoValore(argomentiSupplementari, "1")) replica("522 IPv4 only\r\n"); else Prepara_manuale_connessione(1); }
    else if (hannoLoStessoValore(riga_di_ingresso, "ABOR")) { Stop_trasferire(); replica("226 Transfer aborted\r\n"); }
    else if (hannoLoStessoValore(riga_di_ingresso, "DELE")) { replica(percorso(argomentiSupplementari) && pk_unlink(File_voce_nome) == 0 ? "250 Deleted\r\n" : "550 Cannot delete file\r\n"); }
    else if (hannoLoStessoValore(riga_di_ingresso, "LIST") || hannoLoStessoValore(riga_di_ingresso, "NLST") || hannoLoStessoValore(riga_di_ingresso, "MLSD")) {
        if (attivitàInEsecuzione) { replica("450 Transfer in progress\r\n"); return; }
        if (manuale_connessione < 0 && dati < 0) { replica("425 Use PASV or EPSV\r\n"); return; }
        if (*argomentiSupplementari && !hannoLoStessoValore(argomentiSupplementari,"/") && !hannoLoStessoValore(argomentiSupplementari,".") && !hannoLoStessoValore(argomentiSupplementari,"-a") && !hannoLoStessoValore(argomentiSupplementari,"-l") && !hannoLoStessoValore(argomentiSupplementari,"-la")) { replica("550 Root listing only\r\n"); return; }
        inviare_elenco(hannoLoStessoValore(riga_di_ingresso,"MLSD") ? 2 : hannoLoStessoValore(riga_di_ingresso,"LIST") ? 1 : 0); attivitàInEsecuzione = 2;
        replica("150 Opening directory listing\r\n");
    }
    else if (hannoLoStessoValore(riga_di_ingresso, "SIZE")) {
        if (!percorso(argomentiSupplementari)) { replica("550 Invalid filename\r\n"); return; }
        int handle_di_file = pk_open(File_voce_nome, di_sola_lettura_VALORE, 0); if (handle_di_file < 0) { replica("550 File unavailable\r\n"); return; }
        int Dimensione = pk_size(handle_di_file); pk_close(handle_di_file); char risposta[32] = "213 "; unsigned articolo_CONTA_NUMERI = 4;
        valoreNumerico(Dimensione, risposta, &articolo_CONTA_NUMERI); risposta[articolo_CONTA_NUMERI++] = '\r'; risposta[articolo_CONTA_NUMERI++] = '\n'; risposta[articolo_CONTA_NUMERI] = 0; replica(risposta);
    } else if (hannoLoStessoValore(riga_di_ingresso, "STOR") || hannoLoStessoValore(riga_di_ingresso, "RETR")) {
        if (attivitàInEsecuzione) { replica("450 Transfer in progress\r\n"); return; }
        if (manuale_connessione < 0 && dati < 0) { replica("425 Use PASV or EPSV\r\n"); return; }
        if (!percorso(argomentiSupplementari)) { replica("550 Invalid filename\r\n"); return; }
        attivitàInEsecuzione = hannoLoStessoValore(riga_di_ingresso, "STOR") ? 1 : 2; capacitàUtilizzata = quantitàInviata = operazioneFallita = 0;
        memcpy(trasferire_nome, File_voce_nome, strlen(File_voce_nome) + 1);
        if (attivitàInEsecuzione == 2) {
            int handle_di_file = pk_open(File_voce_nome, di_sola_lettura_VALORE, 0);
            if (handle_di_file < 0) { attivitàInEsecuzione = 0; replica("550 File unavailable\r\n"); return; }
            int articolo_CONTA_NUMERI = pk_read(handle_di_file, trasferire_Stato, sizeof(trasferire_Stato)); pk_close(handle_di_file);
            if (articolo_CONTA_NUMERI < 0) { attivitàInEsecuzione = 0; replica("451 Read failed\r\n"); return; } capacitàUtilizzata = articolo_CONTA_NUMERI;
        }
        replica("150 Opening binary data connection\r\n");
    } else replica("502 Command not implemented\r\n");
}
void ispezionaTrasferimentoDiFile(void) {
    if (porta_di_ricezione < 0) return;
    int Ricevuta_connessione = NET_accettare(porta_di_ricezione);
    if (Ricevuta_connessione >= 0) {
        if (controllo >= 0) { NET_scrivere(Ricevuta_connessione, "421 One session at a time\r\n", 27); Chiudi_rete(Ricevuta_connessione); }
        else { controllo = Ricevuta_connessione; Azioni = millisecondiDellaScheda(); replica("220 jkoros native ARM64 FTP ready\r\n"); }
    }
    if (controllo < 0) return;
    if ((uint32_t)(millisecondiDellaScheda() - Azioni) > 60000) { scollegare(); return; }
    if (!esci_app) for (unsigned budget = 0; budget < 256; budget++) {
        unsigned char punto_di_codice; int valoreRestituito = leggiDallaRete(controllo, &punto_di_codice, 1);
        if (valoreRestituito == -11) break; if (valoreRestituito <= 0) { scollegare(); return; } Azioni = millisecondiDellaScheda();
        if (punto_di_codice == '\n') { if (rigaNonValida) replica("500 Command too long or invalid\r\n"); else comando(); riga_ridimensionare = rigaNonValida = 0; if (esci_app) break; }
        else if (punto_di_codice != '\r') { if (!punto_di_codice || riga_ridimensionare >= sizeof(riga_di_ingresso) - 1) rigaNonValida = 1; else riga_di_ingresso[riga_ridimensionare++] = punto_di_codice; }
    }
    if (manuale_connessione >= 0 && dati < 0) {
        int valoreRestituito = NET_accettare(manuale_connessione);
        if (valoreRestituito >= 0) {
            if (NET_peer_e_mail(valoreRestituito) != NET_peer_e_mail(controllo)) Chiudi_rete(valoreRestituito);
            else { dati = valoreRestituito; Chiudi_rete(manuale_connessione); manuale_connessione = -1; Azioni = millisecondiDellaScheda(); }
        }
    }
    if (attivitàInEsecuzione == 1 && dati >= 0) for (unsigned budget = 0; budget < 8; budget++) {
        unsigned char blocco_di_dati[512]; int articolo_CONTA_NUMERI = leggiDallaRete(dati, blocco_di_dati, sizeof(blocco_di_dati));
        if (articolo_CONTA_NUMERI == -11) break;
        if (articolo_CONTA_NUMERI < 0) { Stop_trasferire(); replica("426 Data connection failed\r\n"); break; }
        Azioni = millisecondiDellaScheda();
        if (articolo_CONTA_NUMERI == 0) {
            int risultato = -1;
            if (!operazioneFallita) {
                int handle_di_file = pk_open(trasferire_nome, sola_scrittura_VALORE | CreaSeAssente | tagliare_Sommario, 0600);
                if (handle_di_file >= 0) { risultato = pk_write(handle_di_file, trasferire_Stato, capacitàUtilizzata); pk_close(handle_di_file); }
            }
            int operazioneRiuscita = !operazioneFallita && risultato == (int)capacitàUtilizzata; Stop_trasferire(); replica(operazioneRiuscita ? "226 Upload committed to RAM\r\n" : "552 File exceeds RAM limit or storage full\r\n"); break;
        }
        if ((unsigned)articolo_CONTA_NUMERI > sizeof(trasferire_Stato) - capacitàUtilizzata) operazioneFallita = 1;
        if (!operazioneFallita) { memcpy(trasferire_Stato + capacitàUtilizzata, blocco_di_dati, articolo_CONTA_NUMERI); capacitàUtilizzata += articolo_CONTA_NUMERI; }
    }
    if (attivitàInEsecuzione == 2 && dati >= 0) {
        int articolo_CONTA_NUMERI = NET_scrivere(dati, trasferire_Stato + quantitàInviata, capacitàUtilizzata - quantitàInviata);
        if (articolo_CONTA_NUMERI >= 0) { quantitàInviata += articolo_CONTA_NUMERI; Azioni = millisecondiDellaScheda(); if (quantitàInviata == capacitàUtilizzata) { Stop_trasferire(); replica("226 Transfer complete\r\n"); } }
        else if (articolo_CONTA_NUMERI != -11) { Stop_trasferire(); replica("426 Data connection failed\r\n"); }
    }
    if (quantitàDiRispostaInviata < replica_ridimensionare) {
        int articolo_CONTA_NUMERI = NET_scrivere(controllo, risposteInviate + quantitàDiRispostaInviata, replica_ridimensionare - quantitàDiRispostaInviata);
        if (articolo_CONTA_NUMERI > 0) quantitàDiRispostaInviata += articolo_CONTA_NUMERI; else if (articolo_CONTA_NUMERI != -11) { scollegare(); return; }
    }
    if (quantitàDiRispostaInviata == replica_ridimensionare) { replica_ridimensionare = quantitàDiRispostaInviata = 0; if (esci_app) scollegare(); }
}

extern __typeof__(trasferimento_di_file_controllo) ftp_control __attribute__((alias("trasferimento_di_file_controllo")));
extern __typeof__(ispezionaTrasferimentoDiFile) ftp_poll __attribute__((alias("ispezionaTrasferimentoDiFile")));
