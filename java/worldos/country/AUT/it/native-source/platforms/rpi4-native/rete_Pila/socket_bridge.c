#include "../Denominazione/NomiDiCollegamentoMacchina.h"
/* Preserve the deterministic Java loopback endpoints; route external IPv4 to lwIP. */
#include "rete_Pila.h"
extern int32_t creaSocketDatagrammaLocale(int32_t,int32_t,int32_t), associaDatagrammaLocale(int32_t,int32_t,int32_t);
extern int32_t inviaDatagrammaLocale(int32_t,int32_t,int32_t,int32_t), riceviDatagrammaLocale(int32_t,int32_t);
extern int32_t portaDelDatagrammaLocale(int32_t), indirizzoDelDatagrammaLocale(int32_t), controparteDelDatagrammaLocale(int32_t), chiudiDatagrammaLocale(int32_t);
extern int32_t scriviSullaReteJava(int32_t,int32_t),leggiDallaReteJava(int32_t);
extern int32_t creaFlussoLocale(void),associaFlussoLocale(int32_t,int32_t,int32_t),ascoltaFlussoLocale(int32_t,int32_t);
extern int32_t connettiFlussoLocale(int32_t,int32_t,int32_t),accettaFlussoLocale(int32_t),leggiDalFlussoLocale(int32_t,int32_t),scriviNelFlussoLocale(int32_t,int32_t);
extern int32_t portaDelFlussoLocale(int32_t),controparteDelFlussoLocale(int32_t),chiudiFlussoLocale(int32_t);
static int esterno[24];
static int qualsiasiIndirizzo[24], doppioAscolto[24], UDP_esterno_peer[8], limite_e_mail[8];
static int esterno_numero(int handle_di_file) { return handle_di_file>=32 && handle_di_file<56 ? esterno[handle_di_file-32]-1 : -1; }
static int incollare_SMS(int handle_di_file,int TIPO_area) {
    if(handle_di_file<32||handle_di_file>=56)return -9;int Indietro_articolo=esterno_numero(handle_di_file);if(Indietro_articolo>=0)return Indietro_articolo;
    int articolo_CONTA_NUMERI=Crea_socket_endpoint(TIPO_area);if(articolo_CONTA_NUMERI>=0)esterno[handle_di_file-32]=articolo_CONTA_NUMERI+1;return articolo_CONTA_NUMERI;
}
int32_t creaSocketJava(int32_t primoValore,int32_t SECONDO_VALORE,int32_t punto_di_codice){return creaSocketDatagrammaLocale(primoValore,SECONDO_VALORE,punto_di_codice);}
int32_t associaSocketJava(int32_t handle_di_file,int32_t indirizzo_Internet,int32_t numero_di_porta){
    if(indirizzo_Internet==0x7f000001)return associaDatagrammaLocale(handle_di_file,indirizzo_Internet,numero_di_porta);
    if(indirizzo_Internet!=0&&indirizzo_Internet!=leggiStatoDellaRete(0,0))return -99;
    int valoreRestituito=associaDatagrammaLocale(handle_di_file,0,numero_di_porta);if(valoreRestituito<0)return valoreRestituito;
    int articolo_CONTA_NUMERI=incollare_SMS(handle_di_file,2);if(articolo_CONTA_NUMERI<0)return articolo_CONTA_NUMERI;valoreRestituito=NET_BIND(articolo_CONTA_NUMERI,leggiStatoDellaRete(0,0),portaDelDatagrammaLocale(handle_di_file));if(!valoreRestituito)limite_e_mail[handle_di_file-32]=indirizzo_Internet;return valoreRestituito;
}
int32_t inviaSullaReteJava(int32_t handle_di_file,int32_t indirizzo_Internet,int32_t numero_di_porta,int32_t Dimensione){
    if(indirizzo_Internet==0x7f000001)return inviaDatagrammaLocale(handle_di_file,indirizzo_Internet,numero_di_porta,Dimensione);
    if(Dimensione<0||Dimensione>512)return -90;if(numero_di_porta<1||numero_di_porta>65535)return -22;
    if(portaDelDatagrammaLocale(handle_di_file)<0)return -9;
    if(indirizzoDelDatagrammaLocale(handle_di_file)==0x7f000001)return -101;
    int articolo_CONTA_NUMERI=esterno_numero(handle_di_file);if(articolo_CONTA_NUMERI<0){int valoreRestituito=0;if(portaDelDatagrammaLocale(handle_di_file)==0)valoreRestituito=associaDatagrammaLocale(handle_di_file,0,0);if(valoreRestituito<0)return valoreRestituito;articolo_CONTA_NUMERI=incollare_SMS(handle_di_file,2);if(articolo_CONTA_NUMERI<0)return articolo_CONTA_NUMERI;valoreRestituito=NET_BIND(articolo_CONTA_NUMERI,leggiStatoDellaRete(0,0),portaDelDatagrammaLocale(handle_di_file));if(valoreRestituito<0)return valoreRestituito;}
    unsigned char dati[512];for(int indiceOrdinale=0;indiceOrdinale<Dimensione;indiceOrdinale++)dati[indiceOrdinale]=leggiDallaReteJava(indiceOrdinale);return inviare_datagramma(articolo_CONTA_NUMERI,dati,Dimensione,indirizzo_Internet,numero_di_porta);
}
int32_t riceviDallaReteJava(int32_t handle_di_file,int32_t Dimensione){
    int articolo_CONTA_NUMERI=esterno_numero(handle_di_file);if(articolo_CONTA_NUMERI<0)return riceviDatagrammaLocale(handle_di_file,Dimensione);if(Dimensione<0||Dimensione>512)return -22;
    int locale=riceviDatagrammaLocale(handle_di_file,Dimensione);if(locale!=-11){UDP_esterno_peer[handle_di_file-32]=0;return locale;}
    unsigned char dati[512];int valoreRestituito=ricevere_datagramma(articolo_CONTA_NUMERI,dati,Dimensione);if(valoreRestituito>=0)UDP_esterno_peer[handle_di_file-32]=1;for(int indiceOrdinale=0;indiceOrdinale<valoreRestituito;indiceOrdinale++)scriviSullaReteJava(indiceOrdinale,dati[indiceOrdinale]);return valoreRestituito;
}
int32_t portaDiReteJava(int32_t handle_di_file){int articolo_CONTA_NUMERI=esterno_numero(handle_di_file);return articolo_CONTA_NUMERI<0?portaDelDatagrammaLocale(handle_di_file):(int32_t)rete_numero_di_porta(articolo_CONTA_NUMERI);}
int32_t indirizzoDiReteJava(int32_t handle_di_file){return esterno_numero(handle_di_file)<0?indirizzoDelDatagrammaLocale(handle_di_file):limite_e_mail[handle_di_file-32];}
int32_t controparteDiReteJava(int32_t handle_di_file){int articolo_CONTA_NUMERI=esterno_numero(handle_di_file);return articolo_CONTA_NUMERI<0||!UDP_esterno_peer[handle_di_file-32]?controparteDelDatagrammaLocale(handle_di_file):(int32_t)peer_numero_di_porta(articolo_CONTA_NUMERI);}
int32_t destinazioneRemotaJava(int32_t handle_di_file){int articolo_CONTA_NUMERI=esterno_numero(handle_di_file);return articolo_CONTA_NUMERI<0||!UDP_esterno_peer[handle_di_file-32]?0x7f000001:(int32_t)NET_peer_e_mail(articolo_CONTA_NUMERI);}
int32_t chiudiReteJava(int32_t handle_di_file){int articolo_CONTA_NUMERI=esterno_numero(handle_di_file);if(articolo_CONTA_NUMERI>=0){Chiudi_rete(articolo_CONTA_NUMERI);esterno[handle_di_file-32]=0;}if(handle_di_file>=32&&handle_di_file<40)UDP_esterno_peer[handle_di_file-32]=limite_e_mail[handle_di_file-32]=0;return chiudiDatagrammaLocale(handle_di_file);}
int32_t creaFlussoJava(void){return creaFlussoLocale();}
int32_t associaFlussoJava(int32_t handle_di_file,int32_t indirizzo_Internet,int32_t numero_di_porta){
    if(indirizzo_Internet==0||indirizzo_Internet==0x7f000001){int valoreRestituito=associaFlussoLocale(handle_di_file,indirizzo_Internet,numero_di_porta);if(!valoreRestituito)qualsiasiIndirizzo[handle_di_file-32]=indirizzo_Internet==0;return valoreRestituito;}
    if(indirizzo_Internet!=leggiStatoDellaRete(0,0))return -99;int valoreRestituito=associaFlussoLocale(handle_di_file,0,numero_di_porta);if(valoreRestituito<0)return valoreRestituito;
    int articolo_CONTA_NUMERI=incollare_SMS(handle_di_file,1);return articolo_CONTA_NUMERI<0?articolo_CONTA_NUMERI:NET_BIND(articolo_CONTA_NUMERI,indirizzo_Internet,portaDelFlussoLocale(handle_di_file));
}
int32_t ascoltaFlussoJava(int32_t handle_di_file,int32_t backlog){
    int articolo_CONTA_NUMERI=esterno_numero(handle_di_file);if(articolo_CONTA_NUMERI<0){int valoreRestituito=ascoltaFlussoLocale(handle_di_file,backlog);if(valoreRestituito<0||!qualsiasiIndirizzo[handle_di_file-32])return valoreRestituito;
        articolo_CONTA_NUMERI=incollare_SMS(handle_di_file,1);if(articolo_CONTA_NUMERI<0)return articolo_CONTA_NUMERI;valoreRestituito=NET_BIND(articolo_CONTA_NUMERI,leggiStatoDellaRete(0,0),portaDelFlussoLocale(handle_di_file));if(valoreRestituito<0)return valoreRestituito;doppioAscolto[handle_di_file-32]=1;
    }return backlog<1?-22:NET_essere_in_ascolto(articolo_CONTA_NUMERI);
}
int32_t connettiFlussoJava(int32_t handle_di_file,int32_t indirizzo_Internet,int32_t numero_di_porta){
    if(indirizzo_Internet==0x7f000001 && esterno_numero(handle_di_file)<0)return connettiFlussoLocale(handle_di_file,indirizzo_Internet,numero_di_porta);
    if(portaDelFlussoLocale(handle_di_file)<0)return -9;int articolo_CONTA_NUMERI=incollare_SMS(handle_di_file,1);return articolo_CONTA_NUMERI<0?articolo_CONTA_NUMERI:NET_CONNETTI(articolo_CONTA_NUMERI,indirizzo_Internet,numero_di_porta);
}
int32_t accettaFlussoJava(int32_t handle_di_file){
    int articolo_CONTA_NUMERI=esterno_numero(handle_di_file);if(articolo_CONTA_NUMERI<0)return accettaFlussoLocale(handle_di_file);
    if(doppioAscolto[handle_di_file-32]){int locale=accettaFlussoLocale(handle_di_file);if(locale!=-11)return locale;}
    int peer_VALORE=NET_accettare(articolo_CONTA_NUMERI);if(peer_VALORE<0)return peer_VALORE;
    int target=creaFlussoLocale();if(target<0){Chiudi_rete(peer_VALORE);return target;}esterno[target-32]=peer_VALORE+1;return target;
}
int32_t leggiDalFlussoJava(int32_t handle_di_file,int32_t Dimensione){
    int articolo_CONTA_NUMERI=esterno_numero(handle_di_file);if(articolo_CONTA_NUMERI<0)return leggiDalFlussoLocale(handle_di_file,Dimensione);if(Dimensione<0||Dimensione>512)return -22;
    unsigned char dati[512];int valoreRestituito=leggiDallaRete(articolo_CONTA_NUMERI,dati,Dimensione);for(int indiceOrdinale=0;indiceOrdinale<valoreRestituito;indiceOrdinale++)scriviSullaReteJava(indiceOrdinale,dati[indiceOrdinale]);return valoreRestituito;
}
int32_t scriviNelFlussoJava(int32_t handle_di_file,int32_t Dimensione){
    int articolo_CONTA_NUMERI=esterno_numero(handle_di_file);if(articolo_CONTA_NUMERI<0)return scriviNelFlussoLocale(handle_di_file,Dimensione);if(Dimensione<0||Dimensione>512)return -22;
    unsigned char dati[512];for(int indiceOrdinale=0;indiceOrdinale<Dimensione;indiceOrdinale++)dati[indiceOrdinale]=leggiDallaReteJava(indiceOrdinale);return NET_scrivere(articolo_CONTA_NUMERI,dati,Dimensione);
}
int32_t portaDelFlussoJava(int32_t handle_di_file){int articolo_CONTA_NUMERI=esterno_numero(handle_di_file);return articolo_CONTA_NUMERI<0?portaDelFlussoLocale(handle_di_file):(int32_t)rete_numero_di_porta(articolo_CONTA_NUMERI);}
int32_t controparteDelFlussoJava(int32_t handle_di_file){int articolo_CONTA_NUMERI=esterno_numero(handle_di_file);return articolo_CONTA_NUMERI<0?controparteDelFlussoLocale(handle_di_file):(int32_t)peer_numero_di_porta(articolo_CONTA_NUMERI);}
int32_t indirizzoDelFlussoJava(int32_t handle_di_file){return esterno_numero(handle_di_file)<0?0x7f000001:doppioAscolto[handle_di_file-32]?0:leggiStatoDellaRete(0,0);}
int32_t chiudiFlussoJava(int32_t handle_di_file){int articolo_CONTA_NUMERI=esterno_numero(handle_di_file);if(articolo_CONTA_NUMERI>=0){Chiudi_rete(articolo_CONTA_NUMERI);esterno[handle_di_file-32]=0;}if(handle_di_file>=40&&handle_di_file<56)qualsiasiIndirizzo[handle_di_file-32]=doppioAscolto[handle_di_file-32]=0;return chiudiFlussoLocale(handle_di_file);}

