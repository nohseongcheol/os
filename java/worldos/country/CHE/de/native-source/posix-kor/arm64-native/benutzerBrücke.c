// 동일 Deutsch 헤더를 사용하는 별도 EL0 bibliothek. betriebskernWert 직접 호출판과 혼합 unzulässigWert.
#include "DateiABI.h"
#include "aufrufen.h"
#include "NetzwerkABI.h"
static int fehlerKode;
int *pk_errno_location(void) { return &fehlerKode; }
static intptr_t geprüft(intptr_t ergebnis) { if (ergebnis < 0) { fehlerKode = -ergebnis; return -1; } return ergebnis; }
int pk_open(const char *pfad, int einstellungenÖffnen, ...) { return geprüft(benutzerAufrufen(3, (uintptr_t)pfad, einstellungenÖffnen, 0, 0, 0, 0)); }
einAusgabeErgebnisTyp pk_read(int dateiDeskriptor, void *datenPosition, size_t n) { return geprüft(benutzerAufrufen(2, dateiDeskriptor, (uintptr_t)datenPosition, n, 0, 0, 0)); }
einAusgabeErgebnisTyp pk_write(int dateiDeskriptor, const void *datenPosition, size_t n) { return geprüft(benutzerAufrufen(1, dateiDeskriptor, (uintptr_t)datenPosition, n, 0, 0, 0)); }
int pk_close(int dateiDeskriptor) { return geprüft(benutzerAufrufen(4, dateiDeskriptor, 0, 0, 0, 0, 0)); }
dateiVersatzwertTyp pk_lseek(int dateiDeskriptor, dateiVersatzwertTyp versatzwertWert, int ursprungPositionieren) { return geprüft(benutzerAufrufen(5, dateiDeskriptor, versatzwertWert, ursprungPositionieren, 0, 0, 0)); }
int pk_unlink(const char *pfad) { return geprüft(benutzerAufrufen(11, (uintptr_t)pfad, 0, 0, 0, 0, 0)); }
int pk_ftruncate(int dateiDeskriptor, dateiVersatzwertTyp größe) { return geprüft(benutzerAufrufen(10, dateiDeskriptor, größe, 0, 0, 0, 0)); }
int pk_fsync(int dateiDeskriptor) { return geprüft(benutzerAufrufen(12, dateiDeskriptor, 0, 0, 0, 0, 0)); }
int pk_size(int dateiDeskriptor) { return geprüft(benutzerAufrufen(9, dateiDeskriptor, 0, 0, 0, 0, 0)); }
int pk_socket(int adresseFamilie, int kommunikationBetriebsart, int übertragungProtokoll) { return geprüft(benutzerAufrufen(32, adresseFamilie, kommunikationBetriebsart, übertragungProtokoll, 0, 0, 0)); }
int pk_bind(int dateiDeskriptor, const struct pk_sockaddr *adresse, pk_socklen_t Länge) {
    return geprüft(benutzerAufrufen(33, dateiDeskriptor, (uintptr_t)adresse, Länge, 0, 0, 0));
}
intptr_t pk_sendto(int dateiDeskriptor, const void *Daten, size_t byteAnzahl, int einstellungen, const struct pk_sockaddr *adresse, pk_socklen_t Länge) {
    return geprüft(benutzerAufrufen(34, dateiDeskriptor, (uintptr_t)Daten, byteAnzahl, einstellungen, (uintptr_t)adresse, Länge));
}
intptr_t pk_recvfrom(int dateiDeskriptor, void *Daten, size_t byteAnzahl, int einstellungen, struct pk_sockaddr *adresse, pk_socklen_t *Länge) {
    return geprüft(benutzerAufrufen(35, dateiDeskriptor, (uintptr_t)Daten, byteAnzahl, einstellungen, (uintptr_t)adresse, (uintptr_t)Länge));
}
int pk_getsockname(int dateiDeskriptor, struct pk_sockaddr *adresse, pk_socklen_t *Länge) {
    return geprüft(benutzerAufrufen(36, dateiDeskriptor, (uintptr_t)adresse, (uintptr_t)Länge, 0, 0, 0));
}
int pk_connect(int dateiDeskriptor,const struct pk_sockaddr *adresse,pk_socklen_t Länge){return geprüft(benutzerAufrufen(37,dateiDeskriptor,(uintptr_t)adresse,Länge,0,0,0));}
int pk_listen(int dateiDeskriptor,int wartendAnzahl){return geprüft(benutzerAufrufen(38,dateiDeskriptor,wartendAnzahl,0,0,0,0));}
int pk_accept(int dateiDeskriptor,struct pk_sockaddr *adresse,pk_socklen_t *Länge){return geprüft(benutzerAufrufen(39,dateiDeskriptor,(uintptr_t)adresse,(uintptr_t)Länge,0,0,0));}

