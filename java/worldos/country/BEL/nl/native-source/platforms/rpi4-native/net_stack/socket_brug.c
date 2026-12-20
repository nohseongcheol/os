#include "../naamgeving/koppelnamenVanMachinecode.h"
/* Preserve the deterministic Java loopback endpoints; route external IPv4 to lwIP. */
#include "net_stack.h"
extern int32_t maakLusnetwerksocket(int32_t,int32_t,int32_t), koppelLusnetwerksocket(int32_t,int32_t,int32_t);
extern int32_t verzendViaLusnetwerk(int32_t,int32_t,int32_t,int32_t), ontvangViaLusnetwerk(int32_t,int32_t);
extern int32_t poortVanLusnetwerk(int32_t), adresVanLusnetwerk(int32_t), wederpartijVanLusnetwerk(int32_t), sluitLusnetwerksocket(int32_t);
extern int32_t plaatsJavaNetwerkgegevens(int32_t,int32_t),haalJavaNetwerkgegevensOp(int32_t);
extern int32_t maakLusstroom(void),koppelLusstroom(int32_t,int32_t,int32_t),luisterOpLusstroom(int32_t,int32_t);
extern int32_t verbindLusstroom(int32_t,int32_t,int32_t),aanvaardLusstroom(int32_t),leesUitLusstroom(int32_t,int32_t),schrijfNaarLusstroom(int32_t,int32_t);
extern int32_t poortVanLusstroom(int32_t),wederpartijVanLusstroom(int32_t),sluitLusstroom(int32_t);
static int externeVerbindingen[24];
static int willekeurigAdres[24], dubbeleLuisteraar[24], UDP_extern_peer[8], grens_ADRES[8];
static int extern_nummer_2cf41d33(int bestandsingang) { return bestandsingang>=32 && bestandsingang<56 ? externeVerbindingen[bestandsingang-32]-1 : -1; }
static int plakken_sms(int bestandsingang,int TYPE_gebied) {
    if(bestandsingang<32||bestandsingang>=56)return -9;int Vorige_item=extern_nummer_2cf41d33(bestandsingang);if(Vorige_item>=0)return Vorige_item;
    int item_AANTAL=maken_socket_eindpunt(TYPE_gebied);if(item_AANTAL>=0)externeVerbindingen[bestandsingang-32]=item_AANTAL+1;return item_AANTAL;
}
int32_t maakJavaNetwerksocket(int32_t eersteWaarde,int32_t SECONDE_WAARDE,int32_t codepoint){return maakLusnetwerksocket(eersteWaarde,SECONDE_WAARDE,codepoint);}
int32_t koppelJavaNetwerksocket(int32_t bestandsingang,int32_t internetadres,int32_t poortnummer){
    if(internetadres==0x7f000001)return koppelLusnetwerksocket(bestandsingang,internetadres,poortnummer);
    if(internetadres!=0&&internetadres!=leesNetwerkstatus(0,0))return -99;
    int teruggegevenWaarde=koppelLusnetwerksocket(bestandsingang,0,poortnummer);if(teruggegevenWaarde<0)return teruggegevenWaarde;
    int item_AANTAL=plakken_sms(bestandsingang,2);if(item_AANTAL<0)return item_AANTAL;teruggegevenWaarde=NET_BIND(item_AANTAL,leesNetwerkstatus(0,0),poortVanLusnetwerk(bestandsingang));if(!teruggegevenWaarde)grens_ADRES[bestandsingang-32]=internetadres;return teruggegevenWaarde;
}
int32_t verzendViaJavaNetwerk(int32_t bestandsingang,int32_t internetadres,int32_t poortnummer,int32_t Grootte){
    if(internetadres==0x7f000001)return verzendViaLusnetwerk(bestandsingang,internetadres,poortnummer,Grootte);
    if(Grootte<0||Grootte>512)return -90;if(poortnummer<1||poortnummer>65535)return -22;
    if(poortVanLusnetwerk(bestandsingang)<0)return -9;
    if(adresVanLusnetwerk(bestandsingang)==0x7f000001)return -101;
    int item_AANTAL=extern_nummer_2cf41d33(bestandsingang);if(item_AANTAL<0){int teruggegevenWaarde=0;if(poortVanLusnetwerk(bestandsingang)==0)teruggegevenWaarde=koppelLusnetwerksocket(bestandsingang,0,0);if(teruggegevenWaarde<0)return teruggegevenWaarde;item_AANTAL=plakken_sms(bestandsingang,2);if(item_AANTAL<0)return item_AANTAL;teruggegevenWaarde=NET_BIND(item_AANTAL,leesNetwerkstatus(0,0),poortVanLusnetwerk(bestandsingang));if(teruggegevenWaarde<0)return teruggegevenWaarde;}
    unsigned char gegevens[512];for(int rangindex=0;rangindex<Grootte;rangindex++)gegevens[rangindex]=haalJavaNetwerkgegevensOp(rangindex);return e_mailen_datagram(item_AANTAL,gegevens,Grootte,internetadres,poortnummer);
}
int32_t ontvangViaJavaNetwerk(int32_t bestandsingang,int32_t Grootte){
    int item_AANTAL=extern_nummer_2cf41d33(bestandsingang);if(item_AANTAL<0)return ontvangViaLusnetwerk(bestandsingang,Grootte);if(Grootte<0||Grootte>512)return -22;
    int lokaal=ontvangViaLusnetwerk(bestandsingang,Grootte);if(lokaal!=-11){UDP_extern_peer[bestandsingang-32]=0;return lokaal;}
    unsigned char gegevens[512];int teruggegevenWaarde=ontvangen_datagram(item_AANTAL,gegevens,Grootte);if(teruggegevenWaarde>=0)UDP_extern_peer[bestandsingang-32]=1;for(int rangindex=0;rangindex<teruggegevenWaarde;rangindex++)plaatsJavaNetwerkgegevens(rangindex,gegevens[rangindex]);return teruggegevenWaarde;
}
int32_t poortVanJavaNetwerk(int32_t bestandsingang){int item_AANTAL=extern_nummer_2cf41d33(bestandsingang);return item_AANTAL<0?poortVanLusnetwerk(bestandsingang):(int32_t)net_poortnummer(item_AANTAL);}
int32_t adresVanJavaNetwerk(int32_t bestandsingang){return extern_nummer_2cf41d33(bestandsingang)<0?adresVanLusnetwerk(bestandsingang):grens_ADRES[bestandsingang-32];}
int32_t wederpartijVanJavaNetwerk(int32_t bestandsingang){int item_AANTAL=extern_nummer_2cf41d33(bestandsingang);return item_AANTAL<0||!UDP_extern_peer[bestandsingang-32]?wederpartijVanLusnetwerk(bestandsingang):(int32_t)peer_poortnummer(item_AANTAL);}
int32_t externeJavaNetwerkaansluiting(int32_t bestandsingang){int item_AANTAL=extern_nummer_2cf41d33(bestandsingang);return item_AANTAL<0||!UDP_extern_peer[bestandsingang-32]?0x7f000001:(int32_t)NET_peer_ADRES(item_AANTAL);}
int32_t sluitJavaNetwerksocket(int32_t bestandsingang){int item_AANTAL=extern_nummer_2cf41d33(bestandsingang);if(item_AANTAL>=0){Sluiten_net(item_AANTAL);externeVerbindingen[bestandsingang-32]=0;}if(bestandsingang>=32&&bestandsingang<40)UDP_extern_peer[bestandsingang-32]=grens_ADRES[bestandsingang-32]=0;return sluitLusnetwerksocket(bestandsingang);}
int32_t maakJavaStroom(void){return maakLusstroom();}
int32_t koppelJavaStroom(int32_t bestandsingang,int32_t internetadres,int32_t poortnummer){
    if(internetadres==0||internetadres==0x7f000001){int teruggegevenWaarde=koppelLusstroom(bestandsingang,internetadres,poortnummer);if(!teruggegevenWaarde)willekeurigAdres[bestandsingang-32]=internetadres==0;return teruggegevenWaarde;}
    if(internetadres!=leesNetwerkstatus(0,0))return -99;int teruggegevenWaarde=koppelLusstroom(bestandsingang,0,poortnummer);if(teruggegevenWaarde<0)return teruggegevenWaarde;
    int item_AANTAL=plakken_sms(bestandsingang,1);return item_AANTAL<0?item_AANTAL:NET_BIND(item_AANTAL,internetadres,poortVanLusstroom(bestandsingang));
}
int32_t luisterOpJavaStroom(int32_t bestandsingang,int32_t achterstand){
    int item_AANTAL=extern_nummer_2cf41d33(bestandsingang);if(item_AANTAL<0){int teruggegevenWaarde=luisterOpLusstroom(bestandsingang,achterstand);if(teruggegevenWaarde<0||!willekeurigAdres[bestandsingang-32])return teruggegevenWaarde;
        item_AANTAL=plakken_sms(bestandsingang,1);if(item_AANTAL<0)return item_AANTAL;teruggegevenWaarde=NET_BIND(item_AANTAL,leesNetwerkstatus(0,0),poortVanLusstroom(bestandsingang));if(teruggegevenWaarde<0)return teruggegevenWaarde;dubbeleLuisteraar[bestandsingang-32]=1;
    }return achterstand<1?-22:luisterOpNetwerk(item_AANTAL);
}
int32_t verbindJavaStroom(int32_t bestandsingang,int32_t internetadres,int32_t poortnummer){
    if(internetadres==0x7f000001 && extern_nummer_2cf41d33(bestandsingang)<0)return verbindLusstroom(bestandsingang,internetadres,poortnummer);
    if(poortVanLusstroom(bestandsingang)<0)return -9;int item_AANTAL=plakken_sms(bestandsingang,1);return item_AANTAL<0?item_AANTAL:NET_VERBINDEN(item_AANTAL,internetadres,poortnummer);
}
int32_t aanvaardJavaStroom(int32_t bestandsingang){
    int item_AANTAL=extern_nummer_2cf41d33(bestandsingang);if(item_AANTAL<0)return aanvaardLusstroom(bestandsingang);
    if(dubbeleLuisteraar[bestandsingang-32]){int lokaal=aanvaardLusstroom(bestandsingang);if(lokaal!=-11)return lokaal;}
    int peer_WAARDE=NET_accepteren(item_AANTAL);if(peer_WAARDE<0)return peer_WAARDE;
    int doel=maakLusstroom();if(doel<0){Sluiten_net(peer_WAARDE);return doel;}externeVerbindingen[doel-32]=peer_WAARDE+1;return doel;
}
int32_t leesUitJavaStroom(int32_t bestandsingang,int32_t Grootte){
    int item_AANTAL=extern_nummer_2cf41d33(bestandsingang);if(item_AANTAL<0)return leesUitLusstroom(bestandsingang,Grootte);if(Grootte<0||Grootte>512)return -22;
    unsigned char gegevens[512];int teruggegevenWaarde=leesNetwerk(item_AANTAL,gegevens,Grootte);for(int rangindex=0;rangindex<teruggegevenWaarde;rangindex++)plaatsJavaNetwerkgegevens(rangindex,gegevens[rangindex]);return teruggegevenWaarde;
}
int32_t schrijfNaarJavaStroom(int32_t bestandsingang,int32_t Grootte){
    int item_AANTAL=extern_nummer_2cf41d33(bestandsingang);if(item_AANTAL<0)return schrijfNaarLusstroom(bestandsingang,Grootte);if(Grootte<0||Grootte>512)return -22;
    unsigned char gegevens[512];for(int rangindex=0;rangindex<Grootte;rangindex++)gegevens[rangindex]=haalJavaNetwerkgegevensOp(rangindex);return NET_schrijven(item_AANTAL,gegevens,Grootte);
}
int32_t poortVanJavaStroom(int32_t bestandsingang){int item_AANTAL=extern_nummer_2cf41d33(bestandsingang);return item_AANTAL<0?poortVanLusstroom(bestandsingang):(int32_t)net_poortnummer(item_AANTAL);}
int32_t wederpartijVanJavaStroom(int32_t bestandsingang){int item_AANTAL=extern_nummer_2cf41d33(bestandsingang);return item_AANTAL<0?wederpartijVanLusstroom(bestandsingang):(int32_t)peer_poortnummer(item_AANTAL);}
int32_t adresVanJavaStroom(int32_t bestandsingang){return extern_nummer_2cf41d33(bestandsingang)<0?0x7f000001:dubbeleLuisteraar[bestandsingang-32]?0:leesNetwerkstatus(0,0);}
int32_t sluitJavaStroom(int32_t bestandsingang){int item_AANTAL=extern_nummer_2cf41d33(bestandsingang);if(item_AANTAL>=0){Sluiten_net(item_AANTAL);externeVerbindingen[bestandsingang-32]=0;}if(bestandsingang>=40&&bestandsingang<56)willekeurigAdres[bestandsingang-32]=dubbeleLuisteraar[bestandsingang-32]=0;return sluitLusstroom(bestandsingang);}

