#include "../Denominazione/NomiDiCollegamentoMacchina.h"
// AOT 슬롯은 uintptr_t. Java 도구의 file/uscitaTesto/인수는 compilaTutto EL0 SVC를 거친다.
#include "invocaRoutine.h"
#include "java-resources.h"
#include "aggregare.h"
typedef uintptr_t computer_Word;
static int Valore_categoria;
static int pacchettoJarAttivo, spostaArgomentoDelPacchetto;
static computer_Word argomentoInoltrato[8][257];
static unsigned surrogatoUTF16InAttesa;
extern int32_t ingressoJava(void);
static intptr_t invocaRoutine(unsigned articolo_CONTA_NUMERI, computer_Word primoValore, computer_Word SECONDO_VALORE, computer_Word punto_di_codice) {
    return invocaCodiceUtente(articolo_CONTA_NUMERI, primoValore, SECONDO_VALORE, punto_di_codice, 0, 0, 0);
}
static void valoriDeiByte(const char *dati_funzione, size_t articolo_CONTA_NUMERI) { invocaRoutine(1, 1, (computer_Word)dati_funzione, articolo_CONTA_NUMERI); }
static void carattere(unsigned punto_di_codice) {
    unsigned char dati[4]; unsigned articolo_CONTA_NUMERI = 0;
    if (punto_di_codice < 128) dati[articolo_CONTA_NUMERI++] = punto_di_codice;
    else if (punto_di_codice < 2048) { dati[articolo_CONTA_NUMERI++] = 0xc0 | (punto_di_codice >> 6); dati[articolo_CONTA_NUMERI++] = 0x80 | (punto_di_codice & 63); }
    else if (punto_di_codice < 65536) { dati[articolo_CONTA_NUMERI++] = 0xe0 | (punto_di_codice >> 12); dati[articolo_CONTA_NUMERI++] = 0x80 | ((punto_di_codice >> 6) & 63); dati[articolo_CONTA_NUMERI++] = 0x80 | (punto_di_codice & 63); }
    else { dati[articolo_CONTA_NUMERI++] = 0xf0 | (punto_di_codice >> 18); dati[articolo_CONTA_NUMERI++] = 0x80 | ((punto_di_codice >> 12) & 63); dati[articolo_CONTA_NUMERI++] = 0x80 | ((punto_di_codice >> 6) & 63); dati[articolo_CONTA_NUMERI++] = 0x80 | (punto_di_codice & 63); }
    valoriDeiByte((const char *)dati, articolo_CONTA_NUMERI);
}
computer_Word strumento_carattere(computer_Word VALORE) {
    unsigned punto_di_codice = VALORE;
    if (surrogatoUTF16InAttesa) {
        unsigned parteAlta = surrogatoUTF16InAttesa; surrogatoUTF16InAttesa = 0;
        if (punto_di_codice >= 0xdc00 && punto_di_codice <= 0xdfff) { carattere(0x10000 + ((parteAlta - 0xd800) << 10) + punto_di_codice - 0xdc00); return 1; }
        carattere(0xfffd);
    }
    if (punto_di_codice >= 0xd800 && punto_di_codice <= 0xdbff) surrogatoUTF16InAttesa = punto_di_codice;
    else carattere(punto_di_codice > 0x10ffff || (punto_di_codice >= 0xdc00 && punto_di_codice <= 0xdfff) ? 0xfffd : punto_di_codice);
    return 1;
}
computer_Word strumento_stampare(computer_Word VALORE) {
    const computer_Word *stringa_dati = (const computer_Word *)VALORE;
    for (computer_Word indiceOrdinale = 0; indiceOrdinale < stringa_dati[0]; indiceOrdinale++) strumento_carattere(stringa_dati[indiceOrdinale + 1]);
    return stringa_dati[0];
}
static int percorso(computer_Word oggetto_fonti, char KR_dati[512]) {
    const computer_Word *primoValore = (const computer_Word *)oggetto_fonti;
    unsigned capacitàUtilizzata = 0;
    for (computer_Word indiceOrdinale = 1; indiceOrdinale <= primoValore[0] && primoValore[indiceOrdinale]; indiceOrdinale++) {
        unsigned punto_di_codice = primoValore[indiceOrdinale];
        // UTF-16 -> UTF-8. 기존 도구의 char[] metodo_MODA 경로와 호환한다.
        if (punto_di_codice >= 0xd800 && punto_di_codice <= 0xdbff && indiceOrdinale < primoValore[0] && primoValore[indiceOrdinale + 1] >= 0xdc00 && primoValore[indiceOrdinale + 1] <= 0xdfff)
            { unsigned valoreBasso = primoValore[++indiceOrdinale]; punto_di_codice = 0x10000 + ((punto_di_codice - 0xd800) << 10) + valoreBasso - 0xdc00; }
        else if (punto_di_codice >= 0xd800 && punto_di_codice <= 0xdfff) return -22;
        unsigned articolo_CONTA_NUMERI = punto_di_codice < 128 ? 1 : punto_di_codice < 2048 ? 2 : punto_di_codice < 65536 ? 3 : 4;
        if (capacitàUtilizzata + articolo_CONTA_NUMERI > 511) return -36;
        if (articolo_CONTA_NUMERI == 1) KR_dati[capacitàUtilizzata++] = punto_di_codice;
        else {
            KR_dati[capacitàUtilizzata++] = (articolo_CONTA_NUMERI == 2 ? 0xc0 : articolo_CONTA_NUMERI == 3 ? 0xe0 : 0xf0) | (punto_di_codice >> (6 * (articolo_CONTA_NUMERI - 1)));
            for (unsigned ordinaleInterno = articolo_CONTA_NUMERI - 1; ordinaleInterno; ordinaleInterno--) KR_dati[capacitàUtilizzata++] = 0x80 | ((punto_di_codice >> (6 * (ordinaleInterno - 1))) & 63);
        }
    }
    KR_dati[capacitàUtilizzata] = 0; return capacitàUtilizzata ? 0 : -22;
}
computer_Word strumento_aperto(computer_Word Nome, computer_Word configurazione_BITS) {
    char dati_funzione[512]; int errore = percorso(Nome, dati_funzione);
    return (uint32_t)(errore ? errore : invocaRoutine(3, (computer_Word)dati_funzione, configurazione_BITS, 0));
}
computer_Word strumento_Chiudi(computer_Word handle_di_file) { return (uint32_t)invocaRoutine(4, handle_di_file, 0, 0); }
computer_Word leggiByteDelloStrumento(computer_Word handle_di_file) {
    unsigned char SECONDO_VALORE; intptr_t articolo_CONTA_NUMERI = invocaRoutine(2, handle_di_file, (computer_Word)&SECONDO_VALORE, 1);
    return (uint32_t)(articolo_CONTA_NUMERI == 1 ? SECONDO_VALORE : articolo_CONTA_NUMERI == 0 ? 256 : articolo_CONTA_NUMERI);
}
computer_Word strumento_scrivere_byte(computer_Word handle_di_file, computer_Word VALORE) {
    unsigned char SECONDO_VALORE = VALORE; return (uint32_t)invocaRoutine(1, handle_di_file, (computer_Word)&SECONDO_VALORE, 1);
}
computer_Word leggiDalloStrumento(computer_Word Nome, computer_Word meta_dati_e_mail) {
    if (pacchettoJarAttivo) {
        char dati_funzione[512]; int errore = percorso(Nome, dati_funzione); if (errore) return (uint32_t)errore;
        unsigned articolo_CONTA_NUMERI = 0; while (dati_funzione[articolo_CONTA_NUMERI]) articolo_CONTA_NUMERI++;
        if (articolo_CONTA_NUMERI >= 6) for (unsigned indiceOrdinale = 0; indiceOrdinale < articolo_CONTA_NUMERI - 6; indiceOrdinale++) if (dati_funzione[indiceOrdinale] == '.') dati_funzione[indiceOrdinale] = '/';
        unsigned char valoriDeiByte[16384]; computer_Word *meta_VALORE_funzione = (computer_Word *)meta_dati_e_mail;
        int RICEV_SCAD_CONTA_NUMERI = leggiPacchettoJar(dati_funzione, valoriDeiByte, meta_VALORE_funzione[0] < sizeof(valoriDeiByte) ? meta_VALORE_funzione[0] : sizeof(valoriDeiByte));
        if (RICEV_SCAD_CONTA_NUMERI >= 0) { for (int indiceOrdinale = 0; indiceOrdinale < RICEV_SCAD_CONTA_NUMERI; indiceOrdinale++) meta_VALORE_funzione[indiceOrdinale + 1] = valoriDeiByte[indiceOrdinale]; return RICEV_SCAD_CONTA_NUMERI; }
        if (RICEV_SCAD_CONTA_NUMERI != -2) return (uint32_t)RICEV_SCAD_CONTA_NUMERI;
    }
    int handle_di_file = pacchettoJarAttivo ? -2 : (int32_t)strumento_aperto(Nome, 0);
    if (handle_di_file < 0) {
        char dati_funzione[512]; int errore = percorso(Nome, dati_funzione); if (errore) return (uint32_t)errore;
        for (unsigned indiceOrdinale = 0; indiceOrdinale < sizeof(elencoDelleClassiJava) / sizeof(elencoDelleClassiJava[0]); indiceOrdinale++) {
            const char *Avanti_SCARTO = elencoDelleClassiJava[indiceOrdinale].Nome; unsigned ordinaleInterno = 0;
            while (dati_funzione[ordinaleInterno] && dati_funzione[ordinaleInterno] == Avanti_SCARTO[ordinaleInterno]) ordinaleInterno++;
            if (dati_funzione[ordinaleInterno] || Avanti_SCARTO[ordinaleInterno]) continue;
            computer_Word *meta_VALORE_funzione = (computer_Word *)meta_dati_e_mail;
            if (meta_VALORE_funzione[0] < elencoDelleClassiJava[indiceOrdinale].Dimensione) return (uint32_t)-27;
            for (ordinaleInterno = 0; ordinaleInterno < elencoDelleClassiJava[indiceOrdinale].Dimensione; ordinaleInterno++) meta_VALORE_funzione[ordinaleInterno + 1] = elencoDelleClassiJava[indiceOrdinale].dati[ordinaleInterno];
            return elencoDelleClassiJava[indiceOrdinale].Dimensione;
        }
        return (uint32_t)handle_di_file;
    }
    computer_Word *primoValore = (computer_Word *)meta_dati_e_mail;
    intptr_t Dimensione = invocaRoutine(9, handle_di_file, 0, 0), Completate_importo = 0;
    if (Dimensione < 0 || (computer_Word)Dimensione > primoValore[0]) { strumento_Chiudi(handle_di_file); return (uint32_t)(Dimensione < 0 ? Dimensione : -27); }
    unsigned char blocco_di_dati[256];
    while (Completate_importo < Dimensione) {
        intptr_t articolo_CONTA_NUMERI = invocaRoutine(2, handle_di_file, (computer_Word)blocco_di_dati, Dimensione - Completate_importo < 256 ? Dimensione - Completate_importo : 256);
        if (articolo_CONTA_NUMERI <= 0) { strumento_Chiudi(handle_di_file); return (uint32_t)(articolo_CONTA_NUMERI ? articolo_CONTA_NUMERI : -5); }
        for (intptr_t indiceOrdinale = 0; indiceOrdinale < articolo_CONTA_NUMERI; indiceOrdinale++) primoValore[1 + Completate_importo + indiceOrdinale] = blocco_di_dati[indiceOrdinale];
        Completate_importo += articolo_CONTA_NUMERI;
    }
    strumento_Chiudi(handle_di_file); return Completate_importo;
}
computer_Word strumento_scrivere(computer_Word Nome, computer_Word datiDiOrigine, computer_Word voce_CONTA_NUMERI) {
    const computer_Word *primoValore = (const computer_Word *)datiDiOrigine;
    if (voce_CONTA_NUMERI > primoValore[0] || voce_CONTA_NUMERI > 16384) return (uint32_t)-27;
    int handle_di_file = (int32_t)strumento_aperto(Nome, 577); if (handle_di_file < 0) return (uint32_t)handle_di_file;
    unsigned char blocco_di_dati[256]; computer_Word Completate_importo = 0;
    while (Completate_importo < voce_CONTA_NUMERI) {
        computer_Word articolo_CONTA_NUMERI = voce_CONTA_NUMERI - Completate_importo < 256 ? voce_CONTA_NUMERI - Completate_importo : 256;
        for (computer_Word indiceOrdinale = 0; indiceOrdinale < articolo_CONTA_NUMERI; indiceOrdinale++) blocco_di_dati[indiceOrdinale] = primoValore[1 + Completate_importo + indiceOrdinale];
        intptr_t risultato = invocaRoutine(1, handle_di_file, (computer_Word)blocco_di_dati, articolo_CONTA_NUMERI);
        if (risultato <= 0) { strumento_Chiudi(handle_di_file); return (uint32_t)(risultato ? risultato : -5); }
        Completate_importo += risultato;
    }
    strumento_Chiudi(handle_di_file); return voce_CONTA_NUMERI;
}
computer_Word numeroDiArgomentiDelloStrumento(void) { return invocaRoutine(15, UINTPTR_MAX, 0, 0) - (pacchettoJarAttivo ? spostaArgomentoDelPacchetto : 0); }
computer_Word strumento_argomento(computer_Word CERCA_INDICE) {
    static const computer_Word vuota_VALORE[1] = {0};
    if (CERCA_INDICE >= 8) return (computer_Word)vuota_VALORE;
    unsigned char input[256]; intptr_t articolo_CONTA_NUMERI;
    if (pacchettoJarAttivo && CERCA_INDICE == 0) { const char *dati_funzione = classePrincipaleDelPacchetto(); articolo_CONTA_NUMERI = 0; while (dati_funzione[articolo_CONTA_NUMERI] && articolo_CONTA_NUMERI < 255) { input[articolo_CONTA_NUMERI] = dati_funzione[articolo_CONTA_NUMERI]; articolo_CONTA_NUMERI++; } }
    else articolo_CONTA_NUMERI = invocaRoutine(15, CERCA_INDICE + (pacchettoJarAttivo ? spostaArgomentoDelPacchetto : 0), (computer_Word)input, sizeof(input));
    if (articolo_CONTA_NUMERI < 0) return (computer_Word)vuota_VALORE;
    computer_Word *KR_dati = argomentoInoltrato[CERCA_INDICE]; unsigned voce_CONTA_NUMERI = 0;
    for (intptr_t indiceOrdinale = 0; indiceOrdinale < articolo_CONTA_NUMERI;) {
        unsigned punto_di_codice = input[indiceOrdinale++], altriDatiDisponibili = punto_di_codice < 128 ? 0 : punto_di_codice >= 0xc2 && punto_di_codice < 0xe0 ? 1 : punto_di_codice < 0xf0 && punto_di_codice >= 0xe0 ? 2 : punto_di_codice >= 0xf0 && punto_di_codice <= 0xf4 ? 3 : 4;
        if (altriDatiDisponibili == 4 || indiceOrdinale + altriDatiDisponibili > articolo_CONTA_NUMERI) { KR_dati[++voce_CONTA_NUMERI] = 0xfffd; continue; }
        unsigned datiMinimi = altriDatiDisponibili == 1 ? 128 : altriDatiDisponibili == 2 ? 2048 : altriDatiDisponibili == 3 ? 65536 : 0;
        if (altriDatiDisponibili) punto_di_codice &= (1u << (6 - altriDatiDisponibili)) - 1;
        unsigned ordinaleInterno = 0;
        while (ordinaleInterno < altriDatiDisponibili && (input[indiceOrdinale] & 0xc0) == 0x80) { punto_di_codice = (punto_di_codice << 6) | (input[indiceOrdinale++] & 63); ordinaleInterno++; }
        if (ordinaleInterno != altriDatiDisponibili || punto_di_codice < datiMinimi || punto_di_codice > 0x10ffff || (punto_di_codice >= 0xd800 && punto_di_codice <= 0xdfff)) punto_di_codice = 0xfffd;
        if (punto_di_codice >= 65536) { punto_di_codice -= 65536; KR_dati[++voce_CONTA_NUMERI] = 0xd800 | (punto_di_codice >> 10); KR_dati[++voce_CONTA_NUMERI] = 0xdc00 | (punto_di_codice & 1023); }
        else KR_dati[++voce_CONTA_NUMERI] = punto_di_codice;
    }
    KR_dati[0] = voce_CONTA_NUMERI; return (computer_Word)KR_dati;
}
computer_Word strumento_Kind(void) { return Valore_categoria; }
void erroreFataleDelNucleo(const char *informativa_SMS) {
    const char *dati_funzione = informativa_SMS; while (*dati_funzione) dati_funzione++;
    valoriDeiByte("Java tool runtime error: ", 25); valoriDeiByte(informativa_SMS, dati_funzione - informativa_SMS); carattere(10);
    invocaRoutine(6, 1, 0, 0); for (;;) {}
}
int START_USER_app(int metodo_MODA) {
    Valore_categoria = metodo_MODA;
    unsigned char primaVoce[256]; intptr_t articolo_CONTA_NUMERI = invocaRoutine(15, 0, (computer_Word)primaVoce, sizeof(primaVoce));
    if (metodo_MODA == 2 || (metodo_MODA == 1 && articolo_CONTA_NUMERI == 4 && primaVoce[0] == '-' && primaVoce[1] == 'j' && primaVoce[2] == 'a' && primaVoce[3] == 'r')) {
        spostaArgomentoDelPacchetto = metodo_MODA == 2 ? 0 : 1;
        char File_voce_nome[256]; intptr_t durata_dati = invocaRoutine(15, spostaArgomentoDelPacchetto, (computer_Word)File_voce_nome, sizeof(File_voce_nome));
        if (durata_dati <= 0 || apriPacchettoJar(File_voce_nome) < 0) {
            static const char errore[] = "JAR error: invalid/unsupported archive or Main-Class\n";
            valoriDeiByte(errore, sizeof(errore) - 1); return 1;
        }
        pacchettoJarAttivo = 1;
    }
    int risultato = ingressoJava();
    if (surrogatoUTF16InAttesa) carattere(0xfffd);
    return risultato;
}

