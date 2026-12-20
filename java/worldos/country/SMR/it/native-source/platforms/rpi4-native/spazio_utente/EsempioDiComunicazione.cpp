#include "rete_ABI.h"
static cloud_socket_e_mail e_mail(unsigned porta_VALORE) {
    cloud_socket_e_mail VALORE = {}; VALORE.e_mail_serie = cloud_serie;
    VALORE.numero_di_porta = interoCortoInOrdineDiRete(porta_VALORE); VALORE.indirizzo_Internet.e_mail_VALORE = rete_intero(indirizzo_di_loopback); return VALORE;
}
extern "C" int START_USER_app(int) {
    int estremoTrasmittente = Crea_endpoint(cloud_serie, socket_di_datagramma, 0);
    int estremoRicevente = Crea_endpoint(cloud_serie, socket_di_datagramma, datagramma_protocollo);
    if (estremoTrasmittente < 0 || estremoRicevente < 0) return 1;
    cloud_socket_e_mail arrivo = e_mail(7777), partenza = e_mail(7778), indirizzoDiInvio = {};
    socket_e_mail_durata_TIPO e_mail_durata = sizeof(indirizzoDiInvio);
    if (BIND_e_mail(estremoRicevente, (socket_e_mail *)&arrivo, sizeof(arrivo))) return 2;
    if (BIND_e_mail(estremoTrasmittente, (socket_e_mail *)&arrivo, sizeof(arrivo)) != -1 || numero_errore != 98) return 3;
    if (BIND_e_mail(estremoTrasmittente, (socket_e_mail *)&partenza, sizeof(partenza))) return 4;
    static const char Contenuto_VALORE[] = "한글 UDP loopback 😀";
    char RICEV_SCAD_VALORE[64] = {};
    if (inviare_datagramma_dati(estremoTrasmittente, Contenuto_VALORE, sizeof(Contenuto_VALORE), 0, (socket_e_mail *)&arrivo, sizeof(arrivo)) != sizeof(Contenuto_VALORE)) return 5;
    if (ricevere_datagramma_dati(estremoRicevente, (void *)Contenuto_VALORE, sizeof(Contenuto_VALORE), 0, 0, 0) != -1 || numero_errore != 14) return 6;
    if (ricevere_datagramma_dati(estremoRicevente, RICEV_SCAD_VALORE, sizeof(RICEV_SCAD_VALORE), 0, (socket_e_mail *)&indirizzoDiInvio, &e_mail_durata) != sizeof(Contenuto_VALORE)) return 7;
    if (e_mail_durata != sizeof(indirizzoDiInvio) || interoCortoInOrdineDelDispositivo(indirizzoDiInvio.numero_di_porta) != 7778 || cellulare_ordine_intero(indirizzoDiInvio.indirizzo_Internet.e_mail_VALORE) != indirizzo_di_loopback) return 8;
    for (unsigned indiceOrdinale = 0; indiceOrdinale < sizeof(Contenuto_VALORE); indiceOrdinale++) if (RICEV_SCAD_VALORE[indiceOrdinale] != Contenuto_VALORE[indiceOrdinale]) return 9;
    if (ricevere_datagramma_dati(estremoRicevente, RICEV_SCAD_VALORE, sizeof(RICEV_SCAD_VALORE), 0, 0, 0) != -1 || numero_errore != 11) return 10;
    if (inviare_datagramma_dati(estremoRicevente, RICEV_SCAD_VALORE, sizeof(Contenuto_VALORE), 0, (socket_e_mail *)&indirizzoDiInvio, sizeof(indirizzoDiInvio)) != sizeof(Contenuto_VALORE)) return 11;
    if (ricevere_datagramma_dati(estremoTrasmittente, RICEV_SCAD_VALORE, 4, 0, 0, 0) != 4) return 12;
    if (ricevere_datagramma_dati(estremoTrasmittente, RICEV_SCAD_VALORE, 4, 0, 0, 0) != -1 || numero_errore != 11) return 13;
    for (int indiceOrdinale = 0; indiceOrdinale < 4; indiceOrdinale++) if (inviare_datagramma_dati(estremoTrasmittente, Contenuto_VALORE, sizeof(Contenuto_VALORE), 0, (socket_e_mail *)&arrivo, sizeof(arrivo)) != sizeof(Contenuto_VALORE)) return 14;
    if (inviare_datagramma_dati(estremoTrasmittente, Contenuto_VALORE, sizeof(Contenuto_VALORE), 0, (socket_e_mail *)&arrivo, sizeof(arrivo)) != -1 || numero_errore != 11) return 15;
    for (int indiceOrdinale = 0; indiceOrdinale < 4; indiceOrdinale++) if (ricevere_datagramma_dati(estremoRicevente, RICEV_SCAD_VALORE, sizeof(RICEV_SCAD_VALORE), 0, 0, 0) != sizeof(Contenuto_VALORE)) return 16;
    if (inviare_datagramma_dati(estremoTrasmittente, 0, 0, 0, (socket_e_mail *)&arrivo, sizeof(arrivo)) != 0 ||
        ricevere_datagramma_dati(estremoRicevente, 0, 0, 0, 0, 0) != 0) return 21;
    arrivo.indirizzo_Internet.e_mail_VALORE = rete_intero(0x08080808);
    if (inviare_datagramma_dati(estremoTrasmittente, Contenuto_VALORE, sizeof(Contenuto_VALORE), 0, (socket_e_mail *)&arrivo, sizeof(arrivo)) != -1 || numero_errore != 101) return 17;
    if (Crea_endpoint(cloud_serie, Stream_rete, datagramma_protocollo) != -1 || numero_errore != 93) return 18;
    e_mail_durata = sizeof(indirizzoDiInvio);
    if (leggiIndirizzoDelSocket(estremoRicevente, (socket_e_mail *)&indirizzoDiInvio, &e_mail_durata) || interoCortoInOrdineDelDispositivo(indirizzoDiInvio.numero_di_porta) != 7777) return 19;
    if (Chiudi_File(estremoRicevente) || Chiudi_File(estremoRicevente) != -1 || numero_errore != 9) return 20;
    // 보내는곳은 열어 둔다: Esci_app 시 프로세스별 socket 정리를 검사한다.
    static const char èCompletato[] = "EL0 UDP LOOPBACK PASS (external network unavailable)\n";
    scrivere_File_dati(1, èCompletato, sizeof(èCompletato) - 1);
    return 0;
}
