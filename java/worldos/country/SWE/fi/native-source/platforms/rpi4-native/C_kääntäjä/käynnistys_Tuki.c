#include "../명명/기계연결이름.h"
#include "호출.h"
extern int main(int,char **);
static char argumentti_MATRIISI[8][256];
int käyttäjä_alku(int 미사용값){
    (void)미사용값;char *argumentti_luettelo[9];int 인수개수=사용자호출(15,UINTPTR_MAX,0,0,0,0,0);
    if(인수개수<0||인수개수>8)return 126;
    for(int 순번=0;순번<인수개수;순번++){if(사용자호출(15,순번,(uintptr_t)argumentti_MATRIISI[순번],256,0,0,0)<0)return 126;argumentti_luettelo[순번]=argumentti_MATRIISI[순번];}argumentti_luettelo[인수개수]=0;
    return main(인수개수,argumentti_luettelo);
}
void *memset(void*data_toimi,int merkkikoodi,size_t kohde_LASKE){unsigned char*kohde_data=data_toimi;while(kohde_LASKE--)*kohde_data++=merkkikoodi;return data_toimi;}
void *memcpy(void*kohde_data,const void*merkkijono_data,size_t kohde_LASKE){unsigned char*첫째값=kohde_data;const unsigned char*SEKUNNIT_ARVO=merkkijono_data;while(kohde_LASKE--)*첫째값++=*SEKUNNIT_ARVO++;return kohde_data;}
/* 게스트 ELF는 16 KiB 이하: 두 이름이 같은 SVC 본문을 복제하지 않게 한다. */
__attribute__((noinline)) int pk_rectangle(unsigned x_koordinaatti,unsigned Y_koordinaatti,unsigned leveys,unsigned korkeus,unsigned 색상){return 화면사각형(x_koordinaatti,Y_koordinaatti,leveys,korkeus,색상);}
__attribute__((noinline)) unsigned pk_ticks_ms(void){return 사용자호출(7,0,0,0,0,0,0);}
__attribute__((noinline)) int pk_graphics_wait(void){return 화면키기다리기();}
int Piirrä_suorakulmio(unsigned 가로,unsigned toimiala_toimi,unsigned leveys,unsigned korkeus,unsigned 색상){return pk_rectangle(가로,toimiala_toimi,leveys,korkeus,색상);}
unsigned millisekunti(void){return pk_ticks_ms();}
int 그림기다리기(void){return pk_graphics_wait();}
int 화면너비(void){return 화면너비읽기();}
int 화면높이(void){return 화면높이읽기();}

extern __typeof__(käyttäjä_alku) user_start __attribute__((alias("käyttäjä_alku")));
