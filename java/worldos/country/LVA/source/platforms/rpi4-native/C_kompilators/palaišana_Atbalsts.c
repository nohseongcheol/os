#include "../명명/기계연결이름.h"
#include "호출.h"
extern int main(int,char **);
static char arg_ARRAY[8][256];
int lietotājs_Sākt(int 미사용값){
    (void)미사용값;char *arg_Saraksts[9];int 인수개수=사용자호출(15,UINTPTR_MAX,0,0,0,0,0);
    if(인수개수<0||인수개수>8)return 126;
    for(int 순번=0;순번<인수개수;순번++){if(사용자호출(15,순번,(uintptr_t)arg_ARRAY[순번],256,0,0,0)<0)return 126;arg_Saraksts[순번]=arg_ARRAY[순번];}arg_Saraksts[인수개수]=0;
    return main(인수개수,arg_Saraksts);
}
void *memset(void*dati_amats,int koda_punkts,size_t krājums_COUNT){unsigned char*mērķis_dati=dati_amats;while(krājums_COUNT--)*mērķis_dati++=koda_punkts;return dati_amats;}
void *memcpy(void*mērķis_dati,const void*virkne_dati,size_t krājums_COUNT){unsigned char*첫째값=mērķis_dati;const unsigned char*SECOND_VALUE=virkne_dati;while(krājums_COUNT--)*첫째값++=*SECOND_VALUE++;return mērķis_dati;}
/* 게스트 ELF는 16 KiB 이하: 두 이름이 같은 SVC 본문을 복제하지 않게 한다. */
__attribute__((noinline)) int pk_rectangle(unsigned x_koordināta,unsigned 세로좌표,unsigned platums,unsigned augstums,unsigned 색상){return 화면사각형(x_koordināta,세로좌표,platums,augstums,색상);}
__attribute__((noinline)) unsigned pk_ticks_ms(void){return 사용자호출(7,0,0,0,0,0,0);}
__attribute__((noinline)) int pk_graphics_wait(void){return 화면키기다리기();}
int zīmēt_taisnstūris(unsigned 가로,unsigned vertikāle_amats,unsigned platums,unsigned augstums,unsigned 색상){return pk_rectangle(가로,vertikāle_amats,platums,augstums,색상);}
unsigned milisekunde(void){return pk_ticks_ms();}
int 그림기다리기(void){return pk_graphics_wait();}
int 화면너비(void){return 화면너비읽기();}
int 화면높이(void){return 화면높이읽기();}

extern __typeof__(lietotājs_Sākt) user_start __attribute__((alias("lietotājs_Sākt")));
