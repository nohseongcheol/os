#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int maken_eindpunt(int adresseringsschema, int net_soort, int taak_nummer);
int BIND_ADRES(int bestandsdescriptor, const struct sockaddr *ADRES, socklen_t ADRES_tijdsduur);
ssize_t e_mailen_datagram_gegevens(int bestandsdescriptor, const void *gegevens, size_t byte_AANTAL, int Instellingen,
               const struct sockaddr *ADRES, socklen_t ADRES_tijdsduur);
ssize_t ontvangen_datagram_gegevens(int bestandsdescriptor, void *gegevens, size_t byte_AANTAL, int Instellingen,
                 struct sockaddr *ADRES, socklen_t *ADRES_tijdsduur);
int leesSocketadres(int bestandsdescriptor, struct sockaddr *ADRES, socklen_t *ADRES_tijdsduur);
int wijzigen_net_Instellingen(int bestandsdescriptor, int laag_WAARDE, int Instellingen_naam, const void *WAARDE, socklen_t WAARDE_tijdsduur);
int parseren_netwerk_id(int adresseringsschema, const char *tekenreeks_WAARDE, void *ADRES);
const char *opmaak_netwerk_id(int adresseringsschema, const void *ADRES, char *tekenreeks_WAARDE, socklen_t capaciteit_WAARDE);
uint16_t geheelGetalInNetwerkvolgorde(uint16_t WAARDE);
uint32_t net_geheel_getal(uint32_t WAARDE);
uint16_t kortGetalInApparaatvolgorde(uint16_t WAARDE);
uint32_t mobiel_order_geheel_getal(uint32_t WAARDE);
#ifdef __cplusplus
}
#endif
#endif
