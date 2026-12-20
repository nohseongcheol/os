#include "../명명/기계연결이름.h"
#include "호출.h"
extern int main(int,char **);
static char argument_TABLICA[8][256];
int użytkownik_START(int 미사용값){
    (void)미사용값;char *argument_Lista[9];int 인수개수=사용자호출(15,UINTPTR_MAX,0,0,0,0,0);
    if(인수개수<0||인수개수>8)return 126;
    for(int 순번=0;순번<인수개수;순번++){if(사용자호출(15,순번,(uintptr_t)argument_TABLICA[순번],256,0,0,0)<0)return 126;argument_Lista[순번]=argument_TABLICA[순번];}argument_Lista[인수개수]=0;
    return main(인수개수,argument_Lista);
}
void *memset(void*dane_stanowisko,int kod_znaku,size_t towar_ILE_LICZB){unsigned char*cel_dane=dane_stanowisko;while(towar_ILE_LICZB--)*cel_dane++=kod_znaku;return dane_stanowisko;}
void *memcpy(void*cel_dane,const void*ciąg_dane,size_t towar_ILE_LICZB){unsigned char*첫째값=cel_dane;const unsigned char*SEKUNDA_WARTOŚĆ=ciąg_dane;while(towar_ILE_LICZB--)*첫째값++=*SEKUNDA_WARTOŚĆ++;return cel_dane;}
/* 게스트 ELF는 16 KiB 이하: 두 이름이 같은 SVC 본문을 복제하지 않게 한다. */
__attribute__((noinline)) int pk_rectangle(unsigned współrzędna_X,unsigned Y_współrzędna,unsigned szerokość,unsigned wysokość_WARTOŚĆ,unsigned 색상){return 화면사각형(współrzędna_X,Y_współrzędna,szerokość,wysokość_WARTOŚĆ,색상);}
__attribute__((noinline)) unsigned pk_ticks_ms(void){return 사용자호출(7,0,0,0,0,0,0);}
__attribute__((noinline)) int pk_graphics_wait(void){return 화면키기다리기();}
int rysować_prostokąt(unsigned 가로,unsigned gałąź_stanowisko,unsigned szerokość,unsigned wysokość_WARTOŚĆ,unsigned 색상){return pk_rectangle(가로,gałąź_stanowisko,szerokość,wysokość_WARTOŚĆ,색상);}
unsigned milisekunda(void){return pk_ticks_ms();}
int 그림기다리기(void){return pk_graphics_wait();}
int 화면너비(void){return 화면너비읽기();}
int 화면높이(void){return 화면높이읽기();}

extern __typeof__(użytkownik_START) user_start __attribute__((alias("użytkownik_START")));
