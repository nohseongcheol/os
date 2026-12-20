#include "../naamgeving/koppelnamenVanMachinecode.h"
// AOT 슬롯은 uintptr_t. Java 도구의 bestand/tekstuitvoer/인수는 bouwAlles EL0 SVC를 거친다.
#include "roepAan.h"
#include "java-resources.h"
#include "bundel.h"
typedef uintptr_t machine_Word;
static int gebied_WAARDE;
static int jarInGebruik, verschuifJARArgument;
static machine_Word doorgestuurdArgument[8][257];
static unsigned ontbrekendSurrogaatdeel;
extern int32_t JavaIngang(void);
static intptr_t roepAan(unsigned item_AANTAL, machine_Word eersteWaarde, machine_Word SECONDE_WAARDE, machine_Word codepoint) {
    return doeGebruikersaanroep(item_AANTAL, eersteWaarde, SECONDE_WAARDE, codepoint, 0, 0, 0);
}
static void bytewaarden(const char *gegevens_functie, size_t item_AANTAL) { roepAan(1, 1, (machine_Word)gegevens_functie, item_AANTAL); }
static void teken(unsigned codepoint) {
    unsigned char gegevens[4]; unsigned item_AANTAL = 0;
    if (codepoint < 128) gegevens[item_AANTAL++] = codepoint;
    else if (codepoint < 2048) { gegevens[item_AANTAL++] = 0xc0 | (codepoint >> 6); gegevens[item_AANTAL++] = 0x80 | (codepoint & 63); }
    else if (codepoint < 65536) { gegevens[item_AANTAL++] = 0xe0 | (codepoint >> 12); gegevens[item_AANTAL++] = 0x80 | ((codepoint >> 6) & 63); gegevens[item_AANTAL++] = 0x80 | (codepoint & 63); }
    else { gegevens[item_AANTAL++] = 0xf0 | (codepoint >> 18); gegevens[item_AANTAL++] = 0x80 | ((codepoint >> 12) & 63); gegevens[item_AANTAL++] = 0x80 | ((codepoint >> 6) & 63); gegevens[item_AANTAL++] = 0x80 | (codepoint & 63); }
    bytewaarden((const char *)gegevens, item_AANTAL);
}
machine_Word hulpmiddel_teken(machine_Word WAARDE) {
    unsigned codepoint = WAARDE;
    if (ontbrekendSurrogaatdeel) {
        unsigned hoogGedeelte = ontbrekendSurrogaatdeel; ontbrekendSurrogaatdeel = 0;
        if (codepoint >= 0xdc00 && codepoint <= 0xdfff) { teken(0x10000 + ((hoogGedeelte - 0xd800) << 10) + codepoint - 0xdc00); return 1; }
        teken(0xfffd);
    }
    if (codepoint >= 0xd800 && codepoint <= 0xdbff) ontbrekendSurrogaatdeel = codepoint;
    else teken(codepoint > 0x10ffff || (codepoint >= 0xdc00 && codepoint <= 0xdfff) ? 0xfffd : codepoint);
    return 1;
}
machine_Word hulpmiddel_afdrukken(machine_Word WAARDE) {
    const machine_Word *tekenreeks_gegevens = (const machine_Word *)WAARDE;
    for (machine_Word rangindex = 0; rangindex < tekenreeks_gegevens[0]; rangindex++) hulpmiddel_teken(tekenreeks_gegevens[rangindex + 1]);
    return tekenreeks_gegevens[0];
}
static int pad(machine_Word object_verwijzen, char HR_gegevens[512]) {
    const machine_Word *eersteWaarde = (const machine_Word *)object_verwijzen;
    unsigned gebruikteCapaciteit = 0;
    for (machine_Word rangindex = 1; rangindex <= eersteWaarde[0] && eersteWaarde[rangindex]; rangindex++) {
        unsigned codepoint = eersteWaarde[rangindex];
        // UTF-16 -> UTF-8. 기존 도구의 char[] methode_MODUS 경로와 호환한다.
        if (codepoint >= 0xd800 && codepoint <= 0xdbff && rangindex < eersteWaarde[0] && eersteWaarde[rangindex + 1] >= 0xdc00 && eersteWaarde[rangindex + 1] <= 0xdfff)
            { unsigned lageWaarde = eersteWaarde[++rangindex]; codepoint = 0x10000 + ((codepoint - 0xd800) << 10) + lageWaarde - 0xdc00; }
        else if (codepoint >= 0xd800 && codepoint <= 0xdfff) return -22;
        unsigned item_AANTAL = codepoint < 128 ? 1 : codepoint < 2048 ? 2 : codepoint < 65536 ? 3 : 4;
        if (gebruikteCapaciteit + item_AANTAL > 511) return -36;
        if (item_AANTAL == 1) HR_gegevens[gebruikteCapaciteit++] = codepoint;
        else {
            HR_gegevens[gebruikteCapaciteit++] = (item_AANTAL == 2 ? 0xc0 : item_AANTAL == 3 ? 0xe0 : 0xf0) | (codepoint >> (6 * (item_AANTAL - 1)));
            for (unsigned internVolgnummer = item_AANTAL - 1; internVolgnummer; internVolgnummer--) HR_gegevens[gebruikteCapaciteit++] = 0x80 | ((codepoint >> (6 * (internVolgnummer - 1))) & 63);
        }
    }
    HR_gegevens[gebruikteCapaciteit] = 0; return gebruikteCapaciteit ? 0 : -22;
}
machine_Word hulpmiddel_open(machine_Word Naam, machine_Word configuratie_BITS) {
    char gegevens_functie[512]; int fout = pad(Naam, gegevens_functie);
    return (uint32_t)(fout ? fout : roepAan(3, (machine_Word)gegevens_functie, configuratie_BITS, 0));
}
machine_Word hulpmiddel_Sluiten(machine_Word bestandsingang) { return (uint32_t)roepAan(4, bestandsingang, 0, 0); }
machine_Word leesByteVoorHulpmiddel(machine_Word bestandsingang) {
    unsigned char SECONDE_WAARDE; intptr_t item_AANTAL = roepAan(2, bestandsingang, (machine_Word)&SECONDE_WAARDE, 1);
    return (uint32_t)(item_AANTAL == 1 ? SECONDE_WAARDE : item_AANTAL == 0 ? 256 : item_AANTAL);
}
machine_Word hulpmiddel_schrijven_byte(machine_Word bestandsingang, machine_Word WAARDE) {
    unsigned char SECONDE_WAARDE = WAARDE; return (uint32_t)roepAan(1, bestandsingang, (machine_Word)&SECONDE_WAARDE, 1);
}
machine_Word leesVoorHulpmiddel(machine_Word Naam, machine_Word doel_gegevens_ADRES) {
    if (jarInGebruik) {
        char gegevens_functie[512]; int fout = pad(Naam, gegevens_functie); if (fout) return (uint32_t)fout;
        unsigned item_AANTAL = 0; while (gegevens_functie[item_AANTAL]) item_AANTAL++;
        if (item_AANTAL >= 6) for (unsigned rangindex = 0; rangindex < item_AANTAL - 6; rangindex++) if (gegevens_functie[rangindex] == '.') gegevens_functie[rangindex] = '/';
        unsigned char bytewaarden[16384]; machine_Word *doel_WAARDE_functie = (machine_Word *)doel_gegevens_ADRES;
        int OPBRENGST_AANTAL = leesJAR(gegevens_functie, bytewaarden, doel_WAARDE_functie[0] < sizeof(bytewaarden) ? doel_WAARDE_functie[0] : sizeof(bytewaarden));
        if (OPBRENGST_AANTAL >= 0) { for (int rangindex = 0; rangindex < OPBRENGST_AANTAL; rangindex++) doel_WAARDE_functie[rangindex + 1] = bytewaarden[rangindex]; return OPBRENGST_AANTAL; }
        if (OPBRENGST_AANTAL != -2) return (uint32_t)OPBRENGST_AANTAL;
    }
    int bestandsingang = jarInGebruik ? -2 : (int32_t)hulpmiddel_open(Naam, 0);
    if (bestandsingang < 0) {
        char gegevens_functie[512]; int fout = pad(Naam, gegevens_functie); if (fout) return (uint32_t)fout;
        for (unsigned rangindex = 0; rangindex < sizeof(lijstVanJavaKlassen) / sizeof(lijstVanJavaKlassen[0]); rangindex++) {
            const char *Volgende_VERSCHUIVING = lijstVanJavaKlassen[rangindex].Naam; unsigned internVolgnummer = 0;
            while (gegevens_functie[internVolgnummer] && gegevens_functie[internVolgnummer] == Volgende_VERSCHUIVING[internVolgnummer]) internVolgnummer++;
            if (gegevens_functie[internVolgnummer] || Volgende_VERSCHUIVING[internVolgnummer]) continue;
            machine_Word *doel_WAARDE_functie = (machine_Word *)doel_gegevens_ADRES;
            if (doel_WAARDE_functie[0] < lijstVanJavaKlassen[rangindex].Grootte) return (uint32_t)-27;
            for (internVolgnummer = 0; internVolgnummer < lijstVanJavaKlassen[rangindex].Grootte; internVolgnummer++) doel_WAARDE_functie[internVolgnummer + 1] = lijstVanJavaKlassen[rangindex].gegevens[internVolgnummer];
            return lijstVanJavaKlassen[rangindex].Grootte;
        }
        return (uint32_t)bestandsingang;
    }
    machine_Word *eersteWaarde = (machine_Word *)doel_gegevens_ADRES;
    intptr_t Grootte = roepAan(9, bestandsingang, 0, 0), Voltooid_aantal = 0;
    if (Grootte < 0 || (machine_Word)Grootte > eersteWaarde[0]) { hulpmiddel_Sluiten(bestandsingang); return (uint32_t)(Grootte < 0 ? Grootte : -27); }
    unsigned char gegevensblok[256];
    while (Voltooid_aantal < Grootte) {
        intptr_t item_AANTAL = roepAan(2, bestandsingang, (machine_Word)gegevensblok, Grootte - Voltooid_aantal < 256 ? Grootte - Voltooid_aantal : 256);
        if (item_AANTAL <= 0) { hulpmiddel_Sluiten(bestandsingang); return (uint32_t)(item_AANTAL ? item_AANTAL : -5); }
        for (intptr_t rangindex = 0; rangindex < item_AANTAL; rangindex++) eersteWaarde[1 + Voltooid_aantal + rangindex] = gegevensblok[rangindex];
        Voltooid_aantal += item_AANTAL;
    }
    hulpmiddel_Sluiten(bestandsingang); return Voltooid_aantal;
}
machine_Word hulpmiddel_schrijven(machine_Word Naam, machine_Word oorspronkelijkeGegevens, machine_Word invoer_AANTAL_8f7753a1) {
    const machine_Word *eersteWaarde = (const machine_Word *)oorspronkelijkeGegevens;
    if (invoer_AANTAL_8f7753a1 > eersteWaarde[0] || invoer_AANTAL_8f7753a1 > 16384) return (uint32_t)-27;
    int bestandsingang = (int32_t)hulpmiddel_open(Naam, 577); if (bestandsingang < 0) return (uint32_t)bestandsingang;
    unsigned char gegevensblok[256]; machine_Word Voltooid_aantal = 0;
    while (Voltooid_aantal < invoer_AANTAL_8f7753a1) {
        machine_Word item_AANTAL = invoer_AANTAL_8f7753a1 - Voltooid_aantal < 256 ? invoer_AANTAL_8f7753a1 - Voltooid_aantal : 256;
        for (machine_Word rangindex = 0; rangindex < item_AANTAL; rangindex++) gegevensblok[rangindex] = eersteWaarde[1 + Voltooid_aantal + rangindex];
        intptr_t resultaat = roepAan(1, bestandsingang, (machine_Word)gegevensblok, item_AANTAL);
        if (resultaat <= 0) { hulpmiddel_Sluiten(bestandsingang); return (uint32_t)(resultaat ? resultaat : -5); }
        Voltooid_aantal += resultaat;
    }
    hulpmiddel_Sluiten(bestandsingang); return invoer_AANTAL_8f7753a1;
}
machine_Word aantalHulpmiddelargumenten(void) { return roepAan(15, UINTPTR_MAX, 0, 0) - (jarInGebruik ? verschuifJARArgument : 0); }
machine_Word hulpmiddel_argument(machine_Word ZOEKEN_INDEX) {
    static const machine_Word leeg_WAARDE[1] = {0};
    if (ZOEKEN_INDEX >= 8) return (machine_Word)leeg_WAARDE;
    unsigned char invoer[256]; intptr_t item_AANTAL;
    if (jarInGebruik && ZOEKEN_INDEX == 0) { const char *gegevens_functie = hoofdklasseVanJAR(); item_AANTAL = 0; while (gegevens_functie[item_AANTAL] && item_AANTAL < 255) { invoer[item_AANTAL] = gegevens_functie[item_AANTAL]; item_AANTAL++; } }
    else item_AANTAL = roepAan(15, ZOEKEN_INDEX + (jarInGebruik ? verschuifJARArgument : 0), (machine_Word)invoer, sizeof(invoer));
    if (item_AANTAL < 0) return (machine_Word)leeg_WAARDE;
    machine_Word *HR_gegevens = doorgestuurdArgument[ZOEKEN_INDEX]; unsigned invoer_AANTAL_8f7753a1 = 0;
    for (intptr_t rangindex = 0; rangindex < item_AANTAL;) {
        unsigned codepoint = invoer[rangindex++], heeftMeer = codepoint < 128 ? 0 : codepoint >= 0xc2 && codepoint < 0xe0 ? 1 : codepoint < 0xf0 && codepoint >= 0xe0 ? 2 : codepoint >= 0xf0 && codepoint <= 0xf4 ? 3 : 4;
        if (heeftMeer == 4 || rangindex + heeftMeer > item_AANTAL) { HR_gegevens[++invoer_AANTAL_8f7753a1] = 0xfffd; continue; }
        unsigned minimaleGegevens = heeftMeer == 1 ? 128 : heeftMeer == 2 ? 2048 : heeftMeer == 3 ? 65536 : 0;
        if (heeftMeer) codepoint &= (1u << (6 - heeftMeer)) - 1;
        unsigned internVolgnummer = 0;
        while (internVolgnummer < heeftMeer && (invoer[rangindex] & 0xc0) == 0x80) { codepoint = (codepoint << 6) | (invoer[rangindex++] & 63); internVolgnummer++; }
        if (internVolgnummer != heeftMeer || codepoint < minimaleGegevens || codepoint > 0x10ffff || (codepoint >= 0xd800 && codepoint <= 0xdfff)) codepoint = 0xfffd;
        if (codepoint >= 65536) { codepoint -= 65536; HR_gegevens[++invoer_AANTAL_8f7753a1] = 0xd800 | (codepoint >> 10); HR_gegevens[++invoer_AANTAL_8f7753a1] = 0xdc00 | (codepoint & 1023); }
        else HR_gegevens[++invoer_AANTAL_8f7753a1] = codepoint;
    }
    HR_gegevens[0] = invoer_AANTAL_8f7753a1; return (machine_Word)HR_gegevens;
}
machine_Word hulpmiddel_soort(void) { return gebied_WAARDE; }
void kernelpaniek(const char *kennisgeving_sms) {
    const char *gegevens_functie = kennisgeving_sms; while (*gegevens_functie) gegevens_functie++;
    bytewaarden("Java tool runtime error: ", 25); bytewaarden(kennisgeving_sms, gegevens_functie - kennisgeving_sms); teken(10);
    roepAan(6, 1, 0, 0); for (;;) {}
}
int START_gebruiker_app(int methode_MODUS) {
    gebied_WAARDE = methode_MODUS;
    unsigned char eersteVermelding[256]; intptr_t item_AANTAL = roepAan(15, 0, (machine_Word)eersteVermelding, sizeof(eersteVermelding));
    if (methode_MODUS == 2 || (methode_MODUS == 1 && item_AANTAL == 4 && eersteVermelding[0] == '-' && eersteVermelding[1] == 'j' && eersteVermelding[2] == 'a' && eersteVermelding[3] == 'r')) {
        verschuifJARArgument = methode_MODUS == 2 ? 0 : 1;
        char Bestand_invoer_naam[256]; intptr_t tijdsduur_gegevens = roepAan(15, verschuifJARArgument, (machine_Word)Bestand_invoer_naam, sizeof(Bestand_invoer_naam));
        if (tijdsduur_gegevens <= 0 || openJAR(Bestand_invoer_naam) < 0) {
            static const char fout[] = "JAR error: invalid/unsupported archive or Main-Class\n";
            bytewaarden(fout, sizeof(fout) - 1); return 1;
        }
        jarInGebruik = 1;
    }
    int resultaat = JavaIngang();
    if (ontbrekendSurrogaatdeel) teken(0xfffd);
    return resultaat;
}

