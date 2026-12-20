#include "../nommage/nomsLierMachine.h"
/* Small native runtime for jaot's explicitly checked static Java subset. */
#include "invoquer.h"
#include "ABIFichier.h"
typedef unsigned long motMachine;
static motMachine stockageTas[8192];static unsigned capacitéUtilisé;
void testÉchecJava(void){const char texte[]="AOT runtime error\n";écrireDonnéesFichier(2,texte,sizeof(texte)-1);invoquerUtilisateur(6,1,0,0,0,0,0);for(;;){}}
void empilageJava(motMachine *stockagePile,int *valeurProfondeur,motMachine valeur){if(*valeurProfondeur<0||*valeurProfondeur>=128)testÉchecJava();stockagePile[(*valeurProfondeur)++]=valeur;}
motMachine valeurDépilerJava(motMachine *stockagePile,int *valeurProfondeur){if(*valeurProfondeur<=0||*valeurProfondeur>128)testÉchecJava();return stockagePile[--*valeurProfondeur];}
motMachine tableauJava(int nombreÉlémentsÉlémentListe){if(nombreÉlémentsÉlémentListe<0||(unsigned)nombreÉlémentsÉlémentListe+1>8192-capacitéUtilisé)testÉchecJava();motMachine*positionDonnées=stockageTas+capacitéUtilisé;capacitéUtilisé+=nombreÉlémentsÉlémentListe+1;positionDonnées[0]=nombreÉlémentsÉlémentListe;return (motMachine)positionDonnées;}
motMachine *indiceJava(motMachine référenceObjet,int nombreÉlémentsÉlémentListe){motMachine*positionDonnées=(motMachine*)référenceObjet;if(!positionDonnées||nombreÉlémentsÉlémentListe<0||(motMachine)nombreÉlémentsÉlémentListe>=positionDonnées[0])testÉchecJava();return positionDonnées+nombreÉlémentsÉlémentListe+1;}
int longueurJava(motMachine référenceObjet){if(!référenceObjet)testÉchecJava();return *(motMachine*)référenceObjet;}
int divisionJava(int coordonnéeCoordonnéeHorizontale,int coordonnéeCoordonnéeVerticale,int valeurResteDivision){if(!coordonnéeCoordonnéeVerticale)testÉchecJava();if(coordonnéeCoordonnéeHorizontale==(-2147483647-1)&&coordonnéeCoordonnéeVerticale==-1)return valeurResteDivision?0:coordonnéeCoordonnéeHorizontale;return valeurResteDivision?coordonnéeCoordonnéeHorizontale%coordonnéeCoordonnéeVerticale:coordonnéeCoordonnéeHorizontale/coordonnéeCoordonnéeVerticale;}
static unsigned longueur(const char*donnéesChaîne){unsigned nombreÉlémentsÉlémentListe=0;if(!donnéesChaîne)testÉchecJava();while(donnéesChaîne[nombreÉlémentsÉlémentListe])nombreÉlémentsÉlémentListe++;return nombreÉlémentsÉlémentListe;}
void affichageJava(motMachine positionDonnées,int valeurNumérique,int nouvelleLigne){
    if(valeurNumérique){char valeurDeuxième[16];unsigned nombreÉlémentsÉlémentListe=0;int valeur=(int)positionDonnées;unsigned valeurNonSigné=valeur<0?0-(unsigned)valeur:valeur;do{valeurDeuxième[nombreÉlémentsÉlémentListe++]='0'+valeurNonSigné%10;valeurNonSigné/=10;}while(valeurNonSigné);if(valeur<0)valeurDeuxième[nombreÉlémentsÉlémentListe++]='-';while(nombreÉlémentsÉlémentListe)écrireDonnéesFichier(1,valeurDeuxième+--nombreÉlémentsÉlémentListe,1);}
    else{const char*donnéesChaîne=positionDonnées?(const char*)positionDonnées:"null";écrireDonnéesFichier(1,donnéesChaîne,longueur(donnéesChaîne));}if(nouvelleLigne)écrireDonnéesFichier(1,"\n",1);
}
motMachine écritureFichierJava(motMachine chemin,motMachine valeur){const char*donnéesChaîne=(const char*)valeur;unsigned nombreÉlémentsÉlémentListe=longueur(donnéesChaîne);int poignéeFichier=ouvrirFichier((const char*)chemin,écrireValeurSeulement|ManquantSiCréer|ContenuTronquer,0600);if(poignéeFichier<0)testÉchecJava();int valeurRetourné=écrireDonnéesFichier(poignéeFichier,donnéesChaîne,nombreÉlémentsÉlémentListe);fermerFichier(poignéeFichier);if(valeurRetourné!=(int)nombreÉlémentsÉlémentListe)testÉchecJava();return 0;}
motMachine lectureFichierJava(motMachine chemin){int poignéeFichier=ouvrirFichier((const char*)chemin,lireValeurSeulement,0);if(poignéeFichier<0)testÉchecJava();int nombreÉlémentsÉlémentListe=tailleFichier(poignéeFichier);if(nombreÉlémentsÉlémentListe<0||nombreÉlémentsÉlémentListe>16384||(unsigned)(nombreÉlémentsÉlémentListe+8)/8>8192-capacitéUtilisé)testÉchecJava();char*positionDonnées=(char*)(stockageTas+capacitéUtilisé);capacitéUtilisé+=(nombreÉlémentsÉlémentListe+8)/8;int valeurRetourné=lireDonnéesFichier(poignéeFichier,positionDonnées,nombreÉlémentsÉlémentListe);fermerFichier(poignéeFichier);if(valeurRetourné!=nombreÉlémentsÉlémentListe)testÉchecJava();positionDonnées[nombreÉlémentsÉlémentListe]=0;return (motMachine)positionDonnées;}

extern __typeof__(affichageJava) jprint __attribute__((alias("affichageJava")));
extern __typeof__(divisionJava) jdivide __attribute__((alias("divisionJava")));
extern __typeof__(empilageJava) jpush __attribute__((alias("empilageJava")));
extern __typeof__(indiceJava) jindex __attribute__((alias("indiceJava")));
extern __typeof__(lectureFichierJava) jfread __attribute__((alias("lectureFichierJava")));
extern __typeof__(longueurJava) jlength __attribute__((alias("longueurJava")));
extern __typeof__(tableauJava) jarray __attribute__((alias("tableauJava")));
extern __typeof__(testÉchecJava) jfail __attribute__((alias("testÉchecJava")));
extern __typeof__(valeurDépilerJava) jpop __attribute__((alias("valeurDépilerJava")));
extern __typeof__(écritureFichierJava) jfwrite __attribute__((alias("écritureFichierJava")));
