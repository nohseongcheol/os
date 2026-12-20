#include "../naamgeving/koppelnamenVanMachinecode.h"
/* Read-only ZIP/JAR class path in EL0; no host extraction or code execution. */
#include "roepAan.h"
#include "bundel.h"
#include "uzlib.h"
static unsigned char Archief[16384], uitgepakt[16385];
static unsigned Grootte, middenpositie, vermeldingenlijst;
static char invoer_les[256];
static unsigned leesTweeBytes(unsigned actueel_functie) { return Archief[actueel_functie] | Archief[actueel_functie+1] << 8; }
static uint32_t leesVierBytes(unsigned actueel_functie) { return leesTweeBytes(actueel_functie) | (uint32_t)leesTweeBytes(actueel_functie+2) << 16; }
static int clip(unsigned actueel_functie, unsigned item_AANTAL, unsigned capaciteitslimiet) { return actueel_functie <= capaciteitslimiet && item_AANTAL <= capaciteitslimiet-actueel_functie; }
static size_t tijdsduur_WAARDE(const char *tekenreeks_gegevens) { size_t item_AANTAL=0; while(tekenreeks_gegevens[item_AANTAL]) item_AANTAL++; return item_AANTAL; }
static int gelijkeTekst(const unsigned char *eersteWaarde, const unsigned char *SECONDE_WAARDE, unsigned item_AANTAL) { for(unsigned rangindex=0;rangindex<item_AANTAL;rangindex++)if(eersteWaarde[rangindex]!=SECONDE_WAARDE[rangindex])return 0;return 1; }
static int Bestand_beëindigen(void *ongebruikt) { (void)ongebruikt; return -1; }
static int kenmerk_gegevens(const char *invoerregel,unsigned gebruikteCapaciteit,int *ingangspuntBestaat) {
    if(gebruikteCapaciteit>=12 && gelijkeTekst((const unsigned char*)invoerregel,(const unsigned char*)"Class-Path: ",12))return -95;
    if(gebruikteCapaciteit>=12 && gelijkeTekst((const unsigned char*)invoerregel,(const unsigned char*)"Main-Class: ",12)) {
        unsigned WAARDE=gebruikteCapaciteit-12;if(*ingangspuntBestaat||!WAARDE||WAARDE>=sizeof(invoer_les))return -8;
        for(unsigned rangindex=0;rangindex<WAARDE;rangindex++){unsigned char codepoint=invoerregel[12+rangindex];if(codepoint<=32||codepoint=='/'||codepoint=='\\')return -8;invoer_les[rangindex]=codepoint;}
        invoer_les[WAARDE]=0;*ingangspuntBestaat=1;
    }
    return 0;
}
static int lid(unsigned actueel_functie, unsigned char *HR_gegevens, unsigned maximaleCapaciteit) {
    unsigned methode_invoer=leesTweeBytes(actueel_functie+10), configuratie_BITS=leesTweeBytes(actueel_functie+8), gecomprimeerd=leesVierBytes(actueel_functie+20), versie_formaat_wijzigen=leesVierBytes(actueel_functie+24), lokaal=leesVierBytes(actueel_functie+42);
    unsigned Naam=leesTweeBytes(actueel_functie+28);
    if(versie_formaat_wijzigen>maximaleCapaciteit || versie_formaat_wijzigen>16384 || (methode_invoer!=0 && methode_invoer!=8) || (configuratie_BITS&~0x80e))return -8;
    if(!clip(lokaal,30,middenpositie) || leesVierBytes(lokaal)!=0x04034b50 || leesTweeBytes(lokaal+8)!=methode_invoer || leesTweeBytes(lokaal+6)!=configuratie_BITS || leesTweeBytes(lokaal+26)!=Naam)return -8;
    unsigned START_VERSCHUIVING=lokaal+30, aanvullendGebied=leesTweeBytes(lokaal+28);
    if(!clip(START_VERSCHUIVING,Naam,middenpositie) || !gelijkeTekst(Archief+START_VERSCHUIVING,Archief+actueel_functie+46,Naam))return -8;
    START_VERSCHUIVING+=Naam;if(!clip(START_VERSCHUIVING,aanvullendGebied,middenpositie))return -8;START_VERSCHUIVING+=aanvullendGebied;
    if(!clip(START_VERSCHUIVING,gecomprimeerd,middenpositie))return -8;
    if(!(configuratie_BITS&8) && (leesVierBytes(lokaal+14)!=leesVierBytes(actueel_functie+16) || leesVierBytes(lokaal+18)!=gecomprimeerd || leesVierBytes(lokaal+22)!=versie_formaat_wijzigen))return -8;
    if(methode_invoer==0) { if(gecomprimeerd!=versie_formaat_wijzigen)return -8; for(unsigned rangindex=0;rangindex<versie_formaat_wijzigen;rangindex++)HR_gegevens[rangindex]=Archief[START_VERSCHUIVING+rangindex]; }
    else {
        uzlib_uncomp_t doel_gegevens={0};uzlib_uncompress_init(&doel_gegevens,0,0);
        doel_gegevens.source=Archief+START_VERSCHUIVING;doel_gegevens.source_limit=doel_gegevens.source+gecomprimeerd;doel_gegevens.source_read_cb=Bestand_beëindigen;
        /* One extra output byte lets inflate consume/check the end marker. */
        doel_gegevens.dest_start=doel_gegevens.dest=uitgepakt;doel_gegevens.dest_limit=uitgepakt+versie_formaat_wijzigen+1;
        int teruggegevenWaarde=uzlib_uncompress(&doel_gegevens);
        if(teruggegevenWaarde!=UZLIB_DONE || doel_gegevens.eof || doel_gegevens.dest!=uitgepakt+versie_formaat_wijzigen || doel_gegevens.source!=doel_gegevens.source_limit)return -8;
        for(unsigned rangindex=0;rangindex<versie_formaat_wijzigen;rangindex++)HR_gegevens[rangindex]=uitgepakt[rangindex];
    }
    if((uzlib_crc32(HR_gegevens,versie_formaat_wijzigen,0xffffffffu)^0xffffffffu)!=leesVierBytes(actueel_functie+16))return -8;
    return versie_formaat_wijzigen;
}
int leesJAR(const char *Naam, unsigned char *HR_gegevens, unsigned buffer_capaciteit) {
    if(!vermeldingenlijst)return -2;unsigned item_AANTAL=tijdsduur_WAARDE(Naam),actueel_functie=middenpositie;
    for(unsigned rangindex=0;rangindex<vermeldingenlijst;rangindex++) {
        unsigned lengteVanNaam=leesTweeBytes(actueel_functie+28);
        if(lengteVanNaam==item_AANTAL && gelijkeTekst(Archief+actueel_functie+46,(const unsigned char*)Naam,item_AANTAL))return lid(actueel_functie,HR_gegevens,buffer_capaciteit);
        actueel_functie+=46+lengteVanNaam+leesTweeBytes(actueel_functie+30)+leesTweeBytes(actueel_functie+32);
    }
    return -2;
}
const char *hoofdklasseVanJAR(void) { return invoer_les; }
int openJAR(const char *Bestand_invoer_naam) {
    vermeldingenlijst=0;invoer_les[0]=0;
    intptr_t bestandsingang=doeGebruikersaanroep(3,(uintptr_t)Bestand_invoer_naam,0,0,0,0,0);if(bestandsingang<0)return bestandsingang;
    intptr_t item_AANTAL=doeGebruikersaanroep(9,bestandsingang,0,0,0,0,0);
    if(item_AANTAL<22 || item_AANTAL>(intptr_t)sizeof(Archief)) { doeGebruikersaanroep(4,bestandsingang,0,0,0,0,0);return -8; }
    intptr_t OPBRENGST_AANTAL=doeGebruikersaanroep(2,bestandsingang,(uintptr_t)Archief,item_AANTAL,0,0,0);doeGebruikersaanroep(4,bestandsingang,0,0,0,0,0);
    if(OPBRENGST_AANTAL!=item_AANTAL)return -5;Grootte=item_AANTAL;
    unsigned beëindigen_VERSCHUIVING=Grootte-22;
    for(;;) { if(leesVierBytes(beëindigen_VERSCHUIVING)==0x06054b50 && beëindigen_VERSCHUIVING+22+leesTweeBytes(beëindigen_VERSCHUIVING+20)==Grootte)break; if(!beëindigen_VERSCHUIVING)return -8;beëindigen_VERSCHUIVING--; }
    unsigned invoer_AANTAL_8f7753a1=leesTweeBytes(beëindigen_VERSCHUIVING+10);middenpositie=leesVierBytes(beëindigen_VERSCHUIVING+16);
    if(leesTweeBytes(beëindigen_VERSCHUIVING+4)||leesTweeBytes(beëindigen_VERSCHUIVING+6)||leesTweeBytes(beëindigen_VERSCHUIVING+8)!=invoer_AANTAL_8f7753a1||!invoer_AANTAL_8f7753a1||invoer_AANTAL_8f7753a1>256||!clip(middenpositie,leesVierBytes(beëindigen_VERSCHUIVING+12),beëindigen_VERSCHUIVING)||middenpositie+leesVierBytes(beëindigen_VERSCHUIVING+12)!=beëindigen_VERSCHUIVING)return -8;
    unsigned actueel_functie=middenpositie;
    for(unsigned rangindex=0;rangindex<invoer_AANTAL_8f7753a1;rangindex++) {
        if(!clip(actueel_functie,46,beëindigen_VERSCHUIVING)||leesVierBytes(actueel_functie)!=0x02014b50||leesTweeBytes(actueel_functie+34))return -8;
        unsigned lengteVanNaam=leesTweeBytes(actueel_functie+28),Volgende_item=46+lengteVanNaam+leesTweeBytes(actueel_functie+30)+leesTweeBytes(actueel_functie+32);
        if(!lengteVanNaam||lengteVanNaam>511||!clip(actueel_functie,Volgende_item,beëindigen_VERSCHUIVING)||leesVierBytes(actueel_functie+24)>16384)return -8;
        for(unsigned internVolgnummer=0;internVolgnummer<lengteVanNaam;internVolgnummer++)if(!Archief[actueel_functie+46+internVolgnummer])return -8;
        unsigned Overige_invoer=middenpositie;
        for(unsigned internVolgnummer=0;internVolgnummer<rangindex;internVolgnummer++){unsigned tijdsduur_gegevens=leesTweeBytes(Overige_invoer+28);if(tijdsduur_gegevens==lengteVanNaam&&gelijkeTekst(Archief+Overige_invoer+46,Archief+actueel_functie+46,tijdsduur_gegevens))return -8;Overige_invoer+=46+tijdsduur_gegevens+leesTweeBytes(Overige_invoer+30)+leesTweeBytes(Overige_invoer+32);}
        actueel_functie+=Volgende_item;
    }
    if(actueel_functie!=beëindigen_VERSCHUIVING)return -8;vermeldingenlijst=invoer_AANTAL_8f7753a1;
    unsigned char bundel_manifest[4096];int Groep_formaat_wijzigen=leesJAR("META-INF/MANIFEST.MF",bundel_manifest,sizeof(bundel_manifest)-1);if(Groep_formaat_wijzigen<0){vermeldingenlijst=0;return -8;}
    bundel_manifest[Groep_formaat_wijzigen]=0;
    char logisch[512];unsigned gebruikteCapaciteit=0,INDEX_WAARDE=0;int ingangspuntBestaat=0;
    while(INDEX_WAARDE<(unsigned)Groep_formaat_wijzigen) {
        unsigned starten=INDEX_WAARDE;while(INDEX_WAARDE<(unsigned)Groep_formaat_wijzigen && bundel_manifest[INDEX_WAARDE]!='\n')INDEX_WAARDE++;
        unsigned tijdsduur_gegevens=INDEX_WAARDE-starten;if(INDEX_WAARDE<(unsigned)Groep_formaat_wijzigen)INDEX_WAARDE++;if(tijdsduur_gegevens && bundel_manifest[starten+tijdsduur_gegevens-1]=='\r')tijdsduur_gegevens--;
        if(gebruikteCapaciteit && tijdsduur_gegevens && bundel_manifest[starten]==' ') {starten++;tijdsduur_gegevens--;}
        else {
            int resultaat=kenmerk_gegevens(logisch,gebruikteCapaciteit,&ingangspuntBestaat);if(resultaat)return resultaat;
            gebruikteCapaciteit=0;if(!tijdsduur_gegevens)break;
        }
        if(tijdsduur_gegevens>sizeof(logisch)-gebruikteCapaciteit)return -8;
        for(unsigned rangindex=0;rangindex<tijdsduur_gegevens;rangindex++)logisch[gebruikteCapaciteit++]=bundel_manifest[starten+rangindex];
    }
    /* The last attribute may be followed by only one newline. */
    int resultaat=kenmerk_gegevens(logisch,gebruikteCapaciteit,&ingangspuntBestaat);if(resultaat)return resultaat;
    return ingangspuntBestaat?0:-8;
}

extern __typeof__(openJAR) jar_open __attribute__((alias("openJAR")));
extern __typeof__(leesJAR) jar_read __attribute__((alias("leesJAR")));
extern __typeof__(hoofdklasseVanJAR) jar_main __attribute__((alias("hoofdklasseVanJAR")));