// UDP는 nativo 커널의 SVC를 통과하며 Regolari_articolo 127.0.0.1만 제공한다.
struct indirizzoJava { uint16_t serie, numero_di_porta; uint32_t e_mail; unsigned char valore_uguale_a_zero[8]; };
static struct indirizzoJava UDP_e_mail(unsigned numero_di_porta) {
    struct indirizzoJava primoValore = {2, (uint16_t)((numero_di_porta << 8) | (numero_di_porta >> 8)), 0x0100007f, {0}}; return primoValore;
}
computer_Word strumento_UDP_aperto(computer_Word numero_di_porta) {
    intptr_t handle_di_file = invocaRoutine(32, 2, 2, 17); if (handle_di_file < 0) return (uint32_t)handle_di_file;
    struct indirizzoJava primoValore = UDP_e_mail(numero_di_porta);
    primoValore.e_mail = 0;
    intptr_t Stato_VALORE = invocaRoutine(33, handle_di_file, (computer_Word)&primoValore, sizeof(primoValore));
    if (Stato_VALORE < 0) { strumento_Chiudi(handle_di_file); return (uint32_t)Stato_VALORE; }
    return handle_di_file;
}
computer_Word strumento_UDP_inviare(computer_Word handle_di_file, computer_Word numero_di_porta, computer_Word array_VALORE, computer_Word durata_VALORE) {
    const computer_Word *indirizzoDiOrigine = (const computer_Word *)array_VALORE; unsigned char dati[512];
    if (durata_VALORE > 512 || durata_VALORE > indirizzoDiOrigine[0]) return (uint32_t)-90;
    for (computer_Word indiceOrdinale = 0; indiceOrdinale < durata_VALORE; indiceOrdinale++) dati[indiceOrdinale] = indirizzoDiOrigine[indiceOrdinale + 1];
    struct indirizzoJava primoValore = UDP_e_mail(numero_di_porta);
    return (uint32_t)invocaCodiceUtente(34, handle_di_file, (computer_Word)dati, durata_VALORE, 0, (computer_Word)&primoValore, sizeof(primoValore));
}
static uint32_t invertiOrdineDeiByte(uint32_t articolo_CONTA_NUMERI) { return (articolo_CONTA_NUMERI>>24)|((articolo_CONTA_NUMERI>>8)&0xff00)|((articolo_CONTA_NUMERI<<8)&0xff0000)|(articolo_CONTA_NUMERI<<24); }
computer_Word strumento_UDP_inviare_e_mail(computer_Word handle_di_file, computer_Word e_mail, computer_Word numero_di_porta, computer_Word array_VALORE, computer_Word durata_VALORE) {
    const computer_Word *indirizzoDiOrigine = (const computer_Word *)array_VALORE; unsigned char dati[512];
    if (durata_VALORE > 512 || durata_VALORE > indirizzoDiOrigine[0]) return (uint32_t)-90;
    for (computer_Word indiceOrdinale = 0; indiceOrdinale < durata_VALORE; indiceOrdinale++) dati[indiceOrdinale] = indirizzoDiOrigine[indiceOrdinale + 1];
    struct indirizzoJava primoValore = UDP_e_mail(numero_di_porta); primoValore.e_mail = invertiOrdineDeiByte(e_mail);
    return (uint32_t)invocaCodiceUtente(34, handle_di_file, (computer_Word)dati, durata_VALORE, 0, (computer_Word)&primoValore, sizeof(primoValore));
}
computer_Word strumento_CONNETTI(computer_Word handle_di_file, computer_Word e_mail, computer_Word numero_di_porta) {
    struct indirizzoJava primoValore = UDP_e_mail(numero_di_porta); primoValore.e_mail = invertiOrdineDeiByte(e_mail);
    uint32_t avvia = invocaRoutine(7, 0, 0, 0);
    for (;;) {
        intptr_t risultato = invocaRoutine(37, handle_di_file, (computer_Word)&primoValore, sizeof(primoValore));
        if (risultato != -115) return (uint32_t)risultato;
        if ((uint32_t)(invocaRoutine(7, 0, 0, 0) - avvia) >= 1000) return (uint32_t)-110;
    }
}
computer_Word riceviDatagrammaNelloStrumento(computer_Word handle_di_file, computer_Word array_VALORE, computer_Word buffer_capacità) {
    computer_Word *meta_e_mail = (computer_Word *)array_VALORE; unsigned char dati[512];
    if (buffer_capacità > 512 || meta_e_mail[0] < 514) return (uint32_t)-90;
    struct indirizzoJava primoValore; unsigned durata_dati = sizeof(primoValore);
    intptr_t articolo_CONTA_NUMERI = invocaCodiceUtente(35, handle_di_file, (computer_Word)dati, buffer_capacità, 0, (computer_Word)&primoValore, (computer_Word)&durata_dati);
    if (articolo_CONTA_NUMERI >= 0) { for (intptr_t indiceOrdinale = 0; indiceOrdinale < articolo_CONTA_NUMERI; indiceOrdinale++) meta_e_mail[indiceOrdinale + 1] = dati[indiceOrdinale]; meta_e_mail[513] = (primoValore.numero_di_porta << 8 | primoValore.numero_di_porta >> 8) & 65535; meta_e_mail[514] = invertiOrdineDeiByte(primoValore.e_mail); }
    return (uint32_t)articolo_CONTA_NUMERI;
}
computer_Word strumento_UDP_porta(computer_Word handle_di_file) {
    struct indirizzoJava primoValore; unsigned durata_dati = sizeof(primoValore);
    intptr_t valoreRestituito = invocaRoutine(36, handle_di_file, (computer_Word)&primoValore, (computer_Word)&durata_dati);
    return (uint32_t)(valoreRestituito < 0 ? valoreRestituito : (primoValore.numero_di_porta << 8 | primoValore.numero_di_porta >> 8) & 65535);
}
computer_Word millisecondiDelloStrumento(void) { return (uint32_t)invocaRoutine(7, 0, 0, 0); }
computer_Word larghezzaDelloSchermoDelloStrumento(void) { return (uint32_t)leggiLarghezzaDelloSchermo(); }
computer_Word strumento_schermata_altezza(void) { return (uint32_t)leggiAltezzaDelloSchermo(); }
computer_Word strumento_grafica_aspetta(void) { return (uint32_t)attendiTastoDelloSchermo(); }
computer_Word strumento_rettangolo(computer_Word coordinata_x, computer_Word Y_coordinata, computer_Word larghezzaRichiesta, computer_Word richiesto_altezza_VALORE, computer_Word coloreDelPixel) {
    return (uint32_t)invocaCodiceUtente(13, coordinata_x, Y_coordinata, coloreDelPixel, larghezzaRichiesta, richiesto_altezza_VALORE, 0);
}

