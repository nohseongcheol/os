#include "../naamgeving/koppelnamenVanMachinecode.h"
/* Small native runtime for jaot's explicitly checked static Java subset. */
#include "roepAan.h"
#include "BestandsABI.h"
typedef unsigned long machine_Word;
static machine_Word dynamisch_geheugen[8192];static unsigned gebruikteCapaciteit;
void meldJavaFout(void){const char tekst[]="AOT runtime error\n";schrijven_Bestand_gegevens(2,tekst,sizeof(tekst)-1);doeGebruikersaanroep(6,1,0,0,0,0,0);for(;;){}}
void zetJavaWaardeOpStapel(machine_Word *stapelgeheugen,int *nestingsdiepte,machine_Word WAARDE){if(*nestingsdiepte<0||*nestingsdiepte>=128)meldJavaFout();stapelgeheugen[(*nestingsdiepte)++]=WAARDE;}
machine_Word haalJavaWaardeVanStapel(machine_Word *stapelgeheugen,int *nestingsdiepte){if(*nestingsdiepte<=0||*nestingsdiepte>128)meldJavaFout();return stapelgeheugen[--*nestingsdiepte];}
machine_Word JavaArray(int item_AANTAL){if(item_AANTAL<0||(unsigned)item_AANTAL+1>8192-gebruikteCapaciteit)meldJavaFout();machine_Word*gegevens_functie=dynamisch_geheugen+gebruikteCapaciteit;gebruikteCapaciteit+=item_AANTAL+1;gegevens_functie[0]=item_AANTAL;return (machine_Word)gegevens_functie;}
machine_Word *JavaIndex(machine_Word object_verwijzen,int item_AANTAL){machine_Word*gegevens_functie=(machine_Word*)object_verwijzen;if(!gegevens_functie||item_AANTAL<0||(machine_Word)item_AANTAL>=gegevens_functie[0])meldJavaFout();return gegevens_functie+item_AANTAL+1;}
int bepaalJavaLengte(machine_Word object_verwijzen){if(!object_verwijzen)meldJavaFout();return *(machine_Word*)object_verwijzen;}
int deelJavaWaarden(int x_coördinaat,int Y_coördinaat,int restNaDeling){if(!Y_coördinaat)meldJavaFout();if(x_coördinaat==(-2147483647-1)&&Y_coördinaat==-1)return restNaDeling?0:x_coördinaat;return restNaDeling?x_coördinaat%Y_coördinaat:x_coördinaat/Y_coördinaat;}
static unsigned tijdsduur_WAARDE(const char*tekenreeks_gegevens){unsigned item_AANTAL=0;if(!tekenreeks_gegevens)meldJavaFout();while(tekenreeks_gegevens[item_AANTAL])item_AANTAL++;return item_AANTAL;}
void drukJavaTekstAf(machine_Word gegevens_functie,int numeriekeWaarde,int regeleinde){
    if(numeriekeWaarde){char SECONDE_WAARDE[16];unsigned item_AANTAL=0;int WAARDE=(int)gegevens_functie;unsigned waardeZonderTeken=WAARDE<0?0-(unsigned)WAARDE:WAARDE;do{SECONDE_WAARDE[item_AANTAL++]='0'+waardeZonderTeken%10;waardeZonderTeken/=10;}while(waardeZonderTeken);if(WAARDE<0)SECONDE_WAARDE[item_AANTAL++]='-';while(item_AANTAL)schrijven_Bestand_gegevens(1,SECONDE_WAARDE+--item_AANTAL,1);}
    else{const char*tekenreeks_gegevens=gegevens_functie?(const char*)gegevens_functie:"null";schrijven_Bestand_gegevens(1,tekenreeks_gegevens,tijdsduur_WAARDE(tekenreeks_gegevens));}if(regeleinde)schrijven_Bestand_gegevens(1,"\n",1);
}
machine_Word schrijfJavaBestand(machine_Word pad,machine_Word WAARDE){const char*tekenreeks_gegevens=(const char*)WAARDE;unsigned item_AANTAL=tijdsduur_WAARDE(tekenreeks_gegevens);int bestandsingang=open_Bestand((const char*)pad,waardeVoorAlleenSchrijven|MaakAanBijOntbreken|afkappen_Inhoud,0600);if(bestandsingang<0)meldJavaFout();int teruggegevenWaarde=schrijven_Bestand_gegevens(bestandsingang,tekenreeks_gegevens,item_AANTAL);Sluiten_Bestand(bestandsingang);if(teruggegevenWaarde!=(int)item_AANTAL)meldJavaFout();return 0;}
machine_Word leesJavaBestand(machine_Word pad){int bestandsingang=open_Bestand((const char*)pad,alleen_lezen_WAARDE,0);if(bestandsingang<0)meldJavaFout();int item_AANTAL=bestandsgrootte(bestandsingang);if(item_AANTAL<0||item_AANTAL>16384||(unsigned)(item_AANTAL+8)/8>8192-gebruikteCapaciteit)meldJavaFout();char*gegevens_functie=(char*)(dynamisch_geheugen+gebruikteCapaciteit);gebruikteCapaciteit+=(item_AANTAL+8)/8;int teruggegevenWaarde=leesBestandsgegevens(bestandsingang,gegevens_functie,item_AANTAL);Sluiten_Bestand(bestandsingang);if(teruggegevenWaarde!=item_AANTAL)meldJavaFout();gegevens_functie[item_AANTAL]=0;return (machine_Word)gegevens_functie;}

extern __typeof__(bepaalJavaLengte) jlength __attribute__((alias("bepaalJavaLengte")));
extern __typeof__(haalJavaWaardeVanStapel) jpop __attribute__((alias("haalJavaWaardeVanStapel")));
extern __typeof__(deelJavaWaarden) jdivide __attribute__((alias("deelJavaWaarden")));
extern __typeof__(JavaArray) jarray __attribute__((alias("JavaArray")));
extern __typeof__(JavaIndex) jindex __attribute__((alias("JavaIndex")));
extern __typeof__(meldJavaFout) jfail __attribute__((alias("meldJavaFout")));
extern __typeof__(zetJavaWaardeOpStapel) jpush __attribute__((alias("zetJavaWaardeOpStapel")));
extern __typeof__(drukJavaTekstAf) jprint __attribute__((alias("drukJavaTekstAf")));
extern __typeof__(schrijfJavaBestand) jfwrite __attribute__((alias("schrijfJavaBestand")));
extern __typeof__(leesJavaBestand) jfread __attribute__((alias("leesJavaBestand")));
