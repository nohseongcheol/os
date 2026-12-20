/* vi-style UTF-8 editor, a protected EL0 program using only JKOROS syscalls. */
#include "invocaRoutine.h"
#include "File_ABI.h"
#define Editor_capacità 16384
static unsigned char testo[Editor_capacità],annullare_dati[Editor_capacità],datiCopiati[Editor_capacità],KR_dati[1024];
static int durata_VALORE,INDICE_VALORE,voceInCima,sinistro,èStatoModificato,inserire,annullare_durata,latoSuperiore,annullare_Modifiche,consenteAnnullamento,copiare_durata,capacitàUtilizzata,COLONNE=68,riga_CONTA_NUMERI=19;
static char File_voce_nome[64],comando[128],TROVA_voce[128];
static const char *informativa_SMS="NORMAL  i:insert  :w:save  :q:quit";
static unsigned In_sospeso_tasto;
static int Guida_area,Stato_foto,Stato_coda;
static void allineato(void){if(capacitàUtilizzata){invocaCodiceUtente(1,1,(uintptr_t)KR_dati,capacitàUtilizzata,0,0,0);capacitàUtilizzata=0;}}
static void byte_dati(unsigned punto_di_codice){if(Stato_foto){if((punto_di_codice&192)!=128){Stato_coda+=punto_di_codice>=196?2:1;}if(Stato_coda>=COLONNE)return;}if(capacitàUtilizzata==(int)sizeof(KR_dati))allineato();KR_dati[capacitàUtilizzata++]=punto_di_codice;}
static void emettiTesto(const char *stringa_dati){while(*stringa_dati)byte_dati((unsigned char)*stringa_dati++);}
static void valoreNumerico(unsigned articolo_CONTA_NUMERI){char SECONDO_VALORE[12];int indiceOrdinale=0;do{SECONDO_VALORE[indiceOrdinale++]='0'+articolo_CONTA_NUMERI%10;articolo_CONTA_NUMERI/=10;}while(articolo_CONTA_NUMERI);while(indiceOrdinale)byte_dati(SECONDO_VALORE[--indiceOrdinale]);}
static void spostare_VALORE(int riga_funzione,int colonna_funzione){emettiTesto("\033[");valoreNumerico(riga_funzione);byte_dati(';');valoreNumerico(colonna_funzione);byte_dati('H');}
static int Indietro(int dati_funzione){if(dati_funzione){dati_funzione--;while(dati_funzione>0&&(testo[dati_funzione]&192)==128)dati_funzione--;}return dati_funzione;}
static int Avanti_articolo(int dati_funzione){if(dati_funzione<durata_VALORE){dati_funzione++;while(dati_funzione<durata_VALORE&&(testo[dati_funzione]&192)==128)dati_funzione++;}return dati_funzione;}
static int avvia(int dati_funzione){while(dati_funzione>0&&testo[dati_funzione-1]!='\n')dati_funzione--;return dati_funzione;}
static int chiudere_SCARTO(int dati_funzione){while(dati_funzione<durata_VALORE&&testo[dati_funzione]!='\n')dati_funzione++;return dati_funzione;}
static int larghezza(unsigned punto_di_codice){return punto_di_codice>=196?2:1;}
static int colonna(int dati_funzione){int punto_di_codice=0;for(int indiceOrdinale=avvia(dati_funzione);indiceOrdinale<dati_funzione;indiceOrdinale=Avanti_articolo(indiceOrdinale))punto_di_codice+=testo[indiceOrdinale]=='\t'?4-punto_di_codice%4:larghezza(testo[indiceOrdinale]);return punto_di_codice;}
static void checkpoint(void){for(int indiceOrdinale=0;indiceOrdinale<durata_VALORE;indiceOrdinale++)annullare_dati[indiceOrdinale]=testo[indiceOrdinale];annullare_durata=durata_VALORE;latoSuperiore=INDICE_VALORE;annullare_Modifiche=èStatoModificato;consenteAnnullamento=1;}
static void azzeraByte(int posizioneDiPartenza,int posizioneDiArrivo){checkpoint();for(int indiceOrdinale=posizioneDiArrivo;indiceOrdinale<durata_VALORE;indiceOrdinale++)testo[posizioneDiPartenza+indiceOrdinale-posizioneDiArrivo]=testo[indiceOrdinale];durata_VALORE-=posizioneDiArrivo-posizioneDiPartenza;INDICE_VALORE=posizioneDiPartenza;èStatoModificato=1;}
static int Aggiunta_VALORE(const unsigned char *stringa_dati,int articolo_CONTA_NUMERI){if(articolo_CONTA_NUMERI>Editor_capacità-durata_VALORE){informativa_SMS="File full (16384 bytes)";return 0;}checkpoint();for(int indiceOrdinale=durata_VALORE-1;indiceOrdinale>=INDICE_VALORE;indiceOrdinale--)testo[indiceOrdinale+articolo_CONTA_NUMERI]=testo[indiceOrdinale];for(int indiceOrdinale=0;indiceOrdinale<articolo_CONTA_NUMERI;indiceOrdinale++)testo[INDICE_VALORE+indiceOrdinale]=stringa_dati[indiceOrdinale];durata_VALORE+=articolo_CONTA_NUMERI;INDICE_VALORE+=articolo_CONTA_NUMERI;èStatoModificato=1;return 1;}
static void Verticale(int differenza){int colonna_funzione=colonna(INDICE_VALORE),dati_funzione=avvia(INDICE_VALORE);if(differenza<0){if(!dati_funzione)return;dati_funzione=avvia(dati_funzione-1);}else{dati_funzione=chiudere_SCARTO(dati_funzione);if(dati_funzione==durata_VALORE)return;dati_funzione++;}int punto_di_codice=0;while(dati_funzione<durata_VALORE&&testo[dati_funzione]!='\n'&&punto_di_codice<colonna_funzione){punto_di_codice+=testo[dati_funzione]=='\t'?4-punto_di_codice%4:larghezza(testo[dati_funzione]);dati_funzione=Avanti_articolo(dati_funzione);}INDICE_VALORE=dati_funzione;}
static void Disegno_schermata(void){
    if(INDICE_VALORE>durata_VALORE)INDICE_VALORE=durata_VALORE;if(voceInCima>INDICE_VALORE)voceInCima=avvia(INDICE_VALORE);voceInCima=avvia(voceInCima);
    int riga_funzione=0;for(int indiceOrdinale=voceInCima;indiceOrdinale<INDICE_VALORE;indiceOrdinale++)if(testo[indiceOrdinale]=='\n')riga_funzione++;
    while(riga_funzione>=riga_CONTA_NUMERI-1){voceInCima=chiudere_SCARTO(voceInCima);if(voceInCima<durata_VALORE)voceInCima++;riga_funzione--;}
    int colonna_funzione=colonna(INDICE_VALORE);if(colonna_funzione<sinistro)sinistro=colonna_funzione;if(colonna_funzione-sinistro>=COLONNE-1)sinistro=colonna_funzione-COLONNE+2;
    emettiTesto("\033[?25l");int dati_funzione=voceInCima;
    for(int valoreRestituito=0;valoreRestituito<riga_CONTA_NUMERI-1;valoreRestituito++){
        spostare_VALORE(valoreRestituito+1,1);emettiTesto("\033[0m\033[2K");int punto_di_codice=0,giàDisegnato=0;
        if(dati_funzione>=durata_VALORE&&valoreRestituito>riga_funzione){emettiTesto("\033[90m~\033[0m");continue;}
        while(dati_funzione<durata_VALORE&&testo[dati_funzione]!='\n'){
            int Avanti_SCARTO=Avanti_articolo(dati_funzione),larghezzaRichiesta=testo[dati_funzione]=='\t'?4-punto_di_codice%4:larghezza(testo[dati_funzione]);
            if(punto_di_codice>=sinistro&&punto_di_codice-sinistro+larghezzaRichiesta<COLONNE){
                if(testo[dati_funzione]=='\t'){for(int ordinaleInterno=0;ordinaleInterno<larghezzaRichiesta;ordinaleInterno++)byte_dati(' ');}else if(testo[dati_funzione]<32||testo[dati_funzione]==127){byte_dati('?');}else for(int ordinaleInterno=dati_funzione;ordinaleInterno<Avanti_SCARTO;ordinaleInterno++)byte_dati(testo[ordinaleInterno]);giàDisegnato+=larghezzaRichiesta;
            }punto_di_codice+=larghezzaRichiesta;dati_funzione=Avanti_SCARTO;
        }
        (void)giàDisegnato;if(dati_funzione<durata_VALORE)dati_funzione++;
    }
    spostare_VALORE(riga_CONTA_NUMERI,1);emettiTesto("\033[7m\033[2K");Stato_foto=1;Stato_coda=0;emettiTesto(inserire?"INSERT ":"NORMAL ");
    int numeroDiByteDelNome=0;while(File_voce_nome[numeroDiByteDelNome]&&numeroDiByteDelNome<30)byte_dati(File_voce_nome[numeroDiByteDelNome++]);emettiTesto(èStatoModificato?" [+] ":" ");
    emettiTesto("L");int riga_di_ingresso=1;for(int indiceOrdinale=0;indiceOrdinale<INDICE_VALORE;indiceOrdinale++)if(testo[indiceOrdinale]=='\n')riga_di_ingresso++;valoreNumerico(riga_di_ingresso);emettiTesto(" ");
    // A second status is printed only when it fits; command/message is ASCII.
    if(informativa_SMS){int articolo_CONTA_NUMERI=0;emettiTesto(" | ");while(informativa_SMS[articolo_CONTA_NUMERI]&&articolo_CONTA_NUMERI<20)byte_dati(informativa_SMS[articolo_CONTA_NUMERI++]);}
    Stato_foto=0;emettiTesto("\033[0m");spostare_VALORE(riga_funzione+1,colonna_funzione-sinistro+1);emettiTesto("\033[?25h");allineato();
}
static int valoreDelTastoPremuto(void){
    if(In_sospeso_tasto){int terzoIndice=In_sospeso_tasto;In_sospeso_tasto=0;return terzoIndice;}
    for(;;){
        int terzoIndice=invocaCodiceUtente(16,1,0,0,0,0,0);
        unsigned Dimensione=invocaCodiceUtente(16,3,0,0,0,0,0);
        if(COLONNE!=(int)(Dimensione&65535)||riga_CONTA_NUMERI!=(int)(Dimensione>>16)){
            COLONNE=Dimensione&65535;riga_CONTA_NUMERI=Dimensione>>16;Disegno_schermata();
            if(Guida_area){spostare_VALORE(riga_CONTA_NUMERI,1);emettiTesto("\033[0m\033[2K");byte_dati(Guida_area);emettiTesto(comando);allineato();}
        }
        if(terzoIndice>=0)return terzoIndice;
    }
}
static int escapeGiàApplicato(void){
    unsigned Regolari_funzione=invocaCodiceUtente(7,0,0,0,0,0,0);int terzoIndice=-1;
    while((unsigned)invocaCodiceUtente(7,0,0,0,0,0,0)-Regolari_funzione<100){terzoIndice=invocaCodiceUtente(16,1,0,0,0,0,0);if(terzoIndice>=0)break;}
    if(terzoIndice<0)return 27;if(terzoIndice!='['&&terzoIndice!='O'){In_sospeso_tasto=terzoIndice;return 27;}
    int articolo_CONTA_NUMERI=0;for(int indiceOrdinale=0;indiceOrdinale<12;indiceOrdinale++){terzoIndice=valoreDelTastoPremuto();if(terzoIndice>='0'&&terzoIndice<='9'){articolo_CONTA_NUMERI=articolo_CONTA_NUMERI*10+terzoIndice-'0';continue;}if(terzoIndice=='A')return 1001;if(terzoIndice=='B')return 1002;if(terzoIndice=='C')return 1003;if(terzoIndice=='D')return 1004;if(terzoIndice=='H')return 1005;if(terzoIndice=='F')return 1006;if(terzoIndice=='~')return articolo_CONTA_NUMERI==3?1007:articolo_CONTA_NUMERI==5?1008:articolo_CONTA_NUMERI==6?1009:articolo_CONTA_NUMERI==1?1005:articolo_CONTA_NUMERI==4?1006:27;return 27;}return 27;
}
static int Store_VALORE(void){
    int handle_di_file=aperto_File(File_voce_nome,in_lettura_scrittura|CreaSeAssente|tagliare_Sommario,0600);if(handle_di_file<0){informativa_SMS="Cannot open for save";return 0;}
    intptr_t articolo_CONTA_NUMERI=scrivere_File_dati(handle_di_file,testo,durata_VALORE);Chiudi_File(handle_di_file);if(articolo_CONTA_NUMERI!=durata_VALORE){informativa_SMS="Write failed";return 0;}èStatoModificato=0;informativa_SMS="Saved (RAM)";return 1;
}
static int hannoLoStessoValore(const char *primoValore,const char *SECONDO_VALORE){while(*primoValore&&*primoValore==*SECONDO_VALORE){primoValore++;SECONDO_VALORE++;}return *primoValore==*SECONDO_VALORE;}
static void TROVA_Avanti(void){int articolo_CONTA_NUMERI=0;while(TROVA_voce[articolo_CONTA_NUMERI])articolo_CONTA_NUMERI++;if(!articolo_CONTA_NUMERI){informativa_SMS="No search pattern";return;}for(int indiceOrdinale=1;indiceOrdinale<=durata_VALORE;indiceOrdinale++){int dati_funzione=(INDICE_VALORE+indiceOrdinale)%(durata_VALORE?durata_VALORE:1),ordinaleInterno=0;while(ordinaleInterno<articolo_CONTA_NUMERI&&dati_funzione+ordinaleInterno<durata_VALORE&&testo[dati_funzione+ordinaleInterno]==(unsigned char)TROVA_voce[ordinaleInterno])ordinaleInterno++;if(ordinaleInterno==articolo_CONTA_NUMERI){INDICE_VALORE=dati_funzione;informativa_SMS="Match";return;}}informativa_SMS="Pattern not found";}
static int prompt(int Valore_categoria){
    int articolo_CONTA_NUMERI=0;comando[0]=0;
    for(;;){spostare_VALORE(riga_CONTA_NUMERI,1);emettiTesto("\033[0m\033[2K");byte_dati(Valore_categoria);emettiTesto(comando);allineato();Guida_area=Valore_categoria;int terzoIndice=valoreDelTastoPremuto();Guida_area=0;
        if(terzoIndice==27||terzoIndice==3)return 0;if(terzoIndice==13||terzoIndice==10)break;
        if(terzoIndice==127||terzoIndice==8){if(articolo_CONTA_NUMERI){articolo_CONTA_NUMERI--;while(articolo_CONTA_NUMERI>0&&((unsigned char)comando[articolo_CONTA_NUMERI]&192)==128)articolo_CONTA_NUMERI--;comando[articolo_CONTA_NUMERI]=0;}continue;}
        if(terzoIndice>=32&&terzoIndice<256&&articolo_CONTA_NUMERI<120){comando[articolo_CONTA_NUMERI++]=terzoIndice;comando[articolo_CONTA_NUMERI]=0;}
    }
    if(Valore_categoria=='/'){for(int indiceOrdinale=0;indiceOrdinale<=articolo_CONTA_NUMERI;indiceOrdinale++)TROVA_voce[indiceOrdinale]=comando[indiceOrdinale];TROVA_Avanti();return 0;}
    if(hannoLoStessoValore(comando,"q!"))return 1;
    if(hannoLoStessoValore(comando,"q")){if(!èStatoModificato)return 1;informativa_SMS="Unsaved: :w or :q!";return 0;}
    if(hannoLoStessoValore(comando,"wq")||hannoLoStessoValore(comando,"x"))return Store_VALORE();
    if(hannoLoStessoValore(comando,"w")){Store_VALORE();return 0;}
    if(comando[0]=='w'&&comando[1]==' '){int indiceOrdinale=2;while(comando[indiceOrdinale]==' ')indiceOrdinale++;int Dimensione=articolo_CONTA_NUMERI-indiceOrdinale;if(Dimensione<1||Dimensione>63){informativa_SMS="Invalid file name";return 0;}for(int ordinaleInterno=0;ordinaleInterno<Dimensione;ordinaleInterno++)File_voce_nome[ordinaleInterno]=comando[indiceOrdinale+ordinaleInterno];File_voce_nome[Dimensione]=0;Store_VALORE();return 0;}
    int riga_di_ingresso=0;for(int indiceOrdinale=0;indiceOrdinale<articolo_CONTA_NUMERI;indiceOrdinale++){if(comando[indiceOrdinale]<'0'||comando[indiceOrdinale]>'9'){riga_di_ingresso=0;break;}riga_di_ingresso=riga_di_ingresso*10+comando[indiceOrdinale]-'0';if(riga_di_ingresso>16384){riga_di_ingresso=0;break;}}
    if(riga_di_ingresso){INDICE_VALORE=0;while(--riga_di_ingresso&&INDICE_VALORE<durata_VALORE){INDICE_VALORE=chiudere_SCARTO(INDICE_VALORE);if(INDICE_VALORE<durata_VALORE)INDICE_VALORE++;}return 0;}
    informativa_SMS="Unknown vi command";return 0;
}
int START_USER_app(int valoreIgnorato){
    (void)valoreIgnorato;if(USER_argomento_CONTA_NUMERI()!=1||USER_argomento(0,File_voce_nome,sizeof(File_voce_nome))<0){emettiTesto("Usage: vi FILE\n");allineato();return 2;}
    int handle_di_file=aperto_File(File_voce_nome,di_sola_lettura_VALORE,0);
    if(handle_di_file>=0){int articolo_CONTA_NUMERI=dimensioni_del_file(handle_di_file);if(articolo_CONTA_NUMERI<0||articolo_CONTA_NUMERI>Editor_capacità){Chiudi_File(handle_di_file);return 1;}durata_VALORE=leggiDatiDelFile(handle_di_file,testo,articolo_CONTA_NUMERI);Chiudi_File(handle_di_file);if(durata_VALORE!=articolo_CONTA_NUMERI)return 1;for(int indiceOrdinale=0;indiceOrdinale<durata_VALORE;indiceOrdinale++)if(!testo[indiceOrdinale]){emettiTesto("vi: NUL byte in text file\n");allineato();return 1;}}
    else if(numero_errore!=2){emettiTesto("vi: cannot read file\n");allineato();return 1;}
    int coloreAttenuato=invocaCodiceUtente(16,0,0,0,0,0,0);if(coloreAttenuato<0){emettiTesto("vi: use a standalone interactive command\n");allineato();return 1;}COLONNE=coloreAttenuato&65535;riga_CONTA_NUMERI=(unsigned)coloreAttenuato>>16;
    emettiTesto("\033[2J\033[H");allineato();
    int interlinea_parte=0,esci_app=0;
    while(!esci_app){Disegno_schermata();int terzoIndice=valoreDelTastoPremuto();if(terzoIndice==27)terzoIndice=escapeGiàApplicato();informativa_SMS=0;
        if(terzoIndice==1001){Verticale(-1);continue;}if(terzoIndice==1002){Verticale(1);continue;}if(terzoIndice==1003){INDICE_VALORE=Avanti_articolo(INDICE_VALORE);continue;}if(terzoIndice==1004){INDICE_VALORE=Indietro(INDICE_VALORE);continue;}
        if(terzoIndice==1005){INDICE_VALORE=avvia(INDICE_VALORE);continue;}if(terzoIndice==1006){INDICE_VALORE=chiudere_SCARTO(INDICE_VALORE);continue;}
        if(terzoIndice==1008||terzoIndice==1009){for(int indiceOrdinale=0;indiceOrdinale<riga_CONTA_NUMERI-2;indiceOrdinale++)Verticale(terzoIndice==1008?-1:1);continue;}
        if(inserire){
            if(terzoIndice==27||terzoIndice==3){inserire=0;continue;}
            if(terzoIndice==127||terzoIndice==8){if(INDICE_VALORE)azzeraByte(Indietro(INDICE_VALORE),INDICE_VALORE);continue;}
            if(terzoIndice==1007){if(INDICE_VALORE<durata_VALORE)azzeraByte(INDICE_VALORE,Avanti_articolo(INDICE_VALORE));continue;}
            if(terzoIndice==13)terzoIndice=10;if(terzoIndice==10||terzoIndice==9||(terzoIndice>=32&&terzoIndice<256)){
                unsigned char SECONDO_VALORE[4];SECONDO_VALORE[0]=terzoIndice;int articolo_CONTA_NUMERI=terzoIndice<128?1:terzoIndice>=0xc2&&terzoIndice<0xe0?2:terzoIndice<0xf0?3:terzoIndice<=0xf4?4:0;
                if(!articolo_CONTA_NUMERI){informativa_SMS="Invalid UTF-8";continue;}int valido=1;for(int indiceOrdinale=1;indiceOrdinale<articolo_CONTA_NUMERI;indiceOrdinale++){int punto_di_codice=valoreDelTastoPremuto();if(punto_di_codice<128||punto_di_codice>191){In_sospeso_tasto=punto_di_codice;valido=0;break;}SECONDO_VALORE[indiceOrdinale]=punto_di_codice;}
                if(valido)Aggiunta_VALORE(SECONDO_VALORE,articolo_CONTA_NUMERI);
            }continue;
        }
        if(interlinea_parte){int dati_funzione=interlinea_parte;interlinea_parte=0;if(dati_funzione=='g'&&terzoIndice=='g'){INDICE_VALORE=0;continue;}if(dati_funzione=='Z'&&terzoIndice=='Z'){esci_app=Store_VALORE();continue;}if((dati_funzione=='d'&&terzoIndice=='d')||(dati_funzione=='y'&&terzoIndice=='y')){int primoValore=avvia(INDICE_VALORE),SECONDO_VALORE=chiudere_SCARTO(INDICE_VALORE);if(SECONDO_VALORE<durata_VALORE)SECONDO_VALORE++;copiare_durata=SECONDO_VALORE-primoValore;for(int indiceOrdinale=0;indiceOrdinale<copiare_durata;indiceOrdinale++)datiCopiati[indiceOrdinale]=testo[primoValore+indiceOrdinale];if(dati_funzione=='d')azzeraByte(primoValore,SECONDO_VALORE);continue;}}
        if(terzoIndice=='i'){inserire=1;continue;}if(terzoIndice=='a'){if(INDICE_VALORE<chiudere_SCARTO(INDICE_VALORE))INDICE_VALORE=Avanti_articolo(INDICE_VALORE);inserire=1;continue;}
        if(terzoIndice=='I'){INDICE_VALORE=avvia(INDICE_VALORE);inserire=1;continue;}if(terzoIndice=='A'){INDICE_VALORE=chiudere_SCARTO(INDICE_VALORE);inserire=1;continue;}
        if(terzoIndice=='o'||terzoIndice=='O'){unsigned char riga_chiudere='\n';INDICE_VALORE=terzoIndice=='o'?chiudere_SCARTO(INDICE_VALORE):avvia(INDICE_VALORE);if(Aggiunta_VALORE(&riga_chiudere,1)){if(terzoIndice=='O')INDICE_VALORE--;inserire=1;}continue;}
        if(terzoIndice=='h'){INDICE_VALORE=Indietro(INDICE_VALORE);continue;}if(terzoIndice=='l'){INDICE_VALORE=Avanti_articolo(INDICE_VALORE);continue;}if(terzoIndice=='j'){Verticale(1);continue;}if(terzoIndice=='k'){Verticale(-1);continue;}
        if(terzoIndice=='0'){INDICE_VALORE=avvia(INDICE_VALORE);continue;}if(terzoIndice=='$'){INDICE_VALORE=chiudere_SCARTO(INDICE_VALORE);continue;}if(terzoIndice=='G'){INDICE_VALORE=avvia(durata_VALORE);continue;}
        if(terzoIndice=='g'||terzoIndice=='d'||terzoIndice=='y'||terzoIndice=='Z'){interlinea_parte=terzoIndice;continue;}
        if(terzoIndice=='x'||terzoIndice==1007){if(INDICE_VALORE<durata_VALORE)azzeraByte(INDICE_VALORE,Avanti_articolo(INDICE_VALORE));continue;}
        if(terzoIndice=='p'&&copiare_durata){INDICE_VALORE=chiudere_SCARTO(INDICE_VALORE);if(INDICE_VALORE<durata_VALORE)INDICE_VALORE++;Aggiunta_VALORE(datiCopiati,copiare_durata);continue;}
        if(terzoIndice=='u'&&consenteAnnullamento){for(int indiceOrdinale=0;indiceOrdinale<Editor_capacità;indiceOrdinale++){unsigned char SECONDO_VALORE=testo[indiceOrdinale];testo[indiceOrdinale]=annullare_dati[indiceOrdinale];annullare_dati[indiceOrdinale]=SECONDO_VALORE;}int articolo_CONTA_NUMERI=durata_VALORE;durata_VALORE=annullare_durata;annullare_durata=articolo_CONTA_NUMERI;articolo_CONTA_NUMERI=INDICE_VALORE;INDICE_VALORE=latoSuperiore;latoSuperiore=articolo_CONTA_NUMERI;articolo_CONTA_NUMERI=èStatoModificato;èStatoModificato=annullare_Modifiche;annullare_Modifiche=articolo_CONTA_NUMERI;continue;}
        if(terzoIndice==':'||terzoIndice=='/'){esci_app=prompt(terzoIndice);continue;}if(terzoIndice=='n'){TROVA_Avanti();continue;}
    }
    emettiTesto("\033[0m\033[?25h\033[2J\033[H");allineato();invocaCodiceUtente(16,2,0,0,0,0,0);return 0;
}