computer_Word strumento_Stream(computer_Word Azione,computer_Word handle_di_file,computer_Word VALORE){
    if(Azione==0)return (uint32_t)invocaRoutine(32,2,1,6);
    struct indirizzoJava primoValore=UDP_e_mail(VALORE);
    if(Azione==1){primoValore.e_mail=0;intptr_t valoreRestituito=invocaRoutine(33,handle_di_file,(computer_Word)&primoValore,sizeof(primoValore));return (uint32_t)(valoreRestituito<0?valoreRestituito:invocaRoutine(38,handle_di_file,4,0));}
    if(Azione==2)return (uint32_t)invocaRoutine(37,handle_di_file,(computer_Word)&primoValore,sizeof(primoValore));
    if(Azione==3)return (uint32_t)invocaRoutine(39,handle_di_file,0,0);
    if(Azione==4)return strumento_UDP_porta(handle_di_file);
    if(Azione==5)return (uint32_t)invocaRoutine(40,handle_di_file,0,0);
    return (uint32_t)-22;
}
computer_Word strumento_GUI(computer_Word Azione,computer_Word identificatore_VALORE,computer_Word primoValore,computer_Word SECONDO_VALORE,computer_Word punto_di_codice,computer_Word meta_dati){return (uint32_t)invocaCodiceUtente(20,Azione,identificatore_VALORE,primoValore,SECONDO_VALORE,punto_di_codice,meta_dati);}
computer_Word strumento_GUI_SMS(computer_Word identificatore_VALORE,computer_Word array_VALORE,computer_Word articolo_CONTA_NUMERI){
    const computer_Word *indirizzoDiOrigine=(const computer_Word *)array_VALORE;uint32_t dati[127];unsigned voce_CONTA_NUMERI=0;
    if(articolo_CONTA_NUMERI>indirizzoDiOrigine[0])return (uint32_t)-22;
    for(computer_Word indiceOrdinale=0;indiceOrdinale<articolo_CONTA_NUMERI;indiceOrdinale++){unsigned codifica_dei_caratteri=indirizzoDiOrigine[indiceOrdinale+1];if(codifica_dei_caratteri>=0xd800&&codifica_dei_caratteri<=0xdbff&&indiceOrdinale+1<articolo_CONTA_NUMERI){unsigned valoreBasso=indirizzoDiOrigine[++indiceOrdinale+1];if(valoreBasso<0xdc00||valoreBasso>0xdfff)return (uint32_t)-22;codifica_dei_caratteri=0x10000+((codifica_dei_caratteri-0xd800)<<10)+valoreBasso-0xdc00;}if(voce_CONTA_NUMERI==127)return (uint32_t)-22;dati[voce_CONTA_NUMERI++]=codifica_dei_caratteri;}
    return (uint32_t)invocaCodiceUtente(21,identificatore_VALORE,(computer_Word)dati,voce_CONTA_NUMERI,0,0,0);
}

