#include "DateiABI.h"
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

static int aufrufErgebnis(int Wert) {
    if (Wert < 0) { fehlerNummer = -Wert; return -1; }
    return Wert;
}
static int PfadAnKernÜbergeben(const char *pfad) {
    if (!pfad) return aufrufErgebnis(-14);
    size_t Länge = 0;
    while (Länge < 64 && pfad[Länge]) Länge++;
    if (aufrufErgebnis(jfs_path_start((int32_t)Länge)) < 0) return -1;
    for (size_t feldindexWert = 0; feldindexWert < Länge; feldindexWert++)
        if (aufrufErgebnis(jfs_path_byte(feldindexWert, (unsigned char)pfad[feldindexWert])) < 0) return -1;
    return 0;
}
int dateiÖffnen(const char *pfad, int einstellungenÖffnen, ...) {
    // aktuellElementeintrag 파일에는 zugriffErlaubnisse 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (PfadAnKernÜbergeben(pfad) < 0) return -1;
    return aufrufErgebnis(jfs_open(einstellungenÖffnen));
}
einAusgabeErgebnisTyp dateiDatenLesen(int dateiDeskriptor, void *Daten, size_t byteAnzahl) {
    if (byteAnzahl > INTPTR_MAX) return aufrufErgebnis(-22);
    if (!Daten && byteAnzahl) return aufrufErgebnis(-14);
    if (!byteAnzahl) return aufrufErgebnis(jfs_seek(dateiDeskriptor, 0, 1)) < 0 ? -1 : 0;
    unsigned char *datenPosition = Daten;
    size_t abgeschlossenAnzahl = 0;
    while (abgeschlossenAnzahl < byteAnzahl) {
        int Wert = jfs_read(dateiDeskriptor);
        if (Wert < 0) return abgeschlossenAnzahl ? (einAusgabeErgebnisTyp)abgeschlossenAnzahl : aufrufErgebnis(Wert);
        if (Wert == 256) break;
        datenPosition[abgeschlossenAnzahl++] = Wert;
    }
    return abgeschlossenAnzahl;
}
einAusgabeErgebnisTyp dateiDatenSchreiben(int dateiDeskriptor, const void *Daten, size_t byteAnzahl) {
    if (byteAnzahl > INTPTR_MAX) return aufrufErgebnis(-22);
    if (!Daten && byteAnzahl) return aufrufErgebnis(-14);
    if (!byteAnzahl) return aufrufErgebnis(jfs_seek(dateiDeskriptor, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *datenPosition = Daten;
    size_t abgeschlossenAnzahl = 0;
    while (abgeschlossenAnzahl < byteAnzahl) {
        int Wert = jfs_write(dateiDeskriptor, datenPosition[abgeschlossenAnzahl]);
        if (Wert < 0) return abgeschlossenAnzahl ? (einAusgabeErgebnisTyp)abgeschlossenAnzahl : aufrufErgebnis(Wert);
        abgeschlossenAnzahl++;
    }
    return abgeschlossenAnzahl;
}
int dateiSchließen(int dateiDeskriptor) { return aufrufErgebnis(jfs_close(dateiDeskriptor)); }
dateiVersatzwertTyp dateiPositionieren(int dateiDeskriptor, dateiVersatzwertTyp versatzwertWert, int ursprungPositionieren) {
    if (versatzwertWert < -16384 || versatzwertWert > 16384) return aufrufErgebnis(-22);
    return aufrufErgebnis(jfs_seek(dateiDeskriptor, (int32_t)versatzwertWert, ursprungPositionieren));
}
int dateiEintragNameEntfernen(const char *pfad) { return PfadAnKernÜbergeben(pfad) < 0 ? -1 : aufrufErgebnis(jfs_unlink()); }
int dateiLängeSetzen(int dateiDeskriptor, dateiVersatzwertTyp größe) {
    if (größe < 0 || größe > 16384) return aufrufErgebnis(-22);
    return aufrufErgebnis(jfs_truncate(dateiDeskriptor, (int32_t)größe));
}
int bestätigenDateiSpeichergerät(int dateiDeskriptor) {
    if (aufrufErgebnis(jfs_size(dateiDeskriptor)) < 0) return -1;
    return aufrufErgebnis(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 falschWert 응답하지 않는다.
}
int dateiGröße(int dateiDeskriptor) { return aufrufErgebnis(jfs_size(dateiDeskriptor)); }

/* Datei 함수도 독립된 Deutsch Funktion 심볼로 제공한다. */
int pk_open(const char *pfad,int methodeBetriebsart,...) { return dateiÖffnen(pfad,methodeBetriebsart); }
einAusgabeErgebnisTyp pk_read(int Datei,void *Daten,size_t elementeintragAnzahl) { return dateiDatenLesen(Datei,Daten,elementeintragAnzahl); }
einAusgabeErgebnisTyp pk_write(int Datei,const void *Daten,size_t elementeintragAnzahl) { return dateiDatenSchreiben(Datei,Daten,elementeintragAnzahl); }
int pk_close(int Datei) { return dateiSchließen(Datei); }
dateiVersatzwertTyp pk_lseek(int Datei,dateiVersatzwertTyp entfernungWert,int projektWurzel) { return dateiPositionieren(Datei,entfernungWert,projektWurzel); }
int pk_unlink(const char *pfad) { return dateiEintragNameEntfernen(pfad); }
int pk_ftruncate(int Datei,dateiVersatzwertTyp größe) { return dateiLängeSetzen(Datei,größe); }
int pk_fsync(int Datei) { return bestätigenDateiSpeichergerät(Datei); }
int pk_size(int Datei) { return dateiGröße(Datei); }
