#include "../benennung/maschineBindenNamen.h"
/* Small native runtime for jaot's explicitly checked static Java subset. */
#include "aufrufen.h"
#include "DateiABI.h"
typedef unsigned long maschineMaschinenwort;
static maschineMaschinenwort speicherhaldeSpeichergerät[8192];static unsigned benutztKapazität;
void javaFehlprobe(void){const char Text[]="AOT runtime error\n";dateiDatenSchreiben(2,Text,sizeof(Text)-1);benutzerAufrufen(6,1,0,0,0,0,0);for(;;){}}
void javaStapeln(maschineMaschinenwort *stapelSpeichergerät,int *tiefeWert,maschineMaschinenwort Wert){if(*tiefeWert<0||*tiefeWert>=128)javaFehlprobe();stapelSpeichergerät[(*tiefeWert)++]=Wert;}
maschineMaschinenwort javaEntstapelnWert(maschineMaschinenwort *stapelSpeichergerät,int *tiefeWert){if(*tiefeWert<=0||*tiefeWert>128)javaFehlprobe();return stapelSpeichergerät[--*tiefeWert];}
maschineMaschinenwort javaFeld(int elementeintragAnzahl){if(elementeintragAnzahl<0||(unsigned)elementeintragAnzahl+1>8192-benutztKapazität)javaFehlprobe();maschineMaschinenwort*datenPosition=speicherhaldeSpeichergerät+benutztKapazität;benutztKapazität+=elementeintragAnzahl+1;datenPosition[0]=elementeintragAnzahl;return (maschineMaschinenwort)datenPosition;}
maschineMaschinenwort *javaIndex(maschineMaschinenwort objektVerweis,int elementeintragAnzahl){maschineMaschinenwort*datenPosition=(maschineMaschinenwort*)objektVerweis;if(!datenPosition||elementeintragAnzahl<0||(maschineMaschinenwort)elementeintragAnzahl>=datenPosition[0])javaFehlprobe();return datenPosition+elementeintragAnzahl+1;}
int javaLänge(maschineMaschinenwort objektVerweis){if(!objektVerweis)javaFehlprobe();return *(maschineMaschinenwort*)objektVerweis;}
int javaDivision(int waagerechteKoordinateKoordinate,int senkrechteKoordinateKoordinate,int restwertWert){if(!senkrechteKoordinateKoordinate)javaFehlprobe();if(waagerechteKoordinateKoordinate==(-2147483647-1)&&senkrechteKoordinateKoordinate==-1)return restwertWert?0:waagerechteKoordinateKoordinate;return restwertWert?waagerechteKoordinateKoordinate%senkrechteKoordinateKoordinate:waagerechteKoordinateKoordinate/senkrechteKoordinateKoordinate;}
static unsigned Länge(const char*zeichenketteDaten){unsigned elementeintragAnzahl=0;if(!zeichenketteDaten)javaFehlprobe();while(zeichenketteDaten[elementeintragAnzahl])elementeintragAnzahl++;return elementeintragAnzahl;}
void javaAusgabe(maschineMaschinenwort datenPosition,int numerischWert,int zeilenumbruch){
    if(numerischWert){char zweiterWert[16];unsigned elementeintragAnzahl=0;int Wert=(int)datenPosition;unsigned vorzeichenlosWert=Wert<0?0-(unsigned)Wert:Wert;do{zweiterWert[elementeintragAnzahl++]='0'+vorzeichenlosWert%10;vorzeichenlosWert/=10;}while(vorzeichenlosWert);if(Wert<0)zweiterWert[elementeintragAnzahl++]='-';while(elementeintragAnzahl)dateiDatenSchreiben(1,zweiterWert+--elementeintragAnzahl,1);}
    else{const char*zeichenketteDaten=datenPosition?(const char*)datenPosition:"null";dateiDatenSchreiben(1,zeichenketteDaten,Länge(zeichenketteDaten));}if(zeilenumbruch)dateiDatenSchreiben(1,"\n",1);
}
maschineMaschinenwort javaDateischreiben(maschineMaschinenwort pfad,maschineMaschinenwort Wert){const char*zeichenketteDaten=(const char*)Wert;unsigned elementeintragAnzahl=Länge(zeichenketteDaten);int dateiKennwert=dateiÖffnen((const char*)pfad,ausschließlichWertSchreiben|ErstellenFallsFehlend|KürzenInhalt,0600);if(dateiKennwert<0)javaFehlprobe();int zurückgegebenWert=dateiDatenSchreiben(dateiKennwert,zeichenketteDaten,elementeintragAnzahl);dateiSchließen(dateiKennwert);if(zurückgegebenWert!=(int)elementeintragAnzahl)javaFehlprobe();return 0;}
maschineMaschinenwort javaDateilesen(maschineMaschinenwort pfad){int dateiKennwert=dateiÖffnen((const char*)pfad,ausschließlichWertLesen,0);if(dateiKennwert<0)javaFehlprobe();int elementeintragAnzahl=dateiGröße(dateiKennwert);if(elementeintragAnzahl<0||elementeintragAnzahl>16384||(unsigned)(elementeintragAnzahl+8)/8>8192-benutztKapazität)javaFehlprobe();char*datenPosition=(char*)(speicherhaldeSpeichergerät+benutztKapazität);benutztKapazität+=(elementeintragAnzahl+8)/8;int zurückgegebenWert=dateiDatenLesen(dateiKennwert,datenPosition,elementeintragAnzahl);dateiSchließen(dateiKennwert);if(zurückgegebenWert!=elementeintragAnzahl)javaFehlprobe();datenPosition[elementeintragAnzahl]=0;return (maschineMaschinenwort)datenPosition;}

extern __typeof__(javaAusgabe) jprint __attribute__((alias("javaAusgabe")));
extern __typeof__(javaDateilesen) jfread __attribute__((alias("javaDateilesen")));
extern __typeof__(javaDateischreiben) jfwrite __attribute__((alias("javaDateischreiben")));
extern __typeof__(javaDivision) jdivide __attribute__((alias("javaDivision")));
extern __typeof__(javaEntstapelnWert) jpop __attribute__((alias("javaEntstapelnWert")));
extern __typeof__(javaFehlprobe) jfail __attribute__((alias("javaFehlprobe")));
extern __typeof__(javaFeld) jarray __attribute__((alias("javaFeld")));
extern __typeof__(javaIndex) jindex __attribute__((alias("javaIndex")));
extern __typeof__(javaLänge) jlength __attribute__((alias("javaLänge")));
extern __typeof__(javaStapeln) jpush __attribute__((alias("javaStapeln")));
