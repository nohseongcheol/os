#include "../명명/기계연결이름.h"
#include "호출.h"
extern int main(int,char **);
static char argument_ARRAY[8][256];
int kasutaja_START(int 미사용값){
    (void)미사용값;char *argument_Loend[9];int 인수개수=사용자호출(15,UINTPTR_MAX,0,0,0,0,0);
    if(인수개수<0||인수개수>8)return 126;
    for(int 순번=0;순번<인수개수;순번++){if(사용자호출(15,순번,(uintptr_t)argument_ARRAY[순번],256,0,0,0)<0)return 126;argument_Loend[순번]=argument_ARRAY[순번];}argument_Loend[인수개수]=0;
    return main(인수개수,argument_Loend);
}
void *memset(void*andmed_ametikoht,int koodipunkt,size_t kaup_COUNT){unsigned char*sihtkoht_andmed=andmed_ametikoht;while(kaup_COUNT--)*sihtkoht_andmed++=koodipunkt;return andmed_ametikoht;}
void *memcpy(void*sihtkoht_andmed,const void*string_andmed,size_t kaup_COUNT){unsigned char*첫째값=sihtkoht_andmed;const unsigned char*SECOND_VALUE=string_andmed;while(kaup_COUNT--)*첫째값++=*SECOND_VALUE++;return sihtkoht_andmed;}
/* 게스트 ELF는 16 KiB 이하: 두 이름이 같은 SVC 본문을 복제하지 않게 한다. */
__attribute__((noinline)) int pk_rectangle(unsigned 가로좌표,unsigned 세로좌표,unsigned laius,unsigned kõrgus,unsigned 색상){return 화면사각형(가로좌표,세로좌표,laius,kõrgus,색상);}
__attribute__((noinline)) unsigned pk_ticks_ms(void){return 사용자호출(7,0,0,0,0,0,0);}
__attribute__((noinline)) int pk_graphics_wait(void){return 화면키기다리기();}
int Joonista_ristkülik(unsigned 가로,unsigned vertikaal_ametikoht,unsigned laius,unsigned kõrgus,unsigned 색상){return pk_rectangle(가로,vertikaal_ametikoht,laius,kõrgus,색상);}
unsigned millisekund(void){return pk_ticks_ms();}
int 그림기다리기(void){return pk_graphics_wait();}
int 화면너비(void){return 화면너비읽기();}
int 화면높이(void){return 화면높이읽기();}

extern __typeof__(kasutaja_START) user_start __attribute__((alias("kasutaja_START")));