extern __typeof__(strumento_CONNETTI) tool_connect __attribute__((alias("strumento_CONNETTI")));
extern __typeof__(strumento_Chiudi) tool_close __attribute__((alias("strumento_Chiudi")));
extern __typeof__(strumento_GUI) tool_gui __attribute__((alias("strumento_GUI")));
extern __typeof__(strumento_GUI_SMS) tool_gui_text __attribute__((alias("strumento_GUI_SMS")));
extern __typeof__(strumento_Kind) tool_kind __attribute__((alias("strumento_Kind")));
extern __typeof__(strumento_Stream) tool_stream __attribute__((alias("strumento_Stream")));
extern __typeof__(strumento_UDP_aperto) tool_udp_open __attribute__((alias("strumento_UDP_aperto")));
extern __typeof__(strumento_UDP_inviare) tool_udp_send __attribute__((alias("strumento_UDP_inviare")));
extern __typeof__(strumento_UDP_inviare_e_mail) tool_udp_send_address __attribute__((alias("strumento_UDP_inviare_e_mail")));
extern __typeof__(strumento_UDP_porta) tool_udp_port __attribute__((alias("strumento_UDP_porta")));
extern __typeof__(strumento_aperto) tool_open __attribute__((alias("strumento_aperto")));
extern __typeof__(strumento_argomento) tool_argument __attribute__((alias("strumento_argomento")));
extern __typeof__(strumento_carattere) tool_character __attribute__((alias("strumento_carattere")));
extern __typeof__(strumento_grafica_aspetta) tool_graphics_wait __attribute__((alias("strumento_grafica_aspetta")));
extern __typeof__(strumento_rettangolo) tool_rectangle __attribute__((alias("strumento_rettangolo")));
extern __typeof__(strumento_scrivere) tool_write __attribute__((alias("strumento_scrivere")));
extern __typeof__(strumento_scrivere_byte) tool_write_byte __attribute__((alias("strumento_scrivere_byte")));
extern __typeof__(strumento_stampare) tool_print __attribute__((alias("strumento_stampare")));
extern __typeof__(millisecondiDelloStrumento) tool_millis __attribute__((alias("millisecondiDelloStrumento")));
extern __typeof__(leggiByteDelloStrumento) tool_read_byte __attribute__((alias("leggiByteDelloStrumento")));
extern __typeof__(numeroDiArgomentiDelloStrumento) tool_argc __attribute__((alias("numeroDiArgomentiDelloStrumento")));
extern __typeof__(leggiDalloStrumento) tool_read __attribute__((alias("leggiDalloStrumento")));
extern __typeof__(riceviDatagrammaNelloStrumento) tool_udp_recv __attribute__((alias("riceviDatagrammaNelloStrumento")));
extern __typeof__(erroreFataleDelNucleo) kernel_panic __attribute__((alias("erroreFataleDelNucleo")));