/* Deutsch 공개 함수의 tatsächlichDaten EL0 umsetzung. 구조체는 SVC에서 wertKopieren·검증한다. */
int endpunktErstellen(int adresseFamilie,int kommunikationBetriebsart,int übertragungProtokoll) {
    return geprüft(benutzerAufrufen(32,adresseFamilie,kommunikationBetriebsart,übertragungProtokoll,0,0,0));
}
int adresseZuordnen(int endpunkt,const struct NetzbuchseAdresse *adresse,netzbuchseAdresseLängeTyp Länge) {
    return geprüft(benutzerAufrufen(33,endpunkt,(uintptr_t)adresse,Länge,0,0,0));
}
intptr_t datagrammDatenSenden(int endpunkt,const void *Daten,size_t elementeintragAnzahl,int auswahlWert,const struct NetzbuchseAdresse *adresse,netzbuchseAdresseLängeTyp Länge) {
    return geprüft(benutzerAufrufen(34,endpunkt,(uintptr_t)Daten,elementeintragAnzahl,auswahlWert,(uintptr_t)adresse,Länge));
}
intptr_t datagrammDatenEmpfangen(int endpunkt,void *Daten,size_t elementeintragAnzahl,int auswahlWert,struct NetzbuchseAdresse *adresse,netzbuchseAdresseLängeTyp *Länge) {
    return geprüft(benutzerAufrufen(35,endpunkt,(uintptr_t)Daten,elementeintragAnzahl,auswahlWert,(uintptr_t)adresse,(uintptr_t)Länge));
}
int netzbuchseAdresseLesen(int endpunkt,struct NetzbuchseAdresse *adresse,netzbuchseAdresseLängeTyp *Länge) {
    return geprüft(benutzerAufrufen(36,endpunkt,(uintptr_t)adresse,(uintptr_t)Länge,0,0,0));
}
int netzwerkVerbinden(int endpunkt,const struct NetzbuchseAdresse *adresse,netzbuchseAdresseLängeTyp Länge) {
    return geprüft(benutzerAufrufen(37,endpunkt,(uintptr_t)adresse,Länge,0,0,0));
}
int fürNetzwerkVerbindungWarten(int endpunkt,int wartendAnzahl) {
    return geprüft(benutzerAufrufen(38,endpunkt,wartendAnzahl,0,0,0,0));
}
int netzwerkVerbindungAnnehmen(int endpunkt,struct NetzbuchseAdresse *adresse,netzbuchseAdresseLängeTyp *Länge) {
    return geprüft(benutzerAufrufen(39,endpunkt,(uintptr_t)adresse,(uintptr_t)Länge,0,0,0));
}

/* Datei 함수도 독립된 Deutsch Funktion 심볼로 제공한다. */
int dateiÖffnen(const char *pfad,int methodeBetriebsart,...) { return geprüft(benutzerAufrufen(3,(uintptr_t)pfad,methodeBetriebsart,0,0,0,0)); }
einAusgabeErgebnisTyp dateiDatenLesen(int Datei,void *Daten,size_t elementeintragAnzahl) { return geprüft(benutzerAufrufen(2,Datei,(uintptr_t)Daten,elementeintragAnzahl,0,0,0)); }
einAusgabeErgebnisTyp dateiDatenSchreiben(int Datei,const void *Daten,size_t elementeintragAnzahl) { return geprüft(benutzerAufrufen(1,Datei,(uintptr_t)Daten,elementeintragAnzahl,0,0,0)); }
int dateiSchließen(int Datei) { return geprüft(benutzerAufrufen(4,Datei,0,0,0,0,0)); }
dateiVersatzwertTyp dateiPositionieren(int Datei,dateiVersatzwertTyp entfernungWert,int projektWurzel) { return geprüft(benutzerAufrufen(5,Datei,entfernungWert,projektWurzel,0,0,0)); }
int dateiEintragNameEntfernen(const char *pfad) { return geprüft(benutzerAufrufen(11,(uintptr_t)pfad,0,0,0,0,0)); }
int dateiLängeSetzen(int Datei,dateiVersatzwertTyp größe) { return geprüft(benutzerAufrufen(10,Datei,größe,0,0,0,0)); }
int bestätigenDateiSpeichergerät(int Datei) { return geprüft(benutzerAufrufen(12,Datei,0,0,0,0,0)); }
int dateiGröße(int Datei) { return geprüft(benutzerAufrufen(9,Datei,0,0,0,0,0)); }
