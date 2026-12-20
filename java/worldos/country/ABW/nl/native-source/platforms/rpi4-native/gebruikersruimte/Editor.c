/* vi-style UTF-8 editor, a protected EL0 program using only JKOROS syscalls. */
#include "roepAan.h"
#include "BestandsABI.h"
#define Editor_capaciteit 16384
static unsigned char tekst[Editor_capaciteit],ongedaan_maken_gegevens[Editor_capaciteit],gekopieerdeGegevens[Editor_capaciteit],HR_gegevens[1024];
static int tijdsduur_WAARDE,INDEX_WAARDE,bovensteVermelding,links,werdGewijzigd,Invoegen,ongedaan_maken_tijdsduur,bovenzijde,ongedaan_maken_Wijzigingen,kanOngedaanMaken,kopiëren_tijdsduur,gebruikteCapaciteit,KOLOMMEN=68,RIJ_AANTAL=19;
static char Bestand_invoer_naam[64],opdracht[128],Zoeken_invoer[128];
static const char *kennisgeving_sms="NORMAL  i:insert  :w:save  :q:quit";
static unsigned In_behandeling_toets;
static int help_gebied,Status_kopie,Status_wachtrij;
static void leegmaken(void){if(gebruikteCapaciteit){doeGebruikersaanroep(1,1,(uintptr_t)HR_gegevens,gebruikteCapaciteit,0,0,0);gebruikteCapaciteit=0;}}
static void byte_gegevens(unsigned codepoint){if(Status_kopie){if((codepoint&192)!=128){Status_wachtrij+=codepoint>=196?2:1;}if(Status_wachtrij>=KOLOMMEN)return;}if(gebruikteCapaciteit==(int)sizeof(HR_gegevens))leegmaken();HR_gegevens[gebruikteCapaciteit++]=codepoint;}
static void geefTekstUit(const char *tekenreeks_gegevens){while(*tekenreeks_gegevens)byte_gegevens((unsigned char)*tekenreeks_gegevens++);}
static void numeriekeWaarde(unsigned item_AANTAL){char SECONDE_WAARDE[12];int rangindex=0;do{SECONDE_WAARDE[rangindex++]='0'+item_AANTAL%10;item_AANTAL/=10;}while(item_AANTAL);while(rangindex)byte_gegevens(SECONDE_WAARDE[--rangindex]);}
static void verplaatsen_WAARDE_83b651b8(int RIJ_functie,int KOLOM_functie){geefTekstUit("\033[");numeriekeWaarde(RIJ_functie);byte_gegevens(';');numeriekeWaarde(KOLOM_functie);byte_gegevens('H');}
static int Vorige(int gegevens_functie){if(gegevens_functie){gegevens_functie--;while(gegevens_functie>0&&(tekst[gegevens_functie]&192)==128)gegevens_functie--;}return gegevens_functie;}
static int Volgende_item(int gegevens_functie){if(gegevens_functie<tijdsduur_WAARDE){gegevens_functie++;while(gegevens_functie<tijdsduur_WAARDE&&(tekst[gegevens_functie]&192)==128)gegevens_functie++;}return gegevens_functie;}
static int starten(int gegevens_functie){while(gegevens_functie>0&&tekst[gegevens_functie-1]!='\n')gegevens_functie--;return gegevens_functie;}
static int beëindigen_VERSCHUIVING(int gegevens_functie){while(gegevens_functie<tijdsduur_WAARDE&&tekst[gegevens_functie]!='\n')gegevens_functie++;return gegevens_functie;}
static int breedte(unsigned codepoint){return codepoint>=196?2:1;}
static int KOLOM(int gegevens_functie){int codepoint=0;for(int rangindex=starten(gegevens_functie);rangindex<gegevens_functie;rangindex=Volgende_item(rangindex))codepoint+=tekst[rangindex]=='\t'?4-codepoint%4:breedte(tekst[rangindex]);return codepoint;}
static void controlepunt(void){for(int rangindex=0;rangindex<tijdsduur_WAARDE;rangindex++)ongedaan_maken_gegevens[rangindex]=tekst[rangindex];ongedaan_maken_tijdsduur=tijdsduur_WAARDE;bovenzijde=INDEX_WAARDE;ongedaan_maken_Wijzigingen=werdGewijzigd;kanOngedaanMaken=1;}
static void wisBytes(int vertrekpositie,int aankomstpositie){controlepunt();for(int rangindex=aankomstpositie;rangindex<tijdsduur_WAARDE;rangindex++)tekst[vertrekpositie+rangindex-aankomstpositie]=tekst[rangindex];tijdsduur_WAARDE-=aankomstpositie-vertrekpositie;INDEX_WAARDE=vertrekpositie;werdGewijzigd=1;}
static int toevoegen_WAARDE(const unsigned char *tekenreeks_gegevens,int item_AANTAL){if(item_AANTAL>Editor_capaciteit-tijdsduur_WAARDE){kennisgeving_sms="File full (16384 bytes)";return 0;}controlepunt();for(int rangindex=tijdsduur_WAARDE-1;rangindex>=INDEX_WAARDE;rangindex--)tekst[rangindex+item_AANTAL]=tekst[rangindex];for(int rangindex=0;rangindex<item_AANTAL;rangindex++)tekst[INDEX_WAARDE+rangindex]=tekenreeks_gegevens[rangindex];tijdsduur_WAARDE+=item_AANTAL;INDEX_WAARDE+=item_AANTAL;werdGewijzigd=1;return 1;}
static void Verticaal(int verschil){int KOLOM_functie=KOLOM(INDEX_WAARDE),gegevens_functie=starten(INDEX_WAARDE);if(verschil<0){if(!gegevens_functie)return;gegevens_functie=starten(gegevens_functie-1);}else{gegevens_functie=beëindigen_VERSCHUIVING(gegevens_functie);if(gegevens_functie==tijdsduur_WAARDE)return;gegevens_functie++;}int codepoint=0;while(gegevens_functie<tijdsduur_WAARDE&&tekst[gegevens_functie]!='\n'&&codepoint<KOLOM_functie){codepoint+=tekst[gegevens_functie]=='\t'?4-codepoint%4:breedte(tekst[gegevens_functie]);gegevens_functie=Volgende_item(gegevens_functie);}INDEX_WAARDE=gegevens_functie;}
static void Tekenen_scherm(void){
    if(INDEX_WAARDE>tijdsduur_WAARDE)INDEX_WAARDE=tijdsduur_WAARDE;if(bovensteVermelding>INDEX_WAARDE)bovensteVermelding=starten(INDEX_WAARDE);bovensteVermelding=starten(bovensteVermelding);
    int RIJ_functie=0;for(int rangindex=bovensteVermelding;rangindex<INDEX_WAARDE;rangindex++)if(tekst[rangindex]=='\n')RIJ_functie++;
    while(RIJ_functie>=RIJ_AANTAL-1){bovensteVermelding=beëindigen_VERSCHUIVING(bovensteVermelding);if(bovensteVermelding<tijdsduur_WAARDE)bovensteVermelding++;RIJ_functie--;}
    int KOLOM_functie=KOLOM(INDEX_WAARDE);if(KOLOM_functie<links)links=KOLOM_functie;if(KOLOM_functie-links>=KOLOMMEN-1)links=KOLOM_functie-KOLOMMEN+2;
    geefTekstUit("\033[?25l");int gegevens_functie=bovensteVermelding;
    for(int teruggegevenWaarde=0;teruggegevenWaarde<RIJ_AANTAL-1;teruggegevenWaarde++){
        verplaatsen_WAARDE_83b651b8(teruggegevenWaarde+1,1);geefTekstUit("\033[0m\033[2K");int codepoint=0,isGetekend=0;
        if(gegevens_functie>=tijdsduur_WAARDE&&teruggegevenWaarde>RIJ_functie){geefTekstUit("\033[90m~\033[0m");continue;}
        while(gegevens_functie<tijdsduur_WAARDE&&tekst[gegevens_functie]!='\n'){
            int Volgende_VERSCHUIVING=Volgende_item(gegevens_functie),aangevraagdeBreedte=tekst[gegevens_functie]=='\t'?4-codepoint%4:breedte(tekst[gegevens_functie]);
            if(codepoint>=links&&codepoint-links+aangevraagdeBreedte<KOLOMMEN){
                if(tekst[gegevens_functie]=='\t'){for(int internVolgnummer=0;internVolgnummer<aangevraagdeBreedte;internVolgnummer++)byte_gegevens(' ');}else if(tekst[gegevens_functie]<32||tekst[gegevens_functie]==127){byte_gegevens('?');}else for(int internVolgnummer=gegevens_functie;internVolgnummer<Volgende_VERSCHUIVING;internVolgnummer++)byte_gegevens(tekst[internVolgnummer]);isGetekend+=aangevraagdeBreedte;
            }codepoint+=aangevraagdeBreedte;gegevens_functie=Volgende_VERSCHUIVING;
        }
        (void)isGetekend;if(gegevens_functie<tijdsduur_WAARDE)gegevens_functie++;
    }
    verplaatsen_WAARDE_83b651b8(RIJ_AANTAL,1);geefTekstUit("\033[7m\033[2K");Status_kopie=1;Status_wachtrij=0;geefTekstUit(Invoegen?"INSERT ":"NORMAL ");
    int naambytes=0;while(Bestand_invoer_naam[naambytes]&&naambytes<30)byte_gegevens(Bestand_invoer_naam[naambytes++]);geefTekstUit(werdGewijzigd?" [+] ":" ");
    geefTekstUit("L");int invoerregel=1;for(int rangindex=0;rangindex<INDEX_WAARDE;rangindex++)if(tekst[rangindex]=='\n')invoerregel++;numeriekeWaarde(invoerregel);geefTekstUit(" ");
    // A second status is printed only when it fits; command/message is ASCII.
    if(kennisgeving_sms){int item_AANTAL=0;geefTekstUit(" | ");while(kennisgeving_sms[item_AANTAL]&&item_AANTAL<20)byte_gegevens(kennisgeving_sms[item_AANTAL++]);}
    Status_kopie=0;geefTekstUit("\033[0m");verplaatsen_WAARDE_83b651b8(RIJ_functie+1,KOLOM_functie-links+1);geefTekstUit("\033[?25h");leegmaken();
}
static int ingedrukteWaarde(void){
    if(In_behandeling_toets){int derdeIndex=In_behandeling_toets;In_behandeling_toets=0;return derdeIndex;}
    for(;;){
        int derdeIndex=doeGebruikersaanroep(16,1,0,0,0,0,0);
        unsigned Grootte=doeGebruikersaanroep(16,3,0,0,0,0,0);
        if(KOLOMMEN!=(int)(Grootte&65535)||RIJ_AANTAL!=(int)(Grootte>>16)){
            KOLOMMEN=Grootte&65535;RIJ_AANTAL=Grootte>>16;Tekenen_scherm();
            if(help_gebied){verplaatsen_WAARDE_83b651b8(RIJ_AANTAL,1);geefTekstUit("\033[0m\033[2K");byte_gegevens(help_gebied);geefTekstUit(opdracht);leegmaken();}
        }
        if(derdeIndex>=0)return derdeIndex;
    }
}
static int geëscapet(void){
    unsigned actueel_functie=doeGebruikersaanroep(7,0,0,0,0,0,0);int derdeIndex=-1;
    while((unsigned)doeGebruikersaanroep(7,0,0,0,0,0,0)-actueel_functie<100){derdeIndex=doeGebruikersaanroep(16,1,0,0,0,0,0);if(derdeIndex>=0)break;}
    if(derdeIndex<0)return 27;if(derdeIndex!='['&&derdeIndex!='O'){In_behandeling_toets=derdeIndex;return 27;}
    int item_AANTAL=0;for(int rangindex=0;rangindex<12;rangindex++){derdeIndex=ingedrukteWaarde();if(derdeIndex>='0'&&derdeIndex<='9'){item_AANTAL=item_AANTAL*10+derdeIndex-'0';continue;}if(derdeIndex=='A')return 1001;if(derdeIndex=='B')return 1002;if(derdeIndex=='C')return 1003;if(derdeIndex=='D')return 1004;if(derdeIndex=='H')return 1005;if(derdeIndex=='F')return 1006;if(derdeIndex=='~')return item_AANTAL==3?1007:item_AANTAL==5?1008:item_AANTAL==6?1009:item_AANTAL==1?1005:item_AANTAL==4?1006:27;return 27;}return 27;
}
static int Store_WAARDE(void){
    int bestandsingang=open_Bestand(Bestand_invoer_naam,lezen_schrijven|MaakAanBijOntbreken|afkappen_Inhoud,0600);if(bestandsingang<0){kennisgeving_sms="Cannot open for save";return 0;}
    intptr_t item_AANTAL=schrijven_Bestand_gegevens(bestandsingang,tekst,tijdsduur_WAARDE);Sluiten_Bestand(bestandsingang);if(item_AANTAL!=tijdsduur_WAARDE){kennisgeving_sms="Write failed";return 0;}werdGewijzigd=0;kennisgeving_sms="Saved (RAM)";return 1;
}
static int komtOvereen(const char *eersteWaarde,const char *SECONDE_WAARDE){while(*eersteWaarde&&*eersteWaarde==*SECONDE_WAARDE){eersteWaarde++;SECONDE_WAARDE++;}return *eersteWaarde==*SECONDE_WAARDE;}
static void Zoeken_Volgende(void){int item_AANTAL=0;while(Zoeken_invoer[item_AANTAL])item_AANTAL++;if(!item_AANTAL){kennisgeving_sms="No search pattern";return;}for(int rangindex=1;rangindex<=tijdsduur_WAARDE;rangindex++){int gegevens_functie=(INDEX_WAARDE+rangindex)%(tijdsduur_WAARDE?tijdsduur_WAARDE:1),internVolgnummer=0;while(internVolgnummer<item_AANTAL&&gegevens_functie+internVolgnummer<tijdsduur_WAARDE&&tekst[gegevens_functie+internVolgnummer]==(unsigned char)Zoeken_invoer[internVolgnummer])internVolgnummer++;if(internVolgnummer==item_AANTAL){INDEX_WAARDE=gegevens_functie;kennisgeving_sms="Match";return;}}kennisgeving_sms="Pattern not found";}
static int prompt(int gebied_WAARDE){
    int item_AANTAL=0;opdracht[0]=0;
    for(;;){verplaatsen_WAARDE_83b651b8(RIJ_AANTAL,1);geefTekstUit("\033[0m\033[2K");byte_gegevens(gebied_WAARDE);geefTekstUit(opdracht);leegmaken();help_gebied=gebied_WAARDE;int derdeIndex=ingedrukteWaarde();help_gebied=0;
        if(derdeIndex==27||derdeIndex==3)return 0;if(derdeIndex==13||derdeIndex==10)break;
        if(derdeIndex==127||derdeIndex==8){if(item_AANTAL){item_AANTAL--;while(item_AANTAL>0&&((unsigned char)opdracht[item_AANTAL]&192)==128)item_AANTAL--;opdracht[item_AANTAL]=0;}continue;}
        if(derdeIndex>=32&&derdeIndex<256&&item_AANTAL<120){opdracht[item_AANTAL++]=derdeIndex;opdracht[item_AANTAL]=0;}
    }
    if(gebied_WAARDE=='/'){for(int rangindex=0;rangindex<=item_AANTAL;rangindex++)Zoeken_invoer[rangindex]=opdracht[rangindex];Zoeken_Volgende();return 0;}
    if(komtOvereen(opdracht,"q!"))return 1;
    if(komtOvereen(opdracht,"q")){if(!werdGewijzigd)return 1;kennisgeving_sms="Unsaved: :w or :q!";return 0;}
    if(komtOvereen(opdracht,"wq")||komtOvereen(opdracht,"x"))return Store_WAARDE();
    if(komtOvereen(opdracht,"w")){Store_WAARDE();return 0;}
    if(opdracht[0]=='w'&&opdracht[1]==' '){int rangindex=2;while(opdracht[rangindex]==' ')rangindex++;int Grootte=item_AANTAL-rangindex;if(Grootte<1||Grootte>63){kennisgeving_sms="Invalid file name";return 0;}for(int internVolgnummer=0;internVolgnummer<Grootte;internVolgnummer++)Bestand_invoer_naam[internVolgnummer]=opdracht[rangindex+internVolgnummer];Bestand_invoer_naam[Grootte]=0;Store_WAARDE();return 0;}
    int invoerregel=0;for(int rangindex=0;rangindex<item_AANTAL;rangindex++){if(opdracht[rangindex]<'0'||opdracht[rangindex]>'9'){invoerregel=0;break;}invoerregel=invoerregel*10+opdracht[rangindex]-'0';if(invoerregel>16384){invoerregel=0;break;}}
    if(invoerregel){INDEX_WAARDE=0;while(--invoerregel&&INDEX_WAARDE<tijdsduur_WAARDE){INDEX_WAARDE=beëindigen_VERSCHUIVING(INDEX_WAARDE);if(INDEX_WAARDE<tijdsduur_WAARDE)INDEX_WAARDE++;}return 0;}
    kennisgeving_sms="Unknown vi command";return 0;
}
int START_gebruiker_app(int genegeerdeWaarde){
    (void)genegeerdeWaarde;if(gebruiker_argument_AANTAL()!=1||gebruiker_argument(0,Bestand_invoer_naam,sizeof(Bestand_invoer_naam))<0){geefTekstUit("Usage: vi FILE\n");leegmaken();return 2;}
    int bestandsingang=open_Bestand(Bestand_invoer_naam,alleen_lezen_WAARDE,0);
    if(bestandsingang>=0){int item_AANTAL=bestandsgrootte(bestandsingang);if(item_AANTAL<0||item_AANTAL>Editor_capaciteit){Sluiten_Bestand(bestandsingang);return 1;}tijdsduur_WAARDE=leesBestandsgegevens(bestandsingang,tekst,item_AANTAL);Sluiten_Bestand(bestandsingang);if(tijdsduur_WAARDE!=item_AANTAL)return 1;for(int rangindex=0;rangindex<tijdsduur_WAARDE;rangindex++)if(!tekst[rangindex]){geefTekstUit("vi: NUL byte in text file\n");leegmaken();return 1;}}
    else if(foutnummer!=2){geefTekstUit("vi: cannot read file\n");leegmaken();return 1;}
    int gedimdeKleur=doeGebruikersaanroep(16,0,0,0,0,0,0);if(gedimdeKleur<0){geefTekstUit("vi: use a standalone interactive command\n");leegmaken();return 1;}KOLOMMEN=gedimdeKleur&65535;RIJ_AANTAL=(unsigned)gedimdeKleur>>16;
    geefTekstUit("\033[2J\033[H");leegmaken();
    int interlinie_tegel=0,sluiten_app=0;
    while(!sluiten_app){Tekenen_scherm();int derdeIndex=ingedrukteWaarde();if(derdeIndex==27)derdeIndex=geëscapet();kennisgeving_sms=0;
        if(derdeIndex==1001){Verticaal(-1);continue;}if(derdeIndex==1002){Verticaal(1);continue;}if(derdeIndex==1003){INDEX_WAARDE=Volgende_item(INDEX_WAARDE);continue;}if(derdeIndex==1004){INDEX_WAARDE=Vorige(INDEX_WAARDE);continue;}
        if(derdeIndex==1005){INDEX_WAARDE=starten(INDEX_WAARDE);continue;}if(derdeIndex==1006){INDEX_WAARDE=beëindigen_VERSCHUIVING(INDEX_WAARDE);continue;}
        if(derdeIndex==1008||derdeIndex==1009){for(int rangindex=0;rangindex<RIJ_AANTAL-2;rangindex++)Verticaal(derdeIndex==1008?-1:1);continue;}
        if(Invoegen){
            if(derdeIndex==27||derdeIndex==3){Invoegen=0;continue;}
            if(derdeIndex==127||derdeIndex==8){if(INDEX_WAARDE)wisBytes(Vorige(INDEX_WAARDE),INDEX_WAARDE);continue;}
            if(derdeIndex==1007){if(INDEX_WAARDE<tijdsduur_WAARDE)wisBytes(INDEX_WAARDE,Volgende_item(INDEX_WAARDE));continue;}
            if(derdeIndex==13)derdeIndex=10;if(derdeIndex==10||derdeIndex==9||(derdeIndex>=32&&derdeIndex<256)){
                unsigned char SECONDE_WAARDE[4];SECONDE_WAARDE[0]=derdeIndex;int item_AANTAL=derdeIndex<128?1:derdeIndex>=0xc2&&derdeIndex<0xe0?2:derdeIndex<0xf0?3:derdeIndex<=0xf4?4:0;
                if(!item_AANTAL){kennisgeving_sms="Invalid UTF-8";continue;}int geldig=1;for(int rangindex=1;rangindex<item_AANTAL;rangindex++){int codepoint=ingedrukteWaarde();if(codepoint<128||codepoint>191){In_behandeling_toets=codepoint;geldig=0;break;}SECONDE_WAARDE[rangindex]=codepoint;}
                if(geldig)toevoegen_WAARDE(SECONDE_WAARDE,item_AANTAL);
            }continue;
        }
        if(interlinie_tegel){int gegevens_functie=interlinie_tegel;interlinie_tegel=0;if(gegevens_functie=='g'&&derdeIndex=='g'){INDEX_WAARDE=0;continue;}if(gegevens_functie=='Z'&&derdeIndex=='Z'){sluiten_app=Store_WAARDE();continue;}if((gegevens_functie=='d'&&derdeIndex=='d')||(gegevens_functie=='y'&&derdeIndex=='y')){int eersteWaarde=starten(INDEX_WAARDE),SECONDE_WAARDE=beëindigen_VERSCHUIVING(INDEX_WAARDE);if(SECONDE_WAARDE<tijdsduur_WAARDE)SECONDE_WAARDE++;kopiëren_tijdsduur=SECONDE_WAARDE-eersteWaarde;for(int rangindex=0;rangindex<kopiëren_tijdsduur;rangindex++)gekopieerdeGegevens[rangindex]=tekst[eersteWaarde+rangindex];if(gegevens_functie=='d')wisBytes(eersteWaarde,SECONDE_WAARDE);continue;}}
        if(derdeIndex=='i'){Invoegen=1;continue;}if(derdeIndex=='a'){if(INDEX_WAARDE<beëindigen_VERSCHUIVING(INDEX_WAARDE))INDEX_WAARDE=Volgende_item(INDEX_WAARDE);Invoegen=1;continue;}
        if(derdeIndex=='I'){INDEX_WAARDE=starten(INDEX_WAARDE);Invoegen=1;continue;}if(derdeIndex=='A'){INDEX_WAARDE=beëindigen_VERSCHUIVING(INDEX_WAARDE);Invoegen=1;continue;}
        if(derdeIndex=='o'||derdeIndex=='O'){unsigned char lijn_beëindigen='\n';INDEX_WAARDE=derdeIndex=='o'?beëindigen_VERSCHUIVING(INDEX_WAARDE):starten(INDEX_WAARDE);if(toevoegen_WAARDE(&lijn_beëindigen,1)){if(derdeIndex=='O')INDEX_WAARDE--;Invoegen=1;}continue;}
        if(derdeIndex=='h'){INDEX_WAARDE=Vorige(INDEX_WAARDE);continue;}if(derdeIndex=='l'){INDEX_WAARDE=Volgende_item(INDEX_WAARDE);continue;}if(derdeIndex=='j'){Verticaal(1);continue;}if(derdeIndex=='k'){Verticaal(-1);continue;}
        if(derdeIndex=='0'){INDEX_WAARDE=starten(INDEX_WAARDE);continue;}if(derdeIndex=='$'){INDEX_WAARDE=beëindigen_VERSCHUIVING(INDEX_WAARDE);continue;}if(derdeIndex=='G'){INDEX_WAARDE=starten(tijdsduur_WAARDE);continue;}
        if(derdeIndex=='g'||derdeIndex=='d'||derdeIndex=='y'||derdeIndex=='Z'){interlinie_tegel=derdeIndex;continue;}
        if(derdeIndex=='x'||derdeIndex==1007){if(INDEX_WAARDE<tijdsduur_WAARDE)wisBytes(INDEX_WAARDE,Volgende_item(INDEX_WAARDE));continue;}
        if(derdeIndex=='p'&&kopiëren_tijdsduur){INDEX_WAARDE=beëindigen_VERSCHUIVING(INDEX_WAARDE);if(INDEX_WAARDE<tijdsduur_WAARDE)INDEX_WAARDE++;toevoegen_WAARDE(gekopieerdeGegevens,kopiëren_tijdsduur);continue;}
        if(derdeIndex=='u'&&kanOngedaanMaken){for(int rangindex=0;rangindex<Editor_capaciteit;rangindex++){unsigned char SECONDE_WAARDE=tekst[rangindex];tekst[rangindex]=ongedaan_maken_gegevens[rangindex];ongedaan_maken_gegevens[rangindex]=SECONDE_WAARDE;}int item_AANTAL=tijdsduur_WAARDE;tijdsduur_WAARDE=ongedaan_maken_tijdsduur;ongedaan_maken_tijdsduur=item_AANTAL;item_AANTAL=INDEX_WAARDE;INDEX_WAARDE=bovenzijde;bovenzijde=item_AANTAL;item_AANTAL=werdGewijzigd;werdGewijzigd=ongedaan_maken_Wijzigingen;ongedaan_maken_Wijzigingen=item_AANTAL;continue;}
        if(derdeIndex==':'||derdeIndex=='/'){sluiten_app=prompt(derdeIndex);continue;}if(derdeIndex=='n'){Zoeken_Volgende();continue;}
    }
    geefTekstUit("\033[0m\033[?25h\033[2J\033[H");leegmaken();doeGebruikersaanroep(16,2,0,0,0,0,0);return 0;
}
