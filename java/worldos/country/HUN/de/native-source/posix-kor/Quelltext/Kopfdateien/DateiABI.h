#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int dateiÖffnen(const char *dateiEintragName, int einstellungenÖffnen, ...);
int dateiErstellen(const char *dateiEintragName, mode_t erlaubnisGewähren);
ssize_t dateiDatenLesen(int dateiDeskriptor, void *Daten, size_t byteAnzahl);
ssize_t dateiDatenSchreiben(int dateiDeskriptor, const void *Daten, size_t byteAnzahl);
int dateiSchließen(int dateiDeskriptor);
off_t dateiPositionieren(int dateiDeskriptor, off_t versatzwertWert, int projektWurzel);
int duplikatDateiDeskriptor(int dateiDeskriptor);
int duplikatDateiDeskriptorAnStelle(int dateiDeskriptor, int neuDeskriptor);
int dateiEintragNameEntfernen(const char *dateiEintragName);
int dateiLängeSetzen(int dateiDeskriptor, off_t byteAnzahl);
int bestätigenDateiSpeichergerät(int dateiDeskriptor);
int dateiZustandLesen(int dateiDeskriptor, struct stat *statuswertWert);
int steuerungDateiDeskriptor(int dateiDeskriptor, int befehl, ...);
#ifdef __cplusplus
}
#endif
#define ausschließlichWertLesen O_RDONLY
#define ausschließlichWertSchreiben O_WRONLY
#define LesenSchreiben O_RDWR
#define ErstellenFallsFehlend O_CREAT
#define neuDateiErstellen (O_CREAT | O_EXCL)
#define KürzenInhalt O_TRUNC
#define anStelleEndeAnhängen O_APPEND
#define tunNichtBedingungWarten O_NONBLOCK
#define VonAnfang SEEK_SET
#define aktuellWurzel SEEK_CUR
#define endeUrsprung SEEK_END
#define dateiZustand stat
typedef size_t byteAnzahlTyp;
typedef ssize_t einAusgabeErgebnisTyp;
typedef off_t dateiVersatzwertTyp;
#endif