// UDP는 Eigen 커널의 SVC를 통과하며 actueel_item 127.0.0.1만 제공한다.
struct JavaAdres { uint16_t Gezin, poortnummer; uint32_t ADRES; unsigned char nulwaarde[8]; };
static struct JavaAdres UDP_ADRES(unsigned poortnummer) {
    struct JavaAdres eersteWaarde = {2, (uint16_t)((poortnummer << 8) | (poortnummer >> 8)), 0x0100007f, {0}}; return eersteWaarde;
}
machine_Word hulpmiddel_UDP_open(machine_Word poortnummer) {
    intptr_t bestandsingang = roepAan(32, 2, 2, 17); if (bestandsingang < 0) return (uint32_t)bestandsingang;
    struct JavaAdres eersteWaarde = UDP_ADRES(poortnummer);
    eersteWaarde.ADRES = 0;
    intptr_t Status_WAARDE = roepAan(33, bestandsingang, (machine_Word)&eersteWaarde, sizeof(eersteWaarde));
    if (Status_WAARDE < 0) { hulpmiddel_Sluiten(bestandsingang); return (uint32_t)Status_WAARDE; }
    return bestandsingang;
}
machine_Word hulpmiddel_UDP_e_mailen(machine_Word bestandsingang, machine_Word poortnummer, machine_Word MATRIX_WAARDE, machine_Word tijdsduur_WAARDE) {
    const machine_Word *oorspronkelijkAdres = (const machine_Word *)MATRIX_WAARDE; unsigned char gegevens[512];
    if (tijdsduur_WAARDE > 512 || tijdsduur_WAARDE > oorspronkelijkAdres[0]) return (uint32_t)-90;
    for (machine_Word rangindex = 0; rangindex < tijdsduur_WAARDE; rangindex++) gegevens[rangindex] = oorspronkelijkAdres[rangindex + 1];
    struct JavaAdres eersteWaarde = UDP_ADRES(poortnummer);
    return (uint32_t)doeGebruikersaanroep(34, bestandsingang, (machine_Word)gegevens, tijdsduur_WAARDE, 0, (machine_Word)&eersteWaarde, sizeof(eersteWaarde));
}
static uint32_t keerBytevolgordeOm(uint32_t item_AANTAL) { return (item_AANTAL>>24)|((item_AANTAL>>8)&0xff00)|((item_AANTAL<<8)&0xff0000)|(item_AANTAL<<24); }
machine_Word hulpmiddel_UDP_e_mailen_ADRES(machine_Word bestandsingang, machine_Word ADRES, machine_Word poortnummer, machine_Word MATRIX_WAARDE, machine_Word tijdsduur_WAARDE) {
    const machine_Word *oorspronkelijkAdres = (const machine_Word *)MATRIX_WAARDE; unsigned char gegevens[512];
    if (tijdsduur_WAARDE > 512 || tijdsduur_WAARDE > oorspronkelijkAdres[0]) return (uint32_t)-90;
    for (machine_Word rangindex = 0; rangindex < tijdsduur_WAARDE; rangindex++) gegevens[rangindex] = oorspronkelijkAdres[rangindex + 1];
    struct JavaAdres eersteWaarde = UDP_ADRES(poortnummer); eersteWaarde.ADRES = keerBytevolgordeOm(ADRES);
    return (uint32_t)doeGebruikersaanroep(34, bestandsingang, (machine_Word)gegevens, tijdsduur_WAARDE, 0, (machine_Word)&eersteWaarde, sizeof(eersteWaarde));
}
machine_Word hulpmiddel_VERBINDEN(machine_Word bestandsingang, machine_Word ADRES, machine_Word poortnummer) {
    struct JavaAdres eersteWaarde = UDP_ADRES(poortnummer); eersteWaarde.ADRES = keerBytevolgordeOm(ADRES);
    uint32_t starten = roepAan(7, 0, 0, 0);
    for (;;) {
        intptr_t resultaat = roepAan(37, bestandsingang, (machine_Word)&eersteWaarde, sizeof(eersteWaarde));
        if (resultaat != -115) return (uint32_t)resultaat;
        if ((uint32_t)(roepAan(7, 0, 0, 0) - starten) >= 1000) return (uint32_t)-110;
    }
}
machine_Word ontvangUDPVoorHulpmiddel(machine_Word bestandsingang, machine_Word MATRIX_WAARDE, machine_Word buffer_capaciteit) {
    machine_Word *doel_ADRES_08bbd577 = (machine_Word *)MATRIX_WAARDE; unsigned char gegevens[512];
    if (buffer_capaciteit > 512 || doel_ADRES_08bbd577[0] < 514) return (uint32_t)-90;
    struct JavaAdres eersteWaarde; unsigned tijdsduur_gegevens = sizeof(eersteWaarde);
    intptr_t item_AANTAL = doeGebruikersaanroep(35, bestandsingang, (machine_Word)gegevens, buffer_capaciteit, 0, (machine_Word)&eersteWaarde, (machine_Word)&tijdsduur_gegevens);
    if (item_AANTAL >= 0) { for (intptr_t rangindex = 0; rangindex < item_AANTAL; rangindex++) doel_ADRES_08bbd577[rangindex + 1] = gegevens[rangindex]; doel_ADRES_08bbd577[513] = (eersteWaarde.poortnummer << 8 | eersteWaarde.poortnummer >> 8) & 65535; doel_ADRES_08bbd577[514] = keerBytevolgordeOm(eersteWaarde.ADRES); }
    return (uint32_t)item_AANTAL;
}
machine_Word hulpmiddel_UDP_poort(machine_Word bestandsingang) {
    struct JavaAdres eersteWaarde; unsigned tijdsduur_gegevens = sizeof(eersteWaarde);
    intptr_t teruggegevenWaarde = roepAan(36, bestandsingang, (machine_Word)&eersteWaarde, (machine_Word)&tijdsduur_gegevens);
    return (uint32_t)(teruggegevenWaarde < 0 ? teruggegevenWaarde : (eersteWaarde.poortnummer << 8 | eersteWaarde.poortnummer >> 8) & 65535);
}
machine_Word leesMillisecondenVoorHulpmiddel(void) { return (uint32_t)roepAan(7, 0, 0, 0); }
machine_Word schermbreedteVoorHulpmiddel(void) { return (uint32_t)leesSchermbreedte(); }
machine_Word hulpmiddel_scherm_hoogte(void) { return (uint32_t)leesSchermhoogte(); }
machine_Word hulpmiddel_graphics_wachten(void) { return (uint32_t)wachtOpSchermtoets(); }
machine_Word hulpmiddel_rechthoek(machine_Word x_coördinaat, machine_Word Y_coördinaat, machine_Word aangevraagdeBreedte, machine_Word aangevraagd_hoogte_WAARDE, machine_Word pixelkleur) {
    return (uint32_t)doeGebruikersaanroep(13, x_coördinaat, Y_coördinaat, pixelkleur, aangevraagdeBreedte, aangevraagd_hoogte_WAARDE, 0);
}

