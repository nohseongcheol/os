/* werkelijk_gegevens scherm 메모리와 기존 C roepAan 규약만 연결한다. 합성 구현은 broncode/Beeldbuffersamensteller.java. */
#include "../naamgeving/koppelnamenVanMachinecode.h"
#include "scherm_info.h"
static volatile uint32_t *pixellijst;
static unsigned scherm_RIJ_Aantal_woorden, schermbreedte, scherm_hoogte;
extern void bereidTekenenVoor(int,int),beëindigTekenen(void),tekenJavaRechthoek(int,int,int,int,int),tekenJavaAanwijzer(int,int,int);
extern int breedteVanTekenoppervlak(void),hoogteVanTekenoppervlak(void),leesLageTekenteller(void),leesHogeTekenteller(void);
extern int begrensTekenoppervlak(int,int,int,int),begrenzingswaardeVoorTekenen(int),beginMetTekenen(int,int,int,int),tekenJavaPixel(int,int,int);
uintptr_t leesBordbeeldbuffer(uintptr_t horizontalePositie,uintptr_t Verticaal_functie){
    return pixellijst&&horizontalePositie<schermbreedte&&Verticaal_functie<scherm_hoogte?pixellijst[Verticaal_functie*scherm_RIJ_Aantal_woorden+horizontalePositie]:0;
}
void schrijfBordbeeldbuffer(uintptr_t horizontalePositie,uintptr_t Verticaal_functie,uintptr_t kleur){
    if(pixellijst&&horizontalePositie<schermbreedte&&Verticaal_functie<scherm_hoogte)pixellijst[Verticaal_functie*scherm_RIJ_Aantal_woorden+horizontalePositie]=(uint32_t)kleur;
}
void Bord_Bereid_voor_tekening(volatile uint32_t *gegevens,unsigned breedtebereik,unsigned tijdsduur_WAARDE,unsigned interlinie_WAARDE){
    pixellijst=gegevens;schermbreedte=breedtebereik;scherm_hoogte=tijdsduur_WAARDE;scherm_RIJ_Aantal_woorden=interlinie_WAARDE/4;bereidTekenenVoor((int)breedtebereik,(int)tijdsduur_WAARDE);
}
uintptr_t bordschermbreedte(void){return (unsigned)breedteVanTekenoppervlak();}
uintptr_t Bord_scherm_hoogte(void){return (unsigned)hoogteVanTekenoppervlak();}
uint64_t Bord_tekening_AANTAL(void){return ((uint64_t)(uint32_t)leesHogeTekenteller()<<32)|(uint32_t)leesLageTekenteller();}
uint32_t leesBordscherm(unsigned horizontalePositie,unsigned Verticaal_functie){return (uint32_t)leesBordbeeldbuffer(horizontalePositie,Verticaal_functie);}
int tekenbereikVanBord(int *horizontalePositie,int *Verticaal_functie,int *breedtebereik,int *tijdsduur_WAARDE){
    if(!begrensTekenoppervlak(*horizontalePositie,*Verticaal_functie,*breedtebereik,*tijdsduur_WAARDE))return 0;
    *horizontalePositie=begrenzingswaardeVoorTekenen(0);*Verticaal_functie=begrenzingswaardeVoorTekenen(1);*breedtebereik=begrenzingswaardeVoorTekenen(2);*tijdsduur_WAARDE=begrenzingswaardeVoorTekenen(3);return 1;
}
int Bord_START_tekening(int horizontalePositie,int Verticaal_functie,int breedtebereik,int tijdsduur_WAARDE){return beginMetTekenen(horizontalePositie,Verticaal_functie,breedtebereik,tijdsduur_WAARDE);}
void Bord_Voltooien_tekening(void){beëindigTekenen();}
uintptr_t Bord_pixel(uintptr_t horizontalePositie,uintptr_t Verticaal_functie,uintptr_t kleur){return (unsigned)tekenJavaPixel((int)horizontalePositie,(int)Verticaal_functie,(int)kleur);}
void Bord_rechthoek_vullen(int horizontalePositie,int Verticaal_functie,int breedtebereik,int tijdsduur_WAARDE,uint32_t kleur){tekenJavaRechthoek(horizontalePositie,Verticaal_functie,breedtebereik,tijdsduur_WAARDE,(int)kleur);}
void Bord_wijzer(int horizontalePositie,int Verticaal_functie,unsigned vorm_WAARDE){tekenJavaAanwijzer(horizontalePositie,Verticaal_functie,(int)vorm_WAARDE);}

extern __typeof__(Bord_pixel) board_pixel __attribute__((alias("Bord_pixel")));
extern __typeof__(schrijfBordbeeldbuffer) board_framebuffer_write __attribute__((alias("schrijfBordbeeldbuffer")));
extern __typeof__(leesBordbeeldbuffer) board_framebuffer_read __attribute__((alias("leesBordbeeldbuffer")));
