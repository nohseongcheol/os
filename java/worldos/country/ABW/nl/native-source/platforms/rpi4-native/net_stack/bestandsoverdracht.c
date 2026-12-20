#include "../naamgeving/koppelnamenVanMachinecode.h"
/* Passive FTP service in EL1. Uploads commit to the Java RAM VFS only after EOF. */
#include "net_stack.h"
#include "string.h"
#include "BestandsABI.h"
extern uintptr_t leesBordmilliseconden(void);
extern int32_t lengteVanJavaBestandsvermelding(int32_t), byteVanJavaBestandsvermelding(int32_t,int32_t), grootteVanJavaBestandsvermelding(int32_t);
extern int32_t aantalJavaBestandsvermeldingen(void);
static int ontvangen_poort = -1, controle = -1, handmatig_verbinding = -1, gegevens = -1;
static unsigned isAangemeld, gebruiker_OK, lijn_formaat_wijzigen, ongeldigeRegel, sluiten_app, taakInUitvoering, gebruikteCapaciteit, verzondenAantal, isMislukt;
static unsigned reactie_formaat_wijzigen, antwoordVerzonden, Volgende_poortnummer;
static uint32_t Activiteit;
static char invoerregel[256], reacties[2048], Bestand_invoer_naam[64], transfer_naam[64];
static unsigned char transfer_Status[16384];
static int komtOvereen(const char *eersteWaarde, const char *SECONDE_WAARDE) { while (*eersteWaarde && *eersteWaarde == *SECONDE_WAARDE) { eersteWaarde++; SECONDE_WAARDE++; } return *eersteWaarde == *SECONDE_WAARDE; }
static void reactie(const char *tekenreeks_gegevens) {
    size_t item_AANTAL = strlen(tekenreeks_gegevens);
    if (antwoordVerzonden) { memmove(reacties, reacties + antwoordVerzonden, reactie_formaat_wijzigen - antwoordVerzonden); reactie_formaat_wijzigen -= antwoordVerzonden; antwoordVerzonden = 0; }
    if (item_AANTAL > sizeof(reacties) - reactie_formaat_wijzigen) { sluiten_app = 1; return; }
    memcpy(reacties + reactie_formaat_wijzigen, tekenreeks_gegevens, item_AANTAL); reactie_formaat_wijzigen += item_AANTAL;
}
static void numeriekeWaarde(unsigned WAARDE, char *HR_gegevens, unsigned *item_AANTAL) {
    char cijfer_AANTAL[10]; unsigned invoer_AANTAL_8f7753a1 = 0;
    do { cijfer_AANTAL[invoer_AANTAL_8f7753a1++] = '0' + WAARDE % 10; WAARDE /= 10; } while (WAARDE);
    while (invoer_AANTAL_8f7753a1) HR_gegevens[(*item_AANTAL)++] = cijfer_AANTAL[--invoer_AANTAL_8f7753a1];
}
static void Stop_transfer(void) {
    if (gegevens >= 0) Sluiten_net(gegevens); if (handmatig_verbinding >= 0) Sluiten_net(handmatig_verbinding);
    gegevens = handmatig_verbinding = -1; taakInUitvoering = gebruikteCapaciteit = verzondenAantal = isMislukt = 0;
}
static void verbinding_verbreken(void) {
    Stop_transfer(); if (controle >= 0) Sluiten_net(controle); controle = -1;
    isAangemeld = gebruiker_OK = lijn_formaat_wijzigen = ongeldigeRegel = reactie_formaat_wijzigen = antwoordVerzonden = sluiten_app = 0;
}
int bestandsoverdracht_controle(int Actie) {
    if (Actie == 2) return ontvangen_poort >= 0;
    if (Actie == 0) { verbinding_verbreken(); if (ontvangen_poort >= 0) Sluiten_net(ontvangen_poort); ontvangen_poort = -1; return 0; }
    if (Actie != 1) return -22; if (ontvangen_poort >= 0) return 0;
    ontvangen_poort = maken_socket_eindpunt(1); if (ontvangen_poort < 0) return ontvangen_poort;
    int teruggegevenWaarde = NET_BIND(ontvangen_poort, leesNetwerkstatus(0,0), 21); if (!teruggegevenWaarde) teruggegevenWaarde = luisterOpNetwerk(ontvangen_poort);
    if (teruggegevenWaarde < 0) { Sluiten_net(ontvangen_poort); ontvangen_poort = -1; } return teruggegevenWaarde;
}
static int pad(const char *Naam) {
    unsigned item_AANTAL = 0; if (*Naam == '/') Naam++;
    if (!*Naam || komtOvereen(Naam, ".") || komtOvereen(Naam, "..")) return 0;
    Bestand_invoer_naam[item_AANTAL++] = '/';
    while (*Naam) {
        unsigned char codepoint = *Naam++;
        if (item_AANTAL >= 63 || codepoint < 32 || codepoint == 127 || codepoint == '/' || codepoint == '\\') return 0;
        Bestand_invoer_naam[item_AANTAL++] = codepoint;
    }
    Bestand_invoer_naam[item_AANTAL] = 0; return 1;
}
static void e_mailen_Lijst(int detailwaarde) {
    gebruikteCapaciteit = verzondenAantal = 0;
    for (int rangindex = 0; rangindex < aantalJavaBestandsvermeldingen(); rangindex++) {
        int item_AANTAL = lengteVanJavaBestandsvermelding(rangindex); if (item_AANTAL <= 0) continue;
        const char *interlinie_tegel = detailwaarde == 2 ? "type=file;size=" : detailwaarde == 1 ? "-rw-rw-rw- 1 user user " : "";
        unsigned invoer_AANTAL_8f7753a1 = strlen(interlinie_tegel); memcpy(transfer_Status + gebruikteCapaciteit, interlinie_tegel, invoer_AANTAL_8f7753a1); gebruikteCapaciteit += invoer_AANTAL_8f7753a1;
        if (detailwaarde) numeriekeWaarde(grootteVanJavaBestandsvermelding(rangindex), (char *)transfer_Status, &gebruikteCapaciteit);
        const char *achtervoegselwaarde = detailwaarde == 2 ? "; " : detailwaarde == 1 ? " Jan 01 00:00 " : "";
        invoer_AANTAL_8f7753a1 = strlen(achtervoegselwaarde); memcpy(transfer_Status + gebruikteCapaciteit, achtervoegselwaarde, invoer_AANTAL_8f7753a1); gebruikteCapaciteit += invoer_AANTAL_8f7753a1;
        for (int internVolgnummer = 0; internVolgnummer < item_AANTAL; internVolgnummer++) transfer_Status[gebruikteCapaciteit++] = byteVanJavaBestandsvermelding(rangindex,internVolgnummer);
        transfer_Status[gebruikteCapaciteit++] = '\r'; transfer_Status[gebruikteCapaciteit++] = '\n';
    }
}
static void Bereid_voor_handmatig_verbinding(int uitgebreid) {
    if (taakInUitvoering) { reactie("450 Transfer in progress\r\n"); return; }
    Stop_transfer(); handmatig_verbinding = maken_socket_eindpunt(1);
    if (handmatig_verbinding >= 0) hergebruikSocketadres(handmatig_verbinding);
    unsigned poortnummer = 50000 + Volgende_poortnummer++ % 8;
    if (handmatig_verbinding < 0 || NET_BIND(handmatig_verbinding, leesNetwerkstatus(0,0), poortnummer) || luisterOpNetwerk(handmatig_verbinding)) {
        Stop_transfer(); reactie("425 Cannot open passive listener\r\n"); return;
    }
    char reactie_1262b476[96]; const char *interlinie_tegel = uitgebreid ? "229 Entering Extended Passive Mode (|||" : "227 Entering Passive Mode (";
    unsigned item_AANTAL = strlen(interlinie_tegel); memcpy(reactie_1262b476, interlinie_tegel, item_AANTAL);
    if (uitgebreid) { numeriekeWaarde(poortnummer, reactie_1262b476, &item_AANTAL); reactie_1262b476[item_AANTAL++] = '|'; }
    else {
        uint32_t ADRES=leesNetwerkstatus(0,0);
        for (int plaatsingsindex=24;plaatsingsindex>=0;plaatsingsindex-=8) { numeriekeWaarde((ADRES>>plaatsingsindex)&255,reactie_1262b476,&item_AANTAL);reactie_1262b476[item_AANTAL++]=','; }
        numeriekeWaarde(poortnummer / 256, reactie_1262b476, &item_AANTAL); reactie_1262b476[item_AANTAL++] = ','; numeriekeWaarde(poortnummer % 256, reactie_1262b476, &item_AANTAL);
    }
    reactie_1262b476[item_AANTAL++] = ')'; reactie_1262b476[item_AANTAL++] = '\r'; reactie_1262b476[item_AANTAL++] = '\n'; reactie_1262b476[item_AANTAL] = 0; reactie(reactie_1262b476);
}
static void opdracht(void) {
    invoerregel[lijn_formaat_wijzigen] = 0;
    char *extraArgumenten = invoerregel; while (*extraArgumenten && *extraArgumenten != ' ') { if (*extraArgumenten >= 'a' && *extraArgumenten <= 'z') *extraArgumenten -= 32; extraArgumenten++; }
    if (*extraArgumenten) *extraArgumenten++ = 0; while (*extraArgumenten == ' ') extraArgumenten++;
    if (komtOvereen(invoerregel, "QUIT")) { Stop_transfer(); reactie("221 Goodbye\r\n"); sluiten_app = 1; return; }
    if (komtOvereen(invoerregel, "NOOP")) { reactie("200 OK\r\n"); return; }
    if (komtOvereen(invoerregel, "SYST")) { reactie("215 UNIX Type: L8\r\n"); return; }
    if (komtOvereen(invoerregel, "FEAT")) { reactie("211-Features\r\n UTF8\r\n EPSV\r\n SIZE\r\n MLST type*;size*;\r\n211 End\r\n"); return; }
    if (komtOvereen(invoerregel, "USER")) { isAangemeld = 0; gebruiker_OK = komtOvereen(extraArgumenten, "anonymous") || komtOvereen(extraArgumenten, "jkoros"); reactie(gebruiker_OK ? "331 Password required\r\n" : "530 Unknown user\r\n"); return; }
    if (komtOvereen(invoerregel, "PASS")) { isAangemeld = gebruiker_OK; reactie(isAangemeld ? "230 Anonymous RAM workspace\r\n" : "530 Send USER first\r\n"); return; }
    if (!isAangemeld) { reactie("530 Login first\r\n"); return; }
    if (komtOvereen(invoerregel, "PWD")) reactie("257 \"/\"\r\n");
    else if (komtOvereen(invoerregel, "CWD")) reactie(komtOvereen(extraArgumenten, "/") || komtOvereen(extraArgumenten, ".") ? "250 Root directory\r\n" : "550 Root files only\r\n");
    else if (komtOvereen(invoerregel, "TYPE")) reactie(komtOvereen(extraArgumenten, "I") || komtOvereen(extraArgumenten, "A") ? "200 Type set\r\n" : "504 Unsupported type\r\n");
    else if (komtOvereen(invoerregel, "OPTS")) reactie(komtOvereen(extraArgumenten, "UTF8 ON") ? "200 UTF8 enabled\r\n" : "501 Unsupported option\r\n");
    else if (komtOvereen(invoerregel, "PASV")) Bereid_voor_handmatig_verbinding(0);
    else if (komtOvereen(invoerregel, "EPSV")) { if (*extraArgumenten && !komtOvereen(extraArgumenten, "1")) reactie("522 IPv4 only\r\n"); else Bereid_voor_handmatig_verbinding(1); }
    else if (komtOvereen(invoerregel, "ABOR")) { Stop_transfer(); reactie("226 Transfer aborted\r\n"); }
    else if (komtOvereen(invoerregel, "DELE")) { reactie(pad(extraArgumenten) && pk_unlink(Bestand_invoer_naam) == 0 ? "250 Deleted\r\n" : "550 Cannot delete file\r\n"); }
    else if (komtOvereen(invoerregel, "LIST") || komtOvereen(invoerregel, "NLST") || komtOvereen(invoerregel, "MLSD")) {
        if (taakInUitvoering) { reactie("450 Transfer in progress\r\n"); return; }
        if (handmatig_verbinding < 0 && gegevens < 0) { reactie("425 Use PASV or EPSV\r\n"); return; }
        if (*extraArgumenten && !komtOvereen(extraArgumenten,"/") && !komtOvereen(extraArgumenten,".") && !komtOvereen(extraArgumenten,"-a") && !komtOvereen(extraArgumenten,"-l") && !komtOvereen(extraArgumenten,"-la")) { reactie("550 Root listing only\r\n"); return; }
        e_mailen_Lijst(komtOvereen(invoerregel,"MLSD") ? 2 : komtOvereen(invoerregel,"LIST") ? 1 : 0); taakInUitvoering = 2;
        reactie("150 Opening directory listing\r\n");
    }
    else if (komtOvereen(invoerregel, "SIZE")) {
        if (!pad(extraArgumenten)) { reactie("550 Invalid filename\r\n"); return; }
        int bestandsingang = pk_open(Bestand_invoer_naam, alleen_lezen_WAARDE, 0); if (bestandsingang < 0) { reactie("550 File unavailable\r\n"); return; }
        int Grootte = pk_size(bestandsingang); pk_close(bestandsingang); char reactie_1262b476[32] = "213 "; unsigned item_AANTAL = 4;
        numeriekeWaarde(Grootte, reactie_1262b476, &item_AANTAL); reactie_1262b476[item_AANTAL++] = '\r'; reactie_1262b476[item_AANTAL++] = '\n'; reactie_1262b476[item_AANTAL] = 0; reactie(reactie_1262b476);
    } else if (komtOvereen(invoerregel, "STOR") || komtOvereen(invoerregel, "RETR")) {
        if (taakInUitvoering) { reactie("450 Transfer in progress\r\n"); return; }
        if (handmatig_verbinding < 0 && gegevens < 0) { reactie("425 Use PASV or EPSV\r\n"); return; }
        if (!pad(extraArgumenten)) { reactie("550 Invalid filename\r\n"); return; }
        taakInUitvoering = komtOvereen(invoerregel, "STOR") ? 1 : 2; gebruikteCapaciteit = verzondenAantal = isMislukt = 0;
        memcpy(transfer_naam, Bestand_invoer_naam, strlen(Bestand_invoer_naam) + 1);
        if (taakInUitvoering == 2) {
            int bestandsingang = pk_open(Bestand_invoer_naam, alleen_lezen_WAARDE, 0);
            if (bestandsingang < 0) { taakInUitvoering = 0; reactie("550 File unavailable\r\n"); return; }
            int item_AANTAL = pk_read(bestandsingang, transfer_Status, sizeof(transfer_Status)); pk_close(bestandsingang);
            if (item_AANTAL < 0) { taakInUitvoering = 0; reactie("451 Read failed\r\n"); return; } gebruikteCapaciteit = item_AANTAL;
        }
        reactie("150 Opening binary data connection\r\n");
    } else reactie("502 Command not implemented\r\n");
}
void inspecteerBestandsoverdracht(void) {
    if (ontvangen_poort < 0) return;
    int Inkomend_verbinding = NET_accepteren(ontvangen_poort);
    if (Inkomend_verbinding >= 0) {
        if (controle >= 0) { NET_schrijven(Inkomend_verbinding, "421 One session at a time\r\n", 27); Sluiten_net(Inkomend_verbinding); }
        else { controle = Inkomend_verbinding; Activiteit = leesBordmilliseconden(); reactie("220 jkoros native ARM64 FTP ready\r\n"); }
    }
    if (controle < 0) return;
    if ((uint32_t)(leesBordmilliseconden() - Activiteit) > 60000) { verbinding_verbreken(); return; }
    if (!sluiten_app) for (unsigned budget = 0; budget < 256; budget++) {
        unsigned char codepoint; int teruggegevenWaarde = leesNetwerk(controle, &codepoint, 1);
        if (teruggegevenWaarde == -11) break; if (teruggegevenWaarde <= 0) { verbinding_verbreken(); return; } Activiteit = leesBordmilliseconden();
        if (codepoint == '\n') { if (ongeldigeRegel) reactie("500 Command too long or invalid\r\n"); else opdracht(); lijn_formaat_wijzigen = ongeldigeRegel = 0; if (sluiten_app) break; }
        else if (codepoint != '\r') { if (!codepoint || lijn_formaat_wijzigen >= sizeof(invoerregel) - 1) ongeldigeRegel = 1; else invoerregel[lijn_formaat_wijzigen++] = codepoint; }
    }
    if (handmatig_verbinding >= 0 && gegevens < 0) {
        int teruggegevenWaarde = NET_accepteren(handmatig_verbinding);
        if (teruggegevenWaarde >= 0) {
            if (NET_peer_ADRES(teruggegevenWaarde) != NET_peer_ADRES(controle)) Sluiten_net(teruggegevenWaarde);
            else { gegevens = teruggegevenWaarde; Sluiten_net(handmatig_verbinding); handmatig_verbinding = -1; Activiteit = leesBordmilliseconden(); }
        }
    }
    if (taakInUitvoering == 1 && gegevens >= 0) for (unsigned budget = 0; budget < 8; budget++) {
        unsigned char gegevensblok[512]; int item_AANTAL = leesNetwerk(gegevens, gegevensblok, sizeof(gegevensblok));
        if (item_AANTAL == -11) break;
        if (item_AANTAL < 0) { Stop_transfer(); reactie("426 Data connection failed\r\n"); break; }
        Activiteit = leesBordmilliseconden();
        if (item_AANTAL == 0) {
            int resultaat = -1;
            if (!isMislukt) {
                int bestandsingang = pk_open(transfer_naam, waardeVoorAlleenSchrijven | MaakAanBijOntbreken | afkappen_Inhoud, 0600);
                if (bestandsingang >= 0) { resultaat = pk_write(bestandsingang, transfer_Status, gebruikteCapaciteit); pk_close(bestandsingang); }
            }
            int isGeslaagd = !isMislukt && resultaat == (int)gebruikteCapaciteit; Stop_transfer(); reactie(isGeslaagd ? "226 Upload committed to RAM\r\n" : "552 File exceeds RAM limit or storage full\r\n"); break;
        }
        if ((unsigned)item_AANTAL > sizeof(transfer_Status) - gebruikteCapaciteit) isMislukt = 1;
        if (!isMislukt) { memcpy(transfer_Status + gebruikteCapaciteit, gegevensblok, item_AANTAL); gebruikteCapaciteit += item_AANTAL; }
    }
    if (taakInUitvoering == 2 && gegevens >= 0) {
        int item_AANTAL = NET_schrijven(gegevens, transfer_Status + verzondenAantal, gebruikteCapaciteit - verzondenAantal);
        if (item_AANTAL >= 0) { verzondenAantal += item_AANTAL; Activiteit = leesBordmilliseconden(); if (verzondenAantal == gebruikteCapaciteit) { Stop_transfer(); reactie("226 Transfer complete\r\n"); } }
        else if (item_AANTAL != -11) { Stop_transfer(); reactie("426 Data connection failed\r\n"); }
    }
    if (antwoordVerzonden < reactie_formaat_wijzigen) {
        int item_AANTAL = NET_schrijven(controle, reacties + antwoordVerzonden, reactie_formaat_wijzigen - antwoordVerzonden);
        if (item_AANTAL > 0) antwoordVerzonden += item_AANTAL; else if (item_AANTAL != -11) { verbinding_verbreken(); return; }
    }
    if (antwoordVerzonden == reactie_formaat_wijzigen) { reactie_formaat_wijzigen = antwoordVerzonden = 0; if (sluiten_app) verbinding_verbreken(); }
}

extern __typeof__(bestandsoverdracht_controle) ftp_control __attribute__((alias("bestandsoverdracht_controle")));
extern __typeof__(inspecteerBestandsoverdracht) ftp_poll __attribute__((alias("inspecteerBestandsoverdracht")));