machine_Word hulpmiddel_Stream(machine_Word Actie,machine_Word bestandsingang,machine_Word WAARDE){
    if(Actie==0)return (uint32_t)roepAan(32,2,1,6);
    struct JavaAdres eersteWaarde=UDP_ADRES(WAARDE);
    if(Actie==1){eersteWaarde.ADRES=0;intptr_t teruggegevenWaarde=roepAan(33,bestandsingang,(machine_Word)&eersteWaarde,sizeof(eersteWaarde));return (uint32_t)(teruggegevenWaarde<0?teruggegevenWaarde:roepAan(38,bestandsingang,4,0));}
    if(Actie==2)return (uint32_t)roepAan(37,bestandsingang,(machine_Word)&eersteWaarde,sizeof(eersteWaarde));
    if(Actie==3)return (uint32_t)roepAan(39,bestandsingang,0,0);
    if(Actie==4)return hulpmiddel_UDP_poort(bestandsingang);
    if(Actie==5)return (uint32_t)roepAan(40,bestandsingang,0,0);
    return (uint32_t)-22;
}
machine_Word hulpmiddel_GUI(machine_Word Actie,machine_Word id_WAARDE,machine_Word eersteWaarde,machine_Word SECONDE_WAARDE,machine_Word codepoint,machine_Word doel_gegevens){return (uint32_t)doeGebruikersaanroep(20,Actie,id_WAARDE,eersteWaarde,SECONDE_WAARDE,codepoint,doel_gegevens);}
machine_Word hulpmiddel_GUI_sms(machine_Word id_WAARDE,machine_Word MATRIX_WAARDE,machine_Word item_AANTAL){
    const machine_Word *oorspronkelijkAdres=(const machine_Word *)MATRIX_WAARDE;uint32_t gegevens[127];unsigned invoer_AANTAL_8f7753a1=0;
    if(item_AANTAL>oorspronkelijkAdres[0])return (uint32_t)-22;
    for(machine_Word rangindex=0;rangindex<item_AANTAL;rangindex++){unsigned tekencodering=oorspronkelijkAdres[rangindex+1];if(tekencodering>=0xd800&&tekencodering<=0xdbff&&rangindex+1<item_AANTAL){unsigned lageWaarde=oorspronkelijkAdres[++rangindex+1];if(lageWaarde<0xdc00||lageWaarde>0xdfff)return (uint32_t)-22;tekencodering=0x10000+((tekencodering-0xd800)<<10)+lageWaarde-0xdc00;}if(invoer_AANTAL_8f7753a1==127)return (uint32_t)-22;gegevens[invoer_AANTAL_8f7753a1++]=tekencodering;}
    return (uint32_t)doeGebruikersaanroep(21,id_WAARDE,(machine_Word)gegevens,invoer_AANTAL_8f7753a1,0,0,0);
}

