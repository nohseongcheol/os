#include "../명명/기계연결이름.h"
#include "호출.h"
extern int main(int,char **);
static char i_agumenti_AMALUNGU_AFANAYO[8][256];
int umsebenzisi_qala(int 미사용값){
    (void)미사용값;char *i_agumenti_Uhlu[9];int 인수개수=사용자호출(15,UINTPTR_MAX,0,0,0,0,0);
    if(인수개수<0||인수개수>8)return 126;
    for(int 순번=0;순번<인수개수;순번++){if(사용자호출(15,순번,(uintptr_t)i_agumenti_AMALUNGU_AFANAYO[순번],256,0,0,0)<0)return 126;i_agumenti_Uhlu[순번]=i_agumenti_AMALUNGU_AFANAYO[순번];}i_agumenti_Uhlu[인수개수]=0;
    return main(인수개수,i_agumenti_Uhlu);
}
void *memset(void*자료위치,int ikhodi_yohlamvu,size_t 개수){unsigned char*isikhumulo_imininingwane=자료위치;while(개수--)*isikhumulo_imininingwane++=ikhodi_yohlamvu;return 자료위치;}
void *memcpy(void*isikhumulo_imininingwane,const void*uchunge_imininingwane,size_t 개수){unsigned char*첫째값=isikhumulo_imininingwane;const unsigned char*둘째값=uchunge_imininingwane;while(개수--)*첫째값++=*둘째값++;return isikhumulo_imininingwane;}
/* 게스트 ELF는 16 KiB 이하: 두 이름이 같은 SVC 본문을 복제하지 않게 한다. */
__attribute__((noinline)) int pk_rectangle(unsigned okuxhumanisa_u_x,unsigned 세로좌표,unsigned Ububanzi,unsigned ukuphakama,unsigned 색상){return 화면사각형(okuxhumanisa_u_x,세로좌표,Ububanzi,ukuphakama,색상);}
__attribute__((noinline)) unsigned pk_ticks_ms(void){return 사용자호출(7,0,0,0,0,0,0);}
__attribute__((noinline)) int pk_graphics_wait(void){return 화면키기다리기();}
int 네모그리기(unsigned 가로,unsigned 세로,unsigned Ububanzi,unsigned ukuphakama,unsigned 색상){return pk_rectangle(가로,세로,Ububanzi,ukuphakama,색상);}
unsigned 밀리초(void){return pk_ticks_ms();}
int 그림기다리기(void){return pk_graphics_wait();}
int 화면너비(void){return 화면너비읽기();}
int 화면높이(void){return 화면높이읽기();}

extern __typeof__(umsebenzisi_qala) user_start __attribute__((alias("umsebenzisi_qala")));
