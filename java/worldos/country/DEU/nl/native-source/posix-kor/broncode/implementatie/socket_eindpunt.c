#include <NetwerkABI.h>
#include <errno.h>
#include "Bellen_grens.h"

int maken_eindpunt(int adresseringsschema, int net_soort, int taak_nummer) {
    return aanroepresultaat(jkoros_syscall(41, adresseringsschema, net_soort, taak_nummer, 0, 0));
}
int BIND_ADRES(int bestandsdescriptor, const struct sockaddr *ADRES, socklen_t ADRES_tijdsduur) {
    return aanroepresultaat(jkoros_syscall(42, bestandsdescriptor, (int)ADRES, ADRES_tijdsduur, 0, 0));
}
ssize_t e_mailen_datagram_gegevens(int bestandsdescriptor, const void *gegevens, size_t byte_AANTAL, int Instellingen,
               const struct sockaddr *ADRES, socklen_t ADRES_tijdsduur) {
    int aanvraag[2] = {(int)ADRES, ADRES_tijdsduur};
    return aanroepresultaat(jkoros_syscall(43, bestandsdescriptor, (int)gegevens, byte_AANTAL, Instellingen, (int)aanvraag));
}
ssize_t ontvangen_datagram_gegevens(int bestandsdescriptor, void *gegevens, size_t byte_AANTAL, int Instellingen,
                 struct sockaddr *ADRES, socklen_t *ADRES_tijdsduur) {
    int aanvraag[2] = {(int)ADRES, (int)ADRES_tijdsduur};
    return aanroepresultaat(jkoros_syscall(44, bestandsdescriptor, (int)gegevens, byte_AANTAL, Instellingen, (int)aanvraag));
}
int leesSocketadres(int bestandsdescriptor, struct sockaddr *ADRES, socklen_t *ADRES_tijdsduur) {
    return aanroepresultaat(jkoros_syscall(45, bestandsdescriptor, (int)ADRES, (int)ADRES_tijdsduur, 0, 0));
}
int wijzigen_net_Instellingen(int bestandsdescriptor, int laag_WAARDE, int Instellingen_naam, const void *WAARDE, socklen_t WAARDE_tijdsduur) {
    if (laag_WAARDE != SOL_SOCKET || Instellingen_naam != SO_RCVTIMEO) { errno = ENOPROTOOPT; return -1; }
    if (!WAARDE) { errno = EFAULT; return -1; }
    if (WAARDE_tijdsduur != sizeof(struct timeval)) { errno = EINVAL; return -1; }
    const struct timeval *TIJD_WAARDE = WAARDE;
    if (TIJD_WAARDE->tv_sec < 0 || TIJD_WAARDE->tv_sec > 2 || TIJD_WAARDE->tv_usec < 0 || TIJD_WAARDE->tv_usec >= 1000000) {
        errno = EINVAL; return -1;
    }
    int milliseconde = TIJD_WAARDE->tv_sec * 1000 + (TIJD_WAARDE->tv_usec + 999) / 1000;
    return aanroepresultaat(jkoros_syscall(46, bestandsdescriptor, milliseconde, 0, 0, 0));
}
uint16_t geheelGetalInNetwerkvolgorde(uint16_t WAARDE) { return (WAARDE << 8) | (WAARDE >> 8); }
uint16_t kortGetalInApparaatvolgorde(uint16_t WAARDE) { return geheelGetalInNetwerkvolgorde(WAARDE); }
uint32_t net_geheel_getal(uint32_t WAARDE) {
    return (WAARDE << 24) | ((WAARDE << 8) & 0xff0000U) | ((WAARDE >> 8) & 0xff00U) | (WAARDE >> 24);
}
uint32_t mobiel_order_geheel_getal(uint32_t WAARDE) { return net_geheel_getal(WAARDE); }
int parseren_netwerk_id(int adresseringsschema, const char *tekenreeks_WAARDE, void *ADRES) {
    if (adresseringsschema != AF_INET) { errno = EAFNOSUPPORT; return -1; }
    if (!tekenreeks_WAARDE || !ADRES) { errno = EFAULT; return -1; }
    unsigned char tijdelijkeWaarde[4];
    for (int sleuf_invoer = 0; sleuf_invoer < 4; sleuf_invoer++) {
        int WAARDE = 0, cijfers = 0;
        const char *starten = tekenreeks_WAARDE;
        while (*tekenreeks_WAARDE >= '0' && *tekenreeks_WAARDE <= '9') {
            if (++cijfers > 3) return 0;
            WAARDE = WAARDE * 10 + *tekenreeks_WAARDE++ - '0';
        }
        if (!cijfers || WAARDE > 255 || (cijfers > 1 && *starten == '0')) return 0;
        tijdelijkeWaarde[sleuf_invoer] = WAARDE;
        if (sleuf_invoer < 3) { if (*tekenreeks_WAARDE++ != '.') return 0; }
        else if (*tekenreeks_WAARDE) return 0;
    }
    for (int sleuf_invoer = 0; sleuf_invoer < 4; sleuf_invoer++) ((unsigned char *)ADRES)[sleuf_invoer] = tijdelijkeWaarde[sleuf_invoer];
    return 1;
}
const char *opmaak_netwerk_id(int adresseringsschema, const void *ADRES, char *tekenreeks_WAARDE, socklen_t capaciteit_WAARDE) {
    if (adresseringsschema != AF_INET) { errno = EAFNOSUPPORT; return 0; }
    if (!ADRES || !tekenreeks_WAARDE) { errno = EFAULT; return 0; }
    const unsigned char *nummer = ADRES;
    char tijdelijkeWaarde[16]; unsigned int tijdsduur_WAARDE = 0;
    for (int sleuf_invoer = 0; sleuf_invoer < 4; sleuf_invoer++) {
        unsigned int WAARDE = nummer[sleuf_invoer];
        if (WAARDE >= 100) tijdelijkeWaarde[tijdsduur_WAARDE++] = '0' + WAARDE / 100;
        if (WAARDE >= 10) tijdelijkeWaarde[tijdsduur_WAARDE++] = '0' + WAARDE / 10 % 10;
        tijdelijkeWaarde[tijdsduur_WAARDE++] = '0' + WAARDE % 10;
        if (sleuf_invoer < 3) tijdelijkeWaarde[tijdsduur_WAARDE++] = '.';
    }
    tijdelijkeWaarde[tijdsduur_WAARDE++] = 0;
    if (capaciteit_WAARDE < tijdsduur_WAARDE) { errno = ENOSPC; return 0; }
    for (unsigned int sleuf_invoer = 0; sleuf_invoer < tijdsduur_WAARDE; sleuf_invoer++) tekenreeks_WAARDE[sleuf_invoer] = tijdelijkeWaarde[sleuf_invoer];
    return tekenreeks_WAARDE;
}

