#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int endpunktErstellen(int adresseSchema, int netzwerkArt, int vertragNummer);
int adresseZuordnen(int dateiDeskriptor, const struct sockaddr *adresse, socklen_t adresseLänge);
ssize_t datagrammDatenSenden(int dateiDeskriptor, const void *Daten, size_t byteAnzahl, int einstellungen,
               const struct sockaddr *adresse, socklen_t adresseLänge);
ssize_t datagrammDatenEmpfangen(int dateiDeskriptor, void *Daten, size_t byteAnzahl, int einstellungen,
                 struct sockaddr *adresse, socklen_t *adresseLänge);
int netzbuchseAdresseLesen(int dateiDeskriptor, struct sockaddr *adresse, socklen_t *adresseLänge);
int netzwerkEinstellungenÄndern(int dateiDeskriptor, int schichtWert, int einstellungenName, const void *Wert, socklen_t wertLänge);
int netzwerkAdresseAnalysieren(int adresseSchema, const char *Zeichenkette, void *adresse);
const char *formatNetzwerkAdresse(int adresseSchema, const void *adresse, char *Zeichenkette, socklen_t kapazitätWert);
uint16_t netzwerkKurz(uint16_t Wert);
uint32_t netzwerkGanzzahl(uint32_t Wert);
uint16_t gerätReihenfolgeKurz(uint16_t Wert);
uint32_t gerätReihenfolgeGanzzahl(uint32_t Wert);
#ifdef __cplusplus
}
#endif
#endif