extern __typeof__(hulpmiddel_GUI) tool_gui __attribute__((alias("hulpmiddel_GUI")));
extern __typeof__(hulpmiddel_GUI_sms) tool_gui_text __attribute__((alias("hulpmiddel_GUI_sms")));
extern __typeof__(hulpmiddel_Sluiten) tool_close __attribute__((alias("hulpmiddel_Sluiten")));
extern __typeof__(hulpmiddel_Stream) tool_stream __attribute__((alias("hulpmiddel_Stream")));
extern __typeof__(hulpmiddel_UDP_e_mailen) tool_udp_send __attribute__((alias("hulpmiddel_UDP_e_mailen")));
extern __typeof__(hulpmiddel_UDP_e_mailen_ADRES) tool_udp_send_address __attribute__((alias("hulpmiddel_UDP_e_mailen_ADRES")));
extern __typeof__(hulpmiddel_UDP_open) tool_udp_open __attribute__((alias("hulpmiddel_UDP_open")));
extern __typeof__(hulpmiddel_UDP_poort) tool_udp_port __attribute__((alias("hulpmiddel_UDP_poort")));
extern __typeof__(hulpmiddel_VERBINDEN) tool_connect __attribute__((alias("hulpmiddel_VERBINDEN")));
extern __typeof__(hulpmiddel_afdrukken) tool_print __attribute__((alias("hulpmiddel_afdrukken")));
extern __typeof__(hulpmiddel_argument) tool_argument __attribute__((alias("hulpmiddel_argument")));
extern __typeof__(hulpmiddel_graphics_wachten) tool_graphics_wait __attribute__((alias("hulpmiddel_graphics_wachten")));
extern __typeof__(hulpmiddel_open) tool_open __attribute__((alias("hulpmiddel_open")));
extern __typeof__(hulpmiddel_rechthoek) tool_rectangle __attribute__((alias("hulpmiddel_rechthoek")));
extern __typeof__(hulpmiddel_schrijven) tool_write __attribute__((alias("hulpmiddel_schrijven")));
extern __typeof__(hulpmiddel_schrijven_byte) tool_write_byte __attribute__((alias("hulpmiddel_schrijven_byte")));
extern __typeof__(hulpmiddel_soort) tool_kind __attribute__((alias("hulpmiddel_soort")));
extern __typeof__(hulpmiddel_teken) tool_character __attribute__((alias("hulpmiddel_teken")));
extern __typeof__(leesMillisecondenVoorHulpmiddel) tool_millis __attribute__((alias("leesMillisecondenVoorHulpmiddel")));
extern __typeof__(leesByteVoorHulpmiddel) tool_read_byte __attribute__((alias("leesByteVoorHulpmiddel")));
extern __typeof__(aantalHulpmiddelargumenten) tool_argc __attribute__((alias("aantalHulpmiddelargumenten")));
extern __typeof__(leesVoorHulpmiddel) tool_read __attribute__((alias("leesVoorHulpmiddel")));
extern __typeof__(ontvangUDPVoorHulpmiddel) tool_udp_recv __attribute__((alias("ontvangUDPVoorHulpmiddel")));
extern __typeof__(kernelpaniek) kernel_panic __attribute__((alias("kernelpaniek")));
