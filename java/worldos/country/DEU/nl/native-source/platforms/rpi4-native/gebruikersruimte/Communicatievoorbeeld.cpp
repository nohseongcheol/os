#include "NetwerkABI.h"
static mesh_socket_ADRES ADRES(unsigned poort_WAARDE) {
    mesh_socket_ADRES WAARDE = {}; WAARDE.ADRES_Gezin = mesh_Gezin;
    WAARDE.poortnummer = geheelGetalInNetwerkvolgorde(poort_WAARDE); WAARDE.internetadres.ADRES_WAARDE = net_geheel_getal(loopback_adres); return WAARDE;
}
extern "C" int START_gebruiker_app(int) {
    int verzendendEindpunt = maken_eindpunt(mesh_Gezin, datagramsocket, 0);
    int ontvangendEindpunt = maken_eindpunt(mesh_Gezin, datagramsocket, datagram_protocol);
    if (verzendendEindpunt < 0 || ontvangendEindpunt < 0) return 1;
    mesh_socket_ADRES aankomstwaarde = ADRES(7777), vertrekwaarde = ADRES(7778), bestemmingsadresVanZending = {};
    socket_ADRES_tijdsduur_TYPE ADRES_tijdsduur = sizeof(bestemmingsadresVanZending);
    if (BIND_ADRES(ontvangendEindpunt, (socket_ADRES *)&aankomstwaarde, sizeof(aankomstwaarde))) return 2;
    if (BIND_ADRES(verzendendEindpunt, (socket_ADRES *)&aankomstwaarde, sizeof(aankomstwaarde)) != -1 || foutnummer != 98) return 3;
    if (BIND_ADRES(verzendendEindpunt, (socket_ADRES *)&vertrekwaarde, sizeof(vertrekwaarde))) return 4;
    static const char Inhoud_WAARDE[] = "한글 UDP loopback 😀";
    char OPBRENGST_WAARDE[64] = {};
    if (e_mailen_datagram_gegevens(verzendendEindpunt, Inhoud_WAARDE, sizeof(Inhoud_WAARDE), 0, (socket_ADRES *)&aankomstwaarde, sizeof(aankomstwaarde)) != sizeof(Inhoud_WAARDE)) return 5;
    if (ontvangen_datagram_gegevens(ontvangendEindpunt, (void *)Inhoud_WAARDE, sizeof(Inhoud_WAARDE), 0, 0, 0) != -1 || foutnummer != 14) return 6;
    if (ontvangen_datagram_gegevens(ontvangendEindpunt, OPBRENGST_WAARDE, sizeof(OPBRENGST_WAARDE), 0, (socket_ADRES *)&bestemmingsadresVanZending, &ADRES_tijdsduur) != sizeof(Inhoud_WAARDE)) return 7;
    if (ADRES_tijdsduur != sizeof(bestemmingsadresVanZending) || kortGetalInApparaatvolgorde(bestemmingsadresVanZending.poortnummer) != 7778 || mobiel_order_geheel_getal(bestemmingsadresVanZending.internetadres.ADRES_WAARDE) != loopback_adres) return 8;
    for (unsigned rangindex = 0; rangindex < sizeof(Inhoud_WAARDE); rangindex++) if (OPBRENGST_WAARDE[rangindex] != Inhoud_WAARDE[rangindex]) return 9;
    if (ontvangen_datagram_gegevens(ontvangendEindpunt, OPBRENGST_WAARDE, sizeof(OPBRENGST_WAARDE), 0, 0, 0) != -1 || foutnummer != 11) return 10;
    if (e_mailen_datagram_gegevens(ontvangendEindpunt, OPBRENGST_WAARDE, sizeof(Inhoud_WAARDE), 0, (socket_ADRES *)&bestemmingsadresVanZending, sizeof(bestemmingsadresVanZending)) != sizeof(Inhoud_WAARDE)) return 11;
    if (ontvangen_datagram_gegevens(verzendendEindpunt, OPBRENGST_WAARDE, 4, 0, 0, 0) != 4) return 12;
    if (ontvangen_datagram_gegevens(verzendendEindpunt, OPBRENGST_WAARDE, 4, 0, 0, 0) != -1 || foutnummer != 11) return 13;
    for (int rangindex = 0; rangindex < 4; rangindex++) if (e_mailen_datagram_gegevens(verzendendEindpunt, Inhoud_WAARDE, sizeof(Inhoud_WAARDE), 0, (socket_ADRES *)&aankomstwaarde, sizeof(aankomstwaarde)) != sizeof(Inhoud_WAARDE)) return 14;
    if (e_mailen_datagram_gegevens(verzendendEindpunt, Inhoud_WAARDE, sizeof(Inhoud_WAARDE), 0, (socket_ADRES *)&aankomstwaarde, sizeof(aankomstwaarde)) != -1 || foutnummer != 11) return 15;
    for (int rangindex = 0; rangindex < 4; rangindex++) if (ontvangen_datagram_gegevens(ontvangendEindpunt, OPBRENGST_WAARDE, sizeof(OPBRENGST_WAARDE), 0, 0, 0) != sizeof(Inhoud_WAARDE)) return 16;
    if (e_mailen_datagram_gegevens(verzendendEindpunt, 0, 0, 0, (socket_ADRES *)&aankomstwaarde, sizeof(aankomstwaarde)) != 0 ||
        ontvangen_datagram_gegevens(ontvangendEindpunt, 0, 0, 0, 0, 0) != 0) return 21;
    aankomstwaarde.internetadres.ADRES_WAARDE = net_geheel_getal(0x08080808);
    if (e_mailen_datagram_gegevens(verzendendEindpunt, Inhoud_WAARDE, sizeof(Inhoud_WAARDE), 0, (socket_ADRES *)&aankomstwaarde, sizeof(aankomstwaarde)) != -1 || foutnummer != 101) return 17;
    if (maken_eindpunt(mesh_Gezin, Stream_net, datagram_protocol) != -1 || foutnummer != 93) return 18;
    ADRES_tijdsduur = sizeof(bestemmingsadresVanZending);
    if (leesSocketadres(ontvangendEindpunt, (socket_ADRES *)&bestemmingsadresVanZending, &ADRES_tijdsduur) || kortGetalInApparaatvolgorde(bestemmingsadresVanZending.poortnummer) != 7777) return 19;
    if (Sluiten_Bestand(ontvangendEindpunt) || Sluiten_Bestand(ontvangendEindpunt) != -1 || foutnummer != 9) return 20;
    // 보내는곳은 열어 둔다: Einde_app 시 프로세스별 socket 정리를 검사한다.
    static const char isVoltooid[] = "EL0 UDP LOOPBACK PASS (external network unavailable)\n";
    schrijven_Bestand_gegevens(1, isVoltooid, sizeof(isVoltooid) - 1);
    return 0;
}
