#include "../naamgeving/koppelnamenVanMachinecode.h"
#include "roepAan.h"
extern int main(int,char **);
static char argument_MATRIX[8][256];
int gebruiker_START(int ongebruikt){
    (void)ongebruikt;char *argument_Lijst[9];int argumentaantal=doeGebruikersaanroep(15,UINTPTR_MAX,0,0,0,0,0);
    if(argumentaantal<0||argumentaantal>8)return 126;
    for(int rangindex=0;rangindex<argumentaantal;rangindex++){if(doeGebruikersaanroep(15,rangindex,(uintptr_t)argument_MATRIX[rangindex],256,0,0,0)<0)return 126;argument_Lijst[rangindex]=argument_MATRIX[rangindex];}argument_Lijst[argumentaantal]=0;
    return main(argumentaantal,argument_Lijst);
}
void *memset(void*gegevens_functie,int codepoint,size_t item_AANTAL){unsigned char*doel_gegevens=gegevens_functie;while(item_AANTAL--)*doel_gegevens++=codepoint;return gegevens_functie;}
void *memcpy(void*doel_gegevens,const void*tekenreeks_gegevens,size_t item_AANTAL){unsigned char*eersteWaarde=doel_gegevens;const unsigned char*SECONDE_WAARDE=tekenreeks_gegevens;while(item_AANTAL--)*eersteWaarde++=*SECONDE_WAARDE++;return doel_gegevens;}
/* 게스트 ELF는 16 KiB 이하: 두 이름이 같은 SVC 본문을 복제하지 않게 한다. */
__attribute__((noinline)) int pk_rectangle(unsigned x_coördinaat,unsigned Y_coördinaat,unsigned breedte,unsigned hoogte_WAARDE,unsigned pixelkleur){return scherm_rechthoek(x_coördinaat,Y_coördinaat,breedte,hoogte_WAARDE,pixelkleur);}
__attribute__((noinline)) unsigned pk_ticks_ms(void){return doeGebruikersaanroep(7,0,0,0,0,0,0);}
__attribute__((noinline)) int pk_graphics_wait(void){return wachtOpSchermtoets();}
int Tekenen_rechthoek(unsigned horizontalePositie,unsigned Verticaal_functie,unsigned breedte,unsigned hoogte_WAARDE,unsigned pixelkleur){return pk_rectangle(horizontalePositie,Verticaal_functie,breedte,hoogte_WAARDE,pixelkleur);}
unsigned milliseconde(void){return pk_ticks_ms();}
int wachtTotTekeningKlaarIs(void){return pk_graphics_wait();}
int schermbreedte(void){return leesSchermbreedte();}
int scherm_hoogte(void){return leesSchermhoogte();}

extern __typeof__(gebruiker_START) user_start __attribute__((alias("gebruiker_START")));