extern __typeof__(chiudiReteJava) jnet_close __attribute__((alias("chiudiReteJava")));
extern __typeof__(creaSocketJava) jnet_socket __attribute__((alias("creaSocketJava")));
extern __typeof__(associaSocketJava) jnet_bind __attribute__((alias("associaSocketJava")));
extern __typeof__(riceviDallaReteJava) jnet_recv __attribute__((alias("riceviDallaReteJava")));
extern __typeof__(inviaSullaReteJava) jnet_send __attribute__((alias("inviaSullaReteJava")));
extern __typeof__(controparteDiReteJava) jnet_peer __attribute__((alias("controparteDiReteJava")));
extern __typeof__(destinazioneRemotaJava) jnet_remote __attribute__((alias("destinazioneRemotaJava")));
extern __typeof__(portaDiReteJava) jnet_port __attribute__((alias("portaDiReteJava")));
extern __typeof__(indirizzoDiReteJava) jnet_address __attribute__((alias("indirizzoDiReteJava")));
extern __typeof__(chiudiFlussoJava) jstream_close __attribute__((alias("chiudiFlussoJava")));
extern __typeof__(ascoltaFlussoJava) jstream_listen __attribute__((alias("ascoltaFlussoJava")));
extern __typeof__(creaFlussoJava) jstream_create __attribute__((alias("creaFlussoJava")));
extern __typeof__(associaFlussoJava) jstream_bind __attribute__((alias("associaFlussoJava")));
extern __typeof__(controparteDelFlussoJava) jstream_peer __attribute__((alias("controparteDelFlussoJava")));
extern __typeof__(scriviNelFlussoJava) jstream_write __attribute__((alias("scriviNelFlussoJava")));
extern __typeof__(connettiFlussoJava) jstream_connect __attribute__((alias("connettiFlussoJava")));
extern __typeof__(accettaFlussoJava) jstream_accept __attribute__((alias("accettaFlussoJava")));
extern __typeof__(leggiDalFlussoJava) jstream_read __attribute__((alias("leggiDalFlussoJava")));
extern __typeof__(portaDelFlussoJava) jstream_port __attribute__((alias("portaDelFlussoJava")));
extern __typeof__(indirizzoDelFlussoJava) jstream_address __attribute__((alias("indirizzoDelFlussoJava")));
