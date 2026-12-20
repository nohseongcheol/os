#include "../naamgeving/koppelnamenVanMachinecode.h"
/* Static Java 8 bytecode -> C -> TinyCC ARM64 code, entirely inside EL0.
 * This is not a complete JVM. Unsupported instructions/APIs stop compilation.
 */
#include "roepAan.h"
#include "bundel.h"
#include "stdio.h"
#include <stdarg.h>
#include <string.h>
#include <stdint.h>
static unsigned char gegevens[16384];static unsigned tijdsduur_WAARDE,actueel_functie;static int informatie_nietig;
static unsigned Labels_Lijst[512],eersteWaarde[512],SECONDE_WAARDE[512],constante_pool,actueel_les;
static char tekst[65536];static unsigned Tekengrootte;
typedef struct {unsigned configuratie_BITS,Naam,descriptorgegevens,instructie_REEKS,Grootte,lokaleVariabelen,stapelgeheugen;} methode_invoer;
static methode_invoer gedeclareerdeMethoden[64];static unsigned aantalGedeclareerdeMethoden;
static unsigned veldnaam[64],velddescriptor[64],veld_constante[64],aantalGedeclareerdeVelden;
static unsigned NEMEN_WAARDE(unsigned item_AANTAL){if(actueel_functie>tijdsduur_WAARDE||item_AANTAL>tijdsduur_WAARDE-actueel_functie){informatie_nietig=1;return 0;}unsigned gegevens_functie=actueel_functie;actueel_functie+=item_AANTAL;return gegevens_functie;}
static unsigned byte_gegevens(void){unsigned gegevens_functie=NEMEN_WAARDE(1);return informatie_nietig?0:gegevens[gegevens_functie];}
static unsigned halveWaarde(void){unsigned x_coördinaat=byte_gegevens();return x_coördinaat<<8|byte_gegevens();}
static uint32_t isVol(void){uint32_t x_coördinaat=halveWaarde();return x_coördinaat<<16|halveWaarde();}
static int komtUTF8ConstanteOvereen(unsigned rangindex,const char*tekenreeks_gegevens){return rangindex>0&&rangindex<constante_pool&&Labels_Lijst[rangindex]==1&&strlen(tekenreeks_gegevens)==SECONDE_WAARDE[rangindex]&&!memcmp(gegevens+eersteWaarde[rangindex],tekenreeks_gegevens,SECONDE_WAARDE[rangindex]);}
static int gelijkeTekst(unsigned x_coördinaat,unsigned Y_coördinaat){return x_coördinaat>0&&x_coördinaat<constante_pool&&Y_coördinaat>0&&Y_coördinaat<constante_pool&&Labels_Lijst[x_coördinaat]==1&&Labels_Lijst[Y_coördinaat]==1&&SECONDE_WAARDE[x_coördinaat]==SECONDE_WAARDE[Y_coördinaat]&&!memcmp(gegevens+eersteWaarde[x_coördinaat],gegevens+eersteWaarde[Y_coördinaat],SECONDE_WAARDE[x_coördinaat]);}
static void geefWaardeUit(const char*Bestand_invoer,...){if(informatie_nietig)return;va_list argument_MATRIX;va_start(argument_MATRIX,Bestand_invoer);int item_AANTAL=vsnprintf(tekst+Tekengrootte,sizeof(tekst)-Tekengrootte,Bestand_invoer,argument_MATRIX);va_end(argument_MATRIX);if(item_AANTAL<0||(unsigned)item_AANTAL>=sizeof(tekst)-Tekengrootte){informatie_nietig=1;return;}Tekengrootte+=item_AANTAL;}
static int descriptorvermelding(unsigned id_WAARDE,int*resultaat){
    if(id_WAARDE<1||id_WAARDE>=constante_pool||Labels_Lijst[id_WAARDE]!=1)return -1;unsigned gegevens_functie=eersteWaarde[id_WAARDE],beëindigen_VERSCHUIVING=gegevens_functie+SECONDE_WAARDE[id_WAARDE];if(gegevens_functie>=beëindigen_VERSCHUIVING||gegevens[gegevens_functie++]!='(')return -1;int invoer_AANTAL_8f7753a1=0;
    while(gegevens_functie<beëindigen_VERSCHUIVING&&gegevens[gegevens_functie]!=')'){
        unsigned codepoint=gegevens[gegevens_functie++];while(codepoint=='['&&gegevens_functie<beëindigen_VERSCHUIVING)codepoint=gegevens[gegevens_functie++];
        if(codepoint=='L'){while(gegevens_functie<beëindigen_VERSCHUIVING&&gegevens[gegevens_functie]!=';')gegevens_functie++;if(gegevens_functie==beëindigen_VERSCHUIVING)return -1;gegevens_functie++;}
        else if(codepoint!='I'&&codepoint!='Z'&&codepoint!='B'&&codepoint!='C'&&codepoint!='S')return -1;
        if(++invoer_AANTAL_8f7753a1>16)return -1;
    }
    if(gegevens_functie+1>=beëindigen_VERSCHUIVING||gegevens[gegevens_functie++]!=')')return -1;*resultaat=gegevens[gegevens_functie]=='V'?0:1;
    if(gegevens[gegevens_functie]=='J'||gegevens[gegevens_functie]=='D'||gegevens[gegevens_functie]=='F')return -1;return invoer_AANTAL_8f7753a1;
}
static void attributen(void){unsigned item_AANTAL=halveWaarde();for(unsigned rangindex=0;rangindex<item_AANTAL&&!informatie_nietig;rangindex++){halveWaarde();unsigned Grootte=isVol();NEMEN_WAARDE(Grootte);}}
static int parseren_invoer(void){
    if(isVol()!=0xcafebabe)return -1;unsigned secundaire_versie=halveWaarde(),versienummer=halveWaarde();if(secundaire_versie||versienummer<45||versienummer>52)return -1;
    constante_pool=halveWaarde();if(constante_pool<1||constante_pool>512)return -1;
    for(unsigned rangindex=1;rangindex<constante_pool&&!informatie_nietig;rangindex++){
        Labels_Lijst[rangindex]=byte_gegevens();switch(Labels_Lijst[rangindex]){
        case 1:SECONDE_WAARDE[rangindex]=halveWaarde();eersteWaarde[rangindex]=NEMEN_WAARDE(SECONDE_WAARDE[rangindex]);break;case 3:case 4:eersteWaarde[rangindex]=isVol();break;
        case 5:case 6:NEMEN_WAARDE(8);if(++rangindex>=constante_pool)return -1;break;
        case 7:case 8:case 16:eersteWaarde[rangindex]=halveWaarde();break;
        case 9:case 10:case 11:case 12:case 18:eersteWaarde[rangindex]=halveWaarde();SECONDE_WAARDE[rangindex]=halveWaarde();break;
        case 15:eersteWaarde[rangindex]=byte_gegevens();SECONDE_WAARDE[rangindex]=halveWaarde();break;default:return -1;
        }
    }
    halveWaarde();actueel_les=halveWaarde();halveWaarde();if(actueel_les<1||actueel_les>=constante_pool||Labels_Lijst[actueel_les]!=7||eersteWaarde[actueel_les]<1||eersteWaarde[actueel_les]>=constante_pool||Labels_Lijst[eersteWaarde[actueel_les]]!=1)return -1;unsigned interfaces=halveWaarde();NEMEN_WAARDE(interfaces*2);
    aantalGedeclareerdeVelden=halveWaarde();if(aantalGedeclareerdeVelden>64)return -1;
    for(unsigned rangindex=0;rangindex<aantalGedeclareerdeVelden&&!informatie_nietig;rangindex++){
        unsigned configuratie_BITS=halveWaarde();veldnaam[rangindex]=halveWaarde();velddescriptor[rangindex]=halveWaarde();
        if(!(configuratie_BITS&8))return -1;
        unsigned invoer_AANTAL_8f7753a1=halveWaarde();for(unsigned internVolgnummer=0;internVolgnummer<invoer_AANTAL_8f7753a1&&!informatie_nietig;internVolgnummer++){
            unsigned Naam=halveWaarde(),Grootte=isVol();
            if(komtUTF8ConstanteOvereen(Naam,"ConstantValue")){if(Grootte!=2)return -1;veld_constante[rangindex]=halveWaarde();}
            else NEMEN_WAARDE(Grootte);
        }
    }
    aantalGedeclareerdeMethoden=halveWaarde();if(aantalGedeclareerdeMethoden>64)return -1;
    for(unsigned rangindex=0;rangindex<aantalGedeclareerdeMethoden&&!informatie_nietig;rangindex++){
        methode_invoer*Groep_formaat_wijzigen=gedeclareerdeMethoden+rangindex;Groep_formaat_wijzigen->configuratie_BITS=halveWaarde();Groep_formaat_wijzigen->Naam=halveWaarde();Groep_formaat_wijzigen->descriptorgegevens=halveWaarde();unsigned invoer_AANTAL_8f7753a1=halveWaarde();
        for(unsigned internVolgnummer=0;internVolgnummer<invoer_AANTAL_8f7753a1&&!informatie_nietig;internVolgnummer++){
            unsigned Naam=halveWaarde(),Grootte=isVol(),starten=actueel_functie;
            if(Grootte>tijdsduur_WAARDE-actueel_functie)return -1;
            if(komtUTF8ConstanteOvereen(Naam,"Code")){
                Groep_formaat_wijzigen->stapelgeheugen=halveWaarde();Groep_formaat_wijzigen->lokaleVariabelen=halveWaarde();Groep_formaat_wijzigen->Grootte=isVol();Groep_formaat_wijzigen->instructie_REEKS=NEMEN_WAARDE(Groep_formaat_wijzigen->Grootte);
                if(Groep_formaat_wijzigen->stapelgeheugen>128||Groep_formaat_wijzigen->lokaleVariabelen>128||Groep_formaat_wijzigen->Grootte>8192||halveWaarde())return -1;attributen();
            }else NEMEN_WAARDE(Grootte);
            if(actueel_functie!=starten+Grootte)return -1;
        }
        if(!komtUTF8ConstanteOvereen(Groep_formaat_wijzigen->Naam,"<init>")&&(!(Groep_formaat_wijzigen->configuratie_BITS&8)||(Groep_formaat_wijzigen->configuratie_BITS&(0x100|0x20))||!Groep_formaat_wijzigen->Grootte))return -1;
    }
    attributen();return informatie_nietig||actueel_functie!=tijdsduur_WAARDE?-1:0;
}
static void constante_WAARDE(unsigned id_WAARDE){
    if(!id_WAARDE||id_WAARDE>=constante_pool){informatie_nietig=1;return;}
    if(Labels_Lijst[id_WAARDE]==3)geefWaardeUit("P(%uU);",eersteWaarde[id_WAARDE]);
    else if(Labels_Lijst[id_WAARDE]==8)geefWaardeUit("P((W)k%u);",id_WAARDE);else informatie_nietig=1;
}
static void roepAan(unsigned id_WAARDE,int virtueel_Bellen){
    if(id_WAARDE<1||id_WAARDE>=constante_pool||(Labels_Lijst[id_WAARDE]!=10&&Labels_Lijst[id_WAARDE]!=11)||eersteWaarde[id_WAARDE]<1||eersteWaarde[id_WAARDE]>=constante_pool||Labels_Lijst[eersteWaarde[id_WAARDE]]!=7||SECONDE_WAARDE[id_WAARDE]<1||SECONDE_WAARDE[id_WAARDE]>=constante_pool||Labels_Lijst[SECONDE_WAARDE[id_WAARDE]]!=12){informatie_nietig=1;return;}
    unsigned eigenaar_object=eersteWaarde[eersteWaarde[id_WAARDE]],Naam=eersteWaarde[SECONDE_WAARDE[id_WAARDE]],descriptorgegevens=SECONDE_WAARDE[SECONDE_WAARDE[id_WAARDE]];int resultaat=0,item_AANTAL=descriptorvermelding(descriptorgegevens,&resultaat);if(item_AANTAL<0){informatie_nietig=1;return;}
    for(int rangindex=item_AANTAL;rangindex>0;rangindex--)geefWaardeUit("x[%d]=Q();",rangindex-1);if(virtueel_Bellen)geefWaardeUit("Q();");
    if(!virtueel_Bellen&&gelijkeTekst(eigenaar_object,eersteWaarde[actueel_les])){
        unsigned Groep_formaat_wijzigen=0;for(;Groep_formaat_wijzigen<aantalGedeclareerdeMethoden;Groep_formaat_wijzigen++)if(gelijkeTekst(Naam,gedeclareerdeMethoden[Groep_formaat_wijzigen].Naam)&&gelijkeTekst(descriptorgegevens,gedeclareerdeMethoden[Groep_formaat_wijzigen].descriptorgegevens))break;
        if(Groep_formaat_wijzigen==aantalGedeclareerdeMethoden||!(gedeclareerdeMethoden[Groep_formaat_wijzigen].configuratie_BITS&8)){informatie_nietig=1;return;}
        if(resultaat)geefWaardeUit("P(");geefWaardeUit("m%u(",Groep_formaat_wijzigen);for(int rangindex=0;rangindex<item_AANTAL;rangindex++)geefWaardeUit(rangindex?",x[%d]":"x[%d]",rangindex);geefWaardeUit(resultaat?"));":" );");return;
    }
    if((virtueel_Bellen&&komtUTF8ConstanteOvereen(eigenaar_object,"java/io/PrintStream")&& (komtUTF8ConstanteOvereen(Naam,"print")||komtUTF8ConstanteOvereen(Naam,"println")))||(!virtueel_Bellen&&komtUTF8ConstanteOvereen(eigenaar_object,"Nederlands/Eigen/tekstuitvoer"))){
        if(komtUTF8ConstanteOvereen(descriptorgegevens,"(I)V")&&(komtUTF8ConstanteOvereen(Naam,"print")||komtUTF8ConstanteOvereen(Naam,"println")||komtUTF8ConstanteOvereen(Naam,"schrijven_nummer"))){geefWaardeUit("jprint(x[0],1,%d);",komtUTF8ConstanteOvereen(Naam,"print")?0:1);return;}
        if(komtUTF8ConstanteOvereen(descriptorgegevens,"(Ljava/lang/String;)V")&&(komtUTF8ConstanteOvereen(Naam,"print")||komtUTF8ConstanteOvereen(Naam,"println")||komtUTF8ConstanteOvereen(Naam,"Schrijven")||komtUTF8ConstanteOvereen(Naam,"schrijven_lijn"))){geefWaardeUit("jprint(x[0],0,%d);",komtUTF8ConstanteOvereen(Naam,"print")||komtUTF8ConstanteOvereen(Naam,"Schrijven")?0:1);return;}
        if(komtUTF8ConstanteOvereen(descriptorgegevens,"()V")&&komtUTF8ConstanteOvereen(Naam,"println")){geefWaardeUit("jprint((W)\"\",0,1);");return;}
    }
    if(!virtueel_Bellen&&komtUTF8ConstanteOvereen(eigenaar_object,"Nederlands/Eigen/bestand")){
        if(komtUTF8ConstanteOvereen(Naam,"Schrijven")&&komtUTF8ConstanteOvereen(descriptorgegevens,"(Ljava/lang/String;Ljava/lang/String;)V")){geefWaardeUit("jfwrite(x[0],x[1]);");return;}
        if(komtUTF8ConstanteOvereen(Naam,"Lezen")&&komtUTF8ConstanteOvereen(descriptorgegevens,"(Ljava/lang/String;)Ljava/lang/String;")){geefWaardeUit("P(jfread(x[0]));");return;}
    }
    informatie_nietig=1;
}
static void compileren_methode(unsigned ZOEKEN_INDEX){
    methode_invoer*Groep_formaat_wijzigen=gedeclareerdeMethoden+ZOEKEN_INDEX;if(komtUTF8ConstanteOvereen(Groep_formaat_wijzigen->Naam,"<init>"))return;int resultaat,item_AANTAL=descriptorvermelding(Groep_formaat_wijzigen->descriptorgegevens,&resultaat);if(item_AANTAL<0){informatie_nietig=1;return;}
    geefWaardeUit("static W m%u(",ZOEKEN_INDEX);for(int rangindex=0;rangindex<item_AANTAL;rangindex++)geefWaardeUit(rangindex?",W a%d":"W a%d",rangindex);if(!item_AANTAL)geefWaardeUit("void");
    if((unsigned)item_AANTAL>Groep_formaat_wijzigen->lokaleVariabelen){informatie_nietig=1;return;}
    geefWaardeUit("){W v[%u]={0},s[128],x[16];int sp=0;W q,r;\n",Groep_formaat_wijzigen->lokaleVariabelen?Groep_formaat_wijzigen->lokaleVariabelen:1);for(int rangindex=0;rangindex<item_AANTAL;rangindex++)geefWaardeUit("v[%d]=a%d;",rangindex,rangindex);
    unsigned opgeslagen=tijdsduur_WAARDE;tijdsduur_WAARDE=Groep_formaat_wijzigen->instructie_REEKS+Groep_formaat_wijzigen->Grootte;actueel_functie=Groep_formaat_wijzigen->instructie_REEKS;
    while(actueel_functie<tijdsduur_WAARDE&&!informatie_nietig){unsigned opdracht_functie=actueel_functie-Groep_formaat_wijzigen->instructie_REEKS,operatie_WAARDE=byte_gegevens();geefWaardeUit("L%u:;",opdracht_functie);
        if(operatie_WAARDE==0){}
        else if(operatie_WAARDE==1)geefWaardeUit("P(0);");
        else if(operatie_WAARDE>=2&&operatie_WAARDE<=8)geefWaardeUit("P(%uU);",operatie_WAARDE-3);
        else if(operatie_WAARDE==16){int WAARDE=(int8_t)byte_gegevens();geefWaardeUit("P(%uU);",(unsigned)WAARDE);}
        else if(operatie_WAARDE==17){int WAARDE=(int16_t)halveWaarde();geefWaardeUit("P(%uU);",(unsigned)WAARDE);}
        else if(operatie_WAARDE==18||operatie_WAARDE==19)constante_WAARDE(operatie_WAARDE==18?byte_gegevens():halveWaarde());
        else if(operatie_WAARDE==21||operatie_WAARDE==25){unsigned rangindex=byte_gegevens();if(rangindex>=Groep_formaat_wijzigen->lokaleVariabelen)informatie_nietig=1;geefWaardeUit("P(v[%u]);",rangindex);}
        else if((operatie_WAARDE>=26&&operatie_WAARDE<=29)||(operatie_WAARDE>=42&&operatie_WAARDE<=45)){unsigned rangindex=operatie_WAARDE>=42?operatie_WAARDE-42:operatie_WAARDE-26;if(rangindex>=Groep_formaat_wijzigen->lokaleVariabelen)informatie_nietig=1;geefWaardeUit("P(v[%u]);",rangindex);}
        else if(operatie_WAARDE==54||operatie_WAARDE==58){unsigned rangindex=byte_gegevens();if(rangindex>=Groep_formaat_wijzigen->lokaleVariabelen)informatie_nietig=1;geefWaardeUit("v[%u]=Q();",rangindex);}
        else if((operatie_WAARDE>=59&&operatie_WAARDE<=62)||(operatie_WAARDE>=75&&operatie_WAARDE<=78)){unsigned rangindex=operatie_WAARDE>=75?operatie_WAARDE-75:operatie_WAARDE-59;if(rangindex>=Groep_formaat_wijzigen->lokaleVariabelen)informatie_nietig=1;geefWaardeUit("v[%u]=Q();",rangindex);}
        else if(operatie_WAARDE==46||operatie_WAARDE==50||operatie_WAARDE==51||operatie_WAARDE==52||operatie_WAARDE==53)geefWaardeUit("q=Q();r=Q();P(*jindex(r,(int)q));");
        else if(operatie_WAARDE==79||operatie_WAARDE==83||operatie_WAARDE==84||operatie_WAARDE==85||operatie_WAARDE==86)geefWaardeUit("q=Q();r=Q();*jindex(Q(),(int)r)=%s;",operatie_WAARDE==84?"(unsigned)(signed char)q":operatie_WAARDE==85?"(unsigned short)q":operatie_WAARDE==86?"(unsigned)(short)q":"q");
        else if(operatie_WAARDE==87)geefWaardeUit("Q();");
        else if(operatie_WAARDE==89)geefWaardeUit("q=Q();P(q);P(q);");
        else if(operatie_WAARDE==90)geefWaardeUit("q=Q();r=Q();P(q);P(r);P(q);");
        else if(operatie_WAARDE==95)geefWaardeUit("q=Q();r=Q();P(q);P(r);");
        else if(operatie_WAARDE==96||operatie_WAARDE==100||operatie_WAARDE==104||operatie_WAARDE==120||operatie_WAARDE==124||operatie_WAARDE==126||operatie_WAARDE==128||operatie_WAARDE==130){const char*Encoding_WAARDE=operatie_WAARDE==96?"+":operatie_WAARDE==100?"-":operatie_WAARDE==104?"*":operatie_WAARDE==120?"<<":operatie_WAARDE==124?">>":operatie_WAARDE==126?"&":operatie_WAARDE==128?"|":"^";geefWaardeUit("q=Q();r=Q();P((unsigned)r%s(unsigned)q%s);",Encoding_WAARDE,operatie_WAARDE==120||operatie_WAARDE==124?"%32":"");}
        else if(operatie_WAARDE==108||operatie_WAARDE==112)geefWaardeUit("q=Q();r=Q();P((unsigned)jdivide((int)r,(int)q,%d));",operatie_WAARDE==112);
        else if(operatie_WAARDE==116)geefWaardeUit("P(0U-(unsigned)Q());");
        else if(operatie_WAARDE==122)geefWaardeUit("q=Q();r=Q();P((unsigned)((int)r>>((unsigned)q&31)));");
        else if(operatie_WAARDE==132){unsigned rangindex=byte_gegevens();int verschil=(int8_t)byte_gegevens();if(rangindex>=Groep_formaat_wijzigen->lokaleVariabelen)informatie_nietig=1;geefWaardeUit("v[%u]=(unsigned)v[%u]+%uU;",rangindex,rangindex,(unsigned)verschil);}
        else if(operatie_WAARDE>=145&&operatie_WAARDE<=147)geefWaardeUit("P((unsigned)(%s)Q());",operatie_WAARDE==145?"signed char":operatie_WAARDE==146?"unsigned short":"short");
        else if(operatie_WAARDE>=153&&operatie_WAARDE<=166){int doel=(int)opdracht_functie+(int16_t)halveWaarde();const char*Vergelijking_WAARDE[]={"==","!=","<",">=",">","<="};if(doel<0||doel>=(int)Groep_formaat_wijzigen->Grootte){informatie_nietig=1;break;}if(operatie_WAARDE<159)geefWaardeUit("if((int)Q()%s0)goto L%d;",Vergelijking_WAARDE[operatie_WAARDE-153],doel);else if(operatie_WAARDE<165)geefWaardeUit("q=Q();r=Q();if((int)r%s(int)q)goto L%d;",Vergelijking_WAARDE[operatie_WAARDE-159],doel);else geefWaardeUit("q=Q();r=Q();if(r%sq)goto L%d;",operatie_WAARDE==165?"==":"!=",doel);}
        else if(operatie_WAARDE==167){int doel=(int)opdracht_functie+(int16_t)halveWaarde();if(doel<0||doel>=(int)Groep_formaat_wijzigen->Grootte)informatie_nietig=1;geefWaardeUit("goto L%d;",doel);}
        else if(operatie_WAARDE==172||operatie_WAARDE==176)geefWaardeUit("return Q();");else if(operatie_WAARDE==177)geefWaardeUit("return 0;");
        else if(operatie_WAARDE==178||operatie_WAARDE==179){unsigned id_WAARDE=halveWaarde();if(id_WAARDE<1||id_WAARDE>=constante_pool||Labels_Lijst[id_WAARDE]!=9||eersteWaarde[id_WAARDE]>=constante_pool||SECONDE_WAARDE[id_WAARDE]>=constante_pool||Labels_Lijst[eersteWaarde[id_WAARDE]]!=7||Labels_Lijst[SECONDE_WAARDE[id_WAARDE]]!=12){informatie_nietig=1;break;}unsigned eigenaar_object=eersteWaarde[eersteWaarde[id_WAARDE]],Naam=eersteWaarde[SECONDE_WAARDE[id_WAARDE]],descriptorgegevens=SECONDE_WAARDE[SECONDE_WAARDE[id_WAARDE]];
            if(operatie_WAARDE==178&&komtUTF8ConstanteOvereen(eigenaar_object,"java/lang/System")&&komtUTF8ConstanteOvereen(Naam,"out")&&komtUTF8ConstanteOvereen(descriptorgegevens,"Ljava/io/PrintStream;"))geefWaardeUit("P(1);");
            else {unsigned Bestand_invoer=0;while(Bestand_invoer<aantalGedeclareerdeVelden&&(!gelijkeTekst(Naam,veldnaam[Bestand_invoer])||!gelijkeTekst(descriptorgegevens,velddescriptor[Bestand_invoer])))Bestand_invoer++;if(!gelijkeTekst(eigenaar_object,eersteWaarde[actueel_les])||Bestand_invoer==aantalGedeclareerdeVelden){informatie_nietig=1;break;}geefWaardeUit(operatie_WAARDE==178?"P(fields[%u]);":"fields[%u]=Q();",Bestand_invoer);}}
        else if(operatie_WAARDE==182||operatie_WAARDE==184)roepAan(halveWaarde(),operatie_WAARDE==182);
        else if(operatie_WAARDE==188){unsigned TYPE_gebied=byte_gegevens();if(TYPE_gebied!=4&&TYPE_gebied!=5&&TYPE_gebied!=8&&TYPE_gebied!=9&&TYPE_gebied!=10)informatie_nietig=1;geefWaardeUit("P(jarray((int)Q()));");}
        else if(operatie_WAARDE==190)geefWaardeUit("P(jlength(Q()));");
        else if(operatie_WAARDE==198||operatie_WAARDE==199){int doel=(int)opdracht_functie+(int16_t)halveWaarde();if(doel<0||doel>=(int)Groep_formaat_wijzigen->Grootte)informatie_nietig=1;geefWaardeUit("if(Q()%s0)goto L%d;",operatie_WAARDE==198?"==":"!=",doel);}
        else informatie_nietig=1;
        if(informatie_nietig)printf("jaot: method %u bytecode %u at %u unsupported or malformed\n",ZOEKEN_INDEX,operatie_WAARDE,opdracht_functie);
        geefWaardeUit("\n");
    }
    tijdsduur_WAARDE=opgeslagen;geefWaardeUit("jfail();return 0;}\n");
}
static unsigned tekenreeks_les(unsigned *gegevens_functie,unsigned beëindigen_VERSCHUIVING){
    if(*gegevens_functie>=beëindigen_VERSCHUIVING){informatie_nietig=1;return 0;}unsigned codepoint=gegevens[(*gegevens_functie)++];
    if(codepoint<128)return codepoint;
    unsigned item_AANTAL=codepoint>=0xc0&&codepoint<=0xdf?1:codepoint>=0xe0&&codepoint<=0xef?2:3;
    if(item_AANTAL==3||item_AANTAL>beëindigen_VERSCHUIVING-*gegevens_functie){informatie_nietig=1;return 0;}unsigned WAARDE=codepoint&((1u<<(6-item_AANTAL))-1);
    for(unsigned rangindex=0;rangindex<item_AANTAL;rangindex++){unsigned Volgende_item=gegevens[(*gegevens_functie)++];if((Volgende_item&0xc0)!=0x80)informatie_nietig=1;WAARDE=WAARDE<<6|(Volgende_item&63);}
    if((item_AANTAL==1&&WAARDE<128&&WAARDE!=0)||(item_AANTAL==2&&WAARDE<2048))informatie_nietig=1;return WAARDE;
}
static void tekenreeks_constante(unsigned id_WAARDE){
    unsigned waardeZonderTeken=eersteWaarde[id_WAARDE];if(waardeZonderTeken<1||waardeZonderTeken>=constante_pool||Labels_Lijst[waardeZonderTeken]!=1){informatie_nietig=1;return;}geefWaardeUit("static const unsigned char k%u[]={",id_WAARDE);
    unsigned gegevens_functie=eersteWaarde[waardeZonderTeken],beëindigen_VERSCHUIVING=gegevens_functie+SECONDE_WAARDE[waardeZonderTeken];
    while(gegevens_functie<beëindigen_VERSCHUIVING&&!informatie_nietig){unsigned codepoint=tekenreeks_les(&gegevens_functie,beëindigen_VERSCHUIVING);
        if(codepoint>=0xd800&&codepoint<=0xdbff){unsigned laagGedeelte=tekenreeks_les(&gegevens_functie,beëindigen_VERSCHUIVING);if(laagGedeelte<0xdc00||laagGedeelte>0xdfff){informatie_nietig=1;break;}codepoint=0x10000+((codepoint-0xd800)<<10)+laagGedeelte-0xdc00;}
        else if(codepoint>=0xdc00&&codepoint<=0xdfff){informatie_nietig=1;break;}
        if(!codepoint){printf("jaot: embedded NUL string needs JVM mode\n");informatie_nietig=1;break;}
        if(codepoint<128)geefWaardeUit("%u,",codepoint);
        else{unsigned item_AANTAL=codepoint<2048?2:codepoint<65536?3:4;geefWaardeUit("%u,",(item_AANTAL==2?0xc0:item_AANTAL==3?0xe0:0xf0)|(codepoint>>(6*(item_AANTAL-1))));for(unsigned rangindex=item_AANTAL-1;rangindex;rangindex--)geefWaardeUit("%u,",0x80|((codepoint>>(6*(rangindex-1)))&63));}
    }geefWaardeUit("0};\n");
}
const char *bronVoorJavaVoorafcompiler(const char*Naam){
    size_t item_AANTAL=strlen(Naam);
    if(item_AANTAL>4&&!strcmp(Naam+item_AANTAL-4,".jar")){
        if(openJAR(Naam)<0){printf("jaot: invalid JAR/Main-Class\n");return 0;}char pad[256];const char*invoer_methode=hoofdklasseVanJAR();item_AANTAL=strlen(invoer_methode);if(item_AANTAL+6>=sizeof(pad))return 0;
        for(unsigned rangindex=0;rangindex<item_AANTAL;rangindex++)pad[rangindex]=invoer_methode[rangindex]=='.'?'/':invoer_methode[rangindex];strcpy(pad+item_AANTAL,".class");int invoer_AANTAL_8f7753a1=leesJAR(pad,gegevens,sizeof(gegevens));if(invoer_AANTAL_8f7753a1<0)return 0;tijdsduur_WAARDE=invoer_AANTAL_8f7753a1;
    }else{intptr_t bestandsingang=doeGebruikersaanroep(3,(uintptr_t)Naam,0,0,0,0,0);if(bestandsingang<0)return 0;intptr_t invoer_AANTAL_8f7753a1=doeGebruikersaanroep(9,bestandsingang,0,0,0,0,0);if(invoer_AANTAL_8f7753a1<0||invoer_AANTAL_8f7753a1>sizeof(gegevens)){doeGebruikersaanroep(4,bestandsingang,0,0,0,0,0);return 0;}intptr_t OPBRENGST_AANTAL=doeGebruikersaanroep(2,bestandsingang,(uintptr_t)gegevens,invoer_AANTAL_8f7753a1,0,0,0);doeGebruikersaanroep(4,bestandsingang,0,0,0,0,0);if(OPBRENGST_AANTAL!=invoer_AANTAL_8f7753a1)return 0;tijdsduur_WAARDE=invoer_AANTAL_8f7753a1;}
    if(parseren_invoer()<0){printf("jaot: requires static Java 8 int/reference subset without exceptions\n");return 0;}
    geefWaardeUit("typedef unsigned long W; extern void jfail(void);extern void jpush(W*,int*,W);extern W jpop(W*,int*);extern W jarray(int);extern W*jindex(W,int);extern int jlength(W),jdivide(int,int,int);extern void jprint(W,int,int);extern W jfread(W),jfwrite(W,W);static W fields[64];\n#define P(x) jpush(s,&sp,(W)(x))\n#define Q() jpop(s,&sp)\n");
    for(unsigned rangindex=1;rangindex<constante_pool&&!informatie_nietig;rangindex++)if(Labels_Lijst[rangindex]==8)tekenreeks_constante(rangindex);
    if(informatie_nietig)return 0;
    int beginpunt=-1,beginwaarde=-1;
    for(unsigned rangindex=0;rangindex<aantalGedeclareerdeMethoden;rangindex++)if(!komtUTF8ConstanteOvereen(gedeclareerdeMethoden[rangindex].Naam,"<init>")){
        int resultaat,invoer_AANTAL_8f7753a1=descriptorvermelding(gedeclareerdeMethoden[rangindex].descriptorgegevens,&resultaat);if(invoer_AANTAL_8f7753a1<0)return 0;geefWaardeUit("static W m%u(",rangindex);for(int internVolgnummer=0;internVolgnummer<invoer_AANTAL_8f7753a1;internVolgnummer++)geefWaardeUit(internVolgnummer?",W":"W");if(!invoer_AANTAL_8f7753a1)geefWaardeUit("void");geefWaardeUit(");\n");
        if(komtUTF8ConstanteOvereen(gedeclareerdeMethoden[rangindex].Naam,"main")&&komtUTF8ConstanteOvereen(gedeclareerdeMethoden[rangindex].descriptorgegevens,"([Ljava/lang/String;)V")&&(gedeclareerdeMethoden[rangindex].configuratie_BITS&9)==9)beginpunt=rangindex;
        if(komtUTF8ConstanteOvereen(gedeclareerdeMethoden[rangindex].Naam,"<clinit>"))beginwaarde=rangindex;
    }
    if(beginpunt<0)return 0;for(unsigned rangindex=0;rangindex<aantalGedeclareerdeMethoden&&!informatie_nietig;rangindex++)compileren_methode(rangindex);
    geefWaardeUit("int main(int argc,char**argv){W a[9]={0};a[0]=argc>0?argc-1:0;for(int i=1;i<argc&&i<9;i++)a[i]=(W)argv[i];");
    for(unsigned rangindex=0;rangindex<aantalGedeclareerdeVelden;rangindex++)if(veld_constante[rangindex]){
        unsigned codepoint=veld_constante[rangindex];if(codepoint>=constante_pool)return 0;
        if(Labels_Lijst[codepoint]==3)geefWaardeUit("fields[%u]=%uU;",rangindex,eersteWaarde[codepoint]);else if(Labels_Lijst[codepoint]==8)geefWaardeUit("fields[%u]=(W)k%u;",rangindex,codepoint);else return 0;
    }
    if(beginwaarde>=0)geefWaardeUit("m%d();",beginwaarde);geefWaardeUit("m%d((W)a);return 0;}\n",beginpunt);
    return informatie_nietig?0:tekst;
}

extern __typeof__(bronVoorJavaVoorafcompiler) jaot_source __attribute__((alias("bronVoorJavaVoorafcompiler")));
