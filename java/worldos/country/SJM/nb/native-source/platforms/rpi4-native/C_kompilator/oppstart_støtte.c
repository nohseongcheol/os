#include "../명명/기계연결이름.h"
#include "호출.h"
extern int main(int,char **);
static char argument_MATRISE[8][256];
int bruker_START(int 미사용값){
    (void)미사용값;char *argument_Liste[9];int 인수개수=사용자호출(15,UINTPTR_MAX,0,0,0,0,0);
    if(인수개수<0||인수개수>8)return 126;
    for(int 순번=0;순번<인수개수;순번++){if(사용자호출(15,순번,(uintptr_t)argument_MATRISE[순번],256,0,0,0)<0)return 126;argument_Liste[순번]=argument_MATRISE[순번];}argument_Liste[인수개수]=0;
    return main(인수개수,argument_Liste);
}
void *memset(void*data_plassere,int tegnkode,size_t vare_ANTALL){unsigned char*mål_data=data_plassere;while(vare_ANTALL--)*mål_data++=tegnkode;return data_plassere;}
void *memcpy(void*mål_data,const void*streng_data,size_t vare_ANTALL){unsigned char*첫째값=mål_data;const unsigned char*SEKUND_VERDI=streng_data;while(vare_ANTALL--)*첫째값++=*SEKUND_VERDI++;return mål_data;}
/* 게스트 ELF는 16 KiB 이하: 두 이름이 같은 SVC 본문을 복제하지 않게 한다. */
__attribute__((noinline)) int pk_rectangle(unsigned x_koordinat,unsigned Y_koordinat,unsigned bredde,unsigned høyde,unsigned 색상){return skjermbilde_rektangel(x_koordinat,Y_koordinat,bredde,høyde,색상);}
__attribute__((noinline)) unsigned pk_ticks_ms(void){return 사용자호출(7,0,0,0,0,0,0);}
__attribute__((noinline)) int pk_graphics_wait(void){return 화면키기다리기();}
int Tegn_rektangel(unsigned 가로,unsigned vertikal_plassere,unsigned bredde,unsigned høyde,unsigned 색상){return pk_rectangle(가로,vertikal_plassere,bredde,høyde,색상);}
unsigned millisekund(void){return pk_ticks_ms();}
int 그림기다리기(void){return pk_graphics_wait();}
int 화면너비(void){return 화면너비읽기();}
int 화면높이(void){return 화면높이읽기();}

extern __typeof__(bruker_START) user_start __attribute__((alias("bruker_START")));
