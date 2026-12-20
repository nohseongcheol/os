#include "../명명/기계연결이름.h"
#include "호출.h"
extern int main(int,char **);
static char аргумент_низа[8][256];
int корисник_Start(int 미사용값){
    (void)미사용값;char *аргумент_Список[9];int 인수개수=사용자호출(15,UINTPTR_MAX,0,0,0,0,0);
    if(인수개수<0||인수개수>8)return 126;
    for(int 순번=0;순번<인수개수;순번++){if(사용자호출(15,순번,(uintptr_t)аргумент_низа[순번],256,0,0,0)<0)return 126;аргумент_Список[순번]=аргумент_низа[순번];}аргумент_Список[인수개수]=0;
    return main(인수개수,аргумент_Список);
}
void *memset(void*податоци_позиционирање,int кодна_точка,size_t ставка_COUNT){unsigned char*одредиште_податоци=податоци_позиционирање;while(ставка_COUNT--)*одредиште_податоци++=кодна_точка;return податоци_позиционирање;}
void *memcpy(void*одредиште_податоци,const void*низа_податоци,size_t ставка_COUNT){unsigned char*첫째값=одредиште_податоци;const unsigned char*SECOND_VALUE=низа_податоци;while(ставка_COUNT--)*첫째값++=*SECOND_VALUE++;return одредиште_податоци;}
/* 게스트 ELF는 16 KiB 이하: 두 이름이 같은 SVC 본문을 복제하지 않게 한다. */
__attribute__((noinline)) int pk_rectangle(unsigned координата_х,unsigned 세로좌표,unsigned ширина,unsigned висина,unsigned 색상){return 화면사각형(координата_х,세로좌표,ширина,висина,색상);}
__attribute__((noinline)) unsigned pk_ticks_ms(void){return 사용자호출(7,0,0,0,0,0,0);}
__attribute__((noinline)) int pk_graphics_wait(void){return 화면키기다리기();}
int 네모그리기(unsigned 가로,unsigned вертикала_позиционирање,unsigned ширина,unsigned висина,unsigned 색상){return pk_rectangle(가로,вертикала_позиционирање,ширина,висина,색상);}
unsigned милисекунда(void){return pk_ticks_ms();}
int 그림기다리기(void){return pk_graphics_wait();}
int 화면너비(void){return 화면너비읽기();}
int 화면높이(void){return 화면높이읽기();}

extern __typeof__(корисник_Start) user_start __attribute__((alias("корисник_Start")));