extern __typeof__(sluitJavaNetwerksocket) jnet_close __attribute__((alias("sluitJavaNetwerksocket")));
extern __typeof__(maakJavaNetwerksocket) jnet_socket __attribute__((alias("maakJavaNetwerksocket")));
extern __typeof__(koppelJavaNetwerksocket) jnet_bind __attribute__((alias("koppelJavaNetwerksocket")));
extern __typeof__(ontvangViaJavaNetwerk) jnet_recv __attribute__((alias("ontvangViaJavaNetwerk")));
extern __typeof__(verzendViaJavaNetwerk) jnet_send __attribute__((alias("verzendViaJavaNetwerk")));
extern __typeof__(wederpartijVanJavaNetwerk) jnet_peer __attribute__((alias("wederpartijVanJavaNetwerk")));
extern __typeof__(externeJavaNetwerkaansluiting) jnet_remote __attribute__((alias("externeJavaNetwerkaansluiting")));
extern __typeof__(poortVanJavaNetwerk) jnet_port __attribute__((alias("poortVanJavaNetwerk")));
extern __typeof__(adresVanJavaNetwerk) jnet_address __attribute__((alias("adresVanJavaNetwerk")));
extern __typeof__(sluitJavaStroom) jstream_close __attribute__((alias("sluitJavaStroom")));
extern __typeof__(luisterOpJavaStroom) jstream_listen __attribute__((alias("luisterOpJavaStroom")));
extern __typeof__(maakJavaStroom) jstream_create __attribute__((alias("maakJavaStroom")));
extern __typeof__(koppelJavaStroom) jstream_bind __attribute__((alias("koppelJavaStroom")));
extern __typeof__(wederpartijVanJavaStroom) jstream_peer __attribute__((alias("wederpartijVanJavaStroom")));
extern __typeof__(schrijfNaarJavaStroom) jstream_write __attribute__((alias("schrijfNaarJavaStroom")));
extern __typeof__(verbindJavaStroom) jstream_connect __attribute__((alias("verbindJavaStroom")));
extern __typeof__(aanvaardJavaStroom) jstream_accept __attribute__((alias("aanvaardJavaStroom")));
extern __typeof__(leesUitJavaStroom) jstream_read __attribute__((alias("leesUitJavaStroom")));
extern __typeof__(poortVanJavaStroom) jstream_port __attribute__((alias("poortVanJavaStroom")));
extern __typeof__(adresVanJavaStroom) jstream_address __attribute__((alias("adresVanJavaStroom")));
