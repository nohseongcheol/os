#include "VoorbeeldABI.h"
int main(void) {
    const char gegevens[]="C bestand: Nederlands 😀\n";
    int bestand=open_Bestand("c.txt",lezen_schrijven|MaakAanBijOntbreken|afkappen_Inhoud,0600);
    if(bestand<0)return 1;
    if(schrijven_Bestand_gegevens(bestand,gegevens,sizeof(gegevens)-1)!=sizeof(gegevens)-1)return 2;
    if(zoeken_Bestand(bestand,0,VanafHetBegin)!=0)return 3;
    char leesTekstwaarde[128]={0};int tijdsduur_WAARDE=leesBestandsgegevens(bestand,leesTekstwaarde,sizeof(leesTekstwaarde)-1);
    Sluiten_Bestand(bestand);
    if(tijdsduur_WAARDE!=sizeof(gegevens)-1)return 4;
    for(int nummer=0;nummer<tijdsduur_WAARDE;nummer++)if(gegevens[nummer]!=leesTekstwaarde[nummer])return 5;
    return tekstuitvoer(leesTekstwaarde);
}
