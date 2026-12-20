#include "File_ABI.h"
#include "invocaRoutine.h"
static int inizializzatore_VALORE;
static volatile int inizializzatore_seme = 72;
static volatile double virgola_mobile_seme = 1.25;
static int conteggioDelleDistruzioni;
struct test_inizializzazione { test_inizializzazione() { inizializzatore_VALORE = inizializzatore_seme + 1; } } inizializzaCampiStatici;
class Automatico_File {
    int INDICE;
public:
    explicit Automatico_File(const char *Nome) : INDICE(aperto_File(Nome, in_lettura_scrittura | CreaSeAssente | tagliare_Sommario, 0600)) {}
    ~Automatico_File() { if (INDICE >= 0) Chiudi_File(INDICE); conteggioDelleDistruzioni++; }
    int descrittore_voce() const { return INDICE; }
};
extern "C" int START_USER_app(int) {
    if (inizializzatore_VALORE != 73 || invocaCodiceUtente(0, 0, 0, 0, 0, 0, 0) != 1) return 1;
    double virgola_mobile_VALORE = virgola_mobile_seme * 2.0 + 0.5;
    if (invocaCodiceUtente(0, 0, 0, 0, 0, 0, 0) != 1 || virgola_mobile_VALORE != 3.0) return 16;
    static const char Contenuto_VALORE[] = "EL0 C++ → posix-kor → Java file · 안녕하세요 😀\n";
    char valoreLetto[sizeof(Contenuto_VALORE)] = {};
    {
        Automatico_File file("spazio_utente.txt");
        int INDICE = file.descrittore_voce();
        if (INDICE < 0 || scrivere_File_dati(INDICE, Contenuto_VALORE, sizeof(Contenuto_VALORE)) != sizeof(Contenuto_VALORE)) return 2;
        if (cercare_File(INDICE, 0, DallInizio) || leggiDatiDelFile(INDICE, valoreLetto, sizeof(valoreLetto)) != sizeof(valoreLetto)) return 3;
        for (unsigned indiceOrdinale = 0; indiceOrdinale < sizeof(Contenuto_VALORE); indiceOrdinale++) if (valoreLetto[indiceOrdinale] != Contenuto_VALORE[indiceOrdinale]) return 4;
    }
    if (conteggioDelleDistruzioni != 1) return 5;
    if (scrivere_File_dati(1, Contenuto_VALORE, sizeof(Contenuto_VALORE) - 1) != sizeof(Contenuto_VALORE) - 1) return 6;
    uintptr_t voceInferiore = USER_Memoria_chiudere(0);
    if (voceInferiore != 0x02c00000 || USER_Memoria_chiudere(voceInferiore + 8192) != (intptr_t)(voceInferiore + 8192)) return 7;
    volatile unsigned char *Memoria_VALORE = (volatile unsigned char *)voceInferiore;
    if (Memoria_VALORE[0] || Memoria_VALORE[8191]) return 8;
    Memoria_VALORE[8191] = 137;
    if (USER_Memoria_chiudere(voceInferiore) != (intptr_t)voceInferiore || USER_Memoria_chiudere(voceInferiore + 8192) != (intptr_t)(voceInferiore + 8192) || Memoria_VALORE[8191]) return 9;
    // 잘못된 spazio_utente puntatore/번호는 오류이며 커널을 중단하지 않는다.
    if (scrivere_File_dati(1, (const void *)0x80000, 8) != -1 || numero_errore != 14) return 10;
    if (leggiDatiDelFile(0, (void *)Contenuto_VALORE, 1) != -1 || numero_errore != 14) return 11;
    if (invocaCodiceUtente(999, 0, 0, 0, 0, 0, 0) != -38) return 12;
    intptr_t estensioneDelloSchermo = leggiLarghezzaDelloSchermo(), schermata_durata = leggiAltezzaDelloSchermo();
    if (estensioneDelloSchermo <= 0 || schermata_durata <= 0 || invocaCodiceUtente(13, estensioneDelloSchermo-1, schermata_durata-1, 0, 2, 2, 0) != -22) return 13;
    if (schermata_rettangolo(470, 310, 80, 60, 0x40c050)) return 14;
    // 프로세스 Esci_app 시 열린 서술자가 자동 정리되어야 한다.
    if (aperto_File("spazio_utente.txt", di_sola_lettura_VALORE) < 0) return 15;
    return 0;
}
