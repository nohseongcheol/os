#include "../Denominazione/NomiDiCollegamentoMacchina.h"
/* Static Java 8 bytecode -> C -> TinyCC ARM64 code, entirely inside EL0.
 * This is not a complete JVM. Unsupported instructions/APIs stop compilation.
 */
#include "invocaRoutine.h"
#include "aggregare.h"
#include "stdio.h"
#include <stdarg.h>
#include <string.h>
#include <stdint.h>
static unsigned char dati[16384];static unsigned durata_VALORE,Regolari_funzione;static int reparto_IT_non_valida;
static unsigned Categorie_elenco[512],primoValore[512],SECONDO_VALORE[512],costante_pool,Regolari_Corso;
static char testo[65536];static unsigned Dimensioni_del_testo;
typedef struct {unsigned configurazione_BITS,Nome,descrittore_dati,istruzione_SEQUENZA,Dimensione,variabiliLocali,memoria_a_pila;} metodo_voce;
static metodo_voce metodiDichiarati[64];static unsigned numeroDiMetodiDichiarati;
static unsigned nome_campo_98daa19b[64],campo_descrittore[64],campo_costante[64],numeroDiCampiDichiarati;
static unsigned INCLUDI_VALORE(unsigned articolo_CONTA_NUMERI){if(Regolari_funzione>durata_VALORE||articolo_CONTA_NUMERI>durata_VALORE-Regolari_funzione){reparto_IT_non_valida=1;return 0;}unsigned dati_funzione=Regolari_funzione;Regolari_funzione+=articolo_CONTA_NUMERI;return dati_funzione;}
static unsigned byte_dati(void){unsigned dati_funzione=INCLUDI_VALORE(1);return reparto_IT_non_valida?0:dati[dati_funzione];}
static unsigned metàDelValore(void){unsigned coordinata_x=byte_dati();return coordinata_x<<8|byte_dati();}
static uint32_t èPieno(void){uint32_t coordinata_x=metàDelValore();return coordinata_x<<16|metàDelValore();}
static int corrispondeAllaCostanteUTF8(unsigned indiceOrdinale,const char*stringa_dati){return indiceOrdinale>0&&indiceOrdinale<costante_pool&&Categorie_elenco[indiceOrdinale]==1&&strlen(stringa_dati)==SECONDO_VALORE[indiceOrdinale]&&!memcmp(dati+primoValore[indiceOrdinale],stringa_dati,SECONDO_VALORE[indiceOrdinale]);}
static int testoDiUguaglianza(unsigned coordinata_x,unsigned Y_coordinata){return coordinata_x>0&&coordinata_x<costante_pool&&Y_coordinata>0&&Y_coordinata<costante_pool&&Categorie_elenco[coordinata_x]==1&&Categorie_elenco[Y_coordinata]==1&&SECONDO_VALORE[coordinata_x]==SECONDO_VALORE[Y_coordinata]&&!memcmp(dati+primoValore[coordinata_x],dati+primoValore[Y_coordinata],SECONDO_VALORE[coordinata_x]);}
static void emettiValore(const char*File_voce,...){if(reparto_IT_non_valida)return;va_list argomento_array;va_start(argomento_array,File_voce);int articolo_CONTA_NUMERI=vsnprintf(testo+Dimensioni_del_testo,sizeof(testo)-Dimensioni_del_testo,File_voce,argomento_array);va_end(argomento_array);if(articolo_CONTA_NUMERI<0||(unsigned)articolo_CONTA_NUMERI>=sizeof(testo)-Dimensioni_del_testo){reparto_IT_non_valida=1;return;}Dimensioni_del_testo+=articolo_CONTA_NUMERI;}
static int descrittore_voce(unsigned identificatore_VALORE,int*risultato){
    if(identificatore_VALORE<1||identificatore_VALORE>=costante_pool||Categorie_elenco[identificatore_VALORE]!=1)return -1;unsigned dati_funzione=primoValore[identificatore_VALORE],chiudere_SCARTO=dati_funzione+SECONDO_VALORE[identificatore_VALORE];if(dati_funzione>=chiudere_SCARTO||dati[dati_funzione++]!='(')return -1;int voce_CONTA_NUMERI=0;
    while(dati_funzione<chiudere_SCARTO&&dati[dati_funzione]!=')'){
        unsigned punto_di_codice=dati[dati_funzione++];while(punto_di_codice=='['&&dati_funzione<chiudere_SCARTO)punto_di_codice=dati[dati_funzione++];
        if(punto_di_codice=='L'){while(dati_funzione<chiudere_SCARTO&&dati[dati_funzione]!=';')dati_funzione++;if(dati_funzione==chiudere_SCARTO)return -1;dati_funzione++;}
        else if(punto_di_codice!='I'&&punto_di_codice!='Z'&&punto_di_codice!='B'&&punto_di_codice!='C'&&punto_di_codice!='S')return -1;
        if(++voce_CONTA_NUMERI>16)return -1;
    }
    if(dati_funzione+1>=chiudere_SCARTO||dati[dati_funzione++]!=')')return -1;*risultato=dati[dati_funzione]=='V'?0:1;
    if(dati[dati_funzione]=='J'||dati[dati_funzione]=='D'||dati[dati_funzione]=='F')return -1;return voce_CONTA_NUMERI;
}
static void attributi(void){unsigned articolo_CONTA_NUMERI=metàDelValore();for(unsigned indiceOrdinale=0;indiceOrdinale<articolo_CONTA_NUMERI&&!reparto_IT_non_valida;indiceOrdinale++){metàDelValore();unsigned Dimensione=èPieno();INCLUDI_VALORE(Dimensione);}}
static int analizzare_input(void){
    if(èPieno()!=0xcafebabe)return -1;unsigned versione_secondaria=metàDelValore(),numero_di_versione=metàDelValore();if(versione_secondaria||numero_di_versione<45||numero_di_versione>52)return -1;
    costante_pool=metàDelValore();if(costante_pool<1||costante_pool>512)return -1;
    for(unsigned indiceOrdinale=1;indiceOrdinale<costante_pool&&!reparto_IT_non_valida;indiceOrdinale++){
        Categorie_elenco[indiceOrdinale]=byte_dati();switch(Categorie_elenco[indiceOrdinale]){
        case 1:SECONDO_VALORE[indiceOrdinale]=metàDelValore();primoValore[indiceOrdinale]=INCLUDI_VALORE(SECONDO_VALORE[indiceOrdinale]);break;case 3:case 4:primoValore[indiceOrdinale]=èPieno();break;
        case 5:case 6:INCLUDI_VALORE(8);if(++indiceOrdinale>=costante_pool)return -1;break;
        case 7:case 8:case 16:primoValore[indiceOrdinale]=metàDelValore();break;
        case 9:case 10:case 11:case 12:case 18:primoValore[indiceOrdinale]=metàDelValore();SECONDO_VALORE[indiceOrdinale]=metàDelValore();break;
        case 15:primoValore[indiceOrdinale]=byte_dati();SECONDO_VALORE[indiceOrdinale]=metàDelValore();break;default:return -1;
        }
    }
    metàDelValore();Regolari_Corso=metàDelValore();metàDelValore();if(Regolari_Corso<1||Regolari_Corso>=costante_pool||Categorie_elenco[Regolari_Corso]!=7||primoValore[Regolari_Corso]<1||primoValore[Regolari_Corso]>=costante_pool||Categorie_elenco[primoValore[Regolari_Corso]]!=1)return -1;unsigned interfacceImplementate=metàDelValore();INCLUDI_VALORE(interfacceImplementate*2);
    numeroDiCampiDichiarati=metàDelValore();if(numeroDiCampiDichiarati>64)return -1;
    for(unsigned indiceOrdinale=0;indiceOrdinale<numeroDiCampiDichiarati&&!reparto_IT_non_valida;indiceOrdinale++){
        unsigned configurazione_BITS=metàDelValore();nome_campo_98daa19b[indiceOrdinale]=metàDelValore();campo_descrittore[indiceOrdinale]=metàDelValore();
        if(!(configurazione_BITS&8))return -1;
        unsigned voce_CONTA_NUMERI=metàDelValore();for(unsigned ordinaleInterno=0;ordinaleInterno<voce_CONTA_NUMERI&&!reparto_IT_non_valida;ordinaleInterno++){
            unsigned Nome=metàDelValore(),Dimensione=èPieno();
            if(corrispondeAllaCostanteUTF8(Nome,"ConstantValue")){if(Dimensione!=2)return -1;campo_costante[indiceOrdinale]=metàDelValore();}
            else INCLUDI_VALORE(Dimensione);
        }
    }
    numeroDiMetodiDichiarati=metàDelValore();if(numeroDiMetodiDichiarati>64)return -1;
    for(unsigned indiceOrdinale=0;indiceOrdinale<numeroDiMetodiDichiarati&&!reparto_IT_non_valida;indiceOrdinale++){
        metodo_voce*gruppo_ridimensionare=metodiDichiarati+indiceOrdinale;gruppo_ridimensionare->configurazione_BITS=metàDelValore();gruppo_ridimensionare->Nome=metàDelValore();gruppo_ridimensionare->descrittore_dati=metàDelValore();unsigned voce_CONTA_NUMERI=metàDelValore();
        for(unsigned ordinaleInterno=0;ordinaleInterno<voce_CONTA_NUMERI&&!reparto_IT_non_valida;ordinaleInterno++){
            unsigned Nome=metàDelValore(),Dimensione=èPieno(),avvia=Regolari_funzione;
            if(Dimensione>durata_VALORE-Regolari_funzione)return -1;
            if(corrispondeAllaCostanteUTF8(Nome,"Code")){
                gruppo_ridimensionare->memoria_a_pila=metàDelValore();gruppo_ridimensionare->variabiliLocali=metàDelValore();gruppo_ridimensionare->Dimensione=èPieno();gruppo_ridimensionare->istruzione_SEQUENZA=INCLUDI_VALORE(gruppo_ridimensionare->Dimensione);
                if(gruppo_ridimensionare->memoria_a_pila>128||gruppo_ridimensionare->variabiliLocali>128||gruppo_ridimensionare->Dimensione>8192||metàDelValore())return -1;attributi();
            }else INCLUDI_VALORE(Dimensione);
            if(Regolari_funzione!=avvia+Dimensione)return -1;
        }
        if(!corrispondeAllaCostanteUTF8(gruppo_ridimensionare->Nome,"<init>")&&(!(gruppo_ridimensionare->configurazione_BITS&8)||(gruppo_ridimensionare->configurazione_BITS&(0x100|0x20))||!gruppo_ridimensionare->Dimensione))return -1;
    }
    attributi();return reparto_IT_non_valida||Regolari_funzione!=durata_VALORE?-1:0;
}
static void costante_VALORE(unsigned identificatore_VALORE){
    if(!identificatore_VALORE||identificatore_VALORE>=costante_pool){reparto_IT_non_valida=1;return;}
    if(Categorie_elenco[identificatore_VALORE]==3)emettiValore("P(%uU);",primoValore[identificatore_VALORE]);
    else if(Categorie_elenco[identificatore_VALORE]==8)emettiValore("P((W)k%u);",identificatore_VALORE);else reparto_IT_non_valida=1;
}
static void invocaRoutine(unsigned identificatore_VALORE,int virtuale_Chiama){
    if(identificatore_VALORE<1||identificatore_VALORE>=costante_pool||(Categorie_elenco[identificatore_VALORE]!=10&&Categorie_elenco[identificatore_VALORE]!=11)||primoValore[identificatore_VALORE]<1||primoValore[identificatore_VALORE]>=costante_pool||Categorie_elenco[primoValore[identificatore_VALORE]]!=7||SECONDO_VALORE[identificatore_VALORE]<1||SECONDO_VALORE[identificatore_VALORE]>=costante_pool||Categorie_elenco[SECONDO_VALORE[identificatore_VALORE]]!=12){reparto_IT_non_valida=1;return;}
    unsigned proprietario_oggetto=primoValore[primoValore[identificatore_VALORE]],Nome=primoValore[SECONDO_VALORE[identificatore_VALORE]],descrittore_dati=SECONDO_VALORE[SECONDO_VALORE[identificatore_VALORE]];int risultato=0,articolo_CONTA_NUMERI=descrittore_voce(descrittore_dati,&risultato);if(articolo_CONTA_NUMERI<0){reparto_IT_non_valida=1;return;}
    for(int indiceOrdinale=articolo_CONTA_NUMERI;indiceOrdinale>0;indiceOrdinale--)emettiValore("x[%d]=Q();",indiceOrdinale-1);if(virtuale_Chiama)emettiValore("Q();");
    if(!virtuale_Chiama&&testoDiUguaglianza(proprietario_oggetto,primoValore[Regolari_Corso])){
        unsigned gruppo_ridimensionare=0;for(;gruppo_ridimensionare<numeroDiMetodiDichiarati;gruppo_ridimensionare++)if(testoDiUguaglianza(Nome,metodiDichiarati[gruppo_ridimensionare].Nome)&&testoDiUguaglianza(descrittore_dati,metodiDichiarati[gruppo_ridimensionare].descrittore_dati))break;
        if(gruppo_ridimensionare==numeroDiMetodiDichiarati||!(metodiDichiarati[gruppo_ridimensionare].configurazione_BITS&8)){reparto_IT_non_valida=1;return;}
        if(risultato)emettiValore("P(");emettiValore("m%u(",gruppo_ridimensionare);for(int indiceOrdinale=0;indiceOrdinale<articolo_CONTA_NUMERI;indiceOrdinale++)emettiValore(indiceOrdinale?",x[%d]":"x[%d]",indiceOrdinale);emettiValore(risultato?"));":" );");return;
    }
    if((virtuale_Chiama&&corrispondeAllaCostanteUTF8(proprietario_oggetto,"java/io/PrintStream")&& (corrispondeAllaCostanteUTF8(Nome,"print")||corrispondeAllaCostanteUTF8(Nome,"println")))||(!virtuale_Chiama&&corrispondeAllaCostanteUTF8(proprietario_oggetto,"Italiano/nativo/uscitaTesto"))){
        if(corrispondeAllaCostanteUTF8(descrittore_dati,"(I)V")&&(corrispondeAllaCostanteUTF8(Nome,"print")||corrispondeAllaCostanteUTF8(Nome,"println")||corrispondeAllaCostanteUTF8(Nome,"scrivere_numero"))){emettiValore("jprint(x[0],1,%d);",corrispondeAllaCostanteUTF8(Nome,"print")?0:1);return;}
        if(corrispondeAllaCostanteUTF8(descrittore_dati,"(Ljava/lang/String;)V")&&(corrispondeAllaCostanteUTF8(Nome,"print")||corrispondeAllaCostanteUTF8(Nome,"println")||corrispondeAllaCostanteUTF8(Nome,"Scrittura")||corrispondeAllaCostanteUTF8(Nome,"scrivere_riga"))){emettiValore("jprint(x[0],0,%d);",corrispondeAllaCostanteUTF8(Nome,"print")||corrispondeAllaCostanteUTF8(Nome,"Scrittura")?0:1);return;}
        if(corrispondeAllaCostanteUTF8(descrittore_dati,"()V")&&corrispondeAllaCostanteUTF8(Nome,"println")){emettiValore("jprint((W)\"\",0,1);");return;}
    }
    if(!virtuale_Chiama&&corrispondeAllaCostanteUTF8(proprietario_oggetto,"Italiano/nativo/file")){
        if(corrispondeAllaCostanteUTF8(Nome,"Scrittura")&&corrispondeAllaCostanteUTF8(descrittore_dati,"(Ljava/lang/String;Ljava/lang/String;)V")){emettiValore("jfwrite(x[0],x[1]);");return;}
        if(corrispondeAllaCostanteUTF8(Nome,"Lettura")&&corrispondeAllaCostanteUTF8(descrittore_dati,"(Ljava/lang/String;)Ljava/lang/String;")){emettiValore("P(jfread(x[0]));");return;}
    }
    reparto_IT_non_valida=1;
}
static void compilare_metodo(unsigned CERCA_INDICE){
    metodo_voce*gruppo_ridimensionare=metodiDichiarati+CERCA_INDICE;if(corrispondeAllaCostanteUTF8(gruppo_ridimensionare->Nome,"<init>"))return;int risultato,articolo_CONTA_NUMERI=descrittore_voce(gruppo_ridimensionare->descrittore_dati,&risultato);if(articolo_CONTA_NUMERI<0){reparto_IT_non_valida=1;return;}
    emettiValore("static W m%u(",CERCA_INDICE);for(int indiceOrdinale=0;indiceOrdinale<articolo_CONTA_NUMERI;indiceOrdinale++)emettiValore(indiceOrdinale?",W a%d":"W a%d",indiceOrdinale);if(!articolo_CONTA_NUMERI)emettiValore("void");
    if((unsigned)articolo_CONTA_NUMERI>gruppo_ridimensionare->variabiliLocali){reparto_IT_non_valida=1;return;}
    emettiValore("){W v[%u]={0},s[128],x[16];int sp=0;W q,r;\n",gruppo_ridimensionare->variabiliLocali?gruppo_ridimensionare->variabiliLocali:1);for(int indiceOrdinale=0;indiceOrdinale<articolo_CONTA_NUMERI;indiceOrdinale++)emettiValore("v[%d]=a%d;",indiceOrdinale,indiceOrdinale);
    unsigned salvataggioEseguito=durata_VALORE;durata_VALORE=gruppo_ridimensionare->istruzione_SEQUENZA+gruppo_ridimensionare->Dimensione;Regolari_funzione=gruppo_ridimensionare->istruzione_SEQUENZA;
    while(Regolari_funzione<durata_VALORE&&!reparto_IT_non_valida){unsigned comando_funzione=Regolari_funzione-gruppo_ridimensionare->istruzione_SEQUENZA,operazione_VALORE=byte_dati();emettiValore("L%u:;",comando_funzione);
        if(operazione_VALORE==0){}
        else if(operazione_VALORE==1)emettiValore("P(0);");
        else if(operazione_VALORE>=2&&operazione_VALORE<=8)emettiValore("P(%uU);",operazione_VALORE-3);
        else if(operazione_VALORE==16){int VALORE=(int8_t)byte_dati();emettiValore("P(%uU);",(unsigned)VALORE);}
        else if(operazione_VALORE==17){int VALORE=(int16_t)metàDelValore();emettiValore("P(%uU);",(unsigned)VALORE);}
        else if(operazione_VALORE==18||operazione_VALORE==19)costante_VALORE(operazione_VALORE==18?byte_dati():metàDelValore());
        else if(operazione_VALORE==21||operazione_VALORE==25){unsigned indiceOrdinale=byte_dati();if(indiceOrdinale>=gruppo_ridimensionare->variabiliLocali)reparto_IT_non_valida=1;emettiValore("P(v[%u]);",indiceOrdinale);}
        else if((operazione_VALORE>=26&&operazione_VALORE<=29)||(operazione_VALORE>=42&&operazione_VALORE<=45)){unsigned indiceOrdinale=operazione_VALORE>=42?operazione_VALORE-42:operazione_VALORE-26;if(indiceOrdinale>=gruppo_ridimensionare->variabiliLocali)reparto_IT_non_valida=1;emettiValore("P(v[%u]);",indiceOrdinale);}
        else if(operazione_VALORE==54||operazione_VALORE==58){unsigned indiceOrdinale=byte_dati();if(indiceOrdinale>=gruppo_ridimensionare->variabiliLocali)reparto_IT_non_valida=1;emettiValore("v[%u]=Q();",indiceOrdinale);}
        else if((operazione_VALORE>=59&&operazione_VALORE<=62)||(operazione_VALORE>=75&&operazione_VALORE<=78)){unsigned indiceOrdinale=operazione_VALORE>=75?operazione_VALORE-75:operazione_VALORE-59;if(indiceOrdinale>=gruppo_ridimensionare->variabiliLocali)reparto_IT_non_valida=1;emettiValore("v[%u]=Q();",indiceOrdinale);}
        else if(operazione_VALORE==46||operazione_VALORE==50||operazione_VALORE==51||operazione_VALORE==52||operazione_VALORE==53)emettiValore("q=Q();r=Q();P(*jindex(r,(int)q));");
        else if(operazione_VALORE==79||operazione_VALORE==83||operazione_VALORE==84||operazione_VALORE==85||operazione_VALORE==86)emettiValore("q=Q();r=Q();*jindex(Q(),(int)r)=%s;",operazione_VALORE==84?"(unsigned)(signed char)q":operazione_VALORE==85?"(unsigned short)q":operazione_VALORE==86?"(unsigned)(short)q":"q");
        else if(operazione_VALORE==87)emettiValore("Q();");
        else if(operazione_VALORE==89)emettiValore("q=Q();P(q);P(q);");
        else if(operazione_VALORE==90)emettiValore("q=Q();r=Q();P(q);P(r);P(q);");
        else if(operazione_VALORE==95)emettiValore("q=Q();r=Q();P(q);P(r);");
        else if(operazione_VALORE==96||operazione_VALORE==100||operazione_VALORE==104||operazione_VALORE==120||operazione_VALORE==124||operazione_VALORE==126||operazione_VALORE==128||operazione_VALORE==130){const char*Codifica_VALORE=operazione_VALORE==96?"+":operazione_VALORE==100?"-":operazione_VALORE==104?"*":operazione_VALORE==120?"<<":operazione_VALORE==124?">>":operazione_VALORE==126?"&":operazione_VALORE==128?"|":"^";emettiValore("q=Q();r=Q();P((unsigned)r%s(unsigned)q%s);",Codifica_VALORE,operazione_VALORE==120||operazione_VALORE==124?"%32":"");}
        else if(operazione_VALORE==108||operazione_VALORE==112)emettiValore("q=Q();r=Q();P((unsigned)jdivide((int)r,(int)q,%d));",operazione_VALORE==112);
        else if(operazione_VALORE==116)emettiValore("P(0U-(unsigned)Q());");
        else if(operazione_VALORE==122)emettiValore("q=Q();r=Q();P((unsigned)((int)r>>((unsigned)q&31)));");
        else if(operazione_VALORE==132){unsigned indiceOrdinale=byte_dati();int differenza=(int8_t)byte_dati();if(indiceOrdinale>=gruppo_ridimensionare->variabiliLocali)reparto_IT_non_valida=1;emettiValore("v[%u]=(unsigned)v[%u]+%uU;",indiceOrdinale,indiceOrdinale,(unsigned)differenza);}
        else if(operazione_VALORE>=145&&operazione_VALORE<=147)emettiValore("P((unsigned)(%s)Q());",operazione_VALORE==145?"signed char":operazione_VALORE==146?"unsigned short":"short");
        else if(operazione_VALORE>=153&&operazione_VALORE<=166){int target=(int)comando_funzione+(int16_t)metàDelValore();const char*Confronto_VALORE[]={"==","!=","<",">=",">","<="};if(target<0||target>=(int)gruppo_ridimensionare->Dimensione){reparto_IT_non_valida=1;break;}if(operazione_VALORE<159)emettiValore("if((int)Q()%s0)goto L%d;",Confronto_VALORE[operazione_VALORE-153],target);else if(operazione_VALORE<165)emettiValore("q=Q();r=Q();if((int)r%s(int)q)goto L%d;",Confronto_VALORE[operazione_VALORE-159],target);else emettiValore("q=Q();r=Q();if(r%sq)goto L%d;",operazione_VALORE==165?"==":"!=",target);}
        else if(operazione_VALORE==167){int target=(int)comando_funzione+(int16_t)metàDelValore();if(target<0||target>=(int)gruppo_ridimensionare->Dimensione)reparto_IT_non_valida=1;emettiValore("goto L%d;",target);}
        else if(operazione_VALORE==172||operazione_VALORE==176)emettiValore("return Q();");else if(operazione_VALORE==177)emettiValore("return 0;");
        else if(operazione_VALORE==178||operazione_VALORE==179){unsigned identificatore_VALORE=metàDelValore();if(identificatore_VALORE<1||identificatore_VALORE>=costante_pool||Categorie_elenco[identificatore_VALORE]!=9||primoValore[identificatore_VALORE]>=costante_pool||SECONDO_VALORE[identificatore_VALORE]>=costante_pool||Categorie_elenco[primoValore[identificatore_VALORE]]!=7||Categorie_elenco[SECONDO_VALORE[identificatore_VALORE]]!=12){reparto_IT_non_valida=1;break;}unsigned proprietario_oggetto=primoValore[primoValore[identificatore_VALORE]],Nome=primoValore[SECONDO_VALORE[identificatore_VALORE]],descrittore_dati=SECONDO_VALORE[SECONDO_VALORE[identificatore_VALORE]];
            if(operazione_VALORE==178&&corrispondeAllaCostanteUTF8(proprietario_oggetto,"java/lang/System")&&corrispondeAllaCostanteUTF8(Nome,"out")&&corrispondeAllaCostanteUTF8(descrittore_dati,"Ljava/io/PrintStream;"))emettiValore("P(1);");
            else {unsigned File_voce=0;while(File_voce<numeroDiCampiDichiarati&&(!testoDiUguaglianza(Nome,nome_campo_98daa19b[File_voce])||!testoDiUguaglianza(descrittore_dati,campo_descrittore[File_voce])))File_voce++;if(!testoDiUguaglianza(proprietario_oggetto,primoValore[Regolari_Corso])||File_voce==numeroDiCampiDichiarati){reparto_IT_non_valida=1;break;}emettiValore(operazione_VALORE==178?"P(fields[%u]);":"fields[%u]=Q();",File_voce);}}
        else if(operazione_VALORE==182||operazione_VALORE==184)invocaRoutine(metàDelValore(),operazione_VALORE==182);
        else if(operazione_VALORE==188){unsigned TIPO_area=byte_dati();if(TIPO_area!=4&&TIPO_area!=5&&TIPO_area!=8&&TIPO_area!=9&&TIPO_area!=10)reparto_IT_non_valida=1;emettiValore("P(jarray((int)Q()));");}
        else if(operazione_VALORE==190)emettiValore("P(jlength(Q()));");
        else if(operazione_VALORE==198||operazione_VALORE==199){int target=(int)comando_funzione+(int16_t)metàDelValore();if(target<0||target>=(int)gruppo_ridimensionare->Dimensione)reparto_IT_non_valida=1;emettiValore("if(Q()%s0)goto L%d;",operazione_VALORE==198?"==":"!=",target);}
        else reparto_IT_non_valida=1;
        if(reparto_IT_non_valida)printf("jaot: method %u bytecode %u at %u unsupported or malformed\n",CERCA_INDICE,operazione_VALORE,comando_funzione);
        emettiValore("\n");
    }
    durata_VALORE=salvataggioEseguito;emettiValore("jfail();return 0;}\n");
}
static unsigned stringa_unità(unsigned *dati_funzione,unsigned chiudere_SCARTO){
    if(*dati_funzione>=chiudere_SCARTO){reparto_IT_non_valida=1;return 0;}unsigned punto_di_codice=dati[(*dati_funzione)++];
    if(punto_di_codice<128)return punto_di_codice;
    unsigned articolo_CONTA_NUMERI=punto_di_codice>=0xc0&&punto_di_codice<=0xdf?1:punto_di_codice>=0xe0&&punto_di_codice<=0xef?2:3;
    if(articolo_CONTA_NUMERI==3||articolo_CONTA_NUMERI>chiudere_SCARTO-*dati_funzione){reparto_IT_non_valida=1;return 0;}unsigned VALORE=punto_di_codice&((1u<<(6-articolo_CONTA_NUMERI))-1);
    for(unsigned indiceOrdinale=0;indiceOrdinale<articolo_CONTA_NUMERI;indiceOrdinale++){unsigned Avanti_articolo=dati[(*dati_funzione)++];if((Avanti_articolo&0xc0)!=0x80)reparto_IT_non_valida=1;VALORE=VALORE<<6|(Avanti_articolo&63);}
    if((articolo_CONTA_NUMERI==1&&VALORE<128&&VALORE!=0)||(articolo_CONTA_NUMERI==2&&VALORE<2048))reparto_IT_non_valida=1;return VALORE;
}
static void stringa_costante(unsigned identificatore_VALORE){
    unsigned valoreSenzaSegno=primoValore[identificatore_VALORE];if(valoreSenzaSegno<1||valoreSenzaSegno>=costante_pool||Categorie_elenco[valoreSenzaSegno]!=1){reparto_IT_non_valida=1;return;}emettiValore("static const unsigned char k%u[]={",identificatore_VALORE);
    unsigned dati_funzione=primoValore[valoreSenzaSegno],chiudere_SCARTO=dati_funzione+SECONDO_VALORE[valoreSenzaSegno];
    while(dati_funzione<chiudere_SCARTO&&!reparto_IT_non_valida){unsigned punto_di_codice=stringa_unità(&dati_funzione,chiudere_SCARTO);
        if(punto_di_codice>=0xd800&&punto_di_codice<=0xdbff){unsigned parteBassa=stringa_unità(&dati_funzione,chiudere_SCARTO);if(parteBassa<0xdc00||parteBassa>0xdfff){reparto_IT_non_valida=1;break;}punto_di_codice=0x10000+((punto_di_codice-0xd800)<<10)+parteBassa-0xdc00;}
        else if(punto_di_codice>=0xdc00&&punto_di_codice<=0xdfff){reparto_IT_non_valida=1;break;}
        if(!punto_di_codice){printf("jaot: embedded NUL string needs JVM mode\n");reparto_IT_non_valida=1;break;}
        if(punto_di_codice<128)emettiValore("%u,",punto_di_codice);
        else{unsigned articolo_CONTA_NUMERI=punto_di_codice<2048?2:punto_di_codice<65536?3:4;emettiValore("%u,",(articolo_CONTA_NUMERI==2?0xc0:articolo_CONTA_NUMERI==3?0xe0:0xf0)|(punto_di_codice>>(6*(articolo_CONTA_NUMERI-1))));for(unsigned indiceOrdinale=articolo_CONTA_NUMERI-1;indiceOrdinale;indiceOrdinale--)emettiValore("%u,",0x80|((punto_di_codice>>(6*(indiceOrdinale-1)))&63));}
    }emettiValore("0};\n");
}
const char *sorgentePerLaCompilazioneAnticipataJava(const char*Nome){
    size_t articolo_CONTA_NUMERI=strlen(Nome);
    if(articolo_CONTA_NUMERI>4&&!strcmp(Nome+articolo_CONTA_NUMERI-4,".jar")){
        if(apriPacchettoJar(Nome)<0){printf("jaot: invalid JAR/Main-Class\n");return 0;}char percorso[256];const char*voce_metodo=classePrincipaleDelPacchetto();articolo_CONTA_NUMERI=strlen(voce_metodo);if(articolo_CONTA_NUMERI+6>=sizeof(percorso))return 0;
        for(unsigned indiceOrdinale=0;indiceOrdinale<articolo_CONTA_NUMERI;indiceOrdinale++)percorso[indiceOrdinale]=voce_metodo[indiceOrdinale]=='.'?'/':voce_metodo[indiceOrdinale];strcpy(percorso+articolo_CONTA_NUMERI,".class");int voce_CONTA_NUMERI=leggiPacchettoJar(percorso,dati,sizeof(dati));if(voce_CONTA_NUMERI<0)return 0;durata_VALORE=voce_CONTA_NUMERI;
    }else{intptr_t handle_di_file=invocaCodiceUtente(3,(uintptr_t)Nome,0,0,0,0,0);if(handle_di_file<0)return 0;intptr_t voce_CONTA_NUMERI=invocaCodiceUtente(9,handle_di_file,0,0,0,0,0);if(voce_CONTA_NUMERI<0||voce_CONTA_NUMERI>sizeof(dati)){invocaCodiceUtente(4,handle_di_file,0,0,0,0,0);return 0;}intptr_t RICEV_SCAD_CONTA_NUMERI=invocaCodiceUtente(2,handle_di_file,(uintptr_t)dati,voce_CONTA_NUMERI,0,0,0);invocaCodiceUtente(4,handle_di_file,0,0,0,0,0);if(RICEV_SCAD_CONTA_NUMERI!=voce_CONTA_NUMERI)return 0;durata_VALORE=voce_CONTA_NUMERI;}
    if(analizzare_input()<0){printf("jaot: requires static Java 8 int/reference subset without exceptions\n");return 0;}
    emettiValore("typedef unsigned long W; extern void jfail(void);extern void jpush(W*,int*,W);extern W jpop(W*,int*);extern W jarray(int);extern W*jindex(W,int);extern int jlength(W),jdivide(int,int,int);extern void jprint(W,int,int);extern W jfread(W),jfwrite(W,W);static W fields[64];\n#define P(x) jpush(s,&sp,(W)(x))\n#define Q() jpop(s,&sp)\n");
    for(unsigned indiceOrdinale=1;indiceOrdinale<costante_pool&&!reparto_IT_non_valida;indiceOrdinale++)if(Categorie_elenco[indiceOrdinale]==8)stringa_costante(indiceOrdinale);
    if(reparto_IT_non_valida)return 0;
    int punto_di_ingresso=-1,valoreIniziale=-1;
    for(unsigned indiceOrdinale=0;indiceOrdinale<numeroDiMetodiDichiarati;indiceOrdinale++)if(!corrispondeAllaCostanteUTF8(metodiDichiarati[indiceOrdinale].Nome,"<init>")){
        int risultato,voce_CONTA_NUMERI=descrittore_voce(metodiDichiarati[indiceOrdinale].descrittore_dati,&risultato);if(voce_CONTA_NUMERI<0)return 0;emettiValore("static W m%u(",indiceOrdinale);for(int ordinaleInterno=0;ordinaleInterno<voce_CONTA_NUMERI;ordinaleInterno++)emettiValore(ordinaleInterno?",W":"W");if(!voce_CONTA_NUMERI)emettiValore("void");emettiValore(");\n");
        if(corrispondeAllaCostanteUTF8(metodiDichiarati[indiceOrdinale].Nome,"main")&&corrispondeAllaCostanteUTF8(metodiDichiarati[indiceOrdinale].descrittore_dati,"([Ljava/lang/String;)V")&&(metodiDichiarati[indiceOrdinale].configurazione_BITS&9)==9)punto_di_ingresso=indiceOrdinale;
        if(corrispondeAllaCostanteUTF8(metodiDichiarati[indiceOrdinale].Nome,"<clinit>"))valoreIniziale=indiceOrdinale;
    }
    if(punto_di_ingresso<0)return 0;for(unsigned indiceOrdinale=0;indiceOrdinale<numeroDiMetodiDichiarati&&!reparto_IT_non_valida;indiceOrdinale++)compilare_metodo(indiceOrdinale);
    emettiValore("int main(int argc,char**argv){W a[9]={0};a[0]=argc>0?argc-1:0;for(int i=1;i<argc&&i<9;i++)a[i]=(W)argv[i];");
    for(unsigned indiceOrdinale=0;indiceOrdinale<numeroDiCampiDichiarati;indiceOrdinale++)if(campo_costante[indiceOrdinale]){
        unsigned punto_di_codice=campo_costante[indiceOrdinale];if(punto_di_codice>=costante_pool)return 0;
        if(Categorie_elenco[punto_di_codice]==3)emettiValore("fields[%u]=%uU;",indiceOrdinale,primoValore[punto_di_codice]);else if(Categorie_elenco[punto_di_codice]==8)emettiValore("fields[%u]=(W)k%u;",indiceOrdinale,punto_di_codice);else return 0;
    }
    if(valoreIniziale>=0)emettiValore("m%d();",valoreIniziale);emettiValore("m%d((W)a);return 0;}\n",punto_di_ingresso);
    return reparto_IT_non_valida?0:testo;
}

extern __typeof__(sorgentePerLaCompilazioneAnticipataJava) jaot_source __attribute__((alias("sorgentePerLaCompilazioneAnticipataJava")));
