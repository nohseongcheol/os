#include "../naamgeving/koppelnamenVanMachinecode.h"
/* Freestanding compiler support. All file I/O goes through the native SVC ABI. */
#include "roepAan.h"
#include "stdio.h"
#include <stdarg.h>
#include <stdint.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>
#include "resources.h"
static int fout;
int *__errno_location(void){return &fout;}
void exit(int Status_WAARDE){doeGebruikersaanroep(6,Status_WAARDE,0,0,0,0,0);for(;;){}}
void __assert_fail(const char *cheque_expressie,const char *bestand,unsigned invoerregel,const char *methode_invoer_naam){fprintf(stderr,"cc assertion: %s %s:%u %s\n",cheque_expressie,bestand,invoerregel,methode_invoer_naam);exit(1);}
size_t strlen(const char*tekenreeks_gegevens){const char*gegevens_functie=tekenreeks_gegevens;while(*gegevens_functie)gegevens_functie++;return gegevens_functie-tekenreeks_gegevens;}
int strcmp(const char*eersteWaarde,const char*SECONDE_WAARDE){while(*eersteWaarde&&*eersteWaarde==*SECONDE_WAARDE){eersteWaarde++;SECONDE_WAARDE++;}return (unsigned char)*eersteWaarde-(unsigned char)*SECONDE_WAARDE;}
int strncmp(const char*eersteWaarde,const char*SECONDE_WAARDE,size_t item_AANTAL){while(item_AANTAL--){unsigned char x_coördinaat=*eersteWaarde++,Y_coördinaat=*SECONDE_WAARDE++;if(x_coördinaat!=Y_coördinaat)return x_coördinaat-Y_coördinaat;if(!x_coördinaat)return 0;}return 0;}
char *strcpy(char*doel_gegevens,const char*tekenreeks_gegevens){char*teruggegevenWaarde=doel_gegevens;while((*doel_gegevens++=*tekenreeks_gegevens++)){}return teruggegevenWaarde;}
char *strchr(const char*tekenreeks_gegevens,int codepoint){do{if(*tekenreeks_gegevens==(char)codepoint)return (char*)tekenreeks_gegevens;}while(*tekenreeks_gegevens++);return 0;}
char *strrchr(const char*tekenreeks_gegevens,int codepoint){const char*teruggegevenWaarde=0;do{if(*tekenreeks_gegevens==(char)codepoint)teruggegevenWaarde=tekenreeks_gegevens;}while(*tekenreeks_gegevens++);return (char*)teruggegevenWaarde;}
char *strstr(const char*tekenreeks_gegevens,const char*Terminal_invoer){size_t item_AANTAL=strlen(Terminal_invoer);for(;*tekenreeks_gegevens;tekenreeks_gegevens++)if(!strncmp(tekenreeks_gegevens,Terminal_invoer,item_AANTAL))return (char*)tekenreeks_gegevens;return item_AANTAL?0:(char*)tekenreeks_gegevens;}
int memcmp(const void*eersteWaarde,const void*SECONDE_WAARDE,size_t item_AANTAL){const unsigned char*x_coördinaat=eersteWaarde,*Y_coördinaat=SECONDE_WAARDE;while(item_AANTAL--){if(*x_coördinaat!=*Y_coördinaat)return *x_coördinaat-*Y_coördinaat;x_coördinaat++;Y_coördinaat++;}return 0;}
void *memmove(void*doel_gegevens,const void*tekenreeks_gegevens,size_t item_AANTAL){unsigned char*x_coördinaat=doel_gegevens;const unsigned char*Y_coördinaat=tekenreeks_gegevens;if(x_coördinaat<Y_coördinaat){for(size_t rangindex=0;rangindex<item_AANTAL;rangindex++)x_coördinaat[rangindex]=Y_coördinaat[rangindex];}else while(item_AANTAL){item_AANTAL--;x_coördinaat[item_AANTAL]=Y_coördinaat[item_AANTAL];}return doel_gegevens;}
static unsigned char toewijzing_Arena[6*1024*1024] __attribute__((aligned(16)));
typedef struct gegevensblok {size_t Grootte;struct gegevensblok*Volgende_item;int resterendeCapaciteit;int opvulling;uint64_t uitlijning_les;} gegevensblok;
static gegevensblok *eersteVermelding;
void free(void*gegevens_functie){if(!gegevens_functie)return;gegevensblok*SECONDE_WAARDE=(gegevensblok*)gegevens_functie-1;SECONDE_WAARDE->resterendeCapaciteit=1;for(gegevensblok*Volgende_VERSCHUIVING=eersteVermelding;Volgende_VERSCHUIVING&&Volgende_VERSCHUIVING->Volgende_item;){if(Volgende_VERSCHUIVING->resterendeCapaciteit&&Volgende_VERSCHUIVING->Volgende_item->resterendeCapaciteit){Volgende_VERSCHUIVING->Grootte+=sizeof(gegevensblok)+Volgende_VERSCHUIVING->Volgende_item->Grootte;Volgende_VERSCHUIVING->Volgende_item=Volgende_VERSCHUIVING->Volgende_item->Volgende_item;}else Volgende_VERSCHUIVING=Volgende_VERSCHUIVING->Volgende_item;}}
void *realloc(void*gegevens_functie,size_t item_AANTAL){
    if(!item_AANTAL){free(gegevens_functie);return 0;}if(item_AANTAL>sizeof(toewijzing_Arena)-sizeof(gegevensblok))return 0;item_AANTAL=(item_AANTAL+15)&~(size_t)15;
    if(!eersteVermelding){eersteVermelding=(gegevensblok*)toewijzing_Arena;eersteVermelding->Grootte=sizeof(toewijzing_Arena)-sizeof(gegevensblok);eersteVermelding->resterendeCapaciteit=1;eersteVermelding->Volgende_item=0;}
    gegevensblok*Vorige_item=gegevens_functie?(gegevensblok*)gegevens_functie-1:0;if(Vorige_item&&Vorige_item->Grootte>=item_AANTAL)return gegevens_functie;
    for(gegevensblok*SECONDE_WAARDE=eersteVermelding;SECONDE_WAARDE;SECONDE_WAARDE=SECONDE_WAARDE->Volgende_item)if(SECONDE_WAARDE->resterendeCapaciteit&&SECONDE_WAARDE->Grootte>=item_AANTAL){
        if(SECONDE_WAARDE->Grootte>=item_AANTAL+sizeof(gegevensblok)+16){gegevensblok*resterendDeel=(gegevensblok*)((unsigned char*)(SECONDE_WAARDE+1)+item_AANTAL);resterendDeel->Grootte=SECONDE_WAARDE->Grootte-item_AANTAL-sizeof(gegevensblok);resterendDeel->Volgende_item=SECONDE_WAARDE->Volgende_item;resterendDeel->resterendeCapaciteit=1;SECONDE_WAARDE->Volgende_item=resterendDeel;SECONDE_WAARDE->Grootte=item_AANTAL;}
        SECONDE_WAARDE->resterendeCapaciteit=0;void*teruggegevenWaarde=SECONDE_WAARDE+1;if(Vorige_item){memcpy(teruggegevenWaarde,gegevens_functie,Vorige_item->Grootte);free(gegevens_functie);}return teruggegevenWaarde;
    }fout=12;return 0;
}
void *malloc(size_t item_AANTAL){return realloc(0,item_AANTAL);}
void *calloc(size_t item_AANTAL,size_t tekenreeks_gegevens){if(tekenreeks_gegevens&&item_AANTAL>SIZE_MAX/tekenreeks_gegevens)return 0;void*gegevens_functie=malloc(item_AANTAL*tekenreeks_gegevens);if(gegevens_functie)memset(gegevens_functie,0,item_AANTAL*tekenreeks_gegevens);return gegevens_functie;}
unsigned long long strtoull(const char*tekenreeks_gegevens,char**beëindigen_VERSCHUIVING,int Achtergrond_WAARDE){
    const char*START_VERSCHUIVING=tekenreeks_gegevens;while(*tekenreeks_gegevens==' '||(*tekenreeks_gegevens>=9&&*tekenreeks_gegevens<=13))tekenreeks_gegevens++;int isNegatief=0;if(*tekenreeks_gegevens=='-'||*tekenreeks_gegevens=='+')isNegatief=*tekenreeks_gegevens++=='-';
    if((!Achtergrond_WAARDE||Achtergrond_WAARDE==16)&&tekenreeks_gegevens[0]=='0'&&(tekenreeks_gegevens[1]=='x'||tekenreeks_gegevens[1]=='X')){Achtergrond_WAARDE=16;tekenreeks_gegevens+=2;}if(!Achtergrond_WAARDE)Achtergrond_WAARDE=*tekenreeks_gegevens=='0'?8:10;
    unsigned long long tijdelijkeGegevens=0;int willekeurigeWaarde=0;for(;;){unsigned codepoint=*tekenreeks_gegevens,doel_gegevens=codepoint>='0'&&codepoint<='9'?codepoint-'0':codepoint>='a'&&codepoint<='z'?codepoint-'a'+10:codepoint>='A'&&codepoint<='Z'?codepoint-'A'+10:99;if(doel_gegevens>=(unsigned)Achtergrond_WAARDE)break;willekeurigeWaarde=1;tekenreeks_gegevens++;if(tijdelijkeGegevens>(~0ull-doel_gegevens)/(unsigned)Achtergrond_WAARDE){tijdelijkeGegevens=~0ull;fout=34;}else tijdelijkeGegevens=tijdelijkeGegevens*Achtergrond_WAARDE+doel_gegevens;}
    if(beëindigen_VERSCHUIVING)*beëindigen_VERSCHUIVING=(char*)(willekeurigeWaarde?tekenreeks_gegevens:START_VERSCHUIVING);return isNegatief?0-tijdelijkeGegevens:tijdelijkeGegevens;
}
unsigned long strtoul(const char*tekenreeks_gegevens,char**hulpvermelding,int SECONDE_WAARDE){return strtoull(tekenreeks_gegevens,hulpvermelding,SECONDE_WAARDE);}
long strtol(const char*tekenreeks_gegevens,char**hulpvermelding,int SECONDE_WAARDE){return (long)strtoull(tekenreeks_gegevens,hulpvermelding,SECONDE_WAARDE);}
int atoi(const char*tekenreeks_gegevens){return (int)strtol(tekenreeks_gegevens,0,10);}
long double ldexpl(long double x_coördinaat,int item_AANTAL){while(item_AANTAL>0){x_coördinaat*=2;item_AANTAL--;}while(item_AANTAL<0){x_coördinaat/=2;item_AANTAL++;}return x_coördinaat;}
long double strtold(const char*tekenreeks_gegevens,char**beëindigen_VERSCHUIVING){
    const char*START_VERSCHUIVING=tekenreeks_gegevens;while(*tekenreeks_gegevens==' '||(*tekenreeks_gegevens>=9&&*tekenreeks_gegevens<=13))tekenreeks_gegevens++;int isNegatief=0;if(*tekenreeks_gegevens=='-'||*tekenreeks_gegevens=='+')isNegatief=*tekenreeks_gegevens++=='-';
    int Achtergrond_WAARDE=10;if(tekenreeks_gegevens[0]=='0'&&(tekenreeks_gegevens[1]=='x'||tekenreeks_gegevens[1]=='X')){Achtergrond_WAARDE=16;tekenreeks_gegevens+=2;}long double tijdelijkeGegevens=0,schaal=1;int breukdeel=0,willekeurigeWaarde=0;
    for(;;){int codepoint=*tekenreeks_gegevens,doel_gegevens=codepoint>='0'&&codepoint<='9'?codepoint-'0':codepoint>='a'&&codepoint<='f'?codepoint-'a'+10:codepoint>='A'&&codepoint<='F'?codepoint-'A'+10:99;
        if(codepoint=='.'&&!breukdeel){breukdeel=1;tekenreeks_gegevens++;continue;}if(doel_gegevens>=Achtergrond_WAARDE)break;willekeurigeWaarde=1;tekenreeks_gegevens++;tijdelijkeGegevens=tijdelijkeGegevens*Achtergrond_WAARDE+doel_gegevens;if(breukdeel)schaal*=Achtergrond_WAARDE;
    }tijdelijkeGegevens/=schaal;
    if((Achtergrond_WAARDE==10&&(*tekenreeks_gegevens=='e'||*tekenreeks_gegevens=='E'))||(Achtergrond_WAARDE==16&&(*tekenreeks_gegevens=='p'||*tekenreeks_gegevens=='P'))){const char*weergeven_WAARDE=tekenreeks_gegevens++;int trekWaardenAf=0;if(*tekenreeks_gegevens=='-'||*tekenreeks_gegevens=='+')trekWaardenAf=*tekenreeks_gegevens++=='-';int item_AANTAL=0,invoer_AANTAL_8f7753a1=0;while(*tekenreeks_gegevens>='0'&&*tekenreeks_gegevens<='9'){invoer_AANTAL_8f7753a1++;if(item_AANTAL<20000)item_AANTAL=item_AANTAL*10+*tekenreeks_gegevens-'0';tekenreeks_gegevens++;}if(!invoer_AANTAL_8f7753a1)tekenreeks_gegevens=weergeven_WAARDE;else{long double factor=Achtergrond_WAARDE==16?2:10;while(item_AANTAL-->0&&item_AANTAL<200000)tijdelijkeGegevens=trekWaardenAf?tijdelijkeGegevens/factor:tijdelijkeGegevens*factor;}}
    if(beëindigen_VERSCHUIVING)*beëindigen_VERSCHUIVING=(char*)(willekeurigeWaarde?tekenreeks_gegevens:START_VERSCHUIVING);return isNegatief?-tijdelijkeGegevens:tijdelijkeGegevens;
}
double strtod(const char*tekenreeks_gegevens,char**hulpvermelding){return (double)strtold(tekenreeks_gegevens,hulpvermelding);}float strtof(const char*tekenreeks_gegevens,char**hulpvermelding){return (float)strtold(tekenreeks_gegevens,hulpvermelding);}
void qsort(void*Achtergrond_WAARDE,size_t item_AANTAL,size_t Grootte,int(*Vergelijken)(const void*,const void*)){
    unsigned char*gegevens_functie=Achtergrond_WAARDE;for(size_t rangindex=1;rangindex<item_AANTAL;rangindex++)for(size_t internVolgnummer=rangindex;internVolgnummer&&Vergelijken(gegevens_functie+(internVolgnummer-1)*Grootte,gegevens_functie+internVolgnummer*Grootte)>0;internVolgnummer--)for(size_t derdeIndex=0;derdeIndex<Grootte;derdeIndex++){unsigned char codepoint=gegevens_functie[(internVolgnummer-1)*Grootte+derdeIndex];gegevens_functie[(internVolgnummer-1)*Grootte+derdeIndex]=gegevens_functie[internVolgnummer*Grootte+derdeIndex];gegevens_functie[internVolgnummer*Grootte+derdeIndex]=codepoint;}
}
static struct {int gebruikteCapaciteit,ZOEKEN_INDEX;size_t positie;} geopend[24];
static unsigned char uitvoer[32768];static size_t uitvoer_formaat_wijzigen,uitvoer_functie;static int uitvoer_open;
const unsigned char *C_uitvoer(size_t *item_AANTAL){*item_AANTAL=uitvoer_formaat_wijzigen;return uitvoer;}
int open(const char*Naam,int configuratie_BITS,...){
    if(!strcmp(Naam,"/@cc-output")){if(uitvoer_open){fout=16;return -1;}uitvoer_open=1;uitvoer_formaat_wijzigen=uitvoer_functie=0;return 100;}
    for(unsigned rangindex=0;rangindex<sizeof(compiler_Bronnen)/sizeof(compiler_Bronnen[0]);rangindex++)if(!strcmp(Naam,compiler_Bronnen[rangindex].Naam)){
        if(configuratie_BITS&3){fout=30;return -1;}for(int internVolgnummer=0;internVolgnummer<24;internVolgnummer++)if(!geopend[internVolgnummer].gebruikteCapaciteit){geopend[internVolgnummer].gebruikteCapaciteit=1;geopend[internVolgnummer].ZOEKEN_INDEX=rangindex;geopend[internVolgnummer].positie=0;return 128+internVolgnummer;}fout=24;return -1;
    }
    intptr_t teruggegevenWaarde=doeGebruikersaanroep(3,(uintptr_t)Naam,configuratie_BITS,0,0,0,0);if(teruggegevenWaarde<0){fout=-teruggegevenWaarde;return -1;}return teruggegevenWaarde;
}
int close(int bestandsingang){if(bestandsingang==100){uitvoer_open=0;return 0;}if(bestandsingang>=128&&bestandsingang<152){geopend[bestandsingang-128].gebruikteCapaciteit=0;return 0;}intptr_t teruggegevenWaarde=doeGebruikersaanroep(4,bestandsingang,0,0,0,0,0);if(teruggegevenWaarde<0){fout=-teruggegevenWaarde;return -1;}return 0;}
long read(int bestandsingang,void*gegevens,size_t item_AANTAL){
    if(bestandsingang>=128&&bestandsingang<152&&geopend[bestandsingang-128].gebruikteCapaciteit){int rangindex=bestandsingang-128;const compiler_bron*teruggegevenWaarde=&compiler_Bronnen[geopend[rangindex].ZOEKEN_INDEX];size_t links=teruggegevenWaarde->Grootte-geopend[rangindex].positie;if(item_AANTAL>links)item_AANTAL=links;memcpy(gegevens,teruggegevenWaarde->gegevens+geopend[rangindex].positie,item_AANTAL);geopend[rangindex].positie+=item_AANTAL;return item_AANTAL;}
    intptr_t teruggegevenWaarde=doeGebruikersaanroep(2,bestandsingang,(uintptr_t)gegevens,item_AANTAL,0,0,0);if(teruggegevenWaarde<0){fout=-teruggegevenWaarde;return -1;}return teruggegevenWaarde;
}
long write(int bestandsingang,const void*gegevens,size_t item_AANTAL){
    if(bestandsingang==100){if(item_AANTAL>sizeof(uitvoer)-uitvoer_functie){fout=28;return -1;}memcpy(uitvoer+uitvoer_functie,gegevens,item_AANTAL);uitvoer_functie+=item_AANTAL;if(uitvoer_formaat_wijzigen<uitvoer_functie)uitvoer_formaat_wijzigen=uitvoer_functie;return item_AANTAL;}
    intptr_t teruggegevenWaarde=doeGebruikersaanroep(1,bestandsingang,(uintptr_t)gegevens,item_AANTAL,0,0,0);if(teruggegevenWaarde<0){fout=-teruggegevenWaarde;return -1;}return teruggegevenWaarde;
}
long lseek(int bestandsingang,long VERSCHUIVING_WAARDE,int zoeken_oorsprong){
    if(bestandsingang==100){long gegevens_functie=VERSCHUIVING_WAARDE+(zoeken_oorsprong==0?0:zoeken_oorsprong==1?uitvoer_functie:uitvoer_formaat_wijzigen);if(gegevens_functie<0||(size_t)gegevens_functie>sizeof(uitvoer)){fout=22;return -1;}uitvoer_functie=gegevens_functie;return gegevens_functie;}
    if(bestandsingang>=128&&bestandsingang<152&&geopend[bestandsingang-128].gebruikteCapaciteit){int rangindex=bestandsingang-128;long gegevens_functie=VERSCHUIVING_WAARDE+(zoeken_oorsprong==0?0:zoeken_oorsprong==1?geopend[rangindex].positie:compiler_Bronnen[geopend[rangindex].ZOEKEN_INDEX].Grootte);if(gegevens_functie<0||(size_t)gegevens_functie>compiler_Bronnen[geopend[rangindex].ZOEKEN_INDEX].Grootte){fout=22;return -1;}geopend[rangindex].positie=gegevens_functie;return gegevens_functie;}
    intptr_t teruggegevenWaarde=doeGebruikersaanroep(5,bestandsingang,VERSCHUIVING_WAARDE,zoeken_oorsprong,0,0,0);if(teruggegevenWaarde<0){fout=-teruggegevenWaarde;return -1;}return teruggegevenWaarde;
}
int unlink(const char*Naam){intptr_t teruggegevenWaarde=doeGebruikersaanroep(11,(uintptr_t)Naam,0,0,0,0,0);if(teruggegevenWaarde<0){fout=-teruggegevenWaarde;return -1;}return teruggegevenWaarde;}
char *realpath(const char*Naam,char*HR_gegevens){if(!HR_gegevens){HR_gegevens=malloc(strlen(Naam)+1);if(!HR_gegevens)return 0;}return strcpy(HR_gegevens,Naam);}
char *getcwd(char*gegevens_functie,size_t item_AANTAL){if(item_AANTAL<2){fout=34;return 0;}gegevens_functie[0]='/';gegevens_functie[1]=0;return gegevens_functie;}
char *strerror(int hulpvermelding){(void)hulpvermelding;return "native compiler I/O error";}
time_t time(time_t*Terminal_invoer){time_t tijdelijkeGegevens=0;if(Terminal_invoer)*Terminal_invoer=tijdelijkeGegevens;return tijdelijkeGegevens;}
struct tm *localtime(const time_t*Terminal_invoer){(void)Terminal_invoer;static struct tm tijdelijkeGegevens={.tm_year=126,.tm_mon=0,.tm_mday=1};return &tijdelijkeGegevens;}
static FILE Streams[18]={{1,0,1},{2,0,1}};FILE*stdout=&Streams[0],*stderr=&Streams[1];
FILE*fdopen(int bestandsingang,const char*methode_MODUS){(void)methode_MODUS;for(unsigned rangindex=2;rangindex<18;rangindex++)if(!Streams[rangindex].gebruikteCapaciteit){Streams[rangindex].gebruikteCapaciteit=1;Streams[rangindex].fout=0;Streams[rangindex].bestandsingang=bestandsingang;return &Streams[rangindex];}fout=24;return 0;}
int fflush(FILE*Bestand_invoer){return Bestand_invoer&&Bestand_invoer->fout?-1:0;}
int fclose(FILE*Bestand_invoer){int teruggegevenWaarde=close(Bestand_invoer->bestandsingang);if(Bestand_invoer->fout)teruggegevenWaarde=-1;Bestand_invoer->gebruikteCapaciteit=0;return teruggegevenWaarde;}
size_t fwrite(const void*gegevens_functie,size_t tekenreeks_gegevens,size_t item_AANTAL,FILE*Bestand_invoer){if(!tekenreeks_gegevens)return 0;if(item_AANTAL>SIZE_MAX/tekenreeks_gegevens){Bestand_invoer->fout=1;return 0;}long teruggegevenWaarde=write(Bestand_invoer->bestandsingang,gegevens_functie,tekenreeks_gegevens*item_AANTAL);if(teruggegevenWaarde<0){Bestand_invoer->fout=1;return 0;}return (size_t)teruggegevenWaarde/tekenreeks_gegevens;}
int fputc(int codepoint,FILE*Bestand_invoer){unsigned char SECONDE_WAARDE=codepoint;return fwrite(&SECONDE_WAARDE,1,1,Bestand_invoer)==1?SECONDE_WAARDE:EOF;}
int fputs(const char*tekenreeks_gegevens,FILE*Bestand_invoer){return fwrite(tekenreeks_gegevens,1,strlen(tekenreeks_gegevens),Bestand_invoer)==strlen(tekenreeks_gegevens)?0:EOF;}
static void plaatsWaarde(char*HR_gegevens,size_t maximaleCapaciteit,size_t*actueel_functie,char codepoint){if(*actueel_functie+1<maximaleCapaciteit)HR_gegevens[*actueel_functie]=codepoint;(*actueel_functie)++;}
int vsnprintf(char*HR_gegevens,size_t maximaleCapaciteit,const char*opmaak,va_list variabeleArgumenten){
    size_t actueel_functie=0;while(*opmaak){if(*opmaak!='%'){plaatsWaarde(HR_gegevens,maximaleCapaciteit,&actueel_functie,*opmaak++);continue;}opmaak++;
        int links=0,nulwaarde=0,terugvalwaarde=0;while(*opmaak=='-'||*opmaak=='0'||*opmaak=='#'||*opmaak=='+'||*opmaak==' '){if(*opmaak=='-')links=1;if(*opmaak=='0')nulwaarde=1;if(*opmaak=='#')terugvalwaarde=1;opmaak++;}
        int breedte=0,precisie_WAARDE=-1;if(*opmaak=='*'){breedte=va_arg(variabeleArgumenten,int);opmaak++;}else while(*opmaak>='0'&&*opmaak<='9')breedte=breedte*10+*opmaak++-'0';
        if(*opmaak=='.'){opmaak++;precisie_WAARDE=0;if(*opmaak=='*'){precisie_WAARDE=va_arg(variabeleArgumenten,int);opmaak++;}else while(*opmaak>='0'&&*opmaak<='9')precisie_WAARDE=precisie_WAARDE*10+*opmaak++-'0';}
        int breed_teken=0;while(*opmaak=='l'||*opmaak=='z'||*opmaak=='t'||*opmaak=='j'||*opmaak=='h'){if(*opmaak!='h')breed_teken=1;opmaak++;}
        char TYPE_gebied=*opmaak?*opmaak++:0,bufferopslag[80];const char*tekenreeks_gegevens=bufferopslag;size_t item_AANTAL=0;
        if(TYPE_gebied=='s'){tekenreeks_gegevens=va_arg(variabeleArgumenten,const char*);if(!tekenreeks_gegevens)tekenreeks_gegevens="(null)";item_AANTAL=strlen(tekenreeks_gegevens);if(precisie_WAARDE>=0&&item_AANTAL>(size_t)precisie_WAARDE)item_AANTAL=precisie_WAARDE;}
        else if(TYPE_gebied=='c'){bufferopslag[0]=va_arg(variabeleArgumenten,int);item_AANTAL=1;}
        else if(TYPE_gebied=='%'){bufferopslag[0]='%';item_AANTAL=1;}
        else if(TYPE_gebied=='d'||TYPE_gebied=='i'||TYPE_gebied=='u'||TYPE_gebied=='x'||TYPE_gebied=='X'||TYPE_gebied=='o'||TYPE_gebied=='p'){
            unsigned long long WAARDE;int negatief=0;
            if(TYPE_gebied=='d'||TYPE_gebied=='i'){long long tijdelijkeGegevens=breed_teken?va_arg(variabeleArgumenten,long long):va_arg(variabeleArgumenten,int);negatief=tijdelijkeGegevens<0;WAARDE=negatief?0-(unsigned long long)tijdelijkeGegevens:tijdelijkeGegevens;}
            else WAARDE=TYPE_gebied=='p'?(uintptr_t)va_arg(variabeleArgumenten,void*):breed_teken?va_arg(variabeleArgumenten,unsigned long long):va_arg(variabeleArgumenten,unsigned);
            unsigned Achtergrond_WAARDE=TYPE_gebied=='x'||TYPE_gebied=='X'||TYPE_gebied=='p'?16:TYPE_gebied=='o'?8:10;char cijfer_AANTAL[64];unsigned gebruikteCapaciteit=0;
            do{cijfer_AANTAL[gebruikteCapaciteit++]="0123456789abcdef"[WAARDE%Achtergrond_WAARDE];WAARDE/=Achtergrond_WAARDE;}while(WAARDE);
            if(negatief)bufferopslag[item_AANTAL++]='-';if(TYPE_gebied=='p'||(terugvalwaarde&&Achtergrond_WAARDE==16)){bufferopslag[item_AANTAL++]='0';bufferopslag[item_AANTAL++]='x';}
            for(int vullen_WAARDE=(int)gebruikteCapaciteit;precisie_WAARDE>vullen_WAARDE&&item_AANTAL<sizeof(bufferopslag)-gebruikteCapaciteit;vullen_WAARDE++)bufferopslag[item_AANTAL++]='0';
            if(nulwaarde&&!links&&precisie_WAARDE<0)while(breedte>(int)(item_AANTAL+gebruikteCapaciteit)&&item_AANTAL<sizeof(bufferopslag)-gebruikteCapaciteit)bufferopslag[item_AANTAL++]='0';
            while(gebruikteCapaciteit)bufferopslag[item_AANTAL++]=cijfer_AANTAL[--gebruikteCapaciteit];
        }else{bufferopslag[0]='?';item_AANTAL=1;}
        if(breedte>4096)breedte=4096;while(!links&&breedte>(int)item_AANTAL){plaatsWaarde(HR_gegevens,maximaleCapaciteit,&actueel_functie,' ');breedte--;}
        for(size_t rangindex=0;rangindex<item_AANTAL;rangindex++)plaatsWaarde(HR_gegevens,maximaleCapaciteit,&actueel_functie,tekenreeks_gegevens[rangindex]);while(links&&breedte>(int)item_AANTAL){plaatsWaarde(HR_gegevens,maximaleCapaciteit,&actueel_functie,' ');breedte--;}
    }if(maximaleCapaciteit)HR_gegevens[actueel_functie<maximaleCapaciteit?actueel_functie:maximaleCapaciteit-1]=0;return actueel_functie;
}
int snprintf(char*HR_gegevens,size_t maximaleCapaciteit,const char*Bestand_invoer,...){va_list eersteWaarde;va_start(eersteWaarde,Bestand_invoer);int teruggegevenWaarde=vsnprintf(HR_gegevens,maximaleCapaciteit,Bestand_invoer,eersteWaarde);va_end(eersteWaarde);return teruggegevenWaarde;}
int sprintf(char*HR_gegevens,const char*Bestand_invoer,...){va_list eersteWaarde;va_start(eersteWaarde,Bestand_invoer);int teruggegevenWaarde=vsnprintf(HR_gegevens,SIZE_MAX,Bestand_invoer,eersteWaarde);va_end(eersteWaarde);return teruggegevenWaarde;}
int vfprintf(FILE*Stream_WAARDE,const char*Bestand_invoer,va_list eersteWaarde){char SECONDE_WAARDE[2048];int item_AANTAL=vsnprintf(SECONDE_WAARDE,sizeof(SECONDE_WAARDE),Bestand_invoer,eersteWaarde);if(item_AANTAL>2047)item_AANTAL=2047;return fwrite(SECONDE_WAARDE,1,item_AANTAL,Stream_WAARDE)==(size_t)item_AANTAL?item_AANTAL:-1;}
int fprintf(FILE*Stream_WAARDE,const char*Bestand_invoer,...){va_list eersteWaarde;va_start(eersteWaarde,Bestand_invoer);int teruggegevenWaarde=vfprintf(Stream_WAARDE,Bestand_invoer,eersteWaarde);va_end(eersteWaarde);return teruggegevenWaarde;}
int printf(const char*Bestand_invoer,...){va_list eersteWaarde;va_start(eersteWaarde,Bestand_invoer);int teruggegevenWaarde=vfprintf(stdout,Bestand_invoer,eersteWaarde);va_end(eersteWaarde);return teruggegevenWaarde;}

extern __typeof__(C_uitvoer) cc_output __attribute__((alias("C_uitvoer")));
