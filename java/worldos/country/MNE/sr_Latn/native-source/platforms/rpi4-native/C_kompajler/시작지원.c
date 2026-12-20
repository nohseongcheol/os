#include "../명명/기계연결이름.h"
#include "호출.h"
extern int main(int,char **);
static char argument_niz[8][256];
int korisnik_START(int 미사용값){
    (void)미사용값;char *argument_Lista[9];int 인수개수=사용자호출(15,UINTPTR_MAX,0,0,0,0,0);
    if(인수개수<0||인수개수>8)return 126;
    for(int 순번=0;순번<인수개수;순번++){if(사용자호출(15,순번,(uintptr_t)argument_niz[순번],256,0,0,0)<0)return 126;argument_Lista[순번]=argument_niz[순번];}argument_Lista[인수개수]=0;
    return main(인수개수,argument_Lista);
}
void *memset(void*podaci_pozicija,int kôd_znaka,size_t stavka_COUNT){unsigned char*odredište_podaci=podaci_pozicija;while(stavka_COUNT--)*odredište_podaci++=kôd_znaka;return podaci_pozicija;}
void *memcpy(void*odredište_podaci,const void*niska_podaci,size_t stavka_COUNT){unsigned char*첫째값=odredište_podaci;const unsigned char*SECOND_VALUE=niska_podaci;while(stavka_COUNT--)*첫째값++=*SECOND_VALUE++;return odredište_podaci;}
/* 게스트 ELF는 16 KiB 이하: 두 이름이 같은 SVC 본문을 복제하지 않게 한다. */
__attribute__((noinline)) int pk_rectangle(unsigned x_koordinata,unsigned 세로좌표,unsigned Širina,unsigned Visina,unsigned 색상){return 화면사각형(x_koordinata,세로좌표,Širina,Visina,색상);}
__attribute__((noinline)) unsigned pk_ticks_ms(void){return 사용자호출(7,0,0,0,0,0,0);}
__attribute__((noinline)) int pk_graphics_wait(void){return 화면키기다리기();}
int 네모그리기(unsigned 가로,unsigned vertikala_pozicija,unsigned Širina,unsigned Visina,unsigned 색상){return pk_rectangle(가로,vertikala_pozicija,Širina,Visina,색상);}
unsigned milisekunda(void){return pk_ticks_ms();}
int 그림기다리기(void){return pk_graphics_wait();}
int 화면너비(void){return 화면너비읽기();}
int 화면높이(void){return 화면높이읽기();}

extern __typeof__(korisnik_START) user_start __attribute__((alias("korisnik_START")));
