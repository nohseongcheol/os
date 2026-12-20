/* faktisks_dati ekrāns 메모리와 기존 C 호출 규약만 연결한다. 합성 구현은 AVOTS/화면합성.java. */
#include "../명명/기계연결이름.h"
#include "화면정보.h"
static volatile uint32_t *화소들;
static unsigned 화면줄낱말수, 화면너비, 화면높이;
extern void 자바그림준비(int,int),자바그림마침(void),자바사각그림(int,int,int,int,int),자바포인터(int,int,int);
extern int 자바그림너비(void),자바그림높이(void),자바그림기록아래(void),자바그림기록위(void);
extern int 자바그림범위(int,int,int,int),자바그림범위값(int),자바그림시작(int,int,int,int),자바그림화소(int,int,int);
uintptr_t 보드표시화소읽기(uintptr_t 가로,uintptr_t vertikāle_amats){
    return 화소들&&가로<화면너비&&vertikāle_amats<화면높이?화소들[vertikāle_amats*화면줄낱말수+가로]:0;
}
void 보드표시화소쓰기(uintptr_t 가로,uintptr_t vertikāle_amats,uintptr_t krāsa){
    if(화소들&&가로<화면너비&&vertikāle_amats<화면높이)화소들[vertikāle_amats*화면줄낱말수+가로]=(uint32_t)krāsa;
}
void Panelis_Sagatavot_zīmējums(volatile uint32_t *dati,unsigned 폭,unsigned garums,unsigned rindstarpa_VALUE){
    화소들=dati;화면너비=폭;화면높이=garums;화면줄낱말수=rindstarpa_VALUE/4;자바그림준비((int)폭,(int)garums);
}
uintptr_t 보드화면너비(void){return (unsigned)자바그림너비();}
uintptr_t 보드화면높이(void){return (unsigned)자바그림높이();}
uint64_t Panelis_zīmējums_COUNT(void){return ((uint64_t)(uint32_t)자바그림기록위()<<32)|(uint32_t)자바그림기록아래();}
uint32_t 보드화면읽기(unsigned 가로,unsigned vertikāle_amats){return (uint32_t)보드표시화소읽기(가로,vertikāle_amats);}
int 보드그림범위(int *가로,int *vertikāle_amats,int *폭,int *garums){
    if(!자바그림범위(*가로,*vertikāle_amats,*폭,*garums))return 0;
    *가로=자바그림범위값(0);*vertikāle_amats=자바그림범위값(1);*폭=자바그림범위값(2);*garums=자바그림범위값(3);return 1;
}
int Panelis_Sākt_zīmējums(int 가로,int vertikāle_amats,int 폭,int garums){return 자바그림시작(가로,vertikāle_amats,폭,garums);}
void Panelis_beigas_zīmējums(void){자바그림마침();}
uintptr_t Panelis_attēla_elements(uintptr_t 가로,uintptr_t vertikāle_amats,uintptr_t krāsa){return (unsigned)자바그림화소((int)가로,(int)vertikāle_amats,(int)krāsa);}
void Panelis_taisnstūris_aizpildīt(int 가로,int vertikāle_amats,int 폭,int garums,uint32_t krāsa){자바사각그림(가로,vertikāle_amats,폭,garums,(int)krāsa);}
void Panelis_rādītājs(int 가로,int vertikāle_amats,unsigned forma_VALUE){자바포인터(가로,vertikāle_amats,(int)forma_VALUE);}

extern __typeof__(Panelis_attēla_elements) board_pixel __attribute__((alias("Panelis_attēla_elements")));
extern __typeof__(보드표시화소쓰기) board_framebuffer_write __attribute__((alias("보드표시화소쓰기")));
extern __typeof__(보드표시화소읽기) board_framebuffer_read __attribute__((alias("보드표시화소읽기")));
