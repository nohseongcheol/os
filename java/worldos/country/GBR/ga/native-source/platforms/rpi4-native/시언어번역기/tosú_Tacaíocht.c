#include "../명명/기계연결이름.h"
#include "호출.h"
extern int main(int,char **);
static char argóint_ARRAY[8][256];
int úsáideoir_Start(int 미사용값){
    (void)미사용값;char *argóint_Liosta[9];int 인수개수=사용자호출(15,UINTPTR_MAX,0,0,0,0,0);
    if(인수개수<0||인수개수>8)return 126;
    for(int 순번=0;순번<인수개수;순번++){if(사용자호출(15,순번,(uintptr_t)argóint_ARRAY[순번],256,0,0,0)<0)return 126;argóint_Liosta[순번]=argóint_ARRAY[순번];}argóint_Liosta[인수개수]=0;
    return main(인수개수,argóint_Liosta);
}
void *memset(void*sonraí_suíomh,int pointe_cóid,size_t mír_COUNT){unsigned char*sprioc_sonraí=sonraí_suíomh;while(mír_COUNT--)*sprioc_sonraí++=pointe_cóid;return sonraí_suíomh;}
void *memcpy(void*sprioc_sonraí,const void*teaghrán_sonraí,size_t mír_COUNT){unsigned char*첫째값=sprioc_sonraí;const unsigned char*SECOND_VALUE=teaghrán_sonraí;while(mír_COUNT--)*첫째값++=*SECOND_VALUE++;return sprioc_sonraí;}
/* 게스트 ELF는 16 KiB 이하: 두 이름이 같은 SVC 본문을 복제하지 않게 한다. */
__attribute__((noinline)) int pk_rectangle(unsigned x_chomhordanáid,unsigned 세로좌표,unsigned leithead,unsigned airde,unsigned 색상){return 화면사각형(x_chomhordanáid,세로좌표,leithead,airde,색상);}
__attribute__((noinline)) unsigned pk_ticks_ms(void){return 사용자호출(7,0,0,0,0,0,0);}
__attribute__((noinline)) int pk_graphics_wait(void){return 화면키기다리기();}
int 네모그리기(unsigned 가로,unsigned Ingearach_suíomh,unsigned leithead,unsigned airde,unsigned 색상){return pk_rectangle(가로,Ingearach_suíomh,leithead,airde,색상);}
unsigned 밀리초(void){return pk_ticks_ms();}
int 그림기다리기(void){return pk_graphics_wait();}
int 화면너비(void){return 화면너비읽기();}
int 화면높이(void){return 화면높이읽기();}

extern __typeof__(úsáideoir_Start) user_start __attribute__((alias("úsáideoir_Start")));