int socket(int adresseringsschema, int net_soort, int taak_nummer) {
    return maken_eindpunt(adresseringsschema, net_soort, taak_nummer);
}
int bind(int bestandsdescriptor, const struct sockaddr *ADRES, socklen_t ADRES_tijdsduur) {
    return BIND_ADRES(bestandsdescriptor, ADRES, ADRES_tijdsduur);
}
ssize_t sendto(int bestandsdescriptor, const void *gegevens, size_t byte_AANTAL, int Instellingen,
               const struct sockaddr *ADRES, socklen_t ADRES_tijdsduur) {
    return e_mailen_datagram_gegevens(bestandsdescriptor, gegevens, byte_AANTAL, Instellingen, ADRES, ADRES_tijdsduur);
}
ssize_t recvfrom(int bestandsdescriptor, void *gegevens, size_t byte_AANTAL, int Instellingen,
                 struct sockaddr *ADRES, socklen_t *ADRES_tijdsduur) {
    return ontvangen_datagram_gegevens(bestandsdescriptor, gegevens, byte_AANTAL, Instellingen, ADRES, ADRES_tijdsduur);
}
int getsockname(int bestandsdescriptor, struct sockaddr *ADRES, socklen_t *ADRES_tijdsduur) {
    return leesSocketadres(bestandsdescriptor, ADRES, ADRES_tijdsduur);
}
int setsockopt(int bestandsdescriptor, int laag_WAARDE, int Instellingen_naam, const void *WAARDE, socklen_t WAARDE_tijdsduur) {
    return wijzigen_net_Instellingen(bestandsdescriptor, laag_WAARDE, Instellingen_naam, WAARDE, WAARDE_tijdsduur);
}
int inet_pton(int adresseringsschema, const char *tekenreeks_WAARDE, void *ADRES) {
    return parseren_netwerk_id(adresseringsschema, tekenreeks_WAARDE, ADRES);
}
const char *inet_ntop(int adresseringsschema, const void *ADRES, char *tekenreeks_WAARDE, socklen_t capaciteit_WAARDE) {
    return opmaak_netwerk_id(adresseringsschema, ADRES, tekenreeks_WAARDE, capaciteit_WAARDE);
}
uint16_t htons(uint16_t WAARDE) {
    return geheelGetalInNetwerkvolgorde(WAARDE);
}
uint32_t htonl(uint32_t WAARDE) {
    return net_geheel_getal(WAARDE);
}
uint16_t ntohs(uint16_t WAARDE) {
    return kortGetalInApparaatvolgorde(WAARDE);
}
uint32_t ntohl(uint32_t WAARDE) {
    return mobiel_order_geheel_getal(WAARDE);
}
